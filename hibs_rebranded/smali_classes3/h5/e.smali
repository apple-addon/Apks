.class public Lh5/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final n:Ljava/lang/String; = "HIBY_EXTENSION"

.field public static final o:Ljava/lang/String; = "tag"

.field public static p:Ljava/lang/String; = "DOWNLOAD_CREATEDOWNLOADSONG"


# instance fields
.field public a:I

.field public b:I

.field public c:Ljava/io/File;

.field public d:Ljava/lang/String;

.field public e:Z

.field public f:[Lh5/j;

.field public g:Landroid/content/Context;

.field public h:Z

.field public i:Ljava/lang/String;

.field public j:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public k:I

.field public l:Ljava/io/File;

.field public m:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/io/File;ILandroid/content/Context;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lh5/e;->e:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lh5/e;->h:Z

    .line 9
    .line 10
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lh5/e;->j:Ljava/util/Map;

    .line 16
    .line 17
    iput-boolean v0, p0, Lh5/e;->m:Z

    .line 18
    .line 19
    iput-object p4, p0, Lh5/e;->g:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p5, p0, Lh5/e;->i:Ljava/lang/String;

    .line 22
    .line 23
    new-array p4, p3, [Lh5/j;

    .line 24
    .line 25
    iput-object p4, p0, Lh5/e;->f:[Lh5/j;

    .line 26
    .line 27
    iput-object p1, p0, Lh5/e;->d:Ljava/lang/String;

    .line 28
    .line 29
    iput p3, p0, Lh5/e;->k:I

    .line 30
    .line 31
    iput-object p2, p0, Lh5/e;->l:Ljava/io/File;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/io/File;ILandroid/content/Context;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    :try_start_0
    const-string p4, "https://api-content.dropbox.com"

    .line 2
    .line 3
    invoke-virtual {p1, p4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p4

    .line 7
    if-eqz p4, :cond_0

    .line 8
    .line 9
    new-instance p4, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string p1, "?locale=en"

    .line 18
    .line 19
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    goto :goto_0

    .line 27
    :catch_0
    move-exception p1

    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :cond_0
    :goto_0
    new-instance p4, Ljava/net/URL;

    .line 31
    .line 32
    invoke-direct {p4, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p4}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Ljava/net/HttpURLConnection;

    .line 40
    .line 41
    const/16 p4, 0x1388

    .line 42
    .line 43
    invoke-virtual {p1, p4}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 44
    .line 45
    .line 46
    const-string p4, "GET"

    .line 47
    .line 48
    invoke-virtual {p1, p4}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string p4, "Charset"

    .line 52
    .line 53
    const-string v0, "utf-8"

    .line 54
    .line 55
    invoke-virtual {p1, p4, v0}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 59
    .line 60
    .line 61
    move-result p4

    .line 62
    const/16 v0, 0xc8

    .line 63
    .line 64
    if-eq p4, v0, :cond_1

    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    invoke-virtual {p1}, Ljava/net/URLConnection;->getContentLength()I

    .line 68
    .line 69
    .line 70
    move-result p4

    .line 71
    iput p4, p0, Lh5/e;->a:I

    .line 72
    .line 73
    if-lez p4, :cond_4

    .line 74
    .line 75
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 76
    .line 77
    .line 78
    move-result p4

    .line 79
    if-nez p4, :cond_2

    .line 80
    .line 81
    invoke-virtual {p2}, Ljava/io/File;->mkdirs()Z

    .line 82
    .line 83
    .line 84
    :cond_2
    new-instance p4, Ljava/io/File;

    .line 85
    .line 86
    new-instance v0, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string p5, "HIBY_EXTENSION"

    .line 95
    .line 96
    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p5

    .line 103
    invoke-direct {p4, p2, p5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iput-object p4, p0, Lh5/e;->c:Ljava/io/File;

    .line 107
    .line 108
    new-instance p2, Ljava/io/RandomAccessFile;

    .line 109
    .line 110
    iget-object p4, p0, Lh5/e;->c:Ljava/io/File;

    .line 111
    .line 112
    const-string p5, "rwd"

    .line 113
    .line 114
    invoke-direct {p2, p4, p5}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    iget p4, p0, Lh5/e;->a:I

    .line 118
    .line 119
    int-to-long p4, p4

    .line 120
    invoke-virtual {p2, p4, p5}, Ljava/io/RandomAccessFile;->setLength(J)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p2}, Ljava/io/RandomAccessFile;->close()V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 127
    .line 128
    .line 129
    iget p1, p0, Lh5/e;->a:I

    .line 130
    .line 131
    rem-int p2, p1, p3

    .line 132
    .line 133
    if-nez p2, :cond_3

    .line 134
    .line 135
    div-int/2addr p1, p3

    .line 136
    goto :goto_1

    .line 137
    :cond_3
    div-int/2addr p1, p3

    .line 138
    add-int/lit8 p1, p1, 0x1

    .line 139
    .line 140
    :goto_1
    iput p1, p0, Lh5/e;->b:I

    .line 141
    .line 142
    iget-object p1, p0, Lh5/e;->d:Ljava/lang/String;

    .line 143
    .line 144
    invoke-virtual {p0, p1}, Lh5/e;->d(Ljava/lang/String;)Ljava/util/Map;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    iput-object p1, p0, Lh5/e;->j:Ljava/util/Map;

    .line 149
    .line 150
    iget p1, p0, Lh5/e;->a:I

    .line 151
    .line 152
    int-to-long p1, p1

    .line 153
    iget-object p3, p0, Lh5/e;->d:Ljava/lang/String;

    .line 154
    .line 155
    invoke-static {p1, p2, p3}, Lh5/d;->updateTotalSize(JLjava/lang/String;)V

    .line 156
    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_4
    new-instance p1, Ljava/lang/RuntimeException;

    .line 160
    .line 161
    const-string p2, "file is incorrect!"

    .line 162
    .line 163
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 167
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 168
    .line 169
    .line 170
    :goto_3
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    iget-object p1, p1, Lh5/i;->a:Ljava/util/HashMap;

    .line 175
    .line 176
    iget-object p2, p0, Lh5/e;->d:Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    check-cast p1, Lh5/g;

    .line 183
    .line 184
    if-eqz p1, :cond_5

    .line 185
    .line 186
    iget-boolean p1, p1, Lh5/g;->l:Z

    .line 187
    .line 188
    if-eqz p1, :cond_5

    .line 189
    .line 190
    invoke-static {}, Lcom/auraudio/music/tools/FileTools;->getInstance()Lcom/auraudio/music/tools/FileTools;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    new-instance p2, Ljava/lang/StringBuilder;

    .line 195
    .line 196
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 197
    .line 198
    .line 199
    iget-object p3, p0, Lh5/e;->l:Ljava/io/File;

    .line 200
    .line 201
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    const-string p3, "/"

    .line 205
    .line 206
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    iget-object p4, p0, Lh5/e;->i:Ljava/lang/String;

    .line 210
    .line 211
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/FileTools;->deleteFile(Ljava/lang/String;)Z

    .line 219
    .line 220
    .line 221
    move-result p1

    .line 222
    if-eqz p1, :cond_5

    .line 223
    .line 224
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 225
    .line 226
    new-instance p2, Ljava/lang/StringBuilder;

    .line 227
    .line 228
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 229
    .line 230
    .line 231
    const-string p4, "delete sucess:"

    .line 232
    .line 233
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    iget-object p4, p0, Lh5/e;->l:Ljava/io/File;

    .line 237
    .line 238
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    iget-object p3, p0, Lh5/e;->i:Ljava/lang/String;

    .line 245
    .line 246
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object p2

    .line 253
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    :cond_5
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lh5/e;->d:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lh5/d;->deleteDownloadSong(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(Lh5/c;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v1, p0, Lh5/e;->d:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v2, p0, Lh5/e;->l:Ljava/io/File;

    .line 4
    .line 5
    iget v3, p0, Lh5/e;->k:I

    .line 6
    .line 7
    iget-object v4, p0, Lh5/e;->g:Landroid/content/Context;

    .line 8
    .line 9
    iget-object v5, p0, Lh5/e;->i:Ljava/lang/String;

    .line 10
    .line 11
    move-object v0, p0

    .line 12
    invoke-virtual/range {v0 .. v5}, Lh5/e;->a(Ljava/lang/String;Ljava/io/File;ILandroid/content/Context;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lh5/e;->c:Ljava/io/File;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    iget-object v9, p0, Lh5/e;->f:[Lh5/j;

    .line 26
    .line 27
    array-length v1, v9

    .line 28
    if-ge v0, v1, :cond_1

    .line 29
    .line 30
    new-instance v10, Lh5/j;

    .line 31
    .line 32
    iget-object v3, p0, Lh5/e;->c:Ljava/io/File;

    .line 33
    .line 34
    iget v4, p0, Lh5/e;->b:I

    .line 35
    .line 36
    iget-object v5, p0, Lh5/e;->d:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v1, p0, Lh5/e;->j:Ljava/util/Map;

    .line 39
    .line 40
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    move-object v6, v1

    .line 49
    check-cast v6, Ljava/lang/Integer;

    .line 50
    .line 51
    iget-object v8, p0, Lh5/e;->g:Landroid/content/Context;

    .line 52
    .line 53
    move-object v1, v10

    .line 54
    move v2, v0

    .line 55
    move-object v7, p0

    .line 56
    invoke-direct/range {v1 .. v8}, Lh5/j;-><init>(ILjava/io/File;ILjava/lang/String;Ljava/lang/Integer;Lh5/e;Landroid/content/Context;)V

    .line 57
    .line 58
    .line 59
    aput-object v10, v9, v0

    .line 60
    .line 61
    new-instance v1, Ljava/lang/Thread;

    .line 62
    .line 63
    iget-object v2, p0, Lh5/e;->f:[Lh5/j;

    .line 64
    .line 65
    aget-object v2, v2, v0

    .line 66
    .line 67
    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 71
    .line 72
    .line 73
    add-int/lit8 v0, v0, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    :goto_1
    iget-object v0, p0, Lh5/e;->f:[Lh5/j;

    .line 77
    .line 78
    invoke-virtual {p0, v0}, Lh5/e;->f([Lh5/j;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-nez v0, :cond_2

    .line 83
    .line 84
    iget-boolean v0, p0, Lh5/e;->h:Z

    .line 85
    .line 86
    if-nez v0, :cond_2

    .line 87
    .line 88
    iget-boolean v0, p0, Lh5/e;->e:Z

    .line 89
    .line 90
    if-nez v0, :cond_2

    .line 91
    .line 92
    const-wide/16 v0, 0x3e8

    .line 93
    .line 94
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Lh5/e;->g()V

    .line 98
    .line 99
    .line 100
    if-eqz p1, :cond_1

    .line 101
    .line 102
    iget-object v0, p0, Lh5/e;->f:[Lh5/j;

    .line 103
    .line 104
    invoke-virtual {p0, v0}, Lh5/e;->e([Lh5/j;)I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    iget v1, p0, Lh5/e;->a:I

    .line 109
    .line 110
    invoke-interface {p1, v0, v1}, Lh5/c;->a(II)V

    .line 111
    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_2
    iget-object p1, p0, Lh5/e;->f:[Lh5/j;

    .line 115
    .line 116
    invoke-virtual {p0, p1}, Lh5/e;->f([Lh5/j;)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_3

    .line 121
    .line 122
    const/4 p1, 0x1

    .line 123
    iput-boolean p1, p0, Lh5/e;->m:Z

    .line 124
    .line 125
    :cond_3
    return-void
.end method

.method public declared-synchronized d(Ljava/lang/String;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/util/HashMap;

    .line 3
    .line 4
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Lh5/d;->getProgress(Ljava/lang/String;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-static {p1}, Lh5/d;->getThreadID(Ljava/lang/String;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v3

    .line 15
    long-to-int p1, v3

    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    long-to-int v2, v1

    .line 21
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    monitor-exit p0

    .line 29
    return-object v0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    monitor-exit p0

    .line 32
    throw p1
.end method

.method public final e([Lh5/j;)I
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    if-ge v1, v0, :cond_0

    .line 5
    .line 6
    aget-object v3, p1, v1

    .line 7
    .line 8
    iget v3, v3, Lh5/j;->d:I

    .line 9
    .line 10
    add-int/2addr v2, v3

    .line 11
    add-int/lit8 v1, v1, 0x1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return v2
.end method

.method public final f([Lh5/j;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    array-length v1, p1

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    if-ge v2, v1, :cond_1

    .line 5
    .line 6
    aget-object v3, p1, v2

    .line 7
    .line 8
    iget-boolean v3, v3, Lh5/j;->e:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    if-nez v3, :cond_0

    .line 11
    .line 12
    return v0

    .line 13
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :catch_0
    return v0
.end method

.method public final g()V
    .locals 3

    .line 1
    iget-object v0, p0, Lh5/e;->f:[Lh5/j;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lh5/e;->e([Lh5/j;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    int-to-long v0, v0

    .line 8
    iget-object v2, p0, Lh5/e;->d:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1, v2}, Lh5/d;->updateProgress(JLjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
