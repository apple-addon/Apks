.class public final synthetic Lcom/apple/android/music/playback/player/mediasource/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/b;->a:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/playback/player/mediasource/b;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onSourceInfoRefreshed(Lcom/google/android/exoplayer2/source/MediaSource;Lcom/google/android/exoplayer2/Timeline;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/b;->a:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 2
    .line 3
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/mediasource/b;->b:Z

    .line 4
    .line 5
    invoke-static {v0, p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->a(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;ZLcom/google/android/exoplayer2/source/MediaSource;Lcom/google/android/exoplayer2/Timeline;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
