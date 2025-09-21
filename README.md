# 📚 Library Management System (Java + Swing + SQLite)

This is a simple **Library Management System** built using:
- Java (Swing for GUI)
- JDBC (with SQLite as the database)
- Maven for project management

---

## ✨ Features
- Add new books
- View all books
- Search books (by ID, title, author)
- Issue books to students
- Return books
- View issued books (track who has what)

---

## 🛠️ Requirements
- Java 17+ (or compatible JDK)
- Maven 3+
- SQLite (optional: [DB Browser for SQLite](https://sqlitebrowser.org/) for inspection)

---

## 🚀 Getting Started

1. clone

git clone https://github.com/milkandvodka/library-management.git
cd library-management

2. Build with Maven
mvn clean install

3. Run the application
mvn exec:java -Dexec.mainClass="com.library.LibraryApp"