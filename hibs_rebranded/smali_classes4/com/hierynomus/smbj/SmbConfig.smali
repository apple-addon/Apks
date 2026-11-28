.class public final Lcom/hierynomus/smbj/SmbConfig;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hierynomus/smbj/SmbConfig$Builder;
    }
.end annotation


# static fields
.field private static final ANDROID:Z

.field private static final DEFAULT_BUFFER_SIZE:I = 0x100000

.field private static final DEFAULT_SO_TIMEOUT:I = 0x0

.field private static final DEFAULT_SO_TIMEOUT_UNIT:Ljava/util/concurrent/TimeUnit;

.field private static final DEFAULT_TIMEOUT:I = 0x3c

.field private static final DEFAULT_TIMEOUT_UNIT:Ljava/util/concurrent/TimeUnit;

.field private static final DEFAULT_TRANSPORT_LAYER_FACTORY:Lcom/hierynomus/smbj/transport/TransportLayerFactory;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hierynomus/smbj/transport/TransportLayerFactory<",
            "Lcom/hierynomus/smb/SMBPacketData<",
            "*>;",
            "Lcom/hierynomus/smb/SMBPacket<",
            "**>;>;"
        }
    .end annotation
.end field


# instance fields
.field private authenticators:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hierynomus/protocol/commons/Factory$Named<",
            "Lcom/hierynomus/smbj/auth/Authenticator;",
            ">;>;"
        }
    .end annotation
.end field

.field private clientGSSContextConfig:Lcom/hierynomus/smbj/GSSContextConfig;

.field private clientGuid:Ljava/util/UUID;

.field private dfsEnabled:Z

.field private dialects:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/hierynomus/mssmb2/SMB2Dialect;",
            ">;"
        }
    .end annotation
.end field

.field private random:Ljava/util/Random;

.field private readBufferSize:I

.field private readTimeout:J

.field private securityProvider:Lcom/hierynomus/security/SecurityProvider;

.field private signingRequired:Z

.field private soTimeout:I

.field private socketFactory:Ljavax/net/SocketFactory;

.field private transactBufferSize:I

.field private transactTimeout:J

.field private transportLayerFactory:Lcom/hierynomus/smbj/transport/TransportLayerFactory;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hierynomus/smbj/transport/TransportLayerFactory<",
            "Lcom/hierynomus/smb/SMBPacketData<",
            "*>;",
            "Lcom/hierynomus/smb/SMBPacket<",
            "**>;>;"
        }
    .end annotation
.end field

.field private useMultiProtocolNegotiate:Z

.field private workStationName:Ljava/lang/String;

.field private writeBufferSize:I

.field private writeTimeout:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    sput-object v0, Lcom/hierynomus/smbj/SmbConfig;->DEFAULT_SO_TIMEOUT_UNIT:Ljava/util/concurrent/TimeUnit;

    .line 4
    .line 5
    sput-object v0, Lcom/hierynomus/smbj/SmbConfig;->DEFAULT_TIMEOUT_UNIT:Ljava/util/concurrent/TimeUnit;

    .line 6
    .line 7
    new-instance v0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransportFactory;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransportFactory;-><init>()V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lcom/hierynomus/smbj/SmbConfig;->DEFAULT_TRANSPORT_LAYER_FACTORY:Lcom/hierynomus/smbj/transport/TransportLayerFactory;

    .line 13
    .line 14
    :try_start_0
    const-string v0, "android.os.Build"

    .line 15
    .line 16
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :catch_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    sput-boolean v0, Lcom/hierynomus/smbj/SmbConfig;->ANDROID:Z

    .line 23
    .line 24
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-class v0, Lcom/hierynomus/mssmb2/SMB2Dialect;

    invoke-static {v0}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    move-result-object v0

    iput-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->dialects:Ljava/util/Set;

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->authenticators:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hierynomus/smbj/SmbConfig$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hierynomus/smbj/SmbConfig;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/hierynomus/smbj/SmbConfig;)V
    .locals 2

    .line 6
    invoke-direct {p0}, Lcom/hierynomus/smbj/SmbConfig;-><init>()V

    .line 7
    iget-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->dialects:Ljava/util/Set;

    iget-object v1, p1, Lcom/hierynomus/smbj/SmbConfig;->dialects:Ljava/util/Set;

    invoke-interface {v0, v1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 8
    iget-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->authenticators:Ljava/util/List;

    iget-object v1, p1, Lcom/hierynomus/smbj/SmbConfig;->authenticators:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    iget-object v0, p1, Lcom/hierynomus/smbj/SmbConfig;->socketFactory:Ljavax/net/SocketFactory;

    iput-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->socketFactory:Ljavax/net/SocketFactory;

    .line 10
    iget-object v0, p1, Lcom/hierynomus/smbj/SmbConfig;->random:Ljava/util/Random;

    iput-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->random:Ljava/util/Random;

    .line 11
    iget-object v0, p1, Lcom/hierynomus/smbj/SmbConfig;->clientGuid:Ljava/util/UUID;

    iput-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->clientGuid:Ljava/util/UUID;

    .line 12
    iget-boolean v0, p1, Lcom/hierynomus/smbj/SmbConfig;->signingRequired:Z

    iput-boolean v0, p0, Lcom/hierynomus/smbj/SmbConfig;->signingRequired:Z

    .line 13
    iget-boolean v0, p1, Lcom/hierynomus/smbj/SmbConfig;->dfsEnabled:Z

    iput-boolean v0, p0, Lcom/hierynomus/smbj/SmbConfig;->dfsEnabled:Z

    .line 14
    iget-object v0, p1, Lcom/hierynomus/smbj/SmbConfig;->securityProvider:Lcom/hierynomus/security/SecurityProvider;

    iput-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->securityProvider:Lcom/hierynomus/security/SecurityProvider;

    .line 15
    iget v0, p1, Lcom/hierynomus/smbj/SmbConfig;->readBufferSize:I

    iput v0, p0, Lcom/hierynomus/smbj/SmbConfig;->readBufferSize:I

    .line 16
    iget-wide v0, p1, Lcom/hierynomus/smbj/SmbConfig;->readTimeout:J

    iput-wide v0, p0, Lcom/hierynomus/smbj/SmbConfig;->readTimeout:J

    .line 17
    iget v0, p1, Lcom/hierynomus/smbj/SmbConfig;->writeBufferSize:I

    iput v0, p0, Lcom/hierynomus/smbj/SmbConfig;->writeBufferSize:I

    .line 18
    iget-wide v0, p1, Lcom/hierynomus/smbj/SmbConfig;->writeTimeout:J

    iput-wide v0, p0, Lcom/hierynomus/smbj/SmbConfig;->writeTimeout:J

    .line 19
    iget v0, p1, Lcom/hierynomus/smbj/SmbConfig;->transactBufferSize:I

    iput v0, p0, Lcom/hierynomus/smbj/SmbConfig;->transactBufferSize:I

    .line 20
    iget-wide v0, p1, Lcom/hierynomus/smbj/SmbConfig;->transactTimeout:J

    iput-wide v0, p0, Lcom/hierynomus/smbj/SmbConfig;->transactTimeout:J

    .line 21
    iget-object v0, p1, Lcom/hierynomus/smbj/SmbConfig;->transportLayerFactory:Lcom/hierynomus/smbj/transport/TransportLayerFactory;

    iput-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->transportLayerFactory:Lcom/hierynomus/smbj/transport/TransportLayerFactory;

    .line 22
    iget v0, p1, Lcom/hierynomus/smbj/SmbConfig;->soTimeout:I

    iput v0, p0, Lcom/hierynomus/smbj/SmbConfig;->soTimeout:I

    .line 23
    iget-boolean v0, p1, Lcom/hierynomus/smbj/SmbConfig;->useMultiProtocolNegotiate:Z

    iput-boolean v0, p0, Lcom/hierynomus/smbj/SmbConfig;->useMultiProtocolNegotiate:Z

    .line 24
    iget-object v0, p1, Lcom/hierynomus/smbj/SmbConfig;->clientGSSContextConfig:Lcom/hierynomus/smbj/GSSContextConfig;

    iput-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->clientGSSContextConfig:Lcom/hierynomus/smbj/GSSContextConfig;

    .line 25
    iget-object p1, p1, Lcom/hierynomus/smbj/SmbConfig;->workStationName:Ljava/lang/String;

    iput-object p1, p0, Lcom/hierynomus/smbj/SmbConfig;->workStationName:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hierynomus/smbj/SmbConfig;Lcom/hierynomus/smbj/SmbConfig$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/hierynomus/smbj/SmbConfig;-><init>(Lcom/hierynomus/smbj/SmbConfig;)V

    return-void
.end method

.method public static synthetic access$1002(Lcom/hierynomus/smbj/SmbConfig;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/hierynomus/smbj/SmbConfig;->writeBufferSize:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$102(Lcom/hierynomus/smbj/SmbConfig;Ljava/util/Random;)Ljava/util/Random;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/SmbConfig;->random:Ljava/util/Random;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1102(Lcom/hierynomus/smbj/SmbConfig;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hierynomus/smbj/SmbConfig;->writeTimeout:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$1202(Lcom/hierynomus/smbj/SmbConfig;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/hierynomus/smbj/SmbConfig;->transactBufferSize:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1302(Lcom/hierynomus/smbj/SmbConfig;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hierynomus/smbj/SmbConfig;->transactTimeout:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$1402(Lcom/hierynomus/smbj/SmbConfig;Lcom/hierynomus/smbj/transport/TransportLayerFactory;)Lcom/hierynomus/smbj/transport/TransportLayerFactory;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/SmbConfig;->transportLayerFactory:Lcom/hierynomus/smbj/transport/TransportLayerFactory;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1502(Lcom/hierynomus/smbj/SmbConfig;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/hierynomus/smbj/SmbConfig;->soTimeout:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1702(Lcom/hierynomus/smbj/SmbConfig;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hierynomus/smbj/SmbConfig;->dfsEnabled:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1802(Lcom/hierynomus/smbj/SmbConfig;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hierynomus/smbj/SmbConfig;->useMultiProtocolNegotiate:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1902(Lcom/hierynomus/smbj/SmbConfig;Lcom/hierynomus/smbj/GSSContextConfig;)Lcom/hierynomus/smbj/GSSContextConfig;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/SmbConfig;->clientGSSContextConfig:Lcom/hierynomus/smbj/GSSContextConfig;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$2002(Lcom/hierynomus/smbj/SmbConfig;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/SmbConfig;->workStationName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$202(Lcom/hierynomus/smbj/SmbConfig;Lcom/hierynomus/security/SecurityProvider;)Lcom/hierynomus/security/SecurityProvider;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/SmbConfig;->securityProvider:Lcom/hierynomus/security/SecurityProvider;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$302(Lcom/hierynomus/smbj/SmbConfig;Ljavax/net/SocketFactory;)Ljavax/net/SocketFactory;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/SmbConfig;->socketFactory:Ljavax/net/SocketFactory;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$400(Lcom/hierynomus/smbj/SmbConfig;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hierynomus/smbj/SmbConfig;->dialects:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$502(Lcom/hierynomus/smbj/SmbConfig;Ljava/util/UUID;)Ljava/util/UUID;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/SmbConfig;->clientGuid:Ljava/util/UUID;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$600(Lcom/hierynomus/smbj/SmbConfig;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hierynomus/smbj/SmbConfig;->authenticators:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$702(Lcom/hierynomus/smbj/SmbConfig;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hierynomus/smbj/SmbConfig;->signingRequired:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$802(Lcom/hierynomus/smbj/SmbConfig;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/hierynomus/smbj/SmbConfig;->readBufferSize:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$902(Lcom/hierynomus/smbj/SmbConfig;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hierynomus/smbj/SmbConfig;->readTimeout:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static builder()Lcom/hierynomus/smbj/SmbConfig$Builder;
    .locals 5

    .line 1
    new-instance v0, Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hierynomus/smbj/SmbConfig$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withClientGuid(Ljava/util/UUID;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Ljava/security/SecureRandom;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/security/SecureRandom;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withRandomProvider(Ljava/util/Random;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {}, Lcom/hierynomus/smbj/SmbConfig;->getDefaultSecurityProvider()Lcom/hierynomus/security/SecurityProvider;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withSecurityProvider(Lcom/hierynomus/security/SecurityProvider;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Lcom/hierynomus/protocol/commons/socket/ProxySocketFactory;

    .line 32
    .line 33
    invoke-direct {v1}, Lcom/hierynomus/protocol/commons/socket/ProxySocketFactory;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withSocketFactory(Ljavax/net/SocketFactory;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withSigningRequired(Z)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withDfsEnabled(Z)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withMultiProtocolNegotiate(Z)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const/high16 v2, 0x100000

    .line 54
    .line 55
    invoke-virtual {v0, v2}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withBufferSize(I)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sget-object v2, Lcom/hierynomus/smbj/SmbConfig;->DEFAULT_TRANSPORT_LAYER_FACTORY:Lcom/hierynomus/smbj/transport/TransportLayerFactory;

    .line 60
    .line 61
    invoke-virtual {v0, v2}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withTransportLayerFactory(Lcom/hierynomus/smbj/transport/TransportLayerFactory;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-wide/16 v2, 0x0

    .line 66
    .line 67
    sget-object v4, Lcom/hierynomus/smbj/SmbConfig;->DEFAULT_SO_TIMEOUT_UNIT:Ljava/util/concurrent/TimeUnit;

    .line 68
    .line 69
    invoke-virtual {v0, v2, v3, v4}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withSoTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const/4 v2, 0x2

    .line 74
    new-array v2, v2, [Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 75
    .line 76
    sget-object v3, Lcom/hierynomus/mssmb2/SMB2Dialect;->SMB_2_1:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 77
    .line 78
    aput-object v3, v2, v1

    .line 79
    .line 80
    sget-object v1, Lcom/hierynomus/mssmb2/SMB2Dialect;->SMB_2_0_2:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 81
    .line 82
    const/4 v3, 0x1

    .line 83
    aput-object v1, v2, v3

    .line 84
    .line 85
    invoke-virtual {v0, v2}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withDialects([Lcom/hierynomus/mssmb2/SMB2Dialect;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {}, Lcom/hierynomus/smbj/SmbConfig;->getDefaultAuthenticators()Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withAuthenticators(Ljava/lang/Iterable;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    const-wide/16 v1, 0x3c

    .line 98
    .line 99
    sget-object v3, Lcom/hierynomus/smbj/SmbConfig;->DEFAULT_TIMEOUT_UNIT:Ljava/util/concurrent/TimeUnit;

    .line 100
    .line 101
    invoke-virtual {v0, v1, v2, v3}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {}, Lcom/hierynomus/smbj/GSSContextConfig;->createDefaultConfig()Lcom/hierynomus/smbj/GSSContextConfig;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withClientGSSContextConfig(Lcom/hierynomus/smbj/GSSContextConfig;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    return-object v0
.end method

.method public static createDefaultConfig()Lcom/hierynomus/smbj/SmbConfig;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hierynomus/smbj/SmbConfig;->builder()Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hierynomus/smbj/SmbConfig$Builder;->build()Lcom/hierynomus/smbj/SmbConfig;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private static getDefaultAuthenticators()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hierynomus/protocol/commons/Factory$Named<",
            "Lcom/hierynomus/smbj/auth/Authenticator;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-boolean v1, Lcom/hierynomus/smbj/SmbConfig;->ANDROID:Z

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    :try_start_0
    const-class v1, Lcom/hierynomus/smbj/auth/SpnegoAuthenticator$Factory;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/hierynomus/protocol/commons/Factory$Named;

    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto :goto_1

    .line 22
    :catch_0
    move-exception v0

    .line 23
    goto :goto_0

    .line 24
    :catch_1
    move-exception v0

    .line 25
    goto :goto_0

    .line 26
    :catch_2
    move-exception v0

    .line 27
    goto :goto_0

    .line 28
    :catch_3
    move-exception v0

    .line 29
    :goto_0
    new-instance v1, Lcom/hierynomus/smbj/common/SMBRuntimeException;

    .line 30
    .line 31
    invoke-direct {v1, v0}, Lcom/hierynomus/smbj/common/SMBRuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    throw v1

    .line 35
    :cond_0
    :goto_1
    new-instance v1, Lcom/hierynomus/smbj/auth/NtlmAuthenticator$Factory;

    .line 36
    .line 37
    invoke-direct {v1}, Lcom/hierynomus/smbj/auth/NtlmAuthenticator$Factory;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method private static getDefaultSecurityProvider()Lcom/hierynomus/security/SecurityProvider;
    .locals 1

    .line 1
    sget-boolean v0, Lcom/hierynomus/smbj/SmbConfig;->ANDROID:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/hierynomus/security/bc/BCSecurityProvider;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/hierynomus/security/bc/BCSecurityProvider;-><init>()V

    .line 8
    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    new-instance v0, Lcom/hierynomus/security/jce/JceSecurityProvider;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/hierynomus/security/jce/JceSecurityProvider;-><init>()V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method


# virtual methods
.method public getClientGSSContextConfig()Lcom/hierynomus/smbj/GSSContextConfig;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->clientGSSContextConfig:Lcom/hierynomus/smbj/GSSContextConfig;

    .line 2
    .line 3
    return-object v0
.end method

.method public getClientGuid()Ljava/util/UUID;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->clientGuid:Ljava/util/UUID;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRandomProvider()Ljava/util/Random;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->random:Ljava/util/Random;

    .line 2
    .line 3
    return-object v0
.end method

.method public getReadBufferSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hierynomus/smbj/SmbConfig;->readBufferSize:I

    .line 2
    .line 3
    return v0
.end method

.method public getReadTimeout()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/smbj/SmbConfig;->readTimeout:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSecurityProvider()Lcom/hierynomus/security/SecurityProvider;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->securityProvider:Lcom/hierynomus/security/SecurityProvider;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSoTimeout()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hierynomus/smbj/SmbConfig;->soTimeout:I

    .line 2
    .line 3
    return v0
.end method

.method public getSocketFactory()Ljavax/net/SocketFactory;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->socketFactory:Ljavax/net/SocketFactory;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSupportedAuthenticators()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hierynomus/protocol/commons/Factory$Named<",
            "Lcom/hierynomus/smbj/auth/Authenticator;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/smbj/SmbConfig;->authenticators:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public getSupportedDialects()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/hierynomus/mssmb2/SMB2Dialect;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->dialects:Ljava/util/Set;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->copyOf(Ljava/util/Collection;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getTransactBufferSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hierynomus/smbj/SmbConfig;->transactBufferSize:I

    .line 2
    .line 3
    return v0
.end method

.method public getTransactTimeout()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/smbj/SmbConfig;->transactTimeout:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTransportLayerFactory()Lcom/hierynomus/smbj/transport/TransportLayerFactory;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hierynomus/smbj/transport/TransportLayerFactory<",
            "Lcom/hierynomus/smb/SMBPacketData<",
            "*>;",
            "Lcom/hierynomus/smb/SMBPacket<",
            "**>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->transportLayerFactory:Lcom/hierynomus/smbj/transport/TransportLayerFactory;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWorkStationName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/SmbConfig;->workStationName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWriteBufferSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hierynomus/smbj/SmbConfig;->writeBufferSize:I

    .line 2
    .line 3
    return v0
.end method

.method public getWriteTimeout()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/smbj/SmbConfig;->writeTimeout:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public isDfsEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hierynomus/smbj/SmbConfig;->dfsEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public isSigningRequired()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hierynomus/smbj/SmbConfig;->signingRequired:Z

    .line 2
    .line 3
    return v0
.end method

.method public isUseMultiProtocolNegotiate()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hierynomus/smbj/SmbConfig;->useMultiProtocolNegotiate:Z

    .line 2
    .line 3
    return v0
.end method
