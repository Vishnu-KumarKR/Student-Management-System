# Student Management System (Java + MongoDB)

A robust console-based application for managing student records using **Java** and **MongoDB**. Supports adding, searching, and filtering methods.

## Features
- **Add Student**: Insert new student records (Name, Email, Course, GPA).
- **View All**: List all students in the database.
- **Search**: Find students by name (supports partial matching).
- **Filter**: List all students enrolled in a specific course.
- **Delete**: Remove students by their email address.

## Technologies
- **Language**: Java (JDK 8+)
- **Database**: MongoDB (Local or Atlas)
- **Driver**: MongoDB Java Driver (Sync 4.x or 3.12+)

## Setup Instructions

### 1. Prerequisites
- Install [MongoDB Community Server](https://www.mongodb.com/try/download/community) and ensure it is running locally on port `27017`.
- Install Java JDK.

### 2. Dependencies
This project requires the **MongoDB Java Driver**. Since this is a raw Java project (no Maven/Gradle), you must download the JARs manually or convert it to a Maven project.

**Required JARs:**
1. `mongodb-driver-sync-x.x.x.jar`
2. `bson-x.x.x.jar`
3. `mongodb-driver-core-x.x.x.jar`

*Alternatively, if using an IDE like IntelliJ or Eclipse, add "org.mongodb:mongodb-driver-sync:4.10.0" from Maven Central to your project libraries.*

### 3. How to Run
#### Compiling (CLI)
Assuming you have the JARs in a `lib` folder:
```bash
javac -cp ".;lib/*" src/*.java
java -cp ".;lib/*" src.Main
```

#### Running in IDE
Open the `student-management-system` folder in your IDE, add the MongoDB library dependency, and run `src/Main.java`.

## Database Configuration
By default, the app connects to:
- **URI**: `mongodb://localhost:27017`
- **DB Name**: `student_management_db`
- **Collection**: `students`

To change this, edit `src/DBConnection.java`.
