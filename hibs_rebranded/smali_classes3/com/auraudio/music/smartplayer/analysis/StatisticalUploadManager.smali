.class public Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;,
        Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;,
        Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ConnectionChangeReceiver;,
        Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestRejectHandler;,
        Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;,
        Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor;,
        Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;,
        Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizEvent;,
        Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$AddDacEventInfo;,
        Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ISynchronizEvent;,
        Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;
    }
.end annotation


# static fields
.field public static final ERR_ADD_AUDIO_ERR:I = -0x3ea

.field public static final ERR_INCREASE_AUDIO_ERR:I = -0x3e9

.field public static final ERR_JSON_ERR:I = -0x3eb

.field public static final ERR_SERVER_ERR:I = -0x3ec

.field private static final EVENT_ADD_DAC_INFO:I = 0x6

.field private static final EVENT_NETWORKCHANGE:I = 0x1

.field private static final EVENT_SYNCHRONIZE_LOOP:I = 0x4

.field private static final EVENT_SYNCHRONIZE_LOOP_END:I = 0x5

.field private static final EVENT_SYNCHRONIZE_LOOP_START:I = 0x3

.field private static final EVENT_UPDATE_AUDIO_COUNT:I = 0x2

.field private static instance:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

.field private static logger:Lorg/apache/log4j/Logger;


# instance fields
.field private mConnectionChangeReceiver:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ConnectionChangeReceiver;

.field private mConnectivityManager:Landroid/net/ConnectivityManager;

.field private mSynchronizeThread:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    return-void
.end method

.method private constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ConnectionChangeReceiver;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ConnectionChangeReceiver;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mConnectionChangeReceiver:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ConnectionChangeReceiver;

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "connectivity"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mConnectivityManager:Landroid/net/ConnectivityManager;

    .line 28
    .line 29
    new-instance v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 30
    .line 31
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mSynchronizeThread:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 37
    .line 38
    .line 39
    new-instance v0, Landroid/content/IntentFilter;

    .line 40
    .line 41
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v1, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mConnectionChangeReceiver:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ConnectionChangeReceiver;

    .line 54
    .line 55
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mSynchronizeThread:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 59
    .line 60
    monitor-enter v0

    .line 61
    :catch_0
    :goto_0
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mSynchronizeThread:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 62
    .line 63
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->access$000(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;)Z

    .line 64
    .line 65
    .line 66
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    if-nez v1, :cond_0

    .line 68
    .line 69
    :try_start_1
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mSynchronizeThread:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :catchall_0
    move-exception v1

    .line 76
    goto :goto_1

    .line 77
    :cond_0
    :try_start_2
    monitor-exit v0

    .line 78
    return-void

    .line 79
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 80
    throw v1
.end method

.method public static synthetic access$200()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)Landroid/net/ConnectivityManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mConnectivityManager:Landroid/net/ConnectivityManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mSynchronizeThread:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->saveToDb(Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->sendDacInfo(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->increaseAudioCount(Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->instance:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const-class v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 12
    .line 13
    monitor-enter v0

    .line 14
    :try_start_0
    new-instance v1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 15
    .line 16
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;-><init>()V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->instance:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 20
    .line 21
    monitor-exit v0

    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_0
    :goto_0
    sget-object v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->instance:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 27
    .line 28
    return-object v0
.end method

.method private increaseAudioCount(Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mSynchronizeThread:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->access$100(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;)Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mSynchronizeThread:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->access$100(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;)Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;->increaseAudioCount(Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method private saveToDb(Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mSynchronizeThread:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->access$100(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;)Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mSynchronizeThread:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->access$100(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;)Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;->saveRecord(Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method private declared-synchronized sendDacInfo(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getEmail()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_4

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getToken()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_4

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getmHibyUserBaseInfo()Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    .line 25
    .line 26
    .line 27
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    monitor-exit p0

    .line 31
    return-void

    .line 32
    :cond_0
    :try_start_1
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getAudioDeviceList()Ljava/util/Set;

    .line 33
    .line 34
    .line 35
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    if-nez v1, :cond_1

    .line 37
    .line 38
    monitor-exit p0

    .line 39
    return-void

    .line 40
    :cond_1
    :try_start_2
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    const/4 v4, 0x1

    .line 49
    if-eqz v3, :cond_3

    .line 50
    .line 51
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;

    .line 56
    .line 57
    iget-object v5, v3, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;->type:Ljava/lang/Integer;

    .line 58
    .line 59
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-ne v5, v4, :cond_2

    .line 64
    .line 65
    check-cast v3, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoDAC;

    .line 66
    .line 67
    iget-object v4, v3, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoDAC;->pid:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-eqz v4, :cond_2

    .line 74
    .line 75
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoDAC;->vid:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 81
    if-eqz v3, :cond_2

    .line 82
    .line 83
    monitor-exit p0

    .line 84
    return-void

    .line 85
    :catchall_0
    move-exception p1

    .line 86
    goto/16 :goto_1

    .line 87
    .line 88
    :cond_3
    :try_start_3
    new-instance v2, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoDAC;

    .line 89
    .line 90
    invoke-direct {v2}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoDAC;-><init>()V

    .line 91
    .line 92
    .line 93
    iput-object p1, v2, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoDAC;->pid:Ljava/lang/String;

    .line 94
    .line 95
    iput-object p2, v2, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoDAC;->vid:Ljava/lang/String;

    .line 96
    .line 97
    iput-object p4, v2, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoDAC;->productName:Ljava/lang/String;

    .line 98
    .line 99
    new-instance p1, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string p2, ""

    .line 108
    .line 109
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    iput-object p1, v2, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoDAC;->bcdUsb:Ljava/lang/String;

    .line 117
    .line 118
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    new-instance p1, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    const-string p2, "http://www.hibymusic.com:8444/hiby2server/updatebaseinfo/p/"

    .line 127
    .line 128
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getEmail()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    const-string p2, "/"

    .line 139
    .line 140
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getToken()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    sget-object p2, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->logger:Lorg/apache/log4j/Logger;

    .line 151
    .line 152
    new-instance p3, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 155
    .line 156
    .line 157
    const-string p4, "sendUsbInfo uriBuilder="

    .line 158
    .line 159
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p4

    .line 166
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p3

    .line 173
    invoke-virtual {p2, p3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    new-instance p2, Lcom/auraudio/music/smartplayer/utils/UpdateUserBaseInfoRequest;

    .line 177
    .line 178
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    new-instance p3, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$1;

    .line 183
    .line 184
    invoke-direct {p3, p0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$1;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)V

    .line 185
    .line 186
    .line 187
    new-instance p4, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$2;

    .line 188
    .line 189
    invoke-direct {p4, p0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$2;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)V

    .line 190
    .line 191
    .line 192
    invoke-direct {p2, v4, p1, p3, p4}, Lcom/auraudio/music/smartplayer/utils/UpdateUserBaseInfoRequest;-><init>(ILjava/lang/String;LG2/o$b;LG2/o$a;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p2, v1}, Lcom/auraudio/music/smartplayer/utils/UpdateUserBaseInfoRequest;->updateAudioDeviceList(Ljava/util/Set;)V

    .line 196
    .line 197
    .line 198
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getRequestQueue()LG2/n;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-virtual {p1, p2}, LG2/n;->a(LG2/m;)LG2/m;

    .line 207
    .line 208
    .line 209
    goto :goto_0

    .line 210
    :cond_4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->sendDacStatistical(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 211
    .line 212
    .line 213
    :goto_0
    monitor-exit p0

    .line 214
    return-void

    .line 215
    :goto_1
    monitor-exit p0

    .line 216
    throw p1
.end method

.method private sendDacStatistical(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 6

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/model/DeviceInfo_DAC;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p3, ""

    .line 12
    .line 13
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-direct {v0, p1, p2, p4, p3}, Lcom/auraudio/music/smartplayer/userlogin/model/DeviceInfo_DAC;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance p1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string p2, "http://www.hibymusic.com:8444/hiby2server/statistical/p/1"

    .line 29
    .line 30
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    sget-object p2, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->logger:Lorg/apache/log4j/Logger;

    .line 34
    .line 35
    new-instance p3, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string p4, "sendDacStatistical uriBuilder="

    .line 41
    .line 42
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p4

    .line 49
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    invoke-virtual {p2, p3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    const/4 p2, 0x1

    .line 60
    new-array p2, p2, [Lcom/auraudio/music/smartplayer/userlogin/model/DeviceInfo_DAC;

    .line 61
    .line 62
    const/4 p3, 0x0

    .line 63
    aput-object v0, p2, p3

    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getObjectMapper()Lcom/google/gson/Gson;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    invoke-virtual {p3, p2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    sget-object p3, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->logger:Lorg/apache/log4j/Logger;

    .line 78
    .line 79
    new-instance p4, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string v0, "infostr="

    .line 85
    .line 86
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p4

    .line 96
    invoke-virtual {p3, p4}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    new-instance v5, Ljava/util/HashMap;

    .line 100
    .line 101
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 102
    .line 103
    .line 104
    const-string p3, "dac_info"

    .line 105
    .line 106
    invoke-interface {v5, p3, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    const-string p2, "deviceid"

    .line 110
    .line 111
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUitls;->getDeviceId()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p3

    .line 115
    invoke-interface {v5, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    new-instance p2, Lcom/hiby/music/sdk/util/MultipartEntityRequest;

    .line 119
    .line 120
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    new-instance v3, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$3;

    .line 125
    .line 126
    invoke-direct {v3, p0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$3;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)V

    .line 127
    .line 128
    .line 129
    new-instance v4, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$4;

    .line 130
    .line 131
    invoke-direct {v4, p0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$4;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)V

    .line 132
    .line 133
    .line 134
    const/4 v1, 0x1

    .line 135
    move-object v0, p2

    .line 136
    invoke-direct/range {v0 .. v5}, Lcom/hiby/music/sdk/util/MultipartEntityRequest;-><init>(ILjava/lang/String;LG2/o$b;LG2/o$a;Ljava/util/Map;)V

    .line 137
    .line 138
    .line 139
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getRequestQueue()LG2/n;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p1, p2}, LG2/n;->a(LG2/m;)LG2/m;

    .line 148
    .line 149
    .line 150
    return-void
.end method


# virtual methods
.method public addDacInfo(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mSynchronizeThread:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->requestAddDacInfo(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public quit()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mConnectionChangeReceiver:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ConnectionChangeReceiver;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mSynchronizeThread:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    sput-object v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->instance:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 17
    .line 18
    return-void
.end method

.method public updateAudioCount(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->mSynchronizeThread:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->requestUpdateAudioCount(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
