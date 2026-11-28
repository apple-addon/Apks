.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final BASIC_MIME_TYPE:Ljava/lang/String; = "application/octet-stream"

.field private static final BUFFER:I = 0x800

.field private static final NIO_COPY_CHUNK_SIZE:J = 0xfa000L

.field private static final TAG:Ljava/lang/String; = "DocumentFileUtils"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static canWrite(Ljava/lang/String;)Z
    .locals 4

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/File;->canWrite()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    const/4 p0, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    :goto_0
    if-nez p0, :cond_3

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-nez v3, :cond_3

    .line 30
    .line 31
    :try_start_0
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_2

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/io/File;->createNewFile()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_1

    .line 48
    .line 49
    :goto_1
    const/4 v1, 0x1

    .line 50
    goto :goto_2

    .line 51
    :catch_0
    move-exception v0

    .line 52
    goto :goto_3

    .line 53
    :cond_1
    :goto_2
    move p0, v1

    .line 54
    goto :goto_4

    .line 55
    :cond_2
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 62
    .line 63
    .line 64
    move-result p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    if-eqz p0, :cond_1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :goto_3
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    :goto_4
    return p0
.end method

.method public static closeQuietly(Ljava/io/Closeable;)V
    .locals 0

    if-eqz p0, :cond_0

    .line 1
    :try_start_0
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    goto :goto_0

    :catch_0
    move-exception p0

    .line 2
    throw p0

    :catch_1
    :cond_0
    :goto_0
    return-void
.end method

.method public static closeQuietly(Ljava/lang/AutoCloseable;)V
    .locals 0
    .annotation build Landroid/annotation/TargetApi;
        value = 0x13
    .end annotation

    if-eqz p0, :cond_0

    .line 3
    :try_start_0
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    goto :goto_0

    :catch_0
    move-exception p0

    .line 4
    throw p0

    :catch_1
    :cond_0
    :goto_0
    return-void
.end method

.method public static copyDocument(Landroid/content/Context;Lr0/a;Lr0/a;)Z
    .locals 6

    .line 1
    invoke-virtual {p1}, Lr0/a;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "DocumentFileUtils"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    invoke-virtual {p1}, Lr0/a;->o()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto/16 :goto_9

    .line 17
    .line 18
    :cond_0
    const/16 v0, 0x800

    .line 19
    .line 20
    new-array v3, v0, [B

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    if-nez p2, :cond_1

    .line 24
    .line 25
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->flushQuietly(Ljava/io/Flushable;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 32
    .line 33
    .line 34
    return v2

    .line 35
    :cond_1
    :try_start_0
    new-instance v5, Ljava/io/BufferedOutputStream;

    .line 36
    .line 37
    invoke-static {p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->getOutputStream(Landroid/content/Context;Lr0/a;)Ljava/io/OutputStream;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-direct {v5, p2}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_4
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 42
    .line 43
    .line 44
    :try_start_1
    new-instance p2, Ljava/io/BufferedInputStream;

    .line 45
    .line 46
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->getInputStream(Landroid/content/Context;Lr0/a;)Ljava/io/InputStream;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-direct {p2, p0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 51
    .line 52
    .line 53
    :goto_0
    :try_start_2
    invoke-virtual {p2, v3, v2, v0}, Ljava/io/BufferedInputStream;->read([BII)I

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    const/4 v4, -0x1

    .line 58
    if-eq p0, v4, :cond_2

    .line 59
    .line 60
    invoke-virtual {v5, v3, v2, p0}, Ljava/io/BufferedOutputStream;->write([BII)V
    :try_end_2
    .catch Ljava/io/FileNotFoundException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception p0

    .line 65
    :goto_1
    move-object v4, v5

    .line 66
    goto/16 :goto_8

    .line 67
    .line 68
    :catch_0
    move-exception p0

    .line 69
    :goto_2
    move-object v4, v5

    .line 70
    goto :goto_4

    .line 71
    :catch_1
    move-exception p0

    .line 72
    :goto_3
    move-object v4, v5

    .line 73
    goto :goto_6

    .line 74
    :cond_2
    invoke-static {v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->flushQuietly(Ljava/io/Flushable;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 78
    .line 79
    .line 80
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 81
    .line 82
    .line 83
    const/4 p0, 0x1

    .line 84
    return p0

    .line 85
    :catchall_1
    move-exception p0

    .line 86
    move-object p2, v4

    .line 87
    goto :goto_1

    .line 88
    :catch_2
    move-exception p0

    .line 89
    move-object p2, v4

    .line 90
    goto :goto_2

    .line 91
    :catch_3
    move-exception p0

    .line 92
    move-object p2, v4

    .line 93
    goto :goto_3

    .line 94
    :catchall_2
    move-exception p0

    .line 95
    move-object p2, v4

    .line 96
    goto :goto_8

    .line 97
    :catch_4
    move-exception p0

    .line 98
    move-object p2, v4

    .line 99
    goto :goto_4

    .line 100
    :catch_5
    move-exception p0

    .line 101
    move-object p2, v4

    .line 102
    goto :goto_6

    .line 103
    :goto_4
    :try_start_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 106
    .line 107
    .line 108
    const-string v0, "copyDocument: "

    .line 109
    .line 110
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-static {v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 125
    .line 126
    .line 127
    :goto_5
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->flushQuietly(Ljava/io/Flushable;)V

    .line 128
    .line 129
    .line 130
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 131
    .line 132
    .line 133
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 134
    .line 135
    .line 136
    goto :goto_7

    .line 137
    :catchall_3
    move-exception p0

    .line 138
    goto :goto_8

    .line 139
    :goto_6
    :try_start_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 142
    .line 143
    .line 144
    const-string v3, "copyDocument: file not found, "

    .line 145
    .line 146
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 157
    .line 158
    .line 159
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 160
    .line 161
    .line 162
    goto :goto_5

    .line 163
    :goto_7
    return v2

    .line 164
    :goto_8
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->flushQuietly(Ljava/io/Flushable;)V

    .line 165
    .line 166
    .line 167
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 168
    .line 169
    .line 170
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 171
    .line 172
    .line 173
    throw p0

    .line 174
    :cond_3
    :goto_9
    new-instance p0, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    const-string p2, "copyDocument: file not exist or is directory, "

    .line 180
    .line 181
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    invoke-static {v1, p0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 192
    .line 193
    .line 194
    return v2
.end method

.method public static copyDocument2(Landroid/content/Context;Lr0/a;Lr0/a;)Z
    .locals 11

    .line 1
    invoke-virtual {p1}, Lr0/a;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "DocumentFileUtils"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_5

    .line 9
    .line 10
    invoke-virtual {p1}, Lr0/a;->o()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto/16 :goto_a

    .line 17
    .line 18
    :cond_0
    const/16 v0, 0x800

    .line 19
    .line 20
    new-array v3, v0, [B

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    :try_start_0
    invoke-virtual {p2}, Lr0/a;->f()Z

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-nez v5, :cond_1

    .line 28
    .line 29
    invoke-virtual {p2}, Lr0/a;->l()Lr0/a;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {p2}, Lr0/a;->k()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {v5, p2}, Lr0/a;->c(Ljava/lang/String;)Lr0/a;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p2}, Lr0/a;->f()Z

    .line 42
    .line 43
    .line 44
    move-result v5
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    if-nez v5, :cond_1

    .line 46
    .line 47
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->flushQuietly(Ljava/io/Flushable;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 54
    .line 55
    .line 56
    return v2

    .line 57
    :catchall_0
    move-exception p0

    .line 58
    move-object p2, v4

    .line 59
    goto/16 :goto_9

    .line 60
    .line 61
    :catch_0
    move-exception p0

    .line 62
    move-object p2, v4

    .line 63
    goto/16 :goto_5

    .line 64
    .line 65
    :catch_1
    move-exception p0

    .line 66
    move-object p2, v4

    .line 67
    goto/16 :goto_7

    .line 68
    .line 69
    :cond_1
    :try_start_1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->getTypeForFile(Lr0/a;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {p1}, Lr0/a;->k()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->getNameFromFilename(Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    invoke-virtual {p2, v5, v6}, Lr0/a;->d(Ljava/lang/String;Ljava/lang/String;)Lr0/a;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    const/4 v8, 0x0

    .line 86
    :goto_0
    if-nez v7, :cond_2

    .line 87
    .line 88
    add-int/lit8 v9, v8, 0x1

    .line 89
    .line 90
    const/16 v10, 0x20

    .line 91
    .line 92
    if-ge v8, v10, :cond_2

    .line 93
    .line 94
    new-instance v7, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const-string v8, " ("

    .line 103
    .line 104
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v8, ")"

    .line 111
    .line 112
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    invoke-virtual {p2, v5, v7}, Lr0/a;->d(Ljava/lang/String;Ljava/lang/String;)Lr0/a;

    .line 120
    .line 121
    .line 122
    move-result-object v7
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 123
    move v8, v9

    .line 124
    goto :goto_0

    .line 125
    :cond_2
    if-nez v7, :cond_3

    .line 126
    .line 127
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->flushQuietly(Ljava/io/Flushable;)V

    .line 128
    .line 129
    .line 130
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 131
    .line 132
    .line 133
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 134
    .line 135
    .line 136
    return v2

    .line 137
    :cond_3
    :try_start_2
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    invoke-virtual {v7}, Lr0/a;->n()Landroid/net/Uri;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    invoke-virtual {p2, v5}, Landroid/content/ContentResolver;->openOutputStream(Landroid/net/Uri;)Ljava/io/OutputStream;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    invoke-virtual {p1}, Lr0/a;->n()Landroid/net/Uri;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    invoke-virtual {p0, v5}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    new-instance v5, Ljava/io/BufferedOutputStream;

    .line 162
    .line 163
    invoke-direct {v5, p2}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_2
    .catch Ljava/io/FileNotFoundException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 164
    .line 165
    .line 166
    :try_start_3
    new-instance p2, Ljava/io/BufferedInputStream;

    .line 167
    .line 168
    invoke-direct {p2, p0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_3
    .catch Ljava/io/FileNotFoundException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_4
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 169
    .line 170
    .line 171
    :goto_1
    :try_start_4
    invoke-virtual {p2, v3, v2, v0}, Ljava/io/BufferedInputStream;->read([BII)I

    .line 172
    .line 173
    .line 174
    move-result p0

    .line 175
    const/4 v4, -0x1

    .line 176
    if-eq p0, v4, :cond_4

    .line 177
    .line 178
    invoke-virtual {v5, v3, v2, p0}, Ljava/io/BufferedOutputStream;->write([BII)V
    :try_end_4
    .catch Ljava/io/FileNotFoundException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 179
    .line 180
    .line 181
    goto :goto_1

    .line 182
    :catchall_1
    move-exception p0

    .line 183
    :goto_2
    move-object v4, v5

    .line 184
    goto :goto_9

    .line 185
    :catch_2
    move-exception p0

    .line 186
    :goto_3
    move-object v4, v5

    .line 187
    goto :goto_5

    .line 188
    :catch_3
    move-exception p0

    .line 189
    :goto_4
    move-object v4, v5

    .line 190
    goto :goto_7

    .line 191
    :cond_4
    invoke-static {v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->flushQuietly(Ljava/io/Flushable;)V

    .line 192
    .line 193
    .line 194
    invoke-static {v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 195
    .line 196
    .line 197
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 198
    .line 199
    .line 200
    const/4 p0, 0x1

    .line 201
    return p0

    .line 202
    :catchall_2
    move-exception p0

    .line 203
    move-object p2, v4

    .line 204
    goto :goto_2

    .line 205
    :catch_4
    move-exception p0

    .line 206
    move-object p2, v4

    .line 207
    goto :goto_3

    .line 208
    :catch_5
    move-exception p0

    .line 209
    move-object p2, v4

    .line 210
    goto :goto_4

    .line 211
    :goto_5
    :try_start_5
    new-instance p1, Ljava/lang/StringBuilder;

    .line 212
    .line 213
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 214
    .line 215
    .line 216
    const-string v0, "copyDocument: "

    .line 217
    .line 218
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    invoke-static {v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 233
    .line 234
    .line 235
    :goto_6
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->flushQuietly(Ljava/io/Flushable;)V

    .line 236
    .line 237
    .line 238
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 239
    .line 240
    .line 241
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 242
    .line 243
    .line 244
    goto :goto_8

    .line 245
    :catchall_3
    move-exception p0

    .line 246
    goto :goto_9

    .line 247
    :goto_7
    :try_start_6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 248
    .line 249
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 250
    .line 251
    .line 252
    const-string v3, "copyDocument: file not found, "

    .line 253
    .line 254
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 265
    .line 266
    .line 267
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 268
    .line 269
    .line 270
    goto :goto_6

    .line 271
    :goto_8
    return v2

    .line 272
    :goto_9
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->flushQuietly(Ljava/io/Flushable;)V

    .line 273
    .line 274
    .line 275
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 276
    .line 277
    .line 278
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->closeQuietly(Ljava/io/Closeable;)V

    .line 279
    .line 280
    .line 281
    throw p0

    .line 282
    :cond_5
    :goto_a
    new-instance p0, Ljava/lang/StringBuilder;

    .line 283
    .line 284
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 285
    .line 286
    .line 287
    const-string p2, "copyDocument: file not exist or is directory, "

    .line 288
    .line 289
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object p0

    .line 299
    invoke-static {v1, p0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 300
    .line 301
    .line 302
    return v2
.end method

.method public static copyDocumentWithNio(Landroid/content/Context;Lr0/a;Lr0/a;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Lr0/a;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "DocumentFileUtils"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    invoke-virtual {p1}, Lr0/a;->o()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    if-nez p2, :cond_1

    .line 18
    .line 19
    return v2

    .line 20
    :cond_1
    :try_start_0
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->getInputStream(Landroid/content/Context;Lr0/a;)Ljava/io/InputStream;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->getInputStream(Landroid/content/Context;Lr0/a;)Ljava/io/InputStream;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p1, Ljava/io/FileInputStream;

    .line 29
    .line 30
    check-cast p0, Ljava/io/FileInputStream;

    .line 31
    .line 32
    invoke-static {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->copyFileWithNio(Ljava/io/FileInputStream;Ljava/io/FileInputStream;)Z

    .line 33
    .line 34
    .line 35
    move-result p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    return p0

    .line 37
    :catch_0
    move-exception p0

    .line 38
    new-instance p1, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string p2, "copyDocument: "

    .line 44
    .line 45
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-static {v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    return v2

    .line 63
    :cond_2
    :goto_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string p2, "copyDocument: file not exist or is directory, "

    .line 69
    .line 70
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-static {v1, p0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 81
    .line 82
    .line 83
    return v2
.end method

.method public static copyFileWithNio(Ljava/io/FileInputStream;Ljava/io/FileInputStream;)Z
    .locals 17

    .line 1
    const-string v1, "Error while closing output channel during copyFileWithNio"

    .line 2
    .line 3
    const-string v2, "Error while closing input channel during copyFileWithNio"

    .line 4
    .line 5
    const-string v3, "DocumentFileUtils"

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    :try_start_0
    invoke-virtual/range {p0 .. p0}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 10
    .line 11
    .line 12
    move-result-object v12
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 13
    :try_start_1
    invoke-virtual/range {p1 .. p1}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    const-wide/16 v6, 0x0

    .line 18
    .line 19
    const-wide/32 v8, 0xfa000

    .line 20
    .line 21
    .line 22
    move-wide v13, v6

    .line 23
    :goto_0
    invoke-virtual {v12}, Ljava/nio/channels/FileChannel;->size()J

    .line 24
    .line 25
    .line 26
    move-result-wide v6

    .line 27
    cmp-long v0, v13, v6

    .line 28
    .line 29
    if-gez v0, :cond_1

    .line 30
    .line 31
    add-long v6, v13, v8

    .line 32
    .line 33
    invoke-virtual {v12}, Ljava/nio/channels/FileChannel;->size()J

    .line 34
    .line 35
    .line 36
    move-result-wide v10

    .line 37
    cmp-long v0, v6, v10

    .line 38
    .line 39
    if-lez v0, :cond_0

    .line 40
    .line 41
    invoke-virtual {v12}, Ljava/nio/channels/FileChannel;->size()J

    .line 42
    .line 43
    .line 44
    move-result-wide v6

    .line 45
    sub-long/2addr v6, v13

    .line 46
    move-wide v15, v6

    .line 47
    goto :goto_1

    .line 48
    :catchall_0
    move-exception v0

    .line 49
    move-object v6, v5

    .line 50
    move-object v5, v12

    .line 51
    goto :goto_4

    .line 52
    :cond_0
    move-wide v15, v8

    .line 53
    :goto_1
    move-object v6, v5

    .line 54
    move-object v7, v12

    .line 55
    move-wide v8, v13

    .line 56
    move-wide v10, v15

    .line 57
    invoke-virtual/range {v6 .. v11}, Ljava/nio/channels/FileChannel;->transferFrom(Ljava/nio/channels/ReadableByteChannel;JJ)J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 58
    .line 59
    .line 60
    add-long/2addr v13, v15

    .line 61
    move-wide v8, v15

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    :try_start_2
    invoke-virtual {v12}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :catch_0
    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    :goto_2
    if-eqz v5, :cond_2

    .line 71
    .line 72
    :try_start_3
    invoke-virtual {v5}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 73
    .line 74
    .line 75
    goto :goto_3

    .line 76
    :catch_1
    invoke-static {v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    :cond_2
    :goto_3
    return v4

    .line 80
    :catchall_1
    move-exception v0

    .line 81
    move-object v6, v5

    .line 82
    :goto_4
    const/4 v7, 0x3

    .line 83
    :try_start_4
    new-array v7, v7, [Ljava/lang/Object;

    .line 84
    .line 85
    const-string v8, "Failed to copy from %s to %d"

    .line 86
    .line 87
    const/4 v9, 0x0

    .line 88
    aput-object v8, v7, v9

    .line 89
    .line 90
    aput-object p0, v7, v4

    .line 91
    .line 92
    const/4 v4, 0x2

    .line 93
    aput-object p1, v7, v4

    .line 94
    .line 95
    invoke-static {v3, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    instance-of v4, v4, Landroid/system/ErrnoException;

    .line 107
    .line 108
    if-eqz v4, :cond_3

    .line 109
    .line 110
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    check-cast v4, Landroid/system/ErrnoException;

    .line 115
    .line 116
    iget v4, v4, Landroid/system/ErrnoException;->errno:I

    .line 117
    .line 118
    sget v7, Landroid/system/OsConstants;->ENOSPC:I

    .line 119
    .line 120
    if-ne v4, v7, :cond_3

    .line 121
    .line 122
    goto :goto_5

    .line 123
    :catchall_2
    move-exception v0

    .line 124
    goto :goto_8

    .line 125
    :cond_3
    instance-of v0, v0, Ljava/nio/channels/ClosedByInterruptException;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 126
    .line 127
    :goto_5
    if-eqz v5, :cond_4

    .line 128
    .line 129
    :try_start_5
    invoke-virtual {v5}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2

    .line 130
    .line 131
    .line 132
    goto :goto_6

    .line 133
    :catch_2
    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    :cond_4
    :goto_6
    if-eqz v6, :cond_5

    .line 137
    .line 138
    :try_start_6
    invoke-virtual {v6}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_3

    .line 139
    .line 140
    .line 141
    goto :goto_7

    .line 142
    :catch_3
    invoke-static {v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 143
    .line 144
    .line 145
    :cond_5
    :goto_7
    return v9

    .line 146
    :goto_8
    if-eqz v5, :cond_6

    .line 147
    .line 148
    :try_start_7
    invoke-virtual {v5}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_4

    .line 149
    .line 150
    .line 151
    goto :goto_9

    .line 152
    :catch_4
    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 153
    .line 154
    .line 155
    :cond_6
    :goto_9
    if-eqz v6, :cond_7

    .line 156
    .line 157
    :try_start_8
    invoke-virtual {v6}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_5

    .line 158
    .line 159
    .line 160
    goto :goto_a

    .line 161
    :catch_5
    invoke-static {v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 162
    .line 163
    .line 164
    :cond_7
    :goto_a
    throw v0
.end method

.method public static dumpImageMetaData(Landroid/content/Context;Landroid/net/Uri;)V
    .locals 8

    .line 1
    const-string v0, "DocumentFileUtils"

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    move-object v2, p1

    .line 13
    invoke-virtual/range {v1 .. v7}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    :try_start_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    const-string p1, "_display_name"

    .line 26
    .line 27
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v2, "Display Name: "

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    const-string p1, "_size"

    .line 56
    .line 57
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    invoke-interface {p0, p1}, Landroid/database/Cursor;->isNull(I)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_0

    .line 66
    .line 67
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    goto :goto_0

    .line 72
    :catchall_0
    move-exception p1

    .line 73
    goto :goto_1

    .line 74
    :cond_0
    const-string p1, "Unknown"

    .line 75
    .line 76
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string v2, "Size: "

    .line 82
    .line 83
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    .line 95
    .line 96
    goto :goto_2

    .line 97
    :goto_1
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 98
    .line 99
    .line 100
    throw p1

    .line 101
    :cond_1
    :goto_2
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public static flushQuietly(Ljava/io/Flushable;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p0}, Ljava/io/Flushable;->flush()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception p0

    .line 8
    throw p0

    .line 9
    :catch_1
    :cond_0
    :goto_0
    return-void
.end method

.method public static getInputStream(Landroid/content/Context;Lr0/a;)Ljava/io/InputStream;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, Lr0/a;->n()Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static getNameFromFilename(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const/16 v0, 0x2e

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const-string p0, ""

    .line 17
    .line 18
    return-object p0
.end method

.method public static getOutputStream(Landroid/content/Context;Lr0/a;)Ljava/io/OutputStream;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, Lr0/a;->n()Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Landroid/content/ContentResolver;->openOutputStream(Landroid/net/Uri;)Ljava/io/OutputStream;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static getTypeForFile(Ljava/io/File;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/io/File;->isDirectory()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    const-string p0, "vnd.android.document/directory"

    return-object p0

    .line 3
    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->getTypeForName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static getTypeForFile(Lr0/a;)Ljava/lang/String;
    .locals 1

    .line 4
    invoke-virtual {p0}, Lr0/a;->o()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 5
    const-string p0, "vnd.android.document/directory"

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p0}, Lr0/a;->k()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->getTypeForName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static getTypeForName(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const/16 v0, 0x2e

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-ltz v0, :cond_0

    .line 8
    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0, p0}, Landroid/webkit/MimeTypeMap;->getMimeTypeFromExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    const-string p0, "application/octet-stream"

    .line 31
    .line 32
    return-object p0
.end method
