package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class InappNotificationsDB extends android.database.sqlite.SQLiteOpenHelper implements com.apple.android.music.model.notifications.NotificationsDB {
    private static final java.lang.String DB_NAME = "inappnotifications.db";
    private static final int DB_VERSION = 2;
    private static com.apple.android.music.model.notifications.NotificationsDB INAPP_DB_INSTANCE = null;
    private static final int MESSAGE_UPDATE_DB_BY_BANNER_SET_ID = 0;
    private static final java.lang.String SQL_CREATE_INAPP_NOTIFICATIONS_TABLE = "CREATE TABLE IF NOT EXISTS inapp_notifications (serialNumber LONG DEFAULT 0 PRIMARY KEY, bundleId TEXT, bannerId TEXT, banner_set_id TEXT, target TEXT, command TEXT, command_message_type TEXT, command_message_priority INTEGER DEFAULT -1,notBefore LONG NOT NULL DEFAULT current_timestamp, notAfter LONG NOT NULL DEFAULT current_timestamp, maxUsageCount INTEGER DEFAULT 300, currentUsageCount INTEGER DEFAULT 0, template TEXT, banner_clicked INTEGER DEFAULT 0, parameters TEXT);";
    private static final java.lang.String SQL_DROP_INAPP_NOTIF_TABLE = "DROP TABLE IF EXISTS inapp_notifications";
    private static final java.lang.String TAG = "InappNotificationsDB";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f45541a = 0;
    private static java.util.concurrent.ExecutorService exService;
    private java.util.List<com.apple.android.music.model.notifications.DBChangeListener> dbChangeListeners;
    private android.os.Handler handler;







    /* JADX INFO: renamed from: com.apple.android.music.model.notifications.InappNotificationsDB$7, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$InappNotifcationCommandType = null;

        static {
                com.apple.android.music.model.notifications.InappNotifcationCommandType[] r0 = com.apple.android.music.model.notifications.InappNotifcationCommandType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.model.notifications.InappNotificationsDB.AnonymousClass7.$SwitchMap$com$apple$android$music$model$notifications$InappNotifcationCommandType = r0
                com.apple.android.music.model.notifications.InappNotifcationCommandType r1 = com.apple.android.music.model.notifications.InappNotifcationCommandType.RESTORE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.model.notifications.InappNotificationsDB.AnonymousClass7.$SwitchMap$com$apple$android$music$model$notifications$InappNotifcationCommandType     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.model.notifications.InappNotifcationCommandType r1 = com.apple.android.music.model.notifications.InappNotifcationCommandType.REMOVE     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.music.model.notifications.InappNotificationsDB.AnonymousClass7.$SwitchMap$com$apple$android$music$model$notifications$InappNotifcationCommandType     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.model.notifications.InappNotifcationCommandType r1 = com.apple.android.music.model.notifications.InappNotifcationCommandType.REMOVE_ALL     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class InappNotificationsEntry implements android.provider.BaseColumns {
        public static final java.lang.String COLUMN_NAME_BANNERID = "bannerId";
        public static final java.lang.String COLUMN_NAME_BANNER_CLICKED = "banner_clicked";
        public static final java.lang.String COLUMN_NAME_BANNER_SET_ID = "banner_set_id";
        public static final java.lang.String COLUMN_NAME_BUNDLEID = "bundleId";
        public static final java.lang.String COLUMN_NAME_COMMAND = "command";
        public static final java.lang.String COLUMN_NAME_COMMAND_MESSAGETYPE = "command_message_type";
        public static final java.lang.String COLUMN_NAME_COMMAND_MESSAGE_PRIORITY = "command_message_priority";
        public static final java.lang.String COLUMN_NAME_CURRENTUSAGECOUNT = "currentUsageCount";
        public static final java.lang.String COLUMN_NAME_EXPIRES_AT = "notAfter";
        public static final java.lang.String COLUMN_NAME_MAXUSAGECOUNT = "maxUsageCount";
        public static final java.lang.String COLUMN_NAME_SERIALNUMBER = "serialNumber";
        public static final java.lang.String COLUMN_NAME_STARTS_AT = "notBefore";
        public static final java.lang.String COLUMN_NAME_TARGET = "target";
        public static final java.lang.String COLUMN_NAME_TEMPLATE = "template";
        public static final java.lang.String COLUMN_NAME_TEMPLATE_PARAMETERS = "parameters";
        public static final java.lang.String TABLE_NAME = "inapp_notifications";

        public InappNotificationsEntry() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public InappNotificationsDB(android.content.Context r4) {
            r3 = this;
            android.content.Context r4 = r4.getApplicationContext()
            r0 = 0
            r1 = 2
            java.lang.String r2 = "inappnotifications.db"
            r3.<init>(r4, r2, r0, r1)
            android.os.Handler r4 = r3.handler
            if (r4 != 0) goto L1f
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            com.apple.android.music.model.notifications.InappNotificationsDB$1 r1 = new com.apple.android.music.model.notifications.InappNotificationsDB$1
            r1.<init>(r3)
            r4.<init>(r0, r1)
            r3.handler = r4
        L1f:
            return
    }

    public static /* bridge */ /* synthetic */ android.os.Handler a(com.apple.android.music.model.notifications.InappNotificationsDB r0) {
            android.os.Handler r0 = r0.handler
            return r0
    }

    public static /* bridge */ /* synthetic */ com.apple.android.music.model.notifications.InappPayload b(com.apple.android.music.model.notifications.InappNotificationsDB r0, java.lang.String r1) {
            com.apple.android.music.model.notifications.InappPayload r0 = r0.getCurrentValidNotification(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ void c(com.apple.android.music.model.notifications.InappNotificationsDB r0, android.database.sqlite.SQLiteDatabase r1, com.apple.android.music.model.notifications.InappPayload r2) {
            r0.handleInappNotification(r1, r2)
            return
    }

    private void deleteAllNotifications(android.database.sqlite.SQLiteDatabase r2) {
            r1 = this;
            java.lang.String r1 = "inapp_notifications"
            r0 = 0
            r2.delete(r1, r0, r0)
            return
    }

    private void deleteNotificationById(android.database.sqlite.SQLiteDatabase r4, java.lang.String r5) {
            r3 = this;
            java.lang.String r0 = "bannerId=?"
            java.lang.String[] r1 = new java.lang.String[]{r5}
            java.lang.String r2 = "inapp_notifications"
            r4.delete(r2, r0, r1)
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            r4.getName()
            com.apple.android.music.model.notifications.InappNotifcationCommandType r4 = com.apple.android.music.model.notifications.InappNotifcationCommandType.REMOVE
            r3.updateListeners(r4, r5)
            return
    }

    private void deleteNotificationById(java.lang.String r3) {
            r2 = this;
            android.database.sqlite.SQLiteDatabase r2 = r2.getWritableDatabase()
            r2.beginTransaction()
            java.lang.String r0 = "bannerId=?"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            java.lang.String r1 = "inapp_notifications"
            r2.delete(r1, r0, r3)
            r2.setTransactionSuccessful()
            r2.endTransaction()
            r2.close()
            return
    }

    private com.apple.android.music.model.notifications.InappPayload getCurrentValidNotification(java.lang.String r16) {
            r15 = this;
            android.database.sqlite.SQLiteDatabase r0 = r15.getReadableDatabase()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "SELECT * FROM %s WHERE %s=='%s' AND %s=='%s' AND ("
            r1.<init>(r2)
            long r2 = java.lang.System.currentTimeMillis()
            r1.append(r2)
            java.lang.String r2 = " BETWEEN %s AND %s) AND %s < %s AND %s == 0 ORDER BY %s DESC, %s DESC LIMIT 1"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.apple.android.music.model.notifications.InappNotifcationCommandType r2 = com.apple.android.music.model.notifications.InappNotifcationCommandType.ADD
            java.lang.String r7 = r2.getCommand()
            java.lang.String r13 = "command_message_priority"
            java.lang.String r14 = "serialNumber"
            java.lang.String r3 = "inapp_notifications"
            java.lang.String r4 = "target"
            java.lang.String r6 = "command"
            java.lang.String r8 = "notBefore"
            java.lang.String r9 = "notAfter"
            java.lang.String r10 = "currentUsageCount"
            java.lang.String r11 = "maxUsageCount"
            java.lang.String r12 = "banner_clicked"
            r5 = r16
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}
            java.lang.String r1 = java.lang.String.format(r1, r2)
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r2.getName()
            r2 = 0
            android.database.Cursor r1 = r0.rawQuery(r1, r2)
            boolean r0 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            if (r0 == 0) goto L6a
        L51:
            if (r2 != 0) goto L64
            com.apple.android.music.model.notifications.InappPayload r2 = r15.populatePayloadItemFromCursor(r1)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            if (r2 != 0) goto L5a
            goto L64
        L5a:
            r2.toString()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            goto L64
        L5e:
            r0 = move-exception
            r15 = r0
            goto L87
        L61:
            r0 = move-exception
            r15 = r0
            goto L7a
        L64:
            boolean r0 = r1.moveToNext()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            if (r0 != 0) goto L51
        L6a:
            if (r2 != 0) goto L6d
            goto L70
        L6d:
            r2.toString()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
        L70:
            boolean r15 = r1.isClosed()
            if (r15 != 0) goto L86
        L76:
            r1.close()
            goto L86
        L7a:
            r15.printStackTrace()     // Catch: java.lang.Throwable -> L5e
            if (r1 == 0) goto L86
            boolean r15 = r1.isClosed()
            if (r15 != 0) goto L86
            goto L76
        L86:
            return r2
        L87:
            if (r1 == 0) goto L92
            boolean r0 = r1.isClosed()
            if (r0 != 0) goto L92
            r1.close()
        L92:
            throw r15
    }

    public static synchronized com.apple.android.music.model.notifications.NotificationsDB getInstance(android.content.Context r2) {
            java.lang.Class<com.apple.android.music.model.notifications.InappNotificationsDB> r0 = com.apple.android.music.model.notifications.InappNotificationsDB.class
            monitor-enter(r0)
            java.util.concurrent.ExecutorService r1 = com.apple.android.music.model.notifications.InappNotificationsDB.exService     // Catch: java.lang.Throwable -> Le
            if (r1 != 0) goto L10
            java.util.concurrent.ExecutorService r1 = java.util.concurrent.Executors.newSingleThreadExecutor()     // Catch: java.lang.Throwable -> Le
            com.apple.android.music.model.notifications.InappNotificationsDB.exService = r1     // Catch: java.lang.Throwable -> Le
            goto L10
        Le:
            r2 = move-exception
            goto L1f
        L10:
            com.apple.android.music.model.notifications.NotificationsDB r1 = com.apple.android.music.model.notifications.InappNotificationsDB.INAPP_DB_INSTANCE     // Catch: java.lang.Throwable -> Le
            if (r1 != 0) goto L1b
            com.apple.android.music.model.notifications.InappNotificationsDB r1 = new com.apple.android.music.model.notifications.InappNotificationsDB     // Catch: java.lang.Throwable -> Le
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Le
            com.apple.android.music.model.notifications.InappNotificationsDB.INAPP_DB_INSTANCE = r1     // Catch: java.lang.Throwable -> Le
        L1b:
            com.apple.android.music.model.notifications.NotificationsDB r2 = com.apple.android.music.model.notifications.InappNotificationsDB.INAPP_DB_INSTANCE     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)
            return r2
        L1f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r2
    }

    private com.apple.android.music.model.notifications.InappPayload getNotificationForBannerSetId(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "SELECT * FROM inapp_notifications WHERE banner_set_id=='"
            java.lang.String r1 = "' LIMIT 1"
            java.lang.String r4 = F9.j.c(r0, r4, r1)
            android.database.sqlite.SQLiteDatabase r0 = r3.getReadableDatabase()
            r1 = 0
            android.database.Cursor r4 = r0.rawQuery(r4, r1)
            boolean r2 = r4.moveToFirst()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L3a
            if (r2 == 0) goto L1e
            com.apple.android.music.model.notifications.InappPayload r1 = r3.populatePayloadItemFromCursor(r4)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L3a
            goto L1e
        L1c:
            r3 = move-exception
            goto L2b
        L1e:
            boolean r3 = r4.isClosed()
            if (r3 != 0) goto L27
            r4.close()
        L27:
            r0.close()
            return r1
        L2b:
            if (r4 == 0) goto L36
            boolean r1 = r4.isClosed()
            if (r1 != 0) goto L36
            r4.close()
        L36:
            r0.close()
            throw r3
        L3a:
            if (r4 == 0) goto L45
            boolean r3 = r4.isClosed()
            if (r3 != 0) goto L45
            r4.close()
        L45:
            r0.close()
            return r1
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.model.notifications.InappNotificationsDB r0, java.lang.String r1) {
            r0.updateListenersForBannerSetId(r1)
            return
    }

    private void handleInappNotification(android.database.sqlite.SQLiteDatabase r3, com.apple.android.music.model.notifications.InappPayload r4) {
            r2 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            com.apple.android.music.model.notifications.InappNotifcationCommandType r0 = r4.getCommandType()
            com.apple.android.music.model.notifications.InappNotifcationCommandType r1 = com.apple.android.music.model.notifications.InappNotifcationCommandType.ADD
            if (r0 != r1) goto L13
            r2.updateNotification(r3, r4)
            return
        L13:
            com.apple.android.music.model.notifications.InappNotifcationCommandType r1 = com.apple.android.music.model.notifications.InappNotifcationCommandType.REMOVE_ALL
            if (r0 != r1) goto L1b
            r2.deleteAllNotifications(r3)
            return
        L1b:
            com.apple.android.music.model.notifications.InappNotifcationCommandType r1 = com.apple.android.music.model.notifications.InappNotifcationCommandType.RESTORE
            if (r0 != r1) goto L27
            r2.deleteAllNotifications(r3)
            r3 = 0
            r2.updateListeners(r1, r3)
            return
        L27:
            com.apple.android.music.model.notifications.InappNotifcationCommandType r1 = com.apple.android.music.model.notifications.InappNotifcationCommandType.REMOVE
            if (r0 != r1) goto L33
            java.lang.String r4 = r4.getBannerId()
            r2.deleteNotificationById(r3, r4)
            return
        L33:
            com.apple.android.music.model.notifications.InappNotifcationCommandType r2 = r4.getCommandType()
            java.util.Objects.toString(r2)
            return
    }

    public static void injectInAppNotificationDB(com.apple.android.music.model.notifications.NotificationsDB r0) {
            com.apple.android.music.model.notifications.InappNotificationsDB.INAPP_DB_INSTANCE = r0
            return
    }

    private void insertNotification(android.database.sqlite.SQLiteDatabase r4, com.apple.android.music.model.notifications.InappPayload r5) {
            r3 = this;
            r5.toString()
            android.content.ContentValues r3 = new android.content.ContentValues     // Catch: java.lang.Exception -> Lcf
            r3.<init>()     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = "bannerId"
            java.lang.String r1 = r5.getBannerId()     // Catch: java.lang.Exception -> Lcf
            r3.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = "banner_set_id"
            java.lang.String r1 = r5.getBannerSetId()     // Catch: java.lang.Exception -> Lcf
            r3.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = r5.getBannerTarget()     // Catch: java.lang.Exception -> Lcf
            if (r0 == 0) goto L2d
            java.lang.String r0 = "target"
            com.apple.android.music.model.notifications.BannerTargetLocation r1 = r5.getBannerTarget()     // Catch: java.lang.Exception -> Lcf
            java.lang.String r1 = r1.getLocation()     // Catch: java.lang.Exception -> Lcf
            r3.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
        L2d:
            java.lang.String r0 = "command"
            com.apple.android.music.model.notifications.InappNotifcationCommandType r1 = r5.getCommandType()     // Catch: java.lang.Exception -> Lcf
            java.lang.String r1 = r1.getCommand()     // Catch: java.lang.Exception -> Lcf
            r3.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = "serialNumber"
            long r1 = r5.getSerialNumber()     // Catch: java.lang.Exception -> Lcf
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> Lcf
            r3.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            com.apple.android.music.model.notifications.CommandPayload r0 = r5.getCommandPayload()     // Catch: java.lang.Exception -> Lcf
            if (r0 == 0) goto Lc8
            java.lang.String r0 = "notAfter"
            com.apple.android.music.model.notifications.CommandPayload r1 = r5.getCommandPayload()     // Catch: java.lang.Exception -> Lcf
            long r1 = r1.getNotAfter()     // Catch: java.lang.Exception -> Lcf
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> Lcf
            r3.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = "notBefore"
            com.apple.android.music.model.notifications.CommandPayload r1 = r5.getCommandPayload()     // Catch: java.lang.Exception -> Lcf
            long r1 = r1.getNotBefore()     // Catch: java.lang.Exception -> Lcf
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> Lcf
            r3.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = "maxUsageCount"
            com.apple.android.music.model.notifications.CommandPayload r1 = r5.getCommandPayload()     // Catch: java.lang.Exception -> Lcf
            int r1 = r1.getMaxUsage()     // Catch: java.lang.Exception -> Lcf
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> Lcf
            r3.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = "currentUsageCount"
            int r1 = r5.getViewCount()     // Catch: java.lang.Exception -> Lcf
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> Lcf
            r3.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            com.apple.android.music.model.notifications.CommandPayload r0 = r5.getCommandPayload()     // Catch: java.lang.Exception -> Lcf
            com.apple.android.music.model.notifications.CommandPayload$InAppMessageType r0 = r0.getMessageType()     // Catch: java.lang.Exception -> Lcf
            java.lang.String r1 = "command_message_type"
            if (r0 == 0) goto La9
            com.apple.android.music.model.notifications.CommandPayload r0 = r5.getCommandPayload()     // Catch: java.lang.Exception -> Lcf
            com.apple.android.music.model.notifications.CommandPayload$InAppMessageType r0 = r0.getMessageType()     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = r0.getMessageType()     // Catch: java.lang.Exception -> Lcf
            r3.put(r1, r0)     // Catch: java.lang.Exception -> Lcf
            goto Lb2
        La9:
            com.apple.android.music.model.notifications.CommandPayload$InAppMessageType r0 = com.apple.android.music.model.notifications.CommandPayload.InAppMessageType.Carousel     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = r0.getMessageType()     // Catch: java.lang.Exception -> Lcf
            r3.put(r1, r0)     // Catch: java.lang.Exception -> Lcf
        Lb2:
            java.lang.String r0 = "parameters"
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Exception -> Lcf
            r1.<init>()     // Catch: java.lang.Exception -> Lcf
            com.apple.android.music.model.notifications.CommandPayload r5 = r5.getCommandPayload()     // Catch: java.lang.Exception -> Lcf
            com.apple.android.music.model.notifications.TemplateParameters r5 = r5.getParameters()     // Catch: java.lang.Exception -> Lcf
            java.lang.String r5 = r1.toJson(r5)     // Catch: java.lang.Exception -> Lcf
            r3.put(r0, r5)     // Catch: java.lang.Exception -> Lcf
        Lc8:
            java.lang.String r5 = "inapp_notifications"
            r0 = 0
            r4.insertOrThrow(r5, r0, r3)     // Catch: java.lang.Exception -> Lcf
            return
        Lcf:
            r3 = move-exception
            r3.printStackTrace()
            return
    }

    private com.apple.android.music.model.notifications.InappPayload populatePayloadItemFromCursor(android.database.Cursor r4) {
            r3 = this;
            com.apple.android.music.model.notifications.InappPayload r3 = new com.apple.android.music.model.notifications.InappPayload
            r3.<init>()
            java.lang.String r0 = "serialNumber"
            int r0 = r4.getColumnIndex(r0)
            long r0 = r4.getLong(r0)
            r3.setSerialNumber(r0)
            java.lang.String r0 = "bannerId"
            int r0 = r4.getColumnIndex(r0)
            java.lang.String r0 = r4.getString(r0)
            r3.setBannerId(r0)
            java.lang.String r0 = "target"
            int r0 = r4.getColumnIndex(r0)
            java.lang.String r0 = r4.getString(r0)
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = com.apple.android.music.model.notifications.BannerTargetLocation.getEnum(r0)
            r3.setBannerTarget(r0)
            java.lang.String r0 = "command"
            int r0 = r4.getColumnIndex(r0)
            java.lang.String r0 = r4.getString(r0)
            com.apple.android.music.model.notifications.InappNotifcationCommandType r0 = com.apple.android.music.model.notifications.InappNotifcationCommandType.getEnum(r0)
            r3.setCommandType(r0)
            java.lang.String r0 = "banner_set_id"
            int r0 = r4.getColumnIndex(r0)
            java.lang.String r0 = r4.getString(r0)
            r3.setBannerSetId(r0)
            com.apple.android.music.model.notifications.InappNotifcationCommandType r0 = r3.getCommandType()
            com.apple.android.music.model.notifications.InappNotifcationCommandType r1 = com.apple.android.music.model.notifications.InappNotifcationCommandType.ADD
            if (r0 != r1) goto Lbd
            com.apple.android.music.model.notifications.CommandPayload r0 = new com.apple.android.music.model.notifications.CommandPayload
            r0.<init>()
            java.lang.String r1 = "command_message_type"
            int r1 = r4.getColumnIndex(r1)
            java.lang.String r1 = r4.getString(r1)
            com.apple.android.music.model.notifications.CommandPayload$InAppMessageType r1 = com.apple.android.music.model.notifications.CommandPayload.InAppMessageType.getEnum(r1)
            r0.setMessageType(r1)
            java.lang.String r1 = "command_message_priority"
            int r1 = r4.getColumnIndex(r1)
            int r1 = r4.getInt(r1)
            r0.setPriority(r1)
            java.lang.String r1 = "notBefore"
            int r1 = r4.getColumnIndex(r1)
            long r1 = r4.getLong(r1)
            r0.setNotBefore(r1)
            java.lang.String r1 = "notAfter"
            int r1 = r4.getColumnIndex(r1)
            long r1 = r4.getLong(r1)
            r0.setNotAfter(r1)
            java.lang.String r1 = "maxUsageCount"
            int r1 = r4.getColumnIndex(r1)
            int r1 = r4.getInt(r1)
            r0.setMaxUsage(r1)
            java.lang.String r1 = "parameters"
            int r1 = r4.getColumnIndex(r1)
            java.lang.String r1 = r4.getString(r1)
            r0.setParameterString(r1)
            java.lang.String r1 = "currentUsageCount"
            int r1 = r4.getColumnIndex(r1)
            int r4 = r4.getInt(r1)
            r0.setCurrentUsage(r4)
            r3.setCommandPayload(r0)
        Lbd:
            return r3
    }

    private void updateListeners(com.apple.android.music.model.notifications.InappNotifcationCommandType r4, java.lang.String r5) {
            r3 = this;
            com.apple.android.music.model.notifications.InappNotifcationCommandType r0 = com.apple.android.music.model.notifications.InappNotifcationCommandType.ADD
            if (r4 != r0) goto L5
            goto L43
        L5:
            java.util.List<com.apple.android.music.model.notifications.DBChangeListener> r3 = r3.dbChangeListeners
            if (r3 == 0) goto L43
            java.util.Iterator r3 = r3.iterator()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.next()
            com.apple.android.music.model.notifications.DBChangeListener r0 = (com.apple.android.music.model.notifications.DBChangeListener) r0
            int[] r1 = com.apple.android.music.model.notifications.InappNotificationsDB.AnonymousClass7.$SwitchMap$com$apple$android$music$model$notifications$InappNotifcationCommandType
            int r2 = r4.ordinal()
            r1 = r1[r2]
            r2 = 1
            if (r1 == r2) goto L3c
            r2 = 2
            if (r1 == r2) goto L35
            r2 = 3
            if (r1 == r2) goto L2e
            r4.toString()
            goto Ld
        L2e:
            java.util.Objects.toString(r0)
            r0.onTableDropped()
            goto Ld
        L35:
            java.util.Objects.toString(r0)
            r0.onItemRemoved(r5)
            goto Ld
        L3c:
            java.util.Objects.toString(r0)
            r0.onUpgradeNeeded(r2)
            goto Ld
        L43:
            return
    }

    private void updateListenersForBannerSetId(java.lang.String r2) {
            r1 = this;
            java.util.List<com.apple.android.music.model.notifications.DBChangeListener> r1 = r1.dbChangeListeners
            if (r1 == 0) goto L1b
            java.util.Iterator r1 = r1.iterator()
        L8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r1.next()
            com.apple.android.music.model.notifications.DBChangeListener r0 = (com.apple.android.music.model.notifications.DBChangeListener) r0
            java.util.Objects.toString(r0)
            r0.onItemUpdatedByBannerSetId(r2)
            goto L8
        L1b:
            return
    }

    private void updateNotification(android.database.sqlite.SQLiteDatabase r4, com.apple.android.music.model.notifications.InappPayload r5) {
            r3 = this;
            java.lang.String r0 = r5.getBannerId()
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.String r1 = "inapp_notifications"
            java.lang.String r2 = "bannerId=?"
            r4.delete(r1, r2, r0)
            r3.insertNotification(r4, r5)
            return
    }

    private void updateNotification(com.apple.android.music.model.notifications.InappPayload r5) {
            r4 = this;
            android.database.sqlite.SQLiteDatabase r0 = r4.getWritableDatabase()
            r0.beginTransaction()
            java.lang.String r1 = r5.getBannerId()
            java.lang.String[] r1 = new java.lang.String[]{r1}
            java.lang.String r2 = "inapp_notifications"
            java.lang.String r3 = "bannerId=?"
            r0.delete(r2, r3, r1)
            r4.insertNotification(r0, r5)
            r0.setTransactionSuccessful()
            r0.endTransaction()
            r0.close()
            return
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public void addDBChangeListener(com.apple.android.music.model.notifications.DBChangeListener r3) {
            r2 = this;
            java.util.Objects.toString(r3)
            if (r3 == 0) goto L16
            java.util.List<com.apple.android.music.model.notifications.DBChangeListener> r0 = r2.dbChangeListeners
            if (r0 != 0) goto L11
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 1
            r0.<init>(r1)
            r2.dbChangeListeners = r0
        L11:
            java.util.List<com.apple.android.music.model.notifications.DBChangeListener> r2 = r2.dbChangeListeners
            r2.add(r3)
        L16:
            return
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public void deleteAllNotifications() {
            r3 = this;
            android.database.sqlite.SQLiteDatabase r0 = r3.getWritableDatabase()
            r0.beginTransaction()
            java.lang.String r1 = "inapp_notifications"
            r2 = 0
            r0.delete(r1, r2, r2)
            r0.setTransactionSuccessful()
            r0.endTransaction()
            r0.close()
            com.apple.android.music.model.notifications.InappNotifcationCommandType r0 = com.apple.android.music.model.notifications.InappNotifcationCommandType.REMOVE_ALL
            r3.updateListeners(r0, r2)
            return
    }

    public java.util.List<com.apple.android.music.model.notifications.InappPayload> getAllNotificationsForTarget(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "SELECT * FROM inapp_notifications WHERE target=='"
            java.lang.String r1 = "'"
            java.lang.String r4 = F9.j.c(r0, r4, r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 1
            r0.<init>(r1)
            android.database.sqlite.SQLiteDatabase r1 = r3.getReadableDatabase()
            r2 = 0
            android.database.Cursor r4 = r1.rawQuery(r4, r2)
            boolean r2 = r4.moveToFirst()     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L49
            if (r2 == 0) goto L2d
        L1d:
            com.apple.android.music.model.notifications.InappPayload r2 = r3.populatePayloadItemFromCursor(r4)     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L49
            r0.add(r2)     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L49
            boolean r2 = r4.moveToNext()     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L49
            if (r2 != 0) goto L1d
            goto L2d
        L2b:
            r3 = move-exception
            goto L3a
        L2d:
            boolean r3 = r4.isClosed()
            if (r3 != 0) goto L36
            r4.close()
        L36:
            r1.close()
            return r0
        L3a:
            if (r4 == 0) goto L45
            boolean r0 = r4.isClosed()
            if (r0 != 0) goto L45
            r4.close()
        L45:
            r1.close()
            throw r3
        L49:
            if (r4 == 0) goto L54
            boolean r3 = r4.isClosed()
            if (r3 != 0) goto L54
            r4.close()
        L54:
            r1.close()
            return r0
    }

    public java.util.List<com.apple.android.music.model.notifications.InappPayload> getCurrentValidNotifications(java.lang.String r15) {
            r14 = this;
            android.database.sqlite.SQLiteDatabase r1 = r14.getReadableDatabase()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "SELECT * FROM %s WHERE %s=='%s' AND %s=='%s' AND ("
            r0.<init>(r2)
            long r2 = java.lang.System.currentTimeMillis()
            r0.append(r2)
            java.lang.String r2 = " BETWEEN %s AND %s) AND %s<%s ORDER BY %s DESC, %s DESC"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.apple.android.music.model.notifications.InappNotifcationCommandType r2 = com.apple.android.music.model.notifications.InappNotifcationCommandType.ADD
            java.lang.String r7 = r2.getCommand()
            java.lang.String r12 = "command_message_priority"
            java.lang.String r13 = "serialNumber"
            java.lang.String r3 = "inapp_notifications"
            java.lang.String r4 = "target"
            java.lang.String r6 = "command"
            java.lang.String r8 = "notBefore"
            java.lang.String r9 = "notAfter"
            java.lang.String r10 = "currentUsageCount"
            java.lang.String r11 = "maxUsageCount"
            r5 = r15
            java.lang.Object[] r15 = new java.lang.Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
            java.lang.String r15 = java.lang.String.format(r0, r15)
            r0 = 0
            android.database.Cursor r15 = r1.rawQuery(r15, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 1
            r2.<init>(r0)
            boolean r0 = r15.moveToFirst()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5e
            if (r0 == 0) goto L61
        L4d:
            com.apple.android.music.model.notifications.InappPayload r0 = r14.populatePayloadItemFromCursor(r15)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5e
            r2.add(r0)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5e
            boolean r0 = r15.moveToNext()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5e
            if (r0 != 0) goto L4d
            goto L61
        L5b:
            r0 = move-exception
            r14 = r0
            goto L80
        L5e:
            r0 = move-exception
            r14 = r0
            goto L6e
        L61:
            boolean r14 = r15.isClosed()
            if (r14 != 0) goto L6a
            r15.close()
        L6a:
            r1.close()
            return r2
        L6e:
            r14.printStackTrace()     // Catch: java.lang.Throwable -> L5b
            if (r15 == 0) goto L7c
            boolean r14 = r15.isClosed()
            if (r14 != 0) goto L7c
            r15.close()
        L7c:
            r1.close()
            return r2
        L80:
            if (r15 == 0) goto L8b
            boolean r0 = r15.isClosed()
            if (r0 != 0) goto L8b
            r15.close()
        L8b:
            r1.close()
            throw r14
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public p522zh.m<com.apple.android.music.model.notifications.InappPayload> getNotificationSingle(java.lang.String r2) {
            r1 = this;
            com.apple.android.music.model.notifications.InappNotificationsDB$4 r0 = new com.apple.android.music.model.notifications.InappNotificationsDB$4
            r0.<init>(r1, r2)
            Mh.a r1 = new Mh.a
            r1.<init>(r0)
            java.util.concurrent.ExecutorService r2 = com.apple.android.music.model.notifications.InappNotificationsDB.exService
            Oh.o r0 = Wh.a.f25060a
            Oh.d r0 = new Oh.d
            r0.<init>(r2)
            Mh.o r1 = r1.l(r0)
            return r1
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public void handleInappNotification(com.apple.android.music.model.notifications.InappPayload r3) {
            r2 = this;
            java.util.concurrent.ExecutorService r0 = com.apple.android.music.model.notifications.InappNotificationsDB.exService
            com.apple.android.music.model.notifications.InappNotificationsDB$2 r1 = new com.apple.android.music.model.notifications.InappNotificationsDB$2
            r1.<init>(r2, r3)
            r0.submit(r1)
            return
    }

    public void insertNotification(com.apple.android.music.model.notifications.InappPayload r2) throws java.lang.IllegalStateException {
            r1 = this;
            android.database.sqlite.SQLiteDatabase r0 = r1.getWritableDatabase()
            r0.beginTransaction()
            r1.insertNotification(r0, r2)
            r0.setTransactionSuccessful()
            r0.endTransaction()
            r0.close()
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS inapp_notifications (serialNumber LONG DEFAULT 0 PRIMARY KEY, bundleId TEXT, bannerId TEXT, banner_set_id TEXT, target TEXT, command TEXT, command_message_type TEXT, command_message_priority INTEGER DEFAULT -1,notBefore LONG NOT NULL DEFAULT current_timestamp, notAfter LONG NOT NULL DEFAULT current_timestamp, maxUsageCount INTEGER DEFAULT 300, currentUsageCount INTEGER DEFAULT 0, template TEXT, banner_clicked INTEGER DEFAULT 0, parameters TEXT);"
            r1.execSQL(r0)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            r2 = 2
            if (r3 != r2) goto Le
            java.lang.String r0 = "ALTER TABLE inapp_notifications ADD COLUMN banner_set_id TEXT"
            r1.execSQL(r0)
            java.lang.String r0 = "ALTER TABLE inapp_notifications ADD COLUMN banner_clicked INTEGER DEFAULT 0"
            r1.execSQL(r0)
            return
        Le:
            java.lang.String r2 = "DROP TABLE IF EXISTS inapp_notifications"
            r1.execSQL(r2)
            r0.onCreate(r1)
            return
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public void removeDBChangeListener(com.apple.android.music.model.notifications.DBChangeListener r1) {
            r0 = this;
            java.util.Objects.toString(r1)
            java.util.List<com.apple.android.music.model.notifications.DBChangeListener> r0 = r0.dbChangeListeners
            if (r0 == 0) goto La
            r0.remove(r1)
        La:
            return
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public void setBannerSetClicked(java.lang.String r3) {
            r2 = this;
            java.util.concurrent.ExecutorService r0 = com.apple.android.music.model.notifications.InappNotificationsDB.exService
            com.apple.android.music.model.notifications.InappNotificationsDB$6 r1 = new com.apple.android.music.model.notifications.InappNotificationsDB$6
            r1.<init>(r2, r3)
            r0.submit(r1)
            return
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public void updateCurrentUsage(java.lang.String r3, int r4) {
            r2 = this;
            java.util.concurrent.ExecutorService r0 = com.apple.android.music.model.notifications.InappNotificationsDB.exService
            com.apple.android.music.model.notifications.InappNotificationsDB$5 r1 = new com.apple.android.music.model.notifications.InappNotificationsDB$5
            r1.<init>(r2, r4, r3)
            r0.submit(r1)
            return
    }

    @Override // com.apple.android.music.model.notifications.NotificationsDB
    public void updateNotifications(java.util.List<com.apple.android.music.model.notifications.InappPayload> r3) {
            r2 = this;
            java.util.concurrent.ExecutorService r0 = com.apple.android.music.model.notifications.InappNotificationsDB.exService
            com.apple.android.music.model.notifications.InappNotificationsDB$3 r1 = new com.apple.android.music.model.notifications.InappNotificationsDB$3
            r1.<init>(r2, r3)
            r0.submit(r1)
            return
    }
}
