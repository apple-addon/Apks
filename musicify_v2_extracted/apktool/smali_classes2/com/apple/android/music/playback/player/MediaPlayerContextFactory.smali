.class public final Lcom/apple/android/music/playback/player/MediaPlayerContextFactory;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static createPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/AppMediaPlayerContext;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/AppMediaPlayerContext;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
