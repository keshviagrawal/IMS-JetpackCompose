package com.ims.prototype.model

import java.util.Date

enum class LeaveStatus {
    PENDING, HR_APPROVED, APPROVED, REJECTED
}

data class LeaveRequest(
    val leaveId: String,
    val employeeId: String,
    val startDate: String, // Stored as string "dd/MM/yyyy" for simplicity
    val endDate: String,
    val reason: String,
    var status: LeaveStatus,
    var hrRemarks: String? = null,
    var adminRemarks: String? = null
)

enum class PayslipStatus {
    PENDING, APPROVED, REJECTED
}

data class Payslip(
    val payslipId: String,
    val employeeId: String,
    val month: String,
    val year: String,
    val basicPay: Double,
    var deductions: Double,
    var netPay: Double,
    var status: PayslipStatus,
    var approvedDate: String? = null
)
