.class public Lcom/hiby/music/smartlink/server/HeartbeatServer;
.super Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/smartlink/server/HeartbeatServer$ReceiveThread;
    }
.end annotation


# static fields
.field private static mInstance:Lcom/hiby/music/smartlink/server/HeartbeatServer;


# instance fields
.field private mServerSocket:Ljava/net/ServerSocket;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private accept()Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 3
    .line 4
    const-string v2, "tag-n debug 1-21 accpet "

    .line 5
    .line 6
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    new-instance v2, Ljava/net/ServerSocket;

    .line 10
    .line 11
    iget v3, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mPort:I

    .line 12
    .line 13
    invoke-direct {v2, v3}, Ljava/net/ServerSocket;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iput-object v2, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer;->mServerSocket:Ljava/net/ServerSocket;

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/net/ServerSocket;->accept()Ljava/net/Socket;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iput-object v2, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSocket:Ljava/net/Socket;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iput-object v2, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mInStream:Ljava/io/InputStream;

    .line 29
    .line 30
    iget-object v2, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSocket:Ljava/net/Socket;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iput-object v2, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mOutStream:Ljava/io/OutputStream;

    .line 37
    .line 38
    const-string v2, "tag-n debug 1-21 accpet success "

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/net/SocketTimeoutException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    goto :goto_3

    .line 45
    :catch_0
    move-exception v1

    .line 46
    goto :goto_0

    .line 47
    :catch_1
    move-exception v1

    .line 48
    goto :goto_1

    .line 49
    :catch_2
    move-exception v1

    .line 50
    goto :goto_2

    .line 51
    :goto_0
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    goto :goto_3

    .line 55
    :goto_1
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    goto :goto_3

    .line 59
    :goto_2
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    :goto_3
    return v0
.end method

.method public static synthetic access$002(Lcom/hiby/music/smartlink/server/HeartbeatServer;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Current:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$100(Lcom/hiby/music/smartlink/server/HeartbeatServer;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->accept()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$1000(Lcom/hiby/music/smartlink/server/HeartbeatServer;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->startTimeoutTimied()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/hiby/music/smartlink/server/HeartbeatServer;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->notifyTimeout()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/hiby/music/smartlink/server/HeartbeatServer;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Current:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$202(Lcom/hiby/music/smartlink/server/HeartbeatServer;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Current:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$300(Lcom/hiby/music/smartlink/server/HeartbeatServer;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$402(Lcom/hiby/music/smartlink/server/HeartbeatServer;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Current:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$500(Lcom/hiby/music/smartlink/server/HeartbeatServer;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Current:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$600(Lcom/hiby/music/smartlink/server/HeartbeatServer;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->read()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$700(Lcom/hiby/music/smartlink/server/HeartbeatServer;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->closeTimeoutTimied()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/hiby/music/smartlink/server/HeartbeatServer;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->notifyTimeout()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/hiby/music/smartlink/server/HeartbeatServer;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->write()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static getInstance()Lcom/hiby/music/smartlink/server/HeartbeatServer;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/server/HeartbeatServer;->mInstance:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/hiby/music/smartlink/server/HeartbeatServer;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/hiby/music/smartlink/server/HeartbeatServer;->mInstance:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/hiby/music/smartlink/server/HeartbeatServer;->mInstance:Lcom/hiby/music/smartlink/server/HeartbeatServer;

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
    const-string p1, "HLRSP: TAEBTRAEH"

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
    const-string p1, "HLREQ: HEARTBEAT"

    .line 16
    .line 17
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mReceiveCompareString:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public openHeartbeatListener()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/hiby/music/smartlink/server/HeartbeatServer$1;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/hiby/music/smartlink/server/HeartbeatServer$1;-><init>(Lcom/hiby/music/smartlink/server/HeartbeatServer;)V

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

.method public startReceiveThread()V
    .locals 1

    .line 1
    new-instance v0, Lcom/hiby/music/smartlink/server/HeartbeatServer$ReceiveThread;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/hiby/music/smartlink/server/HeartbeatServer$ReceiveThread;-><init>(Lcom/hiby/music/smartlink/server/HeartbeatServer;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
