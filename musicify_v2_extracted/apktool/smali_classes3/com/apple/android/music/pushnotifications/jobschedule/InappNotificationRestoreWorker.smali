.class public Lcom/apple/android/music/pushnotifications/jobschedule/InappNotificationRestoreWorker;
.super Landroidx/work/Worker;
.source "MusicApp"


# static fields
.field private static final TAG:Ljava/lang/String; = "InappNotificationRestoreWorker"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public doWork()Landroidx/work/c$a;
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->restoreInappNotifications(Landroid/content/Context;)Lzh/m;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/apple/android/music/pushnotifications/jobschedule/InappNotificationRestoreWorker$1;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lcom/apple/android/music/pushnotifications/jobschedule/InappNotificationRestoreWorker$1;-><init>(Lcom/apple/android/music/pushnotifications/jobschedule/InappNotificationRestoreWorker;)V

    .line 21
    .line 22
    .line 23
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 24
    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {v0, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 33
    .line 34
    .line 35
    new-instance p0, Landroidx/work/c$a$c;

    .line 36
    .line 37
    invoke-direct {p0}, Landroidx/work/c$a$c;-><init>()V

    .line 38
    .line 39
    .line 40
    return-object p0
.end method
