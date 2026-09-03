# 🎓 CampusCore — University Management System

> A modern **JavaFX-based University Management System** designed to provide a centralized platform for managing students, teachers, courses, departments, schedules, campus information, and user profiles.

[![Language](https://img.shields.io/badge/Language-Java-orange.svg)](https://www.java.com/)
[![Framework](https://img.shields.io/badge/Framework-JavaFX-blue.svg)](https://openjfx.io/)
[![UI](https://img.shields.io/badge/UI-Desktop%20Application-purple.svg)](#)
[![Project](https://img.shields.io/badge/Project-University%20Management%20System-success.svg)](#)
[![Status](https://img.shields.io/badge/Status-Educational%20Project-orange.svg)](#)

---

## 📌 Overview

**CampusCore** is a desktop-based **University Management System** developed in Java using **JavaFX**.

The system is designed to bring multiple academic management activities into a single user-friendly interface. It provides dedicated modules for managing **students, teachers, courses, departments, schedules, campus information, and user profiles**.

The application follows a structured model/view approach, separating data models from their corresponding JavaFX views. The project contains dedicated classes for entities such as `Student`, `Teacher`, `Course`, `Department`, `Schedule`, and `User`, alongside dedicated UI components.

---

## 🎯 Project Vision

The goal of CampusCore is to provide a centralized digital environment where university-related information can be organized and accessed through an intuitive desktop interface.

Instead of maintaining separate systems for different academic operations, CampusCore brings essential university management functionality together under one dashboard.

---

## ✨ Key Features

### 🔐 Role-Based Login

The application provides a login interface where users enter:

* Username
* Password
* User role

Available roles include:

* 👨‍💼 Administrator
* 👨‍🏫 Teacher
* 🎓 Student

The login screen also includes password visibility controls and input validation.

---

### 📊 Centralized Dashboard

After login, users are taken to the main **CampusCore dashboard**, which acts as the central navigation point for the system.

The dashboard provides navigation to:

* Dashboard
* Students
* Teachers
* Courses
* Departments
* Schedule
* Campus Map
* Profile

It also includes the current user's name and role along with a logout option.

---

### 🎓 Student Management

The system contains a dedicated student model and interface for handling student information.

Student records include:

* Student ID
* Name
* Email
* Phone

The `Student` model uses JavaFX properties for UI-friendly data binding.

---

### 👨‍🏫 Teacher Management

A dedicated teacher module provides a structured area for working with teacher-related information.

---

### 📚 Course Management

The system includes a dedicated course model and view, allowing academic course information to be organized within the application.

---

### 🏢 Department Management

Departments have their own model and UI module, allowing university departments to be represented separately from other academic entities.

---

### 🗓️ Schedule Management

CampusCore includes a dedicated schedule module for organizing academic scheduling information.

---

### 🗺️ Campus Map

The dashboard includes a dedicated **Campus Map** section, providing a centralized place for campus-related visual information.

---

### 👤 User Profile

The system includes a profile section connected to the currently logged-in user and their selected role.

---

### 🎨 Modern JavaFX Interface

The application focuses heavily on desktop UI presentation.

The interface includes:

* Background imagery
* Custom navigation bar
* Styled forms
* Rounded UI components
* Hover effects
* Drop shadows
* Transparent overlays
* Animated dashboard background
* Responsive layout bindings

The dashboard also includes a subtle background zoom animation implemented using JavaFX `Timeline`.

---

## 🧱 Architecture

CampusCore is organized around separate **data models and UI views**.

```text
                         ┌──────────────────────┐
                         │      Main.java       │
                         │   Application Entry  │
                         └──────────┬───────────┘
                                    │
                                    ▼
                         ┌──────────────────────┐
                         │      Login UI        │
                         │ Username / Password  │
                         │       / Role         │
                         └──────────┬───────────┘
                                    │
                                    ▼
                         ┌──────────────────────┐
                         │      Dashboard       │
                         └──────────┬───────────┘
                                    │
          ┌─────────────┬───────────┼────────────┬──────────────┐
          ▼             ▼           ▼            ▼              ▼
     Students       Teachers     Courses    Departments      Schedule
          │             │           │            │              │
          ▼             ▼           ▼            ▼              ▼
     Student.java   Teacher.java Course.java Department.java Schedule.java

                                    │
                     ┌──────────────┴──────────────┐
                     ▼                             ▼
                Campus Map                      Profile
```

The repository contains dedicated model/view classes such as `Student` / `StudentView`, `Teacher` / `TeacherView`, `Course` / `CourseView`, `Department` / `DepartmentView`, and `Schedule` / `ScheduleView`.

---

## 🛠️ Technology Stack

| Technology            | Purpose                                |
| --------------------- | -------------------------------------- |
| **Java**              | Core programming language              |
| **JavaFX**            | Desktop graphical user interface       |
| **JavaFX Controls**   | Buttons, forms, tables, labels, etc.   |
| **JavaFX Layouts**    | Application interface structure        |
| **JavaFX Properties** | UI-friendly model data                 |
| **Git & GitHub**      | Version control and project management |

The source code imports JavaFX application, scene, control, layout, image, animation, and property APIs.

---

## 🧠 Object-Oriented Programming Concepts

CampusCore provides practical implementation of several important **Object-Oriented Programming** concepts.

### Classes & Objects

Separate classes represent different university entities and UI components.

### Encapsulation

Entity information is maintained inside dedicated classes with controlled access through methods and properties.

### Abstraction

The application separates data models from UI implementation, making the overall system easier to organize and extend.

### Composition

The dashboard combines multiple independent views to create one integrated management system.

### JavaFX Properties

The project uses JavaFX property classes such as `SimpleStringProperty` to make model data compatible with JavaFX UI components and binding.

---

## 📂 Project Structure

```text
Project-Improved-/
│
├── Main.java
│
├── Dashboard.java
│
├── User.java
├── Profile.java
├── ProfileView.java
│
├── Student.java
├── StudentView.java
│
├── Teacher.java
├── TeacherView.java
│
├── Course.java
├── CourseView.java
│
├── Department.java
├── DepartmentView.java
│
├── Schedule.java
├── ScheduleView.java
│
├── CampusMapView.java
│
├── README.md
└── .gitignore
```

The current repository contains the Java source files listed above, along with the README and `.gitignore`.

---

## 🚀 Getting Started

### Prerequisites

Before running CampusCore, make sure you have:

* **JDK 17+** recommended
* **JavaFX SDK**
* An IDE such as:

  * IntelliJ IDEA
  * Eclipse
  * Visual Studio Code
  * NetBeans

You will need to configure JavaFX modules correctly for your chosen development environment.

---

## 📥 Clone the Repository

```bash
git clone https://github.com/muffasernaeem302/Project-Improved-.git
```

Then:

```bash
cd Project-Improved-
```

---

## ▶️ Running the Application

The application starts from:

```text
Main.java
```

The `Main` class extends JavaFX's `Application` class and launches the login interface.

After configuring JavaFX:

1. Open the project in your IDE.
2. Configure the JavaFX SDK.
3. Add the required JavaFX modules.
4. Set `Main.java` as the main class.
5. Build the project.
6. Run the application.

---

## 🖥️ Application Flow

```text
Launch Application
        │
        ▼
   Login Screen
        │
        ├── Username
        ├── Password
        └── Role
        │
        ▼
    Validation
        │
        ▼
     Dashboard
        │
        ├── Students
        ├── Teachers
        ├── Courses
        ├── Departments
        ├── Schedule
        ├── Campus Map
        └── Profile
        │
        ▼
      Logout
```

---

## 🎨 User Interface

The project places significant emphasis on creating a polished desktop experience.

The login screen uses a styled card-based layout with a background image, overlay, rounded borders, shadows, custom typography, and interactive controls.

The dashboard similarly uses a custom navigation bar, background imagery, animated visual effects, and dedicated content areas for each module.

---

## 🎯 Project Objectives

The project was developed to:

* Apply Java OOP concepts in a practical application.
* Develop a complete JavaFX desktop system.
* Practice designing multi-screen graphical interfaces.
* Understand model and view separation.
* Work with JavaFX controls and layouts.
* Implement role-based application flow.
* Improve software architecture and code organization.
* Develop a realistic university management use case.
* Strengthen debugging and problem-solving skills.

---

## 📚 Learning Outcomes

Through this project, I gained practical experience with:

* Java application development
* Object-Oriented Programming
* JavaFX GUI development
* Event-driven programming
* UI component styling
* JavaFX properties
* Model/view separation
* Application navigation
* Form validation
* Managing multiple related entities
* Desktop application architecture

---

## 🔮 Future Improvements

CampusCore can be further developed into a complete university information platform.

### 🗄️ Database Integration

Integrate MySQL, PostgreSQL, or another database to provide persistent storage.

### 🔐 Authentication & Authorization

Implement secure authentication with proper password hashing and permissions for:

* Administrators
* Teachers
* Students

### 📊 Advanced Dashboard

Add real-time statistics such as:

* Total students
* Total teachers
* Active courses
* Departments
* Upcoming classes

### 📝 Academic Management

Expand functionality for:

* Enrollment
* Attendance
* Grades
* Assignments
* Examinations
* Transcripts

### 📅 Advanced Scheduling

Add:

* Calendar views
* Room allocation
* Teacher availability
* Conflict detection

### 🗺️ Interactive Campus Map

Turn the campus map into an interactive navigation system with searchable buildings and facilities.

### ☁️ Backend Integration

A future version could connect the JavaFX frontend to a REST API and centralized backend.

---

## 🧪 Project Status

**Status:** Active Educational / Development Project

The current implementation provides the foundation of a multi-module university management desktop application with JavaFX-based authentication, dashboard navigation, academic entities, scheduling, campus mapping, and profile management.

---

## 🤝 Contributing

Contributions, suggestions, and improvements are welcome.

### Contribution Workflow

```text
Fork
  ↓
Create Feature Branch
  ↓
Make Changes
  ↓
Test
  ↓
Commit
  ↓
Push
  ↓
Pull Request
```

---

## 👨‍💻 Author

### Muhammad Muffasar Naeem

**Computer Science Student**
COMSATS University Islamabad — Lahore Campus

GitHub:
https://github.com/muffasernaeem302

---

## 📄 License

This project is intended primarily for **educational and learning purposes**.

---

## ⭐ Support

If you find this project useful or interesting, consider giving the repository a ⭐ on GitHub.

**Repository:**
https://github.com/muffasernaeem302/Project-Improved-

