package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlayerHlsMediaSource implements com.google.android.exoplayer2.source.MediaSource, com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller, com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener {
    private static final java.lang.String TAG = "PlayerHlsMediaSource";
    private final java.lang.String assetId;
    private final com.google.android.exoplayer2.drm.appledrm.DrmManager drmManager;
    private final com.apple.android.music.playback.player.PlaybackEventControl eventControl;
    private final java.lang.String flavor;
    private com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener listener;
    private com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller mediaSourceCaller;
    private final com.google.android.exoplayer2.source.MediaSource mediaSourceUpstream;
    private final java.lang.String url;

    public PlayerHlsMediaSource(java.lang.String r17, java.lang.String r18, android.net.Uri r19, com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r20, android.net.Uri r21, android.net.Uri r22, java.lang.String r23, com.apple.android.music.playback.player.PlaybackEventControl r24, com.google.android.exoplayer2.upstream.TransferListener r25, com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener r26, com.google.android.exoplayer2.drm.appledrm.DrmManager r27) {
            r16 = this;
            r0 = r16
            r0.<init>()
            r6 = r17
            r0.assetId = r6
            r1 = r18
            r0.url = r1
            r1 = r23
            r0.flavor = r1
            r14 = r27
            r0.drmManager = r14
            com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory r15 = new com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory
            com.apple.android.music.playback.player.datasource.PlayerHlsDataSourceFactory r1 = new com.apple.android.music.playback.player.datasource.PlayerHlsDataSourceFactory
            java.lang.String r2 = r20.getUserAgent()
            com.apple.android.music.playback.player.MediaPlayerContext r3 = r20.getPlayerContext()
            r12 = 0
            r13 = 0
            r5 = 0
            r7 = 0
            java.lang.String r10 = "standard"
            r11 = 0
            r8 = r21
            r9 = r22
            r4 = r25
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r15.<init>(r1)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParserFactory r1 = new com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParserFactory
            r2 = 0
            r1.<init>(r2)
            r15.setPlaylistParserFactory(r1)
            r1 = r19
            com.google.android.exoplayer2.source.hls.HlsMediaSource r1 = r15.createMediaSource(r1)
            r0.mediaSourceUpstream = r1
            r1 = r24
            r0.eventControl = r1
            r1 = r26
            r0.listener = r1
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void addEventListener(android.os.Handler r1, com.google.android.exoplayer2.source.MediaSourceEventListener r2) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r9, com.google.android.exoplayer2.upstream.Allocator r10, long r11) {
            r8 = this;
            com.apple.android.music.playback.player.mediasource.PlayerHlsMediaPeriod r0 = new com.apple.android.music.playback.player.mediasource.PlayerHlsMediaPeriod
            java.lang.String r1 = r8.assetId
            java.lang.String r2 = r8.url
            java.lang.String r4 = r8.flavor
            com.google.android.exoplayer2.source.MediaSource r3 = r8.mediaSourceUpstream
            com.google.android.exoplayer2.source.MediaPeriod r5 = r3.createPeriod(r9, r10, r11)
            com.apple.android.music.playback.player.PlaybackEventControl r6 = r8.eventControl
            r7 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void disable(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource r1 = r0.mediaSourceUpstream
            r1.disable(r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void enable(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource r1 = r0.mediaSourceUpstream
            r1.enable(r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws java.io.IOException {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource r0 = r0.mediaSourceUpstream
            r0.maybeThrowSourceInfoRefreshError()
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener
    public void onMediaSourceUpstreamCreated(com.google.android.exoplayer2.source.MediaSource r1, com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener
    public void onPeriodPrepared(com.google.android.exoplayer2.source.MediaPeriod r3) {
            r2 = this;
            com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener r2 = r2.listener
            if (r2 == 0) goto L11
            boolean r0 = r3 instanceof com.apple.android.music.playback.player.mediasource.PlayerHlsMediaPeriod
            if (r0 == 0) goto L11
            com.apple.android.music.playback.player.mediasource.PlayerHlsMediaPeriod r3 = (com.apple.android.music.playback.player.mediasource.PlayerHlsMediaPeriod) r3
            long r0 = r3.getId()
            r2.onSourcePrepared(r0)
        L11:
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener
    public void onPrepareError(java.io.IOException r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
    public void onSourceInfoRefreshed(com.google.android.exoplayer2.source.MediaSource r1, com.google.android.exoplayer2.Timeline r2) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r1 = r0.mediaSourceCaller
            if (r1 == 0) goto L7
            r1.onSourceInfoRefreshed(r0, r2)
        L7:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void prepareSource(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r1, com.google.android.exoplayer2.upstream.TransferListener r2) {
            r0 = this;
            r0.mediaSourceCaller = r1
            com.google.android.exoplayer2.source.MediaSource r1 = r0.mediaSourceUpstream
            r1.prepareSource(r0, r2)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            com.apple.android.music.playback.player.mediasource.PlayerHlsMediaPeriod r1 = (com.apple.android.music.playback.player.mediasource.PlayerHlsMediaPeriod) r1
            r1.release()
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releaseSource(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource r1 = r0.mediaSourceUpstream
            r1.releaseSource(r0)
            r1 = 0
            r0.listener = r1
            r0.mediaSourceCaller = r1
            com.google.android.exoplayer2.drm.appledrm.DrmManager r1 = r0.drmManager
            java.lang.String r0 = r0.assetId
            r1.releaseSource(r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void removeEventListener(com.google.android.exoplayer2.source.MediaSourceEventListener r1) {
            r0 = this;
            return
    }
}
