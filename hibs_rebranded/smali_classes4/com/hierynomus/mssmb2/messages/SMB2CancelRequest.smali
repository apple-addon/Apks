.class public Lcom/hierynomus/mssmb2/messages/SMB2CancelRequest;
.super Lcom/hierynomus/mssmb2/SMB2Packet;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/hierynomus/mssmb2/SMB2Dialect;JJ)V
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    sget-object v1, Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;->SMB2_CANCEL:Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;

    .line 3
    .line 4
    invoke-direct {p0, v0, p1, v1}, Lcom/hierynomus/mssmb2/SMB2Packet;-><init>(ILcom/hierynomus/mssmb2/SMB2Dialect;Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/hierynomus/smb/SMBPacket;->header:Lcom/hierynomus/smb/SMBHeader;

    .line 8
    .line 9
    check-cast p1, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 10
    .line 11
    invoke-virtual {p1, p2, p3}, Lcom/hierynomus/mssmb2/SMB2Header;->setMessageId(J)V

    .line 12
    .line 13
    .line 14
    const-wide/16 p1, 0x0

    .line 15
    .line 16
    cmp-long p3, p4, p1

    .line 17
    .line 18
    if-eqz p3, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lcom/hierynomus/smb/SMBPacket;->header:Lcom/hierynomus/smb/SMBHeader;

    .line 21
    .line 22
    check-cast p1, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 23
    .line 24
    sget-object p2, Lcom/hierynomus/mssmb2/SMB2MessageFlag;->SMB2_FLAGS_ASYNC_COMMAND:Lcom/hierynomus/mssmb2/SMB2MessageFlag;

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lcom/hierynomus/mssmb2/SMB2Header;->setFlag(Lcom/hierynomus/mssmb2/SMB2MessageFlag;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/hierynomus/smb/SMBPacket;->header:Lcom/hierynomus/smb/SMBHeader;

    .line 30
    .line 31
    check-cast p1, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 32
    .line 33
    invoke-virtual {p1, p4, p5}, Lcom/hierynomus/mssmb2/SMB2Header;->setAsyncId(J)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method


# virtual methods
.method public writeTo(Lcom/hierynomus/smb/SMBBuffer;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/hierynomus/mssmb2/SMB2Packet;->structureSize:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt16(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBBuffer;->putReserved2()Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 7
    .line 8
    .line 9
    return-void
.end method
