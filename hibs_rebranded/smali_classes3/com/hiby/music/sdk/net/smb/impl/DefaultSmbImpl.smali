.class public Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$ISmb;


# instance fields
.field private DEFAULT_TRANSPORT_LAYER_FACTORY:Lcom/hierynomus/smbj/transport/TransportLayerFactory;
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

.field private lastUri:Ljava/lang/String;

.field private sessionMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;",
            ">;"
        }
    .end annotation
.end field

.field private smbClient:Lcom/hierynomus/smbj/SMBClient;

.field private smbConfig:Lcom/hierynomus/smbj/SmbConfig;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransportFactory;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/hierynomus/smbj/transport/tcp/direct/DirectTcpTransportFactory;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->DEFAULT_TRANSPORT_LAYER_FACTORY:Lcom/hierynomus/smbj/transport/TransportLayerFactory;

    .line 10
    .line 11
    invoke-static {}, Lcom/hierynomus/smbj/SmbConfig;->builder()Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    invoke-virtual {v0, v2, v3, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-wide/16 v2, 0x5

    .line 24
    .line 25
    invoke-virtual {v0, v2, v3, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withSoTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-wide/16 v2, 0xa

    .line 30
    .line 31
    invoke-virtual {v0, v2, v3, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withReadTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withMultiProtocolNegotiate(Z)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/high16 v1, 0xa00000

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withReadBufferSize(I)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withBufferSize(I)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withDfsEnabled(Z)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withSigningRequired(Z)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Lcom/hierynomus/smbj/SmbConfig$Builder;->build()Lcom/hierynomus/smbj/SmbConfig;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->smbConfig:Lcom/hierynomus/smbj/SmbConfig;

    .line 64
    .line 65
    new-instance v0, Lcom/hierynomus/smbj/SMBClient;

    .line 66
    .line 67
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->smbConfig:Lcom/hierynomus/smbj/SmbConfig;

    .line 68
    .line 69
    invoke-direct {v0, v1}, Lcom/hierynomus/smbj/SMBClient;-><init>(Lcom/hierynomus/smbj/SmbConfig;)V

    .line 70
    .line 71
    .line 72
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->smbClient:Lcom/hierynomus/smbj/SMBClient;

    .line 73
    .line 74
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 75
    .line 76
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->sessionMap:Ljava/util/Map;

    .line 80
    .line 81
    return-void
.end method

.method private getSession(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;I)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->getSession(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;IZ)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;

    move-result-object p1

    return-object p1
.end method

.method private getSession(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;IZ)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;
    .locals 5

    const/4 v0, 0x0

    if-gtz p2, :cond_0

    return-object v0

    :cond_0
    if-eqz p3, :cond_2

    .line 2
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->sessionMap:Ljava/util/Map;

    iget-object v2, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->serverIp:Ljava/lang/String;

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;

    if-eqz v1, :cond_2

    .line 3
    invoke-virtual {v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->isClosed()Z

    move-result v2

    if-nez v2, :cond_2

    .line 4
    invoke-virtual {v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->getSession()Ljava/lang/Object;

    move-result-object p1

    instance-of p1, p1, Lcom/hierynomus/smbj/session/Session;

    if-eqz p1, :cond_1

    invoke-virtual {v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->getSession()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hierynomus/smbj/session/Session;

    invoke-virtual {p1}, Lcom/hierynomus/smbj/session/Session;->getSessionId()J

    :cond_1
    return-object v1

    .line 5
    :cond_2
    new-instance v1, Lcom/hierynomus/smbj/auth/AuthenticationContext;

    iget-object v2, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->serverUserName:Ljava/lang/String;

    iget-object v3, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->serverPassword:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->toCharArray()[C

    move-result-object v3

    iget-object v4, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->domain:Ljava/lang/String;

    invoke-direct {v1, v2, v3, v4}, Lcom/hierynomus/smbj/auth/AuthenticationContext;-><init>(Ljava/lang/String;[CLjava/lang/String;)V

    .line 6
    :try_start_0
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->smbClient:Lcom/hierynomus/smbj/SMBClient;

    if-nez v2, :cond_3

    .line 7
    new-instance v2, Lcom/hierynomus/smbj/SMBClient;

    iget-object v3, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->smbConfig:Lcom/hierynomus/smbj/SmbConfig;

    invoke-direct {v2, v3}, Lcom/hierynomus/smbj/SMBClient;-><init>(Lcom/hierynomus/smbj/SmbConfig;)V

    iput-object v2, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->smbClient:Lcom/hierynomus/smbj/SMBClient;

    goto :goto_0

    :catch_0
    move-exception v1

    goto :goto_1

    .line 8
    :cond_3
    :goto_0
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->smbClient:Lcom/hierynomus/smbj/SMBClient;

    iget-object v3, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->serverIp:Ljava/lang/String;

    iget-object v4, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->serverPort:Ljava/lang/String;

    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v4

    invoke-virtual {v2, v3, v4}, Lcom/hierynomus/smbj/SMBClient;->connect(Ljava/lang/String;I)Lcom/hierynomus/smbj/connection/Connection;

    move-result-object v0

    .line 9
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/connection/Connection;->authenticate(Lcom/hierynomus/smbj/auth/AuthenticationContext;)Lcom/hierynomus/smbj/session/Session;

    move-result-object v1

    .line 10
    new-instance v2, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;

    invoke-direct {v2, v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;-><init>(Ljava/lang/Object;)V

    .line 11
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->sessionMap:Ljava/util/Map;

    iget-object v3, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->serverIp:Ljava/lang/String;

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v2

    .line 12
    :goto_1
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "err:"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v1}, Lcom/hiby/music/sdk/util/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    const/4 v1, 0x1

    if-eqz v0, :cond_4

    .line 13
    :try_start_1
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/connection/Connection;->close(Z)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_1
    move-exception v0

    .line 14
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 15
    :cond_4
    :goto_2
    invoke-virtual {p0}, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->release()V

    sub-int/2addr p2, v1

    .line 16
    invoke-direct {p0, p1, p2, p3}, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->getSession(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;IZ)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;

    move-result-object p1

    return-object p1
.end method

.method private openImpl(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;I)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-gez p2, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->release()V

    .line 5
    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v1, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->uri:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->lastUri:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    :try_start_0
    invoke-direct {p0, p1, p2, v1}, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->getSession(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;IZ)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_5

    .line 18
    .line 19
    invoke-virtual {v2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->isClosed()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    goto/16 :goto_0

    .line 26
    .line 27
    :cond_1
    invoke-virtual {v2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->getSession()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Lcom/hierynomus/smbj/session/Session;

    .line 32
    .line 33
    invoke-virtual {v3}, Lcom/hierynomus/smbj/session/Session;->getConnection()Lcom/hierynomus/smbj/connection/Connection;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v4}, Lcom/hierynomus/smbj/connection/Connection;->isConnected()Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-nez v4, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->release()V

    .line 44
    .line 45
    .line 46
    sub-int/2addr p2, v1

    .line 47
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->openImpl(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;I)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1

    .line 52
    :catch_0
    move-exception p1

    .line 53
    goto/16 :goto_1

    .line 54
    .line 55
    :cond_2
    iget-object p2, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->diskShare:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v3, p2}, Lcom/hierynomus/smbj/session/Session;->connectShare(Ljava/lang/String;)Lcom/hierynomus/smbj/share/Share;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    move-object v3, p2

    .line 62
    check-cast v3, Lcom/hierynomus/smbj/share/DiskShare;

    .line 63
    .line 64
    invoke-virtual {v3}, Lcom/hierynomus/smbj/share/Share;->isConnected()Z

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    if-eqz p2, :cond_4

    .line 69
    .line 70
    iget-object p2, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->fileName:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {v3, p2}, Lcom/hierynomus/smbj/share/DiskShare;->fileExists(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-nez p2, :cond_3

    .line 77
    .line 78
    return-object v0

    .line 79
    :cond_3
    new-instance v9, Ljava/util/HashSet;

    .line 80
    .line 81
    invoke-direct {v9}, Ljava/util/HashSet;-><init>()V

    .line 82
    .line 83
    .line 84
    sget-object p2, Lcom/hierynomus/mssmb2/SMB2CreateOptions;->FILE_RANDOM_ACCESS:Lcom/hierynomus/mssmb2/SMB2CreateOptions;

    .line 85
    .line 86
    invoke-interface {v9, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    iget-object v4, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->fileName:Ljava/lang/String;

    .line 90
    .line 91
    sget-object p2, Lcom/hierynomus/msdtyp/AccessMask;->FILE_READ_DATA:Lcom/hierynomus/msdtyp/AccessMask;

    .line 92
    .line 93
    invoke-static {p2}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    sget-object v7, Lcom/hierynomus/mssmb2/SMB2ShareAccess;->ALL:Ljava/util/Set;

    .line 98
    .line 99
    sget-object v8, Lcom/hierynomus/mssmb2/SMB2CreateDisposition;->FILE_OPEN:Lcom/hierynomus/mssmb2/SMB2CreateDisposition;

    .line 100
    .line 101
    const/4 v6, 0x0

    .line 102
    invoke-virtual/range {v3 .. v9}, Lcom/hierynomus/smbj/share/DiskShare;->openFile(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Lcom/hierynomus/mssmb2/SMB2CreateDisposition;Ljava/util/Set;)Lcom/hierynomus/smbj/share/File;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    const-class v0, Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;

    .line 107
    .line 108
    invoke-virtual {p2, v0}, Lcom/hierynomus/smbj/share/DiskEntry;->getFileInformation(Ljava/lang/Class;)Lcom/hierynomus/msfscc/fileinformation/FileQueryableInformation;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;

    .line 113
    .line 114
    new-instance v3, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;

    .line 115
    .line 116
    invoke-direct {v3}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;-><init>()V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v3, p2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setFile(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    new-instance v4, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;

    .line 123
    .line 124
    invoke-virtual {v0}, Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;->getEndOfFile()J

    .line 125
    .line 126
    .line 127
    move-result-wide v5

    .line 128
    invoke-direct {v4, v5, v6, p2}, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;-><init>(JLcom/hierynomus/smbj/share/File;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v3, v4}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setInputStream(Ljava/io/InputStream;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0}, Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;->getEndOfFile()J

    .line 135
    .line 136
    .line 137
    move-result-wide v4

    .line 138
    invoke-virtual {v3, v4, v5}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setLength(J)V

    .line 139
    .line 140
    .line 141
    iget-object p2, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->fileName:Ljava/lang/String;

    .line 142
    .line 143
    const-string v0, "/"

    .line 144
    .line 145
    invoke-virtual {p2, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    add-int/2addr v0, v1

    .line 150
    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    invoke-virtual {v3, p2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setName(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    iget-object p1, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->uri:Ljava/lang/String;

    .line 158
    .line 159
    invoke-virtual {v3, p1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setSourceUri(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v3, v2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setSessionV2(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;)V

    .line 163
    .line 164
    .line 165
    return-object v3

    .line 166
    :cond_4
    new-instance p1, Ljava/lang/Exception;

    .line 167
    .line 168
    const-string p2, "!diskShare.isConnected()"

    .line 169
    .line 170
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw p1

    .line 174
    :cond_5
    :goto_0
    invoke-virtual {p0}, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->release()V

    .line 175
    .line 176
    .line 177
    sub-int/2addr p2, v1

    .line 178
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->openImpl(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;I)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;

    .line 179
    .line 180
    .line 181
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 182
    return-object p1

    .line 183
    :goto_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 184
    .line 185
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 186
    .line 187
    .line 188
    const-string v0, "err:"

    .line 189
    .line 190
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p2

    .line 204
    invoke-static {p2}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p0}, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->release()V

    .line 208
    .line 209
    .line 210
    throw p1
.end method

.method private removeSession(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->sessionMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->isClosed()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->getSession()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/hierynomus/smbj/session/Session;

    .line 22
    .line 23
    :try_start_0
    invoke-virtual {v1}, Lcom/hierynomus/smbj/session/Session;->close()V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->setClosed(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception v0

    .line 32
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->sessionMap:Ljava/util/Map;

    .line 36
    .line 37
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method


# virtual methods
.method public close()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->closeAllSessions()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public closeAllSessions()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->sessionMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->isClosed()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    :try_start_0
    invoke-virtual {v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->getSession()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    instance-of v3, v2, Lcom/hierynomus/smbj/session/Session;

    .line 35
    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    check-cast v2, Lcom/hierynomus/smbj/session/Session;

    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/hierynomus/smbj/session/Session;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catchall_0
    move-exception v2

    .line 45
    new-instance v3, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v4, "err:"

    .line 51
    .line 52
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-static {v2}, Lcom/hiby/music/sdk/util/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-static {v2}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    :goto_1
    const/4 v2, 0x1

    .line 70
    invoke-virtual {v1, v2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->setClosed(Z)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->sessionMap:Ljava/util/Map;

    .line 75
    .line 76
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public open(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;I)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->openImpl(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;I)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public release()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->closeAllSessions()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->smbClient:Lcom/hierynomus/smbj/SMBClient;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    :try_start_0
    invoke-virtual {v0}, Lcom/hierynomus/smbj/SMBClient;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v2, "err:"

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 38
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;->smbClient:Lcom/hierynomus/smbj/SMBClient;

    .line 39
    .line 40
    return-void
.end method
