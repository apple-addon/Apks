.class Lcom/apple/android/music/model/notifications/InappNotificationsDB$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/model/notifications/InappNotificationsDB;->handleInappNotification(Lcom/apple/android/music/model/notifications/InappPayload;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

.field final synthetic val$payload:Lcom/apple/android/music/model/notifications/InappPayload;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/notifications/InappNotificationsDB;Lcom/apple/android/music/model/notifications/InappPayload;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$2;->this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$2;->val$payload:Lcom/apple/android/music/model/notifications/InappPayload;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$2;->this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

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
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$2;->this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$2;->val$payload:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 13
    .line 14
    invoke-static {v1, v0, p0}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->c(Lcom/apple/android/music/model/notifications/InappNotificationsDB;Landroid/database/sqlite/SQLiteDatabase;Lcom/apple/android/music/model/notifications/InappPayload;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 24
    .line 25
    .line 26
    return-void
.end method
