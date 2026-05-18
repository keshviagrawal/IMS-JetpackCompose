package com.ims.prototype.data

import android.content.Context
import androidx.room.Room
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
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object AppRepository {
    private const val DATABASE_NAME = "ims.db"

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val initializationComplete = CompletableDeferred<Unit>()

    private lateinit var database: AppDatabase
    private lateinit var dao: AppDao

    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users.asStateFlow()

    private val _batches = MutableStateFlow<List<Batch>>(emptyList())
    val batches: StateFlow<List<Batch>> = _batches.asStateFlow()

    private val _subjects = MutableStateFlow<List<Subject>>(emptyList())
    val subjects: StateFlow<List<Subject>> = _subjects.asStateFlow()

    private val _leaveRequests = MutableStateFlow<List<LeaveRequest>>(emptyList())
    val leaveRequests: StateFlow<List<LeaveRequest>> = _leaveRequests.asStateFlow()

    private val _payslips = MutableStateFlow<List<Payslip>>(emptyList())
    val payslips: StateFlow<List<Payslip>> = _payslips.asStateFlow()

    private val _attendanceRecords = MutableStateFlow<List<AttendanceRecord>>(emptyList())
    val attendanceRecords: StateFlow<List<AttendanceRecord>> = _attendanceRecords.asStateFlow()

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    fun initialize(context: Context) {
        if (::dao.isInitialized) return

        database = Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            DATABASE_NAME
        ).fallbackToDestructiveMigration().build()
        dao = database.appDao()

        scope.launch {
            seedDatabaseIfNeeded()
            if (!initializationComplete.isCompleted) {
                initializationComplete.complete(Unit)
            }
        }
        scope.launch {
            dao.observeUsers().collect { _users.value = it.map(UserEntity::toDomainModel) }
        }
        scope.launch {
            dao.observeBatches().collect { _batches.value = it.map(BatchEntity::toDomainModel) }
        }
        scope.launch {
            dao.observeSubjects().collect { _subjects.value = it.map(SubjectEntity::toDomainModel) }
        }
        scope.launch {
            dao.observeLeaveRequests().collect {
                _leaveRequests.value = it.map(LeaveRequestEntity::toDomainModel)
            }
        }
        scope.launch {
            dao.observePayslips().collect { _payslips.value = it.map(PayslipEntity::toDomainModel) }
        }
        scope.launch {
            dao.observeAttendanceRecords().collect {
                _attendanceRecords.value = it.map(AttendanceRecordEntity::toDomainModel)
            }
        }
    }

    suspend fun login(identifier: String, passwordAttempt: String): Boolean {
        initializationComplete.await()
        val userEntity = dao.findUserByEmailOrId(identifier.trim())
        if (userEntity != null && userEntity.password == passwordAttempt) {
            _currentUser.value = userEntity.toDomainModel()
            return true
        }
        return false
    }

    fun logout() {
        _currentUser.value = null
    }

    fun applyLeave(leaveRequest: LeaveRequest) {
        scope.launch {
            dao.insertLeaveRequest(leaveRequest.toEntity())
        }
    }

    suspend fun changePassword(newPassword: String): Boolean {
        val user = _currentUser.value ?: return false
        dao.updateUserPassword(user.userId, newPassword)
        // Refresh currentUser with new password
        _currentUser.value = dao.findUserByEmailOrId(user.userId)?.toDomainModel()
        return true
    }

    fun updateLeaveStatus(
        leaveId: String,
        status: LeaveStatus,
        remarks: String,
        byHr: Boolean
    ) {
        scope.launch {
            val existing = dao.getLeaveRequestById(leaveId) ?: return@launch
            val updated = if (byHr) {
                existing.copy(status = status, hrRemarks = remarks)
            } else {
                existing.copy(status = status, adminRemarks = remarks)
            }
            dao.updateLeaveRequest(updated)
        }
    }

    fun generatePayslip(payslip: Payslip) {
        scope.launch {
            dao.insertPayslip(payslip.toEntity())
        }
    }

    fun updatePayslipStatus(payslipId: String, status: PayslipStatus) {
        scope.launch {
            val existing = dao.getPayslipById(payslipId) ?: return@launch
            val approvedDate = if (status == PayslipStatus.APPROVED) {
                SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
            } else {
                null
            }
            dao.updatePayslip(existing.copy(status = status, approvedDate = approvedDate))
        }
    }

    fun getEmployees(): List<Employee> {
        return _users.value.filterIsInstance<Employee>()
    }

    fun getStudentsForBatch(batchId: String): List<Student> {
        return _users.value
            .filterIsInstance<Student>()
            .filter { it.batchId == batchId }
    }

    fun submitAttendance(records: List<AttendanceRecord>) {
        scope.launch {
            dao.insertAttendanceRecords(records.map(AttendanceRecord::toEntity))
        }
    }

    fun addUser(user: User) {
        scope.launch {
            dao.insertUser(user.toEntity())
        }
    }

    fun addBatch(batch: Batch) {
        scope.launch {
            dao.insertBatch(batch.toEntity())
        }
    }

    fun addSubject(subject: Subject) {
        scope.launch {
            dao.insertSubject(subject.toEntity())
        }
    }

    fun deleteUser(userId: String) {
        scope.launch {
            dao.deleteUser(userId)
        }
    }

    fun deleteBatch(batchId: String) {
        scope.launch {
            dao.deleteBatch(batchId)
        }
    }

    fun deleteSubject(subjectId: String) {
        scope.launch {
            dao.deleteSubject(subjectId)
        }
    }

    private suspend fun seedDatabaseIfNeeded() {
        if (dao.getUserCount() == 0) {
            dao.insertUsers(SeedData.users)
            dao.insertBatches(SeedData.batches)
            dao.insertSubjects(SeedData.subjects)
            dao.insertLeaveRequests(SeedData.leaveRequests)
            dao.insertPayslips(SeedData.payslips)
            dao.insertAttendanceRecords(SeedData.attendanceRecords)
        }
    }

    suspend fun getUserCountByRole(role: UserRole): Int {
        initializationComplete.await()
        return dao.getUserCountByRole(role.name)
    }
}
