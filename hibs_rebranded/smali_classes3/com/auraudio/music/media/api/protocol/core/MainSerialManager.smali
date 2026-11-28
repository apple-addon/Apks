.class public Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$SerialOpenCallBack;,
        Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$ReceiveCallBack;
    }
.end annotation


# instance fields
.field private clientId:I

.field private countDownLatch:Ljava/util/concurrent/CountDownLatch;

.field private final mDispatchThread:Landroid/os/HandlerThread;

.field private final mSerialWorker:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;

.field private receiveCallback:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;

.field private final sendCommandQueue:Ljava/util/concurrent/BlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/BlockingQueue<",
            "Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(I)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/ArrayBlockingQueue;

    .line 5
    .line 6
    const/16 v1, 0x64

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->sendCommandQueue:Ljava/util/concurrent/BlockingQueue;

    .line 12
    .line 13
    iput p1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->clientId:I

    .line 14
    .line 15
    new-instance p1, Landroid/os/HandlerThread;

    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "serial-dispatch-thread_"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-direct {p1, v0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->mDispatchThread:Landroid/os/HandlerThread;

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 44
    .line 45
    .line 46
    new-instance p1, Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;

    .line 47
    .line 48
    invoke-direct {p1}, Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->mSerialWorker:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;

    .line 52
    .line 53
    const-wide/16 v0, 0x3e8

    .line 54
    .line 55
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->setTimeout(J)V

    .line 56
    .line 57
    .line 58
    const/4 v0, 0x0

    .line 59
    invoke-virtual {p1, v0, v0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->enableLog(ZZ)V

    .line 60
    .line 61
    .line 62
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/f;

    .line 63
    .line 64
    invoke-direct {v0, p0}, Lcom/auraudio/music/media/api/protocol/core/f;-><init>(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;->setReceiveCallback(Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->lambda$startHandleSendCommandQueue$0()V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;)Ljava/util/concurrent/CountDownLatch;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->countDownLatch:Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->lambda$new$1(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V

    return-void
.end method

.method private synthetic lambda$new$1(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->receiveCallback:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;->onReceive(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private synthetic lambda$startHandleSendCommandQueue$0()V
    .locals 6

    .line 1
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->isConnected()Z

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
    :try_start_0
    const-string v0, "###\u5f00\u59cb\u5904\u7406\u5f85\u53d1\u547d\u4ee4..."

    .line 9
    .line 10
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->sendCommandQueue:Ljava/util/concurrent/BlockingQueue;

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/concurrent/BlockingQueue;->take()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    const-wide/16 v0, 0x1f4

    .line 24
    .line 25
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception v0

    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->countDownLatch:Ljava/util/concurrent/CountDownLatch;

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->getCount()J

    .line 37
    .line 38
    .line 39
    move-result-wide v1

    .line 40
    const-wide/16 v3, 0x0

    .line 41
    .line 42
    cmp-long v5, v1, v3

    .line 43
    .line 44
    if-nez v5, :cond_3

    .line 45
    .line 46
    :cond_2
    new-instance v1, Ljava/util/concurrent/CountDownLatch;

    .line 47
    .line 48
    const/4 v2, 0x1

    .line 49
    invoke-direct {v1, v2}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 50
    .line 51
    .line 52
    iput-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->countDownLatch:Ljava/util/concurrent/CountDownLatch;

    .line 53
    .line 54
    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 55
    .line 56
    .line 57
    move-result-wide v1

    .line 58
    new-instance v3, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v4, "###\u547d\u4ee4\u5f00\u59cb\u6267\u884c...cmd->"

    .line 64
    .line 65
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->getSend()Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v4}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->toBytes()[B

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-static {v4}, Lcom/hiby/music/sdk/util/ByteUtil;->bytes2HexStr([B)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-static {v3}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->getReceivedClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    if-nez v3, :cond_4

    .line 95
    .line 96
    iget-object v3, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->mSerialWorker:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;

    .line 97
    .line 98
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->getSend()Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    invoke-virtual {v4}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->toBytes()[B

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    new-instance v5, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$1;

    .line 107
    .line 108
    invoke-direct {v5, p0, v0}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$1;-><init>(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3, v4, v5}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->sendBytes([BLcom/auraudio/music/media/api/protocol/core/base/Callback;)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_4
    iget-object v3, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->mSerialWorker:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;

    .line 116
    .line 117
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->getSend()Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->getReceivedClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    invoke-virtual {v3, v4, v5}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->rxSend(Lcom/auraudio/music/media/api/protocol/core/base/SendData;Ljava/lang/Class;)Lja/B;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    invoke-virtual {v3, v4}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    invoke-virtual {v3, v4}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    const-wide/16 v4, 0x1

    .line 146
    .line 147
    invoke-virtual {v3, v4, v5}, Lja/B;->retry(J)Lja/B;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    new-instance v4, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$2;

    .line 152
    .line 153
    invoke-direct {v4, p0, v0}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$2;-><init>(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v3, v4}, Lja/B;->subscribe(Lja/I;)V

    .line 157
    .line 158
    .line 159
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->countDownLatch:Ljava/util/concurrent/CountDownLatch;

    .line 160
    .line 161
    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 162
    .line 163
    const-wide/16 v4, 0x5

    .line 164
    .line 165
    invoke-virtual {v0, v4, v5, v3}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 166
    .line 167
    .line 168
    new-instance v0, Ljava/lang/StringBuilder;

    .line 169
    .line 170
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 171
    .line 172
    .line 173
    const-string v3, "###\u547d\u4ee4\u6267\u884c\u5b8c\u6210###\u8017\u65f6->ms:"

    .line 174
    .line 175
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 179
    .line 180
    .line 181
    move-result-wide v3

    .line 182
    sub-long/2addr v3, v1

    .line 183
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 191
    .line 192
    .line 193
    goto :goto_3

    .line 194
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 195
    .line 196
    .line 197
    :goto_3
    const-wide/16 v0, 0x32

    .line 198
    .line 199
    :try_start_1
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    .line 200
    .line 201
    .line 202
    goto/16 :goto_0

    .line 203
    .line 204
    :catch_1
    move-exception v0

    .line 205
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 206
    .line 207
    .line 208
    goto/16 :goto_0
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->mSerialWorker:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getReceiveCallback()Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->receiveCallback:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSerialWorker()Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->mSerialWorker:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;

    .line 2
    .line 3
    return-object v0
.end method

.method public isConnected()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/protocol/core/BtServer;->getInstance()Lcom/auraudio/music/media/api/protocol/core/BtServer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->clientId:I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/media/api/protocol/core/BtServer;->isBtClientConnected(I)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public process(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$SerialOpenCallBack;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/protocol/core/BtServer;->getInstance()Lcom/auraudio/music/media/api/protocol/core/BtServer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->clientId:I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/media/api/protocol/core/BtServer;->getSocket(I)Landroid/bluetooth/BluetoothSocket;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/lang/RuntimeException;

    .line 14
    .line 15
    const-string v1, "###\u83b7\u53d6socket\u5931\u8d25###"

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1, v0}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$SerialOpenCallBack;->onFailure(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->getInputStream()Ljava/io/InputStream;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->getOutputStream()Ljava/io/OutputStream;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v2, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->mSerialWorker:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;

    .line 33
    .line 34
    new-instance v3, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$3;

    .line 35
    .line 36
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$3;-><init>(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$SerialOpenCallBack;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v1, v0, v3}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->doProcess(Ljava/io/InputStream;Ljava/io/OutputStream;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public declared-synchronized release()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->mSerialWorker:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->release()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->mDispatchThread:Landroid/os/HandlerThread;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quitSafely()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    monitor-exit p0

    .line 16
    throw v0
.end method

.method public sendData(III[BLcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;Ljava/lang/Class;Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendData;

    .line 2
    .line 3
    invoke-direct {v0, p4, p1, p5}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendData;-><init>([BILcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p2}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->setSequence(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p3}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->setTotalSequence(I)V

    .line 10
    .line 11
    .line 12
    new-instance p1, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;

    .line 13
    .line 14
    invoke-direct {p1, v0, p7}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;-><init>(Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, p6}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->setReceivedClass(Ljava/lang/Class;)V

    .line 18
    .line 19
    .line 20
    const-string p2, "###sendData###"

    .line 21
    .line 22
    invoke-virtual {p1, p2}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;->setName(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->sendCommandQueue:Ljava/util/concurrent/BlockingQueue;

    .line 26
    .line 27
    invoke-interface {p2, p1}, Ljava/util/concurrent/BlockingQueue;->offer(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    new-instance p1, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string p2, "###sendData : "

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->toBytes()[B

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-static {p2}, Lcom/hiby/music/sdk/util/ByteUtil;->bytes2HexStr([B)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public sendXX([B)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->mSerialWorker:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->sendBytes([BLcom/auraudio/music/media/api/protocol/core/base/Callback;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setReceiveCallback(Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->receiveCallback:Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;

    .line 2
    .line 3
    return-void
.end method

.method public startHandleSendCommandQueue()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/g;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/media/api/protocol/core/g;-><init>(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;)V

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
