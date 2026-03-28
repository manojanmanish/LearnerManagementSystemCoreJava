# LearnTrack - Student & Course Management System

A console-based Student, Course, and Enrollment Management System built with **core Java** (JDK 17+).

## 📚 Learning Objectives

This project demonstrates the following:
- **OOP Principles**: Inheritance, abstraction, polymorphism
- **Collections**: ArrayList for data storage
- **Design Patterns**: Service layer, repository pattern
- **Exception Handling**: Custom error handling in workflows
- **Java Fundamentals**: Data types, conditionals, loops, user input
- **Static Utilities**: Unique ID generation

## 🏗️ Project Architecture

### Class Diagram

```mermaid
classDiagram
    class Person {
        <<abstract>>
        -id: String
        -firstName: String
        -lastName: String
        -email: String
        +getId() String
        +setId(String) void
        +displayDetails()* void
    }
    
    class Student {
        -active: Boolean
        -batch: String
        +activatePerson() void
        +displayDetails() void
    }
    
    class Instructor {
        -expertise: String
        +displayDetails() void
    }
    
    class Course {
        -id: String
        -name: String
        -instructorId: String
        -description: String
        -maxCapacity: Integer
        -enrolledCount: Integer
    }
    
    class Enrollment {
        -id: String
        -studentId: String
        -courseId: String
        -enrollmentDate: String
        -status: EnrollStatus
    }
    
    class EnrollStatus {
        <<enum>>
        ACTIVE
        INACTIVE
    }
    
    class idGenerator {
        <<utility>>
        +generateId(prefix: String) String
    }
    
    Person <|-- Student
    Person <|-- Instructor
    Course --> Instructor
    Enrollment --> Student
    Enrollment --> Course
    Enrollment --> EnrollStatus
```

### Package Structure

```
src/main/java/com/airtribe/learntrack/
├── LtsApplication.java          # Main entry point
├── Repository/                  # Data models
│   ├── Person.java             # Abstract base class
│   ├── Student.java            # Student model
│   ├── Instructor.java         # Instructor model
│   ├── Course.java             # Course model
│   └── Enrollment.java         # Enrollment model
├── Service/                     # Business logic
│   ├── StudentService.java     # Student operations
│   ├── InstructorService.java  # Instructor operations
│   ├── CourseService.java      # Course operations
│   ├── EnrollmentService.java  # Enrollment operations
│   └── LtsService.java         # Main menu workflow
├── enums/
│   ├── Expertise.java          # Instructor expertise types
│   └── EnrollStatus.java       # Enrollment status
├── exception/
│   └── ExceptionHandler.java   # Error handling utility
└── util/
    └── idGenerator.java        # Unique ID generation
```

## 🚀 Getting Started

### Prerequisites
- **JDK 17** or higher
- Maven 3.6+ (optional, for building)

### Compile and Run

#### Using Direct Javac (Recommended for Learning)
```powershell
Set-Location "D:\JavaUpskilling\Projects\Assignment1\javaA1"
if (Test-Path "out") { Remove-Item -Recurse -Force "out" }
New-Item -ItemType Directory -Path "out" | Out-Null
$files = Get-ChildItem -Recurse -Path "src\main\java" -Filter "*.java" | ForEach-Object { $_.FullName }
javac -d "out" $files
java -cp "out" com.airtribe.learntrack.LtsApplication
```

#### Using Maven
```powershell
mvn clean compile
mvn exec:java -Dexec.mainClass="com.airtribe.learntrack.LtsApplication"
```

## 📖 Features

- ✅ **Student Management** - Create, activate, and view student profiles
- ✅ **Instructor Management** - Add instructors with expertise tracking
- ✅ **Course Management** - Create courses with capacity limits
- ✅ **Enrollment System** - Enroll students in courses with status tracking
- ✅ **Unique ID Generation** - Automatic ID prefixing (STU, INS, CRS, ENR)
- ✅ **Interactive Menu** - User-friendly console interface

## 📄 Documentation

- `docs/Setup_Instructions.md` - Detailed setup guide
- `docs/JVM_Basics.md` - JVM concepts and configuration
- `docs/Design_Notes.md` - Architecture and design decisions
- `docs/Requirements_Audit.md` - Project requirements checklist

