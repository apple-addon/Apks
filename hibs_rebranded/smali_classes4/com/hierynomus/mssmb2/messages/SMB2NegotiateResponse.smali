.class public Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;
.super Lcom/hierynomus/mssmb2/SMB2Packet;
.source "SourceFile"


# instance fields
.field private capabilities:J

.field private dialect:Lcom/hierynomus/mssmb2/SMB2Dialect;

.field private gssToken:[B

.field private maxReadSize:I

.field private maxTransactSize:I

.field private maxWriteSize:I

.field private securityMode:I

.field private serverGuid:Ljava/util/UUID;

.field private serverStartTime:Lcom/hierynomus/msdtyp/FileTime;

.field private systemTime:Lcom/hierynomus/msdtyp/FileTime;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hierynomus/mssmb2/SMB2Packet;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private readNegotiateContextCount(Lcom/hierynomus/protocol/commons/buffer/Buffer;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hierynomus/protocol/commons/buffer/Buffer<",
            "*>;)I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->dialect:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 2
    .line 3
    sget-object v1, Lcom/hierynomus/mssmb2/SMB2Dialect;->SMB_3_1_1:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt16()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    const/4 v0, 0x2

    .line 13
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->skip(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method private readNegotiateContextList(Lcom/hierynomus/smb/SMBBuffer;II)V
    .locals 1

    .line 1
    iget-object p3, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->dialect:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 2
    .line 3
    sget-object v0, Lcom/hierynomus/mssmb2/SMB2Dialect;->SMB_3_1_1:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 4
    .line 5
    if-eq p3, v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1, p2}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->rpos(I)V

    .line 9
    .line 10
    .line 11
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 12
    .line 13
    const-string p2, "Cannot read NegotiateContextList yet"

    .line 14
    .line 15
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method private readNegotiateContextOffset(Lcom/hierynomus/smb/SMBBuffer;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->dialect:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 2
    .line 3
    sget-object v1, Lcom/hierynomus/mssmb2/SMB2Dialect;->SMB_3_1_1:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt16()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    const/4 v0, 0x2

    .line 13
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->skip(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method private readSecurityBuffer(Lcom/hierynomus/smb/SMBBuffer;II)[B
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    if-lez p3, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->rpos(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p3}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readRawBytes(I)[B

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    new-array p1, p1, [B

    .line 13
    .line 14
    return-object p1
.end method


# virtual methods
.method public getCapabilities()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->capabilities:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getDialect()Lcom/hierynomus/mssmb2/SMB2Dialect;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->dialect:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 2
    .line 3
    return-object v0
.end method

.method public getGssToken()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->gssToken:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getMaxReadSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->maxReadSize:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaxTransactSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->maxTransactSize:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaxWriteSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->maxWriteSize:I

    .line 2
    .line 3
    return v0
.end method

.method public getSecurityMode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->securityMode:I

    .line 2
    .line 3
    return v0
.end method

.method public getServerGuid()Ljava/util/UUID;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->serverGuid:Ljava/util/UUID;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServerStartTime()Lcom/hierynomus/msdtyp/FileTime;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->serverStartTime:Lcom/hierynomus/msdtyp/FileTime;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSystemTime()Lcom/hierynomus/msdtyp/FileTime;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->systemTime:Lcom/hierynomus/msdtyp/FileTime;

    .line 2
    .line 3
    return-object v0
.end method

.method public readMessage(Lcom/hierynomus/smb/SMBBuffer;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->skip(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt16()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->securityMode:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt16()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {v0}, Lcom/hierynomus/mssmb2/SMB2Dialect;->lookup(I)Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->dialect:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 20
    .line 21
    invoke-direct {p0, p1}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->readNegotiateContextCount(Lcom/hierynomus/protocol/commons/buffer/Buffer;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-static {p1}, Lcom/hierynomus/msdtyp/MsDataTypes;->readGuid(Lcom/hierynomus/protocol/commons/buffer/Buffer;)Ljava/util/UUID;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iput-object v1, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->serverGuid:Ljava/util/UUID;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32()J

    .line 32
    .line 33
    .line 34
    move-result-wide v1

    .line 35
    iput-wide v1, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->capabilities:J

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32AsInt()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    iput v1, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->maxTransactSize:I

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32AsInt()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    iput v1, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->maxReadSize:I

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32AsInt()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    iput v1, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->maxWriteSize:I

    .line 54
    .line 55
    invoke-static {p1}, Lcom/hierynomus/msdtyp/MsDataTypes;->readFileTime(Lcom/hierynomus/protocol/commons/buffer/Buffer;)Lcom/hierynomus/msdtyp/FileTime;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iput-object v1, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->systemTime:Lcom/hierynomus/msdtyp/FileTime;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/hierynomus/msdtyp/MsDataTypes;->readFileTime(Lcom/hierynomus/protocol/commons/buffer/Buffer;)Lcom/hierynomus/msdtyp/FileTime;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    iput-object v1, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->serverStartTime:Lcom/hierynomus/msdtyp/FileTime;

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt16()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt16()I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    invoke-direct {p0, p1}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->readNegotiateContextOffset(Lcom/hierynomus/smb/SMBBuffer;)I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    invoke-direct {p0, p1, v1, v2}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->readSecurityBuffer(Lcom/hierynomus/smb/SMBBuffer;II)[B

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    iput-object v1, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->gssToken:[B

    .line 84
    .line 85
    invoke-direct {p0, p1, v3, v0}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->readNegotiateContextList(Lcom/hierynomus/smb/SMBBuffer;II)V

    .line 86
    .line 87
    .line 88
    return-void
.end method
