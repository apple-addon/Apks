.class public final synthetic Lcom/apple/android/music/playback/player/mediasource/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider$Callback;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/c;->a:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onStartPositionProvided(Lcom/apple/android/music/playback/model/PlayerMediaItem;J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/c;->a:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;

    .line 2
    .line 3
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->a(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;Lcom/apple/android/music/playback/model/PlayerMediaItem;J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
