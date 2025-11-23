# Java Login System

![Java Login System Logo](https://files.manuscdn.com/user_upload_by_module/session_file/310419663028889910/KpLcaAWAzvUiLfeg.png)

A simple and secure command-line login system written in **Java**. This project demonstrates Object-Oriented Programming (OOP) fundamentals and essential security practices for console applications.

---

## ✨ Key Features

- **Enhanced Security**: Passwords are encrypted using **SHA-256** with a unique **Salt**, which significantly protects against Rainbow Table Attacks.
- **Strict Validation**: Robust validation rules are applied to both username and password to ensure account security.
- **Clear Structure**: Application logic is separated into distinct classes (`User`, `Validator`, `PasswordHasher`, `UserDatabase`) for better maintainability and scalability.
- **Simple Storage**: User data (hashed and salted) is stored in a plain text file (`users.txt`).
- **Command-Line Interface (CLI)**: An interactive menu system for registration, login, and user listing.

---

## 📁 Project Structure

```
LoginSystem-Java/
├── src/
│   ├── User.java           # Represents the User object (Username, Password Hash, Salt)
│   ├── Validator.java      # Handles validation for username and password
│   ├── PasswordHasher.java # Generates salt and handles password hashing/verification
│   ├── UserDatabase.java   # Manages read/write operations to the database file (users.txt)
│   └── LoginSystem.java    # Main class containing the user interface and menu
└── README.md
```

---

## ▶️ How to Run

Ensure you have the **Java Development Kit (JDK)** installed on your system.

1. **Navigate to the source code directory:**

   ```bash
   cd src
   ```

2. **Compile the project files:**

   ```bash
   javac *.java
   ```

3. **Run the application:**

   ```bash
   java LoginSystem
   ```

---

## 👨‍💻 Developer

This project was developed by **Amin** as a simple model to demonstrate proficiency in Java fundamentals and security concepts.
