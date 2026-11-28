.class final Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/upstream/DataSource;


# static fields
.field private static final TAG:Ljava/lang/String; = "ProgressiveDataSource"


# instance fields
.field private assetDownload:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

.field private cacheFile:Ljava/io/RandomAccessFile;

.field private canWriteToCache:Z

.field private dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

.field private final downloadManager:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;

.field private totalBytesRead:J

.field private upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

.field private useCache:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;Lcom/google/android/exoplayer2/upstream/DataSource;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->downloadManager:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->canWriteToCache:Z

    .line 9
    .line 10
    return-void
.end method

.method private handleDownloadCancellation()J
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->useCache:Z

    .line 3
    .line 4
    new-instance v1, Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 7
    .line 8
    iget-object v2, v0, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 9
    .line 10
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->totalBytesRead:J

    .line 11
    .line 12
    iget-wide v5, v0, Lcom/google/android/exoplayer2/upstream/DataSpec;->length:J

    .line 13
    .line 14
    iget-object v7, v0, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 15
    .line 16
    iget v8, v0, Lcom/google/android/exoplayer2/upstream/DataSpec;->flags:I

    .line 17
    .line 18
    invoke-direct/range {v1 .. v8}, Lcom/google/android/exoplayer2/upstream/DataSpec;-><init>(Landroid/net/Uri;JJLjava/lang/String;I)V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->cacheFile:Ljava/io/RandomAccessFile;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->close()V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 31
    .line 32
    invoke-interface {v0}, Lcom/google/android/exoplayer2/upstream/DataSource;->close()V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 38
    .line 39
    invoke-interface {v0, p0}, Lcom/google/android/exoplayer2/upstream/DataSource;->open(Lcom/google/android/exoplayer2/upstream/DataSpec;)J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    return-wide v0
.end method

.method private readFromCacheFile([BII)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->assetDownload:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->totalBytesRead:J

    .line 4
    .line 5
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->hasBytesAvailable(J)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->assetDownload:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->waitForData()V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->assetDownload:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->hasError()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_3

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->assetDownload:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->isCancelled()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->handleDownloadCancellation()J

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 37
    .line 38
    invoke-interface {p0, p1, p2, p3}, Lcom/google/android/exoplayer2/upstream/DataSource;->read([BII)I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    return p0

    .line 43
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->cacheFile:Ljava/io/RandomAccessFile;

    .line 44
    .line 45
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/RandomAccessFile;->read([BII)I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-lez p1, :cond_2

    .line 50
    .line 51
    iget-wide p2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->totalBytesRead:J

    .line 52
    .line 53
    int-to-long v0, p1

    .line 54
    add-long/2addr p2, v0

    .line 55
    iput-wide p2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->totalBytesRead:J

    .line 56
    .line 57
    :cond_2
    return p1

    .line 58
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 59
    .line 60
    iget-object p1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 61
    .line 62
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->assetDownload:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->getError()Ljava/io/IOException;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    throw p0
.end method

.method private startDownload()J
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->downloadManager:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->startDownload(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;)Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->assetDownload:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->waitForData()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->assetDownload:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->isCancelled()Z

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->assetDownload:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->isCancelled()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->handleDownloadCancellation()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    return-wide v0

    .line 34
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 37
    .line 38
    new-instance v0, Ljava/io/RandomAccessFile;

    .line 39
    .line 40
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 41
    .line 42
    iget-object v1, v1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 43
    .line 44
    invoke-static {v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->getAssetFile(Ljava/lang/String;)Ljava/io/File;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v2, "r"

    .line 49
    .line 50
    invoke-direct {v0, v1, v2}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->cacheFile:Ljava/io/RandomAccessFile;

    .line 54
    .line 55
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 56
    .line 57
    iget-wide v1, v1, Lcom/google/android/exoplayer2/upstream/DataSpec;->position:J

    .line 58
    .line 59
    invoke-virtual {v0, v1, v2}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 63
    .line 64
    iget-wide v0, v0, Lcom/google/android/exoplayer2/upstream/DataSpec;->position:J

    .line 65
    .line 66
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->totalBytesRead:J

    .line 67
    .line 68
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->assetDownload:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 69
    .line 70
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->getBytesTotal()J

    .line 71
    .line 72
    .line 73
    move-result-wide v0

    .line 74
    const-wide/16 v2, -0x1

    .line 75
    .line 76
    cmp-long v2, v0, v2

    .line 77
    .line 78
    if-eqz v2, :cond_1

    .line 79
    .line 80
    iget-object v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 81
    .line 82
    iget-wide v2, v2, Lcom/google/android/exoplayer2/upstream/DataSpec;->position:J

    .line 83
    .line 84
    sub-long/2addr v0, v2

    .line 85
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 86
    .line 87
    iget-object p0, p0, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 88
    .line 89
    return-wide v0
.end method


# virtual methods
.method public addTransferListener(Lcom/google/android/exoplayer2/upstream/TransferListener;)V
    .locals 0

    .line 1
    return-void
.end method

.method public close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->useCache:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->downloadManager:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->stopDownload(Lcom/google/android/exoplayer2/upstream/DataSpec;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->cacheFile:Ljava/io/RandomAccessFile;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->close()V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 20
    .line 21
    invoke-interface {p0}, Lcom/google/android/exoplayer2/upstream/DataSource;->close()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public getResponseHeaders()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/upstream/DataSource;->getResponseHeaders()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getUri()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/upstream/DataSource;->getUri()Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public isReadingFromNetwork()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->useCache:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->assetDownload:Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;->isCompleted()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    xor-int/lit8 p0, p0, 0x1

    .line 14
    .line 15
    return p0

    .line 16
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 17
    .line 18
    invoke-interface {p0}, Lcom/google/android/exoplayer2/upstream/DataSource;->isReadingFromNetwork()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0
.end method

.method public open(Lcom/google/android/exoplayer2/upstream/DataSpec;)J
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, v1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 8
    .line 9
    invoke-static {v2}, Lcom/apple/android/music/playback/util/PlaybackUtil;->isFileUri(Landroid/net/Uri;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    iget-object v3, v1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    const/4 v5, 0x0

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sget-object v6, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 20
    .line 21
    invoke-virtual {v6, v3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->hasFullAsset(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    move v3, v4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v3, v5

    .line 30
    :goto_0
    if-eqz v3, :cond_1

    .line 31
    .line 32
    iget-object v6, v1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {v6}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->getAssetFile(Ljava/lang/String;)Ljava/io/File;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    new-instance v7, Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 39
    .line 40
    invoke-static {v6}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    iget-wide v9, v1, Lcom/google/android/exoplayer2/upstream/DataSpec;->absoluteStreamPosition:J

    .line 45
    .line 46
    iget-wide v11, v1, Lcom/google/android/exoplayer2/upstream/DataSpec;->position:J

    .line 47
    .line 48
    iget-wide v13, v1, Lcom/google/android/exoplayer2/upstream/DataSpec;->length:J

    .line 49
    .line 50
    iget-object v15, v1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 51
    .line 52
    iget v1, v1, Lcom/google/android/exoplayer2/upstream/DataSpec;->flags:I

    .line 53
    .line 54
    move/from16 v16, v1

    .line 55
    .line 56
    invoke-direct/range {v7 .. v16}, Lcom/google/android/exoplayer2/upstream/DataSpec;-><init>(Landroid/net/Uri;JJJLjava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    iput-object v7, v0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    iput-object v1, v0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 63
    .line 64
    :goto_1
    iget-object v1, v0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 65
    .line 66
    iget-object v6, v1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 67
    .line 68
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    if-nez v2, :cond_5

    .line 72
    .line 73
    if-eqz v3, :cond_2

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_2
    iget-boolean v1, v0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->canWriteToCache:Z

    .line 77
    .line 78
    if-eqz v1, :cond_3

    .line 79
    .line 80
    iget-object v1, v0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 81
    .line 82
    iget-object v1, v1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 83
    .line 84
    if-eqz v1, :cond_3

    .line 85
    .line 86
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-nez v1, :cond_3

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_3
    move v4, v5

    .line 94
    :goto_2
    iput-boolean v4, v0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->useCache:Z

    .line 95
    .line 96
    if-eqz v4, :cond_4

    .line 97
    .line 98
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->startDownload()J

    .line 99
    .line 100
    .line 101
    move-result-wide v0

    .line 102
    return-wide v0

    .line 103
    :cond_4
    iget-object v1, v0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 104
    .line 105
    iget-object v0, v0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 106
    .line 107
    invoke-interface {v1, v0}, Lcom/google/android/exoplayer2/upstream/DataSource;->open(Lcom/google/android/exoplayer2/upstream/DataSpec;)J

    .line 108
    .line 109
    .line 110
    move-result-wide v0

    .line 111
    return-wide v0

    .line 112
    :cond_5
    :goto_3
    iput-boolean v5, v0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->useCache:Z

    .line 113
    .line 114
    new-instance v1, Lcom/google/android/exoplayer2/upstream/FileDataSource;

    .line 115
    .line 116
    invoke-direct {v1}, Lcom/google/android/exoplayer2/upstream/FileDataSource;-><init>()V

    .line 117
    .line 118
    .line 119
    iput-object v1, v0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 120
    .line 121
    iget-object v0, v0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 122
    .line 123
    invoke-interface {v1, v0}, Lcom/google/android/exoplayer2/upstream/DataSource;->open(Lcom/google/android/exoplayer2/upstream/DataSpec;)J

    .line 124
    .line 125
    .line 126
    move-result-wide v0

    .line 127
    return-wide v0
.end method

.method public read([BII)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->useCache:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->readFromCacheFile([BII)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 11
    .line 12
    invoke-interface {p0, p1, p2, p3}, Lcom/google/android/exoplayer2/upstream/DataSource;->read([BII)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method
