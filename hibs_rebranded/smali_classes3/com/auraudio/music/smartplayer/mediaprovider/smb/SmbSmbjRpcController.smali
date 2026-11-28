.class public Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$SambaLoginThread;,
        Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$SambaFileThread;
    }
.end annotation


# instance fields
.field private autoCloseables:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "[",
            "Ljava/lang/AutoCloseable;",
            ">;"
        }
    .end annotation
.end field

.field private lastOnProgressAt:J

.field private mFilePool:Ljava/util/concurrent/ExecutorService;

.field private final mSmbConfig:Lcom/hierynomus/smbj/SmbConfig;

.field private mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->mFilePool:Ljava/util/concurrent/ExecutorService;

    .line 10
    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->autoCloseables:Ljava/util/List;

    .line 17
    .line 18
    invoke-static {}, Lcom/hierynomus/smbj/SmbConfig;->builder()Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 23
    .line 24
    const-wide/16 v3, 0xb4

    .line 25
    .line 26
    invoke-virtual {v1, v3, v4, v2}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1, v3, v4, v2}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withSoTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1, v0}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withMultiProtocolNegotiate(Z)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/high16 v1, 0x400000

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withReadBufferSize(I)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/SmbConfig$Builder;->withWriteBufferSize(I)Lcom/hierynomus/smbj/SmbConfig$Builder;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Lcom/hierynomus/smbj/SmbConfig$Builder;->build()Lcom/hierynomus/smbj/SmbConfig;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->mSmbConfig:Lcom/hierynomus/smbj/SmbConfig;

    .line 53
    .line 54
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->loginImpl(Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->loadSmbFileListImpl(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getAuthenticationContext(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/hierynomus/smbj/auth/AuthenticationContext;
    .locals 3

    .line 1
    new-instance v0, Lcom/hierynomus/smbj/auth/AuthenticationContext;

    .line 2
    .line 3
    iget-object v1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/String;->toCharArray()[C

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object p1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, p1}, Lcom/hierynomus/smbj/auth/AuthenticationContext;-><init>(Ljava/lang/String;[CLjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method private getErrorMessage(Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOW_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOW_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :cond_1
    instance-of v1, p1, Lcom/hierynomus/protocol/transport/TransportException;

    .line 20
    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    move-object v1, p1

    .line 24
    check-cast v1, Lcom/hierynomus/protocol/transport/TransportException;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-string v2, "SMBv1 is not supported by SMBJ"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->ERR_SMBV1_NOT_SUPPORTED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 39
    .line 40
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1

    .line 45
    :cond_2
    instance-of v1, p1, Ljava/lang/IllegalArgumentException;

    .line 46
    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    const-string v1, "Missing argument"

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_3

    .line 60
    .line 61
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR_NO_TOAST:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 62
    .line 63
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    return-object p1

    .line 68
    :cond_3
    instance-of v1, p1, Lcom/hierynomus/mssmb2/SMBApiException;

    .line 69
    .line 70
    if-eqz v1, :cond_10

    .line 71
    .line 72
    const-string v1, "STATUS_LOGON_FAILURE"

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_5

    .line 79
    .line 80
    if-eqz p2, :cond_4

    .line 81
    .line 82
    invoke-virtual {p2}, Lcom/hiby/music/sdk/net/smb/SmbDevice;->isAnonymous()Z

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    if-eqz p2, :cond_4

    .line 87
    .line 88
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->IS_ANONYMOUS:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 89
    .line 90
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    return-object p1

    .line 95
    :cond_4
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR_NO_TOAST:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 96
    .line 97
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    return-object p1

    .line 102
    :cond_5
    const-string p2, "STATUS_LOGON_TYPE_NOT_GRANTED"

    .line 103
    .line 104
    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    if-eqz p2, :cond_6

    .line 109
    .line 110
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR_NO_TOAST:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 111
    .line 112
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    return-object p1

    .line 117
    :cond_6
    const-string p2, "STATUS_PASSWORD_EXPIRED"

    .line 118
    .line 119
    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 120
    .line 121
    .line 122
    move-result p2

    .line 123
    if-eqz p2, :cond_7

    .line 124
    .line 125
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 126
    .line 127
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    return-object p1

    .line 132
    :cond_7
    const-string p2, "STATUS_ACCESS_DENIED"

    .line 133
    .line 134
    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 135
    .line 136
    .line 137
    move-result p2

    .line 138
    if-eqz p2, :cond_8

    .line 139
    .line 140
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->NO_PERMISION:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 141
    .line 142
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    return-object p1

    .line 147
    :cond_8
    const-string p2, "0xC00000BB"

    .line 148
    .line 149
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result p2

    .line 153
    if-nez p2, :cond_f

    .line 154
    .line 155
    const-string p2, "the user has not been granted the requested logon type at this computer"

    .line 156
    .line 157
    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 158
    .line 159
    .line 160
    move-result p2

    .line 161
    if-eqz p2, :cond_9

    .line 162
    .line 163
    goto :goto_0

    .line 164
    :cond_9
    const-string p2, "STATUS_OBJECT_NAME_NOT_FOUND"

    .line 165
    .line 166
    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 167
    .line 168
    .line 169
    move-result p2

    .line 170
    if-eqz p2, :cond_a

    .line 171
    .line 172
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOW_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 173
    .line 174
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    return-object p1

    .line 179
    :cond_a
    const-string p2, "STATUS_ACCOUNT_DISABLED"

    .line 180
    .line 181
    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 182
    .line 183
    .line 184
    move-result p2

    .line 185
    if-eqz p2, :cond_b

    .line 186
    .line 187
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->NO_PERMISION:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 188
    .line 189
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    return-object p1

    .line 194
    :cond_b
    const-string p2, "STATUS_REQUEST_NOT_ACCEPTED"

    .line 195
    .line 196
    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 197
    .line 198
    .line 199
    move-result p2

    .line 200
    if-eqz p2, :cond_c

    .line 201
    .line 202
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->STATUS_REQUEST_NOT_ACCEPTED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 203
    .line 204
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    return-object p1

    .line 209
    :cond_c
    const-string p2, "STATUS_INSUFFICIENT_RESOURCES"

    .line 210
    .line 211
    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 212
    .line 213
    .line 214
    const-string p2, "STATUS_BAD_NETWORK_NAME"

    .line 215
    .line 216
    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 217
    .line 218
    .line 219
    move-result p2

    .line 220
    if-eqz p2, :cond_d

    .line 221
    .line 222
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->STATUS_BAD_NETWORK_NAME:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 223
    .line 224
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    return-object p1

    .line 229
    :cond_d
    const-string p2, "STATUS_NOT_A_DIRECTORY"

    .line 230
    .line 231
    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 232
    .line 233
    .line 234
    move-result p2

    .line 235
    if-eqz p2, :cond_e

    .line 236
    .line 237
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->STATUS_NOT_A_DIRECTORY:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 238
    .line 239
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    return-object p1

    .line 244
    :cond_e
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOW_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 245
    .line 246
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    return-object p1

    .line 251
    :cond_f
    :goto_0
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->NO_PERMISION:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 252
    .line 253
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    return-object p1

    .line 258
    :cond_10
    instance-of v1, p1, Ljava/net/SocketTimeoutException;

    .line 259
    .line 260
    if-eqz v1, :cond_11

    .line 261
    .line 262
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->TIMEOUT:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 263
    .line 264
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    return-object p1

    .line 269
    :cond_11
    instance-of v1, p1, Ljava/net/ConnectException;

    .line 270
    .line 271
    if-eqz v1, :cond_12

    .line 272
    .line 273
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->CONNECTION_FAILED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 274
    .line 275
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    return-object p1

    .line 280
    :cond_12
    instance-of v1, p1, Ljava/net/UnknownHostException;

    .line 281
    .line 282
    if-eqz v1, :cond_13

    .line 283
    .line 284
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOWN_HOST:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 285
    .line 286
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    return-object p1

    .line 291
    :cond_13
    const-string v1, "Connection refused"

    .line 292
    .line 293
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 294
    .line 295
    .line 296
    move-result v1

    .line 297
    if-nez v1, :cond_1a

    .line 298
    .line 299
    const-string v1, "Failed to connect"

    .line 300
    .line 301
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    if-eqz v1, :cond_14

    .line 306
    .line 307
    goto :goto_2

    .line 308
    :cond_14
    const-string v1, "unknown user name or bad password"

    .line 309
    .line 310
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 311
    .line 312
    .line 313
    move-result v1

    .line 314
    if-eqz v1, :cond_16

    .line 315
    .line 316
    if-nez p2, :cond_15

    .line 317
    .line 318
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR_NO_TOAST:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 319
    .line 320
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    return-object p1

    .line 325
    :cond_15
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 326
    .line 327
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 328
    .line 329
    .line 330
    move-result-object p1

    .line 331
    return-object p1

    .line 332
    :cond_16
    instance-of p2, p1, Ljava/lang/NullPointerException;

    .line 333
    .line 334
    if-nez p2, :cond_19

    .line 335
    .line 336
    const-string p2, "Access is denied"

    .line 337
    .line 338
    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 339
    .line 340
    .line 341
    move-result p2

    .line 342
    if-eqz p2, :cond_17

    .line 343
    .line 344
    goto :goto_1

    .line 345
    :cond_17
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/exception/ShareNotSupportedException;

    .line 346
    .line 347
    if-eqz p2, :cond_18

    .line 348
    .line 349
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->SHARE_NOT_SUPPORTED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 350
    .line 351
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 352
    .line 353
    .line 354
    move-result-object p1

    .line 355
    return-object p1

    .line 356
    :cond_18
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOW_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 357
    .line 358
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 359
    .line 360
    .line 361
    move-result-object p1

    .line 362
    return-object p1

    .line 363
    :cond_19
    :goto_1
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 364
    .line 365
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 366
    .line 367
    .line 368
    move-result-object p1

    .line 369
    return-object p1

    .line 370
    :cond_1a
    :goto_2
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->CONNECT_REFUSED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 371
    .line 372
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 373
    .line 374
    .line 375
    move-result-object p1

    .line 376
    return-object p1
.end method

.method private loadSmbFileListImpl(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    .locals 34

    move-object/from16 v9, p0

    move-object/from16 v0, p1

    move-object/from16 v10, p3

    .line 1
    const-string v11, "."

    new-instance v12, Ljava/util/HashMap;

    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 2
    new-instance v13, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v13}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 3
    new-instance v14, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v14}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 4
    new-instance v15, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v15}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 5
    new-instance v8, Ljava/util/HashMap;

    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 6
    sget-object v16, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOW_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 7
    new-instance v7, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;

    iget-object v1, v9, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    invoke-direct {v7, v0, v1}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;-><init>(Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    const/4 v6, 0x0

    .line 8
    invoke-direct {v9, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->releaseAll(Lcom/hierynomus/smbj/SMBClient;)V

    .line 9
    const-string v5, "/"

    invoke-virtual {v0, v5}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v1

    const/16 v17, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_0

    .line 10
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v4, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    :cond_0
    move-object v3, v0

    .line 11
    :try_start_0
    new-instance v2, Lcom/hierynomus/smbj/SMBClient;
    :try_end_0
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_0 .. :try_end_0} :catch_1d
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1b
    .catchall {:try_start_0 .. :try_end_0} :catchall_d

    :try_start_1
    iget-object v0, v9, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->mSmbConfig:Lcom/hierynomus/smbj/SmbConfig;

    invoke-direct {v2, v0}, Lcom/hierynomus/smbj/SMBClient;-><init>(Lcom/hierynomus/smbj/SmbConfig;)V
    :try_end_1
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_1 .. :try_end_1} :catch_1c
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1b
    .catchall {:try_start_1 .. :try_end_1} :catchall_d

    .line 12
    :try_start_2
    iget-object v0, v7, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mIpAddress:Ljava/lang/String;

    invoke-static {v0}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getIpFromHostname(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getPort()I

    move-result v1

    invoke-virtual {v2, v0, v1}, Lcom/hierynomus/smbj/SMBClient;->connect(Ljava/lang/String;I)Lcom/hierynomus/smbj/connection/Connection;

    move-result-object v0

    .line 13
    iget-object v1, v9, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    invoke-direct {v9, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->getAuthenticationContext(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/hierynomus/smbj/auth/AuthenticationContext;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/connection/Connection;->authenticate(Lcom/hierynomus/smbj/auth/AuthenticationContext;)Lcom/hierynomus/smbj/session/Session;

    move-result-object v1

    .line 14
    iget-object v6, v9, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->autoCloseables:Ljava/util/List;
    :try_end_2
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_2 .. :try_end_2} :catch_18
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_17
    .catchall {:try_start_2 .. :try_end_2} :catchall_b

    const/4 v4, 0x3

    :try_start_3
    new-array v4, v4, [Ljava/lang/AutoCloseable;

    const/16 v19, 0x0

    aput-object v1, v4, v19

    aput-object v0, v4, v17

    const/4 v0, 0x2

    aput-object v2, v4, v0
    :try_end_3
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_3 .. :try_end_3} :catch_1a
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_19
    .catchall {:try_start_3 .. :try_end_3} :catchall_c

    :try_start_4
    invoke-interface {v6, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    iget-object v0, v7, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDiskShareName:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0
    :try_end_4
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_4 .. :try_end_4} :catch_18
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_17
    .catchall {:try_start_4 .. :try_end_4} :catchall_b

    if-eqz v0, :cond_3

    .line 16
    :try_start_5
    sget-object v0, LF8/c;->e:LF8/c;

    invoke-virtual {v0, v1}, LF8/c;->a(Lcom/hierynomus/smbj/session/Session;)LF8/a;

    move-result-object v0

    .line 17
    new-instance v1, Lu8/a;

    invoke-direct {v1, v0}, Lu8/a;-><init>(LF8/a;)V

    .line 18
    invoke-virtual {v1}, Lu8/a;->H()Ljava/util/List;

    move-result-object v0

    .line 19
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv8/a;

    .line 20
    invoke-virtual {v1}, Lv8/g;->b()Ljava/lang/String;

    move-result-object v1

    .line 21
    const-string v4, "$"

    invoke-virtual {v1, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1

    goto :goto_0

    .line 22
    :cond_1
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v9, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->processSmbFileUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v23

    .line 23
    new-instance v7, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    const/16 v21, 0x1

    const-wide/16 v25, -0x1

    move-object/from16 v20, v7

    move-object/from16 v22, v1

    move-object/from16 v24, p2

    invoke-direct/range {v20 .. v26}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;-><init>(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    :try_end_5
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_5 .. :try_end_5} :catch_3
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    move-object/from16 v1, p0

    move-object v11, v2

    move-object v2, v12

    move-object v6, v3

    move-object v3, v14

    const/4 v10, 0x0

    move-object v4, v13

    move-object v10, v5

    move-object v5, v15

    move-object/from16 v18, v15

    move-object v15, v6

    move-object v6, v8

    move-object/from16 p1, v8

    move-object/from16 v8, p3

    .line 24
    :try_start_6
    invoke-direct/range {v1 .. v8}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->updateList(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    :try_end_6
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    move-object/from16 v8, p1

    move-object v5, v10

    move-object v2, v11

    move-object v3, v15

    move-object/from16 v15, v18

    const/16 v19, 0x0

    move-object/from16 v10, p3

    goto :goto_0

    :catchall_0
    move-exception v0

    :goto_1
    move-object/from16 v1, p3

    move-object v6, v11

    :goto_2
    move-object/from16 v2, v16

    :goto_3
    const/16 v17, 0x0

    goto/16 :goto_22

    :catch_0
    move-exception v0

    :goto_4
    move-object/from16 v1, p3

    move-object v6, v11

    :goto_5
    const/16 v17, 0x0

    goto/16 :goto_1f

    :catch_1
    move-exception v0

    :goto_6
    move-object/from16 v1, p3

    move-object v6, v11

    :goto_7
    const/4 v3, 0x0

    :goto_8
    const/16 v17, 0x0

    goto/16 :goto_20

    :catchall_1
    move-exception v0

    move-object v11, v2

    goto :goto_1

    :catch_2
    move-exception v0

    move-object v11, v2

    goto :goto_4

    :catch_3
    move-exception v0

    move-object v11, v2

    goto :goto_6

    :cond_2
    move-object v10, v2

    goto/16 :goto_19

    :cond_3
    move-object v10, v5

    move-object/from16 p1, v8

    move-object/from16 v18, v15

    move-object v8, v2

    move-object v15, v3

    .line 25
    :try_start_7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "###mDiskShareName->"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v7, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDiskShareName:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", fileName->"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v7, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileName:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 26
    iget-object v0, v7, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDiskShareName:Ljava/lang/String;

    invoke-virtual {v1, v0}, Lcom/hierynomus/smbj/session/Session;->connectShare(Ljava/lang/String;)Lcom/hierynomus/smbj/share/Share;

    move-result-object v0

    .line 27
    instance-of v1, v0, Lcom/hierynomus/smbj/share/DiskShare;

    if-eqz v1, :cond_c

    .line 28
    move-object v6, v0

    check-cast v6, Lcom/hierynomus/smbj/share/DiskShare;

    .line 29
    iget-object v0, v7, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileName:Ljava/lang/String;

    sget-object v1, Lcom/hierynomus/msdtyp/AccessMask;->GENERIC_READ:Lcom/hierynomus/msdtyp/AccessMask;

    invoke-static {v1}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    move-result-object v22

    sget-object v24, Lcom/hierynomus/mssmb2/SMB2ShareAccess;->ALL:Ljava/util/Set;

    sget-object v25, Lcom/hierynomus/mssmb2/SMB2CreateDisposition;->FILE_OPEN:Lcom/hierynomus/mssmb2/SMB2CreateDisposition;

    const/16 v26, 0x0

    const/16 v23, 0x0

    move-object/from16 v20, v6

    move-object/from16 v21, v0

    invoke-virtual/range {v20 .. v26}, Lcom/hierynomus/smbj/share/DiskShare;->openDirectory(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Lcom/hierynomus/mssmb2/SMB2CreateDisposition;Ljava/util/Set;)Lcom/hierynomus/smbj/share/Directory;

    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/hierynomus/smbj/share/Directory;->list()Ljava/util/List;

    move-result-object v0

    .line 31
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v20

    :goto_9
    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->hasNext()Z

    move-result v0
    :try_end_7
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_7 .. :try_end_7} :catch_14
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_13
    .catchall {:try_start_7 .. :try_end_7} :catchall_9

    if-eqz v0, :cond_b

    :try_start_8
    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;

    .line 32
    invoke-virtual {v1}, Lcom/hierynomus/msfscc/fileinformation/FileDirectoryQueryableInformation;->getFileName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_9

    .line 33
    :cond_4
    invoke-virtual {v1}, Lcom/hierynomus/msfscc/fileinformation/FileDirectoryQueryableInformation;->getFileName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/hiby/music/sdk/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2
    :try_end_8
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_8 .. :try_end_8} :catch_10
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_f
    .catchall {:try_start_8 .. :try_end_8} :catchall_7

    if-eqz v2, :cond_6

    .line 34
    :try_start_9
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_6

    invoke-virtual {v1}, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->getEndOfFile()J

    move-result-wide v3
    :try_end_9
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_9 .. :try_end_9} :catch_5
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_4
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    const-wide/16 v21, 0x0

    cmp-long v0, v3, v21

    if-nez v0, :cond_5

    goto :goto_a

    :cond_5
    const/4 v4, 0x0

    goto :goto_b

    :catchall_2
    move-exception v0

    move-object/from16 v1, p3

    move-object v6, v8

    goto/16 :goto_2

    :catch_4
    move-exception v0

    move-object/from16 v1, p3

    move-object v6, v8

    goto/16 :goto_5

    :catch_5
    move-exception v0

    move-object/from16 v1, p3

    move-object v6, v8

    goto/16 :goto_7

    .line 35
    :cond_6
    :goto_a
    :try_start_a
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, v7, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileName:Ljava/lang/String;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lcom/hierynomus/msfscc/fileinformation/FileDirectoryQueryableInformation;->getFileName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 36
    invoke-virtual {v6, v0}, Lcom/hierynomus/smbj/share/DiskShare;->folderExists(Ljava/lang/String;)Z

    move-result v4
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_6
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    goto :goto_b

    :catch_6
    move-exception v0

    .line 37
    :try_start_b
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    const/4 v4, 0x1

    .line 38
    :goto_b
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lcom/hierynomus/msfscc/fileinformation/FileDirectoryQueryableInformation;->getFileName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v9, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->processSmbFileUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v30
    :try_end_b
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_b .. :try_end_b} :catch_10
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_f
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    if-eqz v4, :cond_7

    .line 39
    :try_start_c
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    invoke-virtual {v1}, Lcom/hierynomus/msfscc/fileinformation/FileDirectoryQueryableInformation;->getFileName()Ljava/lang/String;

    move-result-object v29

    const-wide/16 v32, -0x1

    const/16 v28, 0x1

    move-object/from16 v27, v0

    move-object/from16 v31, p2

    invoke-direct/range {v27 .. v33}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;-><init>(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    :try_end_c
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_c .. :try_end_c} :catch_a
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_9
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    move-object/from16 v1, p0

    move-object v2, v12

    move-object v3, v14

    move-object v4, v13

    move-object/from16 v5, v18

    move-object/from16 v21, v6

    move-object/from16 v6, p1

    move-object/from16 v22, v7

    move-object v7, v0

    move-object/from16 v23, v10

    move-object v10, v8

    move-object/from16 v8, p3

    .line 40
    :try_start_d
    invoke-direct/range {v1 .. v8}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->updateList(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    :try_end_d
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_d .. :try_end_d} :catch_8
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_7
    .catchall {:try_start_d .. :try_end_d} :catchall_3

    move-object v8, v10

    :goto_c
    move-object/from16 v6, v21

    move-object/from16 v7, v22

    move-object/from16 v10, v23

    goto/16 :goto_9

    :catchall_3
    move-exception v0

    :goto_d
    move-object/from16 v1, p3

    :goto_e
    move-object v6, v10

    goto/16 :goto_2

    :catch_7
    move-exception v0

    :goto_f
    move-object/from16 v1, p3

    :goto_10
    move-object v6, v10

    goto/16 :goto_5

    :catch_8
    move-exception v0

    :goto_11
    move-object/from16 v1, p3

    :goto_12
    move-object v6, v10

    goto/16 :goto_7

    :catchall_4
    move-exception v0

    move-object v10, v8

    goto :goto_d

    :catch_9
    move-exception v0

    move-object v10, v8

    goto :goto_f

    :catch_a
    move-exception v0

    move-object v10, v8

    goto :goto_11

    :cond_7
    move-object/from16 v21, v6

    move-object/from16 v22, v7

    move-object/from16 v23, v10

    move-object v10, v8

    .line 41
    :try_start_e
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "###file name:"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lcom/hierynomus/msfscc/fileinformation/FileDirectoryQueryableInformation;->getFileName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ",fileSize:"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->getEndOfFile()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 42
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    array-length v3, v0

    const/4 v4, 0x0

    :goto_13
    if-ge v4, v3, :cond_a

    aget-object v5, v0, v4

    if-eqz v2, :cond_9

    .line 43
    invoke-virtual {v2, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_9

    .line 44
    const-string v0, ""

    .line 45
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    invoke-virtual {v1}, Lcom/hierynomus/msfscc/fileinformation/FileDirectoryQueryableInformation;->getFileName()Ljava/lang/String;

    move-result-object v29

    invoke-virtual {v1}, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->getEndOfFile()J

    move-result-wide v32

    const/16 v28, 0x0

    move-object/from16 v27, v3

    move-object/from16 v31, p2

    invoke-direct/range {v27 .. v33}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;-><init>(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    invoke-virtual {v3, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->setEmbeddedCueString(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    move-result-object v7

    .line 46
    const-string v0, "cue"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0
    :try_end_e
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_e .. :try_end_e} :catch_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_d
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    if-eqz v0, :cond_8

    .line 47
    :try_start_f
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v11}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v1
    :try_end_f
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_f .. :try_end_f} :catch_c
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_b
    .catchall {:try_start_f .. :try_end_f} :catchall_5

    const/4 v8, 0x0

    :try_start_10
    invoke-virtual {v0, v8, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v6, p1

    .line 48
    invoke-interface {v6, v0, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_14

    :catchall_5
    move-exception v0

    const/4 v8, 0x0

    goto/16 :goto_d

    :catch_b
    move-exception v0

    const/4 v8, 0x0

    goto/16 :goto_f

    :catch_c
    move-exception v0

    const/4 v8, 0x0

    goto/16 :goto_11

    :cond_8
    move-object/from16 v6, p1

    const/4 v8, 0x0

    :goto_14
    move-object/from16 v1, p0

    move-object v2, v12

    move-object v3, v14

    move-object v4, v13

    move-object/from16 v5, v18

    move-object/from16 v19, v6

    const/16 v24, 0x0

    move-object/from16 v8, p3

    .line 49
    invoke-direct/range {v1 .. v8}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->updateList(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    :try_end_10
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_10 .. :try_end_10} :catch_8
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_7
    .catchall {:try_start_10 .. :try_end_10} :catchall_3

    goto :goto_18

    :catchall_6
    move-exception v0

    :goto_15
    const/16 v24, 0x0

    goto/16 :goto_d

    :catch_d
    move-exception v0

    :goto_16
    const/16 v24, 0x0

    goto/16 :goto_f

    :catch_e
    move-exception v0

    :goto_17
    const/16 v24, 0x0

    goto/16 :goto_11

    :cond_9
    move-object/from16 v19, p1

    const/16 v24, 0x0

    add-int/lit8 v4, v4, 0x1

    move-object/from16 p1, v19

    goto :goto_13

    :cond_a
    move-object/from16 v19, p1

    const/16 v24, 0x0

    :goto_18
    move-object v8, v10

    move-object/from16 p1, v19

    goto/16 :goto_c

    :catchall_7
    move-exception v0

    move-object v10, v8

    goto :goto_15

    :catch_f
    move-exception v0

    move-object v10, v8

    goto :goto_16

    :catch_10
    move-exception v0

    move-object v10, v8

    goto :goto_17

    :cond_b
    move-object v10, v8

    .line 50
    :goto_19
    :try_start_11
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->SUCCESS:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;
    :try_end_11
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_11 .. :try_end_11} :catch_12
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 51
    invoke-direct {v9, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->releaseAll(Lcom/hierynomus/smbj/SMBClient;)V

    move-object/from16 v1, p3

    if-eqz v1, :cond_10

    .line 52
    :goto_1a
    invoke-interface {v1, v12}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onSuccess(Ljava/util/Map;)V

    goto/16 :goto_21

    :catchall_8
    move-exception v0

    move-object/from16 v1, p3

    move-object v6, v10

    :goto_1b
    move-object/from16 v2, v16

    goto/16 :goto_22

    :catch_11
    move-exception v0

    move-object/from16 v1, p3

    move-object v6, v10

    goto/16 :goto_1f

    :catch_12
    move-exception v0

    move-object/from16 v1, p3

    move-object v6, v10

    const/4 v3, 0x0

    goto/16 :goto_20

    :catchall_9
    move-exception v0

    move-object/from16 v1, p3

    move-object v10, v8

    :goto_1c
    const/4 v2, 0x0

    goto/16 :goto_e

    :catch_13
    move-exception v0

    move-object/from16 v1, p3

    move-object v10, v8

    :goto_1d
    const/4 v2, 0x0

    goto/16 :goto_10

    :catch_14
    move-exception v0

    move-object/from16 v1, p3

    move-object v10, v8

    :goto_1e
    const/4 v2, 0x0

    goto/16 :goto_12

    :cond_c
    move-object/from16 v1, p3

    move-object v10, v8

    const/4 v2, 0x0

    .line 53
    :try_start_12
    instance-of v0, v0, Lcom/hierynomus/smbj/share/PrinterShare;

    if-eqz v0, :cond_d

    .line 54
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/exception/ShareNotSupportedException;

    const-string v3, "PrinterShare is not supported"

    invoke-direct {v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/exception/ShareNotSupportedException;-><init>(Ljava/lang/String;)V

    throw v0

    :catchall_a
    move-exception v0

    goto/16 :goto_e

    :catch_15
    move-exception v0

    goto/16 :goto_10

    :catch_16
    move-exception v0

    goto/16 :goto_12

    .line 55
    :cond_d
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/exception/ShareNotSupportedException;

    const-string v3, "the Share is not supported"

    invoke-direct {v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/exception/ShareNotSupportedException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_12
    .catch Lcom/hierynomus/mssmb2/SMBApiException; {:try_start_12 .. :try_end_12} :catch_16
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_15
    .catchall {:try_start_12 .. :try_end_12} :catchall_a

    :catchall_b
    move-exception v0

    move-object v1, v10

    move-object v10, v2

    goto :goto_1c

    :catch_17
    move-exception v0

    move-object v1, v10

    move-object v10, v2

    goto :goto_1d

    :catch_18
    move-exception v0

    move-object v1, v10

    move-object v10, v2

    goto :goto_1e

    :catchall_c
    move-exception v0

    move-object v1, v10

    move-object v10, v2

    goto :goto_1c

    :catch_19
    move-exception v0

    move-object v1, v10

    move-object v10, v2

    goto :goto_1d

    :catch_1a
    move-exception v0

    move-object v1, v10

    move-object v10, v2

    goto :goto_1e

    :catchall_d
    move-exception v0

    move-object v1, v10

    const/4 v2, 0x0

    move-object/from16 v2, v16

    const/4 v6, 0x0

    goto/16 :goto_3

    :catch_1b
    move-exception v0

    move-object v1, v10

    const/4 v2, 0x0

    const/4 v6, 0x0

    goto/16 :goto_5

    :catch_1c
    move-exception v0

    move-object v1, v10

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x0

    goto/16 :goto_8

    .line 56
    :goto_1f
    :try_start_13
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    const/4 v3, 0x0

    .line 57
    invoke-direct {v9, v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->getErrorMessage(Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    move-result-object v2
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_f

    .line 58
    :try_start_14
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "###\u52a0\u8f7d\u6587\u4ef6\u5217\u8868\u51fa\u9519,msg->"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_e

    .line 59
    invoke-direct {v9, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->releaseAll(Lcom/hierynomus/smbj/SMBClient;)V

    if-eqz v1, :cond_10

    if-eqz v17, :cond_e

    goto/16 :goto_1a

    .line 60
    :cond_e
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    goto :goto_21

    :catchall_e
    move-exception v0

    goto :goto_22

    :catchall_f
    move-exception v0

    goto/16 :goto_1b

    :catch_1d
    move-exception v0

    move-object v3, v6

    move-object v1, v10

    const/4 v2, 0x0

    goto/16 :goto_8

    .line 61
    :goto_20
    :try_start_15
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "###err->"

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 62
    invoke-direct {v9, v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->getErrorMessage(Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    move-result-object v0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_f

    .line 63
    invoke-direct {v9, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->releaseAll(Lcom/hierynomus/smbj/SMBClient;)V

    if-eqz v1, :cond_10

    if-eqz v17, :cond_f

    goto/16 :goto_1a

    .line 64
    :cond_f
    invoke-interface {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    :cond_10
    :goto_21
    return-void

    .line 65
    :goto_22
    invoke-direct {v9, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->releaseAll(Lcom/hierynomus/smbj/SMBClient;)V

    if-eqz v1, :cond_12

    if-eqz v17, :cond_11

    .line 66
    invoke-interface {v1, v12}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onSuccess(Ljava/util/Map;)V

    goto :goto_23

    .line 67
    :cond_11
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    .line 68
    :cond_12
    :goto_23
    throw v0
.end method

.method private loginImpl(Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V
    .locals 11

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x3

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x1

    .line 5
    const-string v4, "login error, "

    .line 6
    .line 7
    new-instance v5, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;

    .line 8
    .line 9
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 10
    .line 11
    invoke-direct {v5, p1, v6}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;-><init>(Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->releaseAll(Lcom/hierynomus/smbj/SMBClient;)V

    .line 16
    .line 17
    .line 18
    :try_start_0
    new-instance v6, Lcom/hierynomus/smbj/SMBClient;

    .line 19
    .line 20
    iget-object v7, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->mSmbConfig:Lcom/hierynomus/smbj/SmbConfig;

    .line 21
    .line 22
    invoke-direct {v6, v7}, Lcom/hierynomus/smbj/SMBClient;-><init>(Lcom/hierynomus/smbj/SmbConfig;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_4
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 23
    .line 24
    .line 25
    :try_start_1
    iget-object v7, v5, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mIpAddress:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v7}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getIpFromHostname(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    invoke-virtual {v5}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getPort()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    invoke-virtual {v6, v7, v5}, Lcom/hierynomus/smbj/SMBClient;->connect(Ljava/lang/String;I)Lcom/hierynomus/smbj/connection/Connection;

    .line 36
    .line 37
    .line 38
    move-result-object v5
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 39
    :try_start_2
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->getAuthenticationContext(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/hierynomus/smbj/auth/AuthenticationContext;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    invoke-virtual {v5, v7}, Lcom/hierynomus/smbj/connection/Connection;->authenticate(Lcom/hierynomus/smbj/auth/AuthenticationContext;)Lcom/hierynomus/smbj/session/Session;

    .line 44
    .line 45
    .line 46
    move-result-object v7
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 47
    :try_start_3
    iget-object v8, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->autoCloseables:Ljava/util/List;

    .line 48
    .line 49
    new-array v9, v1, [Ljava/lang/AutoCloseable;

    .line 50
    .line 51
    aput-object v7, v9, v2

    .line 52
    .line 53
    aput-object v5, v9, v3

    .line 54
    .line 55
    aput-object v6, v9, v0

    .line 56
    .line 57
    invoke-interface {v8, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 58
    .line 59
    .line 60
    new-array p1, v1, [Ljava/lang/AutoCloseable;

    .line 61
    .line 62
    aput-object v7, p1, v2

    .line 63
    .line 64
    aput-object v5, p1, v3

    .line 65
    .line 66
    aput-object v6, p1, v0

    .line 67
    .line 68
    :goto_0
    if-ge v2, v1, :cond_1

    .line 69
    .line 70
    aget-object p2, p1, v2

    .line 71
    .line 72
    if-eqz p2, :cond_0

    .line 73
    .line 74
    :try_start_4
    invoke-interface {p2}, Ljava/lang/AutoCloseable;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :catch_0
    move-exception p2

    .line 79
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    :cond_0
    :goto_1
    add-int/2addr v2, v3

    .line 83
    goto :goto_0

    .line 84
    :cond_1
    invoke-interface {p3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;->onSuccess()V

    .line 85
    .line 86
    .line 87
    goto/16 :goto_6

    .line 88
    .line 89
    :catchall_0
    move-exception v8

    .line 90
    move-object v10, v7

    .line 91
    move-object v7, p1

    .line 92
    move-object p1, v10

    .line 93
    goto/16 :goto_7

    .line 94
    .line 95
    :catch_1
    move-exception p1

    .line 96
    goto :goto_3

    .line 97
    :catchall_1
    move-exception v8

    .line 98
    move-object v7, p1

    .line 99
    goto/16 :goto_7

    .line 100
    .line 101
    :catch_2
    move-exception v7

    .line 102
    move-object v10, v7

    .line 103
    move-object v7, p1

    .line 104
    move-object p1, v10

    .line 105
    goto :goto_3

    .line 106
    :catchall_2
    move-exception v8

    .line 107
    move-object v5, p1

    .line 108
    move-object v7, v5

    .line 109
    goto :goto_7

    .line 110
    :catch_3
    move-exception v5

    .line 111
    move-object v7, p1

    .line 112
    :goto_2
    move-object p1, v5

    .line 113
    move-object v5, v7

    .line 114
    goto :goto_3

    .line 115
    :catchall_3
    move-exception v8

    .line 116
    move-object v5, p1

    .line 117
    move-object v6, v5

    .line 118
    move-object v7, v6

    .line 119
    goto :goto_7

    .line 120
    :catch_4
    move-exception v5

    .line 121
    move-object v6, p1

    .line 122
    move-object v7, v6

    .line 123
    goto :goto_2

    .line 124
    :goto_3
    :try_start_5
    new-instance v8, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 127
    .line 128
    .line 129
    const-string v9, "###err->"

    .line 130
    .line 131
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v9

    .line 138
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v8

    .line 145
    invoke-static {v8}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 146
    .line 147
    .line 148
    new-array v8, v1, [Ljava/lang/AutoCloseable;

    .line 149
    .line 150
    aput-object v7, v8, v2

    .line 151
    .line 152
    aput-object v5, v8, v3

    .line 153
    .line 154
    aput-object v6, v8, v0

    .line 155
    .line 156
    :goto_4
    if-ge v2, v1, :cond_3

    .line 157
    .line 158
    aget-object v0, v8, v2

    .line 159
    .line 160
    if-eqz v0, :cond_2

    .line 161
    .line 162
    :try_start_6
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5

    .line 163
    .line 164
    .line 165
    goto :goto_5

    .line 166
    :catch_5
    move-exception v0

    .line 167
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 168
    .line 169
    .line 170
    :cond_2
    :goto_5
    add-int/2addr v2, v3

    .line 171
    goto :goto_4

    .line 172
    :cond_3
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->getErrorMessage(Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    .line 177
    .line 178
    .line 179
    new-instance p2, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    :goto_6
    return-void

    .line 198
    :goto_7
    new-array v9, v1, [Ljava/lang/AutoCloseable;

    .line 199
    .line 200
    aput-object p1, v9, v2

    .line 201
    .line 202
    aput-object v5, v9, v3

    .line 203
    .line 204
    aput-object v6, v9, v0

    .line 205
    .line 206
    :goto_8
    if-ge v2, v1, :cond_5

    .line 207
    .line 208
    aget-object p1, v9, v2

    .line 209
    .line 210
    if-eqz p1, :cond_4

    .line 211
    .line 212
    :try_start_7
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_6

    .line 213
    .line 214
    .line 215
    goto :goto_9

    .line 216
    :catch_6
    move-exception p1

    .line 217
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 218
    .line 219
    .line 220
    :cond_4
    :goto_9
    add-int/2addr v2, v3

    .line 221
    goto :goto_8

    .line 222
    :cond_5
    invoke-direct {p0, v7, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->getErrorMessage(Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    .line 227
    .line 228
    .line 229
    new-instance p2, Ljava/lang/StringBuilder;

    .line 230
    .line 231
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    throw v8
.end method

.method private openDirectory(Lcom/hierynomus/smbj/share/DiskShare;Ljava/lang/String;)Lcom/hierynomus/smbj/share/Directory;
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###diskShare->"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/hierynomus/smbj/share/Share;->getSmbPath()Lcom/hierynomus/smbj/common/SmbPath;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, " filePath->"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget-object v0, Lcom/hierynomus/msdtyp/AccessMask;->GENERIC_READ:Lcom/hierynomus/msdtyp/AccessMask;

    .line 34
    .line 35
    invoke-static {v0}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    sget-object v5, Lcom/hierynomus/mssmb2/SMB2ShareAccess;->ALL:Ljava/util/Set;

    .line 40
    .line 41
    sget-object v6, Lcom/hierynomus/mssmb2/SMB2CreateDisposition;->FILE_OPEN:Lcom/hierynomus/mssmb2/SMB2CreateDisposition;

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    move-object v1, p1

    .line 46
    move-object v2, p2

    .line 47
    invoke-virtual/range {v1 .. v7}, Lcom/hierynomus/smbj/share/DiskShare;->openDirectory(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Lcom/hierynomus/mssmb2/SMB2CreateDisposition;Ljava/util/Set;)Lcom/hierynomus/smbj/share/Directory;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1
.end method

.method private openDiskEntry(Lcom/hierynomus/smbj/share/DiskShare;Ljava/lang/String;)Lcom/hierynomus/smbj/share/DiskEntry;
    .locals 8

    .line 1
    sget-object v0, Lcom/hierynomus/msdtyp/AccessMask;->GENERIC_READ:Lcom/hierynomus/msdtyp/AccessMask;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    sget-object v5, Lcom/hierynomus/mssmb2/SMB2ShareAccess;->ALL:Ljava/util/Set;

    .line 8
    .line 9
    sget-object v6, Lcom/hierynomus/mssmb2/SMB2CreateDisposition;->FILE_OPEN:Lcom/hierynomus/mssmb2/SMB2CreateDisposition;

    .line 10
    .line 11
    const/4 v7, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p2

    .line 15
    invoke-virtual/range {v1 .. v7}, Lcom/hierynomus/smbj/share/DiskShare;->open(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Lcom/hierynomus/mssmb2/SMB2CreateDisposition;Ljava/util/Set;)Lcom/hierynomus/smbj/share/DiskEntry;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method private openFile(Lcom/hierynomus/smbj/share/DiskShare;Ljava/lang/String;)Lcom/hierynomus/smbj/share/File;
    .locals 8

    .line 1
    sget-object v0, Lcom/hierynomus/msdtyp/AccessMask;->FILE_READ_DATA:Lcom/hierynomus/msdtyp/AccessMask;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    sget-object v5, Lcom/hierynomus/mssmb2/SMB2ShareAccess;->ALL:Ljava/util/Set;

    .line 8
    .line 9
    sget-object v6, Lcom/hierynomus/mssmb2/SMB2CreateDisposition;->FILE_OPEN:Lcom/hierynomus/mssmb2/SMB2CreateDisposition;

    .line 10
    .line 11
    const/4 v7, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p2

    .line 15
    invoke-virtual/range {v1 .. v7}, Lcom/hierynomus/smbj/share/DiskShare;->openFile(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Lcom/hierynomus/mssmb2/SMB2CreateDisposition;Ljava/util/Set;)Lcom/hierynomus/smbj/share/File;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method private processSmbFileUrl(Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    iget-object v3, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    iget-object v4, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    iget-object v5, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    iget-object v6, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->port:Ljava/lang/String;

    move-object v1, p0

    move-object v2, p1

    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->processSmbFileUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private releaseAll(Lcom/hierynomus/smbj/SMBClient;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->autoCloseables:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, [Ljava/lang/AutoCloseable;

    .line 18
    .line 19
    array-length v2, v1

    .line 20
    const/4 v3, 0x0

    .line 21
    :goto_0
    if-ge v3, v2, :cond_0

    .line 22
    .line 23
    aget-object v4, v1, v3

    .line 24
    .line 25
    :try_start_0
    invoke-interface {v4}, Ljava/lang/AutoCloseable;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    :catch_0
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->autoCloseables:Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 34
    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    :try_start_1
    invoke-virtual {p1}, Lcom/hierynomus/smbj/SMBClient;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 44
    .line 45
    .line 46
    :cond_2
    :goto_1
    return-void
.end method

.method private stripSameCue(Ljava/util/Map;Ljava/util/List;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object p2

    .line 8
    :cond_0
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const-string v3, "."

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-virtual {v1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-interface {p1, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_1

    .line 48
    .line 49
    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    new-instance p2, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-direct {p2, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 60
    .line 61
    .line 62
    return-object p2
.end method

.method private updateList(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;>;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;",
            ")V"
        }
    .end annotation

    .line 1
    if-eqz p6, :cond_1

    .line 2
    .line 3
    invoke-virtual {p6}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->isDirectory()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {p2, p6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-interface {p3, p6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 17
    .line 18
    .line 19
    move-result-object p6

    .line 20
    invoke-virtual {p6, p2}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->sortSmbFile(Ljava/util/List;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    invoke-direct {p0, p5, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->stripSameCue(Ljava/util/Map;Ljava/util/List;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 28
    .line 29
    .line 30
    move-result-object p5

    .line 31
    invoke-virtual {p5, p3}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->sortSmbFile(Ljava/util/List;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    invoke-interface {p4}, Ljava/util/List;->clear()V

    .line 35
    .line 36
    .line 37
    invoke-interface {p4, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 38
    .line 39
    .line 40
    invoke-interface {p4, p3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 41
    .line 42
    .line 43
    const-string p5, "dir_list"

    .line 44
    .line 45
    invoke-interface {p1, p5, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    const-string p2, "file_list"

    .line 49
    .line 50
    invoke-interface {p1, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    const-string p2, "everything"

    .line 54
    .line 55
    invoke-interface {p1, p2, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    if-eqz p7, :cond_2

    .line 59
    .line 60
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 61
    .line 62
    .line 63
    move-result-wide p2

    .line 64
    iget-wide p4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->lastOnProgressAt:J

    .line 65
    .line 66
    sub-long/2addr p2, p4

    .line 67
    const-wide/16 p4, 0x3e8

    .line 68
    .line 69
    cmp-long p6, p2, p4

    .line 70
    .line 71
    if-ltz p6, :cond_2

    .line 72
    .line 73
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 74
    .line 75
    .line 76
    move-result-wide p2

    .line 77
    iput-wide p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->lastOnProgressAt:J

    .line 78
    .line 79
    invoke-interface {p7, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onProgress(Ljava/util/Map;)V

    .line 80
    .line 81
    .line 82
    :cond_2
    return-void
.end method


# virtual methods
.method public getCurrentDevice()Lcom/hiby/music/sdk/net/smb/SmbDevice;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRootFileUrl(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getRootPath(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getSmbFile(Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/HiBySmbFile;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###hasCredentialFileUrl->"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "getSmbFile"

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-static {p1, v0, v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->open(Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;)Lcom/hiby/music/sdk/net/smb/SmbSessionFile;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    return-object v1

    .line 31
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$1;

    .line 32
    .line 33
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;Lcom/hiby/music/sdk/net/smb/SmbSessionFile;)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public loadSmbFileList(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->mFilePool:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$SambaFileThread;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$SambaFileThread;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public login(Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->setDevice(Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->getRootFileUrl(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->mFilePool:Ljava/util/concurrent/ExecutorService;

    .line 9
    .line 10
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$SambaLoginThread;

    .line 11
    .line 12
    invoke-direct {v2, p0, v0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$SambaLoginThread;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public processSmbFileUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 2
    const-string v4, "type_smb_plugin_smbj_rpc"

    move-object v0, p1

    move-object v1, p2

    move-object v2, p3

    move-object v3, p4

    move-object v5, p5

    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->processSmbFileUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public setDevice(Lcom/hiby/music/sdk/net/smb/SmbDevice;)V
    .locals 2

    .line 1
    const-string v0, "utf-8"

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 4
    .line 5
    :try_start_0
    iget-object v1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v1, v0}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iput-object v1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 14
    .line 15
    iget-object v1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1, v0}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception p1

    .line 25
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public testLoadSmbFileList(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->loadSmbFileListImpl(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public testLogin(Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->getRootFileUrl(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->loginImpl(Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
