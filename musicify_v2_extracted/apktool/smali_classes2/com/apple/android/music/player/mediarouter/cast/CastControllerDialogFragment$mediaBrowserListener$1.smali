.class public final Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$mediaBrowserListener$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "com/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$mediaBrowserListener$1",
        "Lz3/F$c;",
        "",
        "playWhenReady",
        "",
        "reason",
        "",
        "onPlayWhenReadyChanged",
        "(ZI)V",
        "Lz3/y;",
        "mediaMetadata",
        "onMediaMetadataChanged",
        "(Lz3/y;)V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$mediaBrowserListener$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic onAudioAttributesChanged(Lz3/f;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onAudioSessionIdChanged(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onAvailableCommandsChanged(Lz3/F$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onCues(LB3/c;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onCues(Ljava/util/List;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    return-void
.end method

.method public bridge synthetic onDeviceInfoChanged(Lz3/o;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onDeviceVolumeChanged(IZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onEvents(Lz3/F;Lz3/F$b;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onIsLoadingChanged(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onIsPlayingChanged(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onLoadingChanged(Z)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public bridge synthetic onMaxSeekToPreviousPositionChanged(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onMediaItemTransition(Lz3/w;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onMediaMetadataChanged(Lz3/y;)V
    .locals 1

    .line 1
    const-string v0, "mediaMetadata"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$mediaBrowserListener$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->getMediaBrowser()LJ4/x;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$mediaBrowserListener$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 15
    .line 16
    invoke-static {v0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$updateMediaInfo(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;LJ4/x;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$mediaBrowserListener$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 20
    .line 21
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$updateSkipForwardButton(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public bridge synthetic onMetadata(Lz3/z;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlayWhenReadyChanged(ZI)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$mediaBrowserListener$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$updatePlayPauseButton(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onPlaybackParametersChanged(Lz3/E;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onPlaybackStateChanged(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onPlaybackSuppressionReasonChanged(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onPlayerError(Lz3/D;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onPlayerErrorChanged(Lz3/D;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onPlayerStateChanged(ZI)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public bridge synthetic onPlaylistMetadataChanged(Lz3/y;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onPositionDiscontinuity(I)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public bridge synthetic onPositionDiscontinuity(Lz3/F$d;Lz3/F$d;I)V
    .locals 0

    .line 2
    return-void
.end method

.method public bridge synthetic onRenderedFirstFrame()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onRepeatModeChanged(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onSeekBackIncrementChanged(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onSeekForwardIncrementChanged(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onShuffleModeEnabledChanged(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onSkipSilenceEnabledChanged(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onSurfaceSizeChanged(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onTimelineChanged(Lz3/M;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onTrackSelectionParametersChanged(Lz3/P;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onTracksChanged(Lz3/Q;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onVideoSizeChanged(Lz3/W;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onVolumeChanged(F)V
    .locals 0

    .line 1
    return-void
.end method
