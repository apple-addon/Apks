.class public final Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/upstream/DataSource;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0012\n\u0002\u0008\u0004\u0018\u0000 !2\u00020\u0001:\u0001!B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0012\u0010\u0012\u001a\u00020\n2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\rH\u0016J\u0008\u0010\u0013\u001a\u00020\u0006H\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0008\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00172\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\"\u0010\u001b\u001a\u00020\u001c2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001cH\u0016R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000c\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;",
        "Lcom/google/android/exoplayer2/upstream/DataSource;",
        "cacheKey",
        "",
        "upstreamDataSource",
        "canWriteToCache",
        "",
        "<init>",
        "(Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/DataSource;Z)V",
        "playbackStoreId",
        "",
        "currentUpstreamDataSource",
        "dataSpec",
        "Lcom/google/android/exoplayer2/upstream/DataSpec;",
        "cacheName",
        "readFromCache",
        "byteOutput",
        "Ljava/io/ByteArrayOutputStream;",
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
        "Companion",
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


# static fields
.field public static final Companion:Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource$Companion;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private byteOutput:Ljava/io/ByteArrayOutputStream;

.field private cacheName:Ljava/lang/String;

.field private final canWriteToCache:Z

.field private currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

.field private dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

.field private final playbackStoreId:J

.field private readFromCache:Z

.field private upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->Companion:Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource$Companion;

    .line 8
    .line 9
    const-string v0, "PlayerHlsManifestDownloadDataSource"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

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
    iput-object p2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 15
    .line 16
    iput-boolean p3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->canWriteToCache:Z

    .line 17
    .line 18
    invoke-static {p1}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 25
    .line 26
    .line 27
    move-result-wide p1

    .line 28
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->playbackStoreId:J

    .line 29
    .line 30
    iget-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 31
    .line 32
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 33
    .line 34
    new-instance p1, Ljava/io/ByteArrayOutputStream;

    .line 35
    .line 36
    invoke-direct {p1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->byteOutput:Ljava/io/ByteArrayOutputStream;

    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 43
    .line 44
    const-string p2, "the cache key ("

    .line 45
    .line 46
    const-string p3, ") is invalid"

    .line 47
    .line 48
    invoke-static {p2, p1, p3}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0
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
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 6
    .line 7
    invoke-interface {v0}, Lcom/google/android/exoplayer2/upstream/DataSource;->close()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->readFromCache:Z

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 15
    .line 16
    const-string v0, "DataSpec is null when close"

    .line 17
    .line 18
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public getUri()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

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
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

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
    .locals 11

    .line 1
    if-eqz p1, :cond_4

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
    iput-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->cacheName:Ljava/lang/String;

    .line 10
    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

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
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->playbackStoreId:J

    .line 30
    .line 31
    iget-object v4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->cacheName:Ljava/lang/String;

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
    iget-object v3, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 46
    .line 47
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    if-nez v0, :cond_1

    .line 51
    .line 52
    if-eqz v2, :cond_1

    .line 53
    .line 54
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->playbackStoreId:J

    .line 55
    .line 56
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->cacheName:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v2, v3, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->getHlsAssetFile(JLjava/lang/String;)Ljava/io/File;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_0

    .line 66
    .line 67
    new-instance v1, Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 68
    .line 69
    invoke-static {v0}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iget-wide v3, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->absoluteStreamPosition:J

    .line 74
    .line 75
    iget-wide v5, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->position:J

    .line 76
    .line 77
    iget-wide v7, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->length:J

    .line 78
    .line 79
    iget-object v9, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 80
    .line 81
    iget v10, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->flags:I

    .line 82
    .line 83
    invoke-direct/range {v1 .. v10}, Lcom/google/android/exoplayer2/upstream/DataSpec;-><init>(Landroid/net/Uri;JJJLjava/lang/String;I)V

    .line 84
    .line 85
    .line 86
    move-object p1, v1

    .line 87
    goto :goto_0

    .line 88
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 89
    .line 90
    const-string p1, "the cacheFile is null"

    .line 91
    .line 92
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw p0

    .line 96
    :cond_1
    :goto_0
    iget-object v0, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 97
    .line 98
    invoke-static {v0}, Lcom/apple/android/music/playback/util/PlaybackUtil;->isFileUri(Landroid/net/Uri;)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_2

    .line 103
    .line 104
    const/4 v0, 0x1

    .line 105
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->readFromCache:Z

    .line 106
    .line 107
    new-instance v0, Lcom/google/android/exoplayer2/upstream/FileDataSource;

    .line 108
    .line 109
    invoke-direct {v0}, Lcom/google/android/exoplayer2/upstream/FileDataSource;-><init>()V

    .line 110
    .line 111
    .line 112
    iput-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_2
    const/4 v0, 0x0

    .line 116
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->readFromCache:Z

    .line 117
    .line 118
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->upstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 119
    .line 120
    iput-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 121
    .line 122
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 123
    .line 124
    invoke-interface {p0, p1}, Lcom/google/android/exoplayer2/upstream/DataSource;->open(Lcom/google/android/exoplayer2/upstream/DataSpec;)J

    .line 125
    .line 126
    .line 127
    move-result-wide p0

    .line 128
    return-wide p0

    .line 129
    :cond_3
    new-instance p0, Ljava/io/IOException;

    .line 130
    .line 131
    const-string p1, "the cache name is null"

    .line 132
    .line 133
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    throw p0

    .line 137
    :cond_4
    new-instance p0, Ljava/io/IOException;

    .line 138
    .line 139
    const-string p1, "DataSpec is null when opening"

    .line 140
    .line 141
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    throw p0
.end method

.method public read([BII)I
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->currentUpstreamDataSource:Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Lcom/google/android/exoplayer2/upstream/DataSource;->read([BII)I

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->readFromCache:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->cacheName:Ljava/lang/String;

    .line 13
    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 17
    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget-boolean v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->canWriteToCache:Z

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    const/4 v1, -0x1

    .line 26
    if-ne p3, v1, :cond_2

    .line 27
    .line 28
    sget-object v2, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 29
    .line 30
    iget-wide p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->playbackStoreId:J

    .line 31
    .line 32
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, p1, p2, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->getHlsAssetFile(JLjava/lang/String;)Ljava/io/File;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_3

    .line 40
    .line 41
    new-instance p2, Ljava/io/RandomAccessFile;

    .line 42
    .line 43
    const-string v0, "rwd"

    .line 44
    .line 45
    invoke-direct {p2, p1, v0}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-wide/16 v0, 0x0

    .line 49
    .line 50
    invoke-virtual {p2, v0, v1}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->byteOutput:Ljava/io/ByteArrayOutputStream;

    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->byteOutput:Ljava/io/ByteArrayOutputStream;

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    const/4 v1, 0x0

    .line 66
    invoke-virtual {p2, p1, v1, v0}, Ljava/io/RandomAccessFile;->write([BII)V

    .line 67
    .line 68
    .line 69
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->playbackStoreId:J

    .line 70
    .line 71
    iget-object v5, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->cacheName:Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    const-wide/16 v8, -0x1

    .line 77
    .line 78
    const/4 v10, 0x0

    .line 79
    const-wide/16 v6, 0x0

    .line 80
    .line 81
    invoke-virtual/range {v2 .. v10}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->setHlsChunkCached(JLjava/lang/String;JJZ)V

    .line 82
    .line 83
    .line 84
    return p3

    .line 85
    :cond_2
    if-lez p3, :cond_3

    .line 86
    .line 87
    if-eqz p1, :cond_3

    .line 88
    .line 89
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;->byteOutput:Ljava/io/ByteArrayOutputStream;

    .line 90
    .line 91
    invoke-virtual {p0, p1, p2, p3}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 92
    .line 93
    .line 94
    :cond_3
    :goto_0
    return p3
.end method
