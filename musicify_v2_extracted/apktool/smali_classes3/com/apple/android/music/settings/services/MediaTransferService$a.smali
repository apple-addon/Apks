.class public final Lcom/apple/android/music/settings/services/MediaTransferService$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings/services/MediaTransferService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final a:Lcom/apple/android/music/download/g;

.field public final synthetic b:Lcom/apple/android/music/settings/services/MediaTransferService;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/services/MediaTransferService;Lcom/apple/android/music/download/g;Lcom/apple/android/music/download/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings/services/MediaTransferService$a;->b:Lcom/apple/android/music/settings/services/MediaTransferService;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/settings/services/MediaTransferService$a;->a:Lcom/apple/android/music/download/g;

    .line 7
    .line 8
    return-void
.end method

.method public static b(Ljava/io/File;Ljava/io/File;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Ljava/io/FileInputStream;

    .line 3
    .line 4
    invoke-direct {v1, p0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 5
    .line 6
    .line 7
    :try_start_1
    new-instance p0, Ljava/io/FileOutputStream;

    .line 8
    .line 9
    invoke-direct {p0, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 10
    .line 11
    .line 12
    const/high16 p1, 0x100000

    .line 13
    .line 14
    :try_start_2
    new-array p1, p1, [B

    .line 15
    .line 16
    :goto_0
    invoke-virtual {v1, p1}, Ljava/io/InputStream;->read([B)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-lez v0, :cond_0

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-virtual {p0, p1, v2, v0}, Ljava/io/OutputStream;->write([BII)V
    :try_end_2
    .catch Ljava/io/FileNotFoundException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    :goto_1
    move-object v0, v1

    .line 29
    goto :goto_4

    .line 30
    :catch_0
    move-exception p1

    .line 31
    :goto_2
    move-object v0, v1

    .line 32
    goto :goto_3

    .line 33
    :cond_0
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/io/OutputStream;->close()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :catchall_1
    move-exception p1

    .line 41
    move-object p0, v0

    .line 42
    goto :goto_1

    .line 43
    :catch_1
    move-exception p1

    .line 44
    move-object p0, v0

    .line 45
    goto :goto_2

    .line 46
    :catchall_2
    move-exception p1

    .line 47
    move-object p0, v0

    .line 48
    goto :goto_4

    .line 49
    :catch_2
    move-exception p1

    .line 50
    move-object p0, v0

    .line 51
    :goto_3
    :try_start_3
    sget-object v1, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/io/OutputStream;->close()V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :catchall_3
    move-exception p1

    .line 64
    :goto_4
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Ljava/io/OutputStream;->close()V

    .line 68
    .line 69
    .line 70
    throw p1
.end method


# virtual methods
.method public final a(Ljava/io/File;Ljava/io/File;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/concurrent/atomic/AtomicInteger;)Z
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    invoke-virtual/range {p1 .. p1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v3, :cond_7

    .line 11
    .line 12
    array-length v0, v3

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto/16 :goto_6

    .line 16
    .line 17
    :cond_0
    sget-object v0, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 18
    .line 19
    iget-object v5, v1, Lcom/apple/android/music/settings/services/MediaTransferService$a;->b:Lcom/apple/android/music/settings/services/MediaTransferService;

    .line 20
    .line 21
    array-length v6, v3

    .line 22
    const/4 v7, 0x0

    .line 23
    move v8, v7

    .line 24
    :goto_0
    if-ge v8, v6, :cond_7

    .line 25
    .line 26
    aget-object v9, v3, v8

    .line 27
    .line 28
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget-object v0, v5, Lcom/apple/android/music/settings/services/MediaTransferService;->b:Llh/b;

    .line 35
    .line 36
    new-instance v1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;

    .line 37
    .line 38
    sget-object v2, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->CANCELLED:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 39
    .line 40
    invoke-direct {v1, v4, v2}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;-><init>(ZLcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return v7

    .line 47
    :cond_1
    :try_start_0
    new-instance v0, Ljava/io/File;

    .line 48
    .line 49
    invoke-virtual {v9}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v10

    .line 53
    invoke-direct {v0, v2, v10}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v9}, Ljava/io/File;->isDirectory()Z

    .line 57
    .line 58
    .line 59
    move-result v10

    .line 60
    if-nez v10, :cond_3

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/io/File;->createNewFile()Z

    .line 63
    .line 64
    .line 65
    move-result v10

    .line 66
    if-eqz v10, :cond_3

    .line 67
    .line 68
    new-instance v10, Ljava/io/FileInputStream;

    .line 69
    .line 70
    invoke-direct {v10, v9}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v10}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 74
    .line 75
    .line 76
    move-result-object v11

    .line 77
    new-instance v10, Ljava/io/FileOutputStream;

    .line 78
    .line 79
    invoke-direct {v10, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v10}, Ljava/io/FileOutputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 83
    .line 84
    .line 85
    move-result-object v16

    .line 86
    invoke-virtual {v11}, Ljava/nio/channels/FileChannel;->size()J

    .line 87
    .line 88
    .line 89
    move-result-wide v12

    .line 90
    const-wide/32 v14, 0x61a8000

    .line 91
    .line 92
    .line 93
    cmp-long v10, v12, v14

    .line 94
    .line 95
    if-ltz v10, :cond_2

    .line 96
    .line 97
    invoke-static {v9, v0}, Lcom/apple/android/music/settings/services/MediaTransferService$a;->b(Ljava/io/File;Ljava/io/File;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :catch_0
    move-exception v0

    .line 102
    move-object/from16 v12, p3

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :catch_1
    move-exception v0

    .line 106
    goto :goto_3

    .line 107
    :catch_2
    move-exception v0

    .line 108
    move-object/from16 v12, p3

    .line 109
    .line 110
    goto/16 :goto_4

    .line 111
    .line 112
    :cond_2
    invoke-virtual {v11}, Ljava/nio/channels/FileChannel;->size()J

    .line 113
    .line 114
    .line 115
    move-result-wide v14

    .line 116
    const-wide/16 v12, 0x0

    .line 117
    .line 118
    invoke-virtual/range {v11 .. v16}, Ljava/nio/channels/FileChannel;->transferTo(JJLjava/nio/channels/WritableByteChannel;)J

    .line 119
    .line 120
    .line 121
    :goto_1
    invoke-virtual/range {p3 .. p3}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 122
    .line 123
    .line 124
    move-result-wide v10

    .line 125
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 126
    .line 127
    .line 128
    move-result-wide v12
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/nio/channels/ClosedByInterruptException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 129
    add-long/2addr v10, v12

    .line 130
    move-object/from16 v12, p3

    .line 131
    .line 132
    :try_start_1
    invoke-virtual {v12, v10, v11}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 133
    .line 134
    .line 135
    const-string v10, "download.nfo"

    .line 136
    .line 137
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_4

    .line 146
    .line 147
    sget-object v0, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->Companion:Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;

    .line 148
    .line 149
    invoke-virtual {v0, v2}, Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;->deserializing(Ljava/io/File;)Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 150
    .line 151
    .line 152
    move-result-object v10

    .line 153
    new-instance v13, Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 154
    .line 155
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v14

    .line 159
    invoke-virtual {v10}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getMasterManifest()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v15

    .line 163
    invoke-virtual {v10}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getPlaylistManifest()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v16

    .line 167
    invoke-virtual {v10}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getAssetFilename()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v17

    .line 171
    invoke-virtual {v10}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getVariantIndex()I

    .line 172
    .line 173
    .line 174
    move-result v18

    .line 175
    invoke-virtual {v10}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getAssetSize()J

    .line 176
    .line 177
    .line 178
    move-result-wide v19

    .line 179
    invoke-direct/range {v13 .. v20}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJ)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0, v2, v13}, Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;->serializing(Ljava/io/File;Lcom/apple/android/music/playback/util/HlsDownloadInfo;)V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Ljava/nio/channels/ClosedByInterruptException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_3

    .line 183
    .line 184
    .line 185
    goto :goto_5

    .line 186
    :catch_3
    move-exception v0

    .line 187
    goto :goto_2

    .line 188
    :catch_4
    move-exception v0

    .line 189
    goto :goto_4

    .line 190
    :cond_3
    move-object/from16 v12, p3

    .line 191
    .line 192
    goto :goto_5

    .line 193
    :goto_2
    sget-object v10, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 194
    .line 195
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    iget-object v0, v5, Lcom/apple/android/music/settings/services/MediaTransferService;->c:LF/b;

    .line 199
    .line 200
    invoke-virtual {v9}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v10

    .line 204
    invoke-virtual {v0, v10}, LF/b;->add(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    goto :goto_5

    .line 208
    :goto_3
    sget-object v1, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 209
    .line 210
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    iget-object v0, v5, Lcom/apple/android/music/settings/services/MediaTransferService;->b:Llh/b;

    .line 214
    .line 215
    new-instance v1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;

    .line 216
    .line 217
    sget-object v2, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->CANCELLED:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 218
    .line 219
    invoke-direct {v1, v7, v2}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;-><init>(ZLcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    return v7

    .line 226
    :goto_4
    sget-object v10, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 227
    .line 228
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    iget-object v0, v5, Lcom/apple/android/music/settings/services/MediaTransferService;->c:LF/b;

    .line 232
    .line 233
    invoke-virtual {v9}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v10

    .line 237
    invoke-virtual {v0, v10}, LF/b;->add(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    :cond_4
    :goto_5
    invoke-virtual {v9}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    const-string v10, ".mp4"

    .line 245
    .line 246
    invoke-virtual {v0, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    if-nez v0, :cond_5

    .line 251
    .line 252
    invoke-virtual {v9}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    const-string v10, ".m4p"

    .line 257
    .line 258
    invoke-virtual {v0, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    if-eqz v0, :cond_6

    .line 263
    .line 264
    :cond_5
    iget-object v0, v5, Lcom/apple/android/music/settings/services/MediaTransferService;->b:Llh/b;

    .line 265
    .line 266
    new-instance v10, Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;

    .line 267
    .line 268
    invoke-virtual {v12}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 269
    .line 270
    .line 271
    invoke-virtual {v9}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    invoke-virtual/range {p4 .. p4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 275
    .line 276
    .line 277
    move-result v9

    .line 278
    iget v11, v5, Lcom/apple/android/music/settings/services/MediaTransferService;->d:I

    .line 279
    .line 280
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 281
    .line 282
    .line 283
    iput v9, v10, Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;->a:I

    .line 284
    .line 285
    iput v11, v10, Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;->c:I

    .line 286
    .line 287
    iget-object v9, v1, Lcom/apple/android/music/settings/services/MediaTransferService$a;->a:Lcom/apple/android/music/download/g;

    .line 288
    .line 289
    iput-object v9, v10, Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;->b:Lcom/apple/android/music/download/g;

    .line 290
    .line 291
    invoke-virtual {v0, v10}, Llh/b;->f(Ljava/lang/Object;)V

    .line 292
    .line 293
    .line 294
    invoke-virtual/range {p4 .. p4}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 295
    .line 296
    .line 297
    :cond_6
    add-int/2addr v8, v4

    .line 298
    goto/16 :goto_0

    .line 299
    .line 300
    :cond_7
    :goto_6
    return v4
.end method

.method public final run()V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v2, 0x1

    .line 4
    iget-object v3, v1, Lcom/apple/android/music/settings/services/MediaTransferService$a;->b:Lcom/apple/android/music/settings/services/MediaTransferService;

    .line 5
    .line 6
    const/16 v0, 0xa

    .line 7
    .line 8
    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V

    .line 9
    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    :try_start_0
    sget-object v0, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    .line 13
    .line 14
    sget-object v5, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 15
    .line 16
    invoke-static {}, Ls8/j;->e()Ls8/j$a;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    sget-object v6, Lcom/apple/android/music/download/g;->APPSPACE:Lcom/apple/android/music/download/g;

    .line 21
    .line 22
    if-ne v6, v0, :cond_0

    .line 23
    .line 24
    invoke-static {}, Ls8/j;->e()Ls8/j$a;

    .line 25
    .line 26
    .line 27
    move-result-object v7

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    new-instance v8, Ljava/io/File;

    .line 34
    .line 35
    invoke-virtual {v7}, Landroid/content/Context;->getNoBackupFilesDir()Ljava/io/File;

    .line 36
    .line 37
    .line 38
    move-result-object v7

    .line 39
    const-string v9, "assets"

    .line 40
    .line 41
    invoke-direct {v8, v7, v9}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_4

    .line 42
    .line 43
    .line 44
    move-object v7, v8

    .line 45
    :goto_0
    if-nez v5, :cond_1

    .line 46
    .line 47
    iget-object v0, v3, Lcom/apple/android/music/settings/services/MediaTransferService;->b:Llh/b;

    .line 48
    .line 49
    new-instance v1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;

    .line 50
    .line 51
    sget-object v2, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->FAIL_FILE_NOT_FOUND:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 52
    .line 53
    invoke-direct {v1, v4, v2}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;-><init>(ZLcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    if-nez v7, :cond_2

    .line 61
    .line 62
    iget-object v0, v3, Lcom/apple/android/music/settings/services/MediaTransferService;->b:Llh/b;

    .line 63
    .line 64
    new-instance v1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;

    .line 65
    .line 66
    sget-object v2, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->FAIL_FILE_NOT_FOUND:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 67
    .line 68
    invoke-direct {v1, v4, v2}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;-><init>(ZLcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_2
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    if-nez v8, :cond_3

    .line 80
    .line 81
    iget-object v0, v3, Lcom/apple/android/music/settings/services/MediaTransferService;->b:Llh/b;

    .line 82
    .line 83
    new-instance v1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;

    .line 84
    .line 85
    sget-object v2, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->FAIL_IOEXCEPTION:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 86
    .line 87
    invoke-direct {v1, v4, v2}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;-><init>(ZLcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_3
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    invoke-static {v8}, Lcom/apple/android/music/download/a;->b(Landroid/content/Context;)Ljava/io/File;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    if-eqz v8, :cond_22

    .line 103
    .line 104
    invoke-virtual {v8}, Ljava/io/File;->exists()Z

    .line 105
    .line 106
    .line 107
    move-result v9

    .line 108
    if-nez v9, :cond_4

    .line 109
    .line 110
    goto/16 :goto_16

    .line 111
    .line 112
    :cond_4
    iget-object v9, v1, Lcom/apple/android/music/settings/services/MediaTransferService$a;->a:Lcom/apple/android/music/download/g;

    .line 113
    .line 114
    if-ne v9, v0, :cond_5

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_5
    if-ne v9, v6, :cond_21

    .line 118
    .line 119
    move-object v5, v7

    .line 120
    :goto_1
    sget-object v0, Lcom/apple/android/music/settings/services/MediaTransferService$b;->ONGOING:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 121
    .line 122
    sget-object v6, Lcom/apple/android/music/settings/services/MediaTransferService$b;->PAUSED:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 123
    .line 124
    const-string v7, "Illegal progress state for media transfer - ProgressState.PAUSED "

    .line 125
    .line 126
    if-eq v0, v6, :cond_20

    .line 127
    .line 128
    sput-object v0, Lcom/apple/android/music/settings/services/MediaTransferService;->f:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 129
    .line 130
    const/4 v6, 0x0

    .line 131
    :try_start_1
    invoke-static {v8}, Lcom/apple/android/music/settings/services/MediaTransferService;->b(Ljava/io/File;)Ljava/util/ArrayList;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 140
    .line 141
    .line 142
    move-result v10

    .line 143
    if-eqz v10, :cond_8

    .line 144
    .line 145
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v10

    .line 149
    check-cast v10, Ljava/io/File;

    .line 150
    .line 151
    invoke-virtual {v8}, Ljava/io/File;->exists()Z

    .line 152
    .line 153
    .line 154
    move-result v11

    .line 155
    if-eqz v11, :cond_6

    .line 156
    .line 157
    invoke-virtual {v10}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v11

    .line 161
    const-string v12, "sinf1"

    .line 162
    .line 163
    const-string v13, "sinf2"

    .line 164
    .line 165
    invoke-virtual {v11, v12, v13}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v11

    .line 169
    new-instance v12, Ljava/io/File;

    .line 170
    .line 171
    invoke-direct {v12, v8, v11}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    goto :goto_3

    .line 175
    :cond_6
    move-object v12, v6

    .line 176
    :goto_3
    new-instance v11, Ljava/io/FileInputStream;

    .line 177
    .line 178
    invoke-direct {v11, v10}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v10}, Ljava/io/File;->length()J

    .line 182
    .line 183
    .line 184
    move-result-wide v13

    .line 185
    long-to-int v13, v13

    .line 186
    new-array v13, v13, [B

    .line 187
    .line 188
    invoke-virtual {v11, v13}, Ljava/io/FileInputStream;->read([B)I

    .line 189
    .line 190
    .line 191
    invoke-virtual {v11}, Ljava/io/FileInputStream;->close()V

    .line 192
    .line 193
    .line 194
    new-instance v11, Ljava/io/FileInputStream;

    .line 195
    .line 196
    invoke-direct {v11, v12}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v12}, Ljava/io/File;->length()J

    .line 200
    .line 201
    .line 202
    move-result-wide v14

    .line 203
    long-to-int v14, v14

    .line 204
    new-array v14, v14, [B

    .line 205
    .line 206
    invoke-virtual {v11, v14}, Ljava/io/FileInputStream;->read([B)I

    .line 207
    .line 208
    .line 209
    invoke-virtual {v11}, Ljava/io/FileInputStream;->close()V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v8}, Ljava/io/File;->exists()Z

    .line 213
    .line 214
    .line 215
    move-result v11

    .line 216
    if-eqz v11, :cond_7

    .line 217
    .line 218
    invoke-virtual {v10}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v11

    .line 222
    const-string v15, ".sinf1"

    .line 223
    .line 224
    invoke-virtual {v11, v15}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v11

    .line 228
    aget-object v11, v11, v4

    .line 229
    .line 230
    new-instance v15, Ljava/io/File;

    .line 231
    .line 232
    invoke-direct {v15, v8, v11}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    goto :goto_4

    .line 236
    :cond_7
    move-object v15, v6

    .line 237
    :goto_4
    new-instance v11, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;

    .line 238
    .line 239
    invoke-direct {v11, v15}, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;-><init>(Ljava/io/File;)V

    .line 240
    .line 241
    .line 242
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 243
    .line 244
    .line 245
    move-result-object v15

    .line 246
    invoke-static {v15, v13}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    .line 247
    .line 248
    .line 249
    move-result-object v13

    .line 250
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 251
    .line 252
    .line 253
    move-result-object v15

    .line 254
    invoke-static {v15, v14}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    .line 255
    .line 256
    .line 257
    move-result-object v14

    .line 258
    invoke-virtual {v11, v13, v14}, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->processAsset(Ljava/util/Map;Ljava/util/Map;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v10}, Ljava/io/File;->delete()Z

    .line 262
    .line 263
    .line 264
    invoke-virtual {v12}, Ljava/io/File;->delete()Z
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 265
    .line 266
    .line 267
    goto/16 :goto_2

    .line 268
    .line 269
    :catch_0
    move-exception v0

    .line 270
    goto :goto_5

    .line 271
    :catch_1
    move-exception v0

    .line 272
    goto :goto_6

    .line 273
    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 274
    .line 275
    .line 276
    goto :goto_7

    .line 277
    :goto_6
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 278
    .line 279
    .line 280
    :cond_8
    :goto_7
    invoke-static {v8}, Lcom/apple/android/music/settings/services/MediaTransferService;->a(Ljava/io/File;)J

    .line 281
    .line 282
    .line 283
    move-result-wide v10

    .line 284
    iput-wide v10, v3, Lcom/apple/android/music/settings/services/MediaTransferService;->a:J

    .line 285
    .line 286
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 287
    .line 288
    .line 289
    move-result v0

    .line 290
    if-nez v0, :cond_9

    .line 291
    .line 292
    invoke-virtual {v5}, Ljava/io/File;->mkdir()Z

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    move v10, v0

    .line 297
    goto :goto_8

    .line 298
    :cond_9
    move v10, v2

    .line 299
    :goto_8
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 300
    .line 301
    .line 302
    move-result v0

    .line 303
    if-eqz v0, :cond_a

    .line 304
    .line 305
    new-instance v0, Ljava/io/File;

    .line 306
    .line 307
    const-string v11, ".nomedia"

    .line 308
    .line 309
    invoke-direct {v0, v5, v11}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 313
    .line 314
    .line 315
    move-result v11

    .line 316
    if-nez v11, :cond_a

    .line 317
    .line 318
    :try_start_2
    invoke-virtual {v0}, Ljava/io/File;->createNewFile()Z
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 319
    .line 320
    .line 321
    goto :goto_9

    .line 322
    :catch_2
    move-exception v0

    .line 323
    sget-object v11, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 324
    .line 325
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    :cond_a
    :goto_9
    if-nez v10, :cond_b

    .line 329
    .line 330
    sget-object v0, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 331
    .line 332
    :cond_b
    new-instance v0, Landroid/os/StatFs;

    .line 333
    .line 334
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v10

    .line 338
    invoke-direct {v0, v10}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v0}, Landroid/os/StatFs;->getAvailableBytes()J

    .line 342
    .line 343
    .line 344
    move-result-wide v10

    .line 345
    iget-wide v12, v3, Lcom/apple/android/music/settings/services/MediaTransferService;->a:J

    .line 346
    .line 347
    cmp-long v0, v12, v10

    .line 348
    .line 349
    if-lez v0, :cond_c

    .line 350
    .line 351
    sget-object v0, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 352
    .line 353
    new-instance v0, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;

    .line 354
    .line 355
    sget-object v1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->FAIL_NO_SPACE:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 356
    .line 357
    invoke-direct {v0, v4, v1}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;-><init>(ZLcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;)V

    .line 358
    .line 359
    .line 360
    iget-object v1, v3, Lcom/apple/android/music/settings/services/MediaTransferService;->b:Llh/b;

    .line 361
    .line 362
    invoke-virtual {v1, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 363
    .line 364
    .line 365
    :goto_a
    move/from16 v16, v2

    .line 366
    .line 367
    :goto_b
    move v11, v4

    .line 368
    goto/16 :goto_11

    .line 369
    .line 370
    :cond_c
    invoke-static {v8}, Ls8/j;->f(Ljava/io/File;)I

    .line 371
    .line 372
    .line 373
    move-result v0

    .line 374
    iput v0, v3, Lcom/apple/android/music/settings/services/MediaTransferService;->d:I

    .line 375
    .line 376
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 377
    .line 378
    invoke-direct {v0, v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 379
    .line 380
    .line 381
    new-instance v10, Ljava/util/concurrent/atomic/AtomicLong;

    .line 382
    .line 383
    invoke-direct {v10}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v1, v8, v5, v10, v0}, Lcom/apple/android/music/settings/services/MediaTransferService$a;->a(Ljava/io/File;Ljava/io/File;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/concurrent/atomic/AtomicInteger;)Z

    .line 387
    .line 388
    .line 389
    move-result v11

    .line 390
    if-eqz v11, :cond_16

    .line 391
    .line 392
    new-instance v11, Ljava/io/File;

    .line 393
    .line 394
    const-string v12, "HLS"

    .line 395
    .line 396
    invoke-virtual {v12}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v13

    .line 400
    invoke-direct {v11, v8, v13}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v11}, Ljava/io/File;->exists()Z

    .line 404
    .line 405
    .line 406
    move-result v8

    .line 407
    if-nez v8, :cond_d

    .line 408
    .line 409
    move v11, v2

    .line 410
    move/from16 v16, v11

    .line 411
    .line 412
    goto/16 :goto_11

    .line 413
    .line 414
    :cond_d
    invoke-virtual {v11}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 415
    .line 416
    .line 417
    move-result-object v8

    .line 418
    if-eqz v8, :cond_e

    .line 419
    .line 420
    array-length v11, v8

    .line 421
    if-nez v11, :cond_f

    .line 422
    .line 423
    :cond_e
    move/from16 v16, v2

    .line 424
    .line 425
    goto :goto_10

    .line 426
    :cond_f
    new-instance v11, Ljava/io/File;

    .line 427
    .line 428
    invoke-virtual {v12}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v12

    .line 432
    invoke-direct {v11, v5, v12}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v11}, Ljava/io/File;->exists()Z

    .line 436
    .line 437
    .line 438
    move-result v12

    .line 439
    if-nez v12, :cond_10

    .line 440
    .line 441
    invoke-virtual {v11}, Ljava/io/File;->mkdir()Z

    .line 442
    .line 443
    .line 444
    move-result v12

    .line 445
    if-nez v12, :cond_11

    .line 446
    .line 447
    :goto_c
    goto :goto_a

    .line 448
    :cond_10
    invoke-virtual {v11}, Ljava/io/File;->isDirectory()Z

    .line 449
    .line 450
    .line 451
    move-result v12

    .line 452
    if-nez v12, :cond_11

    .line 453
    .line 454
    goto :goto_c

    .line 455
    :cond_11
    array-length v12, v8

    .line 456
    move v14, v2

    .line 457
    move v13, v4

    .line 458
    :goto_d
    if-ge v13, v12, :cond_15

    .line 459
    .line 460
    aget-object v15, v8, v13

    .line 461
    .line 462
    invoke-virtual {v15}, Ljava/io/File;->isDirectory()Z

    .line 463
    .line 464
    .line 465
    move-result v16

    .line 466
    if-nez v16, :cond_12

    .line 467
    .line 468
    move/from16 v16, v2

    .line 469
    .line 470
    goto :goto_f

    .line 471
    :cond_12
    new-instance v14, Ljava/io/File;

    .line 472
    .line 473
    move/from16 v16, v2

    .line 474
    .line 475
    invoke-virtual {v15}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v2

    .line 479
    invoke-direct {v14, v11, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    invoke-virtual {v14}, Ljava/io/File;->exists()Z

    .line 483
    .line 484
    .line 485
    move-result v2

    .line 486
    if-nez v2, :cond_13

    .line 487
    .line 488
    invoke-virtual {v14}, Ljava/io/File;->mkdir()Z

    .line 489
    .line 490
    .line 491
    move-result v2

    .line 492
    if-nez v2, :cond_13

    .line 493
    .line 494
    goto :goto_b

    .line 495
    :cond_13
    invoke-virtual {v1, v15, v14, v10, v0}, Lcom/apple/android/music/settings/services/MediaTransferService$a;->a(Ljava/io/File;Ljava/io/File;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/concurrent/atomic/AtomicInteger;)Z

    .line 496
    .line 497
    .line 498
    move-result v14

    .line 499
    if-nez v14, :cond_14

    .line 500
    .line 501
    :goto_e
    move v11, v14

    .line 502
    goto :goto_11

    .line 503
    :cond_14
    :goto_f
    add-int/lit8 v13, v13, 0x1

    .line 504
    .line 505
    move/from16 v2, v16

    .line 506
    .line 507
    goto :goto_d

    .line 508
    :cond_15
    move/from16 v16, v2

    .line 509
    .line 510
    goto :goto_e

    .line 511
    :goto_10
    move/from16 v11, v16

    .line 512
    .line 513
    goto :goto_11

    .line 514
    :cond_16
    move/from16 v16, v2

    .line 515
    .line 516
    :goto_11
    sget-object v0, Lcom/apple/android/music/settings/services/MediaTransferService$b;->COMPLETE:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 517
    .line 518
    sget-object v1, Lcom/apple/android/music/settings/services/MediaTransferService$b;->PAUSED:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 519
    .line 520
    if-eq v0, v1, :cond_1f

    .line 521
    .line 522
    sput-object v0, Lcom/apple/android/music/settings/services/MediaTransferService;->f:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 523
    .line 524
    if-eqz v11, :cond_1e

    .line 525
    .line 526
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 527
    .line 528
    .line 529
    move-result-object v0

    .line 530
    invoke-static {v0}, Lcom/apple/android/music/download/a;->b(Landroid/content/Context;)Ljava/io/File;

    .line 531
    .line 532
    .line 533
    move-result-object v1

    .line 534
    if-eqz v1, :cond_17

    .line 535
    .line 536
    :try_start_3
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 537
    .line 538
    .line 539
    move-result v0

    .line 540
    if-eqz v0, :cond_17

    .line 541
    .line 542
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    new-instance v0, Ljava/io/File;

    .line 546
    .line 547
    new-instance v2, Ljava/lang/StringBuilder;

    .line 548
    .line 549
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 550
    .line 551
    .line 552
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object v7

    .line 556
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 557
    .line 558
    .line 559
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 560
    .line 561
    .line 562
    move-result-wide v7

    .line 563
    invoke-virtual {v2, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 564
    .line 565
    .line 566
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 567
    .line 568
    .line 569
    move-result-object v2

    .line 570
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 571
    .line 572
    .line 573
    invoke-virtual {v1, v0}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 574
    .line 575
    .line 576
    invoke-static {v0}, Ls8/j;->c(Ljava/io/File;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3

    .line 577
    .line 578
    .line 579
    goto :goto_12

    .line 580
    :catch_3
    move-exception v0

    .line 581
    sget-object v2, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 582
    .line 583
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 587
    .line 588
    .line 589
    :cond_17
    :goto_12
    sget-object v0, Lcom/apple/android/music/download/g;->APPSPACE:Lcom/apple/android/music/download/g;

    .line 590
    .line 591
    if-ne v9, v0, :cond_18

    .line 592
    .line 593
    sget-object v0, LMa/b$b;->DOWNLOAD_LOCATION_INTERNAL_STORAGE:LMa/b$b;

    .line 594
    .line 595
    goto :goto_13

    .line 596
    :cond_18
    sget-object v0, LMa/b$b;->DOWNLOAD_LOCATION_SD_CARD:LMa/b$b;

    .line 597
    .line 598
    :goto_13
    invoke-virtual {v0}, LMa/b$b;->toString()Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v1

    .line 602
    const-string v2, "location"

    .line 603
    .line 604
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 605
    .line 606
    .line 607
    const-string v2, "storageLocation"

    .line 608
    .line 609
    invoke-static {v9, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 610
    .line 611
    .line 612
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 613
    .line 614
    sget-object v2, LXj/b;->b:LXj/b;

    .line 615
    .line 616
    new-instance v7, Lja/F;

    .line 617
    .line 618
    invoke-direct {v7, v1, v9, v6}, Lja/F;-><init>(Ljava/lang/String;Lcom/apple/android/music/download/g;Lkotlin/coroutines/Continuation;)V

    .line 619
    .line 620
    .line 621
    invoke-static {v2, v7}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 622
    .line 623
    .line 624
    move-result-object v1

    .line 625
    check-cast v1, Ljava/lang/Boolean;

    .line 626
    .line 627
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 628
    .line 629
    .line 630
    move-result v1

    .line 631
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 632
    .line 633
    .line 634
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    iget-object v2, v3, Lcom/apple/android/music/settings/services/MediaTransferService;->c:LF/b;

    .line 638
    .line 639
    new-instance v5, LN6/f$a;

    .line 640
    .line 641
    invoke-direct {v5}, LN6/f$a;-><init>()V

    .line 642
    .line 643
    .line 644
    sget-object v6, LN6/g$a;->Downloaded:LN6/g$a;

    .line 645
    .line 646
    iput-object v6, v5, LN6/h$a;->c:LN6/g$a;

    .line 647
    .line 648
    iput-boolean v4, v5, LN6/h$a;->f:Z

    .line 649
    .line 650
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 651
    .line 652
    .line 653
    move-result-object v6

    .line 654
    if-nez v6, :cond_19

    .line 655
    .line 656
    goto :goto_14

    .line 657
    :cond_19
    new-instance v7, LN6/f;

    .line 658
    .line 659
    invoke-direct {v7, v5}, LN6/f;-><init>(LN6/f$a;)V

    .line 660
    .line 661
    .line 662
    move-object v5, v6

    .line 663
    check-cast v5, Lcom/apple/android/medialibrary/library/a;

    .line 664
    .line 665
    invoke-virtual {v5, v7}, Lcom/apple/android/medialibrary/library/a;->g(LN6/g;)Lzh/m;

    .line 666
    .line 667
    .line 668
    move-result-object v5

    .line 669
    new-instance v7, LJ3/d;

    .line 670
    .line 671
    invoke-direct {v7, v2, v6}, LJ3/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 672
    .line 673
    .line 674
    invoke-virtual {v5, v7}, Lzh/m;->f(LDh/g;)LMh/i;

    .line 675
    .line 676
    .line 677
    move-result-object v2

    .line 678
    new-instance v5, LF9/d;

    .line 679
    .line 680
    const/4 v6, 0x2

    .line 681
    invoke-direct {v5, v6}, LF9/d;-><init>(I)V

    .line 682
    .line 683
    .line 684
    new-instance v6, Lcom/apple/android/music/common/D0;

    .line 685
    .line 686
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 687
    .line 688
    .line 689
    invoke-virtual {v6}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 690
    .line 691
    .line 692
    move-result-object v6

    .line 693
    invoke-virtual {v2, v5, v6}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 694
    .line 695
    .line 696
    :goto_14
    if-nez v1, :cond_1a

    .line 697
    .line 698
    iget-object v0, v3, Lcom/apple/android/music/settings/services/MediaTransferService;->b:Llh/b;

    .line 699
    .line 700
    new-instance v1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;

    .line 701
    .line 702
    sget-object v2, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->FAIL_IOEXCEPTION:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 703
    .line 704
    invoke-direct {v1, v4, v2}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;-><init>(ZLcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;)V

    .line 705
    .line 706
    .line 707
    invoke-virtual {v0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 708
    .line 709
    .line 710
    return-void

    .line 711
    :cond_1a
    iget v1, v3, Lcom/apple/android/music/settings/services/MediaTransferService;->d:I

    .line 712
    .line 713
    if-nez v1, :cond_1c

    .line 714
    .line 715
    sget-object v1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->SUCCESS_NO_CONTENT:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 716
    .line 717
    sget-object v2, LMa/b$b;->DOWNLOAD_LOCATION_INTERNAL_STORAGE:LMa/b$b;

    .line 718
    .line 719
    if-ne v0, v2, :cond_1b

    .line 720
    .line 721
    const v0, 0x7f1406db

    .line 722
    .line 723
    .line 724
    invoke-virtual {v1, v0}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->g(I)V

    .line 725
    .line 726
    .line 727
    goto :goto_15

    .line 728
    :cond_1b
    const v0, 0x7f1406dc

    .line 729
    .line 730
    .line 731
    invoke-virtual {v1, v0}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->g(I)V

    .line 732
    .line 733
    .line 734
    goto :goto_15

    .line 735
    :cond_1c
    sget-object v1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->SUCCESS:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 736
    .line 737
    :goto_15
    iget-object v0, v3, Lcom/apple/android/music/settings/services/MediaTransferService;->c:LF/b;

    .line 738
    .line 739
    iget v0, v0, LF/b;->c:I

    .line 740
    .line 741
    if-lez v0, :cond_1d

    .line 742
    .line 743
    sget-object v1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->PARTIAL_SUCCESS:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 744
    .line 745
    :cond_1d
    iget-object v0, v3, Lcom/apple/android/music/settings/services/MediaTransferService;->b:Llh/b;

    .line 746
    .line 747
    new-instance v2, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;

    .line 748
    .line 749
    move/from16 v3, v16

    .line 750
    .line 751
    invoke-direct {v2, v3, v1}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;-><init>(ZLcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;)V

    .line 752
    .line 753
    .line 754
    invoke-virtual {v0, v2}, Llh/b;->f(Ljava/lang/Object;)V

    .line 755
    .line 756
    .line 757
    :cond_1e
    return-void

    .line 758
    :cond_1f
    new-instance v0, Ljava/lang/RuntimeException;

    .line 759
    .line 760
    invoke-direct {v0, v7}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 761
    .line 762
    .line 763
    throw v0

    .line 764
    :cond_20
    new-instance v0, Ljava/lang/RuntimeException;

    .line 765
    .line 766
    invoke-direct {v0, v7}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 767
    .line 768
    .line 769
    throw v0

    .line 770
    :cond_21
    iget-object v0, v3, Lcom/apple/android/music/settings/services/MediaTransferService;->b:Llh/b;

    .line 771
    .line 772
    new-instance v1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;

    .line 773
    .line 774
    sget-object v2, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->FAIL_WRONGFOLDER:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 775
    .line 776
    invoke-direct {v1, v4, v2}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;-><init>(ZLcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;)V

    .line 777
    .line 778
    .line 779
    invoke-virtual {v0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 780
    .line 781
    .line 782
    return-void

    .line 783
    :cond_22
    :goto_16
    iget-object v0, v3, Lcom/apple/android/music/settings/services/MediaTransferService;->b:Llh/b;

    .line 784
    .line 785
    new-instance v1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;

    .line 786
    .line 787
    sget-object v2, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->FAIL_IOEXCEPTION:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 788
    .line 789
    invoke-direct {v1, v4, v2}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;-><init>(ZLcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;)V

    .line 790
    .line 791
    .line 792
    invoke-virtual {v0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 793
    .line 794
    .line 795
    return-void

    .line 796
    :catch_4
    iget-object v0, v3, Lcom/apple/android/music/settings/services/MediaTransferService;->b:Llh/b;

    .line 797
    .line 798
    new-instance v1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;

    .line 799
    .line 800
    sget-object v2, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->FAIL_FILE_NOT_FOUND:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 801
    .line 802
    invoke-direct {v1, v4, v2}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;-><init>(ZLcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;)V

    .line 803
    .line 804
    .line 805
    invoke-virtual {v0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 806
    .line 807
    .line 808
    return-void
.end method
