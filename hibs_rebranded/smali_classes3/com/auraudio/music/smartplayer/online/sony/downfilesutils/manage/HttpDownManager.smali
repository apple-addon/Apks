.class public Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static volatile INSTANCE:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;


# instance fields
.field private downInfos:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;",
            ">;"
        }
    .end annotation
.end field

.field private subMap:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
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
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->downInfos:Ljava/util/Set;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->subMap:Ljava/util/HashMap;

    .line 17
    .line 18
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->INSTANCE:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->INSTANCE:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->INSTANCE:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->INSTANCE:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;

    .line 27
    .line 28
    return-object v0
.end method


# virtual methods
.method public deleteDown(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->stopDown(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/io/File;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getSavePath()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public encryptFile(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;)V
    .locals 22

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    new-instance v1, Ljava/io/File;

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v3, "com"

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :try_start_0
    new-instance v2, Ljava/io/File;

    .line 26
    .line 27
    new-instance v3, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v4, "tem"

    .line 36
    .line 37
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/io/File;->length()J

    .line 48
    .line 49
    .line 50
    move-result-wide v10

    .line 51
    new-instance v3, Ljava/io/FileInputStream;

    .line 52
    .line 53
    invoke-direct {v3, v2}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 54
    .line 55
    .line 56
    new-instance v12, Ljava/io/BufferedOutputStream;

    .line 57
    .line 58
    new-instance v4, Ljava/io/FileOutputStream;

    .line 59
    .line 60
    invoke-direct {v4, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 61
    .line 62
    .line 63
    const/high16 v5, 0x400000

    .line 64
    .line 65
    invoke-direct {v12, v4, v5}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->getBytes()[B

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->getBytes()[B

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    new-instance v6, Ljavax/crypto/spec/SecretKeySpec;

    .line 77
    .line 78
    const-string v7, "AES"

    .line 79
    .line 80
    invoke-direct {v6, v4, v7}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v7, Ljavax/crypto/spec/IvParameterSpec;

    .line 84
    .line 85
    invoke-direct {v7, v5}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V

    .line 86
    .line 87
    .line 88
    const-string v8, "AES/OFB/NoPadding"

    .line 89
    .line 90
    invoke-static {v8}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    .line 91
    .line 92
    .line 93
    move-result-object v13

    .line 94
    const/4 v8, 0x1

    .line 95
    invoke-virtual {v13, v8, v6, v7}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    .line 96
    .line 97
    .line 98
    const/16 v14, 0x800

    .line 99
    .line 100
    new-array v15, v14, [B

    .line 101
    .line 102
    const/16 v6, 0x48

    .line 103
    .line 104
    const/4 v9, 0x0

    .line 105
    aput-byte v6, v15, v9

    .line 106
    .line 107
    const/16 v6, 0x53

    .line 108
    .line 109
    aput-byte v6, v15, v8

    .line 110
    .line 111
    const/4 v6, 0x2

    .line 112
    const/16 v7, 0x43

    .line 113
    .line 114
    aput-byte v7, v15, v6

    .line 115
    .line 116
    const/4 v6, 0x3

    .line 117
    aput-byte v9, v15, v6

    .line 118
    .line 119
    const/4 v6, 0x4

    .line 120
    aput-byte v8, v15, v6

    .line 121
    .line 122
    const/4 v6, 0x5

    .line 123
    aput-byte v9, v15, v6

    .line 124
    .line 125
    const/4 v6, 0x6

    .line 126
    aput-byte v9, v15, v6

    .line 127
    .line 128
    const/4 v6, 0x7

    .line 129
    aput-byte v9, v15, v6

    .line 130
    .line 131
    const/16 v6, 0x8

    .line 132
    .line 133
    const/16 v7, 0x10

    .line 134
    .line 135
    invoke-static {v4, v9, v15, v6, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 136
    .line 137
    .line 138
    const/16 v4, 0x18

    .line 139
    .line 140
    invoke-static {v5, v9, v15, v4, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 141
    .line 142
    .line 143
    const/16 v4, 0x28

    .line 144
    .line 145
    invoke-virtual {v12, v15, v9, v4}, Ljava/io/BufferedOutputStream;->write([BII)V

    .line 146
    .line 147
    .line 148
    const-wide/16 v4, 0x0

    .line 149
    .line 150
    :goto_0
    invoke-virtual {v3, v15}, Ljava/io/FileInputStream;->read([B)I

    .line 151
    .line 152
    .line 153
    move-result v6

    .line 154
    const/4 v7, -0x1

    .line 155
    if-eq v6, v7, :cond_0

    .line 156
    .line 157
    invoke-virtual {v13, v15, v9, v14}, Ljavax/crypto/Cipher;->doFinal([BII)[B

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    array-length v8, v7

    .line 162
    invoke-virtual {v12, v7, v9, v8}, Ljava/io/BufferedOutputStream;->write([BII)V

    .line 163
    .line 164
    .line 165
    int-to-long v6, v6

    .line 166
    add-long v16, v4, v6

    .line 167
    .line 168
    const-wide/16 v4, 0x32

    .line 169
    .line 170
    mul-long v6, v10, v4

    .line 171
    .line 172
    const-wide/16 v18, 0x64

    .line 173
    .line 174
    div-long v6, v6, v18

    .line 175
    .line 176
    mul-long v20, v16, v4

    .line 177
    .line 178
    div-long v20, v20, v18

    .line 179
    .line 180
    add-long v6, v6, v20

    .line 181
    .line 182
    mul-long v6, v6, v18

    .line 183
    .line 184
    div-long v5, v6, v4

    .line 185
    .line 186
    const/16 v18, 0x0

    .line 187
    .line 188
    move-object/from16 v4, p4

    .line 189
    .line 190
    move-wide v7, v10

    .line 191
    const/16 v19, 0x0

    .line 192
    .line 193
    move/from16 v9, v18

    .line 194
    .line 195
    invoke-virtual/range {v4 .. v9}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->update(JJZ)V

    .line 196
    .line 197
    .line 198
    move-wide/from16 v4, v16

    .line 199
    .line 200
    const/4 v9, 0x0

    .line 201
    goto :goto_0

    .line 202
    :catch_0
    move-exception v0

    .line 203
    goto :goto_1

    .line 204
    :cond_0
    invoke-virtual {v3}, Ljava/io/FileInputStream;->close()V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v12}, Ljava/io/OutputStream;->close()V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 211
    .line 212
    .line 213
    new-instance v2, Ljava/io/File;

    .line 214
    .line 215
    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v1, v2}, Ljava/io/File;->renameTo(Ljava/io/File;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 219
    .line 220
    .line 221
    goto :goto_2

    .line 222
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 226
    .line 227
    .line 228
    :goto_2
    return-void
.end method

.method public getDownInfos()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->downInfos:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public pause(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;->PAUSE:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->setState(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getListener()LV5/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LV5/a;->onPuase()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->subMap:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getUrl()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->subMap:Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getUrl()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->setCancel()V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->subMap:Ljava/util/HashMap;

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getUrl()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method public pauseAll()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->downInfos:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->pause(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->subMap:Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->downInfos:Ljava/util/Set;

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public startDown(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;Ljava/lang/String;)V
    .locals 6

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->subMap:Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getUrl()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto/16 :goto_1

    .line 16
    .line 17
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;

    .line 18
    .line 19
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;-><init>(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->subMap:Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getUrl()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->downInfos:Ljava/util/Set;

    .line 32
    .line 33
    invoke-interface {v1, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getService()Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/HttpService;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadInterceptor;

    .line 45
    .line 46
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownloadInterceptor;-><init>(LS5/a;)V

    .line 47
    .line 48
    .line 49
    new-instance v2, Lokhttp3/OkHttpClient$Builder;

    .line 50
    .line 51
    invoke-direct {v2}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getConnectionTime()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    int-to-long v3, v3

    .line 59
    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 60
    .line 61
    invoke-virtual {v2, v3, v4, v5}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, v1}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 65
    .line 66
    .line 67
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getSSLSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getX509TrustManager()Ljavax/net/ssl/X509TrustManager;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-virtual {v2, v1, v3}, Lokhttp3/OkHttpClient$Builder;->sslSocketFactory(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)Lokhttp3/OkHttpClient$Builder;

    .line 84
    .line 85
    .line 86
    new-instance v1, Lretrofit2/Retrofit$Builder;

    .line 87
    .line 88
    invoke-direct {v1}, Lretrofit2/Retrofit$Builder;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v1, v2}, Lretrofit2/Retrofit$Builder;->client(Lokhttp3/OkHttpClient;)Lretrofit2/Retrofit$Builder;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    new-instance v2, Lcom/google/gson/Gson;

    .line 100
    .line 101
    invoke-direct {v2}, Lcom/google/gson/Gson;-><init>()V

    .line 102
    .line 103
    .line 104
    invoke-static {v2}, Lretrofit2/converter/gson/GsonConverterFactory;->create(Lcom/google/gson/Gson;)Lretrofit2/converter/gson/GsonConverterFactory;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v1, v2}, Lretrofit2/Retrofit$Builder;->addConverterFactory(Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-static {}, Lo7/g;->a()Lo7/g;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v1, v2}, Lretrofit2/Retrofit$Builder;->addCallAdapterFactory(Lretrofit2/CallAdapter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getBaseUrl()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v1, v2}, Lretrofit2/Retrofit$Builder;->baseUrl(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v1}, Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    const-class v2, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/HttpService;

    .line 133
    .line 134
    invoke-virtual {v1, v2}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/HttpService;

    .line 139
    .line 140
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->setService(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/HttpService;)V

    .line 141
    .line 142
    .line 143
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 144
    .line 145
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 146
    .line 147
    .line 148
    const-string v3, "bytes="

    .line 149
    .line 150
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getReadLength()J

    .line 154
    .line 155
    .line 156
    move-result-wide v3

    .line 157
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    const-string v3, "-"

    .line 161
    .line 162
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getUrl()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    invoke-interface {v1, v2, v3}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/HttpService;->download(Ljava/lang/String;Ljava/lang/String;)Lja/l;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-virtual {v1, v2}, Lja/l;->f6(Lja/J;)Lja/l;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    invoke-virtual {v1, v2}, Lja/l;->M7(Lja/J;)Lja/l;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    new-instance v2, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;

    .line 194
    .line 195
    invoke-direct {v2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;-><init>()V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1, v2}, Lja/l;->n5(Lra/o;)Lja/l;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    new-instance v2, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;

    .line 203
    .line 204
    invoke-direct {v2, p0, p2, p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager$1;-><init>(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v1, v2}, Lja/l;->E3(Lra/o;)Lja/l;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    invoke-virtual {p1, p2}, Lja/l;->f4(Lja/J;)Lja/l;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    invoke-virtual {p1, v0}, Lja/l;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 220
    .line 221
    .line 222
    :cond_2
    :goto_1
    return-void
.end method

.method public stopAllDown()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->downInfos:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->stopDown(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->subMap:Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->downInfos:Ljava/util/Set;

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public stopDown(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;->STOP:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->setState(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getListener()LV5/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LV5/a;->onStop()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->subMap:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getUrl()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->subMap:Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getUrl()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/ApiDownSubscriber;->setCancel()V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/manage/HttpDownManager;->subMap:Ljava/util/HashMap;

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getUrl()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method public writeCache(Lokhttp3/ResponseBody;Ljava/io/File;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    :try_start_0
    invoke-virtual {p2}, Ljava/io/File;->createNewFile()Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catch_0
    move-exception v0

    .line 29
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    :goto_0
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getCountLength()J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    const-wide/16 v2, 0x0

    .line 37
    .line 38
    cmp-long v4, v0, v2

    .line 39
    .line 40
    if-nez v4, :cond_2

    .line 41
    .line 42
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->contentLength()J

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getCountLength()J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    :goto_1
    new-instance v2, Ljava/io/RandomAccessFile;

    .line 52
    .line 53
    const-string v3, "rwd"

    .line 54
    .line 55
    invoke-direct {v2, p2, v3}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2}, Ljava/io/RandomAccessFile;->getChannel()Ljava/nio/channels/FileChannel;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    sget-object v5, Ljava/nio/channels/FileChannel$MapMode;->READ_WRITE:Ljava/nio/channels/FileChannel$MapMode;

    .line 63
    .line 64
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getReadLength()J

    .line 65
    .line 66
    .line 67
    move-result-wide v6

    .line 68
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getReadLength()J

    .line 69
    .line 70
    .line 71
    move-result-wide v3

    .line 72
    sub-long v8, v0, v3

    .line 73
    .line 74
    move-object v4, p2

    .line 75
    invoke-virtual/range {v4 .. v9}, Ljava/nio/channels/FileChannel;->map(Ljava/nio/channels/FileChannel$MapMode;JJ)Ljava/nio/MappedByteBuffer;

    .line 76
    .line 77
    .line 78
    move-result-object p3

    .line 79
    const/16 v0, 0x2000

    .line 80
    .line 81
    new-array v0, v0, [B

    .line 82
    .line 83
    :goto_2
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v1, v0}, Ljava/io/InputStream;->read([B)I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    const/4 v3, -0x1

    .line 92
    if-eq v1, v3, :cond_3

    .line 93
    .line 94
    const/4 v3, 0x0

    .line 95
    invoke-virtual {p3, v0, v3, v1}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_3
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p2}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2}, Ljava/io/RandomAccessFile;->close()V

    .line 110
    .line 111
    .line 112
    return-void
.end method

.method public writeLargeCache(Lokhttp3/ResponseBody;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v1, Ljava/io/File;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p2

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v2, "tem"

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 40
    .line 41
    .line 42
    :cond_0
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_1

    .line 47
    .line 48
    :try_start_0
    invoke-virtual {v1}, Ljava/io/File;->createNewFile()Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catch_0
    move-exception v0

    .line 53
    move-object v2, v0

    .line 54
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    :goto_0
    invoke-virtual/range {p3 .. p3}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getCountLength()J

    .line 58
    .line 59
    .line 60
    move-result-wide v2

    .line 61
    const-wide/16 v4, 0x0

    .line 62
    .line 63
    cmp-long v0, v2, v4

    .line 64
    .line 65
    if-nez v0, :cond_2

    .line 66
    .line 67
    invoke-virtual/range {p1 .. p1}, Lokhttp3/ResponseBody;->contentLength()J

    .line 68
    .line 69
    .line 70
    move-result-wide v2

    .line 71
    goto :goto_1

    .line 72
    :cond_2
    invoke-virtual/range {p3 .. p3}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getCountLength()J

    .line 73
    .line 74
    .line 75
    move-result-wide v2

    .line 76
    :goto_1
    new-instance v0, Ljava/io/RandomAccessFile;

    .line 77
    .line 78
    const-string v6, "rwd"

    .line 79
    .line 80
    invoke-direct {v0, v1, v6}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getChannel()Ljava/nio/channels/FileChannel;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    const-wide/16 v6, 0x1

    .line 88
    .line 89
    const-wide/32 v13, 0x7fffffff

    .line 90
    .line 91
    .line 92
    cmp-long v8, v2, v13

    .line 93
    .line 94
    if-lez v8, :cond_4

    .line 95
    .line 96
    rem-long v8, v2, v13

    .line 97
    .line 98
    cmp-long v10, v8, v4

    .line 99
    .line 100
    if-nez v10, :cond_3

    .line 101
    .line 102
    div-long v6, v2, v13

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_3
    div-long v8, v2, v13

    .line 106
    .line 107
    add-long/2addr v8, v6

    .line 108
    move-wide v6, v8

    .line 109
    :goto_2
    move-wide v15, v6

    .line 110
    move-wide v6, v13

    .line 111
    goto :goto_3

    .line 112
    :cond_4
    move-wide v15, v6

    .line 113
    move-wide v6, v2

    .line 114
    :goto_3
    const/4 v11, 0x0

    .line 115
    move-wide/from16 v17, v6

    .line 116
    .line 117
    const/4 v6, 0x0

    .line 118
    :goto_4
    int-to-long v7, v6

    .line 119
    cmp-long v9, v7, v15

    .line 120
    .line 121
    if-gez v9, :cond_7

    .line 122
    .line 123
    sget-object v8, Ljava/nio/channels/FileChannel$MapMode;->READ_WRITE:Ljava/nio/channels/FileChannel$MapMode;

    .line 124
    .line 125
    move-object v7, v1

    .line 126
    move-wide v9, v4

    .line 127
    const/4 v13, 0x0

    .line 128
    move-wide/from16 v11, v17

    .line 129
    .line 130
    invoke-virtual/range {v7 .. v12}, Ljava/nio/channels/FileChannel;->map(Ljava/nio/channels/FileChannel$MapMode;JJ)Ljava/nio/MappedByteBuffer;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    const/16 v8, 0x2000

    .line 135
    .line 136
    new-array v9, v8, [B

    .line 137
    .line 138
    const/4 v11, 0x0

    .line 139
    :goto_5
    invoke-virtual/range {p1 .. p1}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    .line 140
    .line 141
    .line 142
    move-result-object v10

    .line 143
    invoke-virtual {v10, v9}, Ljava/io/InputStream;->read([B)I

    .line 144
    .line 145
    .line 146
    move-result v10

    .line 147
    const/4 v12, -0x1

    .line 148
    if-eq v10, v12, :cond_6

    .line 149
    .line 150
    invoke-virtual {v7, v9, v13, v10}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 151
    .line 152
    .line 153
    add-int/2addr v11, v10

    .line 154
    int-to-long v13, v11

    .line 155
    move v12, v11

    .line 156
    int-to-long v10, v8

    .line 157
    sub-long v10, v17, v10

    .line 158
    .line 159
    cmp-long v19, v13, v10

    .line 160
    .line 161
    move v11, v12

    .line 162
    if-lez v19, :cond_5

    .line 163
    .line 164
    goto :goto_6

    .line 165
    :cond_5
    const/4 v13, 0x0

    .line 166
    goto :goto_5

    .line 167
    :cond_6
    :goto_6
    int-to-long v7, v11

    .line 168
    add-long/2addr v4, v7

    .line 169
    sub-long v7, v2, v4

    .line 170
    .line 171
    const-wide/32 v9, 0x7fffffff

    .line 172
    .line 173
    .line 174
    invoke-static {v7, v8, v9, v10}, Ljava/lang/Math;->min(JJ)J

    .line 175
    .line 176
    .line 177
    move-result-wide v17

    .line 178
    add-int/lit8 v6, v6, 0x1

    .line 179
    .line 180
    move-wide v13, v9

    .line 181
    const/4 v11, 0x0

    .line 182
    goto :goto_4

    .line 183
    :cond_7
    invoke-virtual/range {p1 .. p1}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V

    .line 188
    .line 189
    .line 190
    if-eqz v1, :cond_8

    .line 191
    .line 192
    invoke-virtual {v1}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V

    .line 193
    .line 194
    .line 195
    :cond_8
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->close()V

    .line 196
    .line 197
    .line 198
    return-void
.end method
