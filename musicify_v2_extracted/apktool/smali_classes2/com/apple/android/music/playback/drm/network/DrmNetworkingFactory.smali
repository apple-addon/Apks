.class public final Lcom/apple/android/music/playback/drm/network/DrmNetworkingFactory;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/android/music/playback/drm/network/DrmNetworkingFactory;",
        "",
        "<init>",
        "()V",
        "create",
        "Lcom/apple/android/music/playback/drm/network/DrmNetworking;",
        "playerContext",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "leaseManager",
        "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;",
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
.field public static final INSTANCE:Lcom/apple/android/music/playback/drm/network/DrmNetworkingFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/drm/network/DrmNetworkingFactory;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/drm/network/DrmNetworkingFactory;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/drm/network/DrmNetworkingFactory;->INSTANCE:Lcom/apple/android/music/playback/drm/network/DrmNetworkingFactory;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final create(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;)Lcom/apple/android/music/playback/drm/network/DrmNetworking;
    .locals 0

    .line 1
    const-string p0, "playerContext"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "leaseManager"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method
