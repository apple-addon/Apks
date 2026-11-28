.class public Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "HlWifiTask"


# instance fields
.field private DEBUG:Z

.field private mContext:Landroid/content/Context;

.field private mExecutorService:Ljava/util/concurrent/ExecutorService;

.field private mHost:Ljava/lang/String;

.field private mInStream:Ljava/io/InputStream;

.field private mOutStream:Ljava/io/OutputStream;

.field private mPort:I

.field private mSocket:Ljava/net/Socket;

.field private mTimeOut:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;II)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->DEBUG:Z

    .line 6
    .line 7
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mContext:Landroid/content/Context;

    .line 8
    .line 9
    iput-object p2, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mHost:Ljava/lang/String;

    .line 10
    .line 11
    iput p3, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mPort:I

    .line 12
    .line 13
    iput p4, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mTimeOut:I

    .line 14
    .line 15
    return-void
.end method

.method private printLog(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->DEBUG:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "HlWifiTask"

    .line 6
    .line 7
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method


# virtual methods
.method public close()Z
    .locals 2

    .line 1
    const-string v0, "Close connecting."

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->printLog(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->DEBUG:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/lang/Exception;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 16
    .line 17
    .line 18
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mInStream:Ljava/io/InputStream;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mInStream:Ljava/io/InputStream;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception v0

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mOutStream:Ljava/io/OutputStream;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mOutStream:Ljava/io/OutputStream;

    .line 39
    .line 40
    :cond_2
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mSocket:Ljava/net/Socket;

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/net/Socket;->close()V

    .line 45
    .line 46
    .line 47
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mSocket:Ljava/net/Socket;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 51
    .line 52
    .line 53
    :cond_3
    :goto_2
    const/4 v0, 0x1

    .line 54
    return v0
.end method

.method public connect()Z
    .locals 5

    .line 1
    const-string v0, "Connect start"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->printLog(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->DEBUG:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/lang/Exception;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :try_start_0
    new-instance v1, Ljava/net/Socket;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/net/Socket;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mSocket:Ljava/net/Socket;

    .line 25
    .line 26
    new-instance v2, Ljava/net/InetSocketAddress;

    .line 27
    .line 28
    iget-object v3, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mHost:Ljava/lang/String;

    .line 29
    .line 30
    iget v4, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mPort:I

    .line 31
    .line 32
    invoke-direct {v2, v3, v4}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 33
    .line 34
    .line 35
    iget v3, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mTimeOut:I

    .line 36
    .line 37
    invoke-virtual {v1, v2, v3}, Ljava/net/Socket;->connect(Ljava/net/SocketAddress;I)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mSocket:Ljava/net/Socket;

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    invoke-virtual {v1, v2}, Ljava/net/Socket;->setKeepAlive(Z)V

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mSocket:Ljava/net/Socket;

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mSocket:Ljava/net/Socket;

    .line 52
    .line 53
    invoke-virtual {v1, v2}, Ljava/net/Socket;->setTcpNoDelay(Z)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mSocket:Ljava/net/Socket;

    .line 57
    .line 58
    const v3, 0xfa000

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v3}, Ljava/net/Socket;->setSendBufferSize(I)V

    .line 62
    .line 63
    .line 64
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mSocket:Ljava/net/Socket;

    .line 65
    .line 66
    invoke-virtual {v1, v3}, Ljava/net/Socket;->setReceiveBufferSize(I)V

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mSocket:Ljava/net/Socket;

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mOutStream:Ljava/io/OutputStream;

    .line 76
    .line 77
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mSocket:Ljava/net/Socket;

    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mInStream:Ljava/io/InputStream;
    :try_end_0
    .catch Ljava/net/SocketTimeoutException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    const/4 v0, 0x1

    .line 86
    goto :goto_3

    .line 87
    :catch_0
    move-exception v1

    .line 88
    goto :goto_0

    .line 89
    :catch_1
    move-exception v1

    .line 90
    goto :goto_1

    .line 91
    :catch_2
    move-exception v1

    .line 92
    goto :goto_2

    .line 93
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 94
    .line 95
    .line 96
    goto :goto_3

    .line 97
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 98
    .line 99
    .line 100
    goto :goto_3

    .line 101
    :goto_2
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 102
    .line 103
    .line 104
    :goto_3
    return v0
.end method

.method public read([BI)I
    .locals 5

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->getInstance()Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->isHeartbeatTimeout()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, -0x4

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const-string p1, "Heart beat disconnect, return HL_EC_NO_LINK. "

    .line 13
    .line 14
    invoke-direct {p0, p1}, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->printLog(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return v1

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :try_start_0
    iget-object v2, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mInStream:Ljava/io/InputStream;

    .line 20
    .line 21
    invoke-virtual {v2, p1, v0, p2}, Ljava/io/InputStream;->read([BII)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    new-instance v3, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v4, "read() len:"

    .line 31
    .line 32
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string p2, ", r:"

    .line 39
    .line 40
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string p2, ", "

    .line 47
    .line 48
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-static {p1}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-direct {p0, p1}, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->printLog(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/net/SocketException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    move v1, v2

    .line 66
    goto :goto_5

    .line 67
    :catch_0
    move-exception p1

    .line 68
    goto :goto_0

    .line 69
    :catch_1
    move-exception p1

    .line 70
    goto :goto_2

    .line 71
    :catch_2
    move-exception p1

    .line 72
    goto :goto_3

    .line 73
    :catch_3
    move-exception p1

    .line 74
    goto :goto_4

    .line 75
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 76
    .line 77
    .line 78
    :goto_1
    const/4 v1, 0x0

    .line 79
    goto :goto_5

    .line 80
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 89
    .line 90
    .line 91
    :goto_5
    return v1
.end method

.method public write([BI)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mOutStream:Ljava/io/OutputStream;

    .line 3
    .line 4
    invoke-virtual {v1, p1, v0, p2}, Ljava/io/OutputStream;->write([BII)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->mOutStream:Ljava/io/OutputStream;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    goto :goto_2

    .line 13
    :catch_0
    move-exception p1

    .line 14
    goto :goto_0

    .line 15
    :catch_1
    move-exception p1

    .line 16
    goto :goto_1

    .line 17
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 18
    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    goto :goto_2

    .line 22
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 23
    .line 24
    .line 25
    const/4 p2, -0x4

    .line 26
    :goto_2
    return p2
.end method
