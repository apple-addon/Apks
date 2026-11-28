package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MediaPeriodHolder {
    private static final java.lang.String TAG = "MediaPeriodHolder";
    public boolean hasEnabledTracks;
    public com.google.android.exoplayer2.MediaPeriodInfo info;
    private final boolean[] mayRetainStreamFlags;
    public final com.google.android.exoplayer2.source.MediaPeriod mediaPeriod;
    private final com.google.android.exoplayer2.source.MediaSource mediaSource;
    private com.google.android.exoplayer2.MediaPeriodHolder next;
    public boolean prepared;
    private com.google.android.exoplayer2.MediaPeriodHolder previous;
    private final com.google.android.exoplayer2.RendererCapabilities[] rendererCapabilities;
    private int rendererIdx;
    private long rendererPositionOffsetUs;
    public final com.google.android.exoplayer2.source.SampleStream[] sampleStreams;
    private com.google.android.exoplayer2.source.TrackGroupArray trackGroups;
    private final com.google.android.exoplayer2.trackselection.TrackSelector trackSelector;
    private com.google.android.exoplayer2.trackselection.TrackSelectorResult trackSelectorResult;
    public final java.lang.Object uid;

    public MediaPeriodHolder(com.google.android.exoplayer2.RendererCapabilities[] r1, long r2, com.google.android.exoplayer2.trackselection.TrackSelector r4, com.google.android.exoplayer2.upstream.Allocator r5, com.google.android.exoplayer2.source.MediaSource r6, com.google.android.exoplayer2.MediaPeriodInfo r7, com.google.android.exoplayer2.trackselection.TrackSelectorResult r8) {
            r0 = this;
            r0.<init>()
            r0.rendererCapabilities = r1
            r0.rendererPositionOffsetUs = r2
            r0.trackSelector = r4
            r0.mediaSource = r6
            r2 = r1
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r7.f52481id
            java.lang.Object r3 = r1.periodUid
            r0.uid = r3
            r0.info = r7
            com.google.android.exoplayer2.source.TrackGroupArray r3 = com.google.android.exoplayer2.source.TrackGroupArray.EMPTY
            r0.trackGroups = r3
            r0.trackSelectorResult = r8
            int r3 = r2.length
            com.google.android.exoplayer2.source.SampleStream[] r3 = new com.google.android.exoplayer2.source.SampleStream[r3]
            r0.sampleStreams = r3
            int r2 = r2.length
            boolean[] r2 = new boolean[r2]
            r0.mayRetainStreamFlags = r2
            r3 = r5
            long r4 = r7.startPositionUs
            long r7 = r7.endPositionUs
            r2 = r6
            r6 = r7
            com.google.android.exoplayer2.source.MediaPeriod r1 = createMediaPeriod(r1, r2, r3, r4, r6)
            r0.mediaPeriod = r1
            return
    }

    private void associateNoSampleRenderersWithEmptySampleStream(com.google.android.exoplayer2.source.SampleStream[] r4) {
            r3 = this;
            r0 = 0
        L1:
            com.google.android.exoplayer2.RendererCapabilities[] r1 = r3.rendererCapabilities
            int r2 = r1.length
            if (r0 >= r2) goto L21
            r1 = r1[r0]
            int r1 = r1.getTrackType()
            r2 = 6
            if (r1 != r2) goto L1e
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r1 = r3.trackSelectorResult
            boolean r1 = r1.isRendererEnabled(r0)
            if (r1 == 0) goto L1e
            com.google.android.exoplayer2.source.EmptySampleStream r1 = new com.google.android.exoplayer2.source.EmptySampleStream
            r1.<init>()
            r4[r0] = r1
        L1e:
            int r0 = r0 + 1
            goto L1
        L21:
            return
    }

    private static com.google.android.exoplayer2.source.MediaPeriod createMediaPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r0, com.google.android.exoplayer2.source.MediaSource r1, com.google.android.exoplayer2.upstream.Allocator r2, long r3, long r5) {
            com.google.android.exoplayer2.source.MediaPeriod r1 = r1.createPeriod(r0, r2, r3)
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 == 0) goto L1c
            r2 = -9223372036854775808
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 == 0) goto L1c
            com.google.android.exoplayer2.source.ClippingMediaPeriod r0 = new com.google.android.exoplayer2.source.ClippingMediaPeriod
            r2 = 1
            r3 = 0
            r0.<init>(r1, r2, r3, r5)
            return r0
        L1c:
            return r1
    }

    private void disableTrackSelectionsInResult() {
            r3 = this;
            boolean r0 = r3.isLoadingMediaPeriod()
            if (r0 != 0) goto L7
            goto L24
        L7:
            r0 = 0
        L8:
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r1 = r3.trackSelectorResult
            int r2 = r1.length
            if (r0 >= r2) goto L24
            boolean r1 = r1.isRendererEnabled(r0)
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r2 = r3.trackSelectorResult
            com.google.android.exoplayer2.trackselection.TrackSelectionArray r2 = r2.selections
            com.google.android.exoplayer2.trackselection.TrackSelection r2 = r2.get(r0)
            if (r1 == 0) goto L21
            if (r2 == 0) goto L21
            r2.disable()
        L21:
            int r0 = r0 + 1
            goto L8
        L24:
            return
    }

    private void disassociateNoSampleRenderersWithEmptySampleStream(com.google.android.exoplayer2.source.SampleStream[] r4) {
            r3 = this;
            r0 = 0
        L1:
            com.google.android.exoplayer2.RendererCapabilities[] r1 = r3.rendererCapabilities
            int r2 = r1.length
            if (r0 >= r2) goto L15
            r1 = r1[r0]
            int r1 = r1.getTrackType()
            r2 = 6
            if (r1 != r2) goto L12
            r1 = 0
            r4[r0] = r1
        L12:
            int r0 = r0 + 1
            goto L1
        L15:
            return
    }

    private void enableTrackSelectionsInResult() {
            r3 = this;
            boolean r0 = r3.isLoadingMediaPeriod()
            if (r0 != 0) goto L7
            goto L24
        L7:
            r0 = 0
        L8:
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r1 = r3.trackSelectorResult
            int r2 = r1.length
            if (r0 >= r2) goto L24
            boolean r1 = r1.isRendererEnabled(r0)
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r2 = r3.trackSelectorResult
            com.google.android.exoplayer2.trackselection.TrackSelectionArray r2 = r2.selections
            com.google.android.exoplayer2.trackselection.TrackSelection r2 = r2.get(r0)
            if (r1 == 0) goto L21
            if (r2 == 0) goto L21
            r2.enable()
        L21:
            int r0 = r0 + 1
            goto L8
        L24:
            return
    }

    private boolean isLoadingMediaPeriod() {
            r0 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.next
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    private static void releaseMediaPeriod(long r2, com.google.android.exoplayer2.source.MediaSource r4, com.google.android.exoplayer2.source.MediaPeriod r5) {
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L17
            r0 = -9223372036854775808
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto L17
            com.google.android.exoplayer2.source.ClippingMediaPeriod r5 = (com.google.android.exoplayer2.source.ClippingMediaPeriod) r5     // Catch: java.lang.RuntimeException -> L1b
            com.google.android.exoplayer2.source.MediaPeriod r2 = r5.mediaPeriod     // Catch: java.lang.RuntimeException -> L1b
            r4.releasePeriod(r2)     // Catch: java.lang.RuntimeException -> L1b
            return
        L17:
            r4.releasePeriod(r5)     // Catch: java.lang.RuntimeException -> L1b
            return
        L1b:
            r2 = move-exception
            java.lang.String r3 = "MediaPeriodHolder"
            java.lang.String r4 = "Period release failed."
            com.google.android.exoplayer2.util.Log.e(r3, r4, r2)
            return
    }

    public long applyTrackSelection(com.google.android.exoplayer2.trackselection.TrackSelectorResult r8, long r9, boolean r11) {
            r7 = this;
            com.google.android.exoplayer2.RendererCapabilities[] r0 = r7.rendererCapabilities
            int r0 = r0.length
            boolean[] r6 = new boolean[r0]
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r11
            long r7 = r1.applyTrackSelection(r2, r3, r5, r6)
            return r7
    }

    public long applyTrackSelection(com.google.android.exoplayer2.trackselection.TrackSelectorResult r12, long r13, boolean r15, boolean[] r16) {
            r11 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r12.length
            r3 = 1
            if (r1 >= r2) goto L1a
            boolean[] r2 = r11.mayRetainStreamFlags
            if (r15 != 0) goto L14
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r4 = r11.trackSelectorResult
            boolean r4 = r12.isEquivalent(r4, r1)
            if (r4 == 0) goto L14
            goto L15
        L14:
            r3 = r0
        L15:
            r2[r1] = r3
            int r1 = r1 + 1
            goto L2
        L1a:
            com.google.android.exoplayer2.source.SampleStream[] r15 = r11.sampleStreams
            r11.disassociateNoSampleRenderersWithEmptySampleStream(r15)
            r11.disableTrackSelectionsInResult()
            r11.trackSelectorResult = r12
            r11.enableTrackSelectionsInResult()
            com.google.android.exoplayer2.trackselection.TrackSelectionArray r15 = r12.selections
            com.google.android.exoplayer2.source.MediaPeriod r4 = r11.mediaPeriod
            com.google.android.exoplayer2.trackselection.TrackSelection[] r5 = r15.getAll()
            boolean[] r6 = r11.mayRetainStreamFlags
            com.google.android.exoplayer2.source.SampleStream[] r7 = r11.sampleStreams
            r9 = r13
            r8 = r16
            long r13 = r4.selectTracks(r5, r6, r7, r8, r9)
            com.google.android.exoplayer2.source.SampleStream[] r1 = r11.sampleStreams
            r11.associateNoSampleRenderersWithEmptySampleStream(r1)
            r11.hasEnabledTracks = r0
            r1 = r0
        L42:
            com.google.android.exoplayer2.source.SampleStream[] r2 = r11.sampleStreams
            int r4 = r2.length
            if (r1 >= r4) goto L6f
            r2 = r2[r1]
            if (r2 == 0) goto L60
            boolean r2 = r12.isRendererEnabled(r1)
            com.google.android.exoplayer2.util.Assertions.checkState(r2)
            com.google.android.exoplayer2.RendererCapabilities[] r2 = r11.rendererCapabilities
            r2 = r2[r1]
            int r2 = r2.getTrackType()
            r4 = 6
            if (r2 == r4) goto L6c
            r11.hasEnabledTracks = r3
            goto L6c
        L60:
            com.google.android.exoplayer2.trackselection.TrackSelection r2 = r15.get(r1)
            if (r2 != 0) goto L68
            r2 = r3
            goto L69
        L68:
            r2 = r0
        L69:
            com.google.android.exoplayer2.util.Assertions.checkState(r2)
        L6c:
            int r1 = r1 + 1
            goto L42
        L6f:
            return r13
    }

    public void continueLoading(long r2) {
            r1 = this;
            boolean r0 = r1.isLoadingMediaPeriod()
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            long r2 = r1.toPeriodTime(r2)
            com.google.android.exoplayer2.source.MediaPeriod r1 = r1.mediaPeriod
            r1.continueLoading(r2)
            return
    }

    public long getBufferedPositionUs() {
            r5 = this;
            boolean r0 = r5.prepared
            if (r0 != 0) goto L9
            com.google.android.exoplayer2.MediaPeriodInfo r5 = r5.info
            long r0 = r5.startPositionUs
            return r0
        L9:
            boolean r0 = r5.hasEnabledTracks
            r1 = -9223372036854775808
            if (r0 == 0) goto L16
            com.google.android.exoplayer2.source.MediaPeriod r0 = r5.mediaPeriod
            long r3 = r0.getBufferedPositionUs()
            goto L17
        L16:
            r3 = r1
        L17:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L20
            com.google.android.exoplayer2.MediaPeriodInfo r5 = r5.info
            long r0 = r5.durationUs
            return r0
        L20:
            return r3
    }

    public com.google.android.exoplayer2.MediaPeriodHolder getNext() {
            r0 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.next
            return r0
    }

    public long getNextLoadPositionUs() {
            r2 = this;
            boolean r0 = r2.prepared
            if (r0 != 0) goto L7
            r0 = 0
            return r0
        L7:
            com.google.android.exoplayer2.source.MediaPeriod r2 = r2.mediaPeriod
            long r0 = r2.getNextLoadPositionUs()
            return r0
    }

    public com.google.android.exoplayer2.MediaPeriodHolder getPrevious() {
            r0 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.previous
            return r0
    }

    public int getRendererIdx() {
            r0 = this;
            int r0 = r0.rendererIdx
            return r0
    }

    public long getRendererOffset() {
            r2 = this;
            long r0 = r2.rendererPositionOffsetUs
            return r0
    }

    public long getStartPositionRendererTime() {
            r4 = this;
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r4.info
            long r0 = r0.startPositionUs
            long r2 = r4.rendererPositionOffsetUs
            long r0 = r0 + r2
            return r0
    }

    public com.google.android.exoplayer2.source.TrackGroupArray getTrackGroups() {
            r0 = this;
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.trackGroups
            return r0
    }

    public com.google.android.exoplayer2.trackselection.TrackSelectorResult getTrackSelectorResult() {
            r0 = this;
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r0 = r0.trackSelectorResult
            return r0
    }

    public void handlePrepared(float r6, com.google.android.exoplayer2.Timeline r7) throws com.google.android.exoplayer2.ExoPlaybackException {
            r5 = this;
            r0 = 1
            r5.prepared = r0
            com.google.android.exoplayer2.source.MediaPeriod r0 = r5.mediaPeriod
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.getTrackGroups()
            r5.trackGroups = r0
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r6 = r5.selectTracks(r6, r7)
            com.google.android.exoplayer2.MediaPeriodInfo r7 = r5.info
            long r0 = r7.startPositionUs
            r7 = 0
            long r6 = r5.applyTrackSelection(r6, r0, r7)
            long r0 = r5.rendererPositionOffsetUs
            com.google.android.exoplayer2.MediaPeriodInfo r2 = r5.info
            long r3 = r2.startPositionUs
            long r3 = r3 - r6
            long r3 = r3 + r0
            r5.rendererPositionOffsetUs = r3
            com.google.android.exoplayer2.MediaPeriodInfo r6 = r2.copyWithStartPositionUs(r6)
            r5.info = r6
            return
    }

    public boolean isFullyBuffered() {
            r4 = this;
            boolean r0 = r4.prepared
            if (r0 == 0) goto L16
            boolean r0 = r4.hasEnabledTracks
            if (r0 == 0) goto L14
            com.google.android.exoplayer2.source.MediaPeriod r4 = r4.mediaPeriod
            long r0 = r4.getBufferedPositionUs()
            r2 = -9223372036854775808
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L16
        L14:
            r4 = 1
            return r4
        L16:
            r4 = 0
            return r4
    }

    public void reevaluateBuffer(long r2) {
            r1 = this;
            boolean r0 = r1.isLoadingMediaPeriod()
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            boolean r0 = r1.prepared
            if (r0 == 0) goto L14
            com.google.android.exoplayer2.source.MediaPeriod r0 = r1.mediaPeriod
            long r1 = r1.toPeriodTime(r2)
            r0.reevaluateBuffer(r1)
        L14:
            return
    }

    public void release() {
            r3 = this;
            r3.disableTrackSelectionsInResult()
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r3.info
            long r0 = r0.endPositionUs
            com.google.android.exoplayer2.source.MediaSource r2 = r3.mediaSource
            com.google.android.exoplayer2.source.MediaPeriod r3 = r3.mediaPeriod
            releaseMediaPeriod(r0, r2, r3)
            return
    }

    public com.google.android.exoplayer2.trackselection.TrackSelectorResult selectTracks(float r4, com.google.android.exoplayer2.Timeline r5) throws com.google.android.exoplayer2.ExoPlaybackException {
            r3 = this;
            com.google.android.exoplayer2.trackselection.TrackSelector r0 = r3.trackSelector
            com.google.android.exoplayer2.RendererCapabilities[] r1 = r3.rendererCapabilities
            com.google.android.exoplayer2.source.TrackGroupArray r2 = r3.getTrackGroups()
            com.google.android.exoplayer2.MediaPeriodInfo r3 = r3.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r3.f52481id
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r3 = r0.selectTracks(r1, r2, r3, r5)
            com.google.android.exoplayer2.trackselection.TrackSelectionArray r5 = r3.selections
            com.google.android.exoplayer2.trackselection.TrackSelection[] r5 = r5.getAll()
            int r0 = r5.length
            r1 = 0
        L18:
            if (r1 >= r0) goto L24
            r2 = r5[r1]
            if (r2 == 0) goto L21
            r2.onPlaybackSpeed(r4)
        L21:
            int r1 = r1 + 1
            goto L18
        L24:
            return r3
    }

    public void setNext(com.google.android.exoplayer2.MediaPeriodHolder r2) {
            r1 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r1.next
            if (r2 != r0) goto L5
            return
        L5:
            r1.disableTrackSelectionsInResult()
            r1.next = r2
            r1.enableTrackSelectionsInResult()
            return
    }

    public void setPrevious(com.google.android.exoplayer2.MediaPeriodHolder r2) {
            r1 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r1.previous
            if (r2 != r0) goto L5
            return
        L5:
            r1.previous = r2
            return
    }

    public void setRendererIdx(int r1) {
            r0 = this;
            r0.rendererIdx = r1
            return
    }

    public void setRendererOffset(long r1) {
            r0 = this;
            r0.rendererPositionOffsetUs = r1
            return
    }

    public long toPeriodTime(long r3) {
            r2 = this;
            long r0 = r2.getRendererOffset()
            long r3 = r3 - r0
            return r3
    }

    public long toRendererTime(long r3) {
            r2 = this;
            long r0 = r2.getRendererOffset()
            long r0 = r0 + r3
            return r0
    }
}
