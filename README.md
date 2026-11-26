# 📚 LibraLink – A Smart Library Book Borrowing System


**LibraLink** is a console-based Java application that manages the borrowing and returning of library books. It helps librarians track book availability, borrower records, and due dates, while allowing students, teachers, and staff to search for and borrow books faster and with fewer errors.

> Course project for **OOP 101 – Object-Oriented Programming**
> College of Informatics and Computing Sciences, Batangas State University – The National Engineering University, Alangilan Campus
> 1st Semester, AY 2026–2027

---

## 📑 Table of Contents

- [Project Background](#-project-background)
- [Objectives](#-objectives)
- [Target Users](#-target-users)
- [Features](#-features)
- [OOP Concepts Applied](#-oop-concepts-applied)
- [Project Structure](#-project-structure)
- [Classes](#-classes)
- [Program Flow](#-program-flow)
- [Sample Console Output](#-sample-console-output)
- [Getting Started](#-getting-started)
- [Development Schedule](#-development-schedule)
- [Project Limitations](#-project-limitations)
- [Team](#-team)

---

## 📖 Project Background

Managing the borrowing and returning of library books manually is slow and error-prone. Students and other library users experience delays when searching for available books, while librarians find it difficult to track borrowed books, due dates, and overdue returns.

A computerized system makes the borrowing process faster and more organized, reduces errors in record-keeping, and helps librarians easily monitor the availability and status of books. This mainly benefits **students, teachers, and librarians**.

## 🎯 Objectives

### General Objective
To develop a Java-based application that manages and simplifies the borrowing and returning of library books, allowing librarians to efficiently track book availability, borrower records, and due dates.

### Specific Objectives
- Develop a user-friendly Java-based system for managing library book borrowing and returning.
- Allow students and staff to view available books and their details.
- Provide an organized process for borrowing, returning, and managing library books.
- Reduce the time spent searching for books and processing borrowing transactions.
- Minimize errors in recording borrower information, book availability, and due dates.
- Help librarians efficiently manage book records, borrower information, and borrowing transactions.
- Improve the overall convenience and efficiency of the library book borrowing process.

## 👥 Target Users

| Target User | How They Use the System |
|---|---|
| Students, Teachers, and Staff | Search for available books and borrow or return library books. |
| Librarians | Manage book records, monitor borrowed and returned books, and track borrower information. |

## ✨ Features

| Feature | Description |
|---|---|
| **Book Management** | Add, update, delete, and view library book records. |
| **Book Search** | Search for books by title, author, category, or book ID. |
| **Book Availability** | View whether a book is available, borrowed, or overdue. |
| **Borrowing Management** | Record and manage book borrowing transactions. |
| **Return Management** | Record returned books and update their availability. |
| **Borrower Management** | Store and manage student, teacher, and staff information. |
| **Due Date Tracking** | Monitor borrowing due dates and identify overdue books. |
| **Transaction Records** | Keep organized records of borrowing and returning activities. |
| **User-Friendly Interface** | Simple and easy-to-use console interface for librarians and library users. |

## 🧠 OOP Concepts Applied

| OOP Concept | How It Is Used |
|---|---|
| **Classes and Objects** | Classes represent important parts of the system such as `Book`, `User`, `Transaction`, and `Library`. Objects represent individual books, users, and transactions. |
| **Methods** | Perform specific actions such as `borrowBook()`, `returnBook()`, `searchBook()`, `addBook()`, and `displayBooks()`. |
| **Encapsulation** | Book information and borrower details are kept `private`, accessed through getters and setters. |
| **Inheritance** | A general `User` class is inherited by user types such as `Student`, `Teacher`, and `Librarian`, sharing common properties and behaviors. |
| **Polymorphism** | Different user types have their own versions of methods such as `displayUserInfo()`. |
| **Abstraction** | Abstract classes or methods define common functions (e.g., borrowing and returning) while hiding implementation details. |
| **Exception Handling** | Errors are handled with exceptions and validation checks, such as rejecting a duplicate book ID (`IllegalArgumentException`) and blocking the deletion of a book that is currently borrowed. |
| **Arrays / Data Handling** | Lists (`ArrayList`) store and manage the collections of books, users, and transactions. |

## 🗂️ Project Structure

```text
LibraLink/
├── src/
│   ├── classes/
│   │   ├── book.java           # Book records and availability
│   │   ├── library.java        # Library operations and record management
│   │   ├── transaction.java    # Borrowing and returning transactions
│   │   └── user.java           # Users of the system
│   ├── util/
│   │   └── errorhandler.java   # Error handling utility
│   └── LibraLink.java          # Main class (entry point and main menu)
├── .gitignore
└── README.md
```

## 🧩 Classes

| Class | Purpose | Main Attributes | Main Methods |
|---|---|---|---|
| **LibraLink** | Main class. Starts the program and displays the main menu. | – | `main()` |
| **Book** | Represents a library book and manages its information and availability. | `bookId`, `title`, `author`, `category`, `status` | `addBook()`, `updateBook()`, `deleteBook()`, `displayBook()`, `checkAvailability()` |
| **Transaction** | Records and manages book borrowing and returning activities. | `transactionId`, `bookId`, `userId`, `borrowDate`, `dueDate`, `returnDate`, `status` | `createTransaction()`, `returnBook()`, `checkDueDate()`, `displayTransaction()` |
| **User** | Represents students, teachers, staff, and librarians who use the system. | `userId`, `name`, `role`, `contactInfo` | `displayUserInfo()`, `borrowBook()`, `returnBook()`, `manageBooks()` |
| **Library** | Manages the collection of books, users, and transactions. Sets a 7-day loan period. | `books`, `users`, `transactions`, `nextTransactionNumber`, `LOAN_PERIOD_DAYS` | `addBook()`, `findBook()`, `deleteBook()` |
| **ErrorHandler** | Utility class for error handling and input validation. | – | Error handling and validation methods |

## 🔄 Program Flow

```text
Start
  ↓
Main Menu
  ↓
Select Operation
  ├── Book Management
  │     Add / Update / Delete / View Book → Validate Input → Display Result
  │
  ├── Search Book
  │     Enter Title / Author / Category / Book ID → Search Records
  │     → Display Book Details and Availability
  │
  ├── Borrow Book
  │     Enter Borrower Information → Enter Book ID → Check Book Availability
  │     ├── Not available → Display "Book Not Available"
  │     └── Available → Record Borrowing Transaction → Set Due Date
  │                    → Update Book Status → Display Confirmation
  │
  ├── Return Book
  │     Enter Book ID / Borrower Information → Validate Borrowing Record
  │     → Check Due Date → Record Return → Update Book Availability
  │     → Display Return Confirmation
  │
  ├── Borrower Management
  │     Add / Update / View Borrower → Validate Input → Display Result
  │
  └── View Transactions
        Display Borrowing and Returning Records
        → Check Due Dates / Overdue Books → Display Results
  ↓
Return to Main Menu
  ↓
Exit
  ↓
End
```

## 🖥️ Sample Console Output

**Main Menu**
```text
========================================
         LIBRALINK LIBRARY SYSTEM
    Smart Library Book Borrowing System
========================================

[1] Book Management
[2] Search Book
[3] Borrow Book
[4] Return Book
[5] Borrower Management
[6] View Transactions
[7] Exit

Enter your choice:
```

**Search Book**
```text
----------------------------------------
               SEARCH BOOK
----------------------------------------
Enter book title, author, category,
or book ID: Object-Oriented Programming

Search Results:

Book ID  : B001
Title    : Object-Oriented Programming
Author   : Robert Lafore
Category : Programming
Status   : Available

----------------------------------------
Enter 0 to return to Main Menu: 0
```

**Borrow Book**
```text
========================================
               BORROW BOOK
========================================

Enter Borrower ID: U001
Enter Book ID: B001

Checking book availability...

Book: Object-Oriented Programming
Status: Available

Borrow Date: 10/08/2026
Due Date   : 10/15/2026

Borrowing successful!
Transaction recorded successfully.

----------------------------------------
Returning to Main Menu...
----------------------------------------
```

**Return Book**
```text
========================================
               RETURN BOOK
========================================

Enter Borrower ID: U001
Enter Book ID: B001

Transaction found.
Book: Object-Oriented Programming
Borrower: Juan Dela Cruz

Checking due date...

Book returned successfully!
Book status updated to: Available

----------------------------------------
Returning to Main Menu...
----------------------------------------
```

**Transaction Records**
```text
========================================
           TRANSACTION RECORDS
========================================

Transaction ID : T001
Borrower ID    : U001
Borrower Name  : Juan Dela Cruz
Book ID        : B001
Book Title     : Object-Oriented Programming
Borrow Date    : 10/08/2026
Due Date       : 10/15/2026
Return Date    : 10/12/2026
Status         : Returned

========================================
Thank you for using LibraLink!
========================================
```

## 🚀 Getting Started

### Requirements
- [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/) 17 or later
- [Git](https://git-scm.com/downloads)
- [Visual Studio Code](https://code.visualstudio.com/) with the *Extension Pack for Java*

### 1. Clone the repository
```bash
git clone https://github.com/ralphbituin/LibraLink.git
cd LibraLink
```

### 2. Run the program (VS Code)
1. Open the `LibraLink` folder in VS Code (**File → Open Folder**) and click **Trust** if asked.
2. Open `src/LibraLink.java`.
3. Click **Run** above the `main` method (or press `F5`).
4. Use the menu numbers in the terminal to interact with the system.

## 📅 Development Schedule

| Week | Activity | Expected Output |
|---|---|---|
| Week 1 | Planning and requirements | Project proposal |
| Week 2 | System and class design | Class/UML diagram |
| Week 3 | Initial coding | Basic classes |
| Week 4–5 | Feature development | Working features |
| Week 6 | OOP implementation | Completed OOP features |
| Week 7 | Testing and debugging | Tested application |
| Week 8 | Documentation and presentation | Final project |

## 🚫 Project Limitations

The following are **not** included in this project:

- Online payment or fine payment processing
- Online book reservation
- E-book or digital book access
- Mobile application version
- Email or SMS notifications
- Barcode or QR code scanning
- Integration with external library systems
- Automatic book recommendation system
- Online account registration and authentication
- Real-time synchronization with other libraries

## 🤝 Team

**Team Name:** DINURUBONG KULTO  |  **Team Number:** 11  |  **Section:** BSIT 2105

| Name | SR-Code | GitHub | Role |
|---|---|---|---|
| Acuña, Chrismar C. | 25-03848 | [@CodeWithChrismar](https://github.com/CodeWithChrismar) | Main Programmer |
| Bituin, Ralph Ivan I. | 25-05976 | [@ralphbituin](https://github.com/ralphbituin) | System Architect / Documentor |
| Cabodil, Marc Adrian M. | 25-07952 | [@MarcCabodil](https://github.com/MarcCabodil) | Documentor |

**Instructor:** Ms. Fatima Marie P. Agdon, MSCS

---

<p align="center"><i>Leading Innovations, Transforming Lives, Building the Nation</i></p>