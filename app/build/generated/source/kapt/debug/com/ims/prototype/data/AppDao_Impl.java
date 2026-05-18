package com.ims.prototype.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.ims.prototype.model.AttendanceStatus;
import com.ims.prototype.model.LeaveStatus;
import com.ims.prototype.model.PayslipStatus;
import com.ims.prototype.model.UserRole;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDao_Impl implements AppDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<UserEntity> __insertionAdapterOfUserEntity;

  private final DatabaseConverters __databaseConverters = new DatabaseConverters();

  private final EntityInsertionAdapter<UserEntity> __insertionAdapterOfUserEntity_1;

  private final EntityInsertionAdapter<BatchEntity> __insertionAdapterOfBatchEntity;

  private final EntityInsertionAdapter<BatchEntity> __insertionAdapterOfBatchEntity_1;

  private final EntityInsertionAdapter<SubjectEntity> __insertionAdapterOfSubjectEntity;

  private final EntityInsertionAdapter<SubjectEntity> __insertionAdapterOfSubjectEntity_1;

  private final EntityInsertionAdapter<LeaveRequestEntity> __insertionAdapterOfLeaveRequestEntity;

  private final EntityInsertionAdapter<PayslipEntity> __insertionAdapterOfPayslipEntity;

  private final EntityInsertionAdapter<AttendanceRecordEntity> __insertionAdapterOfAttendanceRecordEntity;

  private final EntityDeletionOrUpdateAdapter<LeaveRequestEntity> __updateAdapterOfLeaveRequestEntity;

  private final EntityDeletionOrUpdateAdapter<PayslipEntity> __updateAdapterOfPayslipEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteUser;

  private final SharedSQLiteStatement __preparedStmtOfDeleteBatch;

  private final SharedSQLiteStatement __preparedStmtOfDeleteSubject;

  private final SharedSQLiteStatement __preparedStmtOfUpdateUserPassword;

  public AppDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUserEntity = new EntityInsertionAdapter<UserEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `users` (`userId`,`name`,`email`,`role`,`department`,`designation`,`basicSalary`,`batchId`,`assignedBatches`,`assignedSubjects`,`password`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserEntity entity) {
        if (entity.getUserId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getUserId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getEmail() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getEmail());
        }
        final String _tmp = __databaseConverters.fromUserRole(entity.getRole());
        if (_tmp == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, _tmp);
        }
        if (entity.getDepartment() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getDepartment());
        }
        if (entity.getDesignation() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDesignation());
        }
        if (entity.getBasicSalary() == null) {
          statement.bindNull(7);
        } else {
          statement.bindDouble(7, entity.getBasicSalary());
        }
        if (entity.getBatchId() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getBatchId());
        }
        if (entity.getAssignedBatches() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getAssignedBatches());
        }
        if (entity.getAssignedSubjects() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getAssignedSubjects());
        }
        if (entity.getPassword() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getPassword());
        }
      }
    };
    this.__insertionAdapterOfUserEntity_1 = new EntityInsertionAdapter<UserEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `users` (`userId`,`name`,`email`,`role`,`department`,`designation`,`basicSalary`,`batchId`,`assignedBatches`,`assignedSubjects`,`password`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserEntity entity) {
        if (entity.getUserId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getUserId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getEmail() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getEmail());
        }
        final String _tmp = __databaseConverters.fromUserRole(entity.getRole());
        if (_tmp == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, _tmp);
        }
        if (entity.getDepartment() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getDepartment());
        }
        if (entity.getDesignation() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDesignation());
        }
        if (entity.getBasicSalary() == null) {
          statement.bindNull(7);
        } else {
          statement.bindDouble(7, entity.getBasicSalary());
        }
        if (entity.getBatchId() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getBatchId());
        }
        if (entity.getAssignedBatches() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getAssignedBatches());
        }
        if (entity.getAssignedSubjects() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getAssignedSubjects());
        }
        if (entity.getPassword() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getPassword());
        }
      }
    };
    this.__insertionAdapterOfBatchEntity = new EntityInsertionAdapter<BatchEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `batches` (`batchId`,`name`) VALUES (?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final BatchEntity entity) {
        if (entity.getBatchId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getBatchId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
      }
    };
    this.__insertionAdapterOfBatchEntity_1 = new EntityInsertionAdapter<BatchEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `batches` (`batchId`,`name`) VALUES (?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final BatchEntity entity) {
        if (entity.getBatchId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getBatchId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
      }
    };
    this.__insertionAdapterOfSubjectEntity = new EntityInsertionAdapter<SubjectEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `subjects` (`subjectId`,`name`,`code`) VALUES (?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SubjectEntity entity) {
        if (entity.getSubjectId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getSubjectId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getCode() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getCode());
        }
      }
    };
    this.__insertionAdapterOfSubjectEntity_1 = new EntityInsertionAdapter<SubjectEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `subjects` (`subjectId`,`name`,`code`) VALUES (?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SubjectEntity entity) {
        if (entity.getSubjectId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getSubjectId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getCode() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getCode());
        }
      }
    };
    this.__insertionAdapterOfLeaveRequestEntity = new EntityInsertionAdapter<LeaveRequestEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `leave_requests` (`leaveId`,`employeeId`,`startDate`,`endDate`,`reason`,`status`,`hrRemarks`,`adminRemarks`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LeaveRequestEntity entity) {
        if (entity.getLeaveId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getLeaveId());
        }
        if (entity.getEmployeeId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getEmployeeId());
        }
        if (entity.getStartDate() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getStartDate());
        }
        if (entity.getEndDate() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getEndDate());
        }
        if (entity.getReason() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getReason());
        }
        final String _tmp = __databaseConverters.fromLeaveStatus(entity.getStatus());
        if (_tmp == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, _tmp);
        }
        if (entity.getHrRemarks() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getHrRemarks());
        }
        if (entity.getAdminRemarks() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getAdminRemarks());
        }
      }
    };
    this.__insertionAdapterOfPayslipEntity = new EntityInsertionAdapter<PayslipEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `payslips` (`payslipId`,`employeeId`,`month`,`year`,`basicPay`,`deductions`,`netPay`,`status`,`approvedDate`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PayslipEntity entity) {
        if (entity.getPayslipId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getPayslipId());
        }
        if (entity.getEmployeeId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getEmployeeId());
        }
        if (entity.getMonth() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getMonth());
        }
        if (entity.getYear() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getYear());
        }
        statement.bindDouble(5, entity.getBasicPay());
        statement.bindDouble(6, entity.getDeductions());
        statement.bindDouble(7, entity.getNetPay());
        final String _tmp = __databaseConverters.fromPayslipStatus(entity.getStatus());
        if (_tmp == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, _tmp);
        }
        if (entity.getApprovedDate() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getApprovedDate());
        }
      }
    };
    this.__insertionAdapterOfAttendanceRecordEntity = new EntityInsertionAdapter<AttendanceRecordEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `attendance_records` (`recordId`,`studentId`,`subjectId`,`batchId`,`date`,`status`,`notes`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final AttendanceRecordEntity entity) {
        if (entity.getRecordId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getRecordId());
        }
        if (entity.getStudentId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getStudentId());
        }
        if (entity.getSubjectId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getSubjectId());
        }
        if (entity.getBatchId() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getBatchId());
        }
        if (entity.getDate() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getDate());
        }
        final String _tmp = __databaseConverters.fromAttendanceStatus(entity.getStatus());
        if (_tmp == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, _tmp);
        }
        if (entity.getNotes() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getNotes());
        }
      }
    };
    this.__updateAdapterOfLeaveRequestEntity = new EntityDeletionOrUpdateAdapter<LeaveRequestEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `leave_requests` SET `leaveId` = ?,`employeeId` = ?,`startDate` = ?,`endDate` = ?,`reason` = ?,`status` = ?,`hrRemarks` = ?,`adminRemarks` = ? WHERE `leaveId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LeaveRequestEntity entity) {
        if (entity.getLeaveId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getLeaveId());
        }
        if (entity.getEmployeeId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getEmployeeId());
        }
        if (entity.getStartDate() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getStartDate());
        }
        if (entity.getEndDate() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getEndDate());
        }
        if (entity.getReason() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getReason());
        }
        final String _tmp = __databaseConverters.fromLeaveStatus(entity.getStatus());
        if (_tmp == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, _tmp);
        }
        if (entity.getHrRemarks() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getHrRemarks());
        }
        if (entity.getAdminRemarks() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getAdminRemarks());
        }
        if (entity.getLeaveId() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getLeaveId());
        }
      }
    };
    this.__updateAdapterOfPayslipEntity = new EntityDeletionOrUpdateAdapter<PayslipEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `payslips` SET `payslipId` = ?,`employeeId` = ?,`month` = ?,`year` = ?,`basicPay` = ?,`deductions` = ?,`netPay` = ?,`status` = ?,`approvedDate` = ? WHERE `payslipId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PayslipEntity entity) {
        if (entity.getPayslipId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getPayslipId());
        }
        if (entity.getEmployeeId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getEmployeeId());
        }
        if (entity.getMonth() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getMonth());
        }
        if (entity.getYear() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getYear());
        }
        statement.bindDouble(5, entity.getBasicPay());
        statement.bindDouble(6, entity.getDeductions());
        statement.bindDouble(7, entity.getNetPay());
        final String _tmp = __databaseConverters.fromPayslipStatus(entity.getStatus());
        if (_tmp == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, _tmp);
        }
        if (entity.getApprovedDate() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getApprovedDate());
        }
        if (entity.getPayslipId() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getPayslipId());
        }
      }
    };
    this.__preparedStmtOfDeleteUser = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM users WHERE userId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteBatch = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM batches WHERE batchId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteSubject = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM subjects WHERE subjectId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateUserPassword = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET password = ? WHERE userId = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertUsers(final List<UserEntity> users, final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfUserEntity.insert(users);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object insertUsersIfMissing(final List<UserEntity> users,
      final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfUserEntity_1.insert(users);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object insertBatches(final List<BatchEntity> batches,
      final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfBatchEntity.insert(batches);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object insertBatchesIfMissing(final List<BatchEntity> batches,
      final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfBatchEntity_1.insert(batches);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object insertSubjects(final List<SubjectEntity> subjects,
      final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSubjectEntity.insert(subjects);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object insertSubjectsIfMissing(final List<SubjectEntity> subjects,
      final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSubjectEntity_1.insert(subjects);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object insertLeaveRequests(final List<LeaveRequestEntity> requests,
      final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfLeaveRequestEntity.insert(requests);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object insertLeaveRequest(final LeaveRequestEntity request,
      final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfLeaveRequestEntity.insert(request);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object insertPayslips(final List<PayslipEntity> payslips,
      final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPayslipEntity.insert(payslips);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object insertPayslip(final PayslipEntity payslip, final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPayslipEntity.insert(payslip);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object insertAttendanceRecords(final List<AttendanceRecordEntity> records,
      final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfAttendanceRecordEntity.insert(records);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object insertUser(final UserEntity user, final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfUserEntity.insert(user);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object insertBatch(final BatchEntity batch, final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfBatchEntity.insert(batch);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object insertSubject(final SubjectEntity subject, final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSubjectEntity.insert(subject);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object updateLeaveRequest(final LeaveRequestEntity request,
      final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfLeaveRequestEntity.handle(request);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object updatePayslip(final PayslipEntity payslip, final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPayslipEntity.handle(payslip);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object deleteUser(final String id, final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteUser.acquire();
        int _argIndex = 1;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, id);
        }
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteUser.release(_stmt);
        }
      }
    }, arg1);
  }

  @Override
  public Object deleteBatch(final String id, final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteBatch.acquire();
        int _argIndex = 1;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, id);
        }
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteBatch.release(_stmt);
        }
      }
    }, arg1);
  }

  @Override
  public Object deleteSubject(final String id, final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteSubject.acquire();
        int _argIndex = 1;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, id);
        }
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteSubject.release(_stmt);
        }
      }
    }, arg1);
  }

  @Override
  public Object updateUserPassword(final String userId, final String newPassword,
      final Continuation<? super Unit> arg2) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateUserPassword.acquire();
        int _argIndex = 1;
        if (newPassword == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, newPassword);
        }
        _argIndex = 2;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, userId);
        }
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateUserPassword.release(_stmt);
        }
      }
    }, arg2);
  }

  @Override
  public Flow<List<UserEntity>> observeUsers() {
    final String _sql = "SELECT * FROM users ORDER BY name";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"users"}, new Callable<List<UserEntity>>() {
      @Override
      @NonNull
      public List<UserEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final int _cursorIndexOfDepartment = CursorUtil.getColumnIndexOrThrow(_cursor, "department");
          final int _cursorIndexOfDesignation = CursorUtil.getColumnIndexOrThrow(_cursor, "designation");
          final int _cursorIndexOfBasicSalary = CursorUtil.getColumnIndexOrThrow(_cursor, "basicSalary");
          final int _cursorIndexOfBatchId = CursorUtil.getColumnIndexOrThrow(_cursor, "batchId");
          final int _cursorIndexOfAssignedBatches = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedBatches");
          final int _cursorIndexOfAssignedSubjects = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedSubjects");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final List<UserEntity> _result = new ArrayList<UserEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final UserEntity _item;
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final UserRole _tmpRole;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfRole)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfRole);
            }
            _tmpRole = __databaseConverters.toUserRole(_tmp);
            final String _tmpDepartment;
            if (_cursor.isNull(_cursorIndexOfDepartment)) {
              _tmpDepartment = null;
            } else {
              _tmpDepartment = _cursor.getString(_cursorIndexOfDepartment);
            }
            final String _tmpDesignation;
            if (_cursor.isNull(_cursorIndexOfDesignation)) {
              _tmpDesignation = null;
            } else {
              _tmpDesignation = _cursor.getString(_cursorIndexOfDesignation);
            }
            final Double _tmpBasicSalary;
            if (_cursor.isNull(_cursorIndexOfBasicSalary)) {
              _tmpBasicSalary = null;
            } else {
              _tmpBasicSalary = _cursor.getDouble(_cursorIndexOfBasicSalary);
            }
            final String _tmpBatchId;
            if (_cursor.isNull(_cursorIndexOfBatchId)) {
              _tmpBatchId = null;
            } else {
              _tmpBatchId = _cursor.getString(_cursorIndexOfBatchId);
            }
            final String _tmpAssignedBatches;
            if (_cursor.isNull(_cursorIndexOfAssignedBatches)) {
              _tmpAssignedBatches = null;
            } else {
              _tmpAssignedBatches = _cursor.getString(_cursorIndexOfAssignedBatches);
            }
            final String _tmpAssignedSubjects;
            if (_cursor.isNull(_cursorIndexOfAssignedSubjects)) {
              _tmpAssignedSubjects = null;
            } else {
              _tmpAssignedSubjects = _cursor.getString(_cursorIndexOfAssignedSubjects);
            }
            final String _tmpPassword;
            if (_cursor.isNull(_cursorIndexOfPassword)) {
              _tmpPassword = null;
            } else {
              _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            }
            _item = new UserEntity(_tmpUserId,_tmpName,_tmpEmail,_tmpRole,_tmpDepartment,_tmpDesignation,_tmpBasicSalary,_tmpBatchId,_tmpAssignedBatches,_tmpAssignedSubjects,_tmpPassword);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<BatchEntity>> observeBatches() {
    final String _sql = "SELECT * FROM batches ORDER BY name";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"batches"}, new Callable<List<BatchEntity>>() {
      @Override
      @NonNull
      public List<BatchEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfBatchId = CursorUtil.getColumnIndexOrThrow(_cursor, "batchId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final List<BatchEntity> _result = new ArrayList<BatchEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final BatchEntity _item;
            final String _tmpBatchId;
            if (_cursor.isNull(_cursorIndexOfBatchId)) {
              _tmpBatchId = null;
            } else {
              _tmpBatchId = _cursor.getString(_cursorIndexOfBatchId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            _item = new BatchEntity(_tmpBatchId,_tmpName);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<SubjectEntity>> observeSubjects() {
    final String _sql = "SELECT * FROM subjects ORDER BY name";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"subjects"}, new Callable<List<SubjectEntity>>() {
      @Override
      @NonNull
      public List<SubjectEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfSubjectId = CursorUtil.getColumnIndexOrThrow(_cursor, "subjectId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfCode = CursorUtil.getColumnIndexOrThrow(_cursor, "code");
          final List<SubjectEntity> _result = new ArrayList<SubjectEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SubjectEntity _item;
            final String _tmpSubjectId;
            if (_cursor.isNull(_cursorIndexOfSubjectId)) {
              _tmpSubjectId = null;
            } else {
              _tmpSubjectId = _cursor.getString(_cursorIndexOfSubjectId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpCode;
            if (_cursor.isNull(_cursorIndexOfCode)) {
              _tmpCode = null;
            } else {
              _tmpCode = _cursor.getString(_cursorIndexOfCode);
            }
            _item = new SubjectEntity(_tmpSubjectId,_tmpName,_tmpCode);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<LeaveRequestEntity>> observeLeaveRequests() {
    final String _sql = "SELECT * FROM leave_requests ORDER BY startDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"leave_requests"}, new Callable<List<LeaveRequestEntity>>() {
      @Override
      @NonNull
      public List<LeaveRequestEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfLeaveId = CursorUtil.getColumnIndexOrThrow(_cursor, "leaveId");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
          final int _cursorIndexOfReason = CursorUtil.getColumnIndexOrThrow(_cursor, "reason");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfHrRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "hrRemarks");
          final int _cursorIndexOfAdminRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "adminRemarks");
          final List<LeaveRequestEntity> _result = new ArrayList<LeaveRequestEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LeaveRequestEntity _item;
            final String _tmpLeaveId;
            if (_cursor.isNull(_cursorIndexOfLeaveId)) {
              _tmpLeaveId = null;
            } else {
              _tmpLeaveId = _cursor.getString(_cursorIndexOfLeaveId);
            }
            final String _tmpEmployeeId;
            if (_cursor.isNull(_cursorIndexOfEmployeeId)) {
              _tmpEmployeeId = null;
            } else {
              _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
            }
            final String _tmpStartDate;
            if (_cursor.isNull(_cursorIndexOfStartDate)) {
              _tmpStartDate = null;
            } else {
              _tmpStartDate = _cursor.getString(_cursorIndexOfStartDate);
            }
            final String _tmpEndDate;
            if (_cursor.isNull(_cursorIndexOfEndDate)) {
              _tmpEndDate = null;
            } else {
              _tmpEndDate = _cursor.getString(_cursorIndexOfEndDate);
            }
            final String _tmpReason;
            if (_cursor.isNull(_cursorIndexOfReason)) {
              _tmpReason = null;
            } else {
              _tmpReason = _cursor.getString(_cursorIndexOfReason);
            }
            final LeaveStatus _tmpStatus;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __databaseConverters.toLeaveStatus(_tmp);
            final String _tmpHrRemarks;
            if (_cursor.isNull(_cursorIndexOfHrRemarks)) {
              _tmpHrRemarks = null;
            } else {
              _tmpHrRemarks = _cursor.getString(_cursorIndexOfHrRemarks);
            }
            final String _tmpAdminRemarks;
            if (_cursor.isNull(_cursorIndexOfAdminRemarks)) {
              _tmpAdminRemarks = null;
            } else {
              _tmpAdminRemarks = _cursor.getString(_cursorIndexOfAdminRemarks);
            }
            _item = new LeaveRequestEntity(_tmpLeaveId,_tmpEmployeeId,_tmpStartDate,_tmpEndDate,_tmpReason,_tmpStatus,_tmpHrRemarks,_tmpAdminRemarks);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<PayslipEntity>> observePayslips() {
    final String _sql = "SELECT * FROM payslips ORDER BY year DESC, month DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"payslips"}, new Callable<List<PayslipEntity>>() {
      @Override
      @NonNull
      public List<PayslipEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfPayslipId = CursorUtil.getColumnIndexOrThrow(_cursor, "payslipId");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "month");
          final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
          final int _cursorIndexOfBasicPay = CursorUtil.getColumnIndexOrThrow(_cursor, "basicPay");
          final int _cursorIndexOfDeductions = CursorUtil.getColumnIndexOrThrow(_cursor, "deductions");
          final int _cursorIndexOfNetPay = CursorUtil.getColumnIndexOrThrow(_cursor, "netPay");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfApprovedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedDate");
          final List<PayslipEntity> _result = new ArrayList<PayslipEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PayslipEntity _item;
            final String _tmpPayslipId;
            if (_cursor.isNull(_cursorIndexOfPayslipId)) {
              _tmpPayslipId = null;
            } else {
              _tmpPayslipId = _cursor.getString(_cursorIndexOfPayslipId);
            }
            final String _tmpEmployeeId;
            if (_cursor.isNull(_cursorIndexOfEmployeeId)) {
              _tmpEmployeeId = null;
            } else {
              _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
            }
            final String _tmpMonth;
            if (_cursor.isNull(_cursorIndexOfMonth)) {
              _tmpMonth = null;
            } else {
              _tmpMonth = _cursor.getString(_cursorIndexOfMonth);
            }
            final String _tmpYear;
            if (_cursor.isNull(_cursorIndexOfYear)) {
              _tmpYear = null;
            } else {
              _tmpYear = _cursor.getString(_cursorIndexOfYear);
            }
            final double _tmpBasicPay;
            _tmpBasicPay = _cursor.getDouble(_cursorIndexOfBasicPay);
            final double _tmpDeductions;
            _tmpDeductions = _cursor.getDouble(_cursorIndexOfDeductions);
            final double _tmpNetPay;
            _tmpNetPay = _cursor.getDouble(_cursorIndexOfNetPay);
            final PayslipStatus _tmpStatus;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __databaseConverters.toPayslipStatus(_tmp);
            final String _tmpApprovedDate;
            if (_cursor.isNull(_cursorIndexOfApprovedDate)) {
              _tmpApprovedDate = null;
            } else {
              _tmpApprovedDate = _cursor.getString(_cursorIndexOfApprovedDate);
            }
            _item = new PayslipEntity(_tmpPayslipId,_tmpEmployeeId,_tmpMonth,_tmpYear,_tmpBasicPay,_tmpDeductions,_tmpNetPay,_tmpStatus,_tmpApprovedDate);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<AttendanceRecordEntity>> observeAttendanceRecords() {
    final String _sql = "SELECT * FROM attendance_records ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"attendance_records"}, new Callable<List<AttendanceRecordEntity>>() {
      @Override
      @NonNull
      public List<AttendanceRecordEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfRecordId = CursorUtil.getColumnIndexOrThrow(_cursor, "recordId");
          final int _cursorIndexOfStudentId = CursorUtil.getColumnIndexOrThrow(_cursor, "studentId");
          final int _cursorIndexOfSubjectId = CursorUtil.getColumnIndexOrThrow(_cursor, "subjectId");
          final int _cursorIndexOfBatchId = CursorUtil.getColumnIndexOrThrow(_cursor, "batchId");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<AttendanceRecordEntity> _result = new ArrayList<AttendanceRecordEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final AttendanceRecordEntity _item;
            final String _tmpRecordId;
            if (_cursor.isNull(_cursorIndexOfRecordId)) {
              _tmpRecordId = null;
            } else {
              _tmpRecordId = _cursor.getString(_cursorIndexOfRecordId);
            }
            final String _tmpStudentId;
            if (_cursor.isNull(_cursorIndexOfStudentId)) {
              _tmpStudentId = null;
            } else {
              _tmpStudentId = _cursor.getString(_cursorIndexOfStudentId);
            }
            final String _tmpSubjectId;
            if (_cursor.isNull(_cursorIndexOfSubjectId)) {
              _tmpSubjectId = null;
            } else {
              _tmpSubjectId = _cursor.getString(_cursorIndexOfSubjectId);
            }
            final String _tmpBatchId;
            if (_cursor.isNull(_cursorIndexOfBatchId)) {
              _tmpBatchId = null;
            } else {
              _tmpBatchId = _cursor.getString(_cursorIndexOfBatchId);
            }
            final String _tmpDate;
            if (_cursor.isNull(_cursorIndexOfDate)) {
              _tmpDate = null;
            } else {
              _tmpDate = _cursor.getString(_cursorIndexOfDate);
            }
            final AttendanceStatus _tmpStatus;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __databaseConverters.toAttendanceStatus(_tmp);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item = new AttendanceRecordEntity(_tmpRecordId,_tmpStudentId,_tmpSubjectId,_tmpBatchId,_tmpDate,_tmpStatus,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object findUserByEmailOrId(final String identifier,
      final Continuation<? super UserEntity> arg1) {
    final String _sql = "\n"
            + "        SELECT * FROM users\n"
            + "        WHERE email = ? OR userId = ?\n"
            + "        LIMIT 1\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (identifier == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, identifier);
    }
    _argIndex = 2;
    if (identifier == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, identifier);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final int _cursorIndexOfDepartment = CursorUtil.getColumnIndexOrThrow(_cursor, "department");
          final int _cursorIndexOfDesignation = CursorUtil.getColumnIndexOrThrow(_cursor, "designation");
          final int _cursorIndexOfBasicSalary = CursorUtil.getColumnIndexOrThrow(_cursor, "basicSalary");
          final int _cursorIndexOfBatchId = CursorUtil.getColumnIndexOrThrow(_cursor, "batchId");
          final int _cursorIndexOfAssignedBatches = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedBatches");
          final int _cursorIndexOfAssignedSubjects = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedSubjects");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final UserRole _tmpRole;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfRole)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfRole);
            }
            _tmpRole = __databaseConverters.toUserRole(_tmp);
            final String _tmpDepartment;
            if (_cursor.isNull(_cursorIndexOfDepartment)) {
              _tmpDepartment = null;
            } else {
              _tmpDepartment = _cursor.getString(_cursorIndexOfDepartment);
            }
            final String _tmpDesignation;
            if (_cursor.isNull(_cursorIndexOfDesignation)) {
              _tmpDesignation = null;
            } else {
              _tmpDesignation = _cursor.getString(_cursorIndexOfDesignation);
            }
            final Double _tmpBasicSalary;
            if (_cursor.isNull(_cursorIndexOfBasicSalary)) {
              _tmpBasicSalary = null;
            } else {
              _tmpBasicSalary = _cursor.getDouble(_cursorIndexOfBasicSalary);
            }
            final String _tmpBatchId;
            if (_cursor.isNull(_cursorIndexOfBatchId)) {
              _tmpBatchId = null;
            } else {
              _tmpBatchId = _cursor.getString(_cursorIndexOfBatchId);
            }
            final String _tmpAssignedBatches;
            if (_cursor.isNull(_cursorIndexOfAssignedBatches)) {
              _tmpAssignedBatches = null;
            } else {
              _tmpAssignedBatches = _cursor.getString(_cursorIndexOfAssignedBatches);
            }
            final String _tmpAssignedSubjects;
            if (_cursor.isNull(_cursorIndexOfAssignedSubjects)) {
              _tmpAssignedSubjects = null;
            } else {
              _tmpAssignedSubjects = _cursor.getString(_cursorIndexOfAssignedSubjects);
            }
            final String _tmpPassword;
            if (_cursor.isNull(_cursorIndexOfPassword)) {
              _tmpPassword = null;
            } else {
              _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            }
            _result = new UserEntity(_tmpUserId,_tmpName,_tmpEmail,_tmpRole,_tmpDepartment,_tmpDesignation,_tmpBasicSalary,_tmpBatchId,_tmpAssignedBatches,_tmpAssignedSubjects,_tmpPassword);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, arg1);
  }

  @Override
  public Object getStudentsForBatch(final String batchId,
      final Continuation<? super List<UserEntity>> arg1) {
    final String _sql = "SELECT * FROM users WHERE role = 'STUDENT' AND batchId = ? ORDER BY name";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (batchId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, batchId);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<UserEntity>>() {
      @Override
      @NonNull
      public List<UserEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final int _cursorIndexOfDepartment = CursorUtil.getColumnIndexOrThrow(_cursor, "department");
          final int _cursorIndexOfDesignation = CursorUtil.getColumnIndexOrThrow(_cursor, "designation");
          final int _cursorIndexOfBasicSalary = CursorUtil.getColumnIndexOrThrow(_cursor, "basicSalary");
          final int _cursorIndexOfBatchId = CursorUtil.getColumnIndexOrThrow(_cursor, "batchId");
          final int _cursorIndexOfAssignedBatches = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedBatches");
          final int _cursorIndexOfAssignedSubjects = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedSubjects");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final List<UserEntity> _result = new ArrayList<UserEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final UserEntity _item;
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final UserRole _tmpRole;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfRole)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfRole);
            }
            _tmpRole = __databaseConverters.toUserRole(_tmp);
            final String _tmpDepartment;
            if (_cursor.isNull(_cursorIndexOfDepartment)) {
              _tmpDepartment = null;
            } else {
              _tmpDepartment = _cursor.getString(_cursorIndexOfDepartment);
            }
            final String _tmpDesignation;
            if (_cursor.isNull(_cursorIndexOfDesignation)) {
              _tmpDesignation = null;
            } else {
              _tmpDesignation = _cursor.getString(_cursorIndexOfDesignation);
            }
            final Double _tmpBasicSalary;
            if (_cursor.isNull(_cursorIndexOfBasicSalary)) {
              _tmpBasicSalary = null;
            } else {
              _tmpBasicSalary = _cursor.getDouble(_cursorIndexOfBasicSalary);
            }
            final String _tmpBatchId;
            if (_cursor.isNull(_cursorIndexOfBatchId)) {
              _tmpBatchId = null;
            } else {
              _tmpBatchId = _cursor.getString(_cursorIndexOfBatchId);
            }
            final String _tmpAssignedBatches;
            if (_cursor.isNull(_cursorIndexOfAssignedBatches)) {
              _tmpAssignedBatches = null;
            } else {
              _tmpAssignedBatches = _cursor.getString(_cursorIndexOfAssignedBatches);
            }
            final String _tmpAssignedSubjects;
            if (_cursor.isNull(_cursorIndexOfAssignedSubjects)) {
              _tmpAssignedSubjects = null;
            } else {
              _tmpAssignedSubjects = _cursor.getString(_cursorIndexOfAssignedSubjects);
            }
            final String _tmpPassword;
            if (_cursor.isNull(_cursorIndexOfPassword)) {
              _tmpPassword = null;
            } else {
              _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            }
            _item = new UserEntity(_tmpUserId,_tmpName,_tmpEmail,_tmpRole,_tmpDepartment,_tmpDesignation,_tmpBasicSalary,_tmpBatchId,_tmpAssignedBatches,_tmpAssignedSubjects,_tmpPassword);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, arg1);
  }

  @Override
  public Object getEmployees(final Continuation<? super List<UserEntity>> arg0) {
    final String _sql = "SELECT * FROM users WHERE role != 'STUDENT' ORDER BY name";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<UserEntity>>() {
      @Override
      @NonNull
      public List<UserEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final int _cursorIndexOfDepartment = CursorUtil.getColumnIndexOrThrow(_cursor, "department");
          final int _cursorIndexOfDesignation = CursorUtil.getColumnIndexOrThrow(_cursor, "designation");
          final int _cursorIndexOfBasicSalary = CursorUtil.getColumnIndexOrThrow(_cursor, "basicSalary");
          final int _cursorIndexOfBatchId = CursorUtil.getColumnIndexOrThrow(_cursor, "batchId");
          final int _cursorIndexOfAssignedBatches = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedBatches");
          final int _cursorIndexOfAssignedSubjects = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedSubjects");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final List<UserEntity> _result = new ArrayList<UserEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final UserEntity _item;
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final UserRole _tmpRole;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfRole)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfRole);
            }
            _tmpRole = __databaseConverters.toUserRole(_tmp);
            final String _tmpDepartment;
            if (_cursor.isNull(_cursorIndexOfDepartment)) {
              _tmpDepartment = null;
            } else {
              _tmpDepartment = _cursor.getString(_cursorIndexOfDepartment);
            }
            final String _tmpDesignation;
            if (_cursor.isNull(_cursorIndexOfDesignation)) {
              _tmpDesignation = null;
            } else {
              _tmpDesignation = _cursor.getString(_cursorIndexOfDesignation);
            }
            final Double _tmpBasicSalary;
            if (_cursor.isNull(_cursorIndexOfBasicSalary)) {
              _tmpBasicSalary = null;
            } else {
              _tmpBasicSalary = _cursor.getDouble(_cursorIndexOfBasicSalary);
            }
            final String _tmpBatchId;
            if (_cursor.isNull(_cursorIndexOfBatchId)) {
              _tmpBatchId = null;
            } else {
              _tmpBatchId = _cursor.getString(_cursorIndexOfBatchId);
            }
            final String _tmpAssignedBatches;
            if (_cursor.isNull(_cursorIndexOfAssignedBatches)) {
              _tmpAssignedBatches = null;
            } else {
              _tmpAssignedBatches = _cursor.getString(_cursorIndexOfAssignedBatches);
            }
            final String _tmpAssignedSubjects;
            if (_cursor.isNull(_cursorIndexOfAssignedSubjects)) {
              _tmpAssignedSubjects = null;
            } else {
              _tmpAssignedSubjects = _cursor.getString(_cursorIndexOfAssignedSubjects);
            }
            final String _tmpPassword;
            if (_cursor.isNull(_cursorIndexOfPassword)) {
              _tmpPassword = null;
            } else {
              _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            }
            _item = new UserEntity(_tmpUserId,_tmpName,_tmpEmail,_tmpRole,_tmpDepartment,_tmpDesignation,_tmpBasicSalary,_tmpBatchId,_tmpAssignedBatches,_tmpAssignedSubjects,_tmpPassword);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, arg0);
  }

  @Override
  public Object getLeaveRequestById(final String leaveId,
      final Continuation<? super LeaveRequestEntity> arg1) {
    final String _sql = "SELECT * FROM leave_requests WHERE leaveId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (leaveId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, leaveId);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<LeaveRequestEntity>() {
      @Override
      @Nullable
      public LeaveRequestEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfLeaveId = CursorUtil.getColumnIndexOrThrow(_cursor, "leaveId");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
          final int _cursorIndexOfReason = CursorUtil.getColumnIndexOrThrow(_cursor, "reason");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfHrRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "hrRemarks");
          final int _cursorIndexOfAdminRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "adminRemarks");
          final LeaveRequestEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpLeaveId;
            if (_cursor.isNull(_cursorIndexOfLeaveId)) {
              _tmpLeaveId = null;
            } else {
              _tmpLeaveId = _cursor.getString(_cursorIndexOfLeaveId);
            }
            final String _tmpEmployeeId;
            if (_cursor.isNull(_cursorIndexOfEmployeeId)) {
              _tmpEmployeeId = null;
            } else {
              _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
            }
            final String _tmpStartDate;
            if (_cursor.isNull(_cursorIndexOfStartDate)) {
              _tmpStartDate = null;
            } else {
              _tmpStartDate = _cursor.getString(_cursorIndexOfStartDate);
            }
            final String _tmpEndDate;
            if (_cursor.isNull(_cursorIndexOfEndDate)) {
              _tmpEndDate = null;
            } else {
              _tmpEndDate = _cursor.getString(_cursorIndexOfEndDate);
            }
            final String _tmpReason;
            if (_cursor.isNull(_cursorIndexOfReason)) {
              _tmpReason = null;
            } else {
              _tmpReason = _cursor.getString(_cursorIndexOfReason);
            }
            final LeaveStatus _tmpStatus;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __databaseConverters.toLeaveStatus(_tmp);
            final String _tmpHrRemarks;
            if (_cursor.isNull(_cursorIndexOfHrRemarks)) {
              _tmpHrRemarks = null;
            } else {
              _tmpHrRemarks = _cursor.getString(_cursorIndexOfHrRemarks);
            }
            final String _tmpAdminRemarks;
            if (_cursor.isNull(_cursorIndexOfAdminRemarks)) {
              _tmpAdminRemarks = null;
            } else {
              _tmpAdminRemarks = _cursor.getString(_cursorIndexOfAdminRemarks);
            }
            _result = new LeaveRequestEntity(_tmpLeaveId,_tmpEmployeeId,_tmpStartDate,_tmpEndDate,_tmpReason,_tmpStatus,_tmpHrRemarks,_tmpAdminRemarks);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, arg1);
  }

  @Override
  public Object getPayslipById(final String payslipId,
      final Continuation<? super PayslipEntity> arg1) {
    final String _sql = "SELECT * FROM payslips WHERE payslipId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (payslipId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, payslipId);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<PayslipEntity>() {
      @Override
      @Nullable
      public PayslipEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfPayslipId = CursorUtil.getColumnIndexOrThrow(_cursor, "payslipId");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "month");
          final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
          final int _cursorIndexOfBasicPay = CursorUtil.getColumnIndexOrThrow(_cursor, "basicPay");
          final int _cursorIndexOfDeductions = CursorUtil.getColumnIndexOrThrow(_cursor, "deductions");
          final int _cursorIndexOfNetPay = CursorUtil.getColumnIndexOrThrow(_cursor, "netPay");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfApprovedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedDate");
          final PayslipEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpPayslipId;
            if (_cursor.isNull(_cursorIndexOfPayslipId)) {
              _tmpPayslipId = null;
            } else {
              _tmpPayslipId = _cursor.getString(_cursorIndexOfPayslipId);
            }
            final String _tmpEmployeeId;
            if (_cursor.isNull(_cursorIndexOfEmployeeId)) {
              _tmpEmployeeId = null;
            } else {
              _tmpEmployeeId = _cursor.getString(_cursorIndexOfEmployeeId);
            }
            final String _tmpMonth;
            if (_cursor.isNull(_cursorIndexOfMonth)) {
              _tmpMonth = null;
            } else {
              _tmpMonth = _cursor.getString(_cursorIndexOfMonth);
            }
            final String _tmpYear;
            if (_cursor.isNull(_cursorIndexOfYear)) {
              _tmpYear = null;
            } else {
              _tmpYear = _cursor.getString(_cursorIndexOfYear);
            }
            final double _tmpBasicPay;
            _tmpBasicPay = _cursor.getDouble(_cursorIndexOfBasicPay);
            final double _tmpDeductions;
            _tmpDeductions = _cursor.getDouble(_cursorIndexOfDeductions);
            final double _tmpNetPay;
            _tmpNetPay = _cursor.getDouble(_cursorIndexOfNetPay);
            final PayslipStatus _tmpStatus;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __databaseConverters.toPayslipStatus(_tmp);
            final String _tmpApprovedDate;
            if (_cursor.isNull(_cursorIndexOfApprovedDate)) {
              _tmpApprovedDate = null;
            } else {
              _tmpApprovedDate = _cursor.getString(_cursorIndexOfApprovedDate);
            }
            _result = new PayslipEntity(_tmpPayslipId,_tmpEmployeeId,_tmpMonth,_tmpYear,_tmpBasicPay,_tmpDeductions,_tmpNetPay,_tmpStatus,_tmpApprovedDate);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, arg1);
  }

  @Override
  public Object getUserCount(final Continuation<? super Integer> arg0) {
    final String _sql = "SELECT COUNT(*) FROM users";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, arg0);
  }

  @Override
  public Object getUserCountByRole(final String role, final Continuation<? super Integer> arg1) {
    final String _sql = "SELECT COUNT(*) FROM users WHERE role = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (role == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, role);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, arg1);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
