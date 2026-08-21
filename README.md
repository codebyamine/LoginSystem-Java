# LoginSystem-Java

A command-line authentication application built with **Java** to practise object-oriented design, input validation, local persistence, and password hashing.

## Features

- User registration and login through an interactive command-line interface.
- Password hashing with SHA-256 and a per-user salt before local storage.
- Username and password validation with clear error messages.
- Separation of responsibilities across model, validation, hashing, database, and application classes.
- Local text-file persistence for learning purposes.

## Technology focus

| Area | Implementation |
| --- | --- |
| Language | Java |
| Design | Object-oriented programming |
| Security exercise | SHA-256 with salt |
| Persistence | Local text file |
| Interface | Command-line interaction |

## Project structure

```text
src/
├── LoginSystem.java    # Application entry point and command-line flow
├── User.java           # User model
├── UserDatabase.java   # Local persistence and lookup
├── PasswordHasher.java # Salted password hashing
└── Validator.java      # Input validation rules
```

## Run locally

### Prerequisites

- JDK 17 or newer
- A terminal

### Compile and run

```bash
git clone https://github.com/codebyamine/LoginSystem-Java.git
cd LoginSystem-Java
mkdir -p out
javac -d out src/*.java
java -cp out LoginSystem
```

On Windows PowerShell, the same Java commands work with the JDK installed and available on `PATH`.

## Learning objectives

This project was created to strengthen my understanding of classes, encapsulation, separation of concerns, validation, file I/O, and the difference between storing a password and storing a password hash. It is an educational project rather than a production identity-management system.

## Security note

The application is intentionally local and educational. Production authentication should use a modern password-hashing algorithm such as Argon2id, bcrypt, or scrypt, together with secure session management, a database, rate limiting, and secret management.

## Author

**Amine Ghanjfa** — [GitHub](https://github.com/codebyamine) · [LinkedIn](https://www.linkedin.com/in/amine-ghanjfa-82a33833b/)
