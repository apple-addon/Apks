package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MaskingMediaPeriod implements com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.MediaPeriod.Callback {
    private final com.google.android.exoplayer2.upstream.Allocator allocator;
    private com.google.android.exoplayer2.source.MediaPeriod.Callback callback;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.MediaSource.MediaPeriodId f52543id;
    private com.google.android.exoplayer2.source.MaskingMediaPeriod.PrepareErrorListener listener;
    private com.google.android.exoplayer2.source.MediaPeriod mediaPeriod;
    public final com.google.android.exoplayer2.source.MediaSource mediaSource;
    private boolean notifiedPrepareError;
    private long preparePositionOverrideUs;
    private long preparePositionUs;

    /* JADX INFO: compiled from: MusicApp */
    public interface PrepareErrorListener {
        void onPrepareError(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1, java.io.IOException r2);
    }

    public MaskingMediaPeriod(com.google.android.exoplayer2.source.MediaSource r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.upstream.Allocator r3, long r4) {
            r0 = this;
            r0.<init>()
            r0.f52543id = r2
            r0.allocator = r3
            r0.mediaSource = r1
            r0.preparePositionUs = r4
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.preparePositionOverrideUs = r1
            return
    }

    private long getPreparePositionWithOverride(long r5) {
            r4 = this;
            long r0 = r4.preparePositionOverrideUs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Lc
            return r0
        Lc:
            return r5
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            if (r0 == 0) goto Lc
            boolean r0 = r0.continueLoading(r1)
            if (r0 == 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public void createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r5) {
            r4 = this;
            long r0 = r4.preparePositionUs
            long r0 = r4.getPreparePositionWithOverride(r0)
            com.google.android.exoplayer2.source.MediaSource r2 = r4.mediaSource
            com.google.android.exoplayer2.upstream.Allocator r3 = r4.allocator
            com.google.android.exoplayer2.source.MediaPeriod r5 = r2.createPeriod(r5, r3, r0)
            r4.mediaPeriod = r5
            com.google.android.exoplayer2.source.MediaPeriod$Callback r2 = r4.callback
            if (r2 == 0) goto L17
            r5.prepare(r4, r0)
        L17:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long r1, boolean r3) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            com.google.android.exoplayer2.source.MediaPeriod r0 = (com.google.android.exoplayer2.source.MediaPeriod) r0
            r0.discardBuffer(r1, r3)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long r1, com.google.android.exoplayer2.SeekParameters r3) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            com.google.android.exoplayer2.source.MediaPeriod r0 = (com.google.android.exoplayer2.source.MediaPeriod) r0
            long r0 = r0.getAdjustedSeekPositionUs(r1, r3)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
            r2 = this;
            com.google.android.exoplayer2.source.MediaPeriod r2 = r2.mediaPeriod
            java.lang.Object r2 = com.google.android.exoplayer2.util.Util.castNonNull(r2)
            com.google.android.exoplayer2.source.MediaPeriod r2 = (com.google.android.exoplayer2.source.MediaPeriod) r2
            long r0 = r2.getBufferedPositionUs()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
            r2 = this;
            com.google.android.exoplayer2.source.MediaPeriod r2 = r2.mediaPeriod
            java.lang.Object r2 = com.google.android.exoplayer2.util.Util.castNonNull(r2)
            com.google.android.exoplayer2.source.MediaPeriod r2 = (com.google.android.exoplayer2.source.MediaPeriod) r2
            long r0 = r2.getNextLoadPositionUs()
            return r0
    }

    public long getPreparePositionUs() {
            r2 = this;
            long r0 = r2.preparePositionUs
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public com.google.android.exoplayer2.source.TrackGroupArray getTrackGroups() {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            com.google.android.exoplayer2.source.MediaPeriod r0 = (com.google.android.exoplayer2.source.MediaPeriod) r0
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.getTrackGroups()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            if (r0 == 0) goto Lc
            boolean r0 = r0.isLoading()
            if (r0 == 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public boolean isReadingFromNetwork() {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            boolean r0 = r0.isReadingFromNetwork()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws java.io.IOException {
            r3 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r3.mediaPeriod     // Catch: java.io.IOException -> L8
            if (r0 == 0) goto La
            r0.maybeThrowPrepareError()     // Catch: java.io.IOException -> L8
            return
        L8:
            r0 = move-exception
            goto L10
        La:
            com.google.android.exoplayer2.source.MediaSource r0 = r3.mediaSource     // Catch: java.io.IOException -> L8
            r0.maybeThrowSourceInfoRefreshError()     // Catch: java.io.IOException -> L8
            return
        L10:
            com.google.android.exoplayer2.source.MaskingMediaPeriod$PrepareErrorListener r1 = r3.listener
            if (r1 == 0) goto L21
            boolean r2 = r3.notifiedPrepareError
            if (r2 != 0) goto L20
            r2 = 1
            r3.notifiedPrepareError = r2
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r3.f52543id
            r1.onPrepareError(r3, r0)
        L20:
            return
        L21:
            throw r0
    }

    public void onContinueLoadingRequested(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod$Callback r1 = r0.callback
            java.lang.Object r1 = com.google.android.exoplayer2.util.Util.castNonNull(r1)
            com.google.android.exoplayer2.source.MediaPeriod$Callback r1 = (com.google.android.exoplayer2.source.MediaPeriod.Callback) r1
            r1.onContinueLoadingRequested(r0)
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
    public void onPrepared(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod$Callback r1 = r0.callback
            java.lang.Object r1 = com.google.android.exoplayer2.util.Util.castNonNull(r1)
            com.google.android.exoplayer2.source.MediaPeriod$Callback r1 = (com.google.android.exoplayer2.source.MediaPeriod.Callback) r1
            r1.onPrepared(r0)
            return
    }

    public void overridePreparePositionUs(long r1) {
            r0 = this;
            r0.preparePositionOverrideUs = r1
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void prepare(com.google.android.exoplayer2.source.MediaPeriod.Callback r1, long r2) {
            r0 = this;
            r0.callback = r1
            com.google.android.exoplayer2.source.MediaPeriod r1 = r0.mediaPeriod
            if (r1 == 0) goto Lf
            long r2 = r0.preparePositionUs
            long r2 = r0.getPreparePositionWithOverride(r2)
            r1.prepare(r0, r2)
        Lf:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
            r2 = this;
            com.google.android.exoplayer2.source.MediaPeriod r2 = r2.mediaPeriod
            java.lang.Object r2 = com.google.android.exoplayer2.util.Util.castNonNull(r2)
            com.google.android.exoplayer2.source.MediaPeriod r2 = (com.google.android.exoplayer2.source.MediaPeriod) r2
            long r0 = r2.readDiscontinuity()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            com.google.android.exoplayer2.source.MediaPeriod r0 = (com.google.android.exoplayer2.source.MediaPeriod) r0
            r0.reevaluateBuffer(r1)
            return
    }

    public void releasePeriod() {
            r1 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r1.mediaPeriod
            if (r0 == 0) goto L9
            com.google.android.exoplayer2.source.MediaSource r1 = r1.mediaSource
            r1.releasePeriod(r0)
        L9:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            com.google.android.exoplayer2.source.MediaPeriod r0 = (com.google.android.exoplayer2.source.MediaPeriod) r0
            long r0 = r0.seekToUs(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long selectTracks(com.google.android.exoplayer2.trackselection.TrackSelection[] r7, boolean[] r8, com.google.android.exoplayer2.source.SampleStream[] r9, boolean[] r10, long r11) {
            r6 = this;
            long r0 = r6.preparePositionOverrideUs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L14
            long r4 = r6.preparePositionUs
            int r4 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r4 != 0) goto L14
            r6.preparePositionOverrideUs = r2
            r11 = r0
        L14:
            com.google.android.exoplayer2.source.MediaPeriod r6 = r6.mediaPeriod
            java.lang.Object r6 = com.google.android.exoplayer2.util.Util.castNonNull(r6)
            com.google.android.exoplayer2.source.MediaPeriod r6 = (com.google.android.exoplayer2.source.MediaPeriod) r6
            long r6 = r6.selectTracks(r7, r8, r9, r10, r11)
            return r6
    }

    public void setPrepareErrorListener(com.google.android.exoplayer2.source.MaskingMediaPeriod.PrepareErrorListener r1) {
            r0 = this;
            r0.listener = r1
            return
    }
}
