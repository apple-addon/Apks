.class public Lcom/hierynomus/smbj/session/Session;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# static fields
.field private static final logger:Lorg/slf4j/Logger;


# instance fields
.field private anonymous:Z

.field private bus:Lcom/hierynomus/smbj/event/SMBEventBus;

.field private connection:Lcom/hierynomus/smbj/connection/Connection;

.field private encryptData:Z

.field private guest:Z

.field private nestedSessions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hierynomus/smbj/session/Session;",
            ">;"
        }
    .end annotation
.end field

.field private packetSignatory:Lcom/hierynomus/smbj/session/PacketSignatory;

.field private final pathResolver:Lcom/hierynomus/smbj/paths/PathResolver;

.field private sessionId:J

.field private signingRequired:Z

.field private treeConnectTable:Lcom/hierynomus/smbj/session/TreeConnectTable;

.field private userCredentials:Lcom/hierynomus/smbj/auth/AuthenticationContext;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/hierynomus/smbj/session/Session;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hierynomus/smbj/session/Session;->logger:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/hierynomus/smbj/connection/Connection;Lcom/hierynomus/smbj/auth/AuthenticationContext;Lcom/hierynomus/smbj/event/SMBEventBus;Lcom/hierynomus/smbj/paths/PathResolver;Lcom/hierynomus/security/SecurityProvider;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/hierynomus/smbj/session/TreeConnectTable;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/hierynomus/smbj/session/TreeConnectTable;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/hierynomus/smbj/session/Session;->treeConnectTable:Lcom/hierynomus/smbj/session/TreeConnectTable;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/hierynomus/smbj/session/Session;->nestedSessions:Ljava/util/List;

    .line 17
    .line 18
    iput-object p1, p0, Lcom/hierynomus/smbj/session/Session;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 19
    .line 20
    iput-object p2, p0, Lcom/hierynomus/smbj/session/Session;->userCredentials:Lcom/hierynomus/smbj/auth/AuthenticationContext;

    .line 21
    .line 22
    iput-object p3, p0, Lcom/hierynomus/smbj/session/Session;->bus:Lcom/hierynomus/smbj/event/SMBEventBus;

    .line 23
    .line 24
    iput-object p4, p0, Lcom/hierynomus/smbj/session/Session;->pathResolver:Lcom/hierynomus/smbj/paths/PathResolver;

    .line 25
    .line 26
    new-instance p2, Lcom/hierynomus/smbj/session/PacketSignatory;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/hierynomus/smbj/connection/Connection;->getNegotiatedProtocol()Lcom/hierynomus/smbj/connection/NegotiatedProtocol;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Lcom/hierynomus/smbj/connection/NegotiatedProtocol;->getDialect()Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-direct {p2, p1, p5}, Lcom/hierynomus/smbj/session/PacketSignatory;-><init>(Lcom/hierynomus/mssmb2/SMB2Dialect;Lcom/hierynomus/security/SecurityProvider;)V

    .line 37
    .line 38
    .line 39
    iput-object p2, p0, Lcom/hierynomus/smbj/session/Session;->packetSignatory:Lcom/hierynomus/smbj/session/PacketSignatory;

    .line 40
    .line 41
    if-eqz p3, :cond_0

    .line 42
    .line 43
    invoke-virtual {p3, p0}, Lcom/hierynomus/smbj/event/SMBEventBus;->subscribe(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method

.method private connectTree(Ljava/lang/String;)Lcom/hierynomus/smbj/share/Share;
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/Session;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/Connection;->getRemoteHostname()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v10, Lcom/hierynomus/smbj/common/SmbPath;

    .line 8
    .line 9
    invoke-direct {v10, v0, p1}, Lcom/hierynomus/smbj/common/SmbPath;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object p1, Lcom/hierynomus/smbj/session/Session;->logger:Lorg/slf4j/Logger;

    .line 13
    .line 14
    iget-wide v0, p0, Lcom/hierynomus/smbj/session/Session;->sessionId:J

    .line 15
    .line 16
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "Connecting to {} on session {}"

    .line 21
    .line 22
    invoke-interface {p1, v1, v10, v0}, Lorg/slf4j/Logger;->info(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :try_start_0
    new-instance v0, Lcom/hierynomus/mssmb2/messages/SMB2TreeConnectRequest;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/hierynomus/smbj/session/Session;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/hierynomus/smbj/connection/Connection;->getNegotiatedProtocol()Lcom/hierynomus/smbj/connection/NegotiatedProtocol;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Lcom/hierynomus/smbj/connection/NegotiatedProtocol;->getDialect()Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-wide v2, p0, Lcom/hierynomus/smbj/session/Session;->sessionId:J

    .line 38
    .line 39
    invoke-direct {v0, v1, v10, v2, v3}, Lcom/hierynomus/mssmb2/messages/SMB2TreeConnectRequest;-><init>(Lcom/hierynomus/mssmb2/SMB2Dialect;Lcom/hierynomus/smbj/common/SmbPath;J)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 47
    .line 48
    const/16 v2, 0x100

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Lcom/hierynomus/mssmb2/SMB2Header;->setCreditRequest(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v0}, Lcom/hierynomus/smbj/session/Session;->send(Lcom/hierynomus/mssmb2/SMB2Packet;)Ljava/util/concurrent/Future;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v1, p0, Lcom/hierynomus/smbj/session/Session;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/hierynomus/smbj/connection/Connection;->getConfig()Lcom/hierynomus/smbj/SmbConfig;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v1}, Lcom/hierynomus/smbj/SmbConfig;->getTransactTimeout()J

    .line 64
    .line 65
    .line 66
    move-result-wide v1

    .line 67
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 68
    .line 69
    sget-object v4, Lcom/hierynomus/protocol/transport/TransportException;->Wrapper:Lcom/hierynomus/protocol/commons/concurrent/ExceptionWrapper;

    .line 70
    .line 71
    invoke-static {v0, v1, v2, v3, v4}, Lcom/hierynomus/protocol/commons/concurrent/Futures;->get(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;Lcom/hierynomus/protocol/commons/concurrent/ExceptionWrapper;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Lcom/hierynomus/mssmb2/messages/SMB2TreeConnectResponse;
    :try_end_0
    .catch Lcom/hierynomus/protocol/transport/TransportException; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    .line 77
    :try_start_1
    iget-object v1, p0, Lcom/hierynomus/smbj/session/Session;->pathResolver:Lcom/hierynomus/smbj/paths/PathResolver;

    .line 78
    .line 79
    invoke-interface {v1, p0, v0, v10}, Lcom/hierynomus/smbj/paths/PathResolver;->resolve(Lcom/hierynomus/smbj/session/Session;Lcom/hierynomus/mssmb2/SMB2Packet;Lcom/hierynomus/smbj/common/SmbPath;)Lcom/hierynomus/smbj/common/SmbPath;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v1, v10}, Lcom/hierynomus/smbj/common/SmbPath;->isOnSameHost(Lcom/hierynomus/smbj/common/SmbPath;)Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-nez v2, :cond_0

    .line 88
    .line 89
    const-string v2, "Re-routing the connection to host {}"

    .line 90
    .line 91
    invoke-virtual {v1}, Lcom/hierynomus/smbj/common/SmbPath;->getHostname()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-interface {p1, v2, v3}, Lorg/slf4j/Logger;->info(Ljava/lang/String;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v1}, Lcom/hierynomus/smbj/session/Session;->buildNestedSession(Lcom/hierynomus/smbj/common/SmbPath;)Lcom/hierynomus/smbj/session/Session;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    goto :goto_0

    .line 103
    :catch_0
    move-exception p1

    .line 104
    goto/16 :goto_2

    .line 105
    .line 106
    :cond_0
    move-object p1, p0

    .line 107
    :goto_0
    invoke-virtual {v1, v10}, Lcom/hierynomus/smbj/common/SmbPath;->isOnSameShare(Lcom/hierynomus/smbj/common/SmbPath;)Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    if-nez v2, :cond_1

    .line 112
    .line 113
    invoke-virtual {v1}, Lcom/hierynomus/smbj/common/SmbPath;->getShareName()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {p1, v1}, Lcom/hierynomus/smbj/session/Session;->connectShare(Ljava/lang/String;)Lcom/hierynomus/smbj/share/Share;

    .line 118
    .line 119
    .line 120
    move-result-object p1
    :try_end_1
    .catch Lcom/hierynomus/smbj/paths/PathResolveException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lcom/hierynomus/protocol/transport/TransportException; {:try_start_1 .. :try_end_1} :catch_0

    .line 121
    return-object p1

    .line 122
    :catch_1
    :cond_1
    :try_start_2
    invoke-virtual {v0}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    check-cast p1, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 127
    .line 128
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/SMB2Header;->getStatusCode()J

    .line 129
    .line 130
    .line 131
    move-result-wide v1

    .line 132
    invoke-static {v1, v2}, Lcom/hierynomus/mserref/NtStatus;->isError(J)Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-nez p1, :cond_6

    .line 137
    .line 138
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/messages/SMB2TreeConnectResponse;->getCapabilities()Ljava/util/Set;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    sget-object v1, Lcom/hierynomus/mssmb2/SMB2ShareCapabilities;->SMB2_SHARE_CAP_ASYMMETRIC:Lcom/hierynomus/mssmb2/SMB2ShareCapabilities;

    .line 143
    .line 144
    invoke-interface {p1, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    if-nez p1, :cond_5

    .line 149
    .line 150
    invoke-virtual {v0}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    check-cast p1, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 155
    .line 156
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/SMB2Header;->getTreeId()J

    .line 157
    .line 158
    .line 159
    move-result-wide v2

    .line 160
    new-instance p1, Lcom/hierynomus/smbj/share/TreeConnect;

    .line 161
    .line 162
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/messages/SMB2TreeConnectResponse;->getCapabilities()Ljava/util/Set;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    iget-object v7, p0, Lcom/hierynomus/smbj/session/Session;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 167
    .line 168
    iget-object v8, p0, Lcom/hierynomus/smbj/session/Session;->bus:Lcom/hierynomus/smbj/event/SMBEventBus;

    .line 169
    .line 170
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/messages/SMB2TreeConnectResponse;->getMaximalAccess()Ljava/util/Set;

    .line 171
    .line 172
    .line 173
    move-result-object v9

    .line 174
    move-object v1, p1

    .line 175
    move-object v4, v10

    .line 176
    move-object v5, p0

    .line 177
    invoke-direct/range {v1 .. v9}, Lcom/hierynomus/smbj/share/TreeConnect;-><init>(JLcom/hierynomus/smbj/common/SmbPath;Lcom/hierynomus/smbj/session/Session;Ljava/util/Set;Lcom/hierynomus/smbj/connection/Connection;Lcom/hierynomus/smbj/event/SMBEventBus;Ljava/util/Set;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/messages/SMB2TreeConnectResponse;->isDiskShare()Z

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    if-eqz v1, :cond_2

    .line 185
    .line 186
    new-instance v0, Lcom/hierynomus/smbj/share/DiskShare;

    .line 187
    .line 188
    iget-object v1, p0, Lcom/hierynomus/smbj/session/Session;->pathResolver:Lcom/hierynomus/smbj/paths/PathResolver;

    .line 189
    .line 190
    invoke-direct {v0, v10, p1, v1}, Lcom/hierynomus/smbj/share/DiskShare;-><init>(Lcom/hierynomus/smbj/common/SmbPath;Lcom/hierynomus/smbj/share/TreeConnect;Lcom/hierynomus/smbj/paths/PathResolver;)V

    .line 191
    .line 192
    .line 193
    goto :goto_1

    .line 194
    :cond_2
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/messages/SMB2TreeConnectResponse;->isNamedPipe()Z

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    if-eqz v1, :cond_3

    .line 199
    .line 200
    new-instance v0, Lcom/hierynomus/smbj/share/PipeShare;

    .line 201
    .line 202
    invoke-direct {v0, v10, p1}, Lcom/hierynomus/smbj/share/PipeShare;-><init>(Lcom/hierynomus/smbj/common/SmbPath;Lcom/hierynomus/smbj/share/TreeConnect;)V

    .line 203
    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_3
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/messages/SMB2TreeConnectResponse;->isPrinterShare()Z

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    if-eqz v0, :cond_4

    .line 211
    .line 212
    new-instance v0, Lcom/hierynomus/smbj/share/PrinterShare;

    .line 213
    .line 214
    invoke-direct {v0, v10, p1}, Lcom/hierynomus/smbj/share/PrinterShare;-><init>(Lcom/hierynomus/smbj/common/SmbPath;Lcom/hierynomus/smbj/share/TreeConnect;)V

    .line 215
    .line 216
    .line 217
    :goto_1
    iget-object p1, p0, Lcom/hierynomus/smbj/session/Session;->treeConnectTable:Lcom/hierynomus/smbj/session/TreeConnectTable;

    .line 218
    .line 219
    invoke-virtual {p1, v0}, Lcom/hierynomus/smbj/session/TreeConnectTable;->register(Lcom/hierynomus/smbj/share/Share;)V

    .line 220
    .line 221
    .line 222
    return-object v0

    .line 223
    :cond_4
    new-instance p1, Lcom/hierynomus/smbj/common/SMBRuntimeException;

    .line 224
    .line 225
    const-string v0, "Unknown ShareType returned in the TREE_CONNECT Response"

    .line 226
    .line 227
    invoke-direct {p1, v0}, Lcom/hierynomus/smbj/common/SMBRuntimeException;-><init>(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    throw p1

    .line 231
    :cond_5
    new-instance p1, Lcom/hierynomus/smbj/common/SMBRuntimeException;

    .line 232
    .line 233
    const-string v0, "ASYMMETRIC capability unsupported"

    .line 234
    .line 235
    invoke-direct {p1, v0}, Lcom/hierynomus/smbj/common/SMBRuntimeException;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    throw p1

    .line 239
    :cond_6
    sget-object p1, Lcom/hierynomus/smbj/session/Session;->logger:Lorg/slf4j/Logger;

    .line 240
    .line 241
    invoke-virtual {v0}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    check-cast v1, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 246
    .line 247
    invoke-virtual {v1}, Lcom/hierynomus/mssmb2/SMB2Header;->toString()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    invoke-interface {p1, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    new-instance p1, Lcom/hierynomus/mssmb2/SMBApiException;

    .line 255
    .line 256
    invoke-virtual {v0}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    check-cast v0, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 261
    .line 262
    new-instance v1, Ljava/lang/StringBuilder;

    .line 263
    .line 264
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 265
    .line 266
    .line 267
    const-string v2, "Could not connect to "

    .line 268
    .line 269
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    invoke-direct {p1, v0, v1}, Lcom/hierynomus/mssmb2/SMBApiException;-><init>(Lcom/hierynomus/mssmb2/SMB2Header;Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    throw p1
    :try_end_2
    .catch Lcom/hierynomus/protocol/transport/TransportException; {:try_start_2 .. :try_end_2} :catch_0

    .line 283
    :goto_2
    new-instance v0, Lcom/hierynomus/smbj/common/SMBRuntimeException;

    .line 284
    .line 285
    invoke-direct {v0, p1}, Lcom/hierynomus/smbj/common/SMBRuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 286
    .line 287
    .line 288
    throw v0
.end method

.method private disconnectTree(Lcom/hierynomus/smbj/event/TreeDisconnected;)V
    .locals 5
    .annotation runtime Lpd/d;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/hierynomus/smbj/event/TreeDisconnected;->getSessionId()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/hierynomus/smbj/session/Session;->sessionId:J

    .line 6
    .line 7
    cmp-long v4, v0, v2

    .line 8
    .line 9
    if-nez v4, :cond_0

    .line 10
    .line 11
    sget-object v0, Lcom/hierynomus/smbj/session/Session;->logger:Lorg/slf4j/Logger;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/hierynomus/smbj/event/TreeDisconnected;->getTreeId()J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "Notified of TreeDisconnected <<{}>>"

    .line 22
    .line 23
    invoke-interface {v0, v2, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/hierynomus/smbj/session/Session;->treeConnectTable:Lcom/hierynomus/smbj/session/TreeConnectTable;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/hierynomus/smbj/event/TreeDisconnected;->getTreeId()J

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    invoke-virtual {v0, v1, v2}, Lcom/hierynomus/smbj/session/TreeConnectTable;->closed(J)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method private validateAndSetSigning(Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/Session;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/Connection;->getConfig()Lcom/hierynomus/smbj/SmbConfig;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/hierynomus/smbj/SmbConfig;->isSigningRequired()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lcom/hierynomus/smbj/session/Session;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/hierynomus/smbj/connection/Connection;->getConnectionInfo()Lcom/hierynomus/smbj/connection/ConnectionInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lcom/hierynomus/smbj/connection/ConnectionInfo;->isServerRequiresSigning()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x1

    .line 22
    const/4 v3, 0x0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iput-boolean v3, p0, Lcom/hierynomus/smbj/session/Session;->signingRequired:Z

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    iput-boolean v2, p0, Lcom/hierynomus/smbj/session/Session;->signingRequired:Z

    .line 32
    .line 33
    :goto_1
    iget-boolean v1, p0, Lcom/hierynomus/smbj/session/Session;->anonymous:Z

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    iput-boolean v3, p0, Lcom/hierynomus/smbj/session/Session;->signingRequired:Z

    .line 38
    .line 39
    :cond_2
    iget-boolean v1, p0, Lcom/hierynomus/smbj/session/Session;->guest:Z

    .line 40
    .line 41
    if-eqz v1, :cond_4

    .line 42
    .line 43
    iget-boolean v4, p0, Lcom/hierynomus/smbj/session/Session;->signingRequired:Z

    .line 44
    .line 45
    if-nez v4, :cond_3

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    new-instance p1, Lcom/hierynomus/smbj/session/SMB2GuestSigningRequiredException;

    .line 49
    .line 50
    invoke-direct {p1}, Lcom/hierynomus/smbj/session/SMB2GuestSigningRequiredException;-><init>()V

    .line 51
    .line 52
    .line 53
    throw p1

    .line 54
    :cond_4
    :goto_2
    if-eqz v1, :cond_5

    .line 55
    .line 56
    if-nez v0, :cond_5

    .line 57
    .line 58
    iput-boolean v3, p0, Lcom/hierynomus/smbj/session/Session;->signingRequired:Z

    .line 59
    .line 60
    :cond_5
    iget-object v0, p0, Lcom/hierynomus/smbj/session/Session;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/Connection;->getNegotiatedProtocol()Lcom/hierynomus/smbj/connection/NegotiatedProtocol;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/NegotiatedProtocol;->getDialect()Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/SMB2Dialect;->isSmb3x()Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_6

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;->getSessionFlags()Ljava/util/Set;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    sget-object v0, Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup$SMB2SessionFlags;->SMB2_SESSION_FLAG_ENCRYPT_DATA:Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup$SMB2SessionFlags;

    .line 81
    .line 82
    invoke-interface {p1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_6

    .line 87
    .line 88
    iput-boolean v2, p0, Lcom/hierynomus/smbj/session/Session;->encryptData:Z

    .line 89
    .line 90
    iput-boolean v3, p0, Lcom/hierynomus/smbj/session/Session;->signingRequired:Z

    .line 91
    .line 92
    :cond_6
    return-void
.end method


# virtual methods
.method public buildNestedSession(Lcom/hierynomus/smbj/common/SmbPath;)Lcom/hierynomus/smbj/session/Session;
    .locals 7

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/hierynomus/smbj/session/Session;->getConnection()Lcom/hierynomus/smbj/connection/Connection;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/Connection;->getClient()Lcom/hierynomus/smbj/SMBClient;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Lcom/hierynomus/smbj/common/SmbPath;->getHostname()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SMBClient;->connect(Ljava/lang/String;)Lcom/hierynomus/smbj/connection/Connection;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0}, Lcom/hierynomus/smbj/session/Session;->getAuthenticationContext()Lcom/hierynomus/smbj/auth/AuthenticationContext;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/connection/Connection;->authenticate(Lcom/hierynomus/smbj/auth/AuthenticationContext;)Lcom/hierynomus/smbj/session/Session;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/hierynomus/smbj/session/Session;->nestedSessions:Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    return-object v0

    .line 31
    :catch_0
    move-exception v0

    .line 32
    move-object v6, v0

    .line 33
    new-instance v0, Lcom/hierynomus/mssmb2/SMBApiException;

    .line 34
    .line 35
    sget-object v1, Lcom/hierynomus/mserref/NtStatus;->STATUS_OTHER:Lcom/hierynomus/mserref/NtStatus;

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/hierynomus/mserref/NtStatus;->getValue()J

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    sget-object v4, Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;->SMB2_NEGOTIATE:Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;

    .line 42
    .line 43
    new-instance v1, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    const-string v5, "Could not connect to DFS root "

    .line 49
    .line 50
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    move-object v1, v0

    .line 61
    invoke-direct/range {v1 .. v6}, Lcom/hierynomus/mssmb2/SMBApiException;-><init>(JLcom/hierynomus/mssmb2/SMB2MessageCommandCode;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    throw v0
.end method

.method public close()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/hierynomus/smbj/session/Session;->logoff()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public connectShare(Ljava/lang/String;)Lcom/hierynomus/smbj/share/Share;
    .locals 4

    .line 1
    const-string v0, "\\"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/hierynomus/smbj/session/Session;->treeConnectTable:Lcom/hierynomus/smbj/session/TreeConnectTable;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/hierynomus/smbj/session/TreeConnectTable;->getTreeConnect(Ljava/lang/String;)Lcom/hierynomus/smbj/share/Share;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    sget-object v1, Lcom/hierynomus/smbj/session/Session;->logger:Lorg/slf4j/Logger;

    .line 18
    .line 19
    const-string v2, "Returning cached Share {} for {}"

    .line 20
    .line 21
    invoke-interface {v1, v2, v0, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_0
    invoke-direct {p0, p1}, Lcom/hierynomus/smbj/session/Session;->connectTree(Ljava/lang/String;)Lcom/hierynomus/smbj/share/Share;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 31
    .line 32
    const-string v1, "Share name (%s) cannot contain \'\\\' characters."

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    new-array v2, v2, [Ljava/lang/Object;

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    aput-object p1, v2, v3

    .line 39
    .line 40
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v0
.end method

.method public getAuthenticationContext()Lcom/hierynomus/smbj/auth/AuthenticationContext;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/Session;->userCredentials:Lcom/hierynomus/smbj/auth/AuthenticationContext;

    .line 2
    .line 3
    return-object v0
.end method

.method public getConnection()Lcom/hierynomus/smbj/connection/Connection;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/Session;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPacketSignatory()Lcom/hierynomus/smbj/session/PacketSignatory;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/Session;->packetSignatory:Lcom/hierynomus/smbj/session/PacketSignatory;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSessionId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/smbj/session/Session;->sessionId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public init(Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;->getSessionFlags()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup$SMB2SessionFlags;->SMB2_SESSION_FLAG_IS_GUEST:Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup$SMB2SessionFlags;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput-boolean v0, p0, Lcom/hierynomus/smbj/session/Session;->guest:Z

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;->getSessionFlags()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup$SMB2SessionFlags;->SMB2_SESSION_FLAG_IS_NULL:Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup$SMB2SessionFlags;

    .line 18
    .line 19
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput-boolean v0, p0, Lcom/hierynomus/smbj/session/Session;->anonymous:Z

    .line 24
    .line 25
    invoke-direct {p0, p1}, Lcom/hierynomus/smbj/session/Session;->validateAndSetSigning(Lcom/hierynomus/mssmb2/messages/SMB2SessionSetup;)V

    .line 26
    .line 27
    .line 28
    iget-boolean p1, p0, Lcom/hierynomus/smbj/session/Session;->guest:Z

    .line 29
    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    iget-boolean p1, p0, Lcom/hierynomus/smbj/session/Session;->anonymous:Z

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    :cond_0
    iget-object p1, p0, Lcom/hierynomus/smbj/session/Session;->packetSignatory:Lcom/hierynomus/smbj/session/PacketSignatory;

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-virtual {p1, v0}, Lcom/hierynomus/smbj/session/PacketSignatory;->init([B)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public isAnonymous()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hierynomus/smbj/session/Session;->anonymous:Z

    .line 2
    .line 3
    return v0
.end method

.method public isGuest()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hierynomus/smbj/session/Session;->guest:Z

    .line 2
    .line 3
    return v0
.end method

.method public isSigningRequired()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hierynomus/smbj/session/Session;->signingRequired:Z

    .line 2
    .line 3
    return v0
.end method

.method public logoff()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/transport/TransportException;
        }
    .end annotation

    .line 1
    :try_start_0
    sget-object v0, Lcom/hierynomus/smbj/session/Session;->logger:Lorg/slf4j/Logger;

    .line 2
    .line 3
    const-string v1, "Logging off session {} from host {}"

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/hierynomus/smbj/session/Session;->sessionId:J

    .line 6
    .line 7
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Lcom/hierynomus/smbj/session/Session;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 12
    .line 13
    invoke-virtual {v3}, Lcom/hierynomus/smbj/connection/Connection;->getRemoteHostname()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-interface {v0, v1, v2, v3}, Lorg/slf4j/Logger;->info(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/hierynomus/smbj/session/Session;->treeConnectTable:Lcom/hierynomus/smbj/session/TreeConnectTable;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/hierynomus/smbj/session/TreeConnectTable;->getOpenTreeConnects()Ljava/util/Collection;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lcom/hierynomus/smbj/share/Share;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    :try_start_1
    invoke-virtual {v1}, Lcom/hierynomus/smbj/share/Share;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    goto/16 :goto_2

    .line 48
    .line 49
    :catch_0
    move-exception v2

    .line 50
    :try_start_2
    sget-object v3, Lcom/hierynomus/smbj/session/Session;->logger:Lorg/slf4j/Logger;

    .line 51
    .line 52
    const-string v4, "Caught exception while closing TreeConnect with id: {}"

    .line 53
    .line 54
    invoke-virtual {v1}, Lcom/hierynomus/smbj/share/Share;->getTreeConnect()Lcom/hierynomus/smbj/share/TreeConnect;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1}, Lcom/hierynomus/smbj/share/TreeConnect;->getTreeId()J

    .line 59
    .line 60
    .line 61
    move-result-wide v5

    .line 62
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-interface {v3, v4, v1, v2}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    iget-object v0, p0, Lcom/hierynomus/smbj/session/Session;->nestedSessions:Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_1

    .line 81
    .line 82
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, Lcom/hierynomus/smbj/session/Session;

    .line 87
    .line 88
    sget-object v2, Lcom/hierynomus/smbj/session/Session;->logger:Lorg/slf4j/Logger;

    .line 89
    .line 90
    const-string v3, "Logging off nested session {} for session {}"

    .line 91
    .line 92
    invoke-virtual {v1}, Lcom/hierynomus/smbj/session/Session;->getSessionId()J

    .line 93
    .line 94
    .line 95
    move-result-wide v4

    .line 96
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    iget-wide v5, p0, Lcom/hierynomus/smbj/session/Session;->sessionId:J

    .line 101
    .line 102
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-interface {v2, v3, v4, v5}, Lorg/slf4j/Logger;->info(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 107
    .line 108
    .line 109
    :try_start_3
    invoke-virtual {v1}, Lcom/hierynomus/smbj/session/Session;->logoff()V
    :try_end_3
    .catch Lcom/hierynomus/protocol/transport/TransportException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :catch_1
    :try_start_4
    sget-object v2, Lcom/hierynomus/smbj/session/Session;->logger:Lorg/slf4j/Logger;

    .line 114
    .line 115
    const-string v3, "Caught exception while logging off nested session {}"

    .line 116
    .line 117
    invoke-virtual {v1}, Lcom/hierynomus/smbj/session/Session;->getSessionId()J

    .line 118
    .line 119
    .line 120
    move-result-wide v4

    .line 121
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-interface {v2, v3, v1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_1
    new-instance v0, Lcom/hierynomus/mssmb2/messages/SMB2Logoff;

    .line 130
    .line 131
    iget-object v1, p0, Lcom/hierynomus/smbj/session/Session;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 132
    .line 133
    invoke-virtual {v1}, Lcom/hierynomus/smbj/connection/Connection;->getNegotiatedProtocol()Lcom/hierynomus/smbj/connection/NegotiatedProtocol;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-virtual {v1}, Lcom/hierynomus/smbj/connection/NegotiatedProtocol;->getDialect()Lcom/hierynomus/mssmb2/SMB2Dialect;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    iget-wide v2, p0, Lcom/hierynomus/smbj/session/Session;->sessionId:J

    .line 142
    .line 143
    invoke-direct {v0, v1, v2, v3}, Lcom/hierynomus/mssmb2/messages/SMB2Logoff;-><init>(Lcom/hierynomus/mssmb2/SMB2Dialect;J)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, v0}, Lcom/hierynomus/smbj/session/Session;->send(Lcom/hierynomus/mssmb2/SMB2Packet;)Ljava/util/concurrent/Future;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    iget-object v1, p0, Lcom/hierynomus/smbj/session/Session;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 151
    .line 152
    invoke-virtual {v1}, Lcom/hierynomus/smbj/connection/Connection;->getConfig()Lcom/hierynomus/smbj/SmbConfig;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {v1}, Lcom/hierynomus/smbj/SmbConfig;->getTransactTimeout()J

    .line 157
    .line 158
    .line 159
    move-result-wide v1

    .line 160
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 161
    .line 162
    sget-object v4, Lcom/hierynomus/protocol/transport/TransportException;->Wrapper:Lcom/hierynomus/protocol/commons/concurrent/ExceptionWrapper;

    .line 163
    .line 164
    invoke-static {v0, v1, v2, v3, v4}, Lcom/hierynomus/protocol/commons/concurrent/Futures;->get(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;Lcom/hierynomus/protocol/commons/concurrent/ExceptionWrapper;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    check-cast v0, Lcom/hierynomus/mssmb2/messages/SMB2Logoff;

    .line 169
    .line 170
    invoke-virtual {v0}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    check-cast v1, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 175
    .line 176
    invoke-virtual {v1}, Lcom/hierynomus/mssmb2/SMB2Header;->getStatusCode()J

    .line 177
    .line 178
    .line 179
    move-result-wide v1

    .line 180
    invoke-static {v1, v2}, Lcom/hierynomus/mserref/NtStatus;->isSuccess(J)Z

    .line 181
    .line 182
    .line 183
    move-result v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 184
    if-eqz v1, :cond_2

    .line 185
    .line 186
    iget-object v0, p0, Lcom/hierynomus/smbj/session/Session;->bus:Lcom/hierynomus/smbj/event/SMBEventBus;

    .line 187
    .line 188
    new-instance v1, Lcom/hierynomus/smbj/event/SessionLoggedOff;

    .line 189
    .line 190
    iget-wide v2, p0, Lcom/hierynomus/smbj/session/Session;->sessionId:J

    .line 191
    .line 192
    invoke-direct {v1, v2, v3}, Lcom/hierynomus/smbj/event/SessionLoggedOff;-><init>(J)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/event/SMBEventBus;->publish(Lcom/hierynomus/smbj/event/SMBEvent;)V

    .line 196
    .line 197
    .line 198
    return-void

    .line 199
    :cond_2
    :try_start_5
    new-instance v1, Lcom/hierynomus/mssmb2/SMBApiException;

    .line 200
    .line 201
    invoke-virtual {v0}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    check-cast v0, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 206
    .line 207
    new-instance v2, Ljava/lang/StringBuilder;

    .line 208
    .line 209
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 210
    .line 211
    .line 212
    const-string v3, "Could not logoff session <<"

    .line 213
    .line 214
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    iget-wide v3, p0, Lcom/hierynomus/smbj/session/Session;->sessionId:J

    .line 218
    .line 219
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    const-string v3, ">>"

    .line 223
    .line 224
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    invoke-direct {v1, v0, v2}, Lcom/hierynomus/mssmb2/SMBApiException;-><init>(Lcom/hierynomus/mssmb2/SMB2Header;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 235
    :goto_2
    iget-object v1, p0, Lcom/hierynomus/smbj/session/Session;->bus:Lcom/hierynomus/smbj/event/SMBEventBus;

    .line 236
    .line 237
    new-instance v2, Lcom/hierynomus/smbj/event/SessionLoggedOff;

    .line 238
    .line 239
    iget-wide v3, p0, Lcom/hierynomus/smbj/session/Session;->sessionId:J

    .line 240
    .line 241
    invoke-direct {v2, v3, v4}, Lcom/hierynomus/smbj/event/SessionLoggedOff;-><init>(J)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v1, v2}, Lcom/hierynomus/smbj/event/SMBEventBus;->publish(Lcom/hierynomus/smbj/event/SMBEvent;)V

    .line 245
    .line 246
    .line 247
    throw v0
.end method

.method public processSendResponse(Lcom/hierynomus/mssmb2/messages/SMB2CreateRequest;)Lcom/hierynomus/mssmb2/SMB2Packet;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/hierynomus/mssmb2/SMB2Packet;",
            ">(",
            "Lcom/hierynomus/mssmb2/messages/SMB2CreateRequest;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/transport/TransportException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/hierynomus/smbj/session/Session;->send(Lcom/hierynomus/mssmb2/SMB2Packet;)Ljava/util/concurrent/Future;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lcom/hierynomus/smbj/common/SMBRuntimeException;->Wrapper:Lcom/hierynomus/protocol/commons/concurrent/ExceptionWrapper;

    .line 6
    .line 7
    invoke-static {p1, v0}, Lcom/hierynomus/protocol/commons/concurrent/Futures;->get(Ljava/util/concurrent/Future;Lcom/hierynomus/protocol/commons/concurrent/ExceptionWrapper;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 12
    .line 13
    return-object p1
.end method

.method public send(Lcom/hierynomus/mssmb2/SMB2Packet;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-boolean v0, p0, Lcom/hierynomus/smbj/session/Session;->signingRequired:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/hierynomus/smbj/session/Session;->packetSignatory:Lcom/hierynomus/smbj/session/PacketSignatory;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/hierynomus/smbj/session/PacketSignatory;->isInitialized()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Lcom/hierynomus/protocol/transport/TransportException;

    .line 15
    .line 16
    const-string v0, "Message signing is required, but no signing key is negotiated"

    .line 17
    .line 18
    invoke-direct {p1, v0}, Lcom/hierynomus/protocol/transport/TransportException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/hierynomus/smbj/session/Session;->connection:Lcom/hierynomus/smbj/connection/Connection;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/hierynomus/smbj/session/Session;->packetSignatory:Lcom/hierynomus/smbj/session/PacketSignatory;

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Lcom/hierynomus/smbj/session/PacketSignatory;->sign(Lcom/hierynomus/mssmb2/SMB2Packet;)Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v0, p1}, Lcom/hierynomus/smbj/connection/Connection;->send(Lcom/hierynomus/mssmb2/SMB2Packet;)Ljava/util/concurrent/Future;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public setSessionId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hierynomus/smbj/session/Session;->sessionId:J

    .line 2
    .line 3
    return-void
.end method

.method public setSigningKey([B)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/Session;->packetSignatory:Lcom/hierynomus/smbj/session/PacketSignatory;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/hierynomus/smbj/session/PacketSignatory;->init([B)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
