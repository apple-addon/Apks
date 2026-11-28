.class public abstract Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/api/protocol/core/command/send/SendCommand;


# instance fields
.field private cmd:I

.field private mBytes:[B

.field private mSendTime:J

.field protected sequence:I

.field protected totalSequence:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->sequence:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->totalSequence:I

    .line 8
    .line 9
    iput p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->cmd:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getCmd()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->cmd:I

    .line 2
    .line 3
    return v0
.end method

.method public abstract getCommandDataN()[B
.end method

.method public getSendTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->mSendTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public setSequence(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->sequence:I

    .line 2
    .line 3
    return-void
.end method

.method public setTotalSequence(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->totalSequence:I

    .line 2
    .line 3
    return-void
.end method

.method public declared-synchronized toBytes()[B
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->mBytes:[B

    .line 3
    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->getCommandDataN()[B

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-array v0, v1, [B

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    sget v2, Lcom/auraudio/music/media/api/protocol/core/Protocol;->MIN_PACK_LEN:I

    .line 19
    .line 20
    array-length v3, v0

    .line 21
    add-int/2addr v2, v3

    .line 22
    new-array v3, v2, [B

    .line 23
    .line 24
    invoke-static {v3}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 29
    .line 30
    .line 31
    sget-object v5, Lcom/auraudio/music/media/api/protocol/core/Protocol;->FRAME_HEAD:[B

    .line 32
    .line 33
    invoke-virtual {v4, v5}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 34
    .line 35
    .line 36
    sget-object v5, Lcom/auraudio/music/media/api/protocol/core/Protocol;->VERSION:[B

    .line 37
    .line 38
    invoke-virtual {v4, v5}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 39
    .line 40
    .line 41
    iget v5, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->cmd:I

    .line 42
    .line 43
    const/4 v6, 0x2

    .line 44
    invoke-static {v5, v6}, Lcom/hiby/music/sdk/util/ByteUtil;->int2Bytes(II)[B

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v4, v5}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 49
    .line 50
    .line 51
    array-length v5, v0

    .line 52
    invoke-static {v5, v6}, Lcom/hiby/music/sdk/util/ByteUtil;->int2Bytes(II)[B

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    invoke-virtual {v4, v5}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 57
    .line 58
    .line 59
    iget v5, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->sequence:I

    .line 60
    .line 61
    invoke-static {v5, v6}, Lcom/hiby/music/sdk/util/ByteUtil;->int2Bytes(II)[B

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-virtual {v4, v5}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 66
    .line 67
    .line 68
    iget v5, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->totalSequence:I

    .line 69
    .line 70
    invoke-static {v5, v6}, Lcom/hiby/music/sdk/util/ByteUtil;->int2Bytes(II)[B

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v4, v5}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v4, v0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 78
    .line 79
    .line 80
    add-int/lit8 v2, v2, -0x3

    .line 81
    .line 82
    invoke-static {v3, v1, v2}, Lcom/hiby/music/sdk/util/ByteUtil;->checkSum([BII)B

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    invoke-virtual {v4, v0}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 87
    .line 88
    .line 89
    sget-object v0, Lcom/auraudio/music/media/api/protocol/core/Protocol;->FRAME_TAIL:[B

    .line 90
    .line 91
    invoke-virtual {v4, v0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 92
    .line 93
    .line 94
    iput-object v3, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->mBytes:[B

    .line 95
    .line 96
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->mBytes:[B
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    .line 98
    monitor-exit p0

    .line 99
    return-object v0

    .line 100
    :goto_1
    monitor-exit p0

    .line 101
    throw v0
.end method

.method public updateSendTime()V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/send/SendBase;->mSendTime:J

    .line 6
    .line 7
    return-void
.end method
