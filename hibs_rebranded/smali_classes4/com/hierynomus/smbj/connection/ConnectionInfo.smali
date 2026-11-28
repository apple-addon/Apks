.class public Lcom/hierynomus/smbj/connection/ConnectionInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private cipherId:Ljava/lang/String;

.field private clientCapabilities:Ljava/util/EnumSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/EnumSet<",
            "Lcom/hierynomus/mssmb2/SMB2GlobalCapability;",
            ">;"
        }
    .end annotation
.end field

.field private clientGuid:Ljava/util/UUID;

.field private clientSecurityMode:I

.field private gssNegotiateToken:[B

.field private negotiatedProtocol:Lcom/hierynomus/smbj/connection/NegotiatedProtocol;

.field private netBiosName:Ljava/lang/String;

.field private preauthIntegrityHashId:Ljava/lang/String;

.field private preauthIntegrityHashValue:[B

.field private server:Ljava/lang/String;

.field private serverCapabilities:Ljava/util/EnumSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/EnumSet<",
            "Lcom/hierynomus/mssmb2/SMB2GlobalCapability;",
            ">;"
        }
    .end annotation
.end field

.field private serverGuid:Ljava/util/UUID;

.field private serverName:Ljava/lang/String;

.field private serverSecurityMode:I

.field private timeOffsetMillis:Ljava/lang/Long;

.field private windowsVersion:Lcom/hierynomus/ntlm/messages/WindowsVersion;


# direct methods
.method public constructor <init>(Ljava/util/UUID;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->clientGuid:Ljava/util/UUID;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    new-array p1, p1, [B

    .line 11
    .line 12
    iput-object p1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->gssNegotiateToken:[B

    .line 13
    .line 14
    iput-object p2, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->serverName:Ljava/lang/String;

    .line 15
    .line 16
    sget-object p1, Lcom/hierynomus/mssmb2/SMB2GlobalCapability;->SMB2_GLOBAL_CAP_DFS:Lcom/hierynomus/mssmb2/SMB2GlobalCapability;

    .line 17
    .line 18
    invoke-static {p1}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->clientCapabilities:Ljava/util/EnumSet;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public getClientCapabilities()Ljava/util/EnumSet;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/EnumSet<",
            "Lcom/hierynomus/mssmb2/SMB2GlobalCapability;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->clientCapabilities:Ljava/util/EnumSet;

    .line 2
    .line 3
    return-object v0
.end method

.method public getClientGuid()Ljava/util/UUID;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->clientGuid:Ljava/util/UUID;

    .line 2
    .line 3
    return-object v0
.end method

.method public getGssNegotiateToken()[B
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->gssNegotiateToken:[B

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public getNegotiatedProtocol()Lcom/hierynomus/smbj/connection/NegotiatedProtocol;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->negotiatedProtocol:Lcom/hierynomus/smbj/connection/NegotiatedProtocol;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNetBiosName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->netBiosName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServerGuid()Ljava/util/UUID;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->serverGuid:Ljava/util/UUID;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServerName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->serverName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTimeOffsetMillis()Ljava/lang/Long;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->timeOffsetMillis:Ljava/lang/Long;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWindowsVersion()Lcom/hierynomus/ntlm/messages/WindowsVersion;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->windowsVersion:Lcom/hierynomus/ntlm/messages/WindowsVersion;

    .line 2
    .line 3
    return-object v0
.end method

.method public isServerRequiresSigning()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->serverSecurityMode:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public isServerSigningEnabled()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->serverSecurityMode:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    return v1
.end method

.method public negotiated(Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->getServerGuid()Ljava/util/UUID;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->serverGuid:Ljava/util/UUID;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->getCapabilities()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const-class v2, Lcom/hierynomus/mssmb2/SMB2GlobalCapability;

    .line 12
    .line 13
    invoke-static {v0, v1, v2}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->toEnumSet(JLjava/lang/Class;)Ljava/util/EnumSet;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->serverCapabilities:Ljava/util/EnumSet;

    .line 18
    .line 19
    new-instance v0, Lcom/hierynomus/smbj/connection/NegotiatedProtocol;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->getDialect()Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->getMaxTransactSize()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->getMaxReadSize()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->getMaxWriteSize()I

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->serverCapabilities:Ljava/util/EnumSet;

    .line 38
    .line 39
    sget-object v6, Lcom/hierynomus/mssmb2/SMB2GlobalCapability;->SMB2_GLOBAL_CAP_LARGE_MTU:Lcom/hierynomus/mssmb2/SMB2GlobalCapability;

    .line 40
    .line 41
    invoke-virtual {v1, v6}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    move-object v1, v0

    .line 46
    invoke-direct/range {v1 .. v6}, Lcom/hierynomus/smbj/connection/NegotiatedProtocol;-><init>(Lcom/hierynomus/mssmb2/SMB2Dialect;IIIZ)V

    .line 47
    .line 48
    .line 49
    iput-object v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->negotiatedProtocol:Lcom/hierynomus/smbj/connection/NegotiatedProtocol;

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->getSecurityMode()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    iput v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->serverSecurityMode:I

    .line 56
    .line 57
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/messages/SMB2NegotiateResponse;->getSystemTime()Lcom/hierynomus/msdtyp/FileTime;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Lcom/hierynomus/msdtyp/FileTime;->toEpochMillis()J

    .line 66
    .line 67
    .line 68
    move-result-wide v2

    .line 69
    sub-long/2addr v0, v2

    .line 70
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iput-object p1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->timeOffsetMillis:Ljava/lang/Long;

    .line 75
    .line 76
    return-void
.end method

.method public setNetBiosName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->netBiosName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setWindowsVersion(Lcom/hierynomus/ntlm/messages/WindowsVersion;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->windowsVersion:Lcom/hierynomus/ntlm/messages/WindowsVersion;

    .line 2
    .line 3
    return-void
.end method

.method public supports(Lcom/hierynomus/mssmb2/SMB2GlobalCapability;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->serverCapabilities:Ljava/util/EnumSet;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "ConnectionInfo{\n  serverGuid="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->serverGuid:Ljava/util/UUID;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ",\n  serverName=\'"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->serverName:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, "\',\n  negotiatedProtocol="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->negotiatedProtocol:Lcom/hierynomus/smbj/connection/NegotiatedProtocol;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ",\n  clientGuid="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->clientGuid:Ljava/util/UUID;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, ",\n  clientCapabilities="

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->clientCapabilities:Ljava/util/EnumSet;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v1, ",\n  serverCapabilities="

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->serverCapabilities:Ljava/util/EnumSet;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v1, ",\n  clientSecurityMode="

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget v1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->clientSecurityMode:I

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v1, ",\n  serverSecurityMode="

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    iget v1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->serverSecurityMode:I

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v1, ",\n  server=\'"

    .line 87
    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    iget-object v1, p0, Lcom/hierynomus/smbj/connection/ConnectionInfo;->server:Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string v1, "\'\n"

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const/16 v1, 0x7d

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    return-object v0
.end method
