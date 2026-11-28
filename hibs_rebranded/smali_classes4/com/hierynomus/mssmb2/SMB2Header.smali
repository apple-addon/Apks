.class public Lcom/hierynomus/mssmb2/SMB2Header;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hierynomus/smb/SMBHeader;


# static fields
.field public static final EMPTY_SIGNATURE:[B

.field public static final SIGNATURE_OFFSET:I = 0x30

.field public static final SIGNATURE_SIZE:I = 0x10

.field public static final STRUCTURE_SIZE:I = 0x40


# instance fields
.field private asyncId:J

.field private creditCharge:I

.field private creditRequest:I

.field private creditResponse:I

.field private dialect:Lcom/hierynomus/mssmb2/SMB2Dialect;

.field private flags:J

.field private headerStartPosition:I

.field private message:Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;

.field private messageId:J

.field private nextCommandOffset:I

.field private sessionId:J

.field private signature:[B

.field private statusCode:J

.field private treeId:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/hierynomus/mssmb2/SMB2Header;->EMPTY_SIGNATURE:[B

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 1
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->creditCharge:I

    .line 6
    .line 7
    return-void
.end method

.method private writeChannelSequenceReserved(Lcom/hierynomus/smb/SMBBuffer;)V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    iget-object v1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->dialect:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 3
    .line 4
    invoke-virtual {v1}, Lcom/hierynomus/mssmb2/SMB2Dialect;->isSmb3x()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBBuffer;->putReserved4()Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-array v1, v0, [B

    .line 15
    .line 16
    fill-array-data v1, :array_0

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lcom/hierynomus/smb/SMBBuffer;->putReserved(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 23
    .line 24
    .line 25
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 26
    .line 27
    const-string v0, "SMB 3.x not yet implemented"

    .line 28
    .line 29
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :array_0
    .array-data 1
        0x0t
        0x0t
    .end array-data
.end method

.method private writeCreditCharge(Lcom/hierynomus/smb/SMBBuffer;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/hierynomus/mssmb2/SMB2Header$1;->$SwitchMap$com$hierynomus$mssmb2$SMB2Dialect:[I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->dialect:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    const/4 v2, 0x2

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    if-eq v0, v2, :cond_0

    .line 16
    .line 17
    iget v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->creditCharge:I

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt16(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p1, v2}, Lcom/hierynomus/smb/SMBBuffer;->putReserved(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method private writeCreditRequest(Lcom/hierynomus/smb/SMBBuffer;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->creditRequest:I

    .line 2
    .line 3
    iget v1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->creditCharge:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt16(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public getAsyncId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->asyncId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getCreditCharge()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->creditCharge:I

    .line 2
    .line 3
    return v0
.end method

.method public getCreditResponse()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->creditResponse:I

    .line 2
    .line 3
    return v0
.end method

.method public getFlags()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->flags:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getHeaderStartPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->headerStartPosition:I

    .line 2
    .line 3
    return v0
.end method

.method public getMessage()Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->message:Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMessageId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->messageId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getNextCommandOffset()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->nextCommandOffset:I

    .line 2
    .line 3
    return v0
.end method

.method public getSessionId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->sessionId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSignature()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->signature:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getStatusCode()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->statusCode:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTreeId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->treeId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public isFlagSet(Lcom/hierynomus/mssmb2/SMB2MessageFlag;)Z
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->flags:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->isSet(JLcom/hierynomus/protocol/commons/EnumWithValue;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public readFrom(Lcom/hierynomus/protocol/commons/buffer/Buffer;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hierynomus/protocol/commons/buffer/Buffer<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->rpos()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->headerStartPosition:I

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readRawBytes(I)[B

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-array v2, v0, [B

    .line 13
    .line 14
    fill-array-data v2, :array_0

    .line 15
    .line 16
    .line 17
    const-string v3, "Could not find SMB2 Packet header"

    .line 18
    .line 19
    invoke-static {v1, v2, v3}, Lcom/hierynomus/smbj/common/Check;->ensureEquals([B[BLjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    invoke-virtual {p1, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->skip(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt16()I

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32()J

    .line 30
    .line 31
    .line 32
    move-result-wide v1

    .line 33
    iput-wide v1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->statusCode:J

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt16()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-static {v1}, Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;->lookup(I)Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object v1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->message:Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt16()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    iput v1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->creditResponse:I

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32()J

    .line 52
    .line 53
    .line 54
    move-result-wide v1

    .line 55
    iput-wide v1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->flags:J

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32AsInt()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    iput v1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->nextCommandOffset:I

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readLong()J

    .line 64
    .line 65
    .line 66
    move-result-wide v1

    .line 67
    iput-wide v1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->messageId:J

    .line 68
    .line 69
    iget-wide v1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->flags:J

    .line 70
    .line 71
    sget-object v3, Lcom/hierynomus/mssmb2/SMB2MessageFlag;->SMB2_FLAGS_ASYNC_COMMAND:Lcom/hierynomus/mssmb2/SMB2MessageFlag;

    .line 72
    .line 73
    invoke-static {v1, v2, v3}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->isSet(JLcom/hierynomus/protocol/commons/EnumWithValue;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_0

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readLong()J

    .line 80
    .line 81
    .line 82
    move-result-wide v0

    .line 83
    iput-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->asyncId:J

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_0
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->skip(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32()J

    .line 90
    .line 91
    .line 92
    move-result-wide v0

    .line 93
    iput-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->treeId:J

    .line 94
    .line 95
    :goto_0
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readLong()J

    .line 96
    .line 97
    .line 98
    move-result-wide v0

    .line 99
    iput-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->sessionId:J

    .line 100
    .line 101
    const/16 v0, 0x10

    .line 102
    .line 103
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readRawBytes(I)[B

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iput-object p1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->signature:[B

    .line 108
    .line 109
    return-void

    .line 110
    nop

    .line 111
    :array_0
    .array-data 1
        -0x2t
        0x53t
        0x4dt
        0x42t
    .end array-data
.end method

.method public setAsyncId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->asyncId:J

    .line 2
    .line 3
    return-void
.end method

.method public setCreditCharge(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->creditCharge:I

    .line 2
    .line 3
    return-void
.end method

.method public setCreditRequest(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->creditRequest:I

    .line 2
    .line 3
    return-void
.end method

.method public setDialect(Lcom/hierynomus/mssmb2/SMB2Dialect;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->dialect:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 2
    .line 3
    return-void
.end method

.method public setFlag(Lcom/hierynomus/mssmb2/SMB2MessageFlag;)V
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->flags:J

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/SMB2MessageFlag;->getValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    or-long/2addr v0, v2

    .line 8
    iput-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->flags:J

    .line 9
    .line 10
    return-void
.end method

.method public setFlags(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->flags:J

    .line 2
    .line 3
    return-void
.end method

.method public setMessageId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->messageId:J

    .line 2
    .line 3
    return-void
.end method

.method public setMessageType(Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->message:Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;

    .line 2
    .line 3
    return-void
.end method

.method public setNextCommandOffset(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->nextCommandOffset:I

    .line 2
    .line 3
    return-void
.end method

.method public setSessionId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->sessionId:J

    .line 2
    .line 3
    return-void
.end method

.method public setStatusCode(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->statusCode:J

    .line 2
    .line 3
    return-void
.end method

.method public setTreeId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->treeId:J

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->dialect:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 2
    .line 3
    iget v1, p0, Lcom/hierynomus/mssmb2/SMB2Header;->creditCharge:I

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v2, p0, Lcom/hierynomus/mssmb2/SMB2Header;->creditRequest:I

    .line 10
    .line 11
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget v3, p0, Lcom/hierynomus/mssmb2/SMB2Header;->creditResponse:I

    .line 16
    .line 17
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget-object v4, p0, Lcom/hierynomus/mssmb2/SMB2Header;->message:Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;

    .line 22
    .line 23
    iget-wide v5, p0, Lcom/hierynomus/mssmb2/SMB2Header;->messageId:J

    .line 24
    .line 25
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    iget-wide v6, p0, Lcom/hierynomus/mssmb2/SMB2Header;->asyncId:J

    .line 30
    .line 31
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    iget-wide v7, p0, Lcom/hierynomus/mssmb2/SMB2Header;->sessionId:J

    .line 36
    .line 37
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    iget-wide v8, p0, Lcom/hierynomus/mssmb2/SMB2Header;->treeId:J

    .line 42
    .line 43
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    iget-wide v9, p0, Lcom/hierynomus/mssmb2/SMB2Header;->statusCode:J

    .line 48
    .line 49
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    iget-wide v10, p0, Lcom/hierynomus/mssmb2/SMB2Header;->flags:J

    .line 54
    .line 55
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 56
    .line 57
    .line 58
    move-result-object v10

    .line 59
    iget v11, p0, Lcom/hierynomus/mssmb2/SMB2Header;->nextCommandOffset:I

    .line 60
    .line 61
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object v11

    .line 65
    const/16 v12, 0xc

    .line 66
    .line 67
    new-array v12, v12, [Ljava/lang/Object;

    .line 68
    .line 69
    const/4 v13, 0x0

    .line 70
    aput-object v0, v12, v13

    .line 71
    .line 72
    const/4 v0, 0x1

    .line 73
    aput-object v1, v12, v0

    .line 74
    .line 75
    const/4 v0, 0x2

    .line 76
    aput-object v2, v12, v0

    .line 77
    .line 78
    const/4 v0, 0x3

    .line 79
    aput-object v3, v12, v0

    .line 80
    .line 81
    const/4 v0, 0x4

    .line 82
    aput-object v4, v12, v0

    .line 83
    .line 84
    const/4 v0, 0x5

    .line 85
    aput-object v5, v12, v0

    .line 86
    .line 87
    const/4 v0, 0x6

    .line 88
    aput-object v6, v12, v0

    .line 89
    .line 90
    const/4 v0, 0x7

    .line 91
    aput-object v7, v12, v0

    .line 92
    .line 93
    const/16 v0, 0x8

    .line 94
    .line 95
    aput-object v8, v12, v0

    .line 96
    .line 97
    const/16 v0, 0x9

    .line 98
    .line 99
    aput-object v9, v12, v0

    .line 100
    .line 101
    const/16 v0, 0xa

    .line 102
    .line 103
    aput-object v10, v12, v0

    .line 104
    .line 105
    const/16 v0, 0xb

    .line 106
    .line 107
    aput-object v11, v12, v0

    .line 108
    .line 109
    const-string v0, "dialect=%s, creditCharge=%s, creditRequest=%s, creditResponse=%s, message=%s, messageId=%s, asyncId=%s, sessionId=%s, treeId=%s, status=0x%08x, flags=%s, nextCommandOffset=%s"

    .line 110
    .line 111
    invoke-static {v0, v12}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    return-object v0
.end method

.method public writeTo(Lcom/hierynomus/smb/SMBBuffer;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->wpos()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->headerStartPosition:I

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    new-array v0, v0, [B

    .line 9
    .line 10
    fill-array-data v0, :array_0

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 14
    .line 15
    .line 16
    const/16 v0, 0x40

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt16(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 19
    .line 20
    .line 21
    invoke-direct {p0, p1}, Lcom/hierynomus/mssmb2/SMB2Header;->writeCreditCharge(Lcom/hierynomus/smb/SMBBuffer;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0, p1}, Lcom/hierynomus/mssmb2/SMB2Header;->writeChannelSequenceReserved(Lcom/hierynomus/smb/SMBBuffer;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->message:Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;->getValue()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt16(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 34
    .line 35
    .line 36
    invoke-direct {p0, p1}, Lcom/hierynomus/mssmb2/SMB2Header;->writeCreditRequest(Lcom/hierynomus/smb/SMBBuffer;)V

    .line 37
    .line 38
    .line 39
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->flags:J

    .line 40
    .line 41
    invoke-virtual {p1, v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt32(J)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 42
    .line 43
    .line 44
    iget v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->nextCommandOffset:I

    .line 45
    .line 46
    int-to-long v0, v0

    .line 47
    invoke-virtual {p1, v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt32(J)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 48
    .line 49
    .line 50
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->messageId:J

    .line 51
    .line 52
    invoke-virtual {p1, v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putLong(J)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 53
    .line 54
    .line 55
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->flags:J

    .line 56
    .line 57
    sget-object v2, Lcom/hierynomus/mssmb2/SMB2MessageFlag;->SMB2_FLAGS_ASYNC_COMMAND:Lcom/hierynomus/mssmb2/SMB2MessageFlag;

    .line 58
    .line 59
    invoke-static {v0, v1, v2}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->isSet(JLcom/hierynomus/protocol/commons/EnumWithValue;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_0

    .line 64
    .line 65
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->asyncId:J

    .line 66
    .line 67
    invoke-virtual {p1, v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putLong(J)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBBuffer;->putReserved4()Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 72
    .line 73
    .line 74
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->treeId:J

    .line 75
    .line 76
    invoke-virtual {p1, v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt32(J)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 77
    .line 78
    .line 79
    :goto_0
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/SMB2Header;->sessionId:J

    .line 80
    .line 81
    invoke-virtual {p1, v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putLong(J)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 82
    .line 83
    .line 84
    sget-object v0, Lcom/hierynomus/mssmb2/SMB2Header;->EMPTY_SIGNATURE:[B

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    nop

    .line 91
    :array_0
    .array-data 1
        -0x2t
        0x53t
        0x4dt
        0x42t
    .end array-data
.end method
