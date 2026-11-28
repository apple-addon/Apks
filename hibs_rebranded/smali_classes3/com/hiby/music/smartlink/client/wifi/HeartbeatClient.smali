.class public Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;
.super Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;
    }
.end annotation


# static fields
.field private static mInstance:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;


# instance fields
.field private final TAG:Ljava/lang/String;

.field private mHost:Ljava/lang/String;

.field private mTimeOut:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "HeartbeatClient"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const/16 v0, 0x1388

    .line 9
    .line 10
    iput v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->mTimeOut:I

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic access$000(Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->connect()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private connect()Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Ljava/net/Socket;

    .line 3
    .line 4
    invoke-direct {v1}, Ljava/net/Socket;-><init>()V

    .line 5
    .line 6
    .line 7
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSocket:Ljava/net/Socket;

    .line 8
    .line 9
    new-instance v2, Ljava/net/InetSocketAddress;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->mHost:Ljava/lang/String;

    .line 12
    .line 13
    iget v4, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mPort:I

    .line 14
    .line 15
    invoke-direct {v2, v3, v4}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 16
    .line 17
    .line 18
    iget v3, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->mTimeOut:I

    .line 19
    .line 20
    invoke-virtual {v1, v2, v3}, Ljava/net/Socket;->connect(Ljava/net/SocketAddress;I)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSocket:Ljava/net/Socket;

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    invoke-virtual {v1, v2}, Ljava/net/Socket;->setKeepAlive(Z)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSocket:Ljava/net/Socket;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSocket:Ljava/net/Socket;

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/net/Socket;->setTcpNoDelay(Z)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSocket:Ljava/net/Socket;

    .line 40
    .line 41
    const v3, 0xfa000

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v3}, Ljava/net/Socket;->setSendBufferSize(I)V

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSocket:Ljava/net/Socket;

    .line 48
    .line 49
    invoke-virtual {v1, v3}, Ljava/net/Socket;->setReceiveBufferSize(I)V

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSocket:Ljava/net/Socket;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mOutStream:Ljava/io/OutputStream;

    .line 59
    .line 60
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSocket:Ljava/net/Socket;

    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mInStream:Ljava/io/InputStream;
    :try_end_0
    .catch Ljava/net/SocketTimeoutException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    const/4 v0, 0x1

    .line 69
    goto :goto_3

    .line 70
    :catch_0
    move-exception v1

    .line 71
    goto :goto_0

    .line 72
    :catch_1
    move-exception v1

    .line 73
    goto :goto_1

    .line 74
    :catch_2
    move-exception v1

    .line 75
    goto :goto_2

    .line 76
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 77
    .line 78
    .line 79
    goto :goto_3

    .line 80
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 81
    .line 82
    .line 83
    goto :goto_3

    .line 84
    :goto_2
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 85
    .line 86
    .line 87
    :goto_3
    return v0
.end method

.method private getHostByIp(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, ":"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    aget-object v2, v0, v1

    .line 15
    .line 16
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    aget-object p1, v0, v1

    .line 23
    .line 24
    :cond_0
    return-object p1
.end method

.method public static getInstance()Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->mInstance:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->mInstance:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->mInstance:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public closeHeartbeatConnection()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->closeHeartbeatConnection()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public init(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->init(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const-string p1, "HLREQ: HEARTBEAT"

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSendDataBytes:[B

    .line 11
    .line 12
    array-length p1, p1

    .line 13
    iput p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSendDataBytesLength:I

    .line 14
    .line 15
    const-string p1, "HLRSP: TAEBTRAEH"

    .line 16
    .line 17
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mReceiveCompareString:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public openHeartbeatConnection(Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Current:I

    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->getHostByIp(Ljava/lang/String;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->mHost:Ljava/lang/String;

    .line 9
    .line 10
    new-instance p1, Ljava/lang/Thread;

    .line 11
    .line 12
    new-instance v0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$1;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$1;-><init>(Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public startReceiveThread()V
    .locals 1

    .line 1
    new-instance v0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$ReceiveThread;-><init>(Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
