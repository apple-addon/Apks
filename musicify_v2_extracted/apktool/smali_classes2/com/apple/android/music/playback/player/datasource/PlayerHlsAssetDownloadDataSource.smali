.class public Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/upstream/DataSource;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0012\n\u0002\u0008\u0004\u0008\u0016\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0012\u0010\u0018\u001a\u00020\r2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0008\u0010\u0019\u001a\u00020\u0006H\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0008\u0010\u001c\u001a\u00020\u001dH\u0016J\u0012\u0010\u001e\u001a\u00020\u001d2\u0008\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\"\u0010!\u001a\u00020\"2\u0008\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"H\u0016J\"\u0010\'\u001a\u00020\u001d2\u0008\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"H\u0002R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\n \n*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\u000c\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006("
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;",
        "Lcom/google/android/exoplayer2/upstream/DataSource;",
        "cacheKey",
        "",
        "upstreamDataSource",
        "canWriteToCache",
        "",
        "<init>",
        "(Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/DataSource;Z)V",
        "TAG",
        "kotlin.jvm.PlatformType",
        "Ljava/lang/String;",
        "playbackStoreId",
        "",
        "currentUpstreamDataSource",
        "dataSpec",
        "Lcom/google/android/exoplayer2/upstream/DataSpec;",
        "cacheName",
        "readFromCache",
        "resetCacheData",
        "downloadFile",
        "Ljava/io/RandomAccessFile;",
        "bytesToRead",
        "bytesRead",
        "open",
        "isReadingFromNetwork",
        "getUri",
        "Landroid/net/Uri;",
        "close",
        "",
        "addTransferListener",
        "transferListener",
        "Lcom/google/android/exoplayer2/upstream/TransferListener;",
        "read",
        "",
        "buffer",
        "",
        "offset",
        "readLength",
        "cacheData",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final TAG:Ljava/lang/String;

.field private bytesRead:J

.field private bytesToRead:J

.field private cacheName:Ljava/lang/String;

.field private final canWriteToCache:Z

.field private currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

.field private dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

.field private downloadFile:Ljava/io/RandomAccessFile;

.field private final playbackStoreId:J

.field private readFromCache:Z

.field private resetCacheData:Z

.field private upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/DataSource;Z)V
    .locals 1

    .line 1
    const-string v0, "cacheKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "upstreamDataSource"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 15
    .line 16
    iput-boolean p3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->canWriteToCache:Z

    .line 17
    .line 18
    const-string p2, "PlayerHlsAssetDownloadDataSource"

    .line 19
    .line 20
    iput-object p2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->TAG:Ljava/lang/String;

    .line 21
    .line 22
    invoke-static {p1}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 29
    .line 30
    .line 31
    move-result-wide p1

    .line 32
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->playbackStoreId:J

    .line 33
    .line 34
    iget-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 35
    .line 36
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 40
    .line 41
    const-string p2, "the cache key ("

    .line 42
    .line 43
    const-string p3, ") is invalid"

    .line 44
    .line 45
    invoke-static {p2, p1, p3}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0
.end method

.method private final cacheData([BII)V
    .locals 9

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->readFromCache:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->cacheName:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->downloadFile:Ljava/io/RandomAccessFile;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const/4 v1, -0x1

    .line 18
    if-eq p3, v1, :cond_1

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    :try_start_0
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/RandomAccessFile;->write([BII)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-wide p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->bytesRead:J

    .line 26
    .line 27
    int-to-long v0, p3

    .line 28
    add-long/2addr p1, v0

    .line 29
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->bytesToRead:J

    .line 30
    .line 31
    cmp-long p1, p1, v0

    .line 32
    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    iget-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 36
    .line 37
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-wide v4, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->position:J

    .line 41
    .line 42
    iget-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 43
    .line 44
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-wide p1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->position:J

    .line 48
    .line 49
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->bytesToRead:J

    .line 50
    .line 51
    add-long v6, p1, v0

    .line 52
    .line 53
    sget-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 54
    .line 55
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->playbackStoreId:J

    .line 56
    .line 57
    iget-object v3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->cacheName:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-boolean v8, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->resetCacheData:Z

    .line 63
    .line 64
    invoke-virtual/range {v0 .. v8}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->setHlsChunkCached(JLjava/lang/String;JJZ)V

    .line 65
    .line 66
    .line 67
    const/4 p1, 0x0

    .line 68
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->resetCacheData:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    .line 70
    return-void

    .line 71
    :catch_0
    move-exception v0

    .line 72
    move-object p0, v0

    .line 73
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    :cond_1
    return-void
.end method


# virtual methods
.method public addTransferListener(Lcom/google/android/exoplayer2/upstream/TransferListener;)V
    .locals 0

    .line 1
    return-void
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/exoplayer2/upstream/DataSource;->close()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->readFromCache:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->resetCacheData:Z

    .line 10
    .line 11
    return-void
.end method

.method public getUri()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public isReadingFromNetwork()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/upstream/DataSource;->isReadingFromNetwork()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public open(Lcom/google/android/exoplayer2/upstream/DataSpec;)J
    .locals 14

    .line 1
    if-eqz p1, :cond_6

    .line 2
    .line 3
    iget-object v0, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->cacheName:Ljava/lang/String;

    .line 10
    .line 11
    if-eqz v0, :cond_5

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_5

    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 20
    .line 21
    iget-object v0, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/apple/android/music/playback/util/PlaybackUtil;->isFileUri(Landroid/net/Uri;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    sget-object v1, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 28
    .line 29
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->playbackStoreId:J

    .line 30
    .line 31
    iget-object v4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->cacheName:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-wide v5, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->position:J

    .line 37
    .line 38
    iget-wide v7, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->length:J

    .line 39
    .line 40
    add-long/2addr v7, v5

    .line 41
    invoke-virtual/range {v1 .. v8}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->isHlsChunkCached(JLjava/lang/String;JJ)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/upstream/DataSpec;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    const-string v3, "the cacheFile is null"

    .line 49
    .line 50
    if-nez v0, :cond_1

    .line 51
    .line 52
    if-eqz v2, :cond_1

    .line 53
    .line 54
    iget-wide v4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->playbackStoreId:J

    .line 55
    .line 56
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->cacheName:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v4, v5, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->getHlsAssetFile(JLjava/lang/String;)Ljava/io/File;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_0

    .line 66
    .line 67
    new-instance v4, Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 68
    .line 69
    invoke-static {v0}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    iget-wide v6, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->absoluteStreamPosition:J

    .line 74
    .line 75
    iget-wide v8, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->position:J

    .line 76
    .line 77
    iget-wide v10, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->length:J

    .line 78
    .line 79
    iget-object v12, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 80
    .line 81
    iget v13, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->flags:I

    .line 82
    .line 83
    invoke-direct/range {v4 .. v13}, Lcom/google/android/exoplayer2/upstream/DataSpec;-><init>(Landroid/net/Uri;JJJLjava/lang/String;I)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 88
    .line 89
    invoke-direct {p0, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p0

    .line 93
    :cond_1
    move-object v4, p1

    .line 94
    :goto_0
    iget-object v0, v4, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 95
    .line 96
    invoke-static {v0}, Lcom/apple/android/music/playback/util/PlaybackUtil;->isFileUri(Landroid/net/Uri;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->readFromCache:Z

    .line 101
    .line 102
    if-eqz v0, :cond_2

    .line 103
    .line 104
    new-instance p1, Lcom/google/android/exoplayer2/upstream/FileDataSource;

    .line 105
    .line 106
    invoke-direct {p1}, Lcom/google/android/exoplayer2/upstream/FileDataSource;-><init>()V

    .line 107
    .line 108
    .line 109
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 113
    .line 114
    iput-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 115
    .line 116
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->canWriteToCache:Z

    .line 117
    .line 118
    if-eqz v0, :cond_4

    .line 119
    .line 120
    iget-wide v5, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->playbackStoreId:J

    .line 121
    .line 122
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->cacheName:Ljava/lang/String;

    .line 123
    .line 124
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1, v5, v6, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->getHlsAssetFile(JLjava/lang/String;)Ljava/io/File;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    if-eqz v0, :cond_3

    .line 132
    .line 133
    new-instance v1, Ljava/io/RandomAccessFile;

    .line 134
    .line 135
    const-string v2, "rw"

    .line 136
    .line 137
    invoke-direct {v1, v0, v2}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iput-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->downloadFile:Ljava/io/RandomAccessFile;

    .line 141
    .line 142
    iget-wide v2, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->position:J

    .line 143
    .line 144
    invoke-virtual {v1, v2, v3}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_3
    new-instance p0, Ljava/io/IOException;

    .line 149
    .line 150
    invoke-direct {p0, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    throw p0

    .line 154
    :cond_4
    :goto_1
    const/4 p1, 0x1

    .line 155
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->resetCacheData:Z

    .line 156
    .line 157
    const-wide/16 v0, 0x0

    .line 158
    .line 159
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->bytesRead:J

    .line 160
    .line 161
    iget-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 162
    .line 163
    invoke-interface {p1, v4}, Lcom/google/android/exoplayer2/upstream/DataSource;->open(Lcom/google/android/exoplayer2/upstream/DataSpec;)J

    .line 164
    .line 165
    .line 166
    move-result-wide v0

    .line 167
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->bytesToRead:J

    .line 168
    .line 169
    return-wide v0

    .line 170
    :cond_5
    new-instance p0, Ljava/io/IOException;

    .line 171
    .line 172
    const-string p1, "the cache name is null"

    .line 173
    .line 174
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    throw p0

    .line 178
    :cond_6
    new-instance p0, Ljava/io/IOException;

    .line 179
    .line 180
    const-string p1, "DataSpec is null when opening"

    .line 181
    .line 182
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw p0
.end method

.method public read([BII)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Lcom/google/android/exoplayer2/upstream/DataSource;->read([BII)I

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->canWriteToCache:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->cacheData([BII)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-wide p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->bytesRead:J

    .line 15
    .line 16
    int-to-long v0, p3

    .line 17
    add-long/2addr p1, v0

    .line 18
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;->bytesRead:J

    .line 19
    .line 20
    return p3
.end method
