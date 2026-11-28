.class public Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;
.super Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;
.source "SourceFile"


# static fields
.field public static final RESULT_SUCCESS:I


# instance fields
.field private result:I

.field private sequence:I

.field private sourceCmd:I


# direct methods
.method public constructor <init>([B[BI)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;-><init>([B[BI)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    aget-byte p3, p2, p1

    .line 6
    .line 7
    and-int/lit16 p3, p3, 0xff

    .line 8
    .line 9
    iput p3, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;->result:I

    .line 10
    .line 11
    const/4 p3, 0x2

    .line 12
    new-array v0, p3, [B

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-static {p2, v1, v0, p1, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, Lcom/hiby/music/sdk/util/ByteUtil;->byteToInt([B)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;->sequence:I

    .line 23
    .line 24
    new-array v0, p3, [B

    .line 25
    .line 26
    const/4 v1, 0x3

    .line 27
    invoke-static {p2, v1, v0, p1, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0}, Lcom/hiby/music/sdk/util/ByteUtil;->byteToInt([B)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    iput p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;->sourceCmd:I

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public getResult()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;->result:I

    .line 2
    .line 3
    return v0
.end method

.method public getSequence()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;->sequence:I

    .line 2
    .line 3
    return v0
.end method

.method public getSourceCmd()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;->sourceCmd:I

    .line 2
    .line 3
    return v0
.end method
