.class public final Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 \u00082\u00020\u0001:\u0001\u0008B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;",
        "",
        "playerContext",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "<init>",
        "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V",
        "getPlayerContext",
        "()Lcom/apple/android/music/playback/player/MediaPlayerContext;",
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
.field public static final Companion:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;

.field private static playbackStoreConfigurationProxy:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;


# instance fields
.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;->Companion:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    return-void
.end method

.method public static final synthetic access$getPlaybackStoreConfigurationProxy$cp()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;->playbackStoreConfigurationProxy:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$setPlaybackStoreConfigurationProxy$cp(Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;->playbackStoreConfigurationProxy:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final getPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    return-object p0
.end method
