.class public Lcom/apple/android/music/model/notifications/InappNotificationsDB;
.super Landroid/database/sqlite/SQLiteOpenHelper;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/notifications/NotificationsDB;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/notifications/InappNotificationsDB$InappNotificationsEntry;
    }
.end annotation


# static fields
.field private static final DB_NAME:Ljava/lang/String; = "inappnotifications.db"

.field private static final DB_VERSION:I = 0x2

.field private static INAPP_DB_INSTANCE:Lcom/apple/android/music/model/notifications/NotificationsDB; = null

.field private static final MESSAGE_UPDATE_DB_BY_BANNER_SET_ID:I = 0x0

.field private static final SQL_CREATE_INAPP_NOTIFICATIONS_TABLE:Ljava/lang/String; = "CREATE TABLE IF NOT EXISTS inapp_notifications (serialNumber LONG DEFAULT 0 PRIMARY KEY, bundleId TEXT, bannerId TEXT, banner_set_id TEXT, target TEXT, command TEXT, command_message_type TEXT, command_message_priority INTEGER DEFAULT -1,notBefore LONG NOT NULL DEFAULT current_timestamp, notAfter LONG NOT NULL DEFAULT current_timestamp, maxUsageCount INTEGER DEFAULT 300, currentUsageCount INTEGER DEFAULT 0, template TEXT, banner_clicked INTEGER DEFAULT 0, parameters TEXT);"

.field private static final SQL_DROP_INAPP_NOTIF_TABLE:Ljava/lang/String; = "DROP TABLE IF EXISTS inapp_notifications"

.field private static final TAG:Ljava/lang/String; = "InappNotificationsDB"

.field public static final synthetic a:I

.field private static exService:Ljava/util/concurrent/ExecutorService;


# instance fields
.field private dbChangeListeners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/notifications/DBChangeListener;",
            ">;"
        }
    .end annotation
.end field

.field private handler:Landroid/os/Handler;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x2

    .line 7
    const-string v2, "inappnotifications.db"

    .line 8
    .line 9
    invoke-direct {p0, p1, v2, v0, v1}, Landroid/database/sqlite/SQLiteOpenHelper;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->handler:Landroid/os/Handler;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    new-instance p1, Landroid/os/Handler;

    .line 17
    .line 18
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Lcom/apple/android/music/model/notifications/InappNotificationsDB$1;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/apple/android/music/model/notifications/InappNotificationsDB$1;-><init>(Lcom/apple/android/music/model/notifications/InappNotificationsDB;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p1, v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->handler:Landroid/os/Handler;

    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/model/notifications/InappNotificationsDB;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/model/notifications/InappNotificationsDB;Ljava/lang/String;)Lcom/apple/android/music/model/notifications/InappPayload;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->getCurrentValidNotification(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/InappPayload;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/model/notifications/InappNotificationsDB;Landroid/database/sqlite/SQLiteDatabase;Lcom/apple/android/music/model/notifications/InappPayload;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->handleInappNotification(Landroid/database/sqlite/SQLiteDatabase;Lcom/apple/android/music/model/notifications/InappPayload;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private deleteAllNotifications(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 8
    const-string p0, "inapp_notifications"

    const/4 v0, 0x0

    invoke-virtual {p1, p0, v0, v0}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    return-void
.end method

.method private deleteNotificationById(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;)V
    .locals 3

    .line 7
    const-string v0, "bannerId=?"

    filled-new-array {p2}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "inapp_notifications"

    invoke-virtual {p1, v2, v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 8
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 9
    sget-object p1, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->REMOVE:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->updateListeners(Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;Ljava/lang/String;)V

    return-void
.end method

.method private deleteNotificationById(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object p0

    .line 2
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 3
    const-string v0, "bannerId=?"

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object p1

    const-string v1, "inapp_notifications"

    invoke-virtual {p0, v1, v0, p1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 4
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 5
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 6
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    return-void
.end method

.method private getCurrentValidNotification(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/InappPayload;
    .locals 15

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "SELECT * FROM %s WHERE %s==\'%s\' AND %s==\'%s\' AND ("

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v2, " BETWEEN %s AND %s) AND %s < %s AND %s == 0 ORDER BY %s DESC, %s DESC LIMIT 1"

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    sget-object v2, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->ADD:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->getCommand()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    const-string v13, "command_message_priority"

    .line 35
    .line 36
    const-string v14, "serialNumber"

    .line 37
    .line 38
    const-string v3, "inapp_notifications"

    .line 39
    .line 40
    const-string v4, "target"

    .line 41
    .line 42
    const-string v6, "command"

    .line 43
    .line 44
    const-string v8, "notBefore"

    .line 45
    .line 46
    const-string v9, "notAfter"

    .line 47
    .line 48
    const-string v10, "currentUsageCount"

    .line 49
    .line 50
    const-string v11, "maxUsageCount"

    .line 51
    .line 52
    const-string v12, "banner_clicked"

    .line 53
    .line 54
    move-object/from16 v5, p1

    .line 55
    .line 56
    filled-new-array/range {v3 .. v14}, [Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    const/4 v2, 0x0

    .line 72
    invoke-virtual {v0, v1, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    :try_start_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_3

    .line 81
    .line 82
    :cond_0
    if-nez v2, :cond_2

    .line 83
    .line 84
    invoke-direct {p0, v1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->populatePayloadItemFromCursor(Landroid/database/Cursor;)Lcom/apple/android/music/model/notifications/InappPayload;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    if-nez v2, :cond_1

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    invoke-virtual {v2}, Lcom/apple/android/music/model/notifications/InappPayload;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :catchall_0
    move-exception v0

    .line 96
    move-object p0, v0

    .line 97
    goto :goto_5

    .line 98
    :catch_0
    move-exception v0

    .line 99
    move-object p0, v0

    .line 100
    goto :goto_3

    .line 101
    :cond_2
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_0

    .line 106
    .line 107
    :cond_3
    if-nez v2, :cond_4

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/model/notifications/InappPayload;->toString()Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 111
    .line 112
    .line 113
    :goto_1
    invoke-interface {v1}, Landroid/database/Cursor;->isClosed()Z

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    if-nez p0, :cond_5

    .line 118
    .line 119
    :goto_2
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 120
    .line 121
    .line 122
    goto :goto_4

    .line 123
    :goto_3
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 124
    .line 125
    .line 126
    if-eqz v1, :cond_5

    .line 127
    .line 128
    invoke-interface {v1}, Landroid/database/Cursor;->isClosed()Z

    .line 129
    .line 130
    .line 131
    move-result p0

    .line 132
    if-nez p0, :cond_5

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_5
    :goto_4
    return-object v2

    .line 136
    :goto_5
    if-eqz v1, :cond_6

    .line 137
    .line 138
    invoke-interface {v1}, Landroid/database/Cursor;->isClosed()Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-nez v0, :cond_6

    .line 143
    .line 144
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 145
    .line 146
    .line 147
    :cond_6
    throw p0
.end method

.method public static declared-synchronized getInstance(Landroid/content/Context;)Lcom/apple/android/music/model/notifications/NotificationsDB;
    .locals 2

    .line 1
    const-class v0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->exService:Ljava/util/concurrent/ExecutorService;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sput-object v1, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->exService:Ljava/util/concurrent/ExecutorService;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception p0

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :goto_0
    sget-object v1, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->INAPP_DB_INSTANCE:Lcom/apple/android/music/model/notifications/NotificationsDB;

    .line 18
    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    new-instance v1, Lcom/apple/android/music/model/notifications/InappNotificationsDB;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;-><init>(Landroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    sput-object v1, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->INAPP_DB_INSTANCE:Lcom/apple/android/music/model/notifications/NotificationsDB;

    .line 27
    .line 28
    :cond_1
    sget-object p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->INAPP_DB_INSTANCE:Lcom/apple/android/music/model/notifications/NotificationsDB;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    monitor-exit v0

    .line 31
    return-object p0

    .line 32
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw p0
.end method

.method private getNotificationForBannerSetId(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/InappPayload;
    .locals 3

    .line 1
    const-string v0, "SELECT * FROM inapp_notifications WHERE banner_set_id==\'"

    .line 2
    .line 3
    const-string v1, "\' LIMIT 1"

    .line 4
    .line 5
    invoke-static {v0, p1, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, p1, v1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :try_start_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->populatePayloadItemFromCursor(Landroid/database/Cursor;)Lcom/apple/android/music/model/notifications/InappPayload;

    .line 25
    .line 26
    .line 27
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p0

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->isClosed()Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-nez p0, :cond_1

    .line 36
    .line 37
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 41
    .line 42
    .line 43
    return-object v1

    .line 44
    :goto_1
    if-eqz p1, :cond_2

    .line 45
    .line 46
    invoke-interface {p1}, Landroid/database/Cursor;->isClosed()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 53
    .line 54
    .line 55
    :cond_2
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :catch_0
    if-eqz p1, :cond_3

    .line 60
    .line 61
    invoke-interface {p1}, Landroid/database/Cursor;->isClosed()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-nez p0, :cond_3

    .line 66
    .line 67
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 68
    .line 69
    .line 70
    :cond_3
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 71
    .line 72
    .line 73
    return-object v1
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/model/notifications/InappNotificationsDB;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->updateListenersForBannerSetId(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private handleInappNotification(Landroid/database/sqlite/SQLiteDatabase;Lcom/apple/android/music/model/notifications/InappPayload;)V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 2
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getCommandType()Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    move-result-object v0

    .line 3
    sget-object v1, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->ADD:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    if-ne v0, v1, :cond_0

    .line 4
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->updateNotification(Landroid/database/sqlite/SQLiteDatabase;Lcom/apple/android/music/model/notifications/InappPayload;)V

    return-void

    .line 5
    :cond_0
    sget-object v1, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->REMOVE_ALL:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    if-ne v0, v1, :cond_1

    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->deleteAllNotifications(Landroid/database/sqlite/SQLiteDatabase;)V

    return-void

    .line 7
    :cond_1
    sget-object v1, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->RESTORE:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    if-ne v0, v1, :cond_2

    .line 8
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->deleteAllNotifications(Landroid/database/sqlite/SQLiteDatabase;)V

    const/4 p1, 0x0

    .line 9
    invoke-direct {p0, v1, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->updateListeners(Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;Ljava/lang/String;)V

    return-void

    .line 10
    :cond_2
    sget-object v1, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->REMOVE:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    if-ne v0, v1, :cond_3

    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerId()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->deleteNotificationById(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;)V

    return-void

    .line 12
    :cond_3
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getCommandType()Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    move-result-object p0

    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    return-void
.end method

.method public static injectInAppNotificationDB(Lcom/apple/android/music/model/notifications/NotificationsDB;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->INAPP_DB_INSTANCE:Lcom/apple/android/music/model/notifications/NotificationsDB;

    .line 2
    .line 3
    return-void
.end method

.method private insertNotification(Landroid/database/sqlite/SQLiteDatabase;Lcom/apple/android/music/model/notifications/InappPayload;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->toString()Ljava/lang/String;

    .line 2
    :try_start_0
    new-instance p0, Landroid/content/ContentValues;

    invoke-direct {p0}, Landroid/content/ContentValues;-><init>()V

    .line 3
    const-string v0, "bannerId"

    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    const-string v0, "banner_set_id"

    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerSetId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerTarget()Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 6
    const-string v0, "target"

    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerTarget()Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->getLocation()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    :cond_0
    const-string v0, "command"

    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getCommandType()Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->getCommand()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    const-string v0, "serialNumber"

    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getSerialNumber()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 9
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getCommandPayload()Lcom/apple/android/music/model/notifications/CommandPayload;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 10
    const-string v0, "notAfter"

    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getCommandPayload()Lcom/apple/android/music/model/notifications/CommandPayload;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/CommandPayload;->getNotAfter()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 11
    const-string v0, "notBefore"

    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getCommandPayload()Lcom/apple/android/music/model/notifications/CommandPayload;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/CommandPayload;->getNotBefore()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 12
    const-string v0, "maxUsageCount"

    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getCommandPayload()Lcom/apple/android/music/model/notifications/CommandPayload;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/CommandPayload;->getMaxUsage()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 13
    const-string v0, "currentUsageCount"

    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getViewCount()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 14
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getCommandPayload()Lcom/apple/android/music/model/notifications/CommandPayload;

    move-result-object v0

    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/CommandPayload;->getMessageType()Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v1, "command_message_type"

    if-eqz v0, :cond_1

    .line 15
    :try_start_1
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getCommandPayload()Lcom/apple/android/music/model/notifications/CommandPayload;

    move-result-object v0

    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/CommandPayload;->getMessageType()Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    move-result-object v0

    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->getMessageType()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 16
    :cond_1
    sget-object v0, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->Carousel:Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->getMessageType()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    :goto_0
    const-string v0, "parameters"

    new-instance v1, Lcom/google/gson/Gson;

    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getCommandPayload()Lcom/apple/android/music/model/notifications/CommandPayload;

    move-result-object p2

    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/CommandPayload;->getParameters()Lcom/apple/android/music/model/notifications/TemplateParameters;

    move-result-object p2

    invoke-virtual {v1, p2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, v0, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    :cond_2
    const-string p2, "inapp_notifications"

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0, p0}, Landroid/database/sqlite/SQLiteDatabase;->insertOrThrow(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    :catch_0
    move-exception p0

    .line 19
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    return-void
.end method

.method private populatePayloadItemFromCursor(Landroid/database/Cursor;)Lcom/apple/android/music/model/notifications/InappPayload;
    .locals 3

    .line 1
    new-instance p0, Lcom/apple/android/music/model/notifications/InappPayload;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/model/notifications/InappPayload;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "serialNumber"

    .line 7
    .line 8
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/model/notifications/InappPayload;->setSerialNumber(J)V

    .line 17
    .line 18
    .line 19
    const-string v0, "bannerId"

    .line 20
    .line 21
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/notifications/InappPayload;->setBannerId(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v0, "target"

    .line 33
    .line 34
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {v0}, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->getEnum(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/notifications/InappPayload;->setBannerTarget(Lcom/apple/android/music/model/notifications/BannerTargetLocation;)V

    .line 47
    .line 48
    .line 49
    const-string v0, "command"

    .line 50
    .line 51
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {v0}, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->getEnum(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/notifications/InappPayload;->setCommandType(Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;)V

    .line 64
    .line 65
    .line 66
    const-string v0, "banner_set_id"

    .line 67
    .line 68
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/notifications/InappPayload;->setBannerSetId(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/InappPayload;->getCommandType()Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    sget-object v1, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->ADD:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 84
    .line 85
    if-ne v0, v1, :cond_0

    .line 86
    .line 87
    new-instance v0, Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 88
    .line 89
    invoke-direct {v0}, Lcom/apple/android/music/model/notifications/CommandPayload;-><init>()V

    .line 90
    .line 91
    .line 92
    const-string v1, "command_message_type"

    .line 93
    .line 94
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-static {v1}, Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;->getEnum(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/notifications/CommandPayload;->setMessageType(Lcom/apple/android/music/model/notifications/CommandPayload$InAppMessageType;)V

    .line 107
    .line 108
    .line 109
    const-string v1, "command_message_priority"

    .line 110
    .line 111
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/notifications/CommandPayload;->setPriority(I)V

    .line 120
    .line 121
    .line 122
    const-string v1, "notBefore"

    .line 123
    .line 124
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 129
    .line 130
    .line 131
    move-result-wide v1

    .line 132
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/notifications/CommandPayload;->setNotBefore(J)V

    .line 133
    .line 134
    .line 135
    const-string v1, "notAfter"

    .line 136
    .line 137
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 142
    .line 143
    .line 144
    move-result-wide v1

    .line 145
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/model/notifications/CommandPayload;->setNotAfter(J)V

    .line 146
    .line 147
    .line 148
    const-string v1, "maxUsageCount"

    .line 149
    .line 150
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/notifications/CommandPayload;->setMaxUsage(I)V

    .line 159
    .line 160
    .line 161
    const-string v1, "parameters"

    .line 162
    .line 163
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/notifications/CommandPayload;->setParameterString(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    const-string v1, "currentUsageCount"

    .line 175
    .line 176
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 181
    .line 182
    .line 183
    move-result p1

    .line 184
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/notifications/CommandPayload;->setCurrentUsage(I)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/notifications/InappPayload;->setCommandPayload(Lcom/apple/android/music/model/notifications/CommandPayload;)V

    .line 188
    .line 189
    .line 190
    :cond_0
    return-object p0
.end method

.method private updateListeners(Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;Ljava/lang/String;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->ADD:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->dbChangeListeners:Ljava/util/List;

    .line 7
    .line 8
    if-eqz p0, :cond_4

    .line 9
    .line 10
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_4

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/apple/android/music/model/notifications/DBChangeListener;

    .line 25
    .line 26
    sget-object v1, Lcom/apple/android/music/model/notifications/InappNotificationsDB$7;->$SwitchMap$com$apple$android$music$model$notifications$InappNotifcationCommandType:[I

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    aget v1, v1, v2

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    if-eq v1, v2, :cond_3

    .line 36
    .line 37
    const/4 v2, 0x2

    .line 38
    if-eq v1, v2, :cond_2

    .line 39
    .line 40
    const/4 v2, 0x3

    .line 41
    if-eq v1, v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    invoke-interface {v0}, Lcom/apple/android/music/model/notifications/DBChangeListener;->onTableDropped()V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    invoke-interface {v0, p2}, Lcom/apple/android/music/model/notifications/DBChangeListener;->onItemRemoved(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    invoke-interface {v0, v2}, Lcom/apple/android/music/model/notifications/DBChangeListener;->onUpgradeNeeded(Z)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_4
    :goto_1
    return-void
.end method

.method private updateListenersForBannerSetId(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->dbChangeListeners:Ljava/util/List;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/apple/android/music/model/notifications/DBChangeListener;

    .line 20
    .line 21
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, p1}, Lcom/apple/android/music/model/notifications/DBChangeListener;->onItemUpdatedByBannerSetId(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method private updateNotification(Landroid/database/sqlite/SQLiteDatabase;Lcom/apple/android/music/model/notifications/InappPayload;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerId()Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    const-string v1, "inapp_notifications"

    const-string v2, "bannerId=?"

    invoke-virtual {p1, v1, v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->insertNotification(Landroid/database/sqlite/SQLiteDatabase;Lcom/apple/android/music/model/notifications/InappPayload;)V

    return-void
.end method

.method private updateNotification(Lcom/apple/android/music/model/notifications/InappPayload;)V
    .locals 4

    .line 3
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    .line 4
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerId()Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "inapp_notifications"

    const-string v3, "bannerId=?"

    invoke-virtual {v0, v2, v3, v1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 6
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->insertNotification(Landroid/database/sqlite/SQLiteDatabase;Lcom/apple/android/music/model/notifications/InappPayload;)V

    .line 7
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 8
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 9
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    return-void
.end method


# virtual methods
.method public addDBChangeListener(Lcom/apple/android/music/model/notifications/DBChangeListener;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->dbChangeListeners:Ljava/util/List;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->dbChangeListeners:Ljava/util/List;

    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->dbChangeListeners:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public deleteAllNotifications()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 3
    const-string v1, "inapp_notifications"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 4
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 5
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 6
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 7
    sget-object v0, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->REMOVE_ALL:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    invoke-direct {p0, v0, v2}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->updateListeners(Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;Ljava/lang/String;)V

    return-void
.end method

.method public getAllNotificationsForTarget(Ljava/lang/String;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/notifications/InappPayload;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "SELECT * FROM inapp_notifications WHERE target==\'"

    .line 2
    .line 3
    const-string v1, "\'"

    .line 4
    .line 5
    invoke-static {v0, p1, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v1, p1, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    :try_start_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->populatePayloadItemFromCursor(Landroid/database/Cursor;)Lcom/apple/android/music/model/notifications/InappPayload;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 38
    .line 39
    .line 40
    move-result v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    if-nez v2, :cond_0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p0

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->isClosed()Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-nez p0, :cond_2

    .line 51
    .line 52
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 53
    .line 54
    .line 55
    :cond_2
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 56
    .line 57
    .line 58
    return-object v0

    .line 59
    :goto_1
    if-eqz p1, :cond_3

    .line 60
    .line 61
    invoke-interface {p1}, Landroid/database/Cursor;->isClosed()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_3

    .line 66
    .line 67
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 68
    .line 69
    .line 70
    :cond_3
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 71
    .line 72
    .line 73
    throw p0

    .line 74
    :catch_0
    if-eqz p1, :cond_4

    .line 75
    .line 76
    invoke-interface {p1}, Landroid/database/Cursor;->isClosed()Z

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    if-nez p0, :cond_4

    .line 81
    .line 82
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 83
    .line 84
    .line 85
    :cond_4
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 86
    .line 87
    .line 88
    return-object v0
.end method

.method public getCurrentValidNotifications(Ljava/lang/String;)Ljava/util/List;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/notifications/InappPayload;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "SELECT * FROM %s WHERE %s==\'%s\' AND %s==\'%s\' AND ("

    .line 8
    .line 9
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v2, " BETWEEN %s AND %s) AND %s<%s ORDER BY %s DESC, %s DESC"

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v2, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->ADD:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;->getCommand()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    const-string v12, "command_message_priority"

    .line 35
    .line 36
    const-string v13, "serialNumber"

    .line 37
    .line 38
    const-string v3, "inapp_notifications"

    .line 39
    .line 40
    const-string v4, "target"

    .line 41
    .line 42
    const-string v6, "command"

    .line 43
    .line 44
    const-string v8, "notBefore"

    .line 45
    .line 46
    const-string v9, "notAfter"

    .line 47
    .line 48
    const-string v10, "currentUsageCount"

    .line 49
    .line 50
    const-string v11, "maxUsageCount"

    .line 51
    .line 52
    move-object v5, p1

    .line 53
    filled-new-array/range {v3 .. v13}, [Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const/4 v0, 0x0

    .line 62
    invoke-virtual {v1, p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    new-instance v2, Ljava/util/ArrayList;

    .line 67
    .line 68
    const/4 v0, 0x1

    .line 69
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 70
    .line 71
    .line 72
    :try_start_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_1

    .line 77
    .line 78
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->populatePayloadItemFromCursor(Landroid/database/Cursor;)Lcom/apple/android/music/model/notifications/InappPayload;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 86
    .line 87
    .line 88
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    if-nez v0, :cond_0

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :catchall_0
    move-exception v0

    .line 93
    move-object p0, v0

    .line 94
    goto :goto_2

    .line 95
    :catch_0
    move-exception v0

    .line 96
    move-object p0, v0

    .line 97
    goto :goto_1

    .line 98
    :cond_1
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->isClosed()Z

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    if-nez p0, :cond_2

    .line 103
    .line 104
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 105
    .line 106
    .line 107
    :cond_2
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 108
    .line 109
    .line 110
    return-object v2

    .line 111
    :goto_1
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    .line 113
    .line 114
    if-eqz p1, :cond_3

    .line 115
    .line 116
    invoke-interface {p1}, Landroid/database/Cursor;->isClosed()Z

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    if-nez p0, :cond_3

    .line 121
    .line 122
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 123
    .line 124
    .line 125
    :cond_3
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 126
    .line 127
    .line 128
    return-object v2

    .line 129
    :goto_2
    if-eqz p1, :cond_4

    .line 130
    .line 131
    invoke-interface {p1}, Landroid/database/Cursor;->isClosed()Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-nez v0, :cond_4

    .line 136
    .line 137
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 138
    .line 139
    .line 140
    :cond_4
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 141
    .line 142
    .line 143
    throw p0
.end method

.method public getNotificationSingle(Ljava/lang/String;)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/music/model/notifications/InappPayload;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$4;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB$4;-><init>(Lcom/apple/android/music/model/notifications/InappNotificationsDB;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, LMh/a;

    .line 7
    .line 8
    invoke-direct {p0, v0}, LMh/a;-><init>(Lzh/p;)V

    .line 9
    .line 10
    .line 11
    sget-object p1, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->exService:Ljava/util/concurrent/ExecutorService;

    .line 12
    .line 13
    sget-object v0, LWh/a;->a:LOh/o;

    .line 14
    .line 15
    new-instance v0, LOh/d;

    .line 16
    .line 17
    invoke-direct {v0, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public handleInappNotification(Lcom/apple/android/music/model/notifications/InappPayload;)V
    .locals 2

    .line 13
    sget-object v0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->exService:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lcom/apple/android/music/model/notifications/InappNotificationsDB$2;

    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB$2;-><init>(Lcom/apple/android/music/model/notifications/InappNotificationsDB;Lcom/apple/android/music/model/notifications/InappPayload;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    return-void
.end method

.method public insertNotification(Lcom/apple/android/music/model/notifications/InappPayload;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 20
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 22
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->insertNotification(Landroid/database/sqlite/SQLiteDatabase;Lcom/apple/android/music/model/notifications/InappPayload;)V

    .line 23
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 24
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 25
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    return-void
.end method

.method public onCreate(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 0

    .line 1
    const-string p0, "CREATE TABLE IF NOT EXISTS inapp_notifications (serialNumber LONG DEFAULT 0 PRIMARY KEY, bundleId TEXT, bannerId TEXT, banner_set_id TEXT, target TEXT, command TEXT, command_message_type TEXT, command_message_priority INTEGER DEFAULT -1,notBefore LONG NOT NULL DEFAULT current_timestamp, notAfter LONG NOT NULL DEFAULT current_timestamp, maxUsageCount INTEGER DEFAULT 300, currentUsageCount INTEGER DEFAULT 0, template TEXT, banner_clicked INTEGER DEFAULT 0, parameters TEXT);"

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 0

    .line 1
    const/4 p2, 0x2

    .line 2
    if-ne p3, p2, :cond_0

    .line 3
    .line 4
    const-string p0, "ALTER TABLE inapp_notifications ADD COLUMN banner_set_id TEXT"

    .line 5
    .line 6
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string p0, "ALTER TABLE inapp_notifications ADD COLUMN banner_clicked INTEGER DEFAULT 0"

    .line 10
    .line 11
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const-string p2, "DROP TABLE IF EXISTS inapp_notifications"

    .line 16
    .line 17
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->onCreate(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public removeDBChangeListener(Lcom/apple/android/music/model/notifications/DBChangeListener;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->dbChangeListeners:Ljava/util/List;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public setBannerSetClicked(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->exService:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/model/notifications/InappNotificationsDB$6;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB$6;-><init>(Lcom/apple/android/music/model/notifications/InappNotificationsDB;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public updateCurrentUsage(Ljava/lang/String;I)V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->exService:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/model/notifications/InappNotificationsDB$5;

    .line 4
    .line 5
    invoke-direct {v1, p0, p2, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB$5;-><init>(Lcom/apple/android/music/model/notifications/InappNotificationsDB;ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public updateNotifications(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/notifications/InappPayload;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->exService:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/model/notifications/InappNotificationsDB$3;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB$3;-><init>(Lcom/apple/android/music/model/notifications/InappNotificationsDB;Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 9
    .line 10
    .line 11
    return-void
.end method
