package com.ims.prototype.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u0016\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0017\u001a\u00020\u0018H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u001b\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\rH\u00a7@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!H\u00a7@\u00a2\u0006\u0002\u0010\"J\u001c\u0010#\u001a\u00020\u00032\f\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\rH\u00a7@\u00a2\u0006\u0002\u0010\u001eJ\u001c\u0010%\u001a\u00020\u00032\f\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\rH\u00a7@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u0010&\u001a\u00020\u00032\u0006\u0010\'\u001a\u00020\u0010H\u00a7@\u00a2\u0006\u0002\u0010(J\u001c\u0010)\u001a\u00020\u00032\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100\rH\u00a7@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010-J\u001c\u0010.\u001a\u00020\u00032\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00130\rH\u00a7@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u000202H\u00a7@\u00a2\u0006\u0002\u00103J\u001c\u00104\u001a\u00020\u00032\f\u00105\u001a\b\u0012\u0004\u0012\u0002020\rH\u00a7@\u00a2\u0006\u0002\u0010\u001eJ\u001c\u00106\u001a\u00020\u00032\f\u00105\u001a\b\u0012\u0004\u0012\u0002020\rH\u00a7@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u00109J\u001c\u0010:\u001a\u00020\u00032\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u00a7@\u00a2\u0006\u0002\u0010\u001eJ\u001c\u0010<\u001a\u00020\u00032\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u00a7@\u00a2\u0006\u0002\u0010\u001eJ\u0014\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\r0>H\'J\u0014\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\r0>H\'J\u0014\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\r0>H\'J\u0014\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\r0>H\'J\u0014\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020\r0>H\'J\u0014\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\r0>H\'J\u0016\u0010D\u001a\u00020\u00032\u0006\u0010\'\u001a\u00020\u0010H\u00a7@\u00a2\u0006\u0002\u0010(J\u0016\u0010E\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010-J\u001e\u0010F\u001a\u00020\u00032\u0006\u0010G\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010I\u00a8\u0006J"}, d2 = {"Lcom/ims/prototype/data/AppDao;", "", "deleteBatch", "", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSubject", "deleteUser", "findUserByEmailOrId", "Lcom/ims/prototype/data/UserEntity;", "identifier", "getEmployees", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLeaveRequestById", "Lcom/ims/prototype/data/LeaveRequestEntity;", "leaveId", "getPayslipById", "Lcom/ims/prototype/data/PayslipEntity;", "payslipId", "getStudentsForBatch", "batchId", "getUserCount", "", "getUserCountByRole", "role", "insertAttendanceRecords", "records", "Lcom/ims/prototype/data/AttendanceRecordEntity;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertBatch", "batch", "Lcom/ims/prototype/data/BatchEntity;", "(Lcom/ims/prototype/data/BatchEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertBatches", "batches", "insertBatchesIfMissing", "insertLeaveRequest", "request", "(Lcom/ims/prototype/data/LeaveRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertLeaveRequests", "requests", "insertPayslip", "payslip", "(Lcom/ims/prototype/data/PayslipEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertPayslips", "payslips", "insertSubject", "subject", "Lcom/ims/prototype/data/SubjectEntity;", "(Lcom/ims/prototype/data/SubjectEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertSubjects", "subjects", "insertSubjectsIfMissing", "insertUser", "user", "(Lcom/ims/prototype/data/UserEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertUsers", "users", "insertUsersIfMissing", "observeAttendanceRecords", "Lkotlinx/coroutines/flow/Flow;", "observeBatches", "observeLeaveRequests", "observePayslips", "observeSubjects", "observeUsers", "updateLeaveRequest", "updatePayslip", "updateUserPassword", "userId", "newPassword", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao()
public abstract interface AppDao {
    
    @androidx.room.Query(value = "SELECT * FROM users ORDER BY name")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.ims.prototype.data.UserEntity>> observeUsers();
    
    @androidx.room.Query(value = "SELECT * FROM batches ORDER BY name")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.ims.prototype.data.BatchEntity>> observeBatches();
    
    @androidx.room.Query(value = "SELECT * FROM subjects ORDER BY name")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.ims.prototype.data.SubjectEntity>> observeSubjects();
    
    @androidx.room.Query(value = "SELECT * FROM leave_requests ORDER BY startDate DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.ims.prototype.data.LeaveRequestEntity>> observeLeaveRequests();
    
    @androidx.room.Query(value = "SELECT * FROM payslips ORDER BY year DESC, month DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.ims.prototype.data.PayslipEntity>> observePayslips();
    
    @androidx.room.Query(value = "SELECT * FROM attendance_records ORDER BY date DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.ims.prototype.data.AttendanceRecordEntity>> observeAttendanceRecords();
    
    @androidx.room.Query(value = "\n        SELECT * FROM users\n        WHERE email = :identifier OR userId = :identifier\n        LIMIT 1\n        ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object findUserByEmailOrId(@org.jetbrains.annotations.NotNull()
    java.lang.String identifier, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.ims.prototype.data.UserEntity> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM users WHERE role = \'STUDENT\' AND batchId = :batchId ORDER BY name")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getStudentsForBatch(@org.jetbrains.annotations.NotNull()
    java.lang.String batchId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.ims.prototype.data.UserEntity>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM users WHERE role != \'STUDENT\' ORDER BY name")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getEmployees(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.ims.prototype.data.UserEntity>> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertUsers(@org.jetbrains.annotations.NotNull()
    java.util.List<com.ims.prototype.data.UserEntity> users, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 5)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertUsersIfMissing(@org.jetbrains.annotations.NotNull()
    java.util.List<com.ims.prototype.data.UserEntity> users, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertBatches(@org.jetbrains.annotations.NotNull()
    java.util.List<com.ims.prototype.data.BatchEntity> batches, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 5)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertBatchesIfMissing(@org.jetbrains.annotations.NotNull()
    java.util.List<com.ims.prototype.data.BatchEntity> batches, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertSubjects(@org.jetbrains.annotations.NotNull()
    java.util.List<com.ims.prototype.data.SubjectEntity> subjects, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 5)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertSubjectsIfMissing(@org.jetbrains.annotations.NotNull()
    java.util.List<com.ims.prototype.data.SubjectEntity> subjects, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertLeaveRequests(@org.jetbrains.annotations.NotNull()
    java.util.List<com.ims.prototype.data.LeaveRequestEntity> requests, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertLeaveRequest(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.data.LeaveRequestEntity request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertPayslips(@org.jetbrains.annotations.NotNull()
    java.util.List<com.ims.prototype.data.PayslipEntity> payslips, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertPayslip(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.data.PayslipEntity payslip, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertAttendanceRecords(@org.jetbrains.annotations.NotNull()
    java.util.List<com.ims.prototype.data.AttendanceRecordEntity> records, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM leave_requests WHERE leaveId = :leaveId LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getLeaveRequestById(@org.jetbrains.annotations.NotNull()
    java.lang.String leaveId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.ims.prototype.data.LeaveRequestEntity> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateLeaveRequest(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.data.LeaveRequestEntity request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM payslips WHERE payslipId = :payslipId LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPayslipById(@org.jetbrains.annotations.NotNull()
    java.lang.String payslipId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.ims.prototype.data.PayslipEntity> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertUser(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.data.UserEntity user, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertBatch(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.data.BatchEntity batch, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertSubject(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.data.SubjectEntity subject, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM users WHERE userId = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteUser(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM batches WHERE batchId = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteBatch(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM subjects WHERE subjectId = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteSubject(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updatePayslip(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.data.PayslipEntity payslip, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM users")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUserCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM users WHERE role = :role")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUserCountByRole(@org.jetbrains.annotations.NotNull()
    java.lang.String role, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "UPDATE users SET password = :newPassword WHERE userId = :userId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateUserPassword(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String newPassword, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}