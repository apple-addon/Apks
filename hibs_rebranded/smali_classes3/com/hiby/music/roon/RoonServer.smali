.class public Lcom/hiby/music/roon/RoonServer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;,
        Lcom/hiby/music/roon/RoonServer$RoonServerCheckRunnable;,
        Lcom/hiby/music/roon/RoonServer$RoonMmqEventListener;,
        Lcom/hiby/music/roon/RoonServer$Seek_Mode;
    }
.end annotation


# static fields
.field private static final CHECK_ROON_SERVER_TIME:I = 0x7530

.field private static final SYS_AUDIO_HW_LRBALANCE:Ljava/lang/String; = "vendor.audio.hiby.hw.lrbalance"

.field private static final Seek_Mode_1:Ljava/lang/String; = "absolute"

.field private static final Seek_Mode_2:Ljava/lang/String; = "relative"

.field private static final TAG:Ljava/lang/String; = "RoonServer"

.field private static volatile server:Lcom/hiby/music/roon/RoonServer;


# instance fields
.field public JSonSring:Ljava/lang/String;

.field private handler:Landroid/os/Handler;

.field private isDestoryBySelf:Z

.field private mBalanceValueServer:Landroid/database/ContentObserver;

.field private mCallBack:Lcom/hiby/music/roon/util/UsbDacDelayTimeGetCallBack;

.field private mContext:Landroid/content/Context;

.field private mHiByAudioCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;",
            ">;"
        }
    .end annotation
.end field

.field private mLight:I

.field private mRoonIsRun:Z

.field private mRoonMmqListener:Lcom/hiby/music/roon/RoonServer$RoonMmqEventListener;

.field private mRoonSample_rate:I

.field private mWifiStateBroadCastReceiver:Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;

.field private message:[C

.field private roonServerCheckRunnable:Lcom/hiby/music/roon/RoonServer$RoonServerCheckRunnable;


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hiby/music/roon/RoonServer;->mRoonIsRun:Z

    .line 6
    .line 7
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/hiby/music/roon/RoonServer;->mHiByAudioCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    iput-object v1, p0, Lcom/hiby/music/roon/RoonServer;->JSonSring:Ljava/lang/String;

    .line 16
    .line 17
    new-instance v1, Landroid/os/Handler;

    .line 18
    .line 19
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/hiby/music/roon/RoonServer;->handler:Landroid/os/Handler;

    .line 23
    .line 24
    iput-boolean v0, p0, Lcom/hiby/music/roon/RoonServer;->isDestoryBySelf:Z

    .line 25
    .line 26
    const/4 v0, 0x3

    .line 27
    new-array v0, v0, [C

    .line 28
    .line 29
    fill-array-data v0, :array_0

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/hiby/music/roon/RoonServer;->message:[C

    .line 33
    .line 34
    new-instance v0, Lcom/hiby/music/roon/RoonServer$2;

    .line 35
    .line 36
    new-instance v1, Landroid/os/Handler;

    .line 37
    .line 38
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-direct {v0, p0, v1}, Lcom/hiby/music/roon/RoonServer$2;-><init>(Lcom/hiby/music/roon/RoonServer;Landroid/os/Handler;)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lcom/hiby/music/roon/RoonServer;->mBalanceValueServer:Landroid/database/ContentObserver;

    .line 45
    .line 46
    return-void

    .line 47
    :array_0
    .array-data 2
        0x6ds
        0x71s
        0x61s
    .end array-data
.end method

.method public static synthetic access$1000(Lcom/hiby/music/roon/RoonServer;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/roon/RoonServer;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1100(Lcom/hiby/music/roon/RoonServer;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->stopRoon()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$1200(Lcom/hiby/music/roon/RoonServer;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/roon/RoonServer;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1300(Lcom/hiby/music/roon/RoonServer;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/roon/RoonServer;->startRoonJNI(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1400(Lcom/hiby/music/roon/RoonServer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->updataVolumeUI()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/hiby/music/roon/RoonServer;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/roon/RoonServer;->notifyUpdataMqMesActive(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$402(Lcom/hiby/music/roon/RoonServer;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/roon/RoonServer;->mLight:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$500(Lcom/hiby/music/roon/RoonServer;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/roon/RoonServer;->notifyUpdataLightValue(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$602(Lcom/hiby/music/roon/RoonServer;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/roon/RoonServer;->mRoonSample_rate:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$700(Lcom/hiby/music/roon/RoonServer;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/roon/RoonServer;->notifyOutPutStreamFormat(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/hiby/music/roon/RoonServer;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/roon/RoonServer;->notifyUpdataOrfsStringValue(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/hiby/music/roon/RoonServer;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/roon/RoonServer;->startRoon(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkRoonServer()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/roon/RoonServer;->isDestoryBySelf:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->handler:Landroid/os/Handler;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/hiby/music/roon/RoonServer;->roonServerCheckRunnable:Lcom/hiby/music/roon/RoonServer$RoonServerCheckRunnable;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lcom/hiby/music/roon/RoonServer;->roonServerCheckRunnable:Lcom/hiby/music/roon/RoonServer$RoonServerCheckRunnable;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->JSonSring:Ljava/lang/String;

    .line 16
    .line 17
    invoke-direct {p0, v0}, Lcom/hiby/music/roon/RoonServer;->startRoonJNI(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Lcom/hiby/music/roon/RoonServer;->isDestoryBySelf:Z

    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method public static getInstance()Lcom/hiby/music/roon/RoonServer;
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/roon/RoonServer;->server:Lcom/hiby/music/roon/RoonServer;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/hiby/music/roon/RoonServer;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/hiby/music/roon/RoonServer;->server:Lcom/hiby/music/roon/RoonServer;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/hiby/music/roon/RoonServer;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/hiby/music/roon/RoonServer;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/hiby/music/roon/RoonServer;->server:Lcom/hiby/music/roon/RoonServer;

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
    sget-object v0, Lcom/hiby/music/roon/RoonServer;->server:Lcom/hiby/music/roon/RoonServer;

    .line 27
    .line 28
    return-object v0
.end method

.method private getLRBalance()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "vendor.audio.hiby.hw.lrbalance"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {v0, v1, v2}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-gez v0, :cond_0

    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v2, "L"

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0

    .line 38
    :cond_0
    if-nez v0, :cond_1

    .line 39
    .line 40
    const-string v0, "0"

    .line 41
    .line 42
    return-object v0

    .line 43
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    const-string v2, "R"

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    return-object v0
.end method

.method private initBroadcast()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->mWifiStateBroadCastReceiver:Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;-><init>(Lcom/hiby/music/roon/RoonServer;Lcom/hiby/music/roon/RoonServer$1;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/hiby/music/roon/RoonServer;->mWifiStateBroadCastReceiver:Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;

    .line 12
    .line 13
    :cond_0
    new-instance v0, Landroid/content/IntentFilter;

    .line 14
    .line 15
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v1, "android.net.wifi.STATE_CHANGE"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v1, "roon_service_check_on_off_from_audio_setting"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v1, "android.media.VOLUME_CHANGED_ACTION"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v1, "android.media.EXTRA_VOLUME_STREAM_TYPE"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v1, "hiby_audio_server_mute_state_change"

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lcom/hiby/music/roon/RoonServer;->mContext:Landroid/content/Context;

    .line 44
    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    iget-object v2, p0, Lcom/hiby/music/roon/RoonServer;->mWifiStateBroadCastReceiver:Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;

    .line 48
    .line 49
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method private initMmqStateLisenter()V
    .locals 2

    .line 1
    new-instance v0, Lcom/hiby/music/roon/RoonServer$RoonMmqEventListener;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/hiby/music/roon/RoonServer$RoonMmqEventListener;-><init>(Lcom/hiby/music/roon/RoonServer$1;)V

    .line 5
    .line 6
    .line 7
    iput-object v0, p0, Lcom/hiby/music/roon/RoonServer;->mRoonMmqListener:Lcom/hiby/music/roon/RoonServer$RoonMmqEventListener;

    .line 8
    .line 9
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/hiby/music/roon/RoonServer;->mRoonMmqListener:Lcom/hiby/music/roon/RoonServer$RoonMmqEventListener;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->addMmqEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private isHiBySdkSupportRoon()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public static isNetConnected(Landroid/content/Context;)Z
    .locals 4

    .line 1
    const-string v0, "connectivity"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/net/ConnectivityManager;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p0, :cond_2

    .line 11
    .line 12
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    .line 14
    const/16 v2, 0x17

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    if-lt v1, v2, :cond_1

    .line 18
    .line 19
    invoke-static {p0}, Ls1/p;->a(Landroid/net/ConnectivityManager;)Landroid/net/Network;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p0, v1}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0, v3}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_0

    .line 40
    .line 41
    const/4 v1, 0x3

    .line 42
    invoke-virtual {p0, v1}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_2

    .line 47
    .line 48
    :cond_0
    :goto_0
    const/4 v0, 0x1

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    if-eqz p0, :cond_2

    .line 55
    .line 56
    invoke-virtual {p0}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_2

    .line 61
    .line 62
    invoke-virtual {p0}, Landroid/net/NetworkInfo;->getType()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eq v1, v3, :cond_0

    .line 67
    .line 68
    invoke-virtual {p0}, Landroid/net/NetworkInfo;->getType()I

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    const/16 v1, 0x9

    .line 73
    .line 74
    if-ne p0, v1, :cond_2

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    :goto_1
    if-nez v0, :cond_3

    .line 78
    .line 79
    new-instance p0, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string v1, "isNetConnected: "

    .line 85
    .line 86
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v1, ",neetwork check failed !!!"

    .line 93
    .line 94
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    const-string v1, "RoonServer"

    .line 102
    .line 103
    invoke-static {v1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    :cond_3
    return v0
.end method

.method private notifyOutPutStreamFormat(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->mHiByAudioCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;

    .line 18
    .line 19
    invoke-interface {v1, p1, p2}, Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;->outPutStreamFormat(II)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyUpdataLightValue(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->mHiByAudioCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;->updataLightValue(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyUpdataMqMesActive(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->mHiByAudioCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;->updataMmqMesActive(Z)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyUpdataOrfsStringValue(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->mHiByAudioCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;->updataOrfsStringValue(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private startRoon(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/hiby/music/roon/RoonServer;->isRoonServicesOn(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string p1, "RoonServer"

    .line 10
    .line 11
    const-string v0, "startRaatService: Failed, off by user"

    .line 12
    .line 13
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, Lcom/hiby/music/roon/RoonServer;->mRoonIsRun:Z

    .line 19
    .line 20
    new-instance v0, Ljava/lang/Thread;

    .line 21
    .line 22
    new-instance v1, Lcom/hiby/music/roon/RoonServer$1;

    .line 23
    .line 24
    invoke-direct {v1, p0, p1}, Lcom/hiby/music/roon/RoonServer$1;-><init>(Lcom/hiby/music/roon/RoonServer;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/hiby/music/roon/RoonServer;->roonServerCheckRunnable:Lcom/hiby/music/roon/RoonServer$RoonServerCheckRunnable;

    .line 34
    .line 35
    if-nez p1, :cond_1

    .line 36
    .line 37
    new-instance p1, Lcom/hiby/music/roon/RoonServer$RoonServerCheckRunnable;

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    invoke-direct {p1, p0, v0}, Lcom/hiby/music/roon/RoonServer$RoonServerCheckRunnable;-><init>(Lcom/hiby/music/roon/RoonServer;Lcom/hiby/music/roon/RoonServer$1;)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lcom/hiby/music/roon/RoonServer;->roonServerCheckRunnable:Lcom/hiby/music/roon/RoonServer$RoonServerCheckRunnable;

    .line 44
    .line 45
    :cond_1
    iget-object p1, p0, Lcom/hiby/music/roon/RoonServer;->handler:Landroid/os/Handler;

    .line 46
    .line 47
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->roonServerCheckRunnable:Lcom/hiby/music/roon/RoonServer$RoonServerCheckRunnable;

    .line 48
    .line 49
    const-wide/16 v1, 0x7530

    .line 50
    .line 51
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method private startRoonJNI(Ljava/lang/String;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/hiby/music/roon/util/VolumeUtils;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/roon/RoonServer;->isNetConnected(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "startRaatService: netConnected: "

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v2, "RoonServer"

    .line 25
    .line 26
    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-direct {p0, p1}, Lcom/hiby/music/roon/RoonServer;->startRoon(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    iput-boolean p1, p0, Lcom/hiby/music/roon/RoonServer;->mRoonIsRun:Z

    .line 37
    .line 38
    const-string p1, "startRaatService: Failed, network error"

    .line 39
    .line 40
    invoke-static {v2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    :goto_0
    return-void
.end method

.method private stopRoon()Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->stop()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iput-boolean v1, p0, Lcom/hiby/music/roon/RoonServer;->mRoonIsRun:Z

    .line 19
    .line 20
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->release()V

    .line 25
    .line 26
    .line 27
    :cond_1
    iput-boolean v2, p0, Lcom/hiby/music/roon/RoonServer;->isDestoryBySelf:Z

    .line 28
    .line 29
    return v0
.end method

.method private unregisterReceiver()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/hiby/music/roon/RoonServer;->mWifiStateBroadCastReceiver:Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private updataVolumeUI()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->updataRoonVolumUI()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/hiby/music/roon/RoonServer;->isDestoryBySelf:Z

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->checkRoonServer()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method


# virtual methods
.method public checkRoonServerJni()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->roonServerCheck()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/hiby/music/roon/RoonServer;->isDestoryBySelf:Z

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->checkRoonServer()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public getMmqFlag()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->message:[C

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/String;->valueOf([C)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getPluggedInForRoon()Ljava/lang/String;
    .locals 13

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    const-string v2, "digital"

    .line 6
    .line 7
    if-lt v0, v1, :cond_b

    .line 8
    .line 9
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "audio"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/media/AudioManager;

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    invoke-static {v0, v1}, LC4/n;->a(Landroid/media/AudioManager;I)[Landroid/media/AudioDeviceInfo;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    array-length v3, v0

    .line 27
    const/4 v4, 0x0

    .line 28
    move-object v6, v2

    .line 29
    const/4 v5, 0x0

    .line 30
    :goto_0
    if-ge v5, v3, :cond_a

    .line 31
    .line 32
    aget-object v7, v0, v5

    .line 33
    .line 34
    invoke-static {v7}, LC4/o;->a(Landroid/media/AudioDeviceInfo;)I

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    const/16 v9, 0x16

    .line 39
    .line 40
    const/4 v10, 0x4

    .line 41
    const/4 v11, 0x3

    .line 42
    if-eq v8, v11, :cond_0

    .line 43
    .line 44
    if-eq v8, v10, :cond_0

    .line 45
    .line 46
    if-eq v8, v9, :cond_0

    .line 47
    .line 48
    goto/16 :goto_3

    .line 49
    .line 50
    :cond_0
    iget-object v8, p0, Lcom/hiby/music/roon/RoonServer;->mContext:Landroid/content/Context;

    .line 51
    .line 52
    invoke-virtual {v8}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    const-string v12, "vendor.audio.hiby.hw.iisspdif"

    .line 57
    .line 58
    invoke-static {v8, v12}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v8

    .line 62
    const-string v12, "iis"

    .line 63
    .line 64
    invoke-virtual {v12, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    if-eqz v8, :cond_1

    .line 69
    .line 70
    const-string v6, "i2s"

    .line 71
    .line 72
    :cond_1
    invoke-static {v7}, LC4/o;->a(Landroid/media/AudioDeviceInfo;)I

    .line 73
    .line 74
    .line 75
    move-result v8

    .line 76
    if-ne v8, v9, :cond_2

    .line 77
    .line 78
    const-string v6, "usb"

    .line 79
    .line 80
    goto/16 :goto_3

    .line 81
    .line 82
    :cond_2
    invoke-static {v7}, LC4/p;->a(Landroid/media/AudioDeviceInfo;)Ljava/lang/CharSequence;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    invoke-interface {v7}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    invoke-virtual {v7}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    if-nez v8, :cond_9

    .line 99
    .line 100
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 101
    .line 102
    .line 103
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    const/4 v9, -0x1

    .line 108
    sparse-switch v8, :sswitch_data_0

    .line 109
    .line 110
    .line 111
    :goto_1
    const/4 v10, -0x1

    .line 112
    goto :goto_2

    .line 113
    :sswitch_0
    const-string v8, "balance_lo"

    .line 114
    .line 115
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    if-nez v7, :cond_3

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_3
    const/4 v10, 0x5

    .line 123
    goto :goto_2

    .line 124
    :sswitch_1
    const-string v8, "lineout"

    .line 125
    .line 126
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v7

    .line 130
    if-nez v7, :cond_8

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :sswitch_2
    const-string v8, "spdif"

    .line 134
    .line 135
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v7

    .line 139
    if-nez v7, :cond_4

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_4
    const/4 v10, 0x3

    .line 143
    goto :goto_2

    .line 144
    :sswitch_3
    const-string v8, "h2w"

    .line 145
    .line 146
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v7

    .line 150
    if-nez v7, :cond_5

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_5
    const/4 v10, 0x2

    .line 154
    goto :goto_2

    .line 155
    :sswitch_4
    const-string v8, "headphone"

    .line 156
    .line 157
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v7

    .line 161
    if-nez v7, :cond_6

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_6
    const/4 v10, 0x1

    .line 165
    goto :goto_2

    .line 166
    :sswitch_5
    const-string v8, "balance"

    .line 167
    .line 168
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v7

    .line 172
    if-nez v7, :cond_7

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_7
    const/4 v10, 0x0

    .line 176
    :cond_8
    :goto_2
    packed-switch v10, :pswitch_data_0

    .line 177
    .line 178
    .line 179
    goto :goto_3

    .line 180
    :pswitch_0
    const-string v6, "speakers"

    .line 181
    .line 182
    goto :goto_3

    .line 183
    :pswitch_1
    move-object v6, v2

    .line 184
    goto :goto_3

    .line 185
    :pswitch_2
    const-string v6, "headphones"

    .line 186
    .line 187
    :cond_9
    :goto_3
    add-int/lit8 v5, v5, 0x1

    .line 188
    .line 189
    goto/16 :goto_0

    .line 190
    .line 191
    :cond_a
    move-object v2, v6

    .line 192
    :cond_b
    return-object v2

    .line 193
    :sswitch_data_0
    .sparse-switch
        -0x14379124 -> :sswitch_5
        -0xc1fe472 -> :sswitch_4
        0x18ced -> :sswitch_3
        0x688fd04 -> :sswitch_2
        0xa8b8ada -> :sswitch_1
        0x519e45c6 -> :sswitch_0
    .end sparse-switch

    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public getSinglePath(Ljava/lang/String;)Lorg/json/JSONObject;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "quality"

    .line 7
    .line 8
    const-string v2, "lossless"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 11
    .line 12
    .line 13
    const-string v1, "type"

    .line 14
    .line 15
    const-string v2, "output"

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 18
    .line 19
    .line 20
    const-string v1, "method"

    .line 21
    .line 22
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public getSinglePathBAL()Lorg/json/JSONObject;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "type"

    .line 7
    .line 8
    const-string v2, "balance"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->getLRBalance()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, "0"

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const-string v3, "quality"

    .line 24
    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    const-string v2, "lossless"

    .line 28
    .line 29
    invoke-virtual {v0, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const-string v2, "enhanced"

    .line 34
    .line 35
    invoke-virtual {v0, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 36
    .line 37
    .line 38
    :goto_0
    const-string v2, "value"

    .line 39
    .line 40
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method public getSinglePathMmq(I)Lorg/json/JSONArray;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lorg/json/JSONArray;

    .line 7
    .line 8
    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/hiby/music/roon/RoonServer;->getPluggedInForRoon()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const-string v3, "headphones"

    .line 16
    .line 17
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    const-string v3, "speakers"

    .line 24
    .line 25
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    :cond_0
    invoke-virtual {p0}, Lcom/hiby/music/roon/RoonServer;->getSinglePathBAL()Lorg/json/JSONObject;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v1, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 36
    .line 37
    .line 38
    :cond_1
    if-eqz p1, :cond_6

    .line 39
    .line 40
    const-string v3, "quality"

    .line 41
    .line 42
    const-string v4, "enhanced"

    .line 43
    .line 44
    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 45
    .line 46
    .line 47
    const-string v3, "type"

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/hiby/music/roon/RoonServer;->getMmqFlag()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 54
    .line 55
    .line 56
    const-string v3, "digital"

    .line 57
    .line 58
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    const-string v4, "sub_type"

    .line 63
    .line 64
    if-eqz v3, :cond_2

    .line 65
    .line 66
    const-string v3, "core_decoder"

    .line 67
    .line 68
    invoke-virtual {v0, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    const-string v3, "renderer"

    .line 73
    .line 74
    invoke-virtual {v0, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 75
    .line 76
    .line 77
    :goto_0
    const/4 v3, 0x1

    .line 78
    const-string v4, "light_state"

    .line 79
    .line 80
    if-ne p1, v3, :cond_3

    .line 81
    .line 82
    const-string p1, "valid"

    .line 83
    .line 84
    invoke-virtual {v0, v4, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_3
    const/4 v3, 0x2

    .line 89
    if-ne p1, v3, :cond_4

    .line 90
    .line 91
    const-string p1, "authored"

    .line 92
    .line 93
    invoke-virtual {v0, v4, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_4
    const/4 v3, 0x3

    .line 98
    if-ne p1, v3, :cond_5

    .line 99
    .line 100
    const-string p1, "test_stream"

    .line 101
    .line 102
    invoke-virtual {v0, v4, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 103
    .line 104
    .line 105
    :cond_5
    :goto_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 108
    .line 109
    .line 110
    iget v3, p0, Lcom/hiby/music/roon/RoonServer;->mRoonSample_rate:I

    .line 111
    .line 112
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v3, ""

    .line 116
    .line 117
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    const-string v3, "original_sample_rate"

    .line 125
    .line 126
    invoke-virtual {v0, v3, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1, v0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 130
    .line 131
    .line 132
    :cond_6
    invoke-virtual {p0, v2}, Lcom/hiby/music/roon/RoonServer;->getSinglePath(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {v1, p1}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 137
    .line 138
    .line 139
    return-object v1
.end method

.method public getUsbDacDelay()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->mCallBack:Lcom/hiby/music/roon/util/UsbDacDelayTimeGetCallBack;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/hiby/music/roon/util/UsbDacDelayTimeGetCallBack;->getUsbDacDelayTime()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public initRoonServer(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->isHiBySdkSupportRoon()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->initRoonUtils()V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->initMmqStateLisenter()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "vendor.audio.hiby.hw.lrbalance"

    .line 23
    .line 24
    invoke-static {v1}, Landroid/provider/Settings$Global;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v2, 0x0

    .line 29
    iget-object v3, p0, Lcom/hiby/music/roon/RoonServer;->mBalanceValueServer:Landroid/database/ContentObserver;

    .line 30
    .line 31
    invoke-virtual {v0, v1, v2, v3}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lcom/hiby/music/roon/RoonServer;->mContext:Landroid/content/Context;

    .line 35
    .line 36
    sput-object p1, Lcom/hiby/music/roon/util/VolumeUtils;->mContext:Landroid/content/Context;

    .line 37
    .line 38
    return-void
.end method

.method public isRoonServicesOn(Landroid/content/Context;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "is_open_roon_server_from_user"

    .line 6
    .line 7
    invoke-static {p1, v0}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "yes"

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public isRoonStart()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/roon/RoonServer;->mRoonIsRun:Z

    .line 2
    .line 3
    return v0
.end method

.method public pause()V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "button"

    .line 7
    .line 8
    const-string v2, "pause"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1, v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->buttonContrlSet(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Lcom/hiby/music/roon/RoonServer;->isDestoryBySelf:Z

    .line 29
    .line 30
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->checkRoonServer()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    :goto_0
    return-void
.end method

.method public play()V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "button"

    .line 7
    .line 8
    const-string v2, "play"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1, v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->buttonContrlSet(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Lcom/hiby/music/roon/RoonServer;->isDestoryBySelf:Z

    .line 29
    .line 30
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->checkRoonServer()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    :goto_0
    return-void
.end method

.method public playnext()V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "button"

    .line 7
    .line 8
    const-string v2, "next"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1, v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->buttonContrlSet(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Lcom/hiby/music/roon/RoonServer;->isDestoryBySelf:Z

    .line 29
    .line 30
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->checkRoonServer()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    :goto_0
    return-void
.end method

.method public playpause()V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "button"

    .line 7
    .line 8
    const-string v2, "playpause"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1, v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->buttonContrlSet(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Lcom/hiby/music/roon/RoonServer;->isDestoryBySelf:Z

    .line 29
    .line 30
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->checkRoonServer()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    :goto_0
    return-void
.end method

.method public playprevious()V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "button"

    .line 7
    .line 8
    const-string v2, "previous"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1, v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->buttonContrlSet(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Lcom/hiby/music/roon/RoonServer;->isDestoryBySelf:Z

    .line 29
    .line 30
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->checkRoonServer()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    :goto_0
    return-void
.end method

.method public registerDelayTimeCallBack(Lcom/hiby/music/roon/util/UsbDacDelayTimeGetCallBack;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/roon/RoonServer;->mCallBack:Lcom/hiby/music/roon/util/UsbDacDelayTimeGetCallBack;

    .line 2
    .line 3
    return-void
.end method

.method public registerRoonCallback(Lcom/hiby/music/roon/util/RoonOutPutCallBack;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->registerRoonCallBack(Lcom/hiby/music/roon/util/RoonOutPutCallBack;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public registerRoonHiByAudioCallback(Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->mHiByAudioCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->mHiByAudioCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public roonDestory()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "roonDestory: isDestoryBySelf = "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-boolean v1, p0, Lcom/hiby/music/roon/RoonServer;->isDestoryBySelf:Z

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "RoonServer"

    .line 21
    .line 22
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->checkRoonServer()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public roonOutputForceTeadown(Ljava/lang/String;)V
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "reason"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1, v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->roonOutputForceTeadown(Ljava/lang/String;)I
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception p1

    .line 24
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void
.end method

.method public seek(Lcom/hiby/music/roon/RoonServer$Seek_Mode;I)V
    .locals 4

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lorg/json/JSONObject;

    .line 7
    .line 8
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 9
    .line 10
    .line 11
    sget-object v2, Lcom/hiby/music/roon/RoonServer$Seek_Mode;->ABSOLUTE:Lcom/hiby/music/roon/RoonServer$Seek_Mode;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    const-string v3, "mode"

    .line 14
    .line 15
    if-ne p1, v2, :cond_0

    .line 16
    .line 17
    :try_start_1
    const-string p1, "absolute"

    .line 18
    .line 19
    invoke-virtual {v1, v3, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception p1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    sget-object v2, Lcom/hiby/music/roon/RoonServer$Seek_Mode;->RELATIVE:Lcom/hiby/music/roon/RoonServer$Seek_Mode;

    .line 26
    .line 27
    if-ne p1, v2, :cond_1

    .line 28
    .line 29
    const-string p1, "relative"

    .line 30
    .line 31
    invoke-virtual {v1, v3, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    const-string p1, "seconds"

    .line 35
    .line 36
    invoke-virtual {v1, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 37
    .line 38
    .line 39
    const-string p1, "seek"

    .line 40
    .line 41
    invoke-virtual {v0, p1, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p1, p2}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->buttonContrlSet(Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    const/4 p1, 0x0

    .line 59
    iput-boolean p1, p0, Lcom/hiby/music/roon/RoonServer;->isDestoryBySelf:Z

    .line 60
    .line 61
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->checkRoonServer()V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 62
    .line 63
    .line 64
    goto :goto_2

    .line 65
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    :cond_2
    :goto_2
    return-void
.end method

.method public startRaatService(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->isHiBySdkSupportRoon()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput-object p1, p0, Lcom/hiby/music/roon/RoonServer;->JSonSring:Ljava/lang/String;

    .line 9
    .line 10
    invoke-direct {p0, p1}, Lcom/hiby/music/roon/RoonServer;->startRoonJNI(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->initBroadcast()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public stopRaatService()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/roon/RoonServer;->pause()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->stopRoon()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iget-object v1, p0, Lcom/hiby/music/roon/RoonServer;->mRoonMmqListener:Lcom/hiby/music/roon/RoonServer$RoonMmqEventListener;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget-object v2, p0, Lcom/hiby/music/roon/RoonServer;->mRoonMmqListener:Lcom/hiby/music/roon/RoonServer$RoonMmqEventListener;

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Lcom/hiby/music/sdk/SmartAv;->removeMmqEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;)V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    iput-object v1, p0, Lcom/hiby/music/roon/RoonServer;->mRoonMmqListener:Lcom/hiby/music/roon/RoonServer$RoonMmqEventListener;

    .line 23
    .line 24
    :cond_0
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->unregisterReceiver()V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/hiby/music/roon/RoonServer;->mContext:Landroid/content/Context;

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget-object v2, p0, Lcom/hiby/music/roon/RoonServer;->mBalanceValueServer:Landroid/database/ContentObserver;

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object v1, p0, Lcom/hiby/music/roon/RoonServer;->handler:Landroid/os/Handler;

    .line 41
    .line 42
    iget-object v2, p0, Lcom/hiby/music/roon/RoonServer;->roonServerCheckRunnable:Lcom/hiby/music/roon/RoonServer$RoonServerCheckRunnable;

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 45
    .line 46
    .line 47
    return v0
.end method

.method public toggleloop()V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "button"

    .line 7
    .line 8
    const-string v2, "toggleloop"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1, v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->buttonContrlSet(Ljava/lang/String;)I
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catch_0
    move-exception v0

    .line 26
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public togglesPlayMode()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->isShuffles_state()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getLoopValue()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, "disabled"

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/hiby/music/roon/RoonServer;->toggleshuffle()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/hiby/music/roon/RoonServer;->toggleloop()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    const-string v0, "loopone"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/hiby/music/roon/RoonServer;->toggleshuffle()V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-virtual {p0}, Lcom/hiby/music/roon/RoonServer;->toggleloop()V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    invoke-virtual {p0}, Lcom/hiby/music/roon/RoonServer;->toggleshuffle()V

    .line 56
    .line 57
    .line 58
    :cond_3
    :goto_0
    return-void
.end method

.method public toggleshuffle()V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "button"

    .line 7
    .line 8
    const-string v2, "toggleshuffle"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1, v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->buttonContrlSet(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Lcom/hiby/music/roon/RoonServer;->isDestoryBySelf:Z

    .line 29
    .line 30
    invoke-direct {p0}, Lcom/hiby/music/roon/RoonServer;->checkRoonServer()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    :goto_0
    return-void
.end method

.method public unregisterRoonCallback(Lcom/hiby/music/roon/util/RoonOutPutCallBack;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->unregisterRoonCallBack(Lcom/hiby/music/roon/util/RoonOutPutCallBack;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public unregisterRoonHiByAudioCallback(Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer;->mHiByAudioCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public updataRoonMessage()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->isRoonFouces()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->updataRoonImageAndLengResouce()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public updataSinglePath(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->roonOutputSinglePathUpdata(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public updateSingepath()V
    .locals 4

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/hiby/music/roon/RoonServer;->mLight:I

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Lcom/hiby/music/roon/RoonServer;->getSinglePathMmq(I)Lorg/json/JSONArray;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "signal_path"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 15
    .line 16
    .line 17
    const-string v1, "RoonServer"

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v3, "updateSingepath: "

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v1, v0}, Lcom/hiby/music/roon/RoonServer;->updataSinglePath(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catch_0
    move-exception v0

    .line 56
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    return-void
.end method
