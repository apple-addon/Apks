package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Y implements com.apple.android.music.playback.controller.MediaPlayerController.Listener {
    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onAvailableTracksChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onBufferingStateChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, boolean r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onCurrentItemChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.model.PlayerQueueItem r2, com.apple.android.music.playback.model.PlayerQueueItem r3) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onItemEnded(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.model.PlayerQueueItem r2, long r3) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onMetadataUpdated(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.model.PlayerQueueItem r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformanceDownloadCompleteEvent(java.lang.Object r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformancePlayBackStartEvent(java.lang.Object r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformancePlaybackErrorEvent(java.lang.Object r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformancePlaybackSessionEvent(java.lang.Object r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackCrossFadeModeChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackError(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.model.MediaPlayerException r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackModeChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.queue.PlaybackModeContainer r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackQueueChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackQueueItemsAdded(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackRepeatModeChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackShuffleModeChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackStateChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2, int r3) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackStateUpdated(com.apple.android.music.playback.controller.MediaPlayerController r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlayerStateRestored(com.apple.android.music.playback.controller.MediaPlayerController r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onReadyToAddContinuousProvider(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onVideoSizeChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2, int r3, float r4) {
            r0 = this;
            return
    }
}
