.class Lcom/apple/android/music/model/notifications/InappNotificationsDB$5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/model/notifications/InappNotificationsDB;->updateCurrentUsage(Ljava/lang/String;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

.field final synthetic val$currentUsage:I

.field final synthetic val$notificationID:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/notifications/InappNotificationsDB;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$5;->this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

    .line 2
    .line 3
    iput p2, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$5;->val$currentUsage:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$5;->val$notificationID:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$5;->this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 8
    .line 9
    .line 10
    new-instance v1, Landroid/content/ContentValues;

    .line 11
    .line 12
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 13
    .line 14
    .line 15
    iget v2, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$5;->val$currentUsage:I

    .line 16
    .line 17
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const-string v3, "currentUsageCount"

    .line 22
    .line 23
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 24
    .line 25
    .line 26
    sget v2, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->a:I

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$5;->val$notificationID:Ljava/lang/String;

    .line 29
    .line 30
    filled-new-array {p0}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    const-string v2, "inapp_notifications"

    .line 35
    .line 36
    const-string v3, "bannerId=?"

    .line 37
    .line 38
    invoke-virtual {v0, v2, v1, v3, p0}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 48
    .line 49
    .line 50
    return-void
.end method
