.class public final Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;,
        Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;,
        Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 \u00172\u00020\u0001:\u0003\u0018\u0019\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\nR\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;",
        "",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "playerContext",
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;",
        "updateListener",
        "<init>",
        "(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;)V",
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;",
        "listener",
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;",
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;",
        "cacheControl",
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;",
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCache;",
        "mediaAssetCache",
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCache;",
        "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;",
        "mediaHlsAssetCache",
        "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;",
        "LNj/r0;",
        "scanJob",
        "LNj/r0;",
        "Companion",
        "Listener",
        "UpdatedListener",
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
.field public static final Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

.field public static final FILE_INFO_EXTENSION:Ljava/lang/String; = ".nfo"

.field public static final FILE_MP4_EXTENSION:Ljava/lang/String; = ".mp4"

.field public static final FULLY_DOWNLOADED:J = -0x1L

.field private static final TAG:Ljava/lang/String; = "MediaAssetCacheManager"

.field private static volatile instance:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;


# instance fields
.field private final cacheControl:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;

.field private final listener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

.field private final mediaAssetCache:Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

.field private final mediaHlsAssetCache:Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

.field private scanJob:LNj/r0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;)V
    .locals 3

    .line 1
    const-string v0, "playerContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "updateListener"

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
    new-instance v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;

    .line 15
    .line 16
    invoke-direct {v0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->cacheControl:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;

    .line 20
    .line 21
    new-instance v1, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    .line 22
    .line 23
    invoke-direct {v1, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->mediaAssetCache:Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    .line 27
    .line 28
    new-instance v2, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

    .line 29
    .line 30
    invoke-direct {v2, p1}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    .line 31
    .line 32
    .line 33
    iput-object v2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->mediaHlsAssetCache:Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

    .line 34
    .line 35
    new-instance p1, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;

    .line 36
    .line 37
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;-><init>(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

    .line 41
    .line 42
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->setListener(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2, p1}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;->setListener(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->setListener(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;)V

    .line 49
    .line 50
    .line 51
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 52
    .line 53
    sget-object p1, LXj/b;->b:LXj/b;

    .line 54
    .line 55
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    new-instance v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$2;

    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$2;-><init>(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;Lkotlin/coroutines/Continuation;)V

    .line 63
    .line 64
    .line 65
    const/4 v2, 0x3

    .line 66
    invoke-static {p1, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->scanJob:LNj/r0;

    .line 71
    .line 72
    new-instance p0, LVb/B;

    .line 73
    .line 74
    const/4 v0, 0x7

    .line 75
    invoke-direct {p0, p2, v0}, LVb/B;-><init>(Ljava/lang/Object;I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, p0}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method private static final _init_$lambda$0(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;->onMediaAssetCacheScanCompleted(Ljava/lang/Throwable;)V

    .line 5
    .line 6
    .line 7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    .line 9
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->_init_$lambda$0(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getCacheControl$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->cacheControl:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->instance:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getMediaAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCache;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->mediaAssetCache:Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMediaHlsAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->mediaHlsAssetCache:Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getScanJob$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->scanJob:LNj/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$setInstance$cp(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->instance:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setScanJob$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;LNj/r0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->scanJob:LNj/r0;

    .line 2
    .line 3
    return-void
.end method

.method public static final getAssetFile(Ljava/lang/String;)Ljava/io/File;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->getAssetFile(Ljava/lang/String;)Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final getAssetInfo(JILjava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->getAssetInfo(JILjava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final getHlsAssetInfo(J)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->getHlsAssetInfo(J)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final hasFullAsset(JI)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->hasFullAsset(JI)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static final hasFullHlsAsset(J)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->hasFullHlsAsset(J)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static final isAssetCached(J)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->isAssetCached(J)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
