package com.ims.prototype.data;

import android.content.Context;
import androidx.room.Room;
import com.ims.prototype.model.AttendanceRecord;
import com.ims.prototype.model.AttendanceStatus;
import com.ims.prototype.model.Batch;
import com.ims.prototype.model.Employee;
import com.ims.prototype.model.LeaveRequest;
import com.ims.prototype.model.LeaveStatus;
import com.ims.prototype.model.Payslip;
import com.ims.prototype.model.PayslipStatus;
import com.ims.prototype.model.Student;
import com.ims.prototype.model.Subject;
import com.ims.prototype.model.User;
import com.ims.prototype.model.UserRole;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.StateFlow;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020\nJ\u000e\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u00020\u0012J\u000e\u00101\u001a\u00020\"2\u0006\u00102\u001a\u00020\fJ\u000e\u00103\u001a\u00020\"2\u0006\u00104\u001a\u00020\u000eJ\u0016\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0002\u00108J\u000e\u00109\u001a\u00020\"2\u0006\u0010:\u001a\u00020\u0004J\u000e\u0010;\u001a\u00020\"2\u0006\u0010<\u001a\u00020\u0004J\u000e\u0010=\u001a\u00020\"2\u0006\u0010>\u001a\u00020\u0004J\u000e\u0010?\u001a\u00020\"2\u0006\u0010@\u001a\u00020\u0010J\f\u0010A\u001a\b\u0012\u0004\u0012\u00020B0\u0007J\u0014\u0010C\u001a\b\u0012\u0004\u0012\u00020D0\u00072\u0006\u0010:\u001a\u00020\u0004J\u0016\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020HH\u0086@\u00a2\u0006\u0002\u0010IJ\u000e\u0010J\u001a\u00020\"2\u0006\u0010K\u001a\u00020LJ\u001e\u0010M\u001a\u0002062\u0006\u0010N\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0002\u0010PJ\u0006\u0010Q\u001a\u00020\"J\u000e\u0010R\u001a\u00020\"H\u0082@\u00a2\u0006\u0002\u0010SJ\u0014\u0010T\u001a\u00020\"2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J&\u0010V\u001a\u00020\"2\u0006\u0010W\u001a\u00020\u00042\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u00042\u0006\u0010[\u001a\u000206J\u0016\u0010\\\u001a\u00020\"2\u0006\u0010]\u001a\u00020\u00042\u0006\u0010X\u001a\u00020^R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00070\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u001d\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00070\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u000e\u0010\'\u001a\u00020(X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00070\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0017R\u001d\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0017\u00a8\u0006_"}, d2 = {"Lcom/ims/prototype/data/AppRepository;", "", "()V", "DATABASE_NAME", "", "_attendanceRecords", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/ims/prototype/model/AttendanceRecord;", "_batches", "Lcom/ims/prototype/model/Batch;", "_currentUser", "Lcom/ims/prototype/model/User;", "_leaveRequests", "Lcom/ims/prototype/model/LeaveRequest;", "_payslips", "Lcom/ims/prototype/model/Payslip;", "_subjects", "Lcom/ims/prototype/model/Subject;", "_users", "attendanceRecords", "Lkotlinx/coroutines/flow/StateFlow;", "getAttendanceRecords", "()Lkotlinx/coroutines/flow/StateFlow;", "batches", "getBatches", "currentUser", "getCurrentUser", "dao", "Lcom/ims/prototype/data/AppDao;", "database", "Lcom/ims/prototype/data/AppDatabase;", "initializationComplete", "Lkotlinx/coroutines/CompletableDeferred;", "", "leaveRequests", "getLeaveRequests", "payslips", "getPayslips", "scope", "Lkotlinx/coroutines/CoroutineScope;", "subjects", "getSubjects", "users", "getUsers", "addBatch", "batch", "addSubject", "subject", "addUser", "user", "applyLeave", "leaveRequest", "changePassword", "", "newPassword", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBatch", "batchId", "deleteSubject", "subjectId", "deleteUser", "userId", "generatePayslip", "payslip", "getEmployees", "Lcom/ims/prototype/model/Employee;", "getStudentsForBatch", "Lcom/ims/prototype/model/Student;", "getUserCountByRole", "", "role", "Lcom/ims/prototype/model/UserRole;", "(Lcom/ims/prototype/model/UserRole;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initialize", "context", "Landroid/content/Context;", "login", "identifier", "passwordAttempt", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "seedDatabaseIfNeeded", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitAttendance", "records", "updateLeaveStatus", "leaveId", "status", "Lcom/ims/prototype/model/LeaveStatus;", "remarks", "byHr", "updatePayslipStatus", "payslipId", "Lcom/ims/prototype/model/PayslipStatus;", "app_debug"})
public final class AppRepository {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String DATABASE_NAME = "ims.db";
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.CoroutineScope scope = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.CompletableDeferred<kotlin.Unit> initializationComplete = null;
    private static com.ims.prototype.data.AppDatabase database;
    private static com.ims.prototype.data.AppDao dao;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.ims.prototype.model.User>> _users = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.util.List<com.ims.prototype.model.User>> users = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.ims.prototype.model.Batch>> _batches = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.util.List<com.ims.prototype.model.Batch>> batches = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.ims.prototype.model.Subject>> _subjects = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.util.List<com.ims.prototype.model.Subject>> subjects = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.ims.prototype.model.LeaveRequest>> _leaveRequests = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.util.List<com.ims.prototype.model.LeaveRequest>> leaveRequests = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.ims.prototype.model.Payslip>> _payslips = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.util.List<com.ims.prototype.model.Payslip>> payslips = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.ims.prototype.model.AttendanceRecord>> _attendanceRecords = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.util.List<com.ims.prototype.model.AttendanceRecord>> attendanceRecords = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<com.ims.prototype.model.User> _currentUser = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<com.ims.prototype.model.User> currentUser = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.ims.prototype.data.AppRepository INSTANCE = null;
    
    private AppRepository() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.ims.prototype.model.User>> getUsers() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.ims.prototype.model.Batch>> getBatches() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.ims.prototype.model.Subject>> getSubjects() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.ims.prototype.model.LeaveRequest>> getLeaveRequests() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.ims.prototype.model.Payslip>> getPayslips() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.ims.prototype.model.AttendanceRecord>> getAttendanceRecords() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.ims.prototype.model.User> getCurrentUser() {
        return null;
    }
    
    public final void initialize(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object login(@org.jetbrains.annotations.NotNull()
    java.lang.String identifier, @org.jetbrains.annotations.NotNull()
    java.lang.String passwordAttempt, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    public final void logout() {
    }
    
    public final void applyLeave(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.model.LeaveRequest leaveRequest) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object changePassword(@org.jetbrains.annotations.NotNull()
    java.lang.String newPassword, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    public final void updateLeaveStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String leaveId, @org.jetbrains.annotations.NotNull()
    com.ims.prototype.model.LeaveStatus status, @org.jetbrains.annotations.NotNull()
    java.lang.String remarks, boolean byHr) {
    }
    
    public final void generatePayslip(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.model.Payslip payslip) {
    }
    
    public final void updatePayslipStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String payslipId, @org.jetbrains.annotations.NotNull()
    com.ims.prototype.model.PayslipStatus status) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.ims.prototype.model.Employee> getEmployees() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.ims.prototype.model.Student> getStudentsForBatch(@org.jetbrains.annotations.NotNull()
    java.lang.String batchId) {
        return null;
    }
    
    public final void submitAttendance(@org.jetbrains.annotations.NotNull()
    java.util.List<com.ims.prototype.model.AttendanceRecord> records) {
    }
    
    public final void addUser(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.model.User user) {
    }
    
    public final void addBatch(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.model.Batch batch) {
    }
    
    public final void addSubject(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.model.Subject subject) {
    }
    
    public final void deleteUser(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
    }
    
    public final void deleteBatch(@org.jetbrains.annotations.NotNull()
    java.lang.String batchId) {
    }
    
    public final void deleteSubject(@org.jetbrains.annotations.NotNull()
    java.lang.String subjectId) {
    }
    
    private final java.lang.Object seedDatabaseIfNeeded(kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getUserCountByRole(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.model.UserRole role, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
}