package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PlayerHlsMediaPeriod implements com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.MediaPeriod.Callback {
    private static final java.lang.String TAG = "PlayerHlsMediaPeriod";
    private static final com.google.android.exoplayer2.source.MediaSource.MediaPeriodId assetPeriodId = null;
    private final java.lang.String assetId;
    private final com.apple.android.music.playback.player.PlaybackEventControl eventControl;
    private final java.lang.String flavor;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final com.google.android.exoplayer2.source.MediaSource.MediaPeriodId f45752id;
    private final com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener listener;
    private com.google.android.exoplayer2.source.MediaPeriod.Callback mediaPeriodCallback;
    private final com.google.android.exoplayer2.source.MediaPeriod mediaPeriodUpstream;
    private final java.lang.String url;

    static {
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r1)
            com.apple.android.music.playback.player.mediasource.PlayerHlsMediaPeriod.assetPeriodId = r0
            return
    }

    public PlayerHlsMediaPeriod(java.lang.String r1, java.lang.String r2, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r3, java.lang.String r4, com.google.android.exoplayer2.source.MediaPeriod r5, com.apple.android.music.playback.player.PlaybackEventControl r6, com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener r7) {
            r0 = this;
            r0.<init>()
            r0.assetId = r1
            r0.url = r2
            r0.mediaPeriodUpstream = r5
            r0.f45752id = r3
            r0.flavor = r4
            r0.eventControl = r6
            r0.listener = r7
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = com.apple.android.music.playback.player.mediasource.PlayerHlsMediaPeriod.assetPeriodId
            java.lang.Object r0 = r0.periodUid
            java.lang.Integer r0 = (java.lang.Integer) r0
            r0.intValue()
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriodUpstream
            boolean r0 = r0.continueLoading(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long r1, boolean r3) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriodUpstream
            r0.discardBuffer(r1, r3)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long r1, com.google.android.exoplayer2.SeekParameters r3) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriodUpstream
            long r0 = r0.getAdjustedSeekPositionUs(r1, r3)
            return r0
    }

    public android.os.Bundle getAssetInfo() {
            r4 = this;
            java.lang.String r0 = "source"
            java.lang.String r1 = "hls-streaming"
            android.os.Bundle r0 = F9.g.d(r0, r1)
            java.lang.String r1 = r4.url
            java.lang.String r2 = ""
            if (r1 == 0) goto Lf
            goto L10
        Lf:
            r1 = r2
        L10:
            java.lang.String r3 = "url"
            r0.putString(r3, r1)
            java.lang.String r4 = r4.assetId
            if (r4 == 0) goto L1a
            r2 = r4
        L1a:
            java.lang.String r4 = "id"
            r0.putString(r4, r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
            r2 = this;
            com.google.android.exoplayer2.source.MediaPeriod r2 = r2.mediaPeriodUpstream
            long r0 = r2.getBufferedPositionUs()
            return r0
    }

    public long getId() {
            r2 = this;
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r2.f45752id
            long r0 = com.apple.android.music.playback.player.mediasource.MediaPeriodUtil.getPeriodUid(r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
            r2 = this;
            com.google.android.exoplayer2.source.MediaPeriod r2 = r2.mediaPeriodUpstream
            long r0 = r2.getNextLoadPositionUs()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public com.google.android.exoplayer2.source.TrackGroupArray getTrackGroups() {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriodUpstream
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.getTrackGroups()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriodUpstream
            boolean r0 = r0.isLoading()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public boolean isReadingFromNetwork() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws java.io.IOException {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriodUpstream
            r0.maybeThrowPrepareError()
            return
    }

    public void onContinueLoadingRequested(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod$Callback r1 = r0.mediaPeriodCallback
            if (r1 == 0) goto L7
            r1.onContinueLoadingRequested(r0)
        L7:
            return
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
    public /* bridge */ /* synthetic */ void onContinueLoadingRequested(com.google.android.exoplayer2.source.SequenceableLoader r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r1 = (com.google.android.exoplayer2.source.MediaPeriod) r1
            r0.onContinueLoadingRequested(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
    public void onPrepared(com.google.android.exoplayer2.source.MediaPeriod r3) {
            r2 = this;
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r2.f45752id
            long r0 = com.apple.android.music.playback.player.mediasource.MediaPeriodUtil.getPeriodUid(r3)
            com.apple.android.music.playback.player.PlaybackEventControl r3 = r2.eventControl
            r3.onAssetRequestCompleted(r0)
            com.apple.android.music.playback.player.PlaybackEventControl r3 = r2.eventControl
            r3.onPrepareComplete(r0)
            com.google.android.exoplayer2.source.MediaPeriod$Callback r3 = r2.mediaPeriodCallback
            if (r3 == 0) goto L17
            r3.onPrepared(r2)
        L17:
            com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener r3 = r2.listener
            if (r3 == 0) goto L1e
            r3.onPeriodPrepared(r2)
        L1e:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void prepare(com.google.android.exoplayer2.source.MediaPeriod.Callback r7, long r8) {
            r6 = this;
            r6.mediaPeriodCallback = r7
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r7 = r6.f45752id     // Catch: java.lang.Exception -> L16
            java.lang.Object r7 = r7.periodUid     // Catch: java.lang.Exception -> L16
            java.lang.Long r7 = (java.lang.Long) r7     // Catch: java.lang.Exception -> L16
            long r1 = r7.longValue()     // Catch: java.lang.Exception -> L16
            com.apple.android.music.playback.player.PlaybackEventControl r0 = r6.eventControl     // Catch: java.lang.Exception -> L16
            java.lang.String r7 = r6.flavor     // Catch: java.lang.Exception -> L16
            if (r7 != 0) goto L14
            java.lang.String r7 = "Unknown"
        L14:
            r4 = r7
            goto L19
        L16:
            r0 = move-exception
            r7 = r0
            goto L24
        L19:
            r5 = 0
            r3 = 0
            r0.onAssetProperties(r1, r3, r4, r5)     // Catch: java.lang.Exception -> L16
            com.apple.android.music.playback.player.PlaybackEventControl r7 = r6.eventControl     // Catch: java.lang.Exception -> L16
            r7.onAssetRequested(r1)     // Catch: java.lang.Exception -> L16
            goto L27
        L24:
            r7.toString()
        L27:
            com.google.android.exoplayer2.source.MediaPeriod r7 = r6.mediaPeriodUpstream
            r7.prepare(r6, r8)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
            r2 = this;
            com.google.android.exoplayer2.source.MediaPeriod r2 = r2.mediaPeriodUpstream
            long r0 = r2.readDiscontinuity()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriodUpstream
            r0.reevaluateBuffer(r1)
            return
    }

    public void release() {
            r1 = this;
            r0 = 0
            r1.mediaPeriodCallback = r0
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriodUpstream
            long r0 = r0.seekToUs(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long selectTracks(com.google.android.exoplayer2.trackselection.TrackSelection[] r1, boolean[] r2, com.google.android.exoplayer2.source.SampleStream[] r3, boolean[] r4, long r5) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriodUpstream
            long r0 = r0.selectTracks(r1, r2, r3, r4, r5)
            return r0
    }
}
