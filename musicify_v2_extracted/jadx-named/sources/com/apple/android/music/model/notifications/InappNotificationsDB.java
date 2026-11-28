package com.apple.android.music.model.notifications;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Handler;
import android.os.Looper;
import android.provider.BaseColumns;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25928n;
import p1000zh.InterfaceC25930p;
import p118F9.C1364j;
import p270Mh.C3747a;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p455Vh.C7220a;
import p475Wh.C7482a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class InappNotificationsDB extends SQLiteOpenHelper implements NotificationsDB {
    private static final String DB_NAME = "inappnotifications.db";
    private static final int DB_VERSION = 2;
    private static NotificationsDB INAPP_DB_INSTANCE = null;
    private static final int MESSAGE_UPDATE_DB_BY_BANNER_SET_ID = 0;
    private static final String SQL_CREATE_INAPP_NOTIFICATIONS_TABLE = "CREATE TABLE IF NOT EXISTS inapp_notifications (serialNumber LONG DEFAULT 0 PRIMARY KEY, bundleId TEXT, bannerId TEXT, banner_set_id TEXT, target TEXT, command TEXT, command_message_type TEXT, command_message_priority INTEGER DEFAULT -1,notBefore LONG NOT NULL DEFAULT current_timestamp, notAfter LONG NOT NULL DEFAULT current_timestamp, maxUsageCount INTEGER DEFAULT 300, currentUsageCount INTEGER DEFAULT 0, template TEXT, banner_clicked INTEGER DEFAULT 0, parameters TEXT);";
    private static final String SQL_DROP_INAPP_NOTIF_TABLE = "DROP TABLE IF EXISTS inapp_notifications";
    private static final String TAG = "InappNotificationsDB";

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f46785a = 0;
    private static ExecutorService exService;
    private List<DBChangeListener> dbChangeListeners;
    private Handler handler;

    /* JADX INFO: renamed from: com.apple.android.music.model.notifications.InappNotificationsDB$7 */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C133757 {

        /* JADX INFO: renamed from: $SwitchMap$com$apple$android$music$model$notifications$InappNotifcationCommandType */
        static final /* synthetic */ int[] f46786x664a4f47;

        static {
            int[] iArr = new int[InappNotifcationCommandType.values().length];
            f46786x664a4f47 = iArr;
            try {
                iArr[InappNotifcationCommandType.RESTORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46786x664a4f47[InappNotifcationCommandType.REMOVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46786x664a4f47[InappNotifcationCommandType.REMOVE_ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class InappNotificationsEntry implements BaseColumns {
        public static final String COLUMN_NAME_BANNERID = "bannerId";
        public static final String COLUMN_NAME_BANNER_CLICKED = "banner_clicked";
        public static final String COLUMN_NAME_BANNER_SET_ID = "banner_set_id";
        public static final String COLUMN_NAME_BUNDLEID = "bundleId";
        public static final String COLUMN_NAME_COMMAND = "command";
        public static final String COLUMN_NAME_COMMAND_MESSAGETYPE = "command_message_type";
        public static final String COLUMN_NAME_COMMAND_MESSAGE_PRIORITY = "command_message_priority";
        public static final String COLUMN_NAME_CURRENTUSAGECOUNT = "currentUsageCount";
        public static final String COLUMN_NAME_EXPIRES_AT = "notAfter";
        public static final String COLUMN_NAME_MAXUSAGECOUNT = "maxUsageCount";
        public static final String COLUMN_NAME_SERIALNUMBER = "serialNumber";
        public static final String COLUMN_NAME_STARTS_AT = "notBefore";
        public static final String COLUMN_NAME_TARGET = "target";
        public static final String COLUMN_NAME_TEMPLATE = "template";
        public static final String COLUMN_NAME_TEMPLATE_PARAMETERS = "parameters";
        public static final String TABLE_NAME = "inapp_notifications";
    }

    public InappNotificationsDB(Context context) {
        super(context.getApplicationContext(), DB_NAME, (SQLiteDatabase.CursorFactory) null, 2);
        if (this.handler == null) {
            this.handler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.apple.android.music.model.notifications.InappNotificationsDB.1
                @Override // android.os.Handler.Callback
                public boolean handleMessage(android.os.Message message) {
                    if (message.what != 0) {
                        return false;
                    }
                    InappNotificationsDB.this.updateListenersForBannerSetId((String) message.obj);
                    return false;
                }
            });
        }
    }

    private void deleteNotificationById(String str) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        writableDatabase.delete(InappNotificationsEntry.TABLE_NAME, "bannerId=?", new String[]{str});
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        writableDatabase.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InappPayload getCurrentValidNotification(String str) {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        String str2 = String.format("SELECT * FROM %s WHERE %s=='%s' AND %s=='%s' AND (" + System.currentTimeMillis() + " BETWEEN %s AND %s) AND %s < %s AND %s == 0 ORDER BY %s DESC, %s DESC LIMIT 1", InappNotificationsEntry.TABLE_NAME, InappNotificationsEntry.COLUMN_NAME_TARGET, str, InappNotificationsEntry.COLUMN_NAME_COMMAND, InappNotifcationCommandType.ADD.getCommand(), InappNotificationsEntry.COLUMN_NAME_STARTS_AT, InappNotificationsEntry.COLUMN_NAME_EXPIRES_AT, InappNotificationsEntry.COLUMN_NAME_CURRENTUSAGECOUNT, InappNotificationsEntry.COLUMN_NAME_MAXUSAGECOUNT, InappNotificationsEntry.COLUMN_NAME_BANNER_CLICKED, InappNotificationsEntry.COLUMN_NAME_COMMAND_MESSAGE_PRIORITY, InappNotificationsEntry.COLUMN_NAME_SERIALNUMBER);
        Thread.currentThread().getName();
        InappPayload inappPayloadPopulatePayloadItemFromCursor = null;
        Cursor cursorRawQuery = readableDatabase.rawQuery(str2, null);
        try {
            try {
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        if (inappPayloadPopulatePayloadItemFromCursor == null) {
                            inappPayloadPopulatePayloadItemFromCursor = populatePayloadItemFromCursor(cursorRawQuery);
                            if (inappPayloadPopulatePayloadItemFromCursor != null) {
                                inappPayloadPopulatePayloadItemFromCursor.toString();
                            }
                        }
                    } while (cursorRawQuery.moveToNext());
                }
                if (inappPayloadPopulatePayloadItemFromCursor != null) {
                    inappPayloadPopulatePayloadItemFromCursor.toString();
                }
                if (!cursorRawQuery.isClosed()) {
                    cursorRawQuery.close();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                }
            }
            return inappPayloadPopulatePayloadItemFromCursor;
        } catch (Throwable th2) {
            if (cursorRawQuery == null || cursorRawQuery.isClosed()) {
                throw th2;
            }
            cursorRawQuery.close();
            throw th2;
        }
    }

    public static synchronized NotificationsDB getInstance(Context context) {
        try {
            if (exService == null) {
                exService = Executors.newSingleThreadExecutor();
            }
            if (INAPP_DB_INSTANCE == null) {
                INAPP_DB_INSTANCE = new InappNotificationsDB(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return INAPP_DB_INSTANCE;
    }

    private InappPayload getNotificationForBannerSetId(String str) {
        String strM2297c = C1364j.m2297c("SELECT * FROM inapp_notifications WHERE banner_set_id=='", str, "' LIMIT 1");
        SQLiteDatabase readableDatabase = getReadableDatabase();
        Cursor cursorRawQuery = readableDatabase.rawQuery(strM2297c, null);
        try {
            InappPayload inappPayloadPopulatePayloadItemFromCursor = cursorRawQuery.moveToFirst() ? populatePayloadItemFromCursor(cursorRawQuery) : null;
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            readableDatabase.close();
            return inappPayloadPopulatePayloadItemFromCursor;
        } catch (Exception unused) {
            if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            readableDatabase.close();
            return null;
        } catch (Throwable th2) {
            if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            readableDatabase.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleInappNotification(SQLiteDatabase sQLiteDatabase, InappPayload inappPayload) {
        Thread.currentThread().getName();
        InappNotifcationCommandType commandType = inappPayload.getCommandType();
        if (commandType == InappNotifcationCommandType.ADD) {
            updateNotification(sQLiteDatabase, inappPayload);
            return;
        }
        if (commandType == InappNotifcationCommandType.REMOVE_ALL) {
            deleteAllNotifications(sQLiteDatabase);
            return;
        }
        InappNotifcationCommandType inappNotifcationCommandType = InappNotifcationCommandType.RESTORE;
        if (commandType == inappNotifcationCommandType) {
            deleteAllNotifications(sQLiteDatabase);
            updateListeners(inappNotifcationCommandType, null);
        } else if (commandType == InappNotifcationCommandType.REMOVE) {
            deleteNotificationById(sQLiteDatabase, inappPayload.getBannerId());
        } else {
            Objects.toString(inappPayload.getCommandType());
        }
    }

    public static void injectInAppNotificationDB(NotificationsDB notificationsDB) {
        INAPP_DB_INSTANCE = notificationsDB;
    }

    private void insertNotification(SQLiteDatabase sQLiteDatabase, InappPayload inappPayload) {
        inappPayload.toString();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(InappNotificationsEntry.COLUMN_NAME_BANNERID, inappPayload.getBannerId());
            contentValues.put(InappNotificationsEntry.COLUMN_NAME_BANNER_SET_ID, inappPayload.getBannerSetId());
            if (inappPayload.getBannerTarget() != null) {
                contentValues.put(InappNotificationsEntry.COLUMN_NAME_TARGET, inappPayload.getBannerTarget().getLocation());
            }
            contentValues.put(InappNotificationsEntry.COLUMN_NAME_COMMAND, inappPayload.getCommandType().getCommand());
            contentValues.put(InappNotificationsEntry.COLUMN_NAME_SERIALNUMBER, Long.valueOf(inappPayload.getSerialNumber()));
            if (inappPayload.getCommandPayload() != null) {
                contentValues.put(InappNotificationsEntry.COLUMN_NAME_EXPIRES_AT, Long.valueOf(inappPayload.getCommandPayload().getNotAfter()));
                contentValues.put(InappNotificationsEntry.COLUMN_NAME_STARTS_AT, Long.valueOf(inappPayload.getCommandPayload().getNotBefore()));
                contentValues.put(InappNotificationsEntry.COLUMN_NAME_MAXUSAGECOUNT, Integer.valueOf(inappPayload.getCommandPayload().getMaxUsage()));
                contentValues.put(InappNotificationsEntry.COLUMN_NAME_CURRENTUSAGECOUNT, Integer.valueOf(inappPayload.getViewCount()));
                if (inappPayload.getCommandPayload().getMessageType() != null) {
                    contentValues.put(InappNotificationsEntry.COLUMN_NAME_COMMAND_MESSAGETYPE, inappPayload.getCommandPayload().getMessageType().getMessageType());
                } else {
                    contentValues.put(InappNotificationsEntry.COLUMN_NAME_COMMAND_MESSAGETYPE, CommandPayload.InAppMessageType.Carousel.getMessageType());
                }
                contentValues.put(InappNotificationsEntry.COLUMN_NAME_TEMPLATE_PARAMETERS, new Gson().toJson(inappPayload.getCommandPayload().getParameters()));
            }
            sQLiteDatabase.insertOrThrow(InappNotificationsEntry.TABLE_NAME, null, contentValues);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private InappPayload populatePayloadItemFromCursor(Cursor cursor) {
        InappPayload inappPayload = new InappPayload();
        inappPayload.setSerialNumber(cursor.getLong(cursor.getColumnIndex(InappNotificationsEntry.COLUMN_NAME_SERIALNUMBER)));
        inappPayload.setBannerId(cursor.getString(cursor.getColumnIndex(InappNotificationsEntry.COLUMN_NAME_BANNERID)));
        inappPayload.setBannerTarget(BannerTargetLocation.getEnum(cursor.getString(cursor.getColumnIndex(InappNotificationsEntry.COLUMN_NAME_TARGET))));
        inappPayload.setCommandType(InappNotifcationCommandType.getEnum(cursor.getString(cursor.getColumnIndex(InappNotificationsEntry.COLUMN_NAME_COMMAND))));
        inappPayload.setBannerSetId(cursor.getString(cursor.getColumnIndex(InappNotificationsEntry.COLUMN_NAME_BANNER_SET_ID)));
        if (inappPayload.getCommandType() == InappNotifcationCommandType.ADD) {
            CommandPayload commandPayload = new CommandPayload();
            commandPayload.setMessageType(CommandPayload.InAppMessageType.getEnum(cursor.getString(cursor.getColumnIndex(InappNotificationsEntry.COLUMN_NAME_COMMAND_MESSAGETYPE))));
            commandPayload.setPriority(cursor.getInt(cursor.getColumnIndex(InappNotificationsEntry.COLUMN_NAME_COMMAND_MESSAGE_PRIORITY)));
            commandPayload.setNotBefore(cursor.getLong(cursor.getColumnIndex(InappNotificationsEntry.COLUMN_NAME_STARTS_AT)));
            commandPayload.setNotAfter(cursor.getLong(cursor.getColumnIndex(InappNotificationsEntry.COLUMN_NAME_EXPIRES_AT)));
            commandPayload.setMaxUsage(cursor.getInt(cursor.getColumnIndex(InappNotificationsEntry.COLUMN_NAME_MAXUSAGECOUNT)));
            commandPayload.setParameterString(cursor.getString(cursor.getColumnIndex(InappNotificationsEntry.COLUMN_NAME_TEMPLATE_PARAMETERS)));
            commandPayload.setCurrentUsage(cursor.getInt(cursor.getColumnIndex(InappNotificationsEntry.COLUMN_NAME_CURRENTUSAGECOUNT)));
            inappPayload.setCommandPayload(commandPayload);
        }
        return inappPayload;
    }

    private void updateListeners(InappNotifcationCommandType inappNotifcationCommandType, String str) {
        List<DBChangeListener> list;
        if (inappNotifcationCommandType == InappNotifcationCommandType.ADD || (list = this.dbChangeListeners) == null) {
            return;
        }
        for (DBChangeListener dBChangeListener : list) {
            int i10 = C133757.f46786x664a4f47[inappNotifcationCommandType.ordinal()];
            if (i10 == 1) {
                Objects.toString(dBChangeListener);
                dBChangeListener.onUpgradeNeeded(true);
            } else if (i10 == 2) {
                Objects.toString(dBChangeListener);
                dBChangeListener.onItemRemoved(str);
            } else if (i10 != 3) {
                inappNotifcationCommandType.toString();
            } else {
                Objects.toString(dBChangeListener);
                dBChangeListener.onTableDropped();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateListenersForBannerSetId(String str) {
        List<DBChangeListener> list = this.dbChangeListeners;
        if (list != null) {
            for (DBChangeListener dBChangeListener : list) {
                Objects.toString(dBChangeListener);
                dBChangeListener.onItemUpdatedByBannerSetId(str);
            }
        }
    }

    private void updateNotification(SQLiteDatabase sQLiteDatabase, InappPayload inappPayload) {
        sQLiteDatabase.delete(InappNotificationsEntry.TABLE_NAME, "bannerId=?", new String[]{inappPayload.getBannerId()});
        insertNotification(sQLiteDatabase, inappPayload);
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public void addDBChangeListener(DBChangeListener dBChangeListener) {
        Objects.toString(dBChangeListener);
        if (dBChangeListener != null) {
            if (this.dbChangeListeners == null) {
                this.dbChangeListeners = new ArrayList(1);
            }
            this.dbChangeListeners.add(dBChangeListener);
        }
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public void deleteAllNotifications() {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        writableDatabase.delete(InappNotificationsEntry.TABLE_NAME, null, null);
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        writableDatabase.close();
        updateListeners(InappNotifcationCommandType.REMOVE_ALL, null);
    }

    public List<InappPayload> getAllNotificationsForTarget(String str) {
        String strM2297c = C1364j.m2297c("SELECT * FROM inapp_notifications WHERE target=='", str, "'");
        ArrayList arrayList = new ArrayList(1);
        SQLiteDatabase readableDatabase = getReadableDatabase();
        Cursor cursorRawQuery = readableDatabase.rawQuery(strM2297c, null);
        try {
            if (cursorRawQuery.moveToFirst()) {
                do {
                    arrayList.add(populatePayloadItemFromCursor(cursorRawQuery));
                } while (cursorRawQuery.moveToNext());
            }
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            readableDatabase.close();
            return arrayList;
        } catch (Exception unused) {
            if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            readableDatabase.close();
            return arrayList;
        } catch (Throwable th2) {
            if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            readableDatabase.close();
            throw th2;
        }
    }

    public List<InappPayload> getCurrentValidNotifications(String str) {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        Cursor cursorRawQuery = readableDatabase.rawQuery(String.format("SELECT * FROM %s WHERE %s=='%s' AND %s=='%s' AND (" + System.currentTimeMillis() + " BETWEEN %s AND %s) AND %s<%s ORDER BY %s DESC, %s DESC", InappNotificationsEntry.TABLE_NAME, InappNotificationsEntry.COLUMN_NAME_TARGET, str, InappNotificationsEntry.COLUMN_NAME_COMMAND, InappNotifcationCommandType.ADD.getCommand(), InappNotificationsEntry.COLUMN_NAME_STARTS_AT, InappNotificationsEntry.COLUMN_NAME_EXPIRES_AT, InappNotificationsEntry.COLUMN_NAME_CURRENTUSAGECOUNT, InappNotificationsEntry.COLUMN_NAME_MAXUSAGECOUNT, InappNotificationsEntry.COLUMN_NAME_COMMAND_MESSAGE_PRIORITY, InappNotificationsEntry.COLUMN_NAME_SERIALNUMBER), null);
        ArrayList arrayList = new ArrayList(1);
        try {
            try {
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        arrayList.add(populatePayloadItemFromCursor(cursorRawQuery));
                    } while (cursorRawQuery.moveToNext());
                }
                if (!cursorRawQuery.isClosed()) {
                    cursorRawQuery.close();
                }
                readableDatabase.close();
                return arrayList;
            } catch (Exception e10) {
                e10.printStackTrace();
                if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                    cursorRawQuery.close();
                }
                readableDatabase.close();
                return arrayList;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            readableDatabase.close();
            throw th2;
        }
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public AbstractC25927m<InappPayload> getNotificationSingle(final String str) {
        C3747a c3747a = new C3747a(new InterfaceC25930p<InappPayload>() { // from class: com.apple.android.music.model.notifications.InappNotificationsDB.4
            @Override // p1000zh.InterfaceC25930p
            public void subscribe(InterfaceC25928n<InappPayload> interfaceC25928n) throws Exception {
                InappPayload currentValidNotification = InappNotificationsDB.this.getCurrentValidNotification(str);
                C3747a.a aVar = (C3747a.a) interfaceC25928n;
                if (aVar.mo318e()) {
                    return;
                }
                if (currentValidNotification != null) {
                    aVar.m5758a(currentValidNotification);
                    return;
                }
                Throwable th2 = new Throwable("no currently valid notification");
                if (aVar.m5760c(th2)) {
                    return;
                }
                C7220a.m9702a(th2);
            }
        });
        ExecutorService executorService = exService;
        C4518o c4518o = C7482a.f25397a;
        return c3747a.m32296l(new C4507d(executorService));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(SQL_CREATE_INAPP_NOTIFICATIONS_TABLE);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i11 == 2) {
            sQLiteDatabase.execSQL("ALTER TABLE inapp_notifications ADD COLUMN banner_set_id TEXT");
            sQLiteDatabase.execSQL("ALTER TABLE inapp_notifications ADD COLUMN banner_clicked INTEGER DEFAULT 0");
        } else {
            sQLiteDatabase.execSQL(SQL_DROP_INAPP_NOTIF_TABLE);
            onCreate(sQLiteDatabase);
        }
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public void removeDBChangeListener(DBChangeListener dBChangeListener) {
        Objects.toString(dBChangeListener);
        List<DBChangeListener> list = this.dbChangeListeners;
        if (list != null) {
            list.remove(dBChangeListener);
        }
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public void setBannerSetClicked(final String str) {
        exService.submit(new Runnable() { // from class: com.apple.android.music.model.notifications.InappNotificationsDB.6
            @Override // java.lang.Runnable
            public void run() {
                SQLiteDatabase writableDatabase = InappNotificationsDB.this.getWritableDatabase();
                writableDatabase.beginTransaction();
                ContentValues contentValues = new ContentValues();
                contentValues.put(InappNotificationsEntry.COLUMN_NAME_BANNER_CLICKED, (Integer) 1);
                writableDatabase.update(InappNotificationsEntry.TABLE_NAME, contentValues, "banner_set_id=?", new String[]{str});
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                writableDatabase.close();
                android.os.Message messageObtainMessage = InappNotificationsDB.this.handler.obtainMessage(0);
                messageObtainMessage.obj = str;
                InappNotificationsDB.this.handler.sendMessage(messageObtainMessage);
            }
        });
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public void updateCurrentUsage(final String str, final int i10) {
        exService.submit(new Runnable() { // from class: com.apple.android.music.model.notifications.InappNotificationsDB.5
            @Override // java.lang.Runnable
            public void run() {
                SQLiteDatabase writableDatabase = InappNotificationsDB.this.getWritableDatabase();
                writableDatabase.beginTransaction();
                ContentValues contentValues = new ContentValues();
                contentValues.put(InappNotificationsEntry.COLUMN_NAME_CURRENTUSAGECOUNT, Integer.valueOf(i10));
                int i11 = InappNotificationsDB.f46785a;
                writableDatabase.update(InappNotificationsEntry.TABLE_NAME, contentValues, "bannerId=?", new String[]{str});
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                writableDatabase.close();
            }
        });
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public void updateNotifications(final List<InappPayload> list) {
        exService.submit(new Runnable() { // from class: com.apple.android.music.model.notifications.InappNotificationsDB.3
            @Override // java.lang.Runnable
            public void run() {
                List list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                SQLiteDatabase writableDatabase = InappNotificationsDB.this.getWritableDatabase();
                writableDatabase.beginTransaction();
                for (InappPayload inappPayload : list) {
                    int i10 = InappNotificationsDB.f46785a;
                    Objects.toString(inappPayload.getCommandType());
                    Thread.currentThread().getName();
                    InappNotificationsDB.this.handleInappNotification(writableDatabase, inappPayload);
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                writableDatabase.close();
            }
        });
    }

    private void updateNotification(InappPayload inappPayload) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        writableDatabase.delete(InappNotificationsEntry.TABLE_NAME, "bannerId=?", new String[]{inappPayload.getBannerId()});
        insertNotification(writableDatabase, inappPayload);
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        writableDatabase.close();
    }

    private void deleteNotificationById(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.delete(InappNotificationsEntry.TABLE_NAME, "bannerId=?", new String[]{str});
        Thread.currentThread().getName();
        updateListeners(InappNotifcationCommandType.REMOVE, str);
    }

    private void deleteAllNotifications(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.delete(InappNotificationsEntry.TABLE_NAME, null, null);
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public void handleInappNotification(final InappPayload inappPayload) {
        exService.submit(new Runnable() { // from class: com.apple.android.music.model.notifications.InappNotificationsDB.2
            @Override // java.lang.Runnable
            public void run() {
                SQLiteDatabase writableDatabase = InappNotificationsDB.this.getWritableDatabase();
                writableDatabase.beginTransaction();
                InappNotificationsDB.this.handleInappNotification(writableDatabase, inappPayload);
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                writableDatabase.close();
            }
        });
    }

    public void insertNotification(InappPayload inappPayload) throws IllegalStateException {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        insertNotification(writableDatabase, inappPayload);
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        writableDatabase.close();
    }
}
