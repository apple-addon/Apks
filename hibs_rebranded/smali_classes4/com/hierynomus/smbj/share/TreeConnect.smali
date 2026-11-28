.class public Lcom/hierynomus/smbj/share/TreeConnect;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final bus:Lcom/hierynomus/smbj/event/SMBEventBus;

.field private final capabilities:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/hierynomus/mssmb2/SMB2ShareCapabilities;",
            ">;"
        }
    .end annotation
.end field

.field private connection:Lcom/hierynomus/smbj/connection/Connection;

.field private final maximalAccess:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/hierynomus/msdtyp/AccessMask;",
            ">;"
        }
    .end annotation
.end field

.field private session:Lcom/hierynomus/smbj/session/Session;

.field private smbPath:Lcom/hierynomus/smbj/common/SmbPath;

.field private treeId:J


# direct methods
.method public constructor <init>(JLcom/hierynomus/smbj/common/SmbPath;Lcom/hierynomus/smbj/session/Session;Ljava/util/Set;Lcom/hierynomus/smbj/connection/Connection;Lcom/hierynomus/smbj/event/SMBEventBus;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/hierynomus/smbj/common/SmbPath;",
            "Lcom/hierynomus/smbj/session/Session;",
            "Ljava/util/Set<",
            "Lcom/hierynomus/mssmb2/SMB2ShareCapabilities;",
            ">;",
            "Lcom/hierynomus/smbj/connection/Connection;",
            "Lcom/hierynomus/smbj/event/SMBEventBus;",
            "Ljava/util/Set<",
            "Lcom/hierynomus/msdtyp/AccessMask;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/hierynomus/smbj/share/TreeConnect;->treeId:J

    .line 5
    .line 6
    iput-object p3, p0, Lcom/hierynomus/smbj/share/TreeConnect;->smbPath:Lcom/hierynomus/smbj/common/SmbPath;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/hierynomus/smbj/share/TreeConnect;->session:Lcom/hierynomus/smbj/session/Session;

    .line 9
    .line 10
    iput-object p5, p0, Lcom/hierynomus/smbj/share/TreeConnect;->capabilities:Ljava/util/Set;

    .line 11
    .line 12
    iput-object p6, p0, Lcom/hierynomus/smbj/share/TreeConnect;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 13
    .line 14
    iput-object p7, p0, Lcom/hierynomus/smbj/share/TreeConnect;->bus:Lcom/hierynomus/smbj/event/SMBEventBus;

    .line 15
    .line 16
    iput-object p8, p0, Lcom/hierynomus/smbj/share/TreeConnect;->maximalAccess:Ljava/util/Set;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public close()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/transport/TransportException;
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v6, Lcom/hierynomus/mssmb2/messages/SMB2TreeDisconnect;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/hierynomus/smbj/share/TreeConnect;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/Connection;->getNegotiatedProtocol()Lcom/hierynomus/smbj/connection/NegotiatedProtocol;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/NegotiatedProtocol;->getDialect()Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v0, p0, Lcom/hierynomus/smbj/share/TreeConnect;->session:Lcom/hierynomus/smbj/session/Session;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/hierynomus/smbj/session/Session;->getSessionId()J

    .line 16
    .line 17
    .line 18
    move-result-wide v2

    .line 19
    iget-wide v4, p0, Lcom/hierynomus/smbj/share/TreeConnect;->treeId:J

    .line 20
    .line 21
    move-object v0, v6

    .line 22
    invoke-direct/range {v0 .. v5}, Lcom/hierynomus/mssmb2/messages/SMB2TreeDisconnect;-><init>(Lcom/hierynomus/mssmb2/SMB2Dialect;JJ)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/hierynomus/smbj/share/TreeConnect;->session:Lcom/hierynomus/smbj/session/Session;

    .line 26
    .line 27
    invoke-virtual {v0, v6}, Lcom/hierynomus/smbj/session/Session;->send(Lcom/hierynomus/mssmb2/SMB2Packet;)Ljava/util/concurrent/Future;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lcom/hierynomus/smbj/share/TreeConnect;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/hierynomus/smbj/connection/Connection;->getConfig()Lcom/hierynomus/smbj/SmbConfig;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Lcom/hierynomus/smbj/SmbConfig;->getTransactTimeout()J

    .line 38
    .line 39
    .line 40
    move-result-wide v1

    .line 41
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 42
    .line 43
    sget-object v4, Lcom/hierynomus/protocol/transport/TransportException;->Wrapper:Lcom/hierynomus/protocol/commons/concurrent/ExceptionWrapper;

    .line 44
    .line 45
    invoke-static {v0, v1, v2, v3, v4}, Lcom/hierynomus/protocol/commons/concurrent/Futures;->get(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;Lcom/hierynomus/protocol/commons/concurrent/ExceptionWrapper;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 56
    .line 57
    invoke-virtual {v1}, Lcom/hierynomus/mssmb2/SMB2Header;->getStatusCode()J

    .line 58
    .line 59
    .line 60
    move-result-wide v1

    .line 61
    invoke-static {v1, v2}, Lcom/hierynomus/mserref/NtStatus;->isSuccess(J)Z

    .line 62
    .line 63
    .line 64
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    if-eqz v1, :cond_0

    .line 66
    .line 67
    iget-object v0, p0, Lcom/hierynomus/smbj/share/TreeConnect;->bus:Lcom/hierynomus/smbj/event/SMBEventBus;

    .line 68
    .line 69
    new-instance v1, Lcom/hierynomus/smbj/event/TreeDisconnected;

    .line 70
    .line 71
    iget-object v2, p0, Lcom/hierynomus/smbj/share/TreeConnect;->session:Lcom/hierynomus/smbj/session/Session;

    .line 72
    .line 73
    invoke-virtual {v2}, Lcom/hierynomus/smbj/session/Session;->getSessionId()J

    .line 74
    .line 75
    .line 76
    move-result-wide v2

    .line 77
    iget-wide v4, p0, Lcom/hierynomus/smbj/share/TreeConnect;->treeId:J

    .line 78
    .line 79
    invoke-direct {v1, v2, v3, v4, v5}, Lcom/hierynomus/smbj/event/TreeDisconnected;-><init>(JJ)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/event/SMBEventBus;->publish(Lcom/hierynomus/smbj/event/SMBEvent;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_0
    :try_start_1
    new-instance v1, Lcom/hierynomus/mssmb2/SMBApiException;

    .line 87
    .line 88
    invoke-virtual {v0}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 93
    .line 94
    new-instance v2, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    .line 99
    const-string v3, "Error closing connection to "

    .line 100
    .line 101
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    iget-object v3, p0, Lcom/hierynomus/smbj/share/TreeConnect;->smbPath:Lcom/hierynomus/smbj/common/SmbPath;

    .line 105
    .line 106
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-direct {v1, v0, v2}, Lcom/hierynomus/mssmb2/SMBApiException;-><init>(Lcom/hierynomus/mssmb2/SMB2Header;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 117
    :catchall_0
    move-exception v0

    .line 118
    iget-object v1, p0, Lcom/hierynomus/smbj/share/TreeConnect;->bus:Lcom/hierynomus/smbj/event/SMBEventBus;

    .line 119
    .line 120
    new-instance v2, Lcom/hierynomus/smbj/event/TreeDisconnected;

    .line 121
    .line 122
    iget-object v3, p0, Lcom/hierynomus/smbj/share/TreeConnect;->session:Lcom/hierynomus/smbj/session/Session;

    .line 123
    .line 124
    invoke-virtual {v3}, Lcom/hierynomus/smbj/session/Session;->getSessionId()J

    .line 125
    .line 126
    .line 127
    move-result-wide v3

    .line 128
    iget-wide v5, p0, Lcom/hierynomus/smbj/share/TreeConnect;->treeId:J

    .line 129
    .line 130
    invoke-direct {v2, v3, v4, v5, v6}, Lcom/hierynomus/smbj/event/TreeDisconnected;-><init>(JJ)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1, v2}, Lcom/hierynomus/smbj/event/SMBEventBus;->publish(Lcom/hierynomus/smbj/event/SMBEvent;)V

    .line 134
    .line 135
    .line 136
    throw v0
.end method

.method public getConnection()Lcom/hierynomus/smbj/connection/Connection;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/TreeConnect;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMaximalAccess()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/hierynomus/msdtyp/AccessMask;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/TreeConnect;->maximalAccess:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSession()Lcom/hierynomus/smbj/session/Session;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/TreeConnect;->session:Lcom/hierynomus/smbj/session/Session;

    .line 2
    .line 3
    return-object v0
.end method

.method public getShareName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/TreeConnect;->smbPath:Lcom/hierynomus/smbj/common/SmbPath;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hierynomus/smbj/common/SmbPath;->getShareName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getTreeId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/smbj/share/TreeConnect;->treeId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public isCAShare()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/TreeConnect;->capabilities:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, Lcom/hierynomus/mssmb2/SMB2ShareCapabilities;->SMB2_SHARE_CAP_CONTINUOUS_AVAILABILITY:Lcom/hierynomus/mssmb2/SMB2ShareCapabilities;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public isDfsShare()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/TreeConnect;->capabilities:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, Lcom/hierynomus/mssmb2/SMB2ShareCapabilities;->SMB2_SHARE_CAP_DFS:Lcom/hierynomus/mssmb2/SMB2ShareCapabilities;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public isScaleoutShare()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/TreeConnect;->capabilities:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, Lcom/hierynomus/mssmb2/SMB2ShareCapabilities;->SMB2_SHARE_CAP_SCALEOUT:Lcom/hierynomus/mssmb2/SMB2ShareCapabilities;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/smbj/share/TreeConnect;->treeId:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/hierynomus/smbj/share/TreeConnect;->smbPath:Lcom/hierynomus/smbj/common/SmbPath;

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    new-array v2, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    aput-object v0, v2, v3

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    aput-object v1, v2, v0

    .line 17
    .line 18
    const-string v0, "TreeConnect[%s](%s)"

    .line 19
    .line 20
    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method
