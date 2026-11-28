.class public abstract Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HeartbeatListener;,
        Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HandlerCallback;
    }
.end annotation


# instance fields
.field protected final CONNECTED_SUCCESS:I

.field protected DEBUG:Z

.field protected final HL_WIFI_HB_PACKAGE_LEN:I

.field protected final HL_WIFI_HB_REQUEST:Ljava/lang/String;

.field protected final HL_WIFI_HB_RESPONSE:Ljava/lang/String;

.field protected final REASON_FAILED_CONNECT_FAILED:I

.field protected final REASON_FAILED_RECEIVE_TIMEOUT:I

.field protected final REASON_FAILED_UNDEFINED:I

.field protected final RECEIVE_TIMEOUT:I

.field protected RECEIVE_TIMEOUT_TINE:J

.field protected final STATE_CONNECTED:I

.field protected final STATE_CONNECTING:I

.field protected final STATE_DISCONNECTED:I

.field private final TAG:Ljava/lang/String;

.field protected mContext:Landroid/content/Context;

.field protected mHandler:Landroid/os/Handler;

.field private mHeartbeatListener:Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HeartbeatListener;

.field protected mInStream:Ljava/io/InputStream;

.field protected mOutStream:Ljava/io/OutputStream;

.field protected mPort:I

.field protected mReceiveCompareString:Ljava/lang/String;

.field protected mSendDataBytes:[B

.field protected mSendDataBytesLength:I

.field protected mSocket:Ljava/net/Socket;

.field protected mState_Current:I

.field protected mState_Failed:I


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "HeartbeatService"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->DEBUG:Z

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->STATE_DISCONNECTED:I

    .line 13
    .line 14
    iput v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->STATE_CONNECTING:I

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    iput v2, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->STATE_CONNECTED:I

    .line 18
    .line 19
    const/4 v3, 0x3

    .line 20
    iput v3, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->REASON_FAILED_UNDEFINED:I

    .line 21
    .line 22
    const/4 v4, 0x4

    .line 23
    iput v4, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->REASON_FAILED_CONNECT_FAILED:I

    .line 24
    .line 25
    const/4 v4, 0x5

    .line 26
    iput v4, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->REASON_FAILED_RECEIVE_TIMEOUT:I

    .line 27
    .line 28
    iput v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Current:I

    .line 29
    .line 30
    iput v3, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Failed:I

    .line 31
    .line 32
    const/16 v1, 0xfa2

    .line 33
    .line 34
    iput v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mPort:I

    .line 35
    .line 36
    const-string v1, "HLREQ: HEARTBEAT"

    .line 37
    .line 38
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->HL_WIFI_HB_REQUEST:Ljava/lang/String;

    .line 39
    .line 40
    const-string v1, "HLRSP: TAEBTRAEH"

    .line 41
    .line 42
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->HL_WIFI_HB_RESPONSE:Ljava/lang/String;

    .line 43
    .line 44
    const/16 v1, 0x10

    .line 45
    .line 46
    iput v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->HL_WIFI_HB_PACKAGE_LEN:I

    .line 47
    .line 48
    iput v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->CONNECTED_SUCCESS:I

    .line 49
    .line 50
    iput v2, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->RECEIVE_TIMEOUT:I

    .line 51
    .line 52
    const-wide/16 v0, 0x1388

    .line 53
    .line 54
    iput-wide v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->RECEIVE_TIMEOUT_TINE:J

    .line 55
    .line 56
    return-void
.end method

.method private initHandler()V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Landroid/os/Looper;->prepare()V

    .line 12
    .line 13
    .line 14
    new-instance v0, Landroid/os/Handler;

    .line 15
    .line 16
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HandlerCallback;

    .line 21
    .line 22
    invoke-direct {v2, p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HandlerCallback;-><init>(Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v0, v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mHandler:Landroid/os/Handler;

    .line 29
    .line 30
    invoke-static {}, Landroid/os/Looper;->loop()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance v0, Landroid/os/Handler;

    .line 35
    .line 36
    new-instance v1, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HandlerCallback;

    .line 37
    .line 38
    invoke-direct {v1, p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HandlerCallback;-><init>(Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mHandler:Landroid/os/Handler;

    .line 45
    .line 46
    :goto_0
    return-void
.end method

.method private write([BI)I
    .locals 2

    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mOutStream:Ljava/io/OutputStream;

    invoke-virtual {v1, p1, v0, p2}, Ljava/io/OutputStream;->write([BII)V

    .line 3
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mOutStream:Ljava/io/OutputStream;

    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_1

    .line 4
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    const/4 p2, 0x0

    goto :goto_2

    .line 5
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    const/4 p2, -0x4

    :goto_2
    return p2
.end method


# virtual methods
.method public closeHeartbeatConnection()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->closeTimeoutTimied()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->closeSocket()Z

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mHeartbeatListener:Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HeartbeatListener;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HeartbeatListener;->onDisconnect()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public closeSocket()Z
    .locals 2

    .line 1
    const-string v0, "Close socket."

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->printLog(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Current:I

    .line 8
    .line 9
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mInStream:Ljava/io/InputStream;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mInStream:Ljava/io/InputStream;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mOutStream:Ljava/io/OutputStream;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mOutStream:Ljava/io/OutputStream;

    .line 30
    .line 31
    :cond_1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSocket:Ljava/net/Socket;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/net/Socket;->close()V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSocket:Ljava/net/Socket;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 42
    .line 43
    .line 44
    :cond_2
    :goto_2
    const/4 v0, 0x1

    .line 45
    return v0
.end method

.method public closeTimeoutTimied()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mHandler:Landroid/os/Handler;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public init(Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->initHandler()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public isHeartbeatConnected()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Current:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public isHeartbeatTimeout()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Current:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Failed:I

    .line 6
    .line 7
    const/4 v1, 0x5

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return v0
.end method

.method public notifyTimeout()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public prepare()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Current:I

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    iput v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Failed:I

    .line 6
    .line 7
    return-void
.end method

.method public printLog(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->DEBUG:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "HeartbeatService"

    .line 6
    .line 7
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public read()I
    .locals 5

    .line 1
    const/4 v0, -0x4

    .line 2
    const/16 v1, 0x10

    .line 3
    .line 4
    :try_start_0
    new-array v2, v1, [B

    .line 5
    .line 6
    iget-object v3, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mInStream:Ljava/io/InputStream;

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    invoke-virtual {v3, v2, v4, v1}, Ljava/io/InputStream;->read([BII)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    new-instance v3, Ljava/lang/String;

    .line 14
    .line 15
    invoke-direct {v3, v2}, Ljava/lang/String;-><init>([B)V

    .line 16
    .line 17
    .line 18
    new-instance v2, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v4, "ReceiveThread length:"

    .line 24
    .line 25
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v4, " read "

    .line 32
    .line 33
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {p0, v2}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->printLog(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object v2, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mReceiveCompareString:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    if-nez v2, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move v0, v1

    .line 56
    goto :goto_0

    .line 57
    :catch_0
    move-exception v1

    .line 58
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 59
    .line 60
    .line 61
    :goto_0
    return v0
.end method

.method public setHeartbeatListener(Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HeartbeatListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mHeartbeatListener:Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HeartbeatListener;

    .line 2
    .line 3
    return-void
.end method

.method public abstract startReceiveThread()V
.end method

.method public startTimeoutTimied()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    iget-wide v2, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->RECEIVE_TIMEOUT_TINE:J

    .line 5
    .line 6
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public write()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSendDataBytes:[B

    iget v1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mSendDataBytesLength:I

    invoke-direct {p0, v0, v1}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->write([BI)I

    move-result v0

    return v0
.end method
