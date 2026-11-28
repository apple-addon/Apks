.class public Lcom/hiby/music/sdk/net/smb/SmbSessionFile;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;,
        Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnDownloadCallback;
    }
.end annotation


# static fields
.field public static final TYPE_SMB_PLUGIN_JCIFS:Ljava/lang/String; = "type_smb_plugin_jcifs"

.field public static final TYPE_SMB_PLUGIN_JCIFS_NG:Ljava/lang/String; = "type_smb_plugin_jcifs_ng"

.field public static final TYPE_SMB_PLUGIN_SMBJ_RPC:Ljava/lang/String; = "type_smb_plugin_smbj_rpc"

.field private static final autoCloseablesList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "[",
            "Ljava/lang/AutoCloseable;",
            ">;"
        }
    .end annotation
.end field

.field public static final smbConfig:Lcom/hierynomus/smbj/SmbConfig;


# instance fields
.field private closeables:[Ljava/lang/AutoCloseable;

.field private file:Ljava/lang/Object;

.field private inputStream:Ljava/io/InputStream;

.field private isClosed:Z

.field private length:J

.field private name:Ljava/lang/String;

.field private session:Ljava/lang/Object;

.field private sourceUri:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/hierynomus/smbj/SmbConfig;->builder()Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 6
    .line 7
    const-wide/16 v2, 0xb4

    .line 8
    .line 9
    invoke-virtual {v0, v2, v3, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-wide/16 v2, 0x78

    .line 14
    .line 15
    invoke-virtual {v0, v2, v3, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withSoTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-wide/16 v2, 0x3c

    .line 20
    .line 21
    invoke-virtual {v0, v2, v3, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withReadTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withMultiProtocolNegotiate(Z)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/hierynomus/smbj/SmbConfig$Builder;->build()Lcom/hierynomus/smbj/SmbConfig;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sput-object v0, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->smbConfig:Lcom/hierynomus/smbj/SmbConfig;

    .line 35
    .line 36
    new-instance v0, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->autoCloseablesList:Ljava/util/List;

    .line 42
    .line 43
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;Lcom/hierynomus/smbj/session/Session;Lcom/hiby/music/sdk/net/smb/SmbSessionFile;Ljava/lang/String;JJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p9}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->lambda$openV2$0(Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;Lcom/hierynomus/smbj/session/Session;Lcom/hiby/music/sdk/net/smb/SmbSessionFile;Ljava/lang/String;JJ)V

    return-void
.end method

.method private static addAutoCloseable(Lcom/hiby/music/sdk/net/smb/SmbSessionFile;)V
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-object v0, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->autoCloseablesList:Ljava/util/List;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    iget-object p0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->closeables:[Ljava/lang/AutoCloseable;

    .line 8
    .line 9
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw p0
.end method

.method public static close(Lcom/hiby/music/sdk/net/smb/SmbSessionFile;)V
    .locals 6

    if-nez p0, :cond_0

    return-void

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->closeables:[Ljava/lang/AutoCloseable;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    const/4 v3, 0x1

    if-ge v2, v1, :cond_5

    aget-object v4, v0, v2

    if-eqz v4, :cond_4

    .line 2
    :try_start_0
    instance-of v5, v4, Lcom/hierynomus/smbj/connection/Connection;

    if-eqz v5, :cond_1

    .line 3
    check-cast v4, Lcom/hierynomus/smbj/connection/Connection;

    .line 4
    invoke-virtual {v4}, Lcom/hierynomus/smbj/connection/Connection;->isConnected()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-virtual {v4, v3}, Lcom/hierynomus/smbj/connection/Connection;->close(Z)V

    goto :goto_2

    :catch_0
    move-exception v3

    goto :goto_1

    .line 5
    :cond_1
    instance-of v3, v4, Lcom/hierynomus/smbj/session/Session;

    if-eqz v3, :cond_2

    .line 6
    check-cast v4, Lcom/hierynomus/smbj/session/Session;

    .line 7
    invoke-virtual {v4}, Lcom/hierynomus/smbj/session/Session;->getConnection()Lcom/hierynomus/smbj/connection/Connection;

    move-result-object v3

    if-eqz v3, :cond_4

    invoke-virtual {v4}, Lcom/hierynomus/smbj/session/Session;->getConnection()Lcom/hierynomus/smbj/connection/Connection;

    move-result-object v3

    invoke-virtual {v3}, Lcom/hierynomus/smbj/connection/Connection;->isConnected()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-virtual {v4}, Lcom/hierynomus/smbj/session/Session;->close()V

    goto :goto_2

    .line 8
    :cond_2
    instance-of v3, v4, Lcom/hierynomus/smbj/SMBClient;

    if-eqz v3, :cond_3

    .line 9
    check-cast v4, Lcom/hierynomus/smbj/SMBClient;

    .line 10
    invoke-virtual {v4}, Lcom/hierynomus/smbj/SMBClient;->close()V

    goto :goto_2

    .line 11
    :cond_3
    invoke-interface {v4}, Ljava/lang/AutoCloseable;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 12
    :goto_1
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :cond_4
    :goto_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 13
    :cond_5
    iput-boolean v3, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->isClosed:Z

    return-void
.end method

.method public static close([Ljava/lang/AutoCloseable;)V
    .locals 3

    .line 14
    array-length v0, p0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    aget-object v2, p0, v1

    if-nez v2, :cond_0

    goto :goto_1

    .line 15
    :cond_0
    :try_start_0
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static download(Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnDownloadCallback;)Ljava/lang/String;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p2

    .line 4
    .line 5
    const-string v1, "download"

    .line 6
    .line 7
    const/4 v8, 0x0

    .line 8
    invoke-static {v0, v1, v8}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->open(Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;)Lcom/hiby/music/sdk/net/smb/SmbSessionFile;

    .line 9
    .line 10
    .line 11
    move-result-object v9

    .line 12
    if-nez v9, :cond_1

    .line 13
    .line 14
    if-eqz v7, :cond_0

    .line 15
    .line 16
    new-instance v0, Ljava/io/IOException;

    .line 17
    .line 18
    const-string v1, ""

    .line 19
    .line 20
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v7, v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnDownloadCallback;->onFailed(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-object v8

    .line 27
    :cond_1
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    move-object/from16 v2, p1

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    iget-object v2, v9, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->name:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    new-instance v2, Ljava/io/File;

    .line 47
    .line 48
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    invoke-virtual {v2}, Ljava/io/File;->length()J

    .line 58
    .line 59
    .line 60
    move-result-wide v3

    .line 61
    iget-wide v5, v9, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->length:J

    .line 62
    .line 63
    cmp-long v1, v3, v5

    .line 64
    .line 65
    if-nez v1, :cond_2

    .line 66
    .line 67
    iget-object v0, v9, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->name:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    .line 69
    invoke-static {v9}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->close(Lcom/hiby/music/sdk/net/smb/SmbSessionFile;)V

    .line 70
    .line 71
    .line 72
    return-object v0

    .line 73
    :catchall_0
    move-exception v0

    .line 74
    goto/16 :goto_3

    .line 75
    .line 76
    :catch_0
    move-exception v0

    .line 77
    goto :goto_2

    .line 78
    :cond_2
    :try_start_1
    invoke-virtual {v2}, Ljava/io/File;->length()J

    .line 79
    .line 80
    .line 81
    move-result-wide v3

    .line 82
    invoke-virtual {v2}, Ljava/io/File;->length()J

    .line 83
    .line 84
    .line 85
    move-result-wide v5

    .line 86
    goto :goto_0

    .line 87
    :cond_3
    const-wide/16 v3, 0x0

    .line 88
    .line 89
    move-wide v5, v3

    .line 90
    :goto_0
    invoke-static {}, Lcom/hiby/music/sdk/util/Sys;->getAvailableSize()J

    .line 91
    .line 92
    .line 93
    move-result-wide v10

    .line 94
    iget-wide v12, v9, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->length:J

    .line 95
    .line 96
    sub-long/2addr v12, v5

    .line 97
    cmp-long v1, v10, v12

    .line 98
    .line 99
    if-gez v1, :cond_5

    .line 100
    .line 101
    if-eqz v7, :cond_4

    .line 102
    .line 103
    new-instance v0, Ljava/io/IOException;

    .line 104
    .line 105
    const-string v1, "insufficient disk space!"

    .line 106
    .line 107
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-interface {v7, v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnDownloadCallback;->onFailed(Ljava/lang/Throwable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 111
    .line 112
    .line 113
    :cond_4
    invoke-static {v9}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->close(Lcom/hiby/music/sdk/net/smb/SmbSessionFile;)V

    .line 114
    .line 115
    .line 116
    return-object v8

    .line 117
    :cond_5
    :try_start_2
    invoke-virtual {v9}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->getInputStream()Ljava/io/InputStream;

    .line 118
    .line 119
    .line 120
    move-result-object v10

    .line 121
    invoke-virtual {v10, v3, v4}, Ljava/io/InputStream;->skip(J)J

    .line 122
    .line 123
    .line 124
    const v1, 0xfa00

    .line 125
    .line 126
    .line 127
    new-array v11, v1, [B

    .line 128
    .line 129
    new-instance v12, Ljava/io/FileOutputStream;

    .line 130
    .line 131
    const/4 v1, 0x1

    .line 132
    invoke-direct {v12, v2, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V

    .line 133
    .line 134
    .line 135
    move-wide v13, v5

    .line 136
    :goto_1
    invoke-virtual {v10, v11}, Ljava/io/InputStream;->read([B)I

    .line 137
    .line 138
    .line 139
    move-result v15

    .line 140
    const/4 v1, -0x1

    .line 141
    if-eq v1, v15, :cond_7

    .line 142
    .line 143
    const/4 v1, 0x0

    .line 144
    invoke-virtual {v12, v11, v1, v15}, Ljava/io/FileOutputStream;->write([BII)V

    .line 145
    .line 146
    .line 147
    if-eqz v7, :cond_6

    .line 148
    .line 149
    invoke-virtual {v9}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->getLength()J

    .line 150
    .line 151
    .line 152
    move-result-wide v4

    .line 153
    move-object/from16 v1, p2

    .line 154
    .line 155
    move-wide v2, v13

    .line 156
    move-object/from16 v6, p0

    .line 157
    .line 158
    invoke-interface/range {v1 .. v6}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnDownloadCallback;->onProgress(JJLjava/lang/String;)V

    .line 159
    .line 160
    .line 161
    :cond_6
    int-to-long v1, v15

    .line 162
    add-long/2addr v13, v1

    .line 163
    goto :goto_1

    .line 164
    :cond_7
    invoke-virtual {v12}, Ljava/io/FileOutputStream;->close()V

    .line 165
    .line 166
    .line 167
    if-eqz v7, :cond_8

    .line 168
    .line 169
    iget-object v1, v9, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->name:Ljava/lang/String;

    .line 170
    .line 171
    invoke-interface {v7, v0, v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnDownloadCallback;->onCompleted(Ljava/lang/String;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :cond_8
    iget-object v0, v9, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->name:Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 175
    .line 176
    invoke-static {v9}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->close(Lcom/hiby/music/sdk/net/smb/SmbSessionFile;)V

    .line 177
    .line 178
    .line 179
    return-object v0

    .line 180
    :goto_2
    :try_start_3
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 181
    .line 182
    .line 183
    if-eqz v7, :cond_9

    .line 184
    .line 185
    invoke-interface {v7, v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnDownloadCallback;->onFailed(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 186
    .line 187
    .line 188
    :cond_9
    invoke-static {v9}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->close(Lcom/hiby/music/sdk/net/smb/SmbSessionFile;)V

    .line 189
    .line 190
    .line 191
    return-object v8

    .line 192
    :goto_3
    invoke-static {v9}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->close(Lcom/hiby/music/sdk/net/smb/SmbSessionFile;)V

    .line 193
    .line 194
    .line 195
    throw v0
.end method

.method private static synthetic lambda$openV2$0(Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;Lcom/hierynomus/smbj/session/Session;Lcom/hiby/music/sdk/net/smb/SmbSessionFile;Ljava/lang/String;JJ)V
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    iget-object p1, p1, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileUrl:Ljava/lang/String;

    .line 4
    .line 5
    const-string v0, ""

    .line 6
    .line 7
    invoke-interface {p0, p8, p9, p1, v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;->onRead(JLjava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p2}, Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;->getEndOfFile()J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    cmp-long v0, p8, p0

    .line 15
    .line 16
    if-ltz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p3}, Lcom/hierynomus/smbj/session/Session;->getSessionId()J

    .line 19
    .line 20
    .line 21
    move-result-wide p0

    .line 22
    new-instance p3, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v0, "###numBytes->"

    .line 28
    .line 29
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p3, p6, p7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p6, ",totalBytes->"

    .line 36
    .line 37
    invoke-virtual {p3, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p3, p8, p9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p6, ",fileLength->"

    .line 44
    .line 45
    invoke-virtual {p3, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2}, Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;->getEndOfFile()J

    .line 49
    .line 50
    .line 51
    move-result-wide p6

    .line 52
    invoke-virtual {p3, p6, p7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string p2, ",name->"

    .line 56
    .line 57
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    iget-object p2, p4, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->name:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p2, ",sessionId->"

    .line 66
    .line 67
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p3, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string p0, ",from->"

    .line 74
    .line 75
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p3, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-static {p0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    :cond_1
    return-void
.end method

.method public static open(Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;)Lcom/hiby/music/sdk/net/smb/SmbSessionFile;
    .locals 3

    .line 1
    new-instance v0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;-><init>(Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getUserName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    if-eqz v2, :cond_2

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getPassword()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-string v1, "type_smb_plugin_jcifs"

    .line 21
    .line 22
    iget-object v2, v0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->pluginType:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-static {p0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->openV1(Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/SmbSessionFile;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-static {p0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->addAutoCloseable(Lcom/hiby/music/sdk/net/smb/SmbSessionFile;)V

    .line 35
    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_1
    invoke-static {v0, p1, p2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->openV2(Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;)Lcom/hiby/music/sdk/net/smb/SmbSessionFile;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {p0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->addAutoCloseable(Lcom/hiby/music/sdk/net/smb/SmbSessionFile;)V

    .line 43
    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_2
    :goto_0
    return-object v1
.end method

.method private static openV1(Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/SmbSessionFile;
    .locals 6

    .line 1
    const-string v0, "smb proxy"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileV1;->open(Ljava/lang/String;Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/SmbSessionFileV1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-object v1

    .line 11
    :cond_0
    :try_start_0
    new-instance v2, Ljava/io/BufferedInputStream;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileV1;->getSmbFile()LLb/P;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v3}, LLb/P;->getInputStream()Ljava/io/InputStream;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const v4, 0xfa00

    .line 22
    .line 23
    .line 24
    invoke-direct {v2, v3, v4}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    .line 25
    .line 26
    .line 27
    new-instance v3, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;

    .line 28
    .line 29
    invoke-direct {v3}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v2, v3, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->inputStream:Ljava/io/InputStream;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileV1;->getSmbFile()LLb/P;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v4}, LLb/P;->length()J

    .line 39
    .line 40
    .line 41
    move-result-wide v4

    .line 42
    iput-wide v4, v3, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->length:J

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileV1;->getSmbFile()LLb/P;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v4}, LLb/P;->getName()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    iput-object v4, v3, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->name:Ljava/lang/String;

    .line 53
    .line 54
    iput-object p0, v3, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->sourceUri:Ljava/lang/String;

    .line 55
    .line 56
    const/4 p0, 0x2

    .line 57
    new-array p0, p0, [Ljava/lang/AutoCloseable;

    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    aput-object v2, p0, v4

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileV1;->getSmbFile()LLb/P;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const/4 v2, 0x1

    .line 67
    aput-object v0, p0, v2

    .line 68
    .line 69
    iput-object p0, v3, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->closeables:[Ljava/lang/AutoCloseable;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 70
    .line 71
    return-object v3

    .line 72
    :catch_0
    move-exception p0

    .line 73
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    return-object v1
.end method

.method private static openV2(Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;)Lcom/hiby/music/sdk/net/smb/SmbSessionFile;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v8, 0x2

    .line 4
    const/4 v9, 0x1

    .line 5
    const/4 v10, 0x0

    .line 6
    const/4 v11, 0x3

    .line 7
    const-string v12, "###err -> "

    .line 8
    .line 9
    const/4 v13, 0x0

    .line 10
    :try_start_0
    new-instance v1, Lcom/hierynomus/smbj/auth/AuthenticationContext;

    .line 11
    .line 12
    invoke-virtual/range {p0 .. p0}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getUserName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual/range {p0 .. p0}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getPassword()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3}, Ljava/lang/String;->toCharArray()[C

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    iget-object v4, v0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDomain:Ljava/lang/String;

    .line 25
    .line 26
    invoke-direct {v1, v2, v3, v4}, Lcom/hierynomus/smbj/auth/AuthenticationContext;-><init>(Ljava/lang/String;[CLjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance v14, Lcom/hierynomus/smbj/SMBClient;

    .line 30
    .line 31
    sget-object v2, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->smbConfig:Lcom/hierynomus/smbj/SmbConfig;

    .line 32
    .line 33
    invoke-direct {v14, v2}, Lcom/hierynomus/smbj/SMBClient;-><init>(Lcom/hierynomus/smbj/SmbConfig;)V

    .line 34
    .line 35
    .line 36
    iget-object v2, v0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mIpAddress:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {v2}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getIpFromHostname(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual/range {p0 .. p0}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getPort()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    invoke-virtual {v14, v2, v3}, Lcom/hierynomus/smbj/SMBClient;->connect(Ljava/lang/String;I)Lcom/hierynomus/smbj/connection/Connection;

    .line 47
    .line 48
    .line 49
    move-result-object v15

    .line 50
    invoke-virtual {v15, v1}, Lcom/hierynomus/smbj/connection/Connection;->authenticate(Lcom/hierynomus/smbj/auth/AuthenticationContext;)Lcom/hierynomus/smbj/session/Session;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    iget-object v1, v0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDiskShareName:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v7, v1}, Lcom/hierynomus/smbj/session/Session;->connectShare(Ljava/lang/String;)Lcom/hierynomus/smbj/share/Share;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Lcom/hierynomus/smbj/share/DiskShare;

    .line 61
    .line 62
    iget-object v2, v0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileName:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v1, v2}, Lcom/hierynomus/smbj/share/DiskShare;->fileExists(Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-nez v3, :cond_0

    .line 69
    .line 70
    new-array v0, v11, [Ljava/lang/AutoCloseable;

    .line 71
    .line 72
    aput-object v15, v0, v10

    .line 73
    .line 74
    aput-object v7, v0, v9

    .line 75
    .line 76
    aput-object v14, v0, v8

    .line 77
    .line 78
    invoke-static {v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->close([Ljava/lang/AutoCloseable;)V

    .line 79
    .line 80
    .line 81
    return-object v13

    .line 82
    :catch_0
    move-exception v0

    .line 83
    goto/16 :goto_0

    .line 84
    .line 85
    :catch_1
    move-exception v0

    .line 86
    goto/16 :goto_2

    .line 87
    .line 88
    :cond_0
    new-instance v3, Ljava/util/HashSet;

    .line 89
    .line 90
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 91
    .line 92
    .line 93
    sget-object v4, Lcom/hierynomus/mssmb2/SMB2CreateOptions;->FILE_RANDOM_ACCESS:Lcom/hierynomus/mssmb2/SMB2CreateOptions;

    .line 94
    .line 95
    invoke-interface {v3, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    sget-object v4, Lcom/hierynomus/msdtyp/AccessMask;->FILE_READ_DATA:Lcom/hierynomus/msdtyp/AccessMask;

    .line 99
    .line 100
    invoke-static {v4}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 101
    .line 102
    .line 103
    move-result-object v18

    .line 104
    sget-object v20, Lcom/hierynomus/mssmb2/SMB2ShareAccess;->ALL:Ljava/util/Set;

    .line 105
    .line 106
    sget-object v21, Lcom/hierynomus/mssmb2/SMB2CreateDisposition;->FILE_OPEN:Lcom/hierynomus/mssmb2/SMB2CreateDisposition;

    .line 107
    .line 108
    const/16 v19, 0x0

    .line 109
    .line 110
    move-object/from16 v16, v1

    .line 111
    .line 112
    move-object/from16 v17, v2

    .line 113
    .line 114
    move-object/from16 v22, v3

    .line 115
    .line 116
    invoke-virtual/range {v16 .. v22}, Lcom/hierynomus/smbj/share/DiskShare;->openFile(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Lcom/hierynomus/mssmb2/SMB2CreateDisposition;Ljava/util/Set;)Lcom/hierynomus/smbj/share/File;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    const-class v1, Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;

    .line 121
    .line 122
    invoke-virtual {v6, v1}, Lcom/hierynomus/smbj/share/DiskEntry;->getFileInformation(Ljava/lang/Class;)Lcom/hierynomus/msfscc/fileinformation/FileQueryableInformation;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    move-object/from16 v16, v1

    .line 127
    .line 128
    check-cast v16, Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;

    .line 129
    .line 130
    new-instance v5, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;

    .line 131
    .line 132
    invoke-direct {v5}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;-><init>()V

    .line 133
    .line 134
    .line 135
    new-instance v4, Lcom/hiby/music/sdk/net/smb/a;

    .line 136
    .line 137
    move-object v1, v4

    .line 138
    move-object/from16 v2, p2

    .line 139
    .line 140
    move-object/from16 v3, p0

    .line 141
    .line 142
    move-object v13, v4

    .line 143
    move-object/from16 v4, v16

    .line 144
    .line 145
    move-object/from16 p2, v5

    .line 146
    .line 147
    move-object v5, v7

    .line 148
    move-object v11, v6

    .line 149
    move-object/from16 v6, p2

    .line 150
    .line 151
    move-object/from16 v23, v7

    .line 152
    .line 153
    move-object/from16 v7, p1

    .line 154
    .line 155
    invoke-direct/range {v1 .. v7}, Lcom/hiby/music/sdk/net/smb/a;-><init>(Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;Lcom/hierynomus/smbj/session/Session;Lcom/hiby/music/sdk/net/smb/SmbSessionFile;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v11, v13}, Lcom/hierynomus/smbj/share/File;->getInputStream(Lcom/hierynomus/smbj/ProgressListener;)Ljava/io/InputStream;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    move-object/from16 v2, p2

    .line 163
    .line 164
    iput-object v1, v2, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->inputStream:Ljava/io/InputStream;

    .line 165
    .line 166
    const/4 v1, 0x4

    .line 167
    new-array v1, v1, [Ljava/lang/AutoCloseable;

    .line 168
    .line 169
    invoke-virtual {v2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->getInputStream()Ljava/io/InputStream;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    aput-object v3, v1, v10

    .line 174
    .line 175
    aput-object v15, v1, v9

    .line 176
    .line 177
    move-object/from16 v3, v23

    .line 178
    .line 179
    aput-object v3, v1, v8

    .line 180
    .line 181
    const/4 v4, 0x3

    .line 182
    aput-object v14, v1, v4

    .line 183
    .line 184
    iput-object v1, v2, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->closeables:[Ljava/lang/AutoCloseable;

    .line 185
    .line 186
    invoke-virtual/range {v16 .. v16}, Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;->getEndOfFile()J

    .line 187
    .line 188
    .line 189
    move-result-wide v4

    .line 190
    iput-wide v4, v2, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->length:J

    .line 191
    .line 192
    iget-object v1, v0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileName:Ljava/lang/String;

    .line 193
    .line 194
    const-string v4, "/"

    .line 195
    .line 196
    invoke-virtual {v1, v4}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 197
    .line 198
    .line 199
    move-result v4

    .line 200
    add-int/2addr v4, v9

    .line 201
    invoke-virtual {v1, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    iput-object v1, v2, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->name:Ljava/lang/String;

    .line 206
    .line 207
    iget-object v0, v0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileUrl:Ljava/lang/String;

    .line 208
    .line 209
    iput-object v0, v2, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->sourceUri:Ljava/lang/String;

    .line 210
    .line 211
    iput-object v3, v2, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->session:Ljava/lang/Object;

    .line 212
    .line 213
    iput-object v11, v2, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->file:Ljava/lang/Object;
    :try_end_0
    .catch Lcom/hierynomus/smbj/common/SMBRuntimeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 214
    .line 215
    return-object v2

    .line 216
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 217
    .line 218
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    :cond_1
    :goto_1
    const/4 v1, 0x0

    .line 239
    goto :goto_3

    .line 240
    :goto_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 241
    .line 242
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    invoke-static {v1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    instance-of v1, v1, Lcom/hierynomus/protocol/transport/TransportException;

    .line 267
    .line 268
    if-eqz v1, :cond_2

    .line 269
    .line 270
    invoke-static {}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->releaseAllConnections()V

    .line 271
    .line 272
    .line 273
    :cond_2
    instance-of v1, v0, Lcom/hierynomus/mssmb2/SMBApiException;

    .line 274
    .line 275
    if-eqz v1, :cond_1

    .line 276
    .line 277
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    if-eqz v0, :cond_1

    .line 282
    .line 283
    const-string v1, "STATUS_REQUEST_NOT_ACCEPTED"

    .line 284
    .line 285
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 286
    .line 287
    .line 288
    move-result v0

    .line 289
    if-eqz v0, :cond_1

    .line 290
    .line 291
    invoke-static {}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->releaseAllConnections()V

    .line 292
    .line 293
    .line 294
    goto :goto_1

    .line 295
    :goto_3
    return-object v1
.end method

.method public static releaseAllConnections()V
    .locals 7

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->autoCloseablesList:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_4

    .line 13
    .line 14
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, [Ljava/lang/AutoCloseable;

    .line 19
    .line 20
    array-length v3, v2

    .line 21
    const/4 v4, 0x0

    .line 22
    :goto_0
    if-ge v4, v3, :cond_0

    .line 23
    .line 24
    aget-object v5, v2, v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    if-eqz v5, :cond_3

    .line 27
    .line 28
    :try_start_1
    instance-of v6, v5, Lcom/hierynomus/smbj/connection/Connection;

    .line 29
    .line 30
    if-eqz v6, :cond_1

    .line 31
    .line 32
    check-cast v5, Lcom/hierynomus/smbj/connection/Connection;

    .line 33
    .line 34
    invoke-virtual {v5}, Lcom/hierynomus/smbj/connection/Connection;->isConnected()Z

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    if-eqz v6, :cond_3

    .line 39
    .line 40
    const/4 v6, 0x1

    .line 41
    invoke-virtual {v5, v6}, Lcom/hierynomus/smbj/connection/Connection;->close(Z)V

    .line 42
    .line 43
    .line 44
    goto :goto_2

    .line 45
    :catchall_0
    move-exception v1

    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception v5

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    instance-of v6, v5, Lcom/hierynomus/smbj/session/Session;

    .line 50
    .line 51
    if-eqz v6, :cond_2

    .line 52
    .line 53
    check-cast v5, Lcom/hierynomus/smbj/session/Session;

    .line 54
    .line 55
    invoke-virtual {v5}, Lcom/hierynomus/smbj/session/Session;->getConnection()Lcom/hierynomus/smbj/connection/Connection;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    if-eqz v6, :cond_3

    .line 60
    .line 61
    invoke-virtual {v5}, Lcom/hierynomus/smbj/session/Session;->getConnection()Lcom/hierynomus/smbj/connection/Connection;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    invoke-virtual {v6}, Lcom/hierynomus/smbj/connection/Connection;->isConnected()Z

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-eqz v6, :cond_3

    .line 70
    .line 71
    invoke-virtual {v5}, Lcom/hierynomus/smbj/session/Session;->close()V

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_2
    invoke-interface {v5}, Ljava/lang/AutoCloseable;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 76
    .line 77
    .line 78
    goto :goto_2

    .line 79
    :goto_1
    :try_start_2
    invoke-static {v5}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    :cond_3
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    sget-object v1, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->autoCloseablesList:Ljava/util/List;

    .line 86
    .line 87
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 88
    .line 89
    .line 90
    monitor-exit v0

    .line 91
    return-void

    .line 92
    :goto_3
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 93
    throw v1
.end method


# virtual methods
.method public getCloseables()[Ljava/lang/AutoCloseable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->closeables:[Ljava/lang/AutoCloseable;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFile()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->file:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInputStream()Ljava/io/InputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->inputStream:Ljava/io/InputStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLength()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->length:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSession()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->session:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSourceUri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->sourceUri:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isClosed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->isClosed:Z

    .line 2
    .line 3
    return v0
.end method
