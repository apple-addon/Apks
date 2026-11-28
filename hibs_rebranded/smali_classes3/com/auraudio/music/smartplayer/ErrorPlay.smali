.class public Lcom/auraudio/music/smartplayer/ErrorPlay;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;,
        Lcom/auraudio/music/smartplayer/ErrorPlay$ErrorMessageHandler;,
        Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;,
        Lcom/auraudio/music/smartplayer/ErrorPlay$ToastDialog;,
        Lcom/auraudio/music/smartplayer/ErrorPlay$ErrorPlayDialogCallback;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "ErrorPlay"

.field private static volatile mErrorPlay:Lcom/auraudio/music/smartplayer/ErrorPlay;


# instance fields
.field private isNext:Z

.field private isfromUser:Z

.field private lastTime:J

.field private mContext:Landroid/content/Context;

.field private mDialogImpl:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

.field private mErrorMessageHandler:Lcom/auraudio/music/smartplayer/ErrorPlay$ErrorMessageHandler;

.field private mEventListener:Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;

.field private post:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->isfromUser:Z

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->lastTime:J

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->post:I

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/ErrorPlay;)Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mDialogImpl:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/smartplayer/ErrorPlay;Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;)Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mDialogImpl:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/ErrorPlay;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/ErrorPlay;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->isNext:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/ErrorPlay;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->isfromUser:Z

    .line 2
    .line 3
    return p0
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mErrorPlay:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/ErrorPlay;->mErrorPlay:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/ErrorPlay;->mErrorPlay:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mErrorPlay:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 27
    .line 28
    return-object v0
.end method


# virtual methods
.method public cancelErrorDialog()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, Landroid/app/Activity;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Landroid/app/Activity;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    check-cast v0, Landroid/app/Activity;

    .line 20
    .line 21
    new-instance v1, Lcom/auraudio/music/smartplayer/ErrorPlay$2;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/ErrorPlay$2;-><init>(Lcom/auraudio/music/smartplayer/ErrorPlay;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public init(Landroid/content/Context;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mDialogImpl:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->releaseResouce()V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mEventListener:Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    new-instance p1, Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;

    .line 14
    .line 15
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;-><init>(Lcom/auraudio/music/smartplayer/ErrorPlay;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mEventListener:Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mEventListener:Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public releaseResouce()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mEventListener:Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mEventListener:Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mEventListener:Lcom/auraudio/music/smartplayer/ErrorPlay$PlayerEventListener;

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public setErrorMessageHandler(Lcom/auraudio/music/smartplayer/ErrorPlay$ErrorMessageHandler;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mErrorMessageHandler:Lcom/auraudio/music/smartplayer/ErrorPlay$ErrorMessageHandler;

    .line 2
    .line 3
    return-void
.end method

.method public showErrorPlayDialog(IZZ)V
    .locals 5

    .line 1
    iput-boolean p3, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->isNext:Z

    .line 2
    .line 3
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->lastTime:J

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    cmp-long v4, v0, v2

    .line 9
    .line 10
    if-eqz v4, :cond_1

    .line 11
    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    iget-wide v2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->lastTime:J

    .line 17
    .line 18
    sub-long/2addr v0, v2

    .line 19
    const-wide/16 v2, 0x7d0

    .line 20
    .line 21
    cmp-long v4, v0, v2

    .line 22
    .line 23
    if-gez v4, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iput p3, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->post:I

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :goto_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->post:I

    .line 30
    .line 31
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    iput v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->post:I

    .line 34
    .line 35
    const/4 v1, 0x5

    .line 36
    if-ne v0, v1, :cond_2

    .line 37
    .line 38
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;

    .line 43
    .line 44
    const-string v2, "playError"

    .line 45
    .line 46
    invoke-direct {v1, v2, p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iput-boolean p3, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->isNext:Z

    .line 53
    .line 54
    new-instance v0, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v1, "ErrorPlayDialog: errCode:"

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 75
    .line 76
    .line 77
    move-result-wide v0

    .line 78
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->lastTime:J

    .line 79
    .line 80
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mErrorMessageHandler:Lcom/auraudio/music/smartplayer/ErrorPlay$ErrorMessageHandler;

    .line 81
    .line 82
    if-eqz v0, :cond_3

    .line 83
    .line 84
    iget-boolean p3, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->isNext:Z

    .line 85
    .line 86
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/ErrorPlay$ErrorMessageHandler;->handleMessage(IZZ)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_3
    const/16 v0, 0x117

    .line 91
    .line 92
    if-eq p1, v0, :cond_4

    .line 93
    .line 94
    const/16 v0, 0x118

    .line 95
    .line 96
    if-eq p1, v0, :cond_4

    .line 97
    .line 98
    const/16 v0, 0x119

    .line 99
    .line 100
    if-eq p1, v0, :cond_4

    .line 101
    .line 102
    const/16 v0, 0x114

    .line 103
    .line 104
    if-ne p1, v0, :cond_5

    .line 105
    .line 106
    :cond_4
    iput-boolean p3, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->isNext:Z

    .line 107
    .line 108
    :cond_5
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->isfromUser:Z

    .line 109
    .line 110
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mContext:Landroid/content/Context;

    .line 111
    .line 112
    if-eqz p2, :cond_6

    .line 113
    .line 114
    instance-of p3, p2, Landroid/app/Activity;

    .line 115
    .line 116
    if-eqz p3, :cond_6

    .line 117
    .line 118
    check-cast p2, Landroid/app/Activity;

    .line 119
    .line 120
    invoke-virtual {p2}, Landroid/app/Activity;->isFinishing()Z

    .line 121
    .line 122
    .line 123
    move-result p2

    .line 124
    if-nez p2, :cond_6

    .line 125
    .line 126
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mContext:Landroid/content/Context;

    .line 127
    .line 128
    check-cast p2, Landroid/app/Activity;

    .line 129
    .line 130
    new-instance p3, Lcom/auraudio/music/smartplayer/ErrorPlay$1;

    .line 131
    .line 132
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/smartplayer/ErrorPlay$1;-><init>(Lcom/auraudio/music/smartplayer/ErrorPlay;I)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p2, p3}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 136
    .line 137
    .line 138
    :cond_6
    return-void
.end method

.method public showMessageDialog(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, Landroid/app/Activity;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Landroid/app/Activity;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    check-cast v0, Landroid/app/Activity;

    .line 20
    .line 21
    new-instance v1, Lcom/auraudio/music/smartplayer/ErrorPlay$3;

    .line 22
    .line 23
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/ErrorPlay$3;-><init>(Lcom/auraudio/music/smartplayer/ErrorPlay;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method
