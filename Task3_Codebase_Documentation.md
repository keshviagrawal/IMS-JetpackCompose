# Task 3 Codebase Documentation

## Overview
IMS is an Android app built with `Kotlin`, `Jetpack Compose`, `Navigation Compose`, and `Room`.

- Mandatory module: `Dashboard`
- Chosen modules: `Human Resources` and `Attendance`
- Data source: local `Room` database through `AppRepository`
- Build identifier: `BuildConfig.APP_IDENTIFIER`

## Main Files
- `app/src/main/java/com/ims/prototype/ImsApp.kt`
  App entry and navigation graph.
- `app/src/main/java/com/ims/prototype/data/`
  Room database, DAO, entities, repository, and seed data.
- `app/src/main/java/com/ims/prototype/model/`
  Domain models and enums.
- `app/src/main/java/com/ims/prototype/ui/screens/`
  Compose screens for login, dashboard, HR, attendance, settings, management, and stubs.

## Implemented Features

### Dashboard
- Role-based quick actions
- Search bar for navigation and user lookup
- Settings and logout
- Stub navigation for non-implemented modules

### Human Resources
- Employee directory and onboarding
- Leave application
- Two-step teacher leave approval: `HR -> Admin`
- HR leave approval by `Admin`
- HR generates teacher payslips
- Admin approves or rejects generated payslips
- Teachers can view approved payslips only

### Attendance
- Teacher selects batch, subject, and date
- First-time attendance shows `Mark Attendance`
- Existing attendance shows `Review & Update Attendance`
- Notes/remarks supported per student
- Student attendance view with subject and period filters
- Admin/HR view-only attendance reports

## Data Layer
`AppRepository` is the single access layer used by the UI.

Main stored data:
- `users`
- `batches`
- `subjects`
- `leave_requests`
- `payslips`
- `attendance_records`

Seed data is inserted only for first database creation.

## Navigation Summary
- `Login -> Dashboard`
- `Dashboard -> HR / Attendance / Settings / Management / Stub screens`
- Logout clears the back stack and returns to `Login`

## Role Summary
- `STUDENT`: view own attendance
- `TEACHER`: mark/update attendance, apply leave, view approved payslips
- `HR_MANAGER`: employee directory, approve teacher leave first level, generate teacher payslips
- `ADMIN`: final leave approval, payslip approval, data management

## Run
1. Run `./gradlew installDebug`
2. Launch the app on emulator/device
3. Login using seeded users

## Notes
- Password is currently not validated.
- Unselected modules are intentionally routed to stub screens.
