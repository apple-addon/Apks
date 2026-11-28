.class public final Lz3/s$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz3/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Lz3/s;

.field public final b:Lz3/F$c;


# direct methods
.method public constructor <init>(Lz3/s;Lz3/F$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz3/s$a;->a:Lz3/s;

    .line 5
    .line 6
    iput-object p2, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAudioAttributesChanged(Lz3/f;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onAudioAttributesChanged(Lz3/f;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onAudioSessionIdChanged(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onAudioSessionIdChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onAvailableCommandsChanged(Lz3/F$a;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onAvailableCommandsChanged(Lz3/F$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onCues(LB3/c;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    invoke-interface {p0, p1}, Lz3/F$c;->onCues(LB3/c;)V

    return-void
.end method

.method public final onCues(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LB3/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    invoke-interface {p0, p1}, Lz3/F$c;->onCues(Ljava/util/List;)V

    return-void
.end method

.method public final onDeviceInfoChanged(Lz3/o;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onDeviceInfoChanged(Lz3/o;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onDeviceVolumeChanged(IZ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lz3/F$c;->onDeviceVolumeChanged(IZ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onEvents(Lz3/F;Lz3/F$b;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, Lz3/s$a;->a:Lz3/s;

    .line 4
    .line 5
    invoke-interface {p1, p0, p2}, Lz3/F$c;->onEvents(Lz3/F;Lz3/F$b;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onIsLoadingChanged(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onIsLoadingChanged(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onIsPlayingChanged(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onIsPlayingChanged(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onLoadingChanged(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onIsLoadingChanged(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onMaxSeekToPreviousPositionChanged(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lz3/F$c;->onMaxSeekToPreviousPositionChanged(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onMediaItemTransition(Lz3/w;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lz3/F$c;->onMediaItemTransition(Lz3/w;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onMediaMetadataChanged(Lz3/y;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onMediaMetadataChanged(Lz3/y;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onMetadata(Lz3/z;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onMetadata(Lz3/z;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPlayWhenReadyChanged(ZI)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lz3/F$c;->onPlayWhenReadyChanged(ZI)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPlaybackParametersChanged(Lz3/E;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onPlaybackParametersChanged(Lz3/E;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPlaybackStateChanged(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onPlaybackStateChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPlaybackSuppressionReasonChanged(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onPlaybackSuppressionReasonChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPlayerError(Lz3/D;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onPlayerError(Lz3/D;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPlayerErrorChanged(Lz3/D;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onPlayerErrorChanged(Lz3/D;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPlayerStateChanged(ZI)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lz3/F$c;->onPlayerStateChanged(ZI)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPlaylistMetadataChanged(Lz3/y;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onPlaylistMetadataChanged(Lz3/y;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPositionDiscontinuity(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    invoke-interface {p0, p1}, Lz3/F$c;->onPositionDiscontinuity(I)V

    return-void
.end method

.method public final onPositionDiscontinuity(Lz3/F$d;Lz3/F$d;I)V
    .locals 0

    .line 2
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    invoke-interface {p0, p1, p2, p3}, Lz3/F$c;->onPositionDiscontinuity(Lz3/F$d;Lz3/F$d;I)V

    return-void
.end method

.method public final onRenderedFirstFrame()V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0}, Lz3/F$c;->onRenderedFirstFrame()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onRepeatModeChanged(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onRepeatModeChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onSeekBackIncrementChanged(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lz3/F$c;->onSeekBackIncrementChanged(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onSeekForwardIncrementChanged(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lz3/F$c;->onSeekForwardIncrementChanged(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onShuffleModeEnabledChanged(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onShuffleModeEnabledChanged(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onSkipSilenceEnabledChanged(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onSkipSilenceEnabledChanged(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onSurfaceSizeChanged(II)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lz3/F$c;->onSurfaceSizeChanged(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onTimelineChanged(Lz3/M;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lz3/F$c;->onTimelineChanged(Lz3/M;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onTrackSelectionParametersChanged(Lz3/P;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onTrackSelectionParametersChanged(Lz3/P;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onTracksChanged(Lz3/Q;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onTracksChanged(Lz3/Q;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onVideoSizeChanged(Lz3/W;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onVideoSizeChanged(Lz3/W;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onVolumeChanged(F)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/s$a;->b:Lz3/F$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz3/F$c;->onVolumeChanged(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
