.class public final Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/upstream/DataSource$Factory;


# static fields
.field private static final TAG:Ljava/lang/String; = "PlayerDataSourceFactory"


# instance fields
.field private connectTimeoutMs:I

.field private final cookieManager:Ljava/net/CookieManager;

.field private final downloadManager:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private readTimeoutMs:I

.field private final transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;Lcom/google/android/exoplayer2/upstream/TransferListener;)V
    .locals 6

    const/16 v4, 0xfa0

    const/16 v5, 0x7d0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;Lcom/google/android/exoplayer2/upstream/TransferListener;II)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;Lcom/google/android/exoplayer2/upstream/TransferListener;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->downloadManager:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;

    .line 4
    iput-object p3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 5
    new-instance p1, Ljava/net/CookieManager;

    const/4 p2, 0x0

    sget-object p3, Ljava/net/CookiePolicy;->ACCEPT_ORIGINAL_SERVER:Ljava/net/CookiePolicy;

    invoke-direct {p1, p2, p3}, Ljava/net/CookieManager;-><init>(Ljava/net/CookieStore;Ljava/net/CookiePolicy;)V

    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->cookieManager:Ljava/net/CookieManager;

    .line 6
    iput p4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->connectTimeoutMs:I

    .line 7
    iput p5, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->readTimeoutMs:I

    return-void
.end method


# virtual methods
.method public addDownloadKeyCookie(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    :try_start_0
    new-instance v0, Ljava/net/URI;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance p1, Ljava/net/HttpCookie;

    .line 16
    .line 17
    const-string v1, "downloadKey"

    .line 18
    .line 19
    const-string v2, "UTF-8"

    .line 20
    .line 21
    invoke-static {p2, v2}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-direct {p1, v1, p2}, Ljava/net/HttpCookie;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/net/URI;->getHost()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {p1, p2}, Ljava/net/HttpCookie;->setDomain(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-wide/32 v1, 0x93a80

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v1, v2}, Ljava/net/HttpCookie;->setMaxAge(J)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/net/URI;->getPath()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {p1, p2}, Ljava/net/HttpCookie;->setPath(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const/4 p2, 0x0

    .line 49
    invoke-virtual {p1, p2}, Ljava/net/HttpCookie;->setVersion(I)V

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->cookieManager:Ljava/net/CookieManager;

    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/net/CookieManager;->getCookieStore()Ljava/net/CookieStore;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-interface {p0, v0, p1}, Ljava/net/CookieStore;->add(Ljava/net/URI;Ljava/net/HttpCookie;)V
    :try_end_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    :catch_0
    :cond_1
    :goto_0
    return-void
.end method

.method public createDataSource()Lcom/google/android/exoplayer2/upstream/DataSource;
    .locals 9

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getUserAgent()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 10
    .line 11
    iget-object v4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->cookieManager:Ljava/net/CookieManager;

    .line 12
    .line 13
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    iget-object v6, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 18
    .line 19
    iget v7, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->connectTimeoutMs:I

    .line 20
    .line 21
    iget v8, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->readTimeoutMs:I

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;-><init>(ILjava/lang/String;Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/net/CookieManager;Ljava/util/UUID;Lcom/google/android/exoplayer2/upstream/TransferListener;II)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;

    .line 28
    .line 29
    iget-object v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->downloadManager:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 32
    .line 33
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canWriteToPlaybackCache()Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    invoke-direct {v1, v2, v0, p0}, Lcom/apple/android/music/playback/player/datasource/PlayerProgressiveDownloadDataSource;-><init>(Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;Lcom/google/android/exoplayer2/upstream/DataSource;Z)V

    .line 38
    .line 39
    .line 40
    return-object v1
.end method

.method public getPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTransferListener()Lcom/google/android/exoplayer2/upstream/TransferListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUserAgent()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getUserAgent()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public setConnectTimeout(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->connectTimeoutMs:I

    .line 2
    .line 3
    return-void
.end method

.method public setReadTimeout(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->readTimeoutMs:I

    .line 2
    .line 3
    return-void
.end method
