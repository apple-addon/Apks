package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseMediaPlayerListener implements com.apple.android.music.playback.player.MediaPlayer.Listener {
    public BaseMediaPlayerListener() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onAvailableTracksChanged(com.apple.android.music.playback.player.MediaPlayer r1, java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onBufferingStateChanged(com.apple.android.music.playback.player.MediaPlayer r1, boolean r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onItemEnded(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.model.PlayerQueueItem r2, long r3) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onMetadataUpdated(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.model.PlayerQueueItem r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackIndexChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, int r3) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackMetadataChanged(com.apple.android.music.playback.player.MediaPlayer r1, java.util.List<com.apple.android.music.playback.player.metadata.MetadataItem> r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackQueueChanged(com.apple.android.music.playback.player.MediaPlayer r1, java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackQueueItemsAdded(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackRepeatModeChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackShuffleModeChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackStateChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, int r3) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackStateUpdated(com.apple.android.music.playback.player.MediaPlayer r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlayerError(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.model.MediaPlayerException r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onSeekBegin(com.apple.android.music.playback.player.MediaPlayer r1, long r2, long r4) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onSeekEnd(com.apple.android.music.playback.player.MediaPlayer r1, long r2, long r4) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onVideoSizeChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, int r3, float r4) {
            r0 = this;
            return
    }
}
