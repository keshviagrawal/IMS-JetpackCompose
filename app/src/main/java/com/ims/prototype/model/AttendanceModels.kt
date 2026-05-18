package com.ims.prototype.model

enum class AttendanceStatus {
    PRESENT, ABSENT, LATE, ON_LEAVE
}

data class Batch(
    val batchId: String,
    val name: String
)

data class Subject(
    val subjectId: String,
    val name: String,
    val code: String
)

data class AttendanceRecord(
    val recordId: String,
    val studentId: String,
    val subjectId: String,
    val batchId: String,
    val date: String,
    var status: AttendanceStatus,
    var notes: String? = null
)
