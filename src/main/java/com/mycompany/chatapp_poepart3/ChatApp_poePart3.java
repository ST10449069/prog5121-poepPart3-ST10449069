package com.mycompany.chatapp_poepart3;

import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileReader;
import java.io.IOException;
import org.json.JSONObject;
import org.json.JSONArray;
import org.json.JSONException;

public class ChatApp_poePart3 {
    private static Scanner scanner = new Scanner(System.in);
    private static Login login = new Login();
    
    // Arrays for Part 3
    private static ArrayList<String> sentMessages = new ArrayList<>();
    private static ArrayList<String> disregardedMessages = new ArrayList<>();
    private static ArrayList<Message> storedMessages = new ArrayList<>();
    private static ArrayList<String> messageHashes = new ArrayList<>();
    private static ArrayList<String> messageIDs = new ArrayList<>();

    public static void main(String[] args) {
        // ---------- REGISTRATION (from Part 1) ----------
        System.out.println("=== REGISTRATION ===");
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();
        System.out.print("Create username (underscore, max 5 chars): ");
        String username = scanner.nextLine();
        System.out.print("Create password: ");
        String password = scanner.nextLine();
        System.out.print("Enter SA phone number (+27...): ");
        String phone = scanner.nextLine();

        String regResult = login.registerUser(username, password, phone, firstName, lastName);
        System.out.println(regResult);

        if (!regResult.equals("User registered successfully.")) {
            System.out.println("Registration failed. Exiting.");
            return;
        }

        // ---------- LOGIN (from Part 1) ----------
        System.out.println("\n=== LOGIN ===");
        System.out.print("Username: ");
        String loginUser = scanner.nextLine();
        System.out.print("Password: ");
        String loginPass = scanner.nextLine();

        String loginStatus = login.returnLoginStatus(loginUser, loginPass);
        System.out.println(loginStatus);

        if (!login.loginUser(loginUser, loginPass)) {
            System.out.println("Login failed. Exiting.");
            return;
        }

        // ---------- PART 2 & 3: QuickChat Menu ----------
        System.out.println("\nWelcome to QuickChat");
        
        // Load existing stored messages from JSON
        loadStoredMessages();

        boolean running = true;
        while (running) {
            // Display menu FIRST 
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Send Messages");
            System.out.println("2. Show Recently Sent Messages (Coming Soon)");
            System.out.println("3. Quit");
            System.out.println("4. Stored Messages");  
            System.out.print("Choose an option: ");
            
            int menuChoice = scanner.nextInt();
            scanner.nextLine(); 

            switch (menuChoice) {
                case 1:
                    sendMessages();  
                    break;
                case 2:
                    System.out.println("Coming Soon.");
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                case 4:
                    storedMessagesMenu();  
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    // ---------- SEND MESSAGES METHOD ----------
    private static void sendMessages() {
        System.out.print("How many messages do you want to enter? ");
        int totalMessagesToEnter = scanner.nextInt();
        scanner.nextLine(); 

        int sentCount = 0;

        // Use a FOR loop
        for (int messageCount = 0; messageCount < totalMessagesToEnter; messageCount++) {
            System.out.println("\n--- New Message (" + (messageCount + 1) + "/" + totalMessagesToEnter + ") ---");

            System.out.print("Recipient cell number (+27...): ");
            String recipient = scanner.nextLine();

            System.out.print("Message (max 250 chars): ");
            String messageText = scanner.nextLine();

            // Validate message length
            if (messageText.length() > 250) {
                int excess = messageText.length() - 250;
                System.out.println("Message exceeds 250 characters by " + excess + "; please reduce the size.");
                messageCount--; 
                continue;
            }

            // Create Message object
            Message msg = new Message(sentCount + 1, recipient, messageText);

            // Validate recipient
            String recipientCheck = msg.checkRecipientCell();
            System.out.println(recipientCheck);
            if (!recipientCheck.equals("Cell phone number successfully captured.")) {
                messageCount--; 
                continue;
            }

            // Show options
            System.out.println("Choose an option:");
            System.out.println("1 - Send Message");
            System.out.println("2 - Disregard Message");
            System.out.println("3 - Store Message");
            System.out.print("Your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    // SEND - Add to arrays
                    System.out.println(msg.sendMessage());
                    sentMessages.add(messageText);
                    messageHashes.add(msg.getMessageHash());
                    messageIDs.add(msg.getMessageID());
                    sentCount = Message.returnTotalMessages();
                    System.out.println("\n" + msg.printMessage());
                    break;
                    
                case 2:
                    // DISREGARD - Add to disregarded array
                    System.out.println(msg.disregardMessage());
                    disregardedMessages.add(messageText);
                    break;
                    
                case 3:
                    // STORE - Add to stored messages array and JSON
                    System.out.println(msg.storeMessage());
                    storedMessages.add(msg);  
                    messageHashes.add(msg.getMessageHash());
                    messageIDs.add(msg.getMessageID());
                    break;
                    
                default:
                    System.out.println("Invalid choice. Message discarded.");
            }
        }

        System.out.println("\nTotal number of messages sent: " + Message.returnTotalMessages());
    }

    // ---------- PART 3: STORED MESSAGES MENU ----------
    private static void storedMessagesMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n===== STORED MESSAGES =====");
            System.out.println("1. Display all stored messages");
            System.out.println("2. Display the longest stored message");
            System.out.println("3. Search for a message by ID");
            System.out.println("4. Search messages by recipient");
            System.out.println("5. Delete a message by hash");
            System.out.println("6. Display full report");
            System.out.println("7. Back to Main Menu");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    displayAllStoredMessages();
                    break;
                case 2:
                    displayLongestMessage();
                    break;
                case 3:
                    searchByMessageID();
                    break;
                case 4:
                    searchByRecipient();
                    break;
                case 5:
                    deleteByHash();
                    break;
                case 6:
                    displayFullReport();
                    break;
                case 7:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // ---------- PART 3 METHODS ----------

    // 1. Display all stored messages (sender and recipient)
    private static void displayAllStoredMessages() {
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages found.");
            return;
        }
        System.out.println("\n--- ALL STORED MESSAGES ---");
        for (Message msg : storedMessages) {
            System.out.println("Sender: " + login.getFirstName() + " " + login.getLastName());
            System.out.println("Recipient: " + msg.getRecipient());
            System.out.println("Message: " + msg.getMessageText());
            System.out.println("Hash: " + msg.getMessageHash());
            System.out.println("------------------------");
        }
    }

    // 2. Display the longest stored message
    private static void displayLongestMessage() {
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages found.");
            return;
        }
        Message longest = storedMessages.get(0);
        for (Message msg : storedMessages) {
            if (msg.getMessageText().length() > longest.getMessageText().length()) {
                longest = msg;
            }
        }
        System.out.println("\n--- LONGEST STORED MESSAGE ---");
        System.out.println("Message: " + longest.getMessageText());
        System.out.println("Recipient: " + longest.getRecipient());
        System.out.println("Hash: " + longest.getMessageHash());
    }

    // 3. Search for a message by ID
    private static void searchByMessageID() {
        System.out.print("Enter Message ID to search: ");
        String searchID = scanner.nextLine();
        
        for (Message msg : storedMessages) {
            if (msg.getMessageID().equals(searchID)) {
                System.out.println("\n--- MESSAGE FOUND ---");
                System.out.println("Recipient: " + msg.getRecipient());
                System.out.println("Message: " + msg.getMessageText());
                return;
            }
        }
        System.out.println("Message ID not found.");
    }

    // 4. Search all messages for a particular recipient
    private static void searchByRecipient() {
        System.out.print("Enter recipient number to search: ");
        String searchRecipient = scanner.nextLine();
        
        boolean found = false;
        System.out.println("\n--- MESSAGES FOR " + searchRecipient + " ---");
        for (Message msg : storedMessages) {
            if (msg.getRecipient().equals(searchRecipient)) {
                System.out.println("Message: " + msg.getMessageText());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No messages found for this recipient.");
        }
    }

    // 5. Delete a message using message hash
    private static void deleteByHash() {
        System.out.print("Enter Message Hash to delete: ");
        String searchHash = scanner.nextLine().toUpperCase();
        
        for (int i = 0; i < storedMessages.size(); i++) {
            if (storedMessages.get(i).getMessageHash().equals(searchHash)) {
                Message deleted = storedMessages.remove(i);
                System.out.println("Message: \"" + deleted.getMessageText() + "\" successfully deleted.");
                return;
            }
        }
        System.out.println("Message Hash not found.");
    }

    // 6. Display full report of all stored messages
    private static void displayFullReport() {
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages to display.");
            return;
        }
        System.out.println("\n===== FULL STORED MESSAGES REPORT =====");
        System.out.println("+----------+----------------------+------------------+");
        System.out.println("| Hash     | Recipient            | Message          |");
        System.out.println("+----------+----------------------+------------------+");
        for (Message msg : storedMessages) {
            String hash = msg.getMessageHash();
            String recipient = msg.getRecipient();
            String message = msg.getMessageText();
            // Truncate for display if too long
            if (message.length() > 25) message = message.substring(0, 22) + "...";
            System.out.printf("| %-8s | %-20s | %-16s |\n", hash, recipient, message);
        }
        System.out.println("+----------+----------------------+------------------+");
        System.out.println("Total stored messages: " + storedMessages.size());
    }

    // ---------- LOAD STORED MESSAGES FROM JSON ----------
   private static void loadStoredMessages() {
    try (FileReader reader = new FileReader("messages.json")) {
        StringBuilder jsonContent = new StringBuilder();
        int character;
        while ((character = reader.read()) != -1) {
            jsonContent.append((char) character);
        }
        
        String jsonString = jsonContent.toString().trim();
        if (jsonString.isEmpty()) {
            return;
        }
        
        // Split by newlines (each message is on its own line)
        String[] jsonLines = jsonString.split("\n");
        
        for (String line : jsonLines) {
            if (line.trim().isEmpty()) continue;
            try {
                JSONObject obj = new JSONObject(line.trim());
                
                // Extract data from JSON
                String messageID = obj.getString("messageID");
                int messageNumber = obj.getInt("messageNumber");
                String recipient = obj.getString("recipient");
                String messageText = obj.getString("messageText");
                String messageHash = obj.getString("messageHash");
                
                // Create Message object
                Message msg = new Message(messageNumber, recipient, messageText);
                storedMessages.add(msg);
                messageIDs.add(messageID);
                messageHashes.add(messageHash);
                
            } catch (JSONException e) {
                // Skip invalid JSON lines
            }
        }
        
        if (!storedMessages.isEmpty()) {
            System.out.println("Loaded " + storedMessages.size() + " messages from JSON.");
        }
        
    } catch (IOException e) {
        // File doesn't exist yet - that's fine
        System.out.println("No existing stored messages found.");
    }
  }
}
