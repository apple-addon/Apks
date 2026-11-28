.class public Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/net/smb/SmbUtils$ISmbStream;


# static fields
.field public static final TYPE:Ljava/lang/String; = "type_smb_plugin_smbj_rpc"


# instance fields
.field private mConnection:Lcom/hierynomus/smbj/connection/Connection;

.field private mFile:Lcom/hierynomus/smbj/share/File;

.field private mHasCredentialFileUrl:Ljava/lang/String;

.field private mRandomIs:Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;

.field private mSMBClient:Lcom/hierynomus/smbj/SMBClient;

.field private mSession:Lcom/hierynomus/smbj/session/Session;

.field mSmbCreateOption:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/hierynomus/mssmb2/SMB2CreateOptions;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mSmbCreateOption:Ljava/util/Set;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mHasCredentialFileUrl:Ljava/lang/String;

    .line 12
    .line 13
    sget-object p1, Lcom/hierynomus/mssmb2/SMB2CreateOptions;->FILE_RANDOM_ACCESS:Lcom/hierynomus/mssmb2/SMB2CreateOptions;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private release()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mConnection:Lcom/hierynomus/smbj/connection/Connection;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/Connection;->isConnected()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mConnection:Lcom/hierynomus/smbj/connection/Connection;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/Connection;->close()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mConnection:Lcom/hierynomus/smbj/connection/Connection;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mSession:Lcom/hierynomus/smbj/session/Session;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/hierynomus/smbj/session/Session;->getConnection()Lcom/hierynomus/smbj/connection/Connection;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/hierynomus/smbj/connection/Connection;->isConnected()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mSession:Lcom/hierynomus/smbj/session/Session;

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/hierynomus/smbj/session/Session;->close()V

    .line 39
    .line 40
    .line 41
    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mSession:Lcom/hierynomus/smbj/session/Session;

    .line 42
    .line 43
    :cond_1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mSMBClient:Lcom/hierynomus/smbj/SMBClient;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/hierynomus/smbj/SMBClient;->close()V

    .line 48
    .line 49
    .line 50
    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mSMBClient:Lcom/hierynomus/smbj/SMBClient;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v2, "err->"

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :cond_2
    :goto_2
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mRandomIs:Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->close()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->release()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public getFilePointer()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mRandomIs:Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->getFilePointer()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public length()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mRandomIs:Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->length()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public prepare()I
    .locals 9

    .line 1
    :try_start_0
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
    invoke-virtual {v0, v2, v3, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withSoTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/hierynomus/smbj/SmbConfig$Builder;->build()Lcom/hierynomus/smbj/SmbConfig;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mHasCredentialFileUrl:Ljava/lang/String;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-direct {v1, v2, v3}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;-><init>(Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 27
    .line 28
    .line 29
    new-instance v2, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v3, "###mDiskShareName->"

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object v3, v1, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDiskShareName:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v3, ", mFileName->"

    .line 45
    .line 46
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-object v3, v1, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileName:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-static {v2}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    new-instance v2, Lcom/hierynomus/smbj/SMBClient;

    .line 62
    .line 63
    invoke-direct {v2, v0}, Lcom/hierynomus/smbj/SMBClient;-><init>(Lcom/hierynomus/smbj/SmbConfig;)V

    .line 64
    .line 65
    .line 66
    iput-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mSMBClient:Lcom/hierynomus/smbj/SMBClient;

    .line 67
    .line 68
    new-instance v0, Lcom/hierynomus/smbj/auth/AuthenticationContext;

    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getUserName()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v1}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getPassword()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v3}, Ljava/lang/String;->toCharArray()[C

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    iget-object v4, v1, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDomain:Ljava/lang/String;

    .line 83
    .line 84
    invoke-direct {v0, v2, v3, v4}, Lcom/hierynomus/smbj/auth/AuthenticationContext;-><init>(Ljava/lang/String;[CLjava/lang/String;)V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_3
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_0 .. :try_end_0} :catch_7

    .line 85
    .line 86
    .line 87
    :try_start_1
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mSMBClient:Lcom/hierynomus/smbj/SMBClient;

    .line 88
    .line 89
    iget-object v3, v1, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mIpAddress:Ljava/lang/String;

    .line 90
    .line 91
    invoke-static {v3}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getIpFromHostname(Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-virtual {v1}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getPort()I

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    invoke-virtual {v2, v3, v4}, Lcom/hierynomus/smbj/SMBClient;->connect(Ljava/lang/String;I)Lcom/hierynomus/smbj/connection/Connection;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    iput-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mConnection:Lcom/hierynomus/smbj/connection/Connection;
    :try_end_1
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_1 .. :try_end_1} :catch_5
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_3
    .catch LXb/i0; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/net/UnknownHostException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :catch_0
    move-exception v0

    .line 107
    goto/16 :goto_2

    .line 108
    .line 109
    :catch_1
    move-exception v0

    .line 110
    goto/16 :goto_4

    .line 111
    .line 112
    :catch_2
    move-exception v0

    .line 113
    goto/16 :goto_5

    .line 114
    .line 115
    :catch_3
    move-exception v0

    .line 116
    goto/16 :goto_6

    .line 117
    .line 118
    :catch_4
    move-exception v0

    .line 119
    goto/16 :goto_7

    .line 120
    .line 121
    :catch_5
    move-exception v2

    .line 122
    :try_start_2
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 123
    .line 124
    .line 125
    new-instance v3, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 128
    .line 129
    .line 130
    const-string v4, "###\u5f02\u5e38 -> "

    .line 131
    .line 132
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-static {v2}, Lcom/hiby/music/sdk/util/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-static {v2}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    :goto_0
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mConnection:Lcom/hierynomus/smbj/connection/Connection;

    .line 150
    .line 151
    invoke-virtual {v2, v0}, Lcom/hierynomus/smbj/connection/Connection;->authenticate(Lcom/hierynomus/smbj/auth/AuthenticationContext;)Lcom/hierynomus/smbj/session/Session;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mSession:Lcom/hierynomus/smbj/session/Session;

    .line 156
    .line 157
    iget-object v2, v1, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDiskShareName:Ljava/lang/String;

    .line 158
    .line 159
    invoke-virtual {v0, v2}, Lcom/hierynomus/smbj/session/Session;->connectShare(Ljava/lang/String;)Lcom/hierynomus/smbj/share/Share;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    check-cast v0, Lcom/hierynomus/smbj/share/DiskShare;
    :try_end_2
    .catch Ljava/net/MalformedURLException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Ljava/lang/NullPointerException; {:try_start_2 .. :try_end_2} :catch_3
    .catch LXb/i0; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/net/UnknownHostException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_2 .. :try_end_2} :catch_7

    .line 164
    .line 165
    :try_start_3
    iget-object v3, v1, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileName:Ljava/lang/String;

    .line 166
    .line 167
    sget-object v2, Lcom/hierynomus/msdtyp/AccessMask;->FILE_READ_DATA:Lcom/hierynomus/msdtyp/AccessMask;

    .line 168
    .line 169
    invoke-static {v2}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    sget-object v6, Lcom/hierynomus/mssmb2/SMB2ShareAccess;->ALL:Ljava/util/Set;

    .line 174
    .line 175
    sget-object v7, Lcom/hierynomus/mssmb2/SMB2CreateDisposition;->FILE_OPEN:Lcom/hierynomus/mssmb2/SMB2CreateDisposition;

    .line 176
    .line 177
    iget-object v8, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mSmbCreateOption:Ljava/util/Set;

    .line 178
    .line 179
    const/4 v5, 0x0

    .line 180
    move-object v2, v0

    .line 181
    invoke-virtual/range {v2 .. v8}, Lcom/hierynomus/smbj/share/DiskShare;->openFile(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Lcom/hierynomus/mssmb2/SMB2CreateDisposition;Ljava/util/Set;)Lcom/hierynomus/smbj/share/File;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    iput-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mFile:Lcom/hierynomus/smbj/share/File;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_6

    .line 186
    .line 187
    goto :goto_1

    .line 188
    :catch_6
    move-exception v2

    .line 189
    :try_start_4
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 190
    .line 191
    .line 192
    :goto_1
    iget-object v3, v1, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileName:Ljava/lang/String;

    .line 193
    .line 194
    sget-object v1, Lcom/hierynomus/msdtyp/AccessMask;->GENERIC_READ:Lcom/hierynomus/msdtyp/AccessMask;

    .line 195
    .line 196
    invoke-static {v1}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    sget-object v6, Lcom/hierynomus/mssmb2/SMB2ShareAccess;->ALL:Ljava/util/Set;

    .line 201
    .line 202
    sget-object v7, Lcom/hierynomus/mssmb2/SMB2CreateDisposition;->FILE_OPEN:Lcom/hierynomus/mssmb2/SMB2CreateDisposition;

    .line 203
    .line 204
    const/4 v8, 0x0

    .line 205
    const/4 v5, 0x0

    .line 206
    move-object v2, v0

    .line 207
    invoke-virtual/range {v2 .. v8}, Lcom/hierynomus/smbj/share/DiskShare;->open(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Lcom/hierynomus/mssmb2/SMB2CreateDisposition;Ljava/util/Set;)Lcom/hierynomus/smbj/share/DiskEntry;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    const-class v1, Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;

    .line 212
    .line 213
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/share/DiskEntry;->getFileInformation(Ljava/lang/Class;)Lcom/hierynomus/msfscc/fileinformation/FileQueryableInformation;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    check-cast v0, Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;

    .line 218
    .line 219
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mFile:Lcom/hierynomus/smbj/share/File;

    .line 220
    .line 221
    invoke-virtual {v1}, Lcom/hierynomus/smbj/share/File;->getInputStream()Ljava/io/InputStream;

    .line 222
    .line 223
    .line 224
    new-instance v1, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;

    .line 225
    .line 226
    invoke-virtual {v0}, Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;->getEndOfFile()J

    .line 227
    .line 228
    .line 229
    move-result-wide v2

    .line 230
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mFile:Lcom/hierynomus/smbj/share/File;

    .line 231
    .line 232
    invoke-direct {v1, v2, v3, v0}, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;-><init>(JLcom/hierynomus/smbj/share/File;)V

    .line 233
    .line 234
    .line 235
    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mRandomIs:Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;
    :try_end_4
    .catch Ljava/net/MalformedURLException; {:try_start_4 .. :try_end_4} :catch_4
    .catch Ljava/lang/NullPointerException; {:try_start_4 .. :try_end_4} :catch_3
    .catch LXb/i0; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/net/UnknownHostException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_4 .. :try_end_4} :catch_7

    .line 236
    .line 237
    goto :goto_3

    .line 238
    :catch_7
    move-exception v0

    .line 239
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 240
    .line 241
    .line 242
    new-instance v1, Ljava/lang/StringBuilder;

    .line 243
    .line 244
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 245
    .line 246
    .line 247
    const-string v2, "###smb err->"

    .line 248
    .line 249
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    const/4 v0, -0x6

    .line 267
    goto :goto_8

    .line 268
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 269
    .line 270
    .line 271
    :goto_3
    const/4 v0, 0x0

    .line 272
    goto :goto_8

    .line 273
    :goto_4
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 274
    .line 275
    .line 276
    const/4 v0, -0x5

    .line 277
    goto :goto_8

    .line 278
    :goto_5
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 279
    .line 280
    .line 281
    const/4 v0, -0x4

    .line 282
    goto :goto_8

    .line 283
    :goto_6
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 284
    .line 285
    .line 286
    const/4 v0, -0x3

    .line 287
    goto :goto_8

    .line 288
    :goto_7
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 289
    .line 290
    .line 291
    const/4 v0, -0x2

    .line 292
    :goto_8
    return v0
.end method

.method public read([BII)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mRandomIs:Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->read([BII)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public seek(J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;->mRandomIs:Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->seek(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
