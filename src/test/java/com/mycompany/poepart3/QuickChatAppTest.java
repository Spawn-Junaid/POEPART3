/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.poepart3;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class QuickChatAppTest {
    
    public QuickChatAppTest() {
    }
    
    @Before
    public void setUp() {
        QuickChatApp.globalMessageCount = 0;
        QuickChatApp.totalMessagesSentSession = 0;

        for (int i = 0; i < 100; i++) {
            QuickChatApp.sentMessages[i] = null;
            QuickChatApp.disregardedMessages[i] = null;
            QuickChatApp.storedMessages[i] = null;
            QuickChatApp.messageHashes[i] = null;
            QuickChatApp.messageIDs[i] = null;
            QuickChatApp.recipients[i] = null;
            QuickChatApp.messageFlags[i] = null;
        }

        QuickChatApp.recipients[0] = "+27834557896";
        QuickChatApp.sentMessages[0] = "Did you get the cake?";
        QuickChatApp.messageFlags[0] = "Sent";
        QuickChatApp.messageIDs[0] = "1111111111";
        QuickChatApp.messageHashes[0] = "11:0:DIDCAKE";
        QuickChatApp.totalMessagesSentSession++;
        QuickChatApp.globalMessageCount++;

        QuickChatApp.recipients[1] = "+27838884567";
        QuickChatApp.storedMessages[1] = "Where are you? You are late! I have asked you to be on time.";
        QuickChatApp.messageFlags[1] = "Stored";
        QuickChatApp.messageIDs[1] = "1234567890";
        QuickChatApp.messageHashes[1] = "12:1:WHERETIME";
        QuickChatApp.globalMessageCount++;

        QuickChatApp.recipients[2] = "+27834484567";
        QuickChatApp.disregardedMessages[2] = "Yohoooo, I am at your gate.";
        QuickChatApp.messageFlags[2] = "Disregard";
        QuickChatApp.messageIDs[2] = "3333333333";
        QuickChatApp.messageHashes[2] = "33:2:YOHOOOOAGATE";
        QuickChatApp.globalMessageCount++;

        QuickChatApp.recipients[3] = "0838884567";
        QuickChatApp.sentMessages[3] = "It is dinner time !";
        QuickChatApp.messageFlags[3] = "Sent";
        QuickChatApp.messageIDs[3] = "0838884567";
        QuickChatApp.messageHashes[3] = "08:3:ITTIME";
        QuickChatApp.totalMessagesSentSession++;
        QuickChatApp.globalMessageCount++;

        QuickChatApp.recipients[4] = "+27838884567";
        QuickChatApp.storedMessages[4] = "Ok, I am leaving without you.";
        QuickChatApp.messageFlags[4] = "Stored";
        QuickChatApp.messageIDs[4] = "0987654321";
        QuickChatApp.messageHashes[4] = "09:4:OKYOU";
        QuickChatApp.globalMessageCount++;
    }

    @Test
    public void testSentMessagesArrayCorrectlyPopulated() {
        assertEquals("Did you get the cake?", QuickChatApp.sentMessages[0]);
        assertEquals("It is dinner time !", QuickChatApp.sentMessages[3]);
    }

    @Test
    public void testDisplayLongestMessage() {
        String longest = "";
        for (int i = 0; i < QuickChatApp.globalMessageCount; i++) {
            String currentMsg = null;
            if ("Sent".equals(QuickChatApp.messageFlags[i])) currentMsg = QuickChatApp.sentMessages[i];
            else if ("Disregard".equals(QuickChatApp.messageFlags[i])) currentMsg = QuickChatApp.disregardedMessages[i];
            else if ("Stored".equals(QuickChatApp.messageFlags[i])) currentMsg = QuickChatApp.storedMessages[i];

            if (currentMsg != null && currentMsg.length() > longest.length()) {
                longest = currentMsg;
            }
        }
        assertEquals("Where are you? You are late! I have asked you to be on time.", longest);
    }

    @Test
    public void testSearchForMessageID() {
        String targetID = "0838884567";
        String foundMessage = "";
        for (int i = 0; i < QuickChatApp.globalMessageCount; i++) {
            if (targetID.equals(QuickChatApp.messageIDs[i])) {
                foundMessage = "Sent".equals(QuickChatApp.messageFlags[i]) ? QuickChatApp.sentMessages[i] :
                               "Disregard".equals(QuickChatApp.messageFlags[i]) ? QuickChatApp.disregardedMessages[i] : 
                               QuickChatApp.storedMessages[i];
                break;
            }
        }
        assertEquals("It is dinner time !", foundMessage);
    }

    @Test
    public void testSearchAllMessagesRegardingParticularRecipient() {
        String targetRecipient = "+27838884567";
        StringBuilder combinedResults = new StringBuilder();
        for (int i = 0; i < QuickChatApp.globalMessageCount; i++) {
            if (targetRecipient.equals(QuickChatApp.recipients[i])) {
                String text = "Sent".equals(QuickChatApp.messageFlags[i]) ? QuickChatApp.sentMessages[i] :
                              "Disregard".equals(QuickChatApp.messageFlags[i]) ? QuickChatApp.disregardedMessages[i] : 
                              QuickChatApp.storedMessages[i];
                if (combinedResults.length() > 0) {
                    combinedResults.append(" ");
                }
                combinedResults.append(text);
            }
        }
        assertEquals("Where are you? You are late! I have asked you to be on time. Ok, I am leaving without you.", combinedResults.toString());
    }

    @Test
    public void testDeleteMessageUsingMessageHash() {
        String targetHash = "12:1:WHERETIME";
        int targetIndex = -1;
        for (int i = 0; i < QuickChatApp.globalMessageCount; i++) {
            if (QuickChatApp.messageHashes[i] != null && QuickChatApp.messageHashes[i].equalsIgnoreCase(targetHash)) {
                targetIndex = i;
                break;
            }
        }
        
        assertNotEquals(-1, targetIndex);
        
        String deletedText = QuickChatApp.storedMessages[targetIndex];
        
        QuickChatApp.sentMessages[targetIndex] = null;
        QuickChatApp.disregardedMessages[targetIndex] = null;
        QuickChatApp.storedMessages[targetIndex] = null;
        QuickChatApp.messageHashes[targetIndex] = null;
        QuickChatApp.messageIDs[targetIndex] = null;
        QuickChatApp.recipients[targetIndex] = null;
        QuickChatApp.messageFlags[targetIndex] = "Deleted";

        assertEquals("Where are you? You are late! I have asked you to be on time.", deletedText);
        assertEquals("Deleted", QuickChatApp.messageFlags[targetIndex]);
        assertNull(QuickChatApp.storedMessages[targetIndex]);
    }

    @Test
    public void testDisplayReport() {
        int nonDeletedCount = 0;
        for (int i = 0; i < QuickChatApp.globalMessageCount; i++) {
            if (!"Deleted".equals(QuickChatApp.messageFlags[i])) {
                assertNotNull(QuickChatApp.messageHashes[i]);
                assertNotNull(QuickChatApp.recipients[i]);
                nonDeletedCount++;
            }
        }
        assertTrue(nonDeletedCount > 0);
    }
}