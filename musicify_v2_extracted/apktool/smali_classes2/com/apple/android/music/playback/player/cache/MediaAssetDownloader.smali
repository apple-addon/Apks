.class final Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;
    }
.end annotation


# static fields
.field private static final BUFFER_SIZE:I = 0x20000

.field private static final TAG:Ljava/lang/String; = "MediaAssetDownloader"


# instance fields
.field private final dataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

.field private final dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

.field private final download:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

.field private final listener:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->download:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;

    .line 11
    .line 12
    return-void
.end method

.method private static checkFreeSpace(Ljava/io/File;J)Z
    .locals 4

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v0, p1, v0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-lez v0, :cond_1

    .line 7
    .line 8
    new-instance v0, Landroid/os/StatFs;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v0, p0}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/os/StatFs;->getAvailableBytes()J

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    cmp-long p0, v2, p1

    .line 22
    .line 23
    if-lez p0, :cond_0

    .line 24
    .line 25
    return v1

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0

    .line 28
    :cond_1
    return v1
.end method

.method private static closeDataSource(Lcom/google/android/exoplayer2/upstream/DataSource;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p0}, Lcom/google/android/exoplayer2/upstream/DataSource;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    :catch_0
    :cond_0
    return-void
.end method

.method private static closeOutput(Ljava/io/Closeable;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    :catch_0
    :cond_0
    return-void
.end method

.method private static openConnection(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;Ljava/io/RandomAccessFile;Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;)J
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/io/RandomAccessFile;->length()J

    .line 2
    .line 3
    .line 4
    move-result-wide v2

    .line 5
    new-instance v0, Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 6
    .line 7
    iget-object v1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 8
    .line 9
    const-wide/16 v4, -0x1

    .line 10
    .line 11
    iget-object v6, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct/range {v0 .. v6}, Lcom/google/android/exoplayer2/upstream/DataSpec;-><init>(Landroid/net/Uri;JJLjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0, v0}, Lcom/google/android/exoplayer2/upstream/DataSource;->open(Lcom/google/android/exoplayer2/upstream/DataSpec;)J

    .line 17
    .line 18
    .line 19
    move-result-wide p0

    .line 20
    add-long v0, v2, p0

    .line 21
    .line 22
    invoke-virtual {p3, v0, v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->setBytesTotal(J)V

    .line 23
    .line 24
    .line 25
    const-wide/16 v0, 0x0

    .line 26
    .line 27
    cmp-long v0, v2, v0

    .line 28
    .line 29
    if-lez v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p3, v2, v3}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->appendBytes(J)V

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-virtual {p2, v2, v3}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 35
    .line 36
    .line 37
    return-wide p0
.end method

.method private static readData(Lcom/google/android/exoplayer2/upstream/DataSource;[BI)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/high16 v0, 0x20000

    .line 2
    .line 3
    sub-int/2addr v0, p2

    .line 4
    invoke-interface {p0, p1, p2, v0}, Lcom/google/android/exoplayer2/upstream/DataSource;->read([BII)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method private static writeData(Ljava/io/RandomAccessFile;[BIILcom/apple/android/music/playback/player/cache/MediaAssetDownload;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Ljava/io/RandomAccessFile;->write([BII)V

    .line 2
    .line 3
    .line 4
    int-to-long p0, p3

    .line 5
    invoke-virtual {p4, p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->appendBytes(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 10

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 7
    .line 8
    iget-object v1, v0, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-static {v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->getAssetFile(Ljava/lang/String;)Ljava/io/File;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 23
    .line 24
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->download:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->setCancelled()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_a

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/io/File;->canWrite()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    goto/16 :goto_3

    .line 46
    .line 47
    :cond_2
    const/4 v1, 0x0

    .line 48
    :try_start_0
    iget-object v2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 49
    .line 50
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    iget-object v2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;

    .line 54
    .line 55
    iget-object v3, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 56
    .line 57
    invoke-interface {v2, v3}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;->onDownloadStarted(Lcom/google/android/exoplayer2/upstream/DataSpec;)V

    .line 58
    .line 59
    .line 60
    new-instance v2, Ljava/io/RandomAccessFile;

    .line 61
    .line 62
    const-string v3, "rwd"

    .line 63
    .line 64
    invoke-direct {v2, v0, v3}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 65
    .line 66
    .line 67
    :try_start_1
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 68
    .line 69
    iget-object v3, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 70
    .line 71
    iget-object v4, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->download:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 72
    .line 73
    invoke-static {v1, v3, v2, v4}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->openConnection(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;Ljava/io/RandomAccessFile;Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;)J

    .line 74
    .line 75
    .line 76
    move-result-wide v3

    .line 77
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;

    .line 78
    .line 79
    iget-object v5, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 80
    .line 81
    invoke-interface {v1, v5, v3, v4}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;->onDownloadTotalSize(Lcom/google/android/exoplayer2/upstream/DataSpec;J)V

    .line 82
    .line 83
    .line 84
    const-wide/16 v5, 0x0

    .line 85
    .line 86
    cmp-long v1, v3, v5

    .line 87
    .line 88
    if-nez v1, :cond_3

    .line 89
    .line 90
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 91
    .line 92
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->download:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 96
    .line 97
    invoke-virtual {v2}, Ljava/io/RandomAccessFile;->length()J

    .line 98
    .line 99
    .line 100
    move-result-wide v3

    .line 101
    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->setBytesTotal(J)V

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->download:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 105
    .line 106
    invoke-virtual {v2}, Ljava/io/RandomAccessFile;->length()J

    .line 107
    .line 108
    .line 109
    move-result-wide v3

    .line 110
    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->appendBytes(J)V

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->download:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 114
    .line 115
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->setCompleted()V

    .line 116
    .line 117
    .line 118
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;

    .line 119
    .line 120
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 121
    .line 122
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;->onDownloadCompleted(Lcom/google/android/exoplayer2/upstream/DataSpec;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 123
    .line 124
    .line 125
    invoke-static {v2}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->closeOutput(Ljava/io/Closeable;)V

    .line 126
    .line 127
    .line 128
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 129
    .line 130
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->closeDataSource(Lcom/google/android/exoplayer2/upstream/DataSource;)V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :catchall_0
    move-exception v0

    .line 135
    move-object v1, v2

    .line 136
    goto/16 :goto_2

    .line 137
    .line 138
    :catch_0
    move-exception v0

    .line 139
    move-object v1, v2

    .line 140
    goto/16 :goto_1

    .line 141
    .line 142
    :cond_3
    :try_start_2
    invoke-static {v0, v3, v4}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->checkFreeSpace(Ljava/io/File;J)Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-nez v0, :cond_4

    .line 147
    .line 148
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 149
    .line 150
    iget-object v1, v0, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 151
    .line 152
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;

    .line 153
    .line 154
    invoke-interface {v1, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;->onDownloadCancelled(Lcom/google/android/exoplayer2/upstream/DataSpec;)V

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->download:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 158
    .line 159
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->setCancelled()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 160
    .line 161
    .line 162
    invoke-static {v2}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->closeOutput(Ljava/io/Closeable;)V

    .line 163
    .line 164
    .line 165
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 166
    .line 167
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->closeDataSource(Lcom/google/android/exoplayer2/upstream/DataSource;)V

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :cond_4
    const/high16 v0, 0x20000

    .line 172
    .line 173
    :try_start_3
    new-array v1, v0, [B

    .line 174
    .line 175
    const/4 v3, 0x0

    .line 176
    :goto_0
    move v4, v3

    .line 177
    :cond_5
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    if-eqz v7, :cond_6

    .line 182
    .line 183
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 184
    .line 185
    iget-object v0, v0, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 186
    .line 187
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;

    .line 188
    .line 189
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 190
    .line 191
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;->onDownloadCancelled(Lcom/google/android/exoplayer2/upstream/DataSpec;)V

    .line 192
    .line 193
    .line 194
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->download:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 195
    .line 196
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->setCancelled()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 197
    .line 198
    .line 199
    invoke-static {v2}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->closeOutput(Ljava/io/Closeable;)V

    .line 200
    .line 201
    .line 202
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 203
    .line 204
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->closeDataSource(Lcom/google/android/exoplayer2/upstream/DataSource;)V

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :cond_6
    :try_start_4
    iget-object v7, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 209
    .line 210
    invoke-static {v7, v1, v4}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->readData(Lcom/google/android/exoplayer2/upstream/DataSource;[BI)I

    .line 211
    .line 212
    .line 213
    move-result v7

    .line 214
    const/4 v8, -0x1

    .line 215
    if-ne v7, v8, :cond_7

    .line 216
    .line 217
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 218
    .line 219
    iget-object v0, v0, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 220
    .line 221
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;

    .line 222
    .line 223
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 224
    .line 225
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;->onDownloadCompleted(Lcom/google/android/exoplayer2/upstream/DataSpec;)V

    .line 226
    .line 227
    .line 228
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->download:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 229
    .line 230
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->setCompleted()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 231
    .line 232
    .line 233
    invoke-static {v2}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->closeOutput(Ljava/io/Closeable;)V

    .line 234
    .line 235
    .line 236
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 237
    .line 238
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->closeDataSource(Lcom/google/android/exoplayer2/upstream/DataSource;)V

    .line 239
    .line 240
    .line 241
    return-void

    .line 242
    :cond_7
    int-to-long v8, v7

    .line 243
    add-long/2addr v5, v8

    .line 244
    :try_start_5
    iget-object v8, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;

    .line 245
    .line 246
    iget-object v9, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 247
    .line 248
    invoke-interface {v8, v9, v5, v6}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;->onDownloadProgressSize(Lcom/google/android/exoplayer2/upstream/DataSpec;J)V

    .line 249
    .line 250
    .line 251
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 252
    .line 253
    .line 254
    move-result v8

    .line 255
    if-eqz v8, :cond_8

    .line 256
    .line 257
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 258
    .line 259
    iget-object v0, v0, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 260
    .line 261
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;

    .line 262
    .line 263
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 264
    .line 265
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;->onDownloadCancelled(Lcom/google/android/exoplayer2/upstream/DataSpec;)V

    .line 266
    .line 267
    .line 268
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->download:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 269
    .line 270
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->setCancelled()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 271
    .line 272
    .line 273
    invoke-static {v2}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->closeOutput(Ljava/io/Closeable;)V

    .line 274
    .line 275
    .line 276
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 277
    .line 278
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->closeDataSource(Lcom/google/android/exoplayer2/upstream/DataSource;)V

    .line 279
    .line 280
    .line 281
    return-void

    .line 282
    :cond_8
    if-lez v7, :cond_9

    .line 283
    .line 284
    :try_start_6
    iget-object v8, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->download:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 285
    .line 286
    invoke-static {v2, v1, v4, v7, v8}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->writeData(Ljava/io/RandomAccessFile;[BIILcom/apple/android/music/playback/player/cache/MediaAssetDownload;)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 287
    .line 288
    .line 289
    :cond_9
    add-int/2addr v4, v7

    .line 290
    if-lt v4, v0, :cond_5

    .line 291
    .line 292
    goto :goto_0

    .line 293
    :catchall_1
    move-exception v0

    .line 294
    goto :goto_2

    .line 295
    :catch_1
    move-exception v0

    .line 296
    :goto_1
    :try_start_7
    iget-object v2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 297
    .line 298
    iget-object v2, v2, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 299
    .line 300
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    iget-object v2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;

    .line 304
    .line 305
    iget-object v3, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 306
    .line 307
    invoke-interface {v2, v3, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;->onDownloadError(Lcom/google/android/exoplayer2/upstream/DataSpec;Ljava/io/IOException;)V

    .line 308
    .line 309
    .line 310
    iget-object v2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->download:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 311
    .line 312
    invoke-virtual {v2, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->setError(Ljava/io/IOException;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 313
    .line 314
    .line 315
    invoke-static {v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->closeOutput(Ljava/io/Closeable;)V

    .line 316
    .line 317
    .line 318
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 319
    .line 320
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->closeDataSource(Lcom/google/android/exoplayer2/upstream/DataSource;)V

    .line 321
    .line 322
    .line 323
    return-void

    .line 324
    :goto_2
    invoke-static {v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->closeOutput(Ljava/io/Closeable;)V

    .line 325
    .line 326
    .line 327
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 328
    .line 329
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->closeDataSource(Lcom/google/android/exoplayer2/upstream/DataSource;)V

    .line 330
    .line 331
    .line 332
    throw v0

    .line 333
    :cond_a
    :goto_3
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 334
    .line 335
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;->download:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 339
    .line 340
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->setCancelled()V

    .line 341
    .line 342
    .line 343
    return-void
.end method
