# Online Exam System 📝💻

Online Exam System is a desktop-based examination management application
developed in Java using Swing.  
The project provides a complete quiz lifecycle including user authentication,
quiz creation, quiz participation, and result evaluation.

This project was developed as part of a Java Object-Oriented Programming (OOP)
laboratory/module.

---

## 🎯 Project Purpose
The main goal of this project is to design and implement a modular and
object-oriented exam system where different users can create, join, and manage
online quizzes.

The project focuses on:
- Applying OOP principles correctly
- Designing a multi-panel GUI application
- Managing data persistence using file-based storage
- Creating a scalable and maintainable architecture

---

## ✨ Features
- User login and account creation
- Quiz creation with titles and multiple questions
- Joining quizzes using quiz IDs
- Answering questions through a graphical interface
- Viewing quiz results
- File-based data storage for quizzes and users

---

## 🧠 Object-Oriented Programming Concepts Used

### Inheritance
- Common behaviors are structured through base classes.
- GUI components extend Swing classes such as `JPanel` and `JFrame`.

### Polymorphism
- Different panels handle user interactions independently.
- Panels are switched dynamically using a central frame.

### Encapsulation
- Application data and logic are managed through dedicated classes
  such as `AppContext`.
- Internal states are accessed and modified via controlled methods.

### Composition
- The main application frame contains multiple panels
  (LoginPanel, MenuPanel, CreateQuizPanel, etc.).
- Panels are combined to form the complete application flow.

### Separation of Concerns
- GUI, application logic, and data handling are clearly separated.
- Each class has a single responsibility.

---

## 🗂️ Project Structure
```text
OnlineExam/
├── quizdata/        → Stored quiz files
├── userdata/        → Stored user data
├── AppContext.java  → Shared application state
├── Main.java        → Application entry point
├── MainFrame.java   → Main window and navigation
├── LoginPanel.java
├── MenuPanel.java
├── CreateQuizTitlePanel.java
├── CreateQuizQuestionsPanel.java
├── JoinByIdPanel.java
├── EditorListPanel.java
├── Question.java
└── Node.java
