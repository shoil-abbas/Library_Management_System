# Library Management System

## Description
A simple console-based library management system implemented in Java. This system allows users to manage books and members, including adding books, registering members, borrowing and returning books, and searching for books.

## Features
- Add new books to the library
- Register new members
- Display all books
- Display available books
- Search books by title or author
- Borrow books
- Return books

## Project Structure
- `src/`: Contains the Java source files
  - `Book.java`: Represents a book with ISBN, title, author, genre, and availability status
  - `Member.java`: Represents a library member with ID, name, contact, and borrowed books
  - `Library.java`: Manages the collection of books and members, handles operations like adding, borrowing, etc.
  - `LibrarySystem.java`: Main class with the console menu for user interaction
- `sample_data/`: Contains sample CSV files for books and members
  - `book.csv`: Sample book data
  - `member.csv`: Sample member data

## How to Run
1. Ensure you have Java installed on your system.
2. Compile the Java files:
   ```
   javac src/*.java
   ```
3. Run the application:
   ```
   java -cp . src.LibrarySystem
   ```
4. Follow the on-screen menu to interact with the system.

## Sample Data
The `sample_data` folder contains CSV files with sample data that can be used to populate the library initially. You can modify these files or add more data as needed.

## Requirements
- Java 8 or higher

## Contributing
Feel free to contribute to this project by submitting issues or pull requests.

## License
This project is open-source and available under the MIT License.
