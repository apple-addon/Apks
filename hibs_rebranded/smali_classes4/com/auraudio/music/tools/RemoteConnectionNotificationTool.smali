.class public Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final ID:Ljava/lang/String; = "HiByLink"

.field private static final TAG:Ljava/lang/String; = "RemoteConnectionNotific"

.field private static final logger:Lorg/apache/log4j/Logger;

.field static mInstance:Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;


# instance fields
.field private final HIBYMUSIC_REMOTE_NOTIFICATION:I

.field mActivity:Landroid/app/Activity;

.field mRemoteStatusBar:Landroid/widget/FrameLayout;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x3e9

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;->HIBYMUSIC_REMOTE_NOTIFICATION:I

    .line 7
    .line 8
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;->mInstance:Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;->mInstance:Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;->mInstance:Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;

    .line 13
    .line 14
    return-object v0
.end method

.method private setStatusBarColor(Landroid/app/Activity;I)V
    .locals 2

    .line 3
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    const/high16 v0, 0x4000000

    .line 4
    invoke-virtual {p1, v0}, Landroid/view/Window;->clearFlags(I)V

    .line 5
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const/16 v1, 0x500

    invoke-virtual {v0, v1}, Landroid/view/View;->setSystemUiVisibility(I)V

    const/high16 v0, -0x80000000

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/Window;->addFlags(I)V

    .line 7
    invoke-virtual {p1, p2}, Landroid/view/Window;->setStatusBarColor(I)V

    return-void
.end method

.method private stopMusicNotification()V
    .locals 3

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LJ4/r;

    .line 6
    .line 7
    sget v2, LJ4/r;->e:I

    .line 8
    .line 9
    invoke-direct {v1, v2}, LJ4/r;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public cancelConnectionNotification(Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string v0, "notification"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/app/NotificationManager;

    .line 8
    .line 9
    const/16 v0, 0x3e9

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/app/NotificationManager;->cancel(I)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    new-instance v0, LJ4/r;

    .line 19
    .line 20
    sget v1, LJ4/r;->b:I

    .line 21
    .line 22
    invoke-direct {v0, v1}, LJ4/r;-><init>(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public cancelConnectionNotifition(Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;->cancelConnectionNotification(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public sendConnectionNotification(Landroid/content/Context;Ljava/lang/String;)V
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "StringFormatInvalid"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "sendConnectionNotification: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "RemoteConnectionNotific"

    .line 19
    .line 20
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    const-string v0, "notification"

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroid/app/NotificationManager;

    .line 30
    .line 31
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 32
    .line 33
    const/16 v2, 0x1a

    .line 34
    .line 35
    if-lt v1, v2, :cond_0

    .line 36
    .line 37
    const-string v1, "HiByLink"

    .line 38
    .line 39
    invoke-static {p1, v1}, LJ4/l;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    new-instance v1, Landroid/app/Notification$Builder;

    .line 45
    .line 46
    invoke-direct {v1, p1}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    const v2, 0x7f080392

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v2}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    .line 53
    .line 54
    .line 55
    const-string v2, "HibyLink"

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Landroid/app/Notification$Builder;->setTicker(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    const v3, 0x7f08008a

    .line 65
    .line 66
    .line 67
    invoke-static {v2, v3}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v1, v2}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/Bitmap;)Landroid/app/Notification$Builder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const v2, 0x7f130300

    .line 79
    .line 80
    .line 81
    const/4 v3, 0x1

    .line 82
    new-array v3, v3, [Ljava/lang/Object;

    .line 83
    .line 84
    const/4 v4, 0x0

    .line 85
    aput-object p2, v3, v4

    .line 86
    .line 87
    invoke-virtual {p1, v2, v3}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {v1, p1}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    const/4 p2, 0x2

    .line 99
    iput p2, p1, Landroid/app/Notification;->flags:I

    .line 100
    .line 101
    const/16 p2, 0x3e9

    .line 102
    .line 103
    invoke-virtual {v0, p2, p1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 104
    .line 105
    .line 106
    invoke-direct {p0}, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;->stopMusicNotification()V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public setStatusBarColor(Landroid/app/Activity;Z)V
    .locals 1

    if-eqz p2, :cond_0

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const v0, 0x7f0603b0

    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getColor(I)I

    move-result p2

    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;->setStatusBarColor(Landroid/app/Activity;I)V

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;->setStatusBarColor(Landroid/app/Activity;I)V

    :goto_0
    return-void
.end method

.method public startConnectionNotifition(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;->sendConnectionNotification(Landroid/content/Context;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
