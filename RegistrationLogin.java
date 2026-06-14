/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package com.mycompany.registrationlogin;

import java.util.Scanner;

public class RegistrationLogin {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login authSystem = new Login();

        System.out.println("=================================================");
        System.out.println(" SOUTH AFRICAN REGISTRATION & LOGIN SYSTEM ");
        System.out.println("=================================================");
        System.out.println("\n--- Step 1: User Registration ---");

        // Input First and Last Names
        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine().trim();
        authSystem.setFirstName(firstName);

        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine().trim();
        authSystem.setLastName(lastName);

        // Capture and validate Username
        boolean isUsernameValid = false;
        while (!isUsernameValid) {
            System.out.print("Create Username (must contain '_' and be <= 5 characters): ");
            String username = scanner.nextLine().trim();
            authSystem.setUsername(username);

            if (authSystem.checkUserName()) {
                System.out.println(">>> Username successfully captured.");
                isUsernameValid = true;
            } else {
                System.out.println(">>> Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
            }
        }

        // Capture and validate Password
        boolean isPasswordValid = false;
        while (!isPasswordValid) {
            System.out.println("\nPassword complexity rules:");
            System.out.println("- At least 8 characters long");
            System.out.println("- Contains a capital letter");
            System.out.println("- Contains a number");
            System.out.println("- Contains a special character (e.g. @, &,!, #)");
            System.out.print("Create Password: ");
            String password = scanner.nextLine().trim();
            authSystem.setPassword(password);

            if (authSystem.checkPasswordComplexity()) {
                System.out.println(">>> Password successfully captured.");
                isPasswordValid = true;
            } else {
                System.out.println(">>> Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
            }
        }

        // Capture and validate Phone number
        boolean isCellValid = false;
        while (!isCellValid) {
            System.out.print("\nEnter South African Cell Number (e.g., +27838968976): ");
            String cellNumber = scanner.nextLine().trim();
            authSystem.setCellNumber(cellNumber);

            if (authSystem.checkCellPhoneNumber()) {
                System.out.println(">>> Cell number successfully captured.");
                isCellValid = true;
            } else {
                System.out.println(">>> Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.");
            }
        }

        // Complete registration process.
        System.out.println("\nProcessing Registration...");
        String registrationResult = authSystem.registerUser();
        System.out.println("Result: " + registrationResult);

        System.out.println("\n-------------------------------------------------");
        System.out.println("--- Step 2: User Login Session ---");
        System.out.println("-------------------------------------------------");

        boolean isLoggedIn = false;
        int maxAttempts = 3;
        int attempts = 0;

        while (!isLoggedIn && attempts < maxAttempts) {
            attempts++;
            System.out.println("\n[Attempt " + attempts + " of " + maxAttempts + "]");
            System.out.print("Enter Username: ");
            String loginUser = scanner.nextLine().trim();

            System.out.print("Enter Password: ");
            String loginPass = scanner.nextLine().trim();

            boolean verification = authSystem.loginUser(loginUser, loginPass);
            String loginStatusMsg = authSystem.returnLoginStatus(verification);
            System.out.println("System Log: " + loginStatusMsg);

            if (verification) {
                isLoggedIn = true;
                System.out.println("\n>>> LOGIN SUCCESSFUL! Welcome back, " + firstName + "!");
            } else {
                System.out.println(">>> Access Denied.");
            }
        }

        if (!isLoggedIn) {
            System.out.println("\nMaximum attempts reached. Account locked temporarily for security.");
            System.out.println("\n=================================================");
            System.out.println(" Thank you for using the login authentication ");
            System.out.println("=================================================");
            scanner.close();
            return;
        }

        // PART 2: QuickChat Sending Messages System
        System.out.println("\nWelcome to QuickChat.");
        
        System.out.print("Enter the number of messages you wish to define for this session: ");
        int numMessages = 0;
        try {
            numMessages = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric count. Defaulting session to 1 message limit.");
            numMessages = 1;
        }

        boolean inQuickChatLoop = true;
        while (inQuickChatLoop) {
            System.out.println("\n--- QuickChat Main Menu ---");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Select menu choice action: ");
            
            String menuChoice = scanner.nextLine().trim();
            if (menuChoice.equals("1")) {
                System.out.println("\n>>> Starting Message Entry Session (" + numMessages + " messages limit) <<<");
                for (int i = 0; i < numMessages; i++) {
                    System.out.println("\n--- Message " + (i + 1) + " of " + numMessages + " ---");
                    
                    String messageID = "00" + String.format("%08d", (int)(Math.random() * 100000000));
                    System.out.println("Message ID generated: " + messageID);

                    System.out.print("Enter Recipient Cell Number (e.g., +27718693002): ");
                    String recipientNum = scanner.nextLine().trim();
                    
                    System.out.print("Enter message body (max 250 characters): ");
                    String messageBody = scanner.nextLine().trim();

                    Message currentMsg = new Message();
                    currentMsg.setMessageID(messageID);
                    currentMsg.setRecipient(recipientNum);
                    currentMsg.setMessage(messageBody);
                    currentMsg.setMessageNumber(i);

                    System.out.println("Check Recipient: " + currentMsg.checkRecipientCell());
                    System.out.println("Check Content Length: " + currentMsg.checkMessageLength());

                    System.out.println("\nSelect Action for this Message:");
                    System.out.println("1) Send Message");
                    System.out.println("2) Disregard Message");
                    System.out.println("3) Store Message to send later");
                    System.out.print("Select message action option choice: ");
                    
                    int actionChoice = 1;
                    try {
                        actionChoice = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Defaulting message action choice to Send Message (1).");
                        actionChoice = 1;
                    }

                    String actMsg = currentMsg.SentMessage(actionChoice);
                    System.out.println("System Log: " + actMsg);

                    if (actionChoice == 1) {
                        System.out.println("\n=========================================");
                        System.out.println(" FULL SENT MESSAGE DETAILS ");
                        System.out.println("=========================================");
                        System.out.println("Message ID: " + currentMsg.getMessageID());
                        System.out.println("Message Hash: " + currentMsg.createMessageHash());
                        System.out.println("Recipient: " + currentMsg.getRecipient());
                        System.out.println("Message: " + currentMsg.getMessage());
                        System.out.println("=========================================\n");
                    } else if (actionChoice == 3) {
                        boolean storedInJSON = currentMsg.storeMessage();
                        if (storedInJSON) {
                            System.out.println("System Capture: Msg stored inside JSON successfully.");
                        } else {
                            System.out.println("System Capture Error: JSON write failed.");
                        }
                    }
                }
                
                System.out.println("\nBatch Complete. Total messages sent successfully this program run: " + Message.returnTotalMessages());
            } 
            else if (menuChoice.equals("2")) {
                System.out.println("Coming Soon.");
            } 
            else if (menuChoice.equals("3")) {
                System.out.println("Exiting QuickChat...");
                inQuickChatLoop = false;
            } 
            else {
                System.out.println("Invalid numeric choice selected. Please try selection choice options again.");
            }
        }

        System.out.println("\n=================================================");
        System.out.println(" Thank you for using the login authentication ");
        System.out.println("=================================================");
        scanner.close();
    }
}