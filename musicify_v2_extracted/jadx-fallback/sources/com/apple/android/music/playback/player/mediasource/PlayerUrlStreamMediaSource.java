package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerUrlStreamMediaSource implements com.google.android.exoplayer2.source.MediaSource, com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller, com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener {
    private final com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory dataSourceFactory;
    private final com.apple.android.music.playback.player.PlaybackEventControl eventControl;
    private final java.lang.String flavor;
    private final com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener listener;
    private final android.net.Uri manifestUri;
    private com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller mediaSourceCaller;
    private com.google.android.exoplayer2.source.MediaSource mediaSourceUpstream;
    protected final java.lang.String url;

    public PlayerUrlStreamMediaSource(java.lang.String r1, android.net.Uri r2, com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r3, java.lang.String r4, com.apple.android.music.playback.player.PlaybackEventControl r5, com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener r6) {
            r0 = this;
            r0.<init>()
            r0.url = r1
            r0.manifestUri = r2
            r0.dataSourceFactory = r3
            r0.flavor = r4
            r0.eventControl = r5
            r0.listener = r6
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void addEventListener(android.os.Handler r1, com.google.android.exoplayer2.source.MediaSourceEventListener r2) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r8, com.google.android.exoplayer2.upstream.Allocator r9, long r10) {
            r7 = this;
            com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaPeriod r0 = new com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaPeriod
            java.lang.String r1 = r7.url
            java.lang.String r3 = r7.flavor
            com.google.android.exoplayer2.source.MediaPeriod r4 = r7.createPeriodUpstream(r8, r9, r10)
            com.apple.android.music.playback.player.PlaybackEventControl r5 = r7.eventControl
            r6 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public com.google.android.exoplayer2.source.MediaPeriod createPeriodUpstream(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1, com.google.android.exoplayer2.upstream.Allocator r2, long r3) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource r0 = r0.mediaSourceUpstream
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.createPeriod(r1, r2, r3)
            return r0
    }

    public void createUpstreamSourceInternal(android.net.Uri r4, com.google.android.exoplayer2.upstream.TransferListener r5) {
            r3 = this;
            com.google.android.exoplayer2.extractor.DefaultExtractorsFactory r0 = new com.google.android.exoplayer2.extractor.DefaultExtractorsFactory
            r0.<init>()
            r1 = 0
            com.google.android.exoplayer2.extractor.DefaultExtractorsFactory r0 = r0.setTsExtractorMode(r1)
            com.google.android.exoplayer2.source.ProgressiveMediaSource$Factory r1 = new com.google.android.exoplayer2.source.ProgressiveMediaSource$Factory
            com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r2 = r3.dataSourceFactory
            r1.<init>(r2, r0)
            com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy r0 = new com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy
            r2 = 3
            r0.<init>(r2)
            com.google.android.exoplayer2.source.ProgressiveMediaSource$Factory r0 = r1.setLoadErrorHandlingPolicy(r0)
            r1 = 1048576(0x100000, float:1.469368E-39)
            com.google.android.exoplayer2.source.ProgressiveMediaSource$Factory r0 = r0.setContinueLoadingCheckIntervalBytes(r1)
            com.google.android.exoplayer2.source.ProgressiveMediaSource r4 = r0.createMediaSource(r4)
            r3.mediaSourceUpstream = r4
            r4.prepareSource(r3, r5)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void disable(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource r1 = r0.mediaSourceUpstream
            if (r1 == 0) goto L7
            r1.disable(r0)
        L7:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void enable(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource r1 = r0.mediaSourceUpstream
            if (r1 == 0) goto L7
            r1.enable(r0)
        L7:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws java.io.IOException {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource r0 = r0.mediaSourceUpstream
            if (r0 == 0) goto L7
            r0.maybeThrowSourceInfoRefreshError()
        L7:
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
            boolean r0 = r3 instanceof com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaPeriod
            if (r0 == 0) goto L11
            com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaPeriod r3 = (com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaPeriod) r3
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
            android.net.Uri r1 = r0.manifestUri
            r0.createUpstreamSourceInternal(r1, r2)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaPeriod r1 = (com.apple.android.music.playback.player.mediasource.PlayerUrlStreamMediaPeriod) r1
            r1.release()
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releaseSource(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSource r1 = r0.mediaSourceUpstream
            if (r1 == 0) goto L7
            r1.releaseSource(r0)
        L7:
            r1 = 0
            r0.mediaSourceUpstream = r1
            r0.mediaSourceCaller = r1
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void removeEventListener(com.google.android.exoplayer2.source.MediaSourceEventListener r1) {
            r0 = this;
            return
    }
}
