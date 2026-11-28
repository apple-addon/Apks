.class public Lcom/hierynomus/smbj/session/PacketSignatory;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;
    }
.end annotation


# static fields
.field private static final HMAC_SHA256_ALGORITHM:Ljava/lang/String; = "HmacSHA256"

.field private static final logger:Lorg/slf4j/Logger;


# instance fields
.field private algorithm:Ljava/lang/String;

.field private dialect:Lcom/hierynomus/mssmb2/SMB2Dialect;

.field private secretKey:[B

.field private securityProvider:Lcom/hierynomus/security/SecurityProvider;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/hierynomus/smbj/session/PacketSignatory;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hierynomus/smbj/session/PacketSignatory;->logger:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/hierynomus/mssmb2/SMB2Dialect;Lcom/hierynomus/security/SecurityProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/hierynomus/smbj/session/PacketSignatory;->dialect:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/hierynomus/smbj/session/PacketSignatory;->securityProvider:Lcom/hierynomus/security/SecurityProvider;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic access$100(Lcom/hierynomus/smbj/session/PacketSignatory;)[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hierynomus/smbj/session/PacketSignatory;->secretKey:[B

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/hierynomus/smbj/session/PacketSignatory;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hierynomus/smbj/session/PacketSignatory;->algorithm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/hierynomus/smbj/session/PacketSignatory;)Lcom/hierynomus/security/SecurityProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hierynomus/smbj/session/PacketSignatory;->securityProvider:Lcom/hierynomus/security/SecurityProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400([BLjava/lang/String;Lcom/hierynomus/security/SecurityProvider;)Lcom/hierynomus/security/Mac;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/security/SecurityException;
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/hierynomus/smbj/session/PacketSignatory;->getMac([BLjava/lang/String;Lcom/hierynomus/security/SecurityProvider;)Lcom/hierynomus/security/Mac;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static getMac([BLjava/lang/String;Lcom/hierynomus/security/SecurityProvider;)Lcom/hierynomus/security/Mac;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/security/SecurityException;
        }
    .end annotation

    .line 1
    invoke-interface {p2, p1}, Lcom/hierynomus/security/SecurityProvider;->getMac(Ljava/lang/String;)Lcom/hierynomus/security/Mac;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1, p0}, Lcom/hierynomus/security/Mac;->init([B)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method


# virtual methods
.method public init([B)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory;->dialect:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/SMB2Dialect;->isSmb3x()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "HmacSHA256"

    .line 10
    .line 11
    iput-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory;->algorithm:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p1, p0, Lcom/hierynomus/smbj/session/PacketSignatory;->secretKey:[B

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "Cannot set a signing key (yet) for SMB3.x"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1
.end method

.method public isInitialized()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory;->secretKey:[B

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

.method public sign(Lcom/hierynomus/mssmb2/SMB2Packet;)Lcom/hierynomus/mssmb2/SMB2Packet;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory;->secretKey:[B

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;

    .line 6
    .line 7
    invoke-direct {v0, p0, p1}, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;-><init>(Lcom/hierynomus/smbj/session/PacketSignatory;Lcom/hierynomus/mssmb2/SMB2Packet;)V

    .line 8
    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    sget-object v0, Lcom/hierynomus/smbj/session/PacketSignatory;->logger:Lorg/slf4j/Logger;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/hierynomus/mssmb2/SMB2Header;->getMessage()Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const-string v2, "Not wrapping {} as signed, as no key is set."

    .line 24
    .line 25
    invoke-interface {v0, v2, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-object p1
.end method

.method public verify(Lcom/hierynomus/mssmb2/SMB2Packet;)Z
    .locals 7

    .line 1
    :try_start_0
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/SMB2Packet;->getBuffer()Lcom/hierynomus/smb/SMBBuffer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/hierynomus/smbj/session/PacketSignatory;->secretKey:[B

    .line 6
    .line 7
    iget-object v2, p0, Lcom/hierynomus/smbj/session/PacketSignatory;->algorithm:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/hierynomus/smbj/session/PacketSignatory;->securityProvider:Lcom/hierynomus/security/SecurityProvider;

    .line 10
    .line 11
    invoke-static {v1, v2, v3}, Lcom/hierynomus/smbj/session/PacketSignatory;->getMac([BLjava/lang/String;Lcom/hierynomus/security/SecurityProvider;)Lcom/hierynomus/security/Mac;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->array()[B

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/SMB2Packet;->getMessageStartPos()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    const/16 v4, 0x30

    .line 24
    .line 25
    invoke-interface {v1, v2, v3, v4}, Lcom/hierynomus/security/Mac;->update([BII)V

    .line 26
    .line 27
    .line 28
    sget-object v2, Lcom/hierynomus/mssmb2/SMB2Header;->EMPTY_SIGNATURE:[B

    .line 29
    .line 30
    invoke-interface {v1, v2}, Lcom/hierynomus/security/Mac;->update([B)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->array()[B

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/SMB2Packet;->getMessageEndPos()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    const/16 v3, 0x40

    .line 42
    .line 43
    sub-int/2addr v2, v3

    .line 44
    invoke-interface {v1, v0, v3, v2}, Lcom/hierynomus/security/Mac;->update([BII)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v1}, Lcom/hierynomus/security/Mac;->doFinal()[B

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 56
    .line 57
    invoke-virtual {v1}, Lcom/hierynomus/mssmb2/SMB2Header;->getSignature()[B

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const/4 v2, 0x0

    .line 62
    const/4 v3, 0x0

    .line 63
    :goto_0
    const/16 v4, 0x10

    .line 64
    .line 65
    const/4 v5, 0x1

    .line 66
    if-ge v3, v4, :cond_1

    .line 67
    .line 68
    aget-byte v4, v0, v3

    .line 69
    .line 70
    aget-byte v6, v1, v3

    .line 71
    .line 72
    if-eq v4, v6, :cond_0

    .line 73
    .line 74
    sget-object v3, Lcom/hierynomus/smbj/session/PacketSignatory;->logger:Lorg/slf4j/Logger;

    .line 75
    .line 76
    const-string v4, "Signatures for packet {} do not match (received: {}, calculated: {})"

    .line 77
    .line 78
    const/4 v6, 0x3

    .line 79
    new-array v6, v6, [Ljava/lang/Object;

    .line 80
    .line 81
    aput-object p1, v6, v2

    .line 82
    .line 83
    invoke-static {v1}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    aput-object v1, v6, v5

    .line 88
    .line 89
    invoke-static {v0}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const/4 v1, 0x2

    .line 94
    aput-object v0, v6, v1

    .line 95
    .line 96
    invoke-interface {v3, v4, v6}, Lorg/slf4j/Logger;->error(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    const-string v0, "Packet {} has header: {}"

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-interface {v3, v0, p1, v1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/hierynomus/security/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 106
    .line 107
    .line 108
    return v2

    .line 109
    :catch_0
    move-exception p1

    .line 110
    goto :goto_1

    .line 111
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_1
    return v5

    .line 115
    :goto_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 116
    .line 117
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 118
    .line 119
    .line 120
    throw v0
.end method
