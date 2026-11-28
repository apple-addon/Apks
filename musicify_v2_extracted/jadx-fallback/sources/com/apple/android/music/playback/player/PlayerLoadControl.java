package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PlayerLoadControl implements com.google.android.exoplayer2.LoadControl {
    private static final int AHEAD_HLS_PERIOD_MAX = 2;
    private static final int AHEAD_HLS_PERIOD_UNKNOWN = -1;
    private static final int HLS_PERIOD_BUFFER_MAX_MS = 300000;
    private static final int PLAYER_BUFFER_REBUFFER_MS = 10000;
    private static final int PLAYER_BUFFER_START_MS = 5000;
    private static final int PLAYER_MAX_BUFFER_MS = 50000;
    private static final int PLAYER_MIN_BUFFER_MS = 50000;
    private int bufferAheadPeriods;
    private final com.google.android.exoplayer2.LoadControl delegateLoadControl;
    private final com.apple.android.music.playback.player.MediaPlayer mediaPlayer;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;

    public PlayerLoadControl(com.apple.android.music.playback.player.MediaPlayer r3, com.apple.android.music.playback.player.MediaPlayerContext r4) {
            r2 = this;
            r2.<init>()
            r2.mediaPlayer = r3
            r2.playerContext = r4
            com.google.android.exoplayer2.DefaultLoadControl$Builder r3 = new com.google.android.exoplayer2.DefaultLoadControl$Builder
            r3.<init>()
            com.google.android.exoplayer2.upstream.DefaultAllocator r4 = new com.google.android.exoplayer2.upstream.DefaultAllocator
            r0 = 1
            r1 = 65536(0x10000, float:9.1835E-41)
            r4.<init>(r0, r1)
            com.google.android.exoplayer2.DefaultLoadControl$Builder r3 = r3.setAllocator(r4)
            r4 = 5000(0x1388, float:7.006E-42)
            r0 = 10000(0x2710, float:1.4013E-41)
            r1 = 50000(0xc350, float:7.0065E-41)
            com.google.android.exoplayer2.DefaultLoadControl$Builder r3 = r3.setBufferDurationsMs(r1, r1, r4, r0)
            com.google.android.exoplayer2.DefaultLoadControl r3 = r3.createDefaultLoadControl()
            r2.delegateLoadControl = r3
            r3 = -1
            r2.bufferAheadPeriods = r3
            return
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public com.google.android.exoplayer2.upstream.Allocator getAllocator() {
            r0 = this;
            com.google.android.exoplayer2.LoadControl r0 = r0.delegateLoadControl
            com.google.android.exoplayer2.upstream.Allocator r0 = r0.getAllocator()
            return r0
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public long getBackBufferDurationUs() {
            r2 = this;
            com.google.android.exoplayer2.LoadControl r2 = r2.delegateLoadControl
            long r0 = r2.getBackBufferDurationUs()
            return r0
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onPrepared() {
            r1 = this;
            r0 = -1
            r1.bufferAheadPeriods = r0
            com.google.android.exoplayer2.LoadControl r1 = r1.delegateLoadControl
            r1.onPrepared()
            return
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onReleased() {
            r1 = this;
            r0 = -1
            r1.bufferAheadPeriods = r0
            com.google.android.exoplayer2.LoadControl r1 = r1.delegateLoadControl
            r1.onReleased()
            return
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onStopped() {
            r1 = this;
            r0 = -1
            r1.bufferAheadPeriods = r0
            com.google.android.exoplayer2.LoadControl r1 = r1.delegateLoadControl
            r1.onStopped()
            return
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onTracksSelected(com.google.android.exoplayer2.Renderer[] r1, com.google.android.exoplayer2.source.TrackGroupArray r2, com.google.android.exoplayer2.trackselection.TrackSelectionArray r3) {
            r0 = this;
            com.google.android.exoplayer2.LoadControl r0 = r0.delegateLoadControl
            r0.onTracksSelected(r1, r2, r3)
            return
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public boolean retainBackBufferFromKeyframe() {
            r0 = this;
            com.google.android.exoplayer2.LoadControl r0 = r0.delegateLoadControl
            boolean r0 = r0.retainBackBufferFromKeyframe()
            return r0
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void setBufferAheadPeriods(int r1) {
            r0 = this;
            r0.bufferAheadPeriods = r1
            return
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public boolean shouldContinueLoading(long r3, float r5) {
            r2 = this;
            int r0 = r2.bufferAheadPeriods
            r1 = -1
            if (r0 == r1) goto L11
            r1 = 2
            if (r0 > r1) goto L11
            r0 = 300000000(0x11e1a300, double:1.482196938E-315)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L11
            r2 = 1
            return r2
        L11:
            com.google.android.exoplayer2.LoadControl r2 = r2.delegateLoadControl
            boolean r2 = r2.shouldContinueLoading(r3, r5)
            return r2
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public boolean shouldPrepareNextPeriodForCaching(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r5, com.google.android.exoplayer2.source.MediaPeriod r6) {
            r4 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r4.playerContext
            boolean r0 = r0.isAssetCacheEnabled()
            r1 = 0
            if (r0 == 0) goto L6b
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r4.playerContext
            boolean r0 = r0.canMakeNetworkRequestWithCurrentConditions()
            if (r0 != 0) goto L12
            goto L6b
        L12:
            java.lang.Object r5 = r5.periodUid     // Catch: java.lang.Exception -> L6b
            java.lang.Long r5 = (java.lang.Long) r5     // Catch: java.lang.Exception -> L6b
            long r2 = r5.longValue()     // Catch: java.lang.Exception -> L6b
            com.apple.android.music.playback.player.MediaPlayer r5 = r4.mediaPlayer
            int r5 = r5.getQueueItemIndex(r2)
            r0 = -1
            if (r5 != r0) goto L24
            return r1
        L24:
            int r0 = r5 + (-1)
            if (r0 >= 0) goto L29
            return r1
        L29:
            com.apple.android.music.playback.player.MediaPlayer r2 = r4.mediaPlayer
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r2.getQueueItemAtIndex(r0)
            com.apple.android.music.playback.player.MediaPlayer r4 = r4.mediaPlayer
            com.apple.android.music.playback.model.PlayerQueueItem r4 = r4.getQueueItemAtIndex(r5)
            if (r0 == 0) goto L6b
            if (r4 != 0) goto L3a
            goto L6b
        L3a:
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r0.getItem()
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r4.getItem()
            boolean r5 = r5.isCacheable()
            if (r5 == 0) goto L6b
            boolean r5 = r4.isCacheable()
            if (r5 != 0) goto L4f
            goto L6b
        L4f:
            java.lang.String r5 = r4.getAssetUrl()
            if (r5 == 0) goto L64
            java.lang.String r4 = r4.getAssetUrl()
            android.net.Uri r4 = android.net.Uri.parse(r4)
            boolean r4 = com.apple.android.music.playback.util.PlaybackUtil.isReadableFile(r4)
            if (r4 == 0) goto L64
            return r1
        L64:
            boolean r4 = r6.isReadingFromNetwork()
            r4 = r4 ^ 1
            return r4
        L6b:
            return r1
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public boolean shouldStartPlayback(long r1, float r3, boolean r4) {
            r0 = this;
            com.google.android.exoplayer2.LoadControl r0 = r0.delegateLoadControl
            boolean r0 = r0.shouldStartPlayback(r1, r3, r4)
            return r0
    }
}
