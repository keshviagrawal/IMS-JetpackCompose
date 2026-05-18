# IMS Codebase Architecture

## Overview
The Institute Management System (IMS) is a native Android application built with **Jetpack Compose** and **Kotlin**, following the **MVVM** architecture pattern with a local **Room/SQLite** database for persistence.

## Tech Stack
- **UI Framework**: Jetpack Compose (Material 3)
- **Language**: Kotlin
- **Database**: Room (SQLite) with reactive `Flow`-based observation
- **Navigation**: Jetpack Navigation Compose
- **Architecture**: MVVM (Model → ViewModel/Repository → View)

## Data Flow
```
SeedData (first launch only)
       ↓
Room Database (SQLite)
       ↓
AppDao (queries & mutations)
       ↓
AppRepository (singleton, StateFlow-backed)
       ↓
Compose Screens (collect StateFlow)
```

All data changes go through `AppRepository → AppDao → Room`, and are automatically reflected in the UI via `StateFlow` / `collectAsState()`.

## Package Structure

```
com.ims.prototype/
├── ImsApp.kt                  # Root composable with NavHost
├── MainActivity.kt            # Entry point, initializes AppRepository
├── navigation/
│   └── AppRoute.kt            # Sealed class defining all navigation routes
├── data/
│   ├── AppDatabase.kt         # Room database definition
│   ├── AppDao.kt              # Data Access Object — all SQL queries
│   ├── AppRepository.kt       # Singleton repository, bridges DAO ↔ UI
│   ├── Entities.kt            # Room entity classes (DB schema)
│   └── SeedData.kt            # Initial data populated on first launch
├── model/
│   ├── User.kt                # User, Employee, Student domain models
│   ├── HrModels.kt            # LeaveRequest, Payslip domain models
│   └── AttendanceModels.kt    # Batch, Subject, AttendanceRecord models
└── ui/
    ├── theme/
    │   ├── Color.kt            # Color palette
    │   ├── Theme.kt            # Material 3 theme configuration
    │   └── Type.kt             # Typography definitions
    └── screens/
        ├── LoginScreen.kt      # Authentication screen
        ├── DashboardScreen.kt  # Role-based dashboard with search
        ├── HrScreen.kt         # HR module (leaves, payslips, approvals)
        ├── AttendanceScreen.kt # Attendance (mark / view / reports)
        ├── ManagementScreen.kt # Admin data management (CRUD)
        ├── SettingsScreen.kt   # User settings and profile
        └── StubScreen.kt      # Placeholder for unimplemented modules
```

## Role Hierarchy
| Role | Capabilities |
|------|-------------|
| **ADMIN** | View attendance, approve HR_APPROVED leaves, manage users/batches/subjects |
| **HR_MANAGER** | View attendance, approve PENDING leaves (except own), generate payslips for teachers |
| **TEACHER** | Mark attendance, apply for leaves, view own payslips |
| **STUDENT** | View own attendance with summary statistics |

## Navigation Graph
```
Login → Dashboard/{role}
              ├→ HR/{tab}           (Leaves / Payslips / Generate / Approvals)
              ├→ Attendance
              ├→ Settings
              ├→ Management         (Admin only)
              └→ Stub/{moduleKey}   (Unimplemented modules)
```

## Database Schema
- `users` — userId (PK), name, email, role, department, designation, basicSalary, batchId
- `batches` — batchId (PK), name
- `subjects` — subjectId (PK), name, code
- `leave_requests` — leaveId (PK), employeeId, startDate, endDate, reason, status, hrRemarks, adminRemarks
- `payslips` — payslipId (PK), employeeId, month, year, basicPay, deductions, netPay, status
- `attendance_records` — recordId (PK), studentId, subjectId, batchId, date, status, notes

## Key Design Decisions
1. **OnConflictStrategy.REPLACE** for inserts enables upsert (edit) semantics without separate update queries
2. **SeedData** only runs when `getUserCount() == 0` (first launch), ensuring deletions persist
3. **Leave approval hierarchy**: PENDING → HR_APPROVED → APPROVED (two-level verification with remarks)
4. **StateFlow** ensures reactive UI updates without manual refresh
