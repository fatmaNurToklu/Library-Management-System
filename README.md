# 📚 Library Management System

A console-based Library Management System developed using **Java** and Object-Oriented Programming (OOP) principles. The application provides core library operations such as book management, user registration, borrowing and returning books, and overdue fee calculation.

The project focuses on applying object-oriented design, Java Collections, exception handling, and generic programming to a practical management system.

## ✨ Features

### 📖 Book Management
- Add and remove books from the library.
- Search for books by their unique ID.
- Prevent duplicate book registrations.
- Track book availability.
- Organize and list books alphabetically.
- Group books by genre.

### 👥 User Management
- Register and remove users.
- Support different user types, including administrators.
- Search users by their unique ID.
- Prevent duplicate user registrations.
- Track books borrowed by each user.

### 🔄 Borrowing & Returning
- Borrow available books.
- Prevent borrowing books that are already borrowed.
- Record borrowing and return dates.
- Automatically update book availability after borrowing or returning.
- Maintain borrowing records.

### 💰 Overdue Fee Calculation
- Set a default borrowing period of 14 days.
- Calculate overdue fees based on return dates.
- Apply additional charges for overdue returns.

### ⚠️ Exception Handling
Custom exceptions are implemented to handle application-specific errors:

- `BookNotFoundException`
- `UserNotFoundException`
- `DuplicateBookException`
- `DuplicateUserException`
- `AlreadyBorrowedException`

## 🛠️ Technologies & Concepts

| Technology / Concept | Usage |
|---|---|
| Java | Core programming language |
| Object-Oriented Programming | Classes, objects, inheritance, encapsulation and polymorphism |
| Java Collections Framework | ArrayList, List, HashMap and Map |
| Generics | Type-safe library management |
| Exception Handling | Custom exceptions and error management |
| Comparable Interface | Object comparison and sorting |
| Java Time API | Borrowing dates and overdue calculations |

## 🏗️ Project Structure

```text
Library-Management-System/
│
├── Admin.java
├── User.java
├── Book.java
├── Genre.java
├── Library.java
├── LibrarySystem.java
├── BorrowedRecord.java
├── Main.java
│
├── AlreadyBorrowedException.java
├── BookNotFoundException.java
├── DuplicateBookException.java
├── DuplicateDoubleException.java
├── DuplicateUserException.java
└── UserNotFoundException.java
```

### Core Classes

| Class | Responsibility |
|---|---|
| `Book` | Represents books and their properties |
| `User` | Manages user information and borrowed books |
| `Admin` | Represents an administrator |
| `Library` | Manages the book collection and library operations |
| `LibrarySystem` | Handles users, borrowing, returning and overdue fees |
| `BorrowedRecord` | Stores borrowing and return information |
| `Genre` | Defines available book categories |
| `Main` | Demonstrates application functionality |

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK)
- An IDE such as IntelliJ IDEA or Visual Studio Code

### Installation

1. Clone the repository:

```bash
git clone https://github.com/fatmaNurToklu/Library-Management-System.git
```

2. Navigate to the project directory:

```bash
cd Library-Management-System
```

3. Open the project in your preferred Java IDE.

4. Run `Main.java` to execute the application and explore the library management scenarios.

## 🎯 Learning Objectives

This project was developed to strengthen practical understanding of:

- Object-Oriented Programming principles.
- Designing relationships between classes.
- Working with Java Collections and Generics.
- Implementing custom exception handling.
- Managing application state and business rules.
- Using Java's Date and Time API.
- Applying sorting and comparison techniques.

## 👩‍💻 Author

**Fatma Nur Toklu**

- GitHub: [@fatmaNurToklu](https://github.com/fatmaNurToklu)

---

*Developed as a Java project to practice object-oriented programming and core software development concepts.*