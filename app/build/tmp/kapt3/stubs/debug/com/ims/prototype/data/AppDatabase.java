package com.ims.prototype.data;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&\u00a8\u0006\u0005"}, d2 = {"Lcom/ims/prototype/data/AppDatabase;", "Landroidx/room/RoomDatabase;", "()V", "appDao", "Lcom/ims/prototype/data/AppDao;", "app_debug"})
@androidx.room.Database(entities = {com.ims.prototype.data.UserEntity.class, com.ims.prototype.data.BatchEntity.class, com.ims.prototype.data.SubjectEntity.class, com.ims.prototype.data.LeaveRequestEntity.class, com.ims.prototype.data.PayslipEntity.class, com.ims.prototype.data.AttendanceRecordEntity.class}, version = 3, exportSchema = false)
@androidx.room.TypeConverters(value = {com.ims.prototype.data.DatabaseConverters.class})
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.ims.prototype.data.AppDao appDao();
}