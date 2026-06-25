[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/zzBcg_Z2)

Chat App - Full POE (Parts 1, 2 & 3)

## 📋 Project Overview
This is the complete Chat Application POE for The Independent Institute of Education (Pty) Ltd 2026. The application includes:
- **Part 1:** User registration and login with validation
- **Part 2:** Message sending with ID, hash, and storage
- **Part 3:** Stored message management with arrays and reporting

## 👤 Author Information
- **Name:** KOKETSO RATSOMA
- **Student Number:** ST10449069
- **Module:** PROG5121
- **Date:** June 2026

---

## 📚 Part 1 - Registration and Login

### Features
- Username validation (must contain `_` and ≤ 5 characters)
- Password complexity (≥8 chars, 1 capital, 1 number, 1 special)
- South African cell phone validation (+27 followed by 9 digits)
- Login with stored credentials

---

## 📚 Part 2 - Sending Messages

### Features
- Only logged-in users can send messages
- Welcome message: "Welcome to QuickChat"
- Numeric menu: Send, Coming Soon, Quit
- User defines how many messages to enter
- **Message ID:** Random 10-digit number
- **Recipient:** SA cell number with +27 code (9 digits after)
- **Message length:** Maximum 250 characters
- **Message Hash:** Format `first2ID:messageNumber:FIRSTWORDLASTWORD` (all caps)
- Options: **Send**, **Disregard**, **Store** (to JSON file)

---

## 📚 Part 3 - Store Data and Display Report

### Features
- **Arrays populated:** Sent Messages, Disregarded Messages, Stored Messages, Message Hashes, Message IDs
- **New main menu option:** "Stored Messages" (Option 4)
- **Sub-menu features:**
  1. Display all stored messages (sender + recipient)
  2. Display the longest stored message
  3. Search for a message by ID (shows recipient + message)
  4. Search all messages for a particular recipient
  5. Delete a message using message hash
  6. Display full report of all stored messages

---

## 🛠️ Technologies Used
- **Language:** Java (JDK 11)
- **Testing:** JUnit 5
- **Build Tool:** Maven
- **CI/CD:** GitHub Actions
- **Version Control:** Git & GitHub
- **JSON:** org.json library

## 💻 How to Run the Application

### Prerequisites
- Java JDK 11 or higher
- Maven (optional, can run from IDE)

### Steps to Run
1. **Open project in NetBeans/IntelliJ/Eclipse**
2. **Run `ChatApp_poePart1.java`**
3. **Register** with valid:
   - Username: contains `_`, max 5 characters
   - Password: 8+ chars, capital, number, special
   - SA phone: +27 followed by 9 digits
4. **Login** with your credentials
5. **Main Menu** appears:
   - Option 1: Send Messages
   - Option 2: Coming Soon
   - Option 3: Quit
   - Option 4: Stored Messages (Part 3)
6. **Send Messages:**
   - Enter number of messages
   - For each: enter recipient and message
   - Choose: Send, Disregard, or Store
7. **Stored Messages Menu:**
   - Access all stored messages
   - Search, delete, and generate reports

   ## 🧪 Unit Tests

### Running Tests
**In NetBeans:**
- Right-click on `MessageTest.java`
- Select **"Test File"**

**Using Maven:**
```bash
mvn clean test

Reference List
Stribiżew, W. (2016). Regex for South African phone number. Stack Overflow. Available at: https://stackoverflow.com/questions/43382619/validate-south-african-phone-number (Accessed: 24 June 2026).

JUnit Team. (2025). JUnit 5 User Guide. Available at: https://junit.org/junit5/docs/current/user-guide/ (Accessed: 24 June 2026).

GitHub. (2025). GitHub Actions Documentation. GitHub Docs. Available at: https://docs.github.com/en/actions (Accessed: 24 June 2026).

Maven. (2025). Apache Maven Documentation. Available at: https://maven.apache.org/guides/ (Accessed: 24 June 2026).

JSON.org. (2022). JSON in Java. Available at: https://mvnrepository.com/artifact/org.json/json (Accessed: 24 June 2026).
