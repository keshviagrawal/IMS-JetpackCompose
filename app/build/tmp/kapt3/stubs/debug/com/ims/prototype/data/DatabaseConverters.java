package com.ims.prototype.data;

import androidx.room.TypeConverter;
import com.ims.prototype.model.AttendanceStatus;
import com.ims.prototype.model.LeaveStatus;
import com.ims.prototype.model.PayslipStatus;
import com.ims.prototype.model.UserRole;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a8\u0006\u0011"}, d2 = {"Lcom/ims/prototype/data/DatabaseConverters;", "", "()V", "fromAttendanceStatus", "", "value", "Lcom/ims/prototype/model/AttendanceStatus;", "fromLeaveStatus", "Lcom/ims/prototype/model/LeaveStatus;", "fromPayslipStatus", "Lcom/ims/prototype/model/PayslipStatus;", "fromUserRole", "Lcom/ims/prototype/model/UserRole;", "toAttendanceStatus", "toLeaveStatus", "toPayslipStatus", "toUserRole", "app_debug"})
public final class DatabaseConverters {
    
    public DatabaseConverters() {
        super();
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String fromUserRole(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.model.UserRole value) {
        return null;
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final com.ims.prototype.model.UserRole toUserRole(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return null;
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String fromAttendanceStatus(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.model.AttendanceStatus value) {
        return null;
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final com.ims.prototype.model.AttendanceStatus toAttendanceStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return null;
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String fromLeaveStatus(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.model.LeaveStatus value) {
        return null;
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final com.ims.prototype.model.LeaveStatus toLeaveStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return null;
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String fromPayslipStatus(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.model.PayslipStatus value) {
        return null;
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final com.ims.prototype.model.PayslipStatus toPayslipStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return null;
    }
}