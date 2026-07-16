# Java Bank System

A console-based banking system built with **Java**, **SQLite**, and **JDBC**. The application allows users to create accounts, authenticate with a PIN, perform banking operations, and store data persistently in a local SQLite database.

---

## Features

- Create new bank accounts
- User authentication using a 5-digit PIN
- Deposit money
- Withdraw money
- Transfer funds between accounts
- Change account PIN
- Display account information
- Deactivate bank accounts
- Persistent data storage with SQLite
- Input validation
- Object-Oriented Design

---

## Technologies

- Java
- SQLite
- JDBC
- PreparedStatement
- Object-Oriented Programming (OOP)

---

## Project Structure

```
src/
│
├── Main.java
├── Questionario.java
├── Cuenta.java
└── BaseDeDatos.java
```

Each class has a specific responsibility:

- **Main** → Handles application startup and navigation.
- **Questionario** → Manages user interaction and input validation.
- **Cuenta** → Contains business logic related to bank accounts.
- **BaseDeDatos** → Handles all database operations using JDBC.

---

## What I Learned

This project was built as a personal challenge to strengthen my Java fundamentals before moving into backend development with Spring Boot.

During development I practiced:

- Object-Oriented Programming
- Class design and separation of responsibilities
- JDBC database connections
- CRUD operations
- SQL with SQLite
- Prepared Statements
- User authentication
- Input validation
- Control structures and loops
- Method decomposition
- Basic project organization

One interesting lesson was understanding how Java's `Scanner` works, especially the interaction between `nextInt()` and `nextLine()`.

---

## Why I Built This

Rather than creating a simple CRUD application, I wanted a project that combined multiple Java concepts into one application.

The goal was to simulate a small banking system while practicing clean code organization, database persistence, and object-oriented programming.

This project also serves as a checkpoint before starting backend development with Spring Boot.

---

## Future Improvements

Some ideas for future versions include:

- Password hashing
- Transaction history
- Account locking after multiple failed login attempts
- Administrator panel
- Better exception handling
- Unit testing
- Logging
- Maven project structure

---

## Next Project

The next project will be a **Library Management System**, designed with a larger architecture and better scalability.

The objective is to prepare for developing REST APIs with Spring Boot, PostgreSQL, and JPA by gradually increasing project complexity.

---

## Author

Developed by **Eri MNh** as part of my backend learning journey.