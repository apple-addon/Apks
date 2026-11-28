.class public abstract Lcom/apple/android/music/playback/player/BaseMediaPlayerListener;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/MediaPlayer$Listener;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onAvailableTracksChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/MediaPlayer;",
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public onBufferingStateChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public onItemEnded(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V
    .locals 0

    .line 1
    return-void
.end method

.method public onMetadataUpdated(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackIndexChanged(Lcom/apple/android/music/playback/player/MediaPlayer;II)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackMetadataChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/MediaPlayer;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/metadata/MetadataItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public onPlaybackQueueChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/MediaPlayer;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackStateChanged(Lcom/apple/android/music/playback/player/MediaPlayer;II)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackStateUpdated(Lcom/apple/android/music/playback/player/MediaPlayer;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlayerError(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/MediaPlayerException;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onSeekBegin(Lcom/apple/android/music/playback/player/MediaPlayer;JJ)V
    .locals 0

    .line 1
    return-void
.end method

.method public onSeekEnd(Lcom/apple/android/music/playback/player/MediaPlayer;JJ)V
    .locals 0

    .line 1
    return-void
.end method

.method public onVideoSizeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IIF)V
    .locals 0

    .line 1
    return-void
.end method
