# IMS Setup Guide

## Prerequisites
- Android Studio (Hedgehog or later)
- JDK 17+
- Android SDK 34+
- Physical device or Android Emulator

## Build & Run
1. Open the project folder `A3_part2/` in Android Studio
2. Sync Gradle when prompted
3. Connect a device or start an emulator
4. Run the `app` configuration

## APP_IDENTIFIER
The build includes a `BuildConfigField`:
```
APP_IDENTIFIER = "2024101109.2024113018"
```
Visible on the login screen footer.

## Seed Data
On first launch (empty database), the app populates:

| Entity | Seed Data |
|--------|-----------|
| **Admin** | userId: `admin`, email: `admin@ims.edu` |
| **HR** | userId: `hr1`, email: `hr@ims.edu` |
| **Teacher** | userId: `teacher1`, email: `keshvi@ims.edu` |
| **Students** | `stu1`, `stu2` (CSE 2024), `stu3` (ECE 2024) |
| **Batches** | CSE 2024, ECE 2024 |
| **Subjects** | DBMS (CS-101), OS (CS-102) |

Login using any userId or email (e.g., `admin`, `hr1`, `teacher1`, `stu1@ims.edu`).

## Database
- **Engine**: Room (SQLite)
- **Name**: `ims.db`
- **Location**: App internal storage (auto-managed)
- **Persistence**: All CRUD operations persist across app restarts
- **Reset**: Uninstall the app to clear the database and re-seed
