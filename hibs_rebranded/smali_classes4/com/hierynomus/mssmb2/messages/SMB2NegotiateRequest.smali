.class public Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;
.super Lcom/hierynomus/mssmb2/SMB2Packet;
.source "SourceFile"


# instance fields
.field private clientGuid:Ljava/util/UUID;

.field private clientSigningRequired:Z

.field private dialects:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/hierynomus/mssmb2/SMB2Dialect;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/Set;Ljava/util/UUID;Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lcom/hierynomus/mssmb2/SMB2Dialect;",
            ">;",
            "Ljava/util/UUID;",
            "Z)V"
        }
    .end annotation

    .line 1
    sget-object v2, Lcom/hierynomus/mssmb2/SMB2Dialect;->UNKNOWN:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 2
    .line 3
    sget-object v3, Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;->SMB2_NEGOTIATE:Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;

    .line 4
    .line 5
    const-wide/16 v4, 0x0

    .line 6
    .line 7
    const-wide/16 v6, 0x0

    .line 8
    .line 9
    const/16 v1, 0x24

    .line 10
    .line 11
    move-object v0, p0

    .line 12
    invoke-direct/range {v0 .. v7}, Lcom/hierynomus/mssmb2/SMB2Packet;-><init>(ILcom/hierynomus/mssmb2/SMB2Dialect;Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;JJ)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->dialects:Ljava/util/Set;

    .line 16
    .line 17
    iput-object p2, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->clientGuid:Ljava/util/UUID;

    .line 18
    .line 19
    iput-boolean p3, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->clientSigningRequired:Z

    .line 20
    .line 21
    return-void
.end method

.method private putCapabilities(Lcom/hierynomus/smb/SMBBuffer;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->dialects:Ljava/util/Set;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hierynomus/mssmb2/SMB2Dialect;->supportsSmb3x(Ljava/util/Set;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBBuffer;->putReserved4()Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string v0, "SMB 3.x support is not yet implemented"

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method private putDialects(Lcom/hierynomus/smb/SMBBuffer;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->dialects:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/hierynomus/mssmb2/SMB2Dialect;->getValue()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-virtual {p1, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt16(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method private putNegotiateContextList()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->dialects:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, Lcom/hierynomus/mssmb2/SMB2Dialect;->SMB_3_1_1:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    const-string v1, "SMB 3.x support is not yet implemented"

    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method private putNegotiateStartTime(Lcom/hierynomus/smb/SMBBuffer;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->dialects:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, Lcom/hierynomus/mssmb2/SMB2Dialect;->SMB_3_1_1:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBBuffer;->putReserved4()Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBBuffer;->putReserved4()Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 19
    .line 20
    const-string v0, "SMB 3.x support is not yet implemented"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method private securityMode()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->clientSigningRequired:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    return v0
.end method


# virtual methods
.method public writeTo(Lcom/hierynomus/smb/SMBBuffer;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/hierynomus/mssmb2/SMB2Packet;->structureSize:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt16(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->dialects:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt16(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->securityMode()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt16(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    invoke-virtual {p1, v0}, Lcom/hierynomus/smb/SMBBuffer;->putReserved(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, p1}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->putCapabilities(Lcom/hierynomus/smb/SMBBuffer;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->clientGuid:Ljava/util/UUID;

    .line 30
    .line 31
    invoke-static {v1, p1}, Lcom/hierynomus/msdtyp/MsDataTypes;->putGuid(Ljava/util/UUID;Lcom/hierynomus/protocol/commons/buffer/Buffer;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0, p1}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->putNegotiateStartTime(Lcom/hierynomus/smb/SMBBuffer;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0, p1}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->putDialects(Lcom/hierynomus/smb/SMBBuffer;)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->dialects:Ljava/util/Set;

    .line 41
    .line 42
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    mul-int/lit8 v1, v1, 0x2

    .line 47
    .line 48
    add-int/lit8 v1, v1, 0x22

    .line 49
    .line 50
    rem-int/lit8 v1, v1, 0x8

    .line 51
    .line 52
    if-lez v1, :cond_0

    .line 53
    .line 54
    rsub-int/lit8 v0, v1, 0x8

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Lcom/hierynomus/smb/SMBBuffer;->putReserved(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 57
    .line 58
    .line 59
    :cond_0
    invoke-direct {p0}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;->putNegotiateContextList()V

    .line 60
    .line 61
    .line 62
    return-void
.end method
