.class public Lcom/hiby/music/smartlink/client/ControllerModelImpl;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;,
        Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;,
        Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;
    }
.end annotation


# static fields
.field public static final PacketTimeOut:I = 0xbb8

.field public static final TAG:Ljava/lang/String; = "ControllerModelImpl"

.field private static controllerModelImpl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;


# instance fields
.field private final LOCK_MANAGER:Ljava/lang/Object;

.field private alreadyAddListener:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private connectState:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

.field private mHlAction:Lcom/hiby/music/smartlink/hl/HlAction;

.field protected volatile mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

.field protected mName2Manager:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Lcom/hiby/music/smartlink/client/HlClientManager;",
            ">;"
        }
    .end annotation
.end field

.field private mOnStateEventListener:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;->Disconnected:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->connectState:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mOnStateEventListener:Ljava/util/List;

    .line 14
    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->alreadyAddListener:Ljava/util/List;

    .line 21
    .line 22
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mName2Manager:Ljava/util/concurrent/ConcurrentHashMap;

    .line 28
    .line 29
    new-instance v0, Ljava/lang/Object;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 35
    .line 36
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public static synthetic access$000(Lcom/hiby/music/smartlink/client/ControllerModelImpl;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/hiby/music/smartlink/client/ControllerModelImpl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->closeManager()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$202(Lcom/hiby/music/smartlink/client/ControllerModelImpl;Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;)Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->connectState:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$300(Lcom/hiby/music/smartlink/client/ControllerModelImpl;)Lcom/hiby/music/smartlink/hl/HlAction;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlAction:Lcom/hiby/music/smartlink/hl/HlAction;

    .line 2
    .line 3
    return-object p0
.end method

.method private closeManager()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mName2Manager:Ljava/util/concurrent/ConcurrentHashMap;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 11
    .line 12
    invoke-virtual {v2}, Lcom/hiby/music/smartlink/client/HlClientManager;->name()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/client/HlClientManager;->unregisterDevice()I

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    :goto_0
    monitor-exit v0

    .line 31
    return-void

    .line 32
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    throw v1
.end method

.method public static getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->controllerModelImpl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->controllerModelImpl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->controllerModelImpl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 13
    .line 14
    return-object v0
.end method

.method private resetAllInfo()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-virtual {v1, v2}, Lcom/hiby/music/smartlink/source/MediaInfo;->reset(Z)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 17
    .line 18
    iget-object v1, v1, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Lcom/hiby/music/smartlink/source/MediaListInfo;->reset(Z)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 24
    .line 25
    iget-object v1, v1, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/DeviceInfo;->reset()V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 31
    .line 32
    iget-object v1, v1, Lcom/hiby/music/smartlink/client/HlClientManager;->mScanInfo:Lcom/hiby/music/smartlink/source/ScanInfo;

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/ScanInfo;->reset()V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v1

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    :goto_0
    monitor-exit v0

    .line 41
    return-void

    .line 42
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    throw v1
.end method


# virtual methods
.method public addOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V
    .locals 2

    .line 1
    const-class v0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->contains(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mOnStateEventListener:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const-string p1, "ControllerModelImpl"

    .line 19
    .line 20
    const-string v1, "EventListener already exist when addOnStateEventListener"

    .line 21
    .line 22
    invoke-static {p1, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    :goto_0
    monitor-exit v0

    .line 26
    return-void

    .line 27
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw p1
.end method

.method public checkIsConnect()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/client/HlClientManager;->isActive()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    monitor-exit v0

    .line 15
    return v1

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    monitor-exit v0

    .line 19
    const/4 v0, 0x0

    .line 20
    return v0

    .line 21
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v1
.end method

.method public checkIsDisconnect()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/client/HlClientManager;->isFree()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    monitor-exit v0

    .line 15
    return v1

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    monitor-exit v0

    .line 19
    const/4 v0, 0x1

    .line 20
    return v0

    .line 21
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v1
.end method

.method public checkIsDisconnecting()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->connectState:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;->Disconnecting:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public closeForAnotherConnect(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->connectState:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;->Disconnecting:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    sget-object v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;->Disconnected:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    return v2

    .line 15
    :cond_1
    new-instance v0, Ljava/lang/Thread;

    .line 16
    .line 17
    new-instance v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$2;

    .line 18
    .line 19
    invoke-direct {v1, p0, p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$2;-><init>(Lcom/hiby/music/smartlink/client/ControllerModelImpl;Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 26
    .line 27
    .line 28
    return v2
.end method

.method public closeWhileError()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->closeManager()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;->Disconnected:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->connectState:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 7
    .line 8
    sget-object v0, Lcom/hiby/music/smartlink/source/ActionMsg;->Disconnect_Server_Error:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyDisconnected(Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public closeWhileServerDisconnect()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$3;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$3;-><init>(Lcom/hiby/music/smartlink/client/ControllerModelImpl;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public connect()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return v2

    .line 11
    :catchall_0
    move-exception v1

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    sget-object v0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;->Connecting:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 19
    .line 20
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->connectState:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 21
    .line 22
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/HlClientManager;->openConnection()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-lez v0, :cond_1

    .line 29
    .line 30
    sget-object v0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;->Connected:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->connectState:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyConnected()V

    .line 35
    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    sget-object v0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;->Disconnected:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 40
    .line 41
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->connectState:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 42
    .line 43
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->closeManager()V

    .line 44
    .line 45
    .line 46
    sget-object v0, Lcom/hiby/music/smartlink/source/ActionMsg;->Disconnect_No_Response:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyDisconnected(Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_0
    return v2

    .line 52
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    throw v1
.end method

.method public contains(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mOnStateEventListener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public disconnect()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->connectState:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;->Disconnecting:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return v0

    .line 9
    :cond_0
    sget-object v2, Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;->Disconnected:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne v0, v2, :cond_1

    .line 13
    .line 14
    return v3

    .line 15
    :cond_1
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->connectState:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 16
    .line 17
    new-instance v0, Ljava/lang/Thread;

    .line 18
    .line 19
    new-instance v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$1;

    .line 20
    .line 21
    invoke-direct {v1, p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$1;-><init>(Lcom/hiby/music/smartlink/client/ControllerModelImpl;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 28
    .line 29
    .line 30
    return v3
.end method

.method public doAction(Lcom/hiby/music/smartlink/hl/HlAction;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlAction:Lcom/hiby/music/smartlink/hl/HlAction;

    .line 2
    .line 3
    new-instance p1, Ljava/lang/Thread;

    .line 4
    .line 5
    new-instance v0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$4;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$4;-><init>(Lcom/hiby/music/smartlink/client/ControllerModelImpl;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 9
    .line 10
    invoke-virtual {v1, p1, p2}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    monitor-exit v0

    .line 15
    return-object p1

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    monitor-exit v0

    .line 19
    const/4 p1, 0x0

    .line 20
    return-object p1

    .line 21
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw p1
.end method

.method public getAddress()Lcom/hiby/music/smartlink/source/Address;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/client/HlClientManager;->isActive()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 17
    .line 18
    iget-object v1, v1, Lcom/hiby/music/smartlink/client/HlClientManager;->mAddress:Lcom/hiby/music/smartlink/source/Address;

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-object v1

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    monitor-exit v0

    .line 25
    const/4 v0, 0x0

    .line 26
    return-object v0

    .line 27
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw v1
.end method

.method public getDeviceInfo()Lcom/hiby/music/smartlink/source/DeviceInfo;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-object v1

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    monitor-exit v0

    .line 17
    const/4 v0, 0x0

    .line 18
    return-object v0

    .line 19
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw v1
.end method

.method public getMediaInfo()Lcom/hiby/music/smartlink/source/MediaInfo;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-object v1

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    monitor-exit v0

    .line 17
    const/4 v0, 0x0

    .line 18
    return-object v0

    .line 19
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw v1
.end method

.method public getMediaListInfo()Lcom/hiby/music/smartlink/source/MediaListInfo;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-object v1

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    monitor-exit v0

    .line 17
    const/4 v0, 0x0

    .line 18
    return-object v0

    .line 19
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw v1
.end method

.method public getScanInfo()Lcom/hiby/music/smartlink/source/ScanInfo;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/hiby/music/smartlink/client/HlClientManager;->mScanInfo:Lcom/hiby/music/smartlink/source/ScanInfo;

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-object v1

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    monitor-exit v0

    .line 17
    const/4 v0, 0x0

    .line 18
    return-object v0

    .line 19
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw v1
.end method

.method public initDevice(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/source/Address;->uuid()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mName2Manager:Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 12
    .line 13
    if-nez v1, :cond_3

    .line 14
    .line 15
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/source/Address;->getType()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x1

    .line 20
    if-eq v2, v3, :cond_2

    .line 21
    .line 22
    const/4 v3, 0x2

    .line 23
    if-eq v2, v3, :cond_1

    .line 24
    .line 25
    const/16 v3, 0x8

    .line 26
    .line 27
    if-eq v2, v3, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance v1, Lcom/hiby/music/smartlink/client/ble/HlBleManager;

    .line 31
    .line 32
    invoke-direct {v1, p1, p2}, Lcom/hiby/music/smartlink/client/ble/HlBleManager;-><init>(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    new-instance v1, Lcom/hiby/music/smartlink/client/wifi/HlWifiManager;

    .line 37
    .line 38
    invoke-direct {v1, p1, p2}, Lcom/hiby/music/smartlink/client/wifi/HlWifiManager;-><init>(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    new-instance v1, Lcom/hiby/music/smartlink/client/bt/HlBtManager;

    .line 43
    .line 44
    invoke-direct {v1, p1, p2}, Lcom/hiby/music/smartlink/client/bt/HlBtManager;-><init>(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    if-eqz v1, :cond_3

    .line 48
    .line 49
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mName2Manager:Ljava/util/concurrent/ConcurrentHashMap;

    .line 50
    .line 51
    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    :cond_3
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 55
    .line 56
    monitor-enter p1

    .line 57
    :try_start_0
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 58
    .line 59
    monitor-exit p1

    .line 60
    return-void

    .line 61
    :catchall_0
    move-exception p2

    .line 62
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    throw p2
.end method

.method public isConnecting()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/client/HlClientManager;->isConnecting()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    monitor-exit v0

    .line 15
    return v1

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->connectState:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 20
    .line 21
    sget-object v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;->Connecting:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 22
    .line 23
    if-ne v0, v1, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v0, 0x0

    .line 28
    :goto_0
    return v0

    .line 29
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    throw v1
.end method

.method public notifyConnected()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mOnStateEventListener:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;->onConnect()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public notifyDeviceConfigsChanged(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mOnStateEventListener:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {v1, p1, p2, p3}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;->onDeciveConfigsUpdate(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public notifyDeviceInfoDataChanged(Lcom/hiby/music/smartlink/source/DeviceInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mOnStateEventListener:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {v1, p1, p2}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;->onDeviceInfoDataUpdate(Lcom/hiby/music/smartlink/source/DeviceInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public notifyDisconnected(Lcom/hiby/music/smartlink/source/ActionMsg;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mOnStateEventListener:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {v1, p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;->onDisconnected(Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public notifyGetDescription(Z)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mOnStateEventListener:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {v1, p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;->onGetDescription(Z)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public notifyMediaInfoDataChanged(Lcom/hiby/music/smartlink/source/MediaInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mOnStateEventListener:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {v1, p1, p2}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;->onMediaInfoDataUpdate(Lcom/hiby/music/smartlink/source/MediaInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public notifyMediaListInfoChanged(Lcom/hiby/music/smartlink/source/MediaListInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mOnStateEventListener:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {v1, p1, p2}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;->onMediaListInfoUpdate(Lcom/hiby/music/smartlink/source/MediaListInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public notifyReconnected(Z)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mOnStateEventListener:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {v1, p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;->onReconnect(Z)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public notifyScanInfoChanged(Lcom/hiby/music/smartlink/source/ScanInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mOnStateEventListener:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {v1, p1, p2}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;->onScanInfoUpdate(Lcom/hiby/music/smartlink/source/ScanInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public notifySendFileDatas(I)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mOnStateEventListener:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {v1, p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;->onSendFileDatas(I)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public notifySendFileInit(I)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mOnStateEventListener:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {v1, p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;->onSendFileInit(I)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public removeOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V
    .locals 2

    .line 1
    const-class v0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mOnStateEventListener:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v1, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    throw p1
.end method

.method public resumeConnectState()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->LOCK_MANAGER:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/HlClientManager;->isActive()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    sget-object v0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;->Connected:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->connectState:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyConnected()V

    .line 30
    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    invoke-virtual {p0, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyGetDescription(Z)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/HlClientManager;->initAllBaseData()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    sget-object v0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;->Disconnected:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 43
    .line 44
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->connectState:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 45
    .line 46
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->closeManager()V

    .line 47
    .line 48
    .line 49
    sget-object v0, Lcom/hiby/music/smartlink/source/ActionMsg;->Disconnect_No_Toast:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyDisconnected(Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    :goto_0
    return-void

    .line 55
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    throw v1
.end method
