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
| **Book Search** | Search for books by title, author, category, or book ID using one keyword. |
| **Book Availability** | View whether a book is available or borrowed; overdue returns are flagged in transaction records. |
| **Borrowing Management** | Record and manage book borrowing transactions. |
| **Return Management** | Record returned books and update their availability. |
| **Borrower Management** | Store and manage student, teacher, staff, and librarian information. |
| **Due Date Tracking** | Apply a 7-day loan period and mark unreturned books as overdue. |
| **Transaction Records** | Keep organized records of borrowing and returning activities with borrower and book names. |
| **Input Validation** | Reject empty input, non-numeric choices, and out-of-range values; ask again instead of crashing. |
| **User-Friendly Interface** | Simple and easy-to-use console interface for librarians and library users. |

## 🧠 OOP Concepts Applied

| OOP Concept | How It Is Used |
|---|---|
| **Classes and Objects** | Classes represent important parts of the system such as `book`, `user`, `transaction`, and `library`. Objects represent individual books, users, and transactions. |
| **Methods** | Perform specific actions such as `borrowBook()`, `returnBook()`, `searchBooks()`, `addBook()`, and `displayTransactions()`. |
| **Encapsulation** | Book information and borrower details are kept `private`, accessed through getters and setters. |
| **Inheritance** | The abstract `user` class is extended by `Student`, `Teacher`, `Staff`, and `Librarian`, sharing common properties and behaviors. |
| **Polymorphism** | Each user type overrides `getRole()`, so `displayUserInfo()` prints the correct role for the actual object. |
| **Abstraction** | The abstract `user` class defines common user data and declares `getRole()` without providing an implementation. |
| **Exception Handling** | Validation errors use `IllegalArgumentException` (duplicate IDs, unknown borrowers/books) and `IllegalStateException` (borrowing an unavailable book, no active borrowing record). The `errorhandler` utility handles invalid console input. |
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
| **LibraLink** | Main class. Starts the program, seeds sample data, and displays the menus. | – | `main()`, `bookMenu()`, `searchBooks()`, `borrowBook()`, `returnBook()`, `borrowerMenu()` |
| **book** | Represents a library book and manages its information and availability. | `bookId`, `title`, `author`, `category`, `available` | `getBookId()`, `getTitle()`, `isAvailable()`, `setTitle()`, `setAvailable()`, `displayBook()` |
| **transaction** | Records a single borrow/return activity and computes overdue status. | `transactionId`, `bookId`, `userId`, `borrowDate`, `dueDate`, `returnDate` | `getTransactionId()`, `getBookId()`, `getUserId()`, `markReturned()`, `isReturned()`, `isOverdue()`, `getDaysOverdue()`, `displayTransaction()` |
| **user** (abstract) | Base class for everyone who uses the system. | `userId`, `name`, `contactInfo` | `getUserId()`, `getName()`, `getRole()` *(abstract)*, `displayUserInfo()` |
| ↳ **Student / Teacher / Staff / Librarian** | Concrete user types stored as nested static classes inside `user`. | Inherited from `user` | Each overrides `getRole()` |
| **library** | Manages the collections of books, users, and transactions. Sets a 7-day loan period. | `books`, `users`, `transactions`, `nextTransactionNumber`, `LOAN_PERIOD_DAYS` | `addBook()`, `findBook()`, `deleteBook()`, `displayBooks()`, `searchBooks()`, `addUser()`, `findUser()`, `displayUsers()`, `borrowBook()`, `returnBook()`, `displayTransactions()` |
| **errorhandler** | Utility class for console input and consistent messages. | – | `readText()`, `readInt()`, `readInt(min, max)`, `error()`, `success()` |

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
  │     Enter Keyword → Search Book ID / Title / Author / Category
  │     → Display Book Details and Availability
  │
  ├── Borrow Book
  │     Enter Borrower ID → Enter Book ID → Check Book Availability
  │     ├── Not available → Display "Book Not Available"
  │     └── Available → Record Borrowing Transaction → Set Due Date (7 days)
  │                    → Update Book Status → Display Confirmation
  │
  ├── Return Book
  │     Enter Borrower ID + Book ID → Find Active Borrowing Record
  │     → Record Return Date → Update Book Availability
  │     → Display Return Confirmation (and late days, if overdue)
  │
  ├── Borrower Management
  │     Add / View / Search Borrower → Validate Input → Display Result
  │
  └── View Transactions
        Display Borrowing and Returning Records
        → Show Status per Transaction (Borrowed / Returned / Overdue)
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
or book ID: Java

Search Results:

Book ID  : B003
Title    : Introduction to Java
Author   : Herbert Schildt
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

Book: Noli Me Tangere
Status: Available

Borrow Date: 11/30/2026
Due Date   : 12/07/2026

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
Book: Noli Me Tangere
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
Book Title     : Noli Me Tangere
Borrow Date    : 11/30/2026
Due Date       : 12/07/2026
Return Date    : 12/03/2026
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

### 3. Run from the terminal
From the project root:
```bash
javac -d out src/LibraLink.java src/classes/book.java src/classes/library.java src/classes/transaction.java src/classes/user.java src/util/errorhandler.java
java -cp out src.LibraLink
```

Compiled files go to `out/`, which is excluded by `.gitignore`.

> **Try it right away:** the program starts with sample books (`B001`–`B004`) and users (`U001`–`U004`), so you can search, borrow, and return without adding records first.
>
> Invalid input (empty text, letters for menu numbers, or out-of-range choices) is rejected and the program asks again.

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