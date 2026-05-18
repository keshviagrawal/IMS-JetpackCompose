# IMS Module Documentation

## 1. Dashboard Module (Mandatory)

### Features
- **Role-based greeting** with dynamic time (Morning / Afternoon / Evening)
- **Search bar** — filters Quick Actions and database users. Interactive profile popups display role-filtered details.
- **Quick Action tiles** — role-aware grid navigating to corresponding modules
- **Latest Updates** — simulated news cards linking to the News stub
- **Bottom navigation** — Home, Alerts, Search, Profile
- **Logout Confirmation** — dialog prompt to prevent accidental logouts

### Role-Specific Tiles
| Admin | HR Manager | Teacher | Student |
|-------|-----------|---------|---------|
| View Attendance | View Attendance | Mark Attendance | My Attendance |
| My Leaves | My Leaves | My Leaves | Examinations (stub) |
| Payslips | Payslips | Payslips | Timetable (stub) |
| Leave Approvals | Leave Approvals | Settings | Settings |
| Manage Data | Generate Payslip | Logout | Logout |
| Settings | Settings | | |
| Logout | Logout | | |

### Search Behavior
- Quick Actions matching the query appear in a horizontal row (tappable → navigates)
- Users matching name/email/userId appear in a vertical list (display only)
- "No users found" fallback message for empty results

---

## 2. Human Resources Module (Category A)

### Leave Management
**Apply Leave (Teacher/HR)**
- Select leave type (Medical, Casual, Annual, Maternity, Others)
- Pick start/end dates via Material 3 DatePicker with robust date range validation
- Enter reason text
- Attach supporting document (file picker)
- Confirmation dialog before submission
- Leave created with status `PENDING`

**Approval Workflow**
- **HR Manager** sees `PENDING` leaves (excluding own) → approves to `HR_APPROVED` or rejects
- **Admin** sees `HR_APPROVED` leaves → approves to `APPROVED` or rejects
- **Admin** also sees `PENDING` HR leaves (since HR can't approve own)
- Both levels require confirmation dialog and support remarks
- Approvers can view the applicant's historical leave balance directly in the approvals list.
- A "History" filter allows approvers to toggle between pending and past actions.
- Teacher sees final status + HR remarks + Admin remarks

**Leave Status Flow:**
```
PENDING → HR_APPROVED → APPROVED
    ↓           ↓
  REJECTED    REJECTED
```

### Payslip Management
**Generate Payslip (HR Only)**
- Select employee (filtered to Teachers only)
- Select month and year via constrained dropdowns
- Compute breakdown: Basic Pay + HRA (20%) - TDS (10%)
- Preview before confirming
- Confirmation dialog before generation

**View Payslips (Teacher)**
- Financial year net total card
- Statement history with status badges and dynamic "Approved on" dates.
- Tap to view detailed breakdown
- Download PDF button (simulated with success feedback)

### Employee Directory & Onboarding (HR Only)
**Directory View**
- Searchable list of all employees (name, email, department).
- Tappable rows showing detailed profile cards.

**Onboarding Form**
- HR_MANAGER can onboard new TEACHERs and HR_MANAGERs.
- Form validation (email formatting, positive salary inputs).
- Auto-generation of Employee IDs (`EMP_xxx`).

---

## 3. Attendance Module (Category B)

### Teacher View — Mark Attendance
1. Select Batch from available batches
2. Select Subject from available subjects
3. Pick date via DatePicker
4. Load student roster
5. Mark each student as **Present (P) / Absent (A) / Late (L)**
6. Optionally add notes per student (toggle "+ Add Note")
7. Bulk actions: "Mark All Present" / "Mark All Absent"
8. Confirmation dialog before submission
9. Records persisted to Room database

### Student View — View Attendance
- **Subject filter dropdown** — filter by specific subject or view all
- **Summary card** — total classes, present/absent/late counts, percentage
- **Recent records list** — shows subject name, date, status badge, notes
- Statistics update dynamically based on selected subject filter

### Admin/HR View — Comprehensive Reports
- Advanced report mode toggles: **Daily**, **Monthly**, and **Subject-wise** views.
- Top-level overview cards displaying aggregate attendance percentages per batch.
- Batch dropdown filter, subject dropdown filter, and date-range pickers.
- Empty states and sort-by-date implementations for deep data auditing.

---

## 4. Data Management (Admin Only)

### Users Tab
- View all users with role badges
- Robust Search and Filtering by Name, Email, ID, and Role.
- Add new user with dynamic form validation (email format, positive salary values).
- Auto-generation of User IDs (`STU_xxx` or `EMP_xxx`).
- Edit user name, email, salary with form validation.
- Delete user (with confirmation dialog)
- Admin account cannot be edited or deleted

### Academic Tab
- **Batches**: Add, edit, delete with confirmation
- **Subjects**: Add (name + course code), edit, delete with confirmation
- FAB shows chooser dialog on Academic tab (Add Batch / Add Subject)

---

## 5. Settings Module

- Edit Profile (stub)
- Language selector (stub with mechanism)
- Timezone display (IST)
- Currency display (INR)
- Change Password (stub)
- About (stub)
- Logout button (clears session, navigates to login)

---

## 6. Stub Modules

Unimplemented modules display a placeholder screen with:
- Module name
- Message: "This module is intentionally stubbed"
- Reason: "not selected in Task 3 implementation scope"
- Back button to dashboard

Stubbed modules: Examinations, Timetable, Finance, Messages, News, Notifications, Student Admission, Student Details
