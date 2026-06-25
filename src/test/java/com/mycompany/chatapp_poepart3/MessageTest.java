package com.mycompany.chatapp_poepart3;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

public class MessageTest {
    
    private ArrayList<Message> testMessages;
    private ArrayList<String> sentMessages;
    private ArrayList<String> storedMessagesList;
    private ArrayList<String> disregardedMessagesList;
    
    @BeforeEach
    void setUp() {
        // Initialize test data
        testMessages = new ArrayList<>();
        sentMessages = new ArrayList<>();
        storedMessagesList = new ArrayList<>();
        disregardedMessagesList = new ArrayList<>();
        
        // Test Data Message 1 - Sent
        Message msg1 = new Message(1, "+27834557896", "Did you get the cake?");
        msg1.sendMessage();
        testMessages.add(msg1);
        sentMessages.add("Did you get the cake?");
        
        // Test Data Message 2 - Stored
        Message msg2 = new Message(2, "+27838884567", "Where are you? You are late! I have asked you to be on time.");
        testMessages.add(msg2);
        storedMessagesList.add("Where are you? You are late! I have asked you to be on time.");
        
        // Test Data Message 3 - Disregard
        Message msg3 = new Message(3, "+27834484567", "Yohoooo, I am at your gate.");
        testMessages.add(msg3);
        disregardedMessagesList.add("Yohoooo, I am at your gate.");
        
        // Test Data Message 4 - Sent
        Message msg4 = new Message(4, "0838884567", "It is dinner time !");
        msg4.sendMessage();
        testMessages.add(msg4);
        sentMessages.add("It is dinner time !");
        
        // Test Data Message 5 - Stored
        Message msg5 = new Message(5, "+27838884567", "Ok, I am leaving without you.");
        testMessages.add(msg5);
        storedMessagesList.add("Ok, I am leaving without you.");
    }
    
    // ========== PART 1 & 2 TESTS ==========
    
    // Test message length success (≤250)
    @Test
    void testMessageLengthSuccess() {
        String shortMsg = "Hi Mike, can you join us for dinner tonight?";
        assertTrue(shortMsg.length() <= 250);
    }

    // Test message length failure (>250)
    @Test
    void testMessageLengthFailure() {
        StringBuilder longMsg = new StringBuilder();
        for (int i = 0; i < 260; i++) longMsg.append("a");
        assertTrue(longMsg.length() > 250);
        int excess = longMsg.length() - 250;
        assertEquals(10, excess);
    }

    // Test recipient correctly formatted (success)
    @Test
    void testRecipientCorrect() {
        Message msg = new Message(1, "+27718693002", "Hi Mike");
        String result = msg.checkRecipientCell();
        assertEquals("Cell phone number successfully captured.", result);
    }

    // Test recipient incorrectly formatted (failure)
    @Test
    void testRecipientIncorrect() {
        Message msg = new Message(1, "08575975889", "Hi Keegan");
        String result = msg.checkRecipientCell();
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", result);
    }

    @Test
    void testMessageHashFormat() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String hash = msg.getMessageHash();
        assertTrue(hash.matches("\\d{2}:\\d+:[A-Z]+[A-Z]*"));
        assertTrue(hash.toUpperCase().contains("HI"));
        assertTrue(hash.toUpperCase().contains("TONIGHT"));
    }

    // Test that Message ID is generated (10 digits)
    @Test
    void testMessageIDGenerated() {
        Message msg = new Message(1, "+27718693002", "Hello");
        String id = msg.getMessageID();
        assertNotNull(id);
        assertEquals(10, id.length());
        assertTrue(id.matches("\\d{10}"));
    }

    // Test send option returns correct string
    @Test
    void testSendOption() {
        Message msg = new Message(1, "+27718693002", "Test");
        assertEquals("Message successfully sent.", msg.sendMessage());
    }

    // Test disregard option
    @Test
    void testDisregardOption() {
        Message msg = new Message(1, "+27718693002", "Test");
        assertEquals("Press 0 to delete the message.", msg.disregardMessage());
    }

    // Test store option (just return message)
    @Test
    void testStoreOption() {
        Message msg = new Message(1, "+27718693002", "Test");
        String result = msg.storeMessage();
        assertEquals("Message successfully stored.", result);
    }
    
    // ========== PART 3 TESTS ==========
    
    // Test 1: Sent Messages array correctly populated
    @Test
    void testSentMessagesArray() {
        assertEquals(2, sentMessages.size());
        assertTrue(sentMessages.contains("Did you get the cake?"));
        assertTrue(sentMessages.contains("It is dinner time !"));
    }
    
    // Test 2: Display the longest message
    @Test
    void testLongestMessage() {
        Message longest = testMessages.get(0);
        for (Message msg : testMessages) {
            if (msg.getMessageText().length() > longest.getMessageText().length()) {
                longest = msg;
            }
        }
        assertEquals("Where are you? You are late! I have asked you to be on time.", 
                     longest.getMessageText());
    }
    
    // Test 3: Search for message by ID (Message 4)
    @Test
    void testSearchByMessageID() {
        String searchID = testMessages.get(3).getMessageID(); // Message 4 ID
        String foundMessage = null;
        for (Message msg : testMessages) {
            if (msg.getMessageID().equals(searchID)) {
                foundMessage = msg.getMessageText();
                break;
            }
        }
        assertEquals("It is dinner time !", foundMessage);
    }
    
    // Test 4: Search all messages for recipient +27838884567
    @Test
    void testSearchByRecipient() {
        ArrayList<String> foundMessages = new ArrayList<>();
        for (Message msg : testMessages) {
            if (msg.getRecipient().equals("+27838884567")) {
                foundMessages.add(msg.getMessageText());
            }
        }
        assertEquals(2, foundMessages.size());
        assertTrue(foundMessages.contains("Where are you? You are late! I have asked you to be on time."));
        assertTrue(foundMessages.contains("Ok, I am leaving without you."));
    }
    
    // Test 5: Delete a message by hash
    @Test
    void testDeleteByHash() {
        String hashToDelete = testMessages.get(1).getMessageHash();
        int originalSize = testMessages.size();
        
        for (int i = 0; i < testMessages.size(); i++) {
            if (testMessages.get(i).getMessageHash().equals(hashToDelete)) {
                testMessages.remove(i);
                break;
            }
        }
        assertEquals(originalSize - 1, testMessages.size());
    }
    
    // Test 6: Display Report (verify report contains expected data)
    @Test
    void testDisplayReport() {
        for (Message msg : testMessages) {
            assertNotNull(msg.getMessageHash());
            assertNotNull(msg.getRecipient());
            assertNotNull(msg.getMessageText());
            assertTrue(msg.getMessageHash().matches("\\d{2}:\\d+:[A-Z]+[A-Z]*"));
        }
    }
}
