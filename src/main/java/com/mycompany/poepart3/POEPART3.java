/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poepart3;

/* * Student number: ST10529632
     * Name: Junaid Spawn
     * Task: POE Part 1, 2 & 3 - Unified Application
     */
import java.util.Scanner;
import java.util.Random;

public class POEPART3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // --- REGISTRATION ---
        System.out.println("--- Registration ---");
        System.out.print("Enter First Name: ");
        String fName = input.nextLine();
        
        System.out.print("Enter Last Name: ");
        String lName = input.nextLine();
      
        // Username loop
        String user = "";
        while (true) {
            System.out.println("\n[Username: must have '_' and be 5 chars or less]");
            System.out.print("Enter Username: ");
            user = input.nextLine();

            Login testLogin = new Login(fName, lName, user, "", "");
            if (testLogin.checkUserName()) {
                System.out.println("Username captured.");
                break;
            } else {
                System.out.println("The username is incorrectly formatted, please ensure that your username contains an underscore and is no more than 5 characters in length.");
            }
        }

        // Password loop
        String pass = "";
        while (true) {
            System.out.println("\n[Password: 8+ chars, Capital, Number, Special]");
            System.out.print("Enter Password: ");
            pass = input.nextLine();

            Login testLogin = new Login(fName, lName, user, pass, "");
            if (testLogin.checkPasswordComplexity()) {
                System.out.println("Password was successfully captured.");
                break;
            } else {
                System.out.println("The password does not meet the complexity requirements.");
            }
        }

        String phone = "";
        boolean validPhone = false;

        while (!validPhone) {
            System.out.print("\nEnter Phone (must start with 27 followed by 9 digits): ");
            phone = input.nextLine();

            if (phone.startsWith("27") && phone.length() == 11 && phone.matches("\\d+")) {
                validPhone = true;
                System.out.println("Phone number successfully captured.");
            } else {
                System.out.println("Invalid format. Please try again.");
            }
        }

        // Create user account
        Login newUser = new Login(fName, lName, user, pass, phone);
        System.out.println("\n" + newUser.registerUser());

        // --- LOGIN ---
        System.out.println("\n--- Login ---");
        boolean loggedIn = false;
        
        while (!loggedIn) {
            System.out.print("Enter Username: ");
            String loginUser = input.nextLine();
            
            System.out.print("Enter Password: ");
            String loginPass = input.nextLine();

            // Verify typed credentials against saved ones
            if (newUser.loginUser(loginUser, loginPass)) {
                System.out.println(newUser.returnLoginStatus(loginUser, loginPass));
                loggedIn = true;
            } else {
                System.out.println("Login failed. Please try again.");
            }
        }

        // --- TRANSITION TO QUICKCHAT (PART 3 ENHANCED) ---
        System.out.println("\n-------------------------------------------");
        QuickChatApp.runChatApp(input);
        
        input.close();
    }
}

// ==========================================
// LOGIN MANAGEMENT CLASS (PART 1)
// ==========================================
class Login {
    private String firstName, lastName, userName, password, phone;

    public Login(String f, String l, String u, String p, String n) {
        this.firstName = f;
        this.lastName = l;
        this.userName = u;
        this.password = p;
        this.phone = n;
    }

    public boolean checkUserName() {
        return userName.contains("_") && userName.length() <= 5;
    }

    public boolean checkPasswordComplexity() {
        boolean hasUpper = false, hasDigit = false, hasSpecial = false;
        
        if (password.length() < 8) return false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            if (Character.isDigit(c)) hasDigit = true;
            if ("!@#$%^&*()-_=+[]{};:'\",.<>/?".indexOf(c) != -1) hasSpecial = true;
        }
        return hasUpper && hasDigit && hasSpecial;
    }

    public String registerUser() {
        if (!checkUserName()) return "Username incorrectly formatted.";
        if (!checkPasswordComplexity()) return "Password requirements not met.";
        return "The user has been registered successfully";
    }

    public boolean loginUser(String checkU, String checkP) {
        return this.userName.equals(checkU) && this.password.equals(checkP);
    }

    public String returnLoginStatus(String u, String p) {
        if (loginUser(u, p)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you.";
        } else {
            return "Login failed.";
        }
    }
}

// ==========================================
// QUICK CHAT APP & ARRAY REPORTS (PART 2 & 3)
// ==========================================
class QuickChatApp {
    private static final int MAX_STORAGE = 100;

    // Parallel arrays to store data across the execution runtime
    static String[] sentMessages = new String[MAX_STORAGE];
    static String[] disregardedMessages = new String[MAX_STORAGE];
    static String[] storedMessages = new String[MAX_STORAGE];
    static String[] messageHashes = new String[MAX_STORAGE];
    static String[] messageIDs = new String[MAX_STORAGE];
    static String[] recipients = new String[MAX_STORAGE];
    static String[] messageFlags = new String[MAX_STORAGE];

    static int totalMessagesSentSession = 0;
    static int globalMessageCount = 0; 

    public static void runChatApp(Scanner scanner) {
        System.out.println("Welcome to QuickChat.");

        while (true) {
            displayMainMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                executeMessagingFeature(scanner);
            } else if (choice.equals("2")) {
                System.out.println("\nComing Soon.\n");
            } else if (choice.equals("3")) {
                System.out.println("Exiting QuickChat. Goodbye!");
                break;
            } else if (choice.equals("4")) {
                executeStoredMessagesMenu(scanner);
            } else {
                System.out.println("Invalid choice. Please select 1, 2, 3, or 4.");
            }
        }
    }

    private static void displayMainMenu() {
        System.out.println("=== MAIN MENU ===");
        System.out.println("1) Send Messages");
        System.out.println("2) Show recently sent messages");
        System.out.println("3) Quit");
        System.out.println("4) Stored Messages (Data & Reports)");
        System.out.println("=================");
    }

    private static void executeMessagingFeature(Scanner scanner) {
        System.out.print("How many messages do you wish to enter? ");
        int numberOfMessagesToProcess;
        try {
            numberOfMessagesToProcess = Integer.parseInt(scanner.nextLine());
            if (numberOfMessagesToProcess <= 0) {
                System.out.println("Please enter a number greater than 0.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input. Returning to main menu.");
            return;
        }

        for (int i = 0; i < numberOfMessagesToProcess; i++) {
            System.out.println("\n--- Processing Message " + (i + 1) + " of " + numberOfMessagesToProcess + " ---");

            System.out.print("Enter recipient cell phone number: ");
            String recipient = scanner.nextLine().trim();

            System.out.print("Enter message text (max 250 characters): ");
            String messageText = scanner.nextLine().trim();

            Message msg = new Message(recipient, messageText, globalMessageCount + 1);

            boolean isValid = msg.validateAndPrintDiagnostics();
            if (!isValid) {
                System.out.println("Message processing failed due to validation errors. Moving to next slot.");
                continue; 
            }

            System.out.println("\nSelect an action for this message:");
            System.out.println("• Send Message");
            System.out.println("• Disregard Message");
            System.out.println("• Store Message to send later");
            System.out.print("Type your choice exactly as shown above: ");
            String actionChoice = scanner.nextLine().trim();

            String resultOutput = msg.SentMessage(actionChoice);
            System.out.println(resultOutput);

            if (globalMessageCount < MAX_STORAGE) {
                messageIDs[globalMessageCount] = msg.getMessageID();
                messageHashes[globalMessageCount] = msg.getMessageHash();
                recipients[globalMessageCount] = msg.getRecipientNumber();

                if (actionChoice.equalsIgnoreCase("Send Message")) {
                    totalMessagesSentSession++;
                    sentMessages[globalMessageCount] = msg.getMessageContent();
                    messageFlags[globalMessageCount] = "Sent";

                    System.out.println("\n=== SUMMARY DISPLAY ===");
                    System.out.println("Message ID: " + msg.getMessageID());
                    System.out.println("Message Hash: " + msg.getMessageHash());
                    System.out.println("Recipient: " + msg.getRecipientNumber());
                    System.out.println("Message: " + msg.getMessageContent());
                    System.out.println("=======================");

                } else if (actionChoice.equalsIgnoreCase("Disregard Message")) {
                    disregardedMessages[globalMessageCount] = msg.getMessageContent();
                    messageFlags[globalMessageCount] = "Disregard";
                } else if (actionChoice.equalsIgnoreCase("Store Message to send later")) {
                    storedMessages[globalMessageCount] = msg.getMessageContent();
                    messageFlags[globalMessageCount] = "Stored";
                }
                globalMessageCount++;
            }
        }

        System.out.println("\n>>> Total accumulated messages successfully sent this session: " + totalMessagesSentSession + " <<<\n");
    }

    private static void executeStoredMessagesMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n=== STORED MESSAGES OPTIONS ===");
            System.out.println("a) Display sender and recipient of all stored messages");
            System.out.println("b) Display the longest stored message");
            System.out.println("c) Search for a message ID");
            System.out.println("d) Search all messages for a particular recipient");
            System.out.println("e) Delete a message using the message hash");
            System.out.println("f) Display a full report of all messages");
            System.out.println("g) Back to Main Menu");
            System.out.print("Select a letter option: ");
            String subChoice = scanner.nextLine().trim().toLowerCase();

            if (subChoice.equals("a")) {
                System.out.println("\n--- All Stored Messages ---");
                boolean found = false;
                for (int i = 0; i < globalMessageCount; i++) {
                    if ("Stored".equals(messageFlags[i])) {
                        System.out.println("Recipient: " + recipients[i] + " | Message: " + storedMessages[i]);
                        found = true;
                    }
                }
                if (!found) System.out.println("No messages currently marked as 'Stored'.");

            } else if (subChoice.equals("b")) {
                System.out.println("\n--- Longest Stored Message ---");
                String longest = "";
                for (int i = 0; i < globalMessageCount; i++) {
                    String currentMsg = "";
                    if ("Sent".equals(messageFlags[i])) currentMsg = sentMessages[i];
                    else if ("Disregard".equals(messageFlags[i])) currentMsg = disregardedMessages[i];
                    else if ("Stored".equals(messageFlags[i])) currentMsg = storedMessages[i];

                    if (currentMsg != null && currentMsg.length() > longest.length()) {
                        longest = currentMsg;
                    }
                }
                if (!longest.isEmpty()) {
                    System.out.println("Longest Message: \"" + longest + "\"");
                } else {
                    System.out.println("No messages found in the system.");
                }

            } else if (subChoice.equals("c")) {
                System.out.print("Enter Message ID to search: ");
                String searchID = scanner.nextLine().trim();
                boolean found = false;
                for (int i = 0; i < globalMessageCount; i++) {
                    if (messageIDs[i] != null && messageIDs[i].equals(searchID)) {
                        String text = "Sent".equals(messageFlags[i]) ? sentMessages[i] : 
                                      "Disregard".equals(messageFlags[i]) ? disregardedMessages[i] : storedMessages[i];
                        System.out.println("Found! Recipient: " + recipients[i] + ", Message: \"" + text + "\"");
                        found = true;
                        break;
                    }
                }
                if (!found) System.out.println("Message ID not found.");

            } else if (subChoice.equals("d")) {
                System.out.print("Enter recipient cell phone number to filter: ");
                String searchRecipient = scanner.nextLine().trim();
                boolean found = false;
                for (int i = 0; i < globalMessageCount; i++) {
                    if (recipients[i] != null && recipients[i].equals(searchRecipient)) {
                        String text = "Sent".equals(messageFlags[i]) ? sentMessages[i] : 
                                      "Disregard".equals(messageFlags[i]) ? disregardedMessages[i] : storedMessages[i];
                        System.out.println("[" + messageFlags[i] + "] to " + recipients[i] + ": \"" + text + "\"");
                        found = true;
                    }
                }
                if (!found) System.out.println("No messages found for that recipient.");

            } else if (subChoice.equals("e")) {
                System.out.print("Enter Message Hash to delete: ");
                String searchHash = scanner.nextLine().trim().toUpperCase();
                boolean found = false;
                for (int i = 0; i < globalMessageCount; i++) {
                    if (messageHashes[i] != null && messageHashes[i].equalsIgnoreCase(searchHash)) {
                        String text = "Sent".equals(messageFlags[i]) ? sentMessages[i] : 
                                      "Disregard".equals(messageFlags[i]) ? disregardedMessages[i] : storedMessages[i];
                        
                        System.out.println("Message: \"" + text + "\" successfully deleted.");
                        
                        sentMessages[i] = null;
                        disregardedMessages[i] = null;
                        storedMessages[i] = null;
                        messageHashes[i] = null;
                        messageIDs[i] = null;
                        recipients[i] = null;
                        messageFlags[i] = "Deleted";
                        found = true;
                        break;
                    }
                }
                if (!found) System.out.println("Message hash not found.");

            } else if (subChoice.equals("f")) {
                System.out.println("\n=== SYSTEM WIDE MESSAGES REPORT ===");
                for (int i = 0; i < globalMessageCount; i++) {
                    if ("Deleted".equals(messageFlags[i])) continue;
                    String text = "Sent".equals(messageFlags[i]) ? sentMessages[i] : 
                                  "Disregard".equals(messageFlags[i]) ? disregardedMessages[i] : storedMessages[i];
                    System.out.println("Hash: " + messageHashes[i] + " | Recipient: " + recipients[i] + " | Msg: " + text + " [" + messageFlags[i] + "]");
                }
                System.out.println("===================================");

            } else if (subChoice.equals("g")) {
                break;
            } else {
                System.out.println("Invalid option. Please type a letter option from a to g.");
            }
        }
    }
}

// ==========================================
// INDIVIDUAL DATA UTILITY CLASS
// ==========================================
class Message {
    private String msgID;
    private int loopSequenceNum;
    private String recipientNumber;
    private String messageContent;
    private String msgHash;

    public Message(String recipientNumber, String messageContent, int currentSequence) {
        this.recipientNumber = recipientNumber;
        this.messageContent = messageContent;
        this.loopSequenceNum = currentSequence;
        
        this.msgID = generateRandomID();
        this.msgHash = createMessageHash();
    }

    public boolean checkMessageID() {
        return this.msgID != null && this.msgID.length() <= 10;
    }

    public String checkRecipientCell() {
        if (recipientNumber.length() <= 13 && (recipientNumber.startsWith("+") || recipientNumber.startsWith("0"))) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    public String createMessageHash() {
        if (msgID == null || msgID.length() < 2 || messageContent == null || messageContent.isEmpty()) {
            return "00:0:EMPTYMESSAGE";
        }
        
        String prefix = msgID.substring(0, 2);
        String[] words = messageContent.trim().split("\\s+");
        String firstWord = words[0].replaceAll("[^a-zA-Z]", "");
        String lastWord = words[words.length - 1].replaceAll("[^a-zA-Z]", "");

        String rawHash = prefix + ":" + (loopSequenceNum - 1) + ":" + firstWord + lastWord;
        return rawHash.toUpperCase();
    }

    public String SentMessage(String choice) {
        if (choice.equalsIgnoreCase("Send Message")) {
            return "Message successfully sent.";
        } else if (choice.equalsIgnoreCase("Disregard Message")) {
            return "Press 0 to delete the message.";
        } else if (choice.equalsIgnoreCase("Store Message to send later")) {
            storeMessage(); 
            return "Message successfully stored.";
        } else {
            return "Unknown selection option executed.";
        }
    }

    public void storeMessage() {
        // Read JSON array helper tracking simulation placeholder
    }

    public boolean validateAndPrintDiagnostics() {
        boolean valid = true;

        if (messageContent.length() > 250) {
            System.out.println("Please enter a message of less than 250 characters.");
            valid = false;
        } else {
            System.out.println("Message sent");
        }

        String recipientCheckResult = checkRecipientCell();
        System.out.println(recipientCheckResult);
        if (recipientCheckResult.startsWith("Cell phone number is incorrectly formatted")) {
            valid = false;
        }

        if (checkMessageID()) {
            System.out.println("Message ID generated: <" + msgID + ">");
        }

        return valid;
    }

    private String generateRandomID() {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(rand.nextInt(10));
        }
        return sb.toString();
    }

    public String getMessageID() { return msgID; }
    public String getMessageHash() { return msgHash; }
    public String getRecipientNumber() { return recipientNumber; }
    public String getMessageContent() { return messageContent; }
}