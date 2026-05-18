package com.ims.prototype.data

import androidx.room.TypeConverter
import com.ims.prototype.model.AttendanceStatus
import com.ims.prototype.model.LeaveStatus
import com.ims.prototype.model.PayslipStatus
import com.ims.prototype.model.UserRole

class DatabaseConverters {
    @TypeConverter
    fun fromUserRole(value: UserRole): String = value.name

    @TypeConverter
    fun toUserRole(value: String): UserRole = UserRole.valueOf(value)

    @TypeConverter
    fun fromAttendanceStatus(value: AttendanceStatus): String = value.name

    @TypeConverter
    fun toAttendanceStatus(value: String): AttendanceStatus = AttendanceStatus.valueOf(value)

    @TypeConverter
    fun fromLeaveStatus(value: LeaveStatus): String = value.name

    @TypeConverter
    fun toLeaveStatus(value: String): LeaveStatus = LeaveStatus.valueOf(value)

    @TypeConverter
    fun fromPayslipStatus(value: PayslipStatus): String = value.name

    @TypeConverter
    fun toPayslipStatus(value: String): PayslipStatus = PayslipStatus.valueOf(value)
}
