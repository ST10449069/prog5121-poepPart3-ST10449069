package com.mycompany.chatapp_poepart3;

import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;

public class Message {
    private static int totalSentMessages = 0;
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String messageText;
    private String messageHash;

    // Constructor
    public Message(int messageNumber, String recipient, String messageText) {
        this.messageID = generateMessageID();
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageHash = createMessageHash();
    }

    // Generate random 10-digit ID
    private String generateMessageID() {
        Random rand = new Random();
        long id = 1_000_000_000L + (long)(rand.nextDouble() * 9_000_000_000L);
        return String.valueOf(id);
    }

    // Check message ID length (always true here)
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }

    // Check recipient cell number (reuse Part 1 logic)
    public String checkRecipientCell() {
        if (recipient != null && recipient.matches("^\\+27[0-9]{9}$")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    // Create Message Hash
    public String createMessageHash() {
        String firstTwo = messageID.substring(0, 2);
        String[] words = messageText.split("\\s+");
        if (words.length == 0) return firstTwo + ":" + messageNumber + ":";
        String firstWord = cleanWord(words[0]);
        String lastWord = cleanWord(words[words.length - 1]);
        String hash = firstTwo + ":" + messageNumber + ":" + firstWord + lastWord;
        return hash.toUpperCase();
    }

    private String cleanWord(String word) {
        return word.replaceAll("^[^a-zA-Z]+|[^a-zA-Z]+$", "");
    }

    public String sendMessage() {
        totalSentMessages++;
        return "Message successfully sent.";
    }

    public String storeMessage() {
        // JSON storage
        String json = "{\n" +
                "  \"messageID\": \"" + messageID + "\",\n" +
                "  \"messageNumber\": " + messageNumber + ",\n" +
                "  \"recipient\": \"" + recipient + "\",\n" +
                "  \"messageText\": \"" + messageText.replace("\"", "\\\"") + "\",\n" +
                "  \"messageHash\": \"" + messageHash + "\",\n" +
                "  \"status\": \"stored\"\n" +
                "},";
        try (FileWriter file = new FileWriter("messages.json", true)) {
            file.write(json + "\n");
        } catch (IOException e) {
            return "Error storing message.";
        }
        return "Message successfully stored.";
    }

    public String disregardMessage() {
        return "Press 0 to delete the message.";
    }

    public static int returnTotalMessages() {
        return totalSentMessages;
    }

    public String printMessage() {
        return "Message ID: " + messageID + "\n" +
               "Message Hash: " + messageHash + "\n" +
               "Recipient: " + recipient + "\n" +
               "Message: " + messageText;
    }

    // Getters for testing
    public String getMessageID() { return messageID; }
    public String getMessageHash() { return messageHash; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public int getMessageNumber() { return messageNumber; }
}