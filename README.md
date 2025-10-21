# Student Record Management System

A simple CLI-based CRUD (Create, Read, Update, Delete) system for managing student records built with Java.

## Features

- **Add Student**: Create new student records with auto-generated IDs
- **View All Students**: Display all student records in a formatted table
- **View Student by ID**: Search and display a specific student's details
- **Update Student**: Modify student name, marks, or both
- **Delete Student**: Remove student records with confirmation prompt

## Technologies Used

- **Language**: Java (JDK 8 or higher)
- **IDE**: VS Code / IntelliJ IDEA Community Edition
- **Data Structure**: ArrayList for in-memory storage
- **Input Handling**: Scanner class


## Installation & Setup

### Prerequisites
- Java Development Kit (JDK) 8 or higher installed
- Command line access or IDE (VS Code/IntelliJ)

### Steps to Run

**Option 1: Using Command Line**

1. **Save the file**
   ```bash
   # Save as StudentRecordManagementSystem.java
   ```

2. **Compile the program**
   ```bash
   javac StudentRecordManagementSystem.java
   ```

3. **Run the program**
   ```bash
   java StudentRecordManagementSystem
   ```

**Option 2: Using VS Code**

1. Install Java Extension Pack
2. Open the project folder
3. Right-click on `StudentRecordManagementSystem.java`
4. Select "Run Java"

**Option 3: Using IntelliJ IDEA**

1. Create a new Java project
2. Add the `.java` file to the `src` folder
3. Right-click and select "Run 'StudentRecordManagementSystem.main()'"

## 📖 How to Use

### Main Menu Options

When you run the program, you'll see the following menu:

```
===  STUDENT RECORD MANAGEMENT SYSTEM  ===

Press 1 to Add New Student
Press 2 to View All Students
Press 3 to View Student by ID
Press 4 to Update Student
Press 5 to Delete Student
Press 0 to Exit
```

### Operations Guide

#### 1. Add New Student
- Select option `1`
- Enter student name
- Enter marks (0-100)
- Student ID is auto-generated

#### 2. View All Students
- Select option `2`
- Displays all students in formatted list
- Shows total count

#### 3. View Student by ID
- Select option `3`
- Enter the student ID
- Displays student details if found

#### 4. Update Student
- Select option `4`
- Enter student ID
- Choose what to update:
  - `1` - Update name only
  - `2` - Update marks only
  - `3` - Update both

#### 5. Delete Student
- Select option `5`
- Enter student ID
- Confirm deletion (type "yes" or "no")

#### 6. Exit
- Select option `0`
- Exits the program
