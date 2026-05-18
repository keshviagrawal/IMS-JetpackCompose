package com.ims.prototype.data

import com.ims.prototype.model.AttendanceStatus
import com.ims.prototype.model.LeaveStatus
import com.ims.prototype.model.PayslipStatus
import com.ims.prototype.model.UserRole

object SeedData {
    val users = listOf(
        UserEntity(
            userId = "admin",
            name = "Admin RR",
            email = "admin@ims.edu",
            role = UserRole.ADMIN,
            department = "Administration",
            designation = "System Admin",
            basicSalary = 80000.0
        ),
        UserEntity(
            userId = "hr1",
            name = "HR Manager",
            email = "hr@ims.edu",
            role = UserRole.HR_MANAGER,
            department = "HR",
            designation = "Manager",
            basicSalary = 60000.0
        ),
        UserEntity(
            userId = "teacher1",
            name = "Keshvi Agrawal",
            email = "keshvi@ims.edu",
            role = UserRole.TEACHER,
            department = "Computer Science",
            designation = "Professor",
            basicSalary = 50000.0,
            assignedBatches = "batch_cse_2024",
            assignedSubjects = "sub_dbms"
        ),
        UserEntity(
            userId = "stu1",
            name = "Student One",
            email = "stu1@ims.edu",
            role = UserRole.STUDENT,
            batchId = "batch_cse_2024"
        ),
        UserEntity(
            userId = "stu2",
            name = "Student Two",
            email = "stu2@ims.edu",
            role = UserRole.STUDENT,
            batchId = "batch_cse_2024"
        ),
        UserEntity(
            userId = "stu3",
            name = "Student Three",
            email = "stu3@ims.edu",
            role = UserRole.STUDENT,
            batchId = "batch_ece_2024"
        )
    )

    val batches = listOf(
        BatchEntity("batch_cse_2024", "CSE 2024"),
        BatchEntity("batch_ece_2024", "ECE 2024")
    )

    val subjects = listOf(
        SubjectEntity("sub_dbms", "Database Management Systems", "CS-101"),
        SubjectEntity("sub_os", "Operating Systems", "CS-102")
    )

    val leaveRequests = listOf(
        LeaveRequestEntity(
            leaveId = "leave1",
            employeeId = "teacher1",
            startDate = "15/04/2026",
            endDate = "18/04/2026",
            reason = "Family function",
            status = LeaveStatus.PENDING
        )
    )

    val payslips = listOf(
        PayslipEntity("ps1", "teacher1", "March", "2026", 50000.0, 5000.0, 45000.0, PayslipStatus.APPROVED),
        PayslipEntity("ps2", "teacher1", "April", "2026", 50000.0, 5000.0, 45000.0, PayslipStatus.PENDING),
        PayslipEntity("ps3", "hr1", "April", "2026", 60000.0, 6000.0, 54000.0, PayslipStatus.PENDING)
    )

    val attendanceRecords = listOf(
        AttendanceRecordEntity(
            recordId = "att1",
            studentId = "stu1",
            subjectId = "sub_dbms",
            batchId = "batch_cse_2024",
            date = "10/04/2026",
            status = AttendanceStatus.PRESENT,
            notes = "On time"
        ),
        AttendanceRecordEntity(
            recordId = "att2",
            studentId = "stu1",
            subjectId = "sub_os",
            batchId = "batch_cse_2024",
            date = "11/04/2026",
            status = AttendanceStatus.LATE,
            notes = "Reached after roll call"
        ),
        AttendanceRecordEntity(
            recordId = "att3",
            studentId = "stu2",
            subjectId = "sub_dbms",
            batchId = "batch_cse_2024",
            date = "10/04/2026",
            status = AttendanceStatus.ABSENT
        )
    )
}
