.class Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DefaultReadThread"
.end annotation


# instance fields
.field private final mRecvBuffer:[B

.field private mRunning:Z

.field final synthetic this$0:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->this$0:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->mRunning:Z

    .line 8
    .line 9
    const/16 p1, 0x800

    .line 10
    .line 11
    new-array p1, p1, [B

    .line 12
    .line 13
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->mRecvBuffer:[B

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->mRunning:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->this$0:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->newReceiver()Lcom/auraudio/music/media/api/protocol/core/base/DataReceiver;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/media/api/protocol/core/base/DataReceiver;->resetCache()V

    .line 10
    .line 11
    .line 12
    :cond_0
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/base/ValidData;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/media/api/protocol/core/base/ValidData;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "Start SerialPort Read Thread "

    .line 18
    .line 19
    const-string v3, "SerialWorker"

    .line 20
    .line 21
    invoke-static {v3, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    :goto_0
    iget-boolean v2, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->mRunning:Z

    .line 25
    .line 26
    if-eqz v2, :cond_4

    .line 27
    .line 28
    :try_start_0
    iget-object v2, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->this$0:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;

    .line 29
    .line 30
    iget-object v2, v2, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mInputStream:Ljava/io/InputStream;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/io/InputStream;->available()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-lez v2, :cond_2

    .line 37
    .line 38
    iget-object v2, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->this$0:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;

    .line 39
    .line 40
    iget-object v2, v2, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->mInputStream:Ljava/io/InputStream;

    .line 41
    .line 42
    iget-object v4, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->mRecvBuffer:[B

    .line 43
    .line 44
    invoke-virtual {v2, v4}, Ljava/io/InputStream;->read([B)I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-lez v2, :cond_3

    .line 49
    .line 50
    iget-object v4, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->this$0:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;

    .line 51
    .line 52
    invoke-virtual {v4}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->isLogRecv()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    const/4 v5, 0x0

    .line 57
    if-eqz v4, :cond_1

    .line 58
    .line 59
    new-instance v4, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    const-string v6, "Recv="

    .line 65
    .line 66
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object v6, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->mRecvBuffer:[B

    .line 70
    .line 71
    invoke-static {v6, v5, v2}, Lcom/auraudio/music/media/api/protocol/core/base/Util;->bytes2HexStr([BII)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-static {v3, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :catch_0
    move-exception v2

    .line 87
    goto :goto_3

    .line 88
    :cond_1
    :goto_1
    iget-object v4, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->this$0:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;

    .line 89
    .line 90
    iget-object v6, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->mRecvBuffer:[B

    .line 91
    .line 92
    invoke-virtual {v4, v6, v5, v2}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->onReceiveData([BII)V

    .line 93
    .line 94
    .line 95
    if-eqz v0, :cond_3

    .line 96
    .line 97
    invoke-virtual {v1}, Lcom/auraudio/music/media/api/protocol/core/base/ValidData;->clear()V

    .line 98
    .line 99
    .line 100
    iget-object v4, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->mRecvBuffer:[B

    .line 101
    .line 102
    invoke-interface {v0, v1, v4, v5, v2}, Lcom/auraudio/music/media/api/protocol/core/base/DataReceiver;->onReceive(Lcom/auraudio/music/media/api/protocol/core/base/ValidData;[BII)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1}, Lcom/auraudio/music/media/api/protocol/core/base/ValidData;->size()I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-lez v2, :cond_3

    .line 110
    .line 111
    iget-object v2, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->this$0:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;

    .line 112
    .line 113
    invoke-virtual {v2, v1, v0}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->handleValidData(Lcom/auraudio/music/media/api/protocol/core/base/ValidData;Lcom/auraudio/music/media/api/protocol/core/base/DataReceiver;)V

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_2
    const-wide/16 v4, 0xa

    .line 118
    .line 119
    invoke-static {v4, v5}, Lcom/auraudio/music/media/api/protocol/core/base/MyClock;->sleep(J)V

    .line 120
    .line 121
    .line 122
    :cond_3
    :goto_2
    iget-object v2, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->this$0:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;

    .line 123
    .line 124
    iget-boolean v4, p0, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker$DefaultReadThread;->mRunning:Z

    .line 125
    .line 126
    invoke-virtual {v2, v4}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->notifyRunningReceive(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :goto_3
    const-string v4, "Read data failed"

    .line 131
    .line 132
    invoke-static {v3, v4, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 133
    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_4
    const-string v0, "Read Thread Finished"

    .line 137
    .line 138
    invoke-static {v3, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    return-void
.end method
