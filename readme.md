# IMS Prototype

An Android-based Institute Management System prototype built with Kotlin, Jetpack Compose, Navigation Compose, and Room. This project was developed as Assignment 3 and focuses on a role-based academic management experience with a working dashboard, HR workflows, attendance tracking, and admin data management.

## Overview

The app simulates a small institutional ERP where different users see different capabilities based on their role:

- `ADMIN`
- `HR_MANAGER`
- `TEACHER`
- `STUDENT`

The implementation includes:

- A role-aware dashboard with search and quick actions
- A complete HR workflow for leave requests and payslip approvals
- An attendance module for teachers, students, and reporting roles
- Local persistence using Room with seeded demo data on first launch
- Admin CRUD support for users, batches, and subjects

## Implemented Modules

### 1. Dashboard

- Role-based home screen and quick actions
- Search across actions and users
- Profile/settings access
- Logout flow
- Stub navigation for non-selected modules

### 2. Human Resources

- Employee directory
- Employee onboarding
- Leave application for teachers and HR
- Two-level leave approval flow:
  `PENDING -> HR_APPROVED -> APPROVED`
- Rejection with remarks
- Payslip generation by HR
- Payslip approval or rejection by Admin
- Approved payslip viewing for teachers

### 3. Attendance

- Teachers can mark or update attendance by batch, subject, and date
- Present, absent, and late statuses are supported
- Optional per-student notes
- Students can view their own attendance summary and records
- Admin and HR can view attendance reports in read-only mode

### 4. Data Management

- Admin-only management screen
- Add, edit, and delete users
- Add, edit, and delete batches
- Add, edit, and delete subjects

## Tech Stack

- `Kotlin`
- `Jetpack Compose`
- `Material 3`
- `Navigation Compose`
- `Room (SQLite)`
- `StateFlow`
- `Gradle Kotlin DSL`

## Architecture

The app follows a simple reactive architecture centered around a single repository:

`Compose UI -> AppRepository -> AppDao -> Room Database`

Key points:

- `AppRepository` is the main data access layer used by the UI
- Room provides local persistence through SQLite
- `StateFlow` keeps the UI reactive to data updates
- Seed data is inserted only on first launch when the database is empty

For a deeper breakdown, see:

- [Architecture Notes](docs/ARCHITECTURE.md)
- [Module Documentation](docs/MODULES.md)
- [Setup Guide](docs/SETUP.md)
- [Task 3 Codebase Documentation](Task3_Codebase_Documentation.md)

## Project Structure

```text
app/src/main/java/com/ims/prototype/
├── data/          # Room database, DAO, repository, seed data
├── model/         # Domain models and enums
├── navigation/    # Navigation routes
├── ui/screens/    # Compose screens
├── ui/theme/      # Theme, colors, typography
├── ImsApp.kt      # Root composable and NavHost
└── MainActivity.kt
```

## Getting Started

### Prerequisites

- Android Studio Hedgehog or later
- JDK 17+
- Android SDK 34+
- Emulator or Android device

### Run the Project

1. Open the project in Android Studio.
2. Let Gradle sync complete.
3. Start an emulator or connect a device.
4. Run the `app` configuration.

You can also build from terminal with:

```bash
./gradlew assembleDebug
```

## Demo Login Credentials

All seeded users use the default password:

```text
123456
```

You can log in using either `userId` or `email`.

| Role | userId | email |
|------|--------|-------|
| Admin | `admin` | `admin@ims.edu` |
| HR Manager | `hr1` | `hr@ims.edu` |
| Teacher | `teacher1` | `keshvi@ims.edu` |
| Student | `stu1` | `stu1@ims.edu` |
| Student | `stu2` | `stu2@ims.edu` |
| Student | `stu3` | `stu3@ims.edu` |

## Seeded Academic Data

The database is preloaded on first launch with:

- Batches: `CSE 2024`, `ECE 2024`
- Subjects: `Database Management Systems (CS-101)`, `Operating Systems (CS-102)`
- Sample leave requests
- Sample payslips
- Sample attendance records

To reset the database and restore the seed data, uninstall the app and run it again.

## Build Details

- App name: `IMS Prototype`
- Package name: `com.ims.prototype`
- Min SDK: `24`
- Target SDK: `34`
- Compile SDK: `34`
- Build identifier: `2024101109.2024113018`

## Design Links

- [Low Fidelity Figma](figma_links.md)

Direct links:

- Low Fidelity: <https://www.figma.com/design/41wC7uSzhjbUo1xiO4Xi2P/Low-Fidelity?node-id=0-1&t=6ZYXhhS11fLkgYTo-1>
- High Fidelity: <https://www.figma.com/design/iXOCNnRGM9U7NP5W65Rk2u/Untitled?node-id=0-1&t=b4UOXHotWDrz6J3K-1>

## Notes

- The app uses a local Room database and does not depend on a backend server.
- Some modules are intentionally stubbed because they were outside the selected Task 3 scope.
- Data persists across app restarts.

## Future Improvements

- Add backend authentication and secure password handling
- Replace stub modules with production flows
- Add automated UI and repository tests
- Export reports and payslips as real files
- Improve validation and form error handling further
