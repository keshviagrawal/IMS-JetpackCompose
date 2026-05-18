package com.ims.prototype.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.ims.prototype.model.AttendanceRecord
import com.ims.prototype.model.AttendanceStatus
import com.ims.prototype.model.Batch
import com.ims.prototype.model.Employee
import com.ims.prototype.model.LeaveRequest
import com.ims.prototype.model.LeaveStatus
import com.ims.prototype.model.Payslip
import com.ims.prototype.model.PayslipStatus
import com.ims.prototype.model.Student
import com.ims.prototype.model.Subject
import com.ims.prototype.model.User
import com.ims.prototype.model.UserRole

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val userId: String,
    val name: String,
    val email: String,
    val role: UserRole,
    val department: String? = null,
    val designation: String? = null,
    val basicSalary: Double? = null,
    val batchId: String? = null,
    val assignedBatches: String? = null,
    val assignedSubjects: String? = null,
    val password: String = "123456"
)

@Entity(tableName = "batches")
data class BatchEntity(
    @PrimaryKey val batchId: String,
    val name: String
)

@Entity(tableName = "subjects")
data class SubjectEntity(
    @PrimaryKey val subjectId: String,
    val name: String,
    val code: String
)

@Entity(tableName = "leave_requests")
data class LeaveRequestEntity(
    @PrimaryKey val leaveId: String,
    val employeeId: String,
    val startDate: String,
    val endDate: String,
    val reason: String,
    val status: LeaveStatus,
    val hrRemarks: String? = null,
    val adminRemarks: String? = null
)

@Entity(tableName = "payslips")
data class PayslipEntity(
    @PrimaryKey val payslipId: String,
    val employeeId: String,
    val month: String,
    val year: String,
    val basicPay: Double,
    val deductions: Double,
    val netPay: Double,
    val status: PayslipStatus,
    val approvedDate: String? = null
)

@Entity(tableName = "attendance_records")
data class AttendanceRecordEntity(
    @PrimaryKey val recordId: String,
    val studentId: String,
    val subjectId: String,
    val batchId: String,
    val date: String,
    val status: AttendanceStatus,
    val notes: String? = null
)

fun UserEntity.toDomainModel(): User {
    return if (role == UserRole.STUDENT) {
        Student(
            userId = userId,
            name = name,
            email = email,
            batchId = batchId.orEmpty(),
            password = password
        )
    } else {
        Employee(
            userId = userId,
            name = name,
            email = email,
            role = role,
            department = department.orEmpty(),
            designation = designation.orEmpty(),
            basicSalary = basicSalary ?: 0.0,
            assignedBatchIds = assignedBatches?.split(",")?.filter { it.isNotBlank() } ?: emptyList(),
            assignedSubjectIds = assignedSubjects?.split(",")?.filter { it.isNotBlank() } ?: emptyList(),
            password = password
        )
    }
}

fun User.toEntity(): UserEntity {
    return when (this) {
        is Student -> UserEntity(
            userId = userId,
            name = name,
            email = email,
            role = role,
            batchId = batchId,
            password = password
        )
        is Employee -> UserEntity(
            userId = userId,
            name = name,
            email = email,
            role = role,
            department = department,
            designation = designation,
            basicSalary = basicSalary,
            assignedBatches = assignedBatchIds.joinToString(","),
            assignedSubjects = assignedSubjectIds.joinToString(","),
            password = password
        )
        else -> UserEntity(
            userId = userId,
            name = name,
            email = email,
            role = role,
            password = password
        )
    }
}

fun BatchEntity.toDomainModel(): Batch = Batch(batchId = batchId, name = name)

fun Batch.toEntity(): BatchEntity = BatchEntity(batchId = batchId, name = name)

fun SubjectEntity.toDomainModel(): Subject = Subject(subjectId = subjectId, name = name, code = code)

fun Subject.toEntity(): SubjectEntity = SubjectEntity(subjectId = subjectId, name = name, code = code)

fun LeaveRequestEntity.toDomainModel(): LeaveRequest = LeaveRequest(
    leaveId = leaveId,
    employeeId = employeeId,
    startDate = startDate,
    endDate = endDate,
    reason = reason,
    status = status,
    hrRemarks = hrRemarks,
    adminRemarks = adminRemarks
)

fun LeaveRequest.toEntity(): LeaveRequestEntity = LeaveRequestEntity(
    leaveId = leaveId,
    employeeId = employeeId,
    startDate = startDate,
    endDate = endDate,
    reason = reason,
    status = status,
    hrRemarks = hrRemarks,
    adminRemarks = adminRemarks
)

fun PayslipEntity.toDomainModel(): Payslip = Payslip(
    payslipId = payslipId,
    employeeId = employeeId,
    month = month,
    year = year,
    basicPay = basicPay,
    deductions = deductions,
    netPay = netPay,
    status = status,
    approvedDate = approvedDate
)

fun Payslip.toEntity(): PayslipEntity = PayslipEntity(
    payslipId = payslipId,
    employeeId = employeeId,
    month = month,
    year = year,
    basicPay = basicPay,
    deductions = deductions,
    netPay = netPay,
    status = status,
    approvedDate = approvedDate
)

fun AttendanceRecordEntity.toDomainModel(): AttendanceRecord = AttendanceRecord(
    recordId = recordId,
    studentId = studentId,
    subjectId = subjectId,
    batchId = batchId,
    date = date,
    status = status,
    notes = notes
)

fun AttendanceRecord.toEntity(): AttendanceRecordEntity = AttendanceRecordEntity(
    recordId = recordId,
    studentId = studentId,
    subjectId = subjectId,
    batchId = batchId,
    date = date,
    status = status,
    notes = notes
)
