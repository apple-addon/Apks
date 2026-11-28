.class public final Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/source/hls/HlsDataSourceFactory;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0018\u0000 #2\u00020\u0001:\u0001#B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u000c\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\n\u0010!\u001a\u0004\u0018\u00010\u0003H\u0016J\u0008\u0010\"\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0008\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u000cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;",
        "Lcom/google/android/exoplayer2/source/hls/HlsDataSourceFactory;",
        "userAgent",
        "",
        "playerContext",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "transferListener",
        "Lcom/google/android/exoplayer2/upstream/TransferListener;",
        "cacheKey",
        "storeId",
        "adamId",
        "keyServerUri",
        "Landroid/net/Uri;",
        "keyCertUri",
        "keyServerProtocolType",
        "assetDownloadedName",
        "downloadedUri",
        "cacheToFile",
        "",
        "drmManager",
        "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;",
        "<init>",
        "(Ljava/lang/String;Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/google/android/exoplayer2/upstream/TransferListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V",
        "playbackSessionId",
        "Ljava/util/UUID;",
        "cookieManager",
        "Ljava/net/CookieManager;",
        "hlsDownloadInfo",
        "Lcom/apple/android/music/playback/util/HlsDownloadInfo;",
        "createDataSource",
        "Lcom/google/android/exoplayer2/upstream/DataSource;",
        "dataType",
        "",
        "getDedicateDownloadedPlaylist",
        "getHlsDownloadInfo",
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
.field public static final Companion:Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory$Companion;

.field private static final TAG:Ljava/lang/String; = "HlsDataSrcFactory"


# instance fields
.field private final adamId:Ljava/lang/String;

.field private final assetDownloadedName:Ljava/lang/String;

.field private final cacheKey:Ljava/lang/String;

.field private final cacheToFile:Z

.field private final cookieManager:Ljava/net/CookieManager;

.field private final downloadedUri:Ljava/lang/String;

.field private final drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

.field private final hlsDownloadInfo:Lcom/apple/android/music/playback/util/HlsDownloadInfo;

.field private final keyCertUri:Landroid/net/Uri;

.field private final keyServerProtocolType:Ljava/lang/String;

.field private final keyServerUri:Landroid/net/Uri;

.field private final playbackSessionId:Ljava/util/UUID;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private final storeId:Ljava/lang/String;

.field private final transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

.field private final userAgent:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->Companion:Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/google/android/exoplayer2/upstream/TransferListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V
    .locals 1

    .line 1
    const-string v0, "userAgent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "playerContext"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "drmManager"

    .line 12
    .line 13
    invoke-static {p13, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->userAgent:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 24
    .line 25
    iput-object p4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->cacheKey:Ljava/lang/String;

    .line 26
    .line 27
    iput-object p5, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->storeId:Ljava/lang/String;

    .line 28
    .line 29
    iput-object p6, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->adamId:Ljava/lang/String;

    .line 30
    .line 31
    iput-object p7, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->keyServerUri:Landroid/net/Uri;

    .line 32
    .line 33
    iput-object p8, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->keyCertUri:Landroid/net/Uri;

    .line 34
    .line 35
    iput-object p9, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->keyServerProtocolType:Ljava/lang/String;

    .line 36
    .line 37
    iput-object p10, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->assetDownloadedName:Ljava/lang/String;

    .line 38
    .line 39
    iput-object p11, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->downloadedUri:Ljava/lang/String;

    .line 40
    .line 41
    iput-boolean p12, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->cacheToFile:Z

    .line 42
    .line 43
    iput-object p13, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 44
    .line 45
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-string p2, "randomUUID(...)"

    .line 50
    .line 51
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->playbackSessionId:Ljava/util/UUID;

    .line 55
    .line 56
    new-instance p1, Ljava/net/CookieManager;

    .line 57
    .line 58
    const/4 p2, 0x0

    .line 59
    sget-object p3, Ljava/net/CookiePolicy;->ACCEPT_ORIGINAL_SERVER:Ljava/net/CookiePolicy;

    .line 60
    .line 61
    invoke-direct {p1, p2, p3}, Ljava/net/CookieManager;-><init>(Ljava/net/CookieStore;Ljava/net/CookiePolicy;)V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->cookieManager:Ljava/net/CookieManager;

    .line 65
    .line 66
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->getHlsDownloadInfo()Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->hlsDownloadInfo:Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 71
    .line 72
    return-void
.end method

.method private final getHlsDownloadInfo()Lcom/apple/android/music/playback/util/HlsDownloadInfo;
    .locals 10

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->downloadedUri:Ljava/lang/String;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 6
    .line 7
    const/16 v8, 0x3f

    .line 8
    .line 9
    const/4 v9, 0x0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    const-wide/16 v6, 0x0

    .line 16
    .line 17
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJILkotlin/jvm/internal/g;)V

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-eqz p0, :cond_3

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    if-nez p0, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    new-instance v0, Ljava/io/File;

    .line 35
    .line 36
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-nez p0, :cond_2

    .line 44
    .line 45
    new-instance v0, Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 46
    .line 47
    const/16 v8, 0x3f

    .line 48
    .line 49
    const/4 v9, 0x0

    .line 50
    const/4 v1, 0x0

    .line 51
    const/4 v2, 0x0

    .line 52
    const/4 v3, 0x0

    .line 53
    const/4 v4, 0x0

    .line 54
    const/4 v5, 0x0

    .line 55
    const-wide/16 v6, 0x0

    .line 56
    .line 57
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJILkotlin/jvm/internal/g;)V

    .line 58
    .line 59
    .line 60
    return-object v0

    .line 61
    :cond_2
    sget-object v0, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->Companion:Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;

    .line 62
    .line 63
    new-instance v1, Ljava/io/File;

    .line 64
    .line 65
    invoke-direct {v1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;->deserializing(Ljava/io/File;)Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getDownloadLocation()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getAssetFilename()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getPlaylistManifest()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    return-object p0

    .line 82
    :cond_3
    :goto_0
    new-instance v0, Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 83
    .line 84
    const/16 v8, 0x3f

    .line 85
    .line 86
    const/4 v9, 0x0

    .line 87
    const/4 v1, 0x0

    .line 88
    const/4 v2, 0x0

    .line 89
    const/4 v3, 0x0

    .line 90
    const/4 v4, 0x0

    .line 91
    const/4 v5, 0x0

    .line 92
    const-wide/16 v6, 0x0

    .line 93
    .line 94
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJILkotlin/jvm/internal/g;)V

    .line 95
    .line 96
    .line 97
    return-object v0
.end method


# virtual methods
.method public createDataSource(I)Lcom/google/android/exoplayer2/upstream/DataSource;
    .locals 11

    .line 1
    const/16 v0, 0x2711

    .line 2
    .line 3
    if-ne p1, v0, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->keyServerUri:Landroid/net/Uri;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->keyCertUri:Landroid/net/Uri;

    .line 8
    .line 9
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->hlsDownloadInfo:Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->isValid()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    new-instance p1, Ljava/io/File;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->hlsDownloadInfo:Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getDownloadLocation()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-direct {p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance v1, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;

    .line 35
    .line 36
    iget-object v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 37
    .line 38
    iget-object v3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->storeId:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->adamId:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v5, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->keyServerUri:Landroid/net/Uri;

    .line 43
    .line 44
    iget-object v6, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->keyCertUri:Landroid/net/Uri;

    .line 45
    .line 46
    iget-object v7, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->keyServerProtocolType:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    iget-object v9, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 53
    .line 54
    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V

    .line 55
    .line 56
    .line 57
    return-object v1

    .line 58
    :cond_0
    new-instance v2, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;

    .line 59
    .line 60
    iget-object v3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 61
    .line 62
    iget-object v4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->storeId:Ljava/lang/String;

    .line 63
    .line 64
    iget-object v5, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->adamId:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v6, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->keyServerUri:Landroid/net/Uri;

    .line 67
    .line 68
    iget-object v7, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->keyCertUri:Landroid/net/Uri;

    .line 69
    .line 70
    iget-object v8, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->keyServerProtocolType:Ljava/lang/String;

    .line 71
    .line 72
    const/4 v9, 0x0

    .line 73
    iget-object v10, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 74
    .line 75
    invoke-direct/range {v2 .. v10}, Lcom/apple/android/music/playback/player/datasource/PlayerFootHillPDataSource;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V

    .line 76
    .line 77
    .line 78
    return-object v2

    .line 79
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->playbackSessionId:Ljava/util/UUID;

    .line 80
    .line 81
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->hlsDownloadInfo:Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 82
    .line 83
    invoke-virtual {v1}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->isValid()Z

    .line 84
    .line 85
    .line 86
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->hlsDownloadInfo:Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 90
    .line 91
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->isValid()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    const/4 v1, 0x4

    .line 96
    if-eqz v0, :cond_3

    .line 97
    .line 98
    if-ne p1, v1, :cond_2

    .line 99
    .line 100
    new-instance v0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;

    .line 101
    .line 102
    iget-object v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->downloadedUri:Ljava/lang/String;

    .line 103
    .line 104
    iget-object v3, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->hlsDownloadInfo:Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 105
    .line 106
    invoke-virtual {v3}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getPlaylistManifestFile()Ljava/io/File;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-static {v3}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-virtual {v3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    invoke-direct {v0, v2, v3}, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_2
    new-instance v0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;

    .line 123
    .line 124
    iget-object v2, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->hlsDownloadInfo:Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 125
    .line 126
    invoke-virtual {v2}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getAssetFile()Ljava/io/File;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-static {v2}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    const/4 v3, 0x0

    .line 139
    invoke-direct {v0, v3, v2}, Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    :goto_0
    move v3, p1

    .line 143
    goto :goto_1

    .line 144
    :cond_3
    new-instance v2, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;

    .line 145
    .line 146
    iget-object v4, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->userAgent:Ljava/lang/String;

    .line 147
    .line 148
    iget-object v5, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 149
    .line 150
    iget-object v6, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->cookieManager:Ljava/net/CookieManager;

    .line 151
    .line 152
    iget-object v7, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->playbackSessionId:Ljava/util/UUID;

    .line 153
    .line 154
    iget-object v8, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->transferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 155
    .line 156
    move v3, p1

    .line 157
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/playback/player/datasource/PlayerHttpDataSource;-><init>(ILjava/lang/String;Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/net/CookieManager;Ljava/util/UUID;Lcom/google/android/exoplayer2/upstream/TransferListener;)V

    .line 158
    .line 159
    .line 160
    move-object v0, v2

    .line 161
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 162
    .line 163
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isAssetCacheEnabled()Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-eqz p1, :cond_5

    .line 168
    .line 169
    iget-boolean p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->cacheToFile:Z

    .line 170
    .line 171
    if-eqz p1, :cond_5

    .line 172
    .line 173
    iget-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->hlsDownloadInfo:Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 174
    .line 175
    invoke-virtual {p1}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->isValid()Z

    .line 176
    .line 177
    .line 178
    move-result p1

    .line 179
    if-nez p1, :cond_5

    .line 180
    .line 181
    iget-object p1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->cacheKey:Ljava/lang/String;

    .line 182
    .line 183
    if-eqz p1, :cond_5

    .line 184
    .line 185
    if-ne v3, v1, :cond_4

    .line 186
    .line 187
    new-instance p1, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;

    .line 188
    .line 189
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->cacheKey:Ljava/lang/String;

    .line 190
    .line 191
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 192
    .line 193
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canWriteToPlaybackCache()Z

    .line 194
    .line 195
    .line 196
    move-result p0

    .line 197
    invoke-direct {p1, v1, v0, p0}, Lcom/apple/android/music/playback/player/datasource/PlayerHlsManifestDownloadDataSource;-><init>(Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/DataSource;Z)V

    .line 198
    .line 199
    .line 200
    return-object p1

    .line 201
    :cond_4
    new-instance v1, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;

    .line 202
    .line 203
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 204
    .line 205
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canWriteToPlaybackCache()Z

    .line 206
    .line 207
    .line 208
    move-result p0

    .line 209
    invoke-direct {v1, p1, v0, p0}, Lcom/apple/android/music/playback/player/datasource/PlayerHlsAssetDownloadDataSource;-><init>(Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/DataSource;Z)V

    .line 210
    .line 211
    .line 212
    return-object v1

    .line 213
    :cond_5
    return-object v0
.end method

.method public getDedicateDownloadedPlaylist()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->assetDownloadedName:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->hlsDownloadInfo:Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->isValid()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;->hlsDownloadInfo:Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getPlaylistManifest()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method
