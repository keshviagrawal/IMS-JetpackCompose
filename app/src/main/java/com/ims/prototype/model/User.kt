package com.ims.prototype.model

enum class UserRole {
    ADMIN, HR_MANAGER, TEACHER, STUDENT
}

open class User(
    open val userId: String,
    open val name: String,
    open val email: String,
    open val role: UserRole,
    open val password: String = "123456"
)

data class Employee(
    override val userId: String,
    override val name: String,
    override val email: String,
    override val role: UserRole, // HR_MANAGER, TEACHER, ADMIN
    val department: String,
    val designation: String,
    val basicSalary: Double,
    val assignedBatchIds: List<String> = emptyList(),
    val assignedSubjectIds: List<String> = emptyList(),
    override val password: String = "123456"
) : User(userId, name, email, role, password)

data class Student(
    override val userId: String,
    override val name: String,
    override val email: String,
    val batchId: String,
    override val password: String = "123456"
) : User(userId, name, email, UserRole.STUDENT, password)
