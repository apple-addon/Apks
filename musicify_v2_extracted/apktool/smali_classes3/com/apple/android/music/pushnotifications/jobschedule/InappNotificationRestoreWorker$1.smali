.class Lcom/apple/android/music/pushnotifications/jobschedule/InappNotificationRestoreWorker$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/pushnotifications/jobschedule/InappNotificationRestoreWorker;->doWork()Landroidx/work/c$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/music/model/notifications/InAppSyncResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/pushnotifications/jobschedule/InappNotificationRestoreWorker;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/pushnotifications/jobschedule/InappNotificationRestoreWorker;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/pushnotifications/jobschedule/InappNotificationRestoreWorker$1;->this$0:Lcom/apple/android/music/pushnotifications/jobschedule/InappNotificationRestoreWorker;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Lcom/apple/android/music/model/notifications/InAppSyncResponse;)V
    .locals 1

    .line 2
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/InAppSyncResponse;->getCommands()Ljava/util/List;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/InAppSyncResponse;->getCommands()Ljava/util/List;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 5
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_0

    .line 6
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object p1

    .line 7
    invoke-static {p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->getInstance(Landroid/content/Context;)Lcom/apple/android/music/model/notifications/NotificationsDB;

    move-result-object p1

    .line 8
    invoke-interface {p1, p0}, Lcom/apple/android/music/model/notifications/NotificationsDB;->updateNotifications(Ljava/util/List;)V

    .line 9
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/model/notifications/InappPayload;

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/InappPayload;->getSerialNumber()J

    move-result-wide p0

    .line 11
    invoke-static {}, Lja/t0;->a()Lja/E0;

    move-result-object v0

    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    sget-object p1, Lja/t0;->b:LO2/e$a;

    invoke-virtual {v0, p1, p0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/model/notifications/InAppSyncResponse;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/pushnotifications/jobschedule/InappNotificationRestoreWorker$1;->accept(Lcom/apple/android/music/model/notifications/InAppSyncResponse;)V

    return-void
.end method
