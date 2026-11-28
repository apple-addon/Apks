.class public Lcom/hierynomus/smbj/connection/Connection;
.super Lcom/hierynomus/smbj/common/Pooled;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;
.implements Lcom/hierynomus/protocol/transport/PacketReceiver;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hierynomus/smbj/connection/Connection$CancelRequest;,
        Lcom/hierynomus/smbj/connection/Connection$DelegatingSMBMessageConverter;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hierynomus/smbj/common/Pooled<",
        "Lcom/hierynomus/smbj/connection/Connection;",
        ">;",
        "Ljava/io/Closeable;",
        "Lcom/hierynomus/protocol/transport/PacketReceiver<",
        "Lcom/hierynomus/smb/SMBPacketData<",
        "*>;>;"
    }
.end annotation


# static fields
.field private static final converter:Lcom/hierynomus/smbj/connection/Connection$DelegatingSMBMessageConverter;

.field private static final logger:Lorg/slf4j/Logger;


# instance fields
.field private final bus:Lcom/hierynomus/smbj/event/SMBEventBus;

.field private client:Lcom/hierynomus/smbj/SMBClient;

.field private config:Lcom/hierynomus/smbj/SmbConfig;

.field private connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

.field private final lock:Ljava/util/concurrent/locks/ReentrantLock;

.field private outstandingRequests:Lcom/hierynomus/smbj/connection/OutstandingRequests;

.field private preauthSessionTable:Lcom/hierynomus/smbj/connection/SessionTable;

.field private remoteName:Ljava/lang/String;

.field private remotePort:I

.field private sequenceWindow:Lcom/hierynomus/smbj/connection/SequenceWindow;

.field private sessionTable:Lcom/hierynomus/smbj/connection/SessionTable;

.field private smb2Converter:Lcom/hierynomus/mssmb2/SMB2MessageConverter;

.field private transport:Lcom/hierynomus/protocol/transport/TransportLayer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hierynomus/protocol/transport/TransportLayer<",
            "Lcom/hierynomus/smb/SMBPacket<",
            "**>;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const-class v0, Lcom/hierynomus/smbj/connection/Connection;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    .line 8
    .line 9
    new-instance v0, Lcom/hierynomus/smbj/connection/Connection$DelegatingSMBMessageConverter;

    .line 10
    .line 11
    new-instance v1, Lcom/hierynomus/mssmb2/SMB2PacketFactory;

    .line 12
    .line 13
    invoke-direct {v1}, Lcom/hierynomus/mssmb2/SMB2PacketFactory;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lcom/hierynomus/mssmb/SMB1PacketFactory;

    .line 17
    .line 18
    invoke-direct {v2}, Lcom/hierynomus/mssmb/SMB1PacketFactory;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v3, 0x2

    .line 22
    new-array v3, v3, [Lcom/hierynomus/protocol/transport/PacketFactory;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    aput-object v1, v3, v4

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    aput-object v2, v3, v1

    .line 29
    .line 30
    invoke-direct {v0, v3}, Lcom/hierynomus/smbj/connection/Connection$DelegatingSMBMessageConverter;-><init>([Lcom/hierynomus/protocol/transport/PacketFactory;)V

    .line 31
    .line 32
    .line 33
    sput-object v0, Lcom/hierynomus/smbj/connection/Connection;->converter:Lcom/hierynomus/smbj/connection/Connection$DelegatingSMBMessageConverter;

    .line 34
    .line 35
    return-void
.end method

.method public constructor <init>(Lcom/hierynomus/smbj/SmbConfig;Lcom/hierynomus/smbj/SMBClient;Lcom/hierynomus/smbj/event/SMBEventBus;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/hierynomus/smbj/common/Pooled;-><init>()V

    .line 2
    new-instance v0, Lcom/hierynomus/smbj/connection/SessionTable;

    invoke-direct {v0}, Lcom/hierynomus/smbj/connection/SessionTable;-><init>()V

    iput-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->sessionTable:Lcom/hierynomus/smbj/connection/SessionTable;

    .line 3
    new-instance v0, Lcom/hierynomus/smbj/connection/SessionTable;

    invoke-direct {v0}, Lcom/hierynomus/smbj/connection/SessionTable;-><init>()V

    iput-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->preauthSessionTable:Lcom/hierynomus/smbj/connection/SessionTable;

    .line 4
    new-instance v0, Lcom/hierynomus/smbj/connection/OutstandingRequests;

    invoke-direct {v0}, Lcom/hierynomus/smbj/connection/OutstandingRequests;-><init>()V

    iput-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->outstandingRequests:Lcom/hierynomus/smbj/connection/OutstandingRequests;

    .line 5
    new-instance v0, Lcom/hierynomus/mssmb2/SMB2MessageConverter;

    invoke-direct {v0}, Lcom/hierynomus/mssmb2/SMB2MessageConverter;-><init>()V

    iput-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->smb2Converter:Lcom/hierynomus/mssmb2/SMB2MessageConverter;

    .line 6
    new-instance v0, Ljava/util/concurrent/locks/ReentrantLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    iput-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->lock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 7
    iput-object p1, p0, Lcom/hierynomus/smbj/connection/Connection;->config:Lcom/hierynomus/smbj/SmbConfig;

    .line 8
    iput-object p2, p0, Lcom/hierynomus/smbj/connection/Connection;->client:Lcom/hierynomus/smbj/SMBClient;

    .line 9
    invoke-virtual {p1}, Lcom/hierynomus/smbj/SmbConfig;->getTransportLayerFactory()Lcom/hierynomus/smbj/transport/TransportLayerFactory;

    move-result-object p2

    new-instance v0, Lcom/hierynomus/protocol/transport/PacketHandlers;

    new-instance v1, Lcom/hierynomus/smbj/connection/SMBPacketSerializer;

    invoke-direct {v1}, Lcom/hierynomus/smbj/connection/SMBPacketSerializer;-><init>()V

    sget-object v2, Lcom/hierynomus/smbj/connection/Connection;->converter:Lcom/hierynomus/smbj/connection/Connection$DelegatingSMBMessageConverter;

    invoke-direct {v0, v1, p0, v2}, Lcom/hierynomus/protocol/transport/PacketHandlers;-><init>(Lcom/hierynomus/protocol/transport/PacketSerializer;Lcom/hierynomus/protocol/transport/PacketReceiver;Lcom/hierynomus/protocol/transport/PacketFactory;)V

    invoke-interface {p2, v0, p1}, Lcom/hierynomus/smbj/transport/TransportLayerFactory;->createTransportLayer(Lcom/hierynomus/protocol/transport/PacketHandlers;Lcom/hierynomus/smbj/SmbConfig;)Lcom/hierynomus/protocol/transport/TransportLayer;

    move-result-object p1

    iput-object p1, p0, Lcom/hierynomus/smbj/connection/Connection;->transport:Lcom/hierynomus/protocol/transport/TransportLayer;

    .line 10
    iput-object p3, p0, Lcom/hierynomus/smbj/connection/Connection;->bus:Lcom/hierynomus/smbj/event/SMBEventBus;

    .line 11
    invoke-virtual {p3, p0}, Lcom/hierynomus/smbj/event/SMBEventBus;->subscribe(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Lcom/hierynomus/smbj/connection/Connection;)V
    .locals 1

    .line 12
    invoke-direct {p0}, Lcom/hierynomus/smbj/common/Pooled;-><init>()V

    .line 13
    new-instance v0, Lcom/hierynomus/smbj/connection/SessionTable;

    invoke-direct {v0}, Lcom/hierynomus/smbj/connection/SessionTable;-><init>()V

    iput-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->sessionTable:Lcom/hierynomus/smbj/connection/SessionTable;

    .line 14
    new-instance v0, Lcom/hierynomus/smbj/connection/SessionTable;

    invoke-direct {v0}, Lcom/hierynomus/smbj/connection/SessionTable;-><init>()V

    iput-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->preauthSessionTable:Lcom/hierynomus/smbj/connection/SessionTable;

    .line 15
    new-instance v0, Lcom/hierynomus/smbj/connection/OutstandingRequests;

    invoke-direct {v0}, Lcom/hierynomus/smbj/connection/OutstandingRequests;-><init>()V

    iput-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->outstandingRequests:Lcom/hierynomus/smbj/connection/OutstandingRequests;

    .line 16
    new-instance v0, Lcom/hierynomus/mssmb2/SMB2MessageConverter;

    invoke-direct {v0}, Lcom/hierynomus/mssmb2/SMB2MessageConverter;-><init>()V

    iput-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->smb2Converter:Lcom/hierynomus/mssmb2/SMB2MessageConverter;

    .line 17
    new-instance v0, Ljava/util/concurrent/locks/ReentrantLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    iput-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->lock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 18
    iget-object v0, p1, Lcom/hierynomus/smbj/connection/Connection;->client:Lcom/hierynomus/smbj/SMBClient;

    iput-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->client:Lcom/hierynomus/smbj/SMBClient;

    .line 19
    iget-object v0, p1, Lcom/hierynomus/smbj/connection/Connection;->config:Lcom/hierynomus/smbj/SmbConfig;

    iput-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->config:Lcom/hierynomus/smbj/SmbConfig;

    .line 20
    iget-object v0, p1, Lcom/hierynomus/smbj/connection/Connection;->transport:Lcom/hierynomus/protocol/transport/TransportLayer;

    iput-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->transport:Lcom/hierynomus/protocol/transport/TransportLayer;

    .line 21
    iget-object p1, p1, Lcom/hierynomus/smbj/connection/Connection;->bus:Lcom/hierynomus/smbj/event/SMBEventBus;

    iput-object p1, p0, Lcom/hierynomus/smbj/connection/Connection;->bus:Lcom/hierynomus/smbj/event/SMBEventBus;

    .line 22
    invoke-virtual {p1, p0}, Lcom/hierynomus/smbj/event/SMBEventBus;->subscribe(Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/hierynomus/smbj/connection/Connection;)Lcom/hierynomus/smbj/connection/ConnectionInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hierynomus/smbj/connection/Connection;->connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/hierynomus/smbj/connection/Connection;)Lcom/hierynomus/smbj/connection/SessionTable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hierynomus/smbj/connection/Connection;->sessionTable:Lcom/hierynomus/smbj/connection/SessionTable;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200()Lorg/slf4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method private calculateGrantedCredits(Lcom/hierynomus/mssmb2/SMB2Packet;I)I
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/SMB2Packet;->getMaxPayloadSize()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, v0}, Lcom/hierynomus/smbj/connection/Connection;->creditsNeeded(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-le v0, v1, :cond_1

    .line 11
    .line 12
    iget-object v2, p0, Lcom/hierynomus/smbj/connection/Connection;->connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 13
    .line 14
    sget-object v3, Lcom/hierynomus/mssmb2/SMB2GlobalCapability;->SMB2_GLOBAL_CAP_LARGE_MTU:Lcom/hierynomus/mssmb2/SMB2GlobalCapability;

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Lcom/hierynomus/smbj/connection/ConnectionInfo;->supports(Lcom/hierynomus/mssmb2/SMB2GlobalCapability;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    sget-object p2, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    .line 23
    .line 24
    const-string v0, "Connection to {} does not support multi-credit requests."

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/hierynomus/smbj/connection/Connection;->getRemoteHostname()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {p2, v0, v2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    const/4 v0, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    if-ge v0, p2, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    if-le v0, v1, :cond_0

    .line 39
    .line 40
    if-le p2, v1, :cond_0

    .line 41
    .line 42
    add-int/lit8 v0, p2, -0x1

    .line 43
    .line 44
    :goto_0
    invoke-virtual {p1, v0}, Lcom/hierynomus/mssmb2/SMB2Packet;->setCreditsAssigned(I)V

    .line 45
    .line 46
    .line 47
    return v0
.end method

.method private creditsNeeded(I)I
    .locals 1

    .line 1
    add-int/lit8 p1, p1, -0x1

    .line 2
    .line 3
    const/high16 v0, 0x10000

    .line 4
    .line 5
    div-int/2addr p1, v0

    .line 6
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    add-int/lit8 p1, p1, 0x1

    .line 11
    .line 12
    return p1
.end method

.method private getAuthenticator(Lcom/hierynomus/smbj/auth/AuthenticationContext;)Lcom/hierynomus/smbj/auth/Authenticator;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/spnego/SpnegoException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/Connection;->config:Lcom/hierynomus/smbj/SmbConfig;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/hierynomus/smbj/SmbConfig;->getSupportedAuthenticators()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, Lcom/hierynomus/smbj/connection/Connection;->connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 18
    .line 19
    invoke-virtual {v2}, Lcom/hierynomus/smbj/connection/ConnectionInfo;->getGssNegotiateToken()[B

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    array-length v2, v2

    .line 24
    if-lez v2, :cond_0

    .line 25
    .line 26
    new-instance v1, Lcom/hierynomus/spnego/NegTokenInit2;

    .line 27
    .line 28
    invoke-direct {v1}, Lcom/hierynomus/spnego/NegTokenInit2;-><init>()V

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, Lcom/hierynomus/smbj/connection/Connection;->connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/hierynomus/smbj/connection/ConnectionInfo;->getGssNegotiateToken()[B

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v1, v2}, Lcom/hierynomus/spnego/NegTokenInit;->read([B)Lcom/hierynomus/spnego/NegTokenInit;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Lcom/hierynomus/spnego/NegTokenInit;->getSupportedMechTypes()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_3

    .line 59
    .line 60
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Lcom/hierynomus/protocol/commons/Factory$Named;

    .line 65
    .line 66
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-nez v3, :cond_2

    .line 71
    .line 72
    new-instance v3, Lcom/hierynomus/asn1/types/primitive/ASN1ObjectIdentifier;

    .line 73
    .line 74
    invoke-interface {v2}, Lcom/hierynomus/protocol/commons/Factory$Named;->getName()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-direct {v3, v4}, Lcom/hierynomus/asn1/types/primitive/ASN1ObjectIdentifier;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {v1, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_1

    .line 86
    .line 87
    :cond_2
    invoke-interface {v2}, Lcom/hierynomus/protocol/commons/Factory;->create()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    check-cast v2, Lcom/hierynomus/smbj/auth/Authenticator;

    .line 92
    .line 93
    invoke-interface {v2, p1}, Lcom/hierynomus/smbj/auth/Authenticator;->supports(Lcom/hierynomus/smbj/auth/AuthenticationContext;)Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    if-eqz v3, :cond_1

    .line 98
    .line 99
    return-object v2

    .line 100
    :cond_3
    new-instance v0, Lcom/hierynomus/smbj/common/SMBRuntimeException;

    .line 101
    .line 102
    new-instance v2, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 105
    .line 106
    .line 107
    const-string v3, "Could not find a configured authenticator for mechtypes: "

    .line 108
    .line 109
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v1, " and authentication context: "

    .line 116
    .line 117
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-direct {v0, p1}, Lcom/hierynomus/smbj/common/SMBRuntimeException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw v0
.end method

.method private getSession(Lcom/hierynomus/smbj/auth/AuthenticationContext;)Lcom/hierynomus/smbj/session/Session;
    .locals 7

    .line 1
    new-instance v6, Lcom/hierynomus/smbj/session/Session;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/hierynomus/smbj/connection/Connection;->bus:Lcom/hierynomus/smbj/event/SMBEventBus;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->client:Lcom/hierynomus/smbj/SMBClient;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/hierynomus/smbj/SMBClient;->getPathResolver()Lcom/hierynomus/smbj/paths/PathResolver;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->config:Lcom/hierynomus/smbj/SmbConfig;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/hierynomus/smbj/SmbConfig;->getSecurityProvider()Lcom/hierynomus/security/SecurityProvider;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    move-object v0, v6

    .line 18
    move-object v1, p0

    .line 19
    move-object v2, p1

    .line 20
    invoke-direct/range {v0 .. v5}, Lcom/hierynomus/smbj/session/Session;-><init>(Lcom/hierynomus/smbj/connection/Connection;Lcom/hierynomus/smbj/auth/AuthenticationContext;Lcom/hierynomus/smbj/event/SMBEventBus;Lcom/hierynomus/smbj/paths/PathResolver;Lcom/hierynomus/security/SecurityProvider;)V

    .line 21
    .line 22
    .line 23
    return-object v6
.end method

.method private initiateSessionSetup([BJ)Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/transport/TransportException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/Connection;->connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/hierynomus/smbj/connection/ConnectionInfo;->getNegotiatedProtocol()Lcom/hierynomus/smbj/connection/NegotiatedProtocol;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/hierynomus/smbj/connection/NegotiatedProtocol;->getDialect()Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup$SMB2SecurityMode;->SMB2_NEGOTIATE_SIGNING_ENABLED:Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup$SMB2SecurityMode;

    .line 14
    .line 15
    invoke-static {v2}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v3, p0, Lcom/hierynomus/smbj/connection/Connection;->connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 20
    .line 21
    invoke-virtual {v3}, Lcom/hierynomus/smbj/connection/ConnectionInfo;->getClientCapabilities()Ljava/util/EnumSet;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-direct {v0, v1, v2, v3}, Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;-><init>(Lcom/hierynomus/mssmb2/SMB2Dialect;Ljava/util/Set;Ljava/util/Set;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p1}, Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;->setSecurityBuffer([B)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 36
    .line 37
    invoke-virtual {p1, p2, p3}, Lcom/hierynomus/mssmb2/SMB2Header;->setSessionId(J)V

    .line 38
    .line 39
    .line 40
    invoke-direct {p0, v0}, Lcom/hierynomus/smbj/connection/Connection;->sendAndReceive(Lcom/hierynomus/mssmb2/SMB2Packet;)Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;

    .line 45
    .line 46
    return-object p1
.end method

.method private multiProtocolNegotiate()Lcom/hierynomus/mssmb2/SMB2Packet;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/transport/TransportException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/hierynomus/mssmb/messages/SMB1ComNegotiateRequest;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/Connection;->config:Lcom/hierynomus/smbj/SmbConfig;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/hierynomus/smbj/SmbConfig;->getSupportedDialects()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Lcom/hierynomus/mssmb/messages/SMB1ComNegotiateRequest;-><init>(Ljava/util/Set;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/Connection;->sequenceWindow:Lcom/hierynomus/smbj/connection/SequenceWindow;

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/hierynomus/smbj/connection/SequenceWindow;->get()J

    .line 15
    .line 16
    .line 17
    move-result-wide v1

    .line 18
    const-wide/16 v3, 0x0

    .line 19
    .line 20
    cmp-long v5, v1, v3

    .line 21
    .line 22
    if-nez v5, :cond_2

    .line 23
    .line 24
    new-instance v3, Lcom/hierynomus/smbj/connection/Request;

    .line 25
    .line 26
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-direct {v3, v0, v1, v2, v4}, Lcom/hierynomus/smbj/connection/Request;-><init>(Lcom/hierynomus/smb/SMBPacket;JLjava/util/UUID;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/Connection;->outstandingRequests:Lcom/hierynomus/smbj/connection/OutstandingRequests;

    .line 34
    .line 35
    invoke-virtual {v1, v3}, Lcom/hierynomus/smbj/connection/OutstandingRequests;->registerOutstanding(Lcom/hierynomus/smbj/connection/Request;)V

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/Connection;->transport:Lcom/hierynomus/protocol/transport/TransportLayer;

    .line 39
    .line 40
    invoke-interface {v1, v0}, Lcom/hierynomus/protocol/transport/TransportLayer;->write(Lcom/hierynomus/protocol/Packet;)V

    .line 41
    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-virtual {v3, v0}, Lcom/hierynomus/smbj/connection/Request;->getFuture(Lcom/hierynomus/protocol/commons/concurrent/CancellableFuture$CancelCallback;)Lcom/hierynomus/protocol/commons/concurrent/AFuture;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p0}, Lcom/hierynomus/smbj/connection/Connection;->getConfig()Lcom/hierynomus/smbj/SmbConfig;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Lcom/hierynomus/smbj/SmbConfig;->getTransactTimeout()J

    .line 53
    .line 54
    .line 55
    move-result-wide v1

    .line 56
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 57
    .line 58
    sget-object v4, Lcom/hierynomus/protocol/transport/TransportException;->Wrapper:Lcom/hierynomus/protocol/commons/concurrent/ExceptionWrapper;

    .line 59
    .line 60
    invoke-static {v0, v1, v2, v3, v4}, Lcom/hierynomus/protocol/commons/concurrent/Futures;->get(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;Lcom/hierynomus/protocol/commons/concurrent/ExceptionWrapper;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 65
    .line 66
    instance-of v1, v0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;

    .line 67
    .line 68
    if-eqz v1, :cond_1

    .line 69
    .line 70
    check-cast v0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->getDialect()Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    sget-object v2, Lcom/hierynomus/mssmb2/SMB2Dialect;->SMB_2XX:Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 77
    .line 78
    if-ne v1, v2, :cond_0

    .line 79
    .line 80
    invoke-direct {p0}, Lcom/hierynomus/smbj/connection/Connection;->smb2OnlyNegotiate()Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    :cond_0
    return-object v0

    .line 85
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 86
    .line 87
    new-instance v2, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    const-string v3, "Expected a SMB2 NEGOTIATE Response to our SMB_COM_NEGOTIATE, but got: "

    .line 93
    .line 94
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw v1

    .line 108
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 109
    .line 110
    const-string v1, "The SMBv1 SMB_COM_NEGOTIATE packet needs to be the first packet sent."

    .line 111
    .line 112
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw v0
.end method

.method private negotiateDialect()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/transport/TransportException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/Connection;->config:Lcom/hierynomus/smbj/SmbConfig;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/hierynomus/smbj/SmbConfig;->getSupportedDialects()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lcom/hierynomus/smbj/connection/Connection;->getRemoteHostname()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-string v3, "Negotiating dialects {} with server {}"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/Connection;->config:Lcom/hierynomus/smbj/SmbConfig;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/hierynomus/smbj/SmbConfig;->isUseMultiProtocolNegotiate()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-direct {p0}, Lcom/hierynomus/smbj/connection/Connection;->multiProtocolNegotiate()Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-direct {p0}, Lcom/hierynomus/smbj/connection/Connection;->smb2OnlyNegotiate()Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    :goto_0
    instance-of v2, v1, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;

    .line 36
    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    check-cast v1, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 46
    .line 47
    invoke-virtual {v2}, Lcom/hierynomus/mssmb2/SMB2Header;->getStatusCode()J

    .line 48
    .line 49
    .line 50
    move-result-wide v2

    .line 51
    invoke-static {v2, v3}, Lcom/hierynomus/mserref/NtStatus;->isSuccess(J)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    iget-object v2, p0, Lcom/hierynomus/smbj/connection/Connection;->connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 58
    .line 59
    invoke-virtual {v2, v1}, Lcom/hierynomus/smbj/connection/ConnectionInfo;->negotiated(Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;)V

    .line 60
    .line 61
    .line 62
    const-string v1, "Negotiated the following connection settings: {}"

    .line 63
    .line 64
    iget-object v2, p0, Lcom/hierynomus/smbj/connection/Connection;->connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 65
    .line 66
    invoke-interface {v0, v1, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_1
    new-instance v0, Lcom/hierynomus/mssmb2/SMBApiException;

    .line 71
    .line 72
    invoke-virtual {v1}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 77
    .line 78
    const-string v2, "Failure during dialect negotiation"

    .line 79
    .line 80
    invoke-direct {v0, v1, v2}, Lcom/hierynomus/mssmb2/SMBApiException;-><init>(Lcom/hierynomus/mssmb2/SMB2Header;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw v0

    .line 84
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 85
    .line 86
    new-instance v2, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v3, "Expected a SMB2 NEGOTIATE Response, but got: "

    .line 92
    .line 93
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw v0
.end method

.method private processAuthenticationToken(Lcom/hierynomus/smbj/auth/Authenticator;Lcom/hierynomus/smbj/auth/AuthenticationContext;[BLcom/hierynomus/smbj/session/Session;)[B
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2, p3, p4}, Lcom/hierynomus/smbj/auth/Authenticator;->authenticate(Lcom/hierynomus/smbj/auth/AuthenticationContext;[BLcom/hierynomus/smbj/session/Session;)Lcom/hierynomus/smbj/auth/AuthenticateResponse;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    iget-object p2, p0, Lcom/hierynomus/smbj/connection/Connection;->connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->getWindowsVersion()Lcom/hierynomus/ntlm/messages/WindowsVersion;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    invoke-virtual {p2, p3}, Lcom/hierynomus/smbj/connection/ConnectionInfo;->setWindowsVersion(Lcom/hierynomus/ntlm/messages/WindowsVersion;)V

    .line 16
    .line 17
    .line 18
    iget-object p2, p0, Lcom/hierynomus/smbj/connection/Connection;->connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->getNetBiosName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-virtual {p2, p3}, Lcom/hierynomus/smbj/connection/ConnectionInfo;->setNetBiosName(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->getNegToken()[B

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p1}, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->getSigningKey()[B

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    if-eqz p3, :cond_1

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->getSigningKey()[B

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p4, p1}, Lcom/hierynomus/smbj/session/Session;->setSigningKey([B)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-object p2
.end method

.method private sendAndReceive(Lcom/hierynomus/mssmb2/SMB2Packet;)Lcom/hierynomus/mssmb2/SMB2Packet;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/hierynomus/mssmb2/SMB2Packet;",
            ">(",
            "Lcom/hierynomus/mssmb2/SMB2Packet;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/transport/TransportException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/hierynomus/smbj/connection/Connection;->send(Lcom/hierynomus/mssmb2/SMB2Packet;)Ljava/util/concurrent/Future;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Lcom/hierynomus/smbj/connection/Connection;->getConfig()Lcom/hierynomus/smbj/SmbConfig;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/hierynomus/smbj/SmbConfig;->getTransactTimeout()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 14
    .line 15
    sget-object v3, Lcom/hierynomus/protocol/transport/TransportException;->Wrapper:Lcom/hierynomus/protocol/commons/concurrent/ExceptionWrapper;

    .line 16
    .line 17
    invoke-static {p1, v0, v1, v2, v3}, Lcom/hierynomus/protocol/commons/concurrent/Futures;->get(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;Lcom/hierynomus/protocol/commons/concurrent/ExceptionWrapper;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 22
    .line 23
    return-object p1
.end method

.method private sessionLogoff(Lcom/hierynomus/smbj/event/SessionLoggedOff;)V
    .locals 3
    .annotation runtime Lpd/d;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->sessionTable:Lcom/hierynomus/smbj/connection/SessionTable;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/hierynomus/smbj/event/SessionLoggedOff;->getSessionId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/connection/SessionTable;->sessionClosed(Ljava/lang/Long;)Lcom/hierynomus/smbj/session/Session;

    .line 12
    .line 13
    .line 14
    sget-object v0, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/hierynomus/smbj/event/SessionLoggedOff;->getSessionId()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string v1, "Session << {} >> logged off"

    .line 25
    .line 26
    invoke-interface {v0, v1, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private smb2OnlyNegotiate()Lcom/hierynomus/mssmb2/SMB2Packet;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/transport/TransportException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/Connection;->config:Lcom/hierynomus/smbj/SmbConfig;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/hierynomus/smbj/SmbConfig;->getSupportedDialects()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lcom/hierynomus/smbj/connection/Connection;->connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 10
    .line 11
    invoke-virtual {v2}, Lcom/hierynomus/smbj/connection/ConnectionInfo;->getClientGuid()Ljava/util/UUID;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, Lcom/hierynomus/smbj/connection/Connection;->config:Lcom/hierynomus/smbj/SmbConfig;

    .line 16
    .line 17
    invoke-virtual {v3}, Lcom/hierynomus/smbj/SmbConfig;->isSigningRequired()Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-direct {v0, v1, v2, v3}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateRequest;-><init>(Ljava/util/Set;Ljava/util/UUID;Z)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0, v0}, Lcom/hierynomus/smbj/connection/Connection;->sendAndReceive(Lcom/hierynomus/mssmb2/SMB2Packet;)Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    return-object v0
.end method

.method private verifyPacketSignature(Lcom/hierynomus/mssmb2/SMB2Packet;Lcom/hierynomus/smbj/session/Session;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/transport/TransportException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 6
    .line 7
    sget-object v1, Lcom/hierynomus/mssmb2/SMB2MessageFlag;->SMB2_FLAGS_SIGNED:Lcom/hierynomus/mssmb2/SMB2MessageFlag;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/hierynomus/mssmb2/SMB2Header;->isFlagSet(Lcom/hierynomus/mssmb2/SMB2MessageFlag;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p2}, Lcom/hierynomus/smbj/session/Session;->getPacketSignatory()Lcom/hierynomus/smbj/session/PacketSignatory;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, p1}, Lcom/hierynomus/smbj/session/PacketSignatory;->verify(Lcom/hierynomus/mssmb2/SMB2Packet;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    sget-object v0, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    .line 26
    .line 27
    const-string v1, "Invalid packet signature for packet {}"

    .line 28
    .line 29
    invoke-interface {v0, v1, p1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/hierynomus/smbj/session/Session;->isSigningRequired()Z

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-nez p2, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    new-instance p2, Lcom/hierynomus/protocol/transport/TransportException;

    .line 40
    .line 41
    new-instance v0, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v1, "Packet signature for packet "

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p1, " was not correct"

    .line 55
    .line 56
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {p2, p1}, Lcom/hierynomus/protocol/transport/TransportException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p2

    .line 67
    :cond_1
    invoke-virtual {p2}, Lcom/hierynomus/smbj/session/Session;->isSigningRequired()Z

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    if-nez p2, :cond_3

    .line 72
    .line 73
    :cond_2
    :goto_0
    return-void

    .line 74
    :cond_3
    sget-object p2, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    .line 75
    .line 76
    const-string v0, "Illegal request, session requires message signing, but packet {} is not signed."

    .line 77
    .line 78
    invoke-interface {p2, v0, p1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    new-instance p2, Lcom/hierynomus/protocol/transport/TransportException;

    .line 82
    .line 83
    new-instance v0, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    const-string v1, "Session requires signing, but packet "

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string p1, " was not signed"

    .line 97
    .line 98
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-direct {p2, p1}, Lcom/hierynomus/protocol/transport/TransportException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw p2
.end method


# virtual methods
.method public authenticate(Lcom/hierynomus/smbj/auth/AuthenticationContext;)Lcom/hierynomus/smbj/session/Session;
    .locals 14

    .line 1
    :try_start_0
    invoke-direct {p0, p1}, Lcom/hierynomus/smbj/connection/Connection;->getAuthenticator(Lcom/hierynomus/smbj/auth/AuthenticationContext;)Lcom/hierynomus/smbj/auth/Authenticator;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/Connection;->config:Lcom/hierynomus/smbj/SmbConfig;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lcom/hierynomus/smbj/auth/Authenticator;->init(Lcom/hierynomus/smbj/SmbConfig;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, p1}, Lcom/hierynomus/smbj/connection/Connection;->getSession(Lcom/hierynomus/smbj/auth/AuthenticationContext;)Lcom/hierynomus/smbj/session/Session;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, Lcom/hierynomus/smbj/connection/Connection;->connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/hierynomus/smbj/connection/ConnectionInfo;->getGssNegotiateToken()[B

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-direct {p0, v0, p1, v2, v1}, Lcom/hierynomus/smbj/connection/Connection;->processAuthenticationToken(Lcom/hierynomus/smbj/auth/Authenticator;Lcom/hierynomus/smbj/auth/AuthenticationContext;[BLcom/hierynomus/smbj/session/Session;)[B

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-wide/16 v3, 0x0

    .line 25
    .line 26
    invoke-direct {p0, v2, v3, v4}, Lcom/hierynomus/smbj/connection/Connection;->initiateSessionSetup([BJ)Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    check-cast v5, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 35
    .line 36
    invoke-virtual {v5}, Lcom/hierynomus/mssmb2/SMB2Header;->getSessionId()J

    .line 37
    .line 38
    .line 39
    move-result-wide v5

    .line 40
    cmp-long v7, v5, v3

    .line 41
    .line 42
    if-eqz v7, :cond_0

    .line 43
    .line 44
    iget-object v3, p0, Lcom/hierynomus/smbj/connection/Connection;->preauthSessionTable:Lcom/hierynomus/smbj/connection/SessionTable;

    .line 45
    .line 46
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-virtual {v3, v4, v1}, Lcom/hierynomus/smbj/connection/SessionTable;->registerSession(Ljava/lang/Long;Lcom/hierynomus/smbj/session/Session;)V
    :try_end_0
    .catch Lcom/hierynomus/spnego/SpnegoException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_0
    move-exception p1

    .line 55
    goto/16 :goto_2

    .line 56
    .line 57
    :catch_1
    move-exception p1

    .line 58
    goto/16 :goto_2

    .line 59
    .line 60
    :cond_0
    :goto_0
    :try_start_1
    invoke-virtual {v2}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    check-cast v3, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 65
    .line 66
    invoke-virtual {v3}, Lcom/hierynomus/mssmb2/SMB2Header;->getStatusCode()J

    .line 67
    .line 68
    .line 69
    move-result-wide v3

    .line 70
    sget-object v8, Lcom/hierynomus/mserref/NtStatus;->STATUS_MORE_PROCESSING_REQUIRED:Lcom/hierynomus/mserref/NtStatus;

    .line 71
    .line 72
    invoke-virtual {v8}, Lcom/hierynomus/mserref/NtStatus;->getValue()J

    .line 73
    .line 74
    .line 75
    move-result-wide v8

    .line 76
    cmp-long v10, v3, v8

    .line 77
    .line 78
    if-nez v10, :cond_1

    .line 79
    .line 80
    sget-object v3, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    .line 81
    .line 82
    const-string v4, "More processing required for authentication of {} using {}"

    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/hierynomus/smbj/auth/AuthenticationContext;->getUsername()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    invoke-interface {v3, v4, v8, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2}, Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;->getSecurityBuffer()[B

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-direct {p0, v0, p1, v2, v1}, Lcom/hierynomus/smbj/connection/Connection;->processAuthenticationToken(Lcom/hierynomus/smbj/auth/Authenticator;Lcom/hierynomus/smbj/auth/AuthenticationContext;[BLcom/hierynomus/smbj/session/Session;)[B

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-direct {p0, v2, v5, v6}, Lcom/hierynomus/smbj/connection/Connection;->initiateSessionSetup([BJ)Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    goto :goto_0

    .line 104
    :catchall_0
    move-exception p1

    .line 105
    goto/16 :goto_1

    .line 106
    .line 107
    :cond_1
    invoke-virtual {v2}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    check-cast v3, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 112
    .line 113
    invoke-virtual {v3}, Lcom/hierynomus/mssmb2/SMB2Header;->getStatusCode()J

    .line 114
    .line 115
    .line 116
    move-result-wide v3

    .line 117
    sget-object v8, Lcom/hierynomus/mserref/NtStatus;->STATUS_SUCCESS:Lcom/hierynomus/mserref/NtStatus;

    .line 118
    .line 119
    invoke-virtual {v8}, Lcom/hierynomus/mserref/NtStatus;->getValue()J

    .line 120
    .line 121
    .line 122
    move-result-wide v8

    .line 123
    const/4 v10, 0x1

    .line 124
    const/4 v11, 0x0

    .line 125
    const/4 v12, 0x2

    .line 126
    cmp-long v13, v3, v8

    .line 127
    .line 128
    if-nez v13, :cond_4

    .line 129
    .line 130
    invoke-virtual {v2}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    check-cast v3, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 135
    .line 136
    invoke-virtual {v3}, Lcom/hierynomus/mssmb2/SMB2Header;->getSessionId()J

    .line 137
    .line 138
    .line 139
    move-result-wide v3

    .line 140
    invoke-virtual {v1, v3, v4}, Lcom/hierynomus/smbj/session/Session;->setSessionId(J)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2}, Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;->getSecurityBuffer()[B

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    if-eqz v3, :cond_2

    .line 148
    .line 149
    invoke-virtual {v2}, Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;->getSecurityBuffer()[B

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    invoke-direct {p0, v0, p1, v3, v1}, Lcom/hierynomus/smbj/connection/Connection;->processAuthenticationToken(Lcom/hierynomus/smbj/auth/Authenticator;Lcom/hierynomus/smbj/auth/AuthenticationContext;[BLcom/hierynomus/smbj/session/Session;)[B

    .line 154
    .line 155
    .line 156
    :cond_2
    invoke-virtual {v1, v2}, Lcom/hierynomus/smbj/session/Session;->init(Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;)V

    .line 157
    .line 158
    .line 159
    sget-object v0, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    .line 160
    .line 161
    const-string v2, "Successfully authenticated {} on {}, session is {}"

    .line 162
    .line 163
    const/4 v3, 0x3

    .line 164
    new-array v3, v3, [Ljava/lang/Object;

    .line 165
    .line 166
    invoke-virtual {p1}, Lcom/hierynomus/smbj/auth/AuthenticationContext;->getUsername()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    aput-object p1, v3, v11

    .line 171
    .line 172
    iget-object p1, p0, Lcom/hierynomus/smbj/connection/Connection;->remoteName:Ljava/lang/String;

    .line 173
    .line 174
    aput-object p1, v3, v10

    .line 175
    .line 176
    invoke-virtual {v1}, Lcom/hierynomus/smbj/session/Session;->getSessionId()J

    .line 177
    .line 178
    .line 179
    move-result-wide v8

    .line 180
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    aput-object p1, v3, v12

    .line 185
    .line 186
    invoke-interface {v0, v2, v3}, Lorg/slf4j/Logger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    iget-object p1, p0, Lcom/hierynomus/smbj/connection/Connection;->sessionTable:Lcom/hierynomus/smbj/connection/SessionTable;

    .line 190
    .line 191
    invoke-virtual {v1}, Lcom/hierynomus/smbj/session/Session;->getSessionId()J

    .line 192
    .line 193
    .line 194
    move-result-wide v2

    .line 195
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {p1, v0, v1}, Lcom/hierynomus/smbj/connection/SessionTable;->registerSession(Ljava/lang/Long;Lcom/hierynomus/smbj/session/Session;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 200
    .line 201
    .line 202
    if-eqz v7, :cond_3

    .line 203
    .line 204
    :try_start_2
    iget-object p1, p0, Lcom/hierynomus/smbj/connection/Connection;->preauthSessionTable:Lcom/hierynomus/smbj/connection/SessionTable;

    .line 205
    .line 206
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-virtual {p1, v0}, Lcom/hierynomus/smbj/connection/SessionTable;->sessionClosed(Ljava/lang/Long;)Lcom/hierynomus/smbj/session/Session;
    :try_end_2
    .catch Lcom/hierynomus/spnego/SpnegoException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 211
    .line 212
    .line 213
    :cond_3
    return-object v1

    .line 214
    :cond_4
    :try_start_3
    new-instance v1, Lcom/hierynomus/mssmb2/SMBApiException;

    .line 215
    .line 216
    invoke-virtual {v2}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    check-cast v2, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 221
    .line 222
    const-string v3, "Authentication failed for \'%s\' using %s"

    .line 223
    .line 224
    new-array v4, v12, [Ljava/lang/Object;

    .line 225
    .line 226
    invoke-virtual {p1}, Lcom/hierynomus/smbj/auth/AuthenticationContext;->getUsername()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    aput-object p1, v4, v11

    .line 231
    .line 232
    aput-object v0, v4, v10

    .line 233
    .line 234
    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    invoke-direct {v1, v2, p1}, Lcom/hierynomus/mssmb2/SMBApiException;-><init>(Lcom/hierynomus/mssmb2/SMB2Header;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 242
    :goto_1
    if-eqz v7, :cond_5

    .line 243
    .line 244
    :try_start_4
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->preauthSessionTable:Lcom/hierynomus/smbj/connection/SessionTable;

    .line 245
    .line 246
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/connection/SessionTable;->sessionClosed(Ljava/lang/Long;)Lcom/hierynomus/smbj/session/Session;

    .line 251
    .line 252
    .line 253
    :cond_5
    throw p1
    :try_end_4
    .catch Lcom/hierynomus/spnego/SpnegoException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 254
    :goto_2
    new-instance v0, Lcom/hierynomus/smbj/common/SMBRuntimeException;

    .line 255
    .line 256
    invoke-direct {v0, p1}, Lcom/hierynomus/smbj/common/SMBRuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 257
    .line 258
    .line 259
    throw v0
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lcom/hierynomus/smbj/connection/Connection;->close(Z)V

    return-void
.end method

.method public close(Z)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    if-nez p1, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/hierynomus/smbj/common/Pooled;->release()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    const-string v0, "Closed connection to {}"

    if-nez p1, :cond_1

    .line 4
    :try_start_0
    iget-object p1, p0, Lcom/hierynomus/smbj/connection/Connection;->sessionTable:Lcom/hierynomus/smbj/connection/SessionTable;

    invoke-virtual {p1}, Lcom/hierynomus/smbj/connection/SessionTable;->activeSessions()Ljava/util/Collection;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/hierynomus/smbj/session/Session;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    :try_start_1
    invoke-virtual {v1}, Lcom/hierynomus/smbj/session/Session;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :catch_0
    move-exception v2

    .line 6
    :try_start_2
    sget-object v3, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    const-string v4, "Exception while closing session {}"

    invoke-virtual {v1}, Lcom/hierynomus/smbj/session/Session;->getSessionId()J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-interface {v3, v4, v1, v2}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    .line 7
    :goto_1
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/Connection;->transport:Lcom/hierynomus/protocol/transport/TransportLayer;

    invoke-interface {v1}, Lcom/hierynomus/protocol/transport/TransportLayer;->disconnect()V

    .line 8
    sget-object v1, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    invoke-virtual {p0}, Lcom/hierynomus/smbj/connection/Connection;->getRemoteHostname()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v0, v2}, Lorg/slf4j/Logger;->info(Ljava/lang/String;Ljava/lang/Object;)V

    .line 9
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->bus:Lcom/hierynomus/smbj/event/SMBEventBus;

    new-instance v1, Lcom/hierynomus/smbj/event/ConnectionClosed;

    iget-object v2, p0, Lcom/hierynomus/smbj/connection/Connection;->remoteName:Ljava/lang/String;

    iget v3, p0, Lcom/hierynomus/smbj/connection/Connection;->remotePort:I

    invoke-direct {v1, v2, v3}, Lcom/hierynomus/smbj/event/ConnectionClosed;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/event/SMBEventBus;->publish(Lcom/hierynomus/smbj/event/SMBEvent;)V

    throw p1

    .line 10
    :cond_1
    iget-object p1, p0, Lcom/hierynomus/smbj/connection/Connection;->transport:Lcom/hierynomus/protocol/transport/TransportLayer;

    invoke-interface {p1}, Lcom/hierynomus/protocol/transport/TransportLayer;->disconnect()V

    .line 11
    sget-object p1, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    invoke-virtual {p0}, Lcom/hierynomus/smbj/connection/Connection;->getRemoteHostname()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Lorg/slf4j/Logger;->info(Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    iget-object p1, p0, Lcom/hierynomus/smbj/connection/Connection;->bus:Lcom/hierynomus/smbj/event/SMBEventBus;

    new-instance v0, Lcom/hierynomus/smbj/event/ConnectionClosed;

    iget-object v1, p0, Lcom/hierynomus/smbj/connection/Connection;->remoteName:Ljava/lang/String;

    iget v2, p0, Lcom/hierynomus/smbj/connection/Connection;->remotePort:I

    invoke-direct {v0, v1, v2}, Lcom/hierynomus/smbj/event/ConnectionClosed;-><init>(Ljava/lang/String;I)V

    invoke-virtual {p1, v0}, Lcom/hierynomus/smbj/event/SMBEventBus;->publish(Lcom/hierynomus/smbj/event/SMBEvent;)V

    return-void
.end method

.method public connect(Ljava/lang/String;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/hierynomus/smbj/connection/Connection;->isConnected()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iput-object p1, p0, Lcom/hierynomus/smbj/connection/Connection;->remoteName:Ljava/lang/String;

    .line 8
    .line 9
    iput p2, p0, Lcom/hierynomus/smbj/connection/Connection;->remotePort:I

    .line 10
    .line 11
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->transport:Lcom/hierynomus/protocol/transport/TransportLayer;

    .line 12
    .line 13
    new-instance v1, Ljava/net/InetSocketAddress;

    .line 14
    .line 15
    invoke-direct {v1, p1, p2}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Lcom/hierynomus/protocol/transport/TransportLayer;->connect(Ljava/net/InetSocketAddress;)V

    .line 19
    .line 20
    .line 21
    new-instance p2, Lcom/hierynomus/smbj/connection/SequenceWindow;

    .line 22
    .line 23
    invoke-direct {p2}, Lcom/hierynomus/smbj/connection/SequenceWindow;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p2, p0, Lcom/hierynomus/smbj/connection/Connection;->sequenceWindow:Lcom/hierynomus/smbj/connection/SequenceWindow;

    .line 27
    .line 28
    new-instance p2, Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 29
    .line 30
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->config:Lcom/hierynomus/smbj/SmbConfig;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/hierynomus/smbj/SmbConfig;->getClientGuid()Ljava/util/UUID;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-direct {p2, v0, p1}, Lcom/hierynomus/smbj/connection/ConnectionInfo;-><init>(Ljava/util/UUID;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iput-object p2, p0, Lcom/hierynomus/smbj/connection/Connection;->connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 40
    .line 41
    invoke-direct {p0}, Lcom/hierynomus/smbj/connection/Connection;->negotiateDialect()V

    .line 42
    .line 43
    .line 44
    sget-object p1, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    .line 45
    .line 46
    const-string p2, "Successfully connected to: {}"

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/hierynomus/smbj/connection/Connection;->getRemoteHostname()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-interface {p1, p2, v0}, Lorg/slf4j/Logger;->info(Ljava/lang/String;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/hierynomus/smbj/connection/Connection;->getRemoteHostname()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    const/4 v0, 0x1

    .line 63
    new-array v0, v0, [Ljava/lang/Object;

    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    aput-object p2, v0, v1

    .line 67
    .line 68
    const-string p2, "This connection is already connected to %s"

    .line 69
    .line 70
    invoke-static {p2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p1
.end method

.method public getClient()Lcom/hierynomus/smbj/SMBClient;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->client:Lcom/hierynomus/smbj/SMBClient;

    .line 2
    .line 3
    return-object v0
.end method

.method public getConfig()Lcom/hierynomus/smbj/SmbConfig;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->config:Lcom/hierynomus/smbj/SmbConfig;

    .line 2
    .line 3
    return-object v0
.end method

.method public getConnectionInfo()Lcom/hierynomus/smbj/connection/ConnectionInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNegotiatedProtocol()Lcom/hierynomus/smbj/connection/NegotiatedProtocol;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->connectionInfo:Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/ConnectionInfo;->getNegotiatedProtocol()Lcom/hierynomus/smbj/connection/NegotiatedProtocol;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getRemoteHostname()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->remoteName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic handle(Lcom/hierynomus/protocol/PacketData;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/transport/TransportException;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/hierynomus/smb/SMBPacketData;

    invoke-virtual {p0, p1}, Lcom/hierynomus/smbj/connection/Connection;->handle(Lcom/hierynomus/smb/SMBPacketData;)V

    return-void
.end method

.method public handle(Lcom/hierynomus/smb/SMBPacketData;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/transport/TransportException;
        }
    .end annotation

    .line 2
    instance-of v0, p1, Lcom/hierynomus/mssmb2/SMB2PacketData;

    if-eqz v0, :cond_4

    .line 3
    check-cast p1, Lcom/hierynomus/mssmb2/SMB2PacketData;

    .line 4
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/SMB2PacketData;->getSequenceNumber()J

    move-result-wide v0

    .line 5
    iget-object v2, p0, Lcom/hierynomus/smbj/connection/Connection;->outstandingRequests:Lcom/hierynomus/smbj/connection/OutstandingRequests;

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/hierynomus/smbj/connection/OutstandingRequests;->isOutstanding(Ljava/lang/Long;)Z

    move-result v2

    if-eqz v2, :cond_3

    .line 6
    iget-object v2, p0, Lcom/hierynomus/smbj/connection/Connection;->sequenceWindow:Lcom/hierynomus/smbj/connection/SequenceWindow;

    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBPacketData;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    move-result-object v3

    check-cast v3, Lcom/hierynomus/mssmb2/SMB2Header;

    invoke-virtual {v3}, Lcom/hierynomus/mssmb2/SMB2Header;->getCreditResponse()I

    move-result v3

    invoke-virtual {v2, v3}, Lcom/hierynomus/smbj/connection/SequenceWindow;->creditsGranted(I)V

    .line 7
    sget-object v2, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBPacketData;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    move-result-object v3

    check-cast v3, Lcom/hierynomus/mssmb2/SMB2Header;

    invoke-virtual {v3}, Lcom/hierynomus/mssmb2/SMB2Header;->getCreditResponse()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget-object v4, p0, Lcom/hierynomus/smbj/connection/Connection;->sequenceWindow:Lcom/hierynomus/smbj/connection/SequenceWindow;

    invoke-virtual {v4}, Lcom/hierynomus/smbj/connection/SequenceWindow;->available()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/4 v5, 0x3

    new-array v5, v5, [Ljava/lang/Object;

    const/4 v6, 0x0

    aput-object v3, v5, v6

    const/4 v3, 0x1

    aput-object p1, v5, v3

    const/4 v3, 0x2

    aput-object v4, v5, v3

    const-string v3, "Server granted us {} credits for {}, now available: {} credits"

    invoke-interface {v2, v3, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 8
    iget-object v3, p0, Lcom/hierynomus/smbj/connection/Connection;->outstandingRequests:Lcom/hierynomus/smbj/connection/OutstandingRequests;

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v3, v4}, Lcom/hierynomus/smbj/connection/OutstandingRequests;->getRequestByMessageId(Ljava/lang/Long;)Lcom/hierynomus/smbj/connection/Request;

    move-result-object v3

    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {v3}, Lcom/hierynomus/smbj/connection/Request;->getTimestamp()Ljava/util/Date;

    move-result-object v6

    invoke-virtual {v6}, Ljava/util/Date;->getTime()J

    move-result-wide v6

    sub-long/2addr v4, v6

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    const-string v5, "Send/Recv of packet {} took << {} ms >>"

    invoke-interface {v2, v5, p1, v4}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/SMB2PacketData;->isIntermediateAsyncResponse()Z

    move-result v4

    if-eqz v4, :cond_0

    .line 11
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBPacketData;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    move-result-object v0

    check-cast v0, Lcom/hierynomus/mssmb2/SMB2Header;

    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/SMB2Header;->getAsyncId()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    const-string v1, "Received ASYNC packet {} with AsyncId << {} >>"

    invoke-interface {v2, v1, p1, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBPacketData;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    move-result-object p1

    check-cast p1, Lcom/hierynomus/mssmb2/SMB2Header;

    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/SMB2Header;->getAsyncId()J

    move-result-wide v0

    invoke-virtual {v3, v0, v1}, Lcom/hierynomus/smbj/connection/Request;->setAsyncId(J)V

    return-void

    .line 13
    :cond_0
    :try_start_0
    iget-object v4, p0, Lcom/hierynomus/smbj/connection/Connection;->smb2Converter:Lcom/hierynomus/mssmb2/SMB2MessageConverter;

    invoke-virtual {v3}, Lcom/hierynomus/smbj/connection/Request;->getPacket()Lcom/hierynomus/smb/SMBPacket;

    move-result-object v3

    invoke-virtual {v4, v3, p1}, Lcom/hierynomus/mssmb2/SMB2MessageConverter;->readPacket(Lcom/hierynomus/smb/SMBPacket;Lcom/hierynomus/mssmb2/SMB2PacketData;)Lcom/hierynomus/mssmb2/SMB2Packet;

    move-result-object v3
    :try_end_0
    .catch Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBPacketData;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    move-result-object v4

    check-cast v4, Lcom/hierynomus/mssmb2/SMB2Header;

    invoke-virtual {v4}, Lcom/hierynomus/mssmb2/SMB2Header;->getSessionId()J

    move-result-wide v4

    const-wide/16 v6, 0x0

    cmp-long v8, v4, v6

    if-eqz v8, :cond_2

    .line 15
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBPacketData;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    move-result-object p1

    check-cast p1, Lcom/hierynomus/mssmb2/SMB2Header;

    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/SMB2Header;->getMessage()Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;

    move-result-object p1

    sget-object v6, Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;->SMB2_SESSION_SETUP:Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;

    if-eq p1, v6, :cond_2

    .line 16
    iget-object p1, p0, Lcom/hierynomus/smbj/connection/Connection;->sessionTable:Lcom/hierynomus/smbj/connection/SessionTable;

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {p1, v6}, Lcom/hierynomus/smbj/connection/SessionTable;->find(Ljava/lang/Long;)Lcom/hierynomus/smbj/session/Session;

    move-result-object p1

    if-nez p1, :cond_1

    .line 17
    iget-object p1, p0, Lcom/hierynomus/smbj/connection/Connection;->preauthSessionTable:Lcom/hierynomus/smbj/connection/SessionTable;

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {p1, v6}, Lcom/hierynomus/smbj/connection/SessionTable;->find(Ljava/lang/Long;)Lcom/hierynomus/smbj/session/Session;

    move-result-object p1

    if-nez p1, :cond_1

    .line 18
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    const-string v0, "Illegal request, no session matching the sessionId: {}"

    invoke-interface {v2, v0, p1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    .line 19
    :cond_1
    invoke-direct {p0, v3, p1}, Lcom/hierynomus/smbj/connection/Connection;->verifyPacketSignature(Lcom/hierynomus/mssmb2/SMB2Packet;Lcom/hierynomus/smbj/session/Session;)V

    .line 20
    :cond_2
    iget-object p1, p0, Lcom/hierynomus/smbj/connection/Connection;->outstandingRequests:Lcom/hierynomus/smbj/connection/OutstandingRequests;

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/hierynomus/smbj/connection/OutstandingRequests;->receivedResponseFor(Ljava/lang/Long;)Lcom/hierynomus/smbj/connection/Request;

    move-result-object p1

    invoke-virtual {p1}, Lcom/hierynomus/smbj/connection/Request;->getPromise()Lcom/hierynomus/protocol/commons/concurrent/Promise;

    move-result-object p1

    invoke-virtual {p1, v3}, Lcom/hierynomus/protocol/commons/concurrent/Promise;->deliver(Ljava/lang/Object;)V

    return-void

    :catch_0
    move-exception p1

    .line 21
    new-instance v0, Lcom/hierynomus/protocol/transport/TransportException;

    const-string v1, "Unable to deserialize SMB2 Packet Data."

    invoke-direct {v0, v1, p1}, Lcom/hierynomus/protocol/transport/TransportException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    .line 22
    :cond_3
    new-instance p1, Lcom/hierynomus/protocol/transport/TransportException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Received response with unknown sequence number <<"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ">>"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Lcom/hierynomus/protocol/transport/TransportException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 23
    :cond_4
    new-instance p1, Lcom/hierynomus/mssmb/SMB1NotSupportedException;

    invoke-direct {p1}, Lcom/hierynomus/mssmb/SMB1NotSupportedException;-><init>()V

    throw p1
.end method

.method public handleError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->outstandingRequests:Lcom/hierynomus/smbj/connection/OutstandingRequests;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/hierynomus/smbj/connection/OutstandingRequests;->handleError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Lcom/hierynomus/smbj/connection/Connection;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catch_0
    move-exception p1

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    .line 20
    .line 21
    const-string v2, "{} while closing connection on error, ignoring: {}"

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {v1, v2, v0, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method

.method public isConnected()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->transport:Lcom/hierynomus/protocol/transport/TransportLayer;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/hierynomus/protocol/transport/TransportLayer;->isConnected()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public send(Lcom/hierynomus/mssmb2/SMB2Packet;)Ljava/util/concurrent/Future;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/hierynomus/mssmb2/SMB2Packet;",
            ">(",
            "Lcom/hierynomus/mssmb2/SMB2Packet;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/transport/TransportException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->lock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/SMB2Packet;->getPacket()Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    instance-of v0, v0, Lcom/hierynomus/mssmb2/messages/SMB2CancelRequest;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->sequenceWindow:Lcom/hierynomus/smbj/connection/SequenceWindow;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/SequenceWindow;->available()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-direct {p0, p1, v0}, Lcom/hierynomus/smbj/connection/Connection;->calculateGrantedCredits(Lcom/hierynomus/mssmb2/SMB2Packet;I)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    sget-object v2, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    .line 27
    .line 28
    const-string v3, "There are no credits left to send {}, will block until there are more credits available."

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    check-cast v4, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 35
    .line 36
    invoke-virtual {v4}, Lcom/hierynomus/mssmb2/SMB2Header;->getMessage()Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-interface {v2, v3, v4}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_2

    .line 46
    :cond_0
    :goto_0
    iget-object v2, p0, Lcom/hierynomus/smbj/connection/Connection;->sequenceWindow:Lcom/hierynomus/smbj/connection/SequenceWindow;

    .line 47
    .line 48
    invoke-virtual {v2, v1}, Lcom/hierynomus/smbj/connection/SequenceWindow;->get(I)[J

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 57
    .line 58
    const/4 v4, 0x0

    .line 59
    aget-wide v5, v2, v4

    .line 60
    .line 61
    invoke-virtual {v3, v5, v6}, Lcom/hierynomus/mssmb2/SMB2Header;->setMessageId(J)V

    .line 62
    .line 63
    .line 64
    sget-object v3, Lcom/hierynomus/smbj/connection/Connection;->logger:Lorg/slf4j/Logger;

    .line 65
    .line 66
    const-string v5, "Granted {} (out of {}) credits to {}"

    .line 67
    .line 68
    const/4 v6, 0x3

    .line 69
    new-array v6, v6, [Ljava/lang/Object;

    .line 70
    .line 71
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    aput-object v7, v6, v4

    .line 76
    .line 77
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    const/4 v8, 0x1

    .line 82
    aput-object v7, v6, v8

    .line 83
    .line 84
    const/4 v7, 0x2

    .line 85
    aput-object p1, v6, v7

    .line 86
    .line 87
    invoke-interface {v3, v5, v6}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    check-cast v3, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 95
    .line 96
    rsub-int v0, v0, 0x200

    .line 97
    .line 98
    sub-int/2addr v0, v1

    .line 99
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    invoke-virtual {v3, v0}, Lcom/hierynomus/mssmb2/SMB2Header;->setCreditRequest(I)V

    .line 104
    .line 105
    .line 106
    new-instance v0, Lcom/hierynomus/smbj/connection/Request;

    .line 107
    .line 108
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/SMB2Packet;->getPacket()Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    aget-wide v3, v2, v4

    .line 113
    .line 114
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-direct {v0, v1, v3, v4, v2}, Lcom/hierynomus/smbj/connection/Request;-><init>(Lcom/hierynomus/smb/SMBPacket;JLjava/util/UUID;)V

    .line 119
    .line 120
    .line 121
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/Connection;->outstandingRequests:Lcom/hierynomus/smbj/connection/OutstandingRequests;

    .line 122
    .line 123
    invoke-virtual {v1, v0}, Lcom/hierynomus/smbj/connection/OutstandingRequests;->registerOutstanding(Lcom/hierynomus/smbj/connection/Request;)V

    .line 124
    .line 125
    .line 126
    new-instance v1, Lcom/hierynomus/smbj/connection/Connection$CancelRequest;

    .line 127
    .line 128
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    check-cast v2, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 133
    .line 134
    invoke-virtual {v2}, Lcom/hierynomus/mssmb2/SMB2Header;->getSessionId()J

    .line 135
    .line 136
    .line 137
    move-result-wide v2

    .line 138
    invoke-direct {v1, p0, v0, v2, v3}, Lcom/hierynomus/smbj/connection/Connection$CancelRequest;-><init>(Lcom/hierynomus/smbj/connection/Connection;Lcom/hierynomus/smbj/connection/Request;J)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/connection/Request;->getFuture(Lcom/hierynomus/protocol/commons/concurrent/CancellableFuture$CancelCallback;)Lcom/hierynomus/protocol/commons/concurrent/AFuture;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    goto :goto_1

    .line 146
    :cond_1
    const/4 v0, 0x0

    .line 147
    :goto_1
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/Connection;->transport:Lcom/hierynomus/protocol/transport/TransportLayer;

    .line 148
    .line 149
    invoke-interface {v1, p1}, Lcom/hierynomus/protocol/transport/TransportLayer;->write(Lcom/hierynomus/protocol/Packet;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 150
    .line 151
    .line 152
    iget-object p1, p0, Lcom/hierynomus/smbj/connection/Connection;->lock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 153
    .line 154
    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 155
    .line 156
    .line 157
    return-object v0

    .line 158
    :goto_2
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/Connection;->lock:Ljava/util/concurrent/locks/ReentrantLock;

    .line 159
    .line 160
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 161
    .line 162
    .line 163
    throw p1
.end method
