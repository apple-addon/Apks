.class public Lcom/auraudio/music/tools/StateBroadCastReceiverTool;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "StateBroadCastReceiverTool"

.field private static mContext:Landroid/content/Context;

.field private static sStatusTool:Lcom/auraudio/music/tools/StateBroadCastReceiverTool;


# instance fields
.field private isReceiver:Z

.field private mMmqStateService:Landroid/content/Intent;

.field private mMqStutesBroadCast:Lcom/auraudio/music/broadcast/MsebAndEqStateBroadCastReceiver;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->isReceiver:Z

    .line 6
    .line 7
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/tools/StateBroadCastReceiverTool;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->sStatusTool:Lcom/auraudio/music/tools/StateBroadCastReceiverTool;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->sStatusTool:Lcom/auraudio/music/tools/StateBroadCastReceiverTool;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->sStatusTool:Lcom/auraudio/music/tools/StateBroadCastReceiverTool;

    .line 13
    .line 14
    return-object v0
.end method

.method public static init(Landroid/content/Context;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->getInstance()Lcom/auraudio/music/tools/StateBroadCastReceiverTool;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->receiver()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private initMmqLisenerBroadCastReceiver(Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->mMqStutesBroadCast:Lcom/auraudio/music/broadcast/MsebAndEqStateBroadCastReceiver;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/broadcast/MsebAndEqStateBroadCastReceiver;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/broadcast/MsebAndEqStateBroadCastReceiver;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->mMqStutesBroadCast:Lcom/auraudio/music/broadcast/MsebAndEqStateBroadCastReceiver;

    .line 11
    .line 12
    new-instance v0, Landroid/content/IntentFilter;

    .line 13
    .line 14
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v1, "current_music_playing_is_mmq"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "current_music_playing_is_not_mmq"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->mMqStutesBroadCast:Lcom/auraudio/music/broadcast/MsebAndEqStateBroadCastReceiver;

    .line 32
    .line 33
    invoke-virtual {p1, v1, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    iput-boolean p1, p0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->isReceiver:Z

    .line 38
    .line 39
    :cond_0
    return-void
.end method


# virtual methods
.method public onEvent(Lcom/auraudio/music/smartplayer/event/QualityAuthSupportEvent;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->ASYNC:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/QualityAuthSupportEvent;->isSupprot()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->receiver()V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->unReceiver()V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public receiver()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    sget-object v0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->mContext:Landroid/content/Context;

    .line 25
    .line 26
    invoke-direct {p0, v0}, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->initMmqLisenerBroadCastReceiver(Landroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public unReceiver()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->mMqStutesBroadCast:Lcom/auraudio/music/broadcast/MsebAndEqStateBroadCastReceiver;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->isReceiver:Z

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    sget-object v0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v2, p0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->mMqStutesBroadCast:Lcom/auraudio/music/broadcast/MsebAndEqStateBroadCastReceiver;

    .line 24
    .line 25
    invoke-virtual {v0, v2}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->mMqStutesBroadCast:Lcom/auraudio/music/broadcast/MsebAndEqStateBroadCastReceiver;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    iput-boolean v0, p0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->isReceiver:Z

    .line 32
    .line 33
    :cond_1
    sget-object v0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->mContext:Landroid/content/Context;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object v2, p0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->mMmqStateService:Landroid/content/Intent;

    .line 38
    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    invoke-virtual {v0, v2}, Landroid/content/Context;->stopService(Landroid/content/Intent;)Z

    .line 42
    .line 43
    .line 44
    iput-object v1, p0, Lcom/auraudio/music/tools/StateBroadCastReceiverTool;->mMmqStateService:Landroid/content/Intent;

    .line 45
    .line 46
    :cond_2
    return-void
.end method
