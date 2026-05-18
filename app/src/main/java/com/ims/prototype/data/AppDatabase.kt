package com.ims.prototype.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [
        UserEntity::class,
        BatchEntity::class,
        SubjectEntity::class,
        LeaveRequestEntity::class,
        PayslipEntity::class,
        AttendanceRecordEntity::class
    ],
    version = 3,
    exportSchema = false
)
@TypeConverters(DatabaseConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appDao(): AppDao
}
