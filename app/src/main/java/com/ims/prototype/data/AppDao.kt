package com.ims.prototype.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    @Query("SELECT * FROM users ORDER BY name")
    fun observeUsers(): Flow<List<UserEntity>>

    @Query("SELECT * FROM batches ORDER BY name")
    fun observeBatches(): Flow<List<BatchEntity>>

    @Query("SELECT * FROM subjects ORDER BY name")
    fun observeSubjects(): Flow<List<SubjectEntity>>

    @Query("SELECT * FROM leave_requests ORDER BY startDate DESC")
    fun observeLeaveRequests(): Flow<List<LeaveRequestEntity>>

    @Query("SELECT * FROM payslips ORDER BY year DESC, month DESC")
    fun observePayslips(): Flow<List<PayslipEntity>>

    @Query("SELECT * FROM attendance_records ORDER BY date DESC")
    fun observeAttendanceRecords(): Flow<List<AttendanceRecordEntity>>

    @Query(
        """
        SELECT * FROM users
        WHERE email = :identifier OR userId = :identifier
        LIMIT 1
        """
    )
    suspend fun findUserByEmailOrId(identifier: String): UserEntity?

    @Query("SELECT * FROM users WHERE role = 'STUDENT' AND batchId = :batchId ORDER BY name")
    suspend fun getStudentsForBatch(batchId: String): List<UserEntity>

    @Query("SELECT * FROM users WHERE role != 'STUDENT' ORDER BY name")
    suspend fun getEmployees(): List<UserEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsers(users: List<UserEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertUsersIfMissing(users: List<UserEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBatches(batches: List<BatchEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBatchesIfMissing(batches: List<BatchEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubjects(subjects: List<SubjectEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertSubjectsIfMissing(subjects: List<SubjectEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLeaveRequests(requests: List<LeaveRequestEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLeaveRequest(request: LeaveRequestEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPayslips(payslips: List<PayslipEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPayslip(payslip: PayslipEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttendanceRecords(records: List<AttendanceRecordEntity>)

    @Query("SELECT * FROM leave_requests WHERE leaveId = :leaveId LIMIT 1")
    suspend fun getLeaveRequestById(leaveId: String): LeaveRequestEntity?

    @Update
    suspend fun updateLeaveRequest(request: LeaveRequestEntity)

    @Query("SELECT * FROM payslips WHERE payslipId = :payslipId LIMIT 1")
    suspend fun getPayslipById(payslipId: String): PayslipEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBatch(batch: BatchEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubject(subject: SubjectEntity)

    @Query("DELETE FROM users WHERE userId = :id")
    suspend fun deleteUser(id: String)

    @Query("DELETE FROM batches WHERE batchId = :id")
    suspend fun deleteBatch(id: String)

    @Query("DELETE FROM subjects WHERE subjectId = :id")
    suspend fun deleteSubject(id: String)

    @Update
    suspend fun updatePayslip(payslip: PayslipEntity)

    @Query("SELECT COUNT(*) FROM users")
    suspend fun getUserCount(): Int

    @Query("SELECT COUNT(*) FROM users WHERE role = :role")
    suspend fun getUserCountByRole(role: String): Int

    @Query("UPDATE users SET password = :newPassword WHERE userId = :userId")
    suspend fun updateUserPassword(userId: String, newPassword: String)
}
