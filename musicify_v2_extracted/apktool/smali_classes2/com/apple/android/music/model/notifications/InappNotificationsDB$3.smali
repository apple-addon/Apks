.class Lcom/apple/android/music/model/notifications/InappNotificationsDB$3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/model/notifications/InappNotificationsDB;->updateNotifications(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

.field final synthetic val$list:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/notifications/InappNotificationsDB;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$3;->this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$3;->val$list:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$3;->val$list:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$3;->this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$3;->val$list:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Lcom/apple/android/music/model/notifications/InappPayload;

    .line 37
    .line 38
    sget v3, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->a:I

    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/apple/android/music/model/notifications/InappPayload;->getCommandType()Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v3}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    iget-object v3, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$3;->this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

    .line 55
    .line 56
    invoke-static {v3, v0, v2}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->c(Lcom/apple/android/music/model/notifications/InappNotificationsDB;Landroid/database/sqlite/SQLiteDatabase;Lcom/apple/android/music/model/notifications/InappPayload;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 67
    .line 68
    .line 69
    :cond_1
    return-void
.end method
