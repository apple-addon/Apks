package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class MergingMediaPeriod implements com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.MediaPeriod.Callback {
    private com.google.android.exoplayer2.source.MediaPeriod.Callback callback;
    private final java.util.ArrayList<com.google.android.exoplayer2.source.MediaPeriod> childrenPendingPreparation;
    private com.google.android.exoplayer2.source.SequenceableLoader compositeSequenceableLoader;
    private final com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
    private com.google.android.exoplayer2.source.MediaPeriod[] enabledPeriods;
    public final com.google.android.exoplayer2.source.MediaPeriod[] periods;
    private final java.util.IdentityHashMap<com.google.android.exoplayer2.source.SampleStream, java.lang.Integer> streamPeriodIndices;
    private com.google.android.exoplayer2.source.TrackGroupArray trackGroups;

    public MergingMediaPeriod(com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory r2, com.google.android.exoplayer2.source.MediaPeriod... r3) {
            r1 = this;
            r1.<init>()
            r1.compositeSequenceableLoaderFactory = r2
            r1.periods = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r1.childrenPendingPreparation = r3
            r3 = 0
            com.google.android.exoplayer2.source.SequenceableLoader[] r0 = new com.google.android.exoplayer2.source.SequenceableLoader[r3]
            com.google.android.exoplayer2.source.SequenceableLoader r2 = r2.createCompositeSequenceableLoader(r0)
            r1.compositeSequenceableLoader = r2
            java.util.IdentityHashMap r2 = new java.util.IdentityHashMap
            r2.<init>()
            r1.streamPeriodIndices = r2
            com.google.android.exoplayer2.source.MediaPeriod[] r2 = new com.google.android.exoplayer2.source.MediaPeriod[r3]
            r1.enabledPeriods = r2
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long r5) {
            r4 = this;
            java.util.ArrayList<com.google.android.exoplayer2.source.MediaPeriod> r0 = r4.childrenPendingPreparation
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L21
            java.util.ArrayList<com.google.android.exoplayer2.source.MediaPeriod> r0 = r4.childrenPendingPreparation
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        L10:
            if (r2 >= r0) goto L20
            java.util.ArrayList<com.google.android.exoplayer2.source.MediaPeriod> r3 = r4.childrenPendingPreparation
            java.lang.Object r3 = r3.get(r2)
            com.google.android.exoplayer2.source.MediaPeriod r3 = (com.google.android.exoplayer2.source.MediaPeriod) r3
            r3.continueLoading(r5)
            int r2 = r2 + 1
            goto L10
        L20:
            return r1
        L21:
            com.google.android.exoplayer2.source.SequenceableLoader r4 = r4.compositeSequenceableLoader
            boolean r4 = r4.continueLoading(r5)
            return r4
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long r4, boolean r6) {
            r3 = this;
            com.google.android.exoplayer2.source.MediaPeriod[] r3 = r3.enabledPeriods
            int r0 = r3.length
            r1 = 0
        L4:
            if (r1 >= r0) goto Le
            r2 = r3[r1]
            r2.discardBuffer(r4, r6)
            int r1 = r1 + 1
            goto L4
        Le:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long r4, com.google.android.exoplayer2.SeekParameters r6) {
            r3 = this;
            com.google.android.exoplayer2.source.MediaPeriod[] r0 = r3.enabledPeriods
            int r1 = r0.length
            r2 = 0
            if (r1 <= 0) goto L9
            r3 = r0[r2]
            goto Ld
        L9:
            com.google.android.exoplayer2.source.MediaPeriod[] r3 = r3.periods
            r3 = r3[r2]
        Ld:
            long r3 = r3.getAdjustedSeekPositionUs(r4, r6)
            return r3
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
            r2 = this;
            com.google.android.exoplayer2.source.SequenceableLoader r2 = r2.compositeSequenceableLoader
            long r0 = r2.getBufferedPositionUs()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
            r2 = this;
            com.google.android.exoplayer2.source.SequenceableLoader r2 = r2.compositeSequenceableLoader
            long r0 = r2.getNextLoadPositionUs()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public com.google.android.exoplayer2.source.TrackGroupArray getTrackGroups() {
            r0 = this;
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.trackGroups
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.source.TrackGroupArray r0 = (com.google.android.exoplayer2.source.TrackGroupArray) r0
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
            r0 = this;
            com.google.android.exoplayer2.source.SequenceableLoader r0 = r0.compositeSequenceableLoader
            boolean r0 = r0.isLoading()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public boolean isReadingFromNetwork() {
            r4 = this;
            com.google.android.exoplayer2.source.MediaPeriod[] r4 = r4.enabledPeriods
            int r0 = r4.length
            r1 = 0
            r2 = r1
        L5:
            if (r2 >= r0) goto L14
            r3 = r4[r2]
            boolean r3 = r3.isReadingFromNetwork()
            if (r3 == 0) goto L11
            r4 = 1
            return r4
        L11:
            int r2 = r2 + 1
            goto L5
        L14:
            return r1
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws java.io.IOException {
            r3 = this;
            com.google.android.exoplayer2.source.MediaPeriod[] r3 = r3.periods
            int r0 = r3.length
            r1 = 0
        L4:
            if (r1 >= r0) goto Le
            r2 = r3[r1]
            r2.maybeThrowPrepareError()
            int r1 = r1 + 1
            goto L4
        Le:
            return
    }

    public void onContinueLoadingRequested(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod$Callback r1 = r0.callback
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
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
    public void onPrepared(com.google.android.exoplayer2.source.MediaPeriod r11) {
            r10 = this;
            java.util.ArrayList<com.google.android.exoplayer2.source.MediaPeriod> r0 = r10.childrenPendingPreparation
            r0.remove(r11)
            java.util.ArrayList<com.google.android.exoplayer2.source.MediaPeriod> r11 = r10.childrenPendingPreparation
            boolean r11 = r11.isEmpty()
            if (r11 != 0) goto Le
            return
        Le:
            com.google.android.exoplayer2.source.MediaPeriod[] r11 = r10.periods
            int r0 = r11.length
            r1 = 0
            r2 = r1
            r3 = r2
        L14:
            if (r2 >= r0) goto L22
            r4 = r11[r2]
            com.google.android.exoplayer2.source.TrackGroupArray r4 = r4.getTrackGroups()
            int r4 = r4.length
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L14
        L22:
            com.google.android.exoplayer2.source.TrackGroup[] r11 = new com.google.android.exoplayer2.source.TrackGroup[r3]
            com.google.android.exoplayer2.source.MediaPeriod[] r0 = r10.periods
            int r2 = r0.length
            r3 = r1
            r4 = r3
        L29:
            if (r3 >= r2) goto L45
            r5 = r0[r3]
            com.google.android.exoplayer2.source.TrackGroupArray r5 = r5.getTrackGroups()
            int r6 = r5.length
            r7 = r1
        L34:
            if (r7 >= r6) goto L42
            int r8 = r4 + 1
            com.google.android.exoplayer2.source.TrackGroup r9 = r5.get(r7)
            r11[r4] = r9
            int r7 = r7 + 1
            r4 = r8
            goto L34
        L42:
            int r3 = r3 + 1
            goto L29
        L45:
            com.google.android.exoplayer2.source.TrackGroupArray r0 = new com.google.android.exoplayer2.source.TrackGroupArray
            r0.<init>(r11)
            r10.trackGroups = r0
            com.google.android.exoplayer2.source.MediaPeriod$Callback r11 = r10.callback
            java.lang.Object r11 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r11)
            com.google.android.exoplayer2.source.MediaPeriod$Callback r11 = (com.google.android.exoplayer2.source.MediaPeriod.Callback) r11
            r11.onPrepared(r10)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void prepare(com.google.android.exoplayer2.source.MediaPeriod.Callback r4, long r5) {
            r3 = this;
            r3.callback = r4
            java.util.ArrayList<com.google.android.exoplayer2.source.MediaPeriod> r4 = r3.childrenPendingPreparation
            com.google.android.exoplayer2.source.MediaPeriod[] r0 = r3.periods
            java.util.Collections.addAll(r4, r0)
            com.google.android.exoplayer2.source.MediaPeriod[] r4 = r3.periods
            int r0 = r4.length
            r1 = 0
        Ld:
            if (r1 >= r0) goto L17
            r2 = r4[r1]
            r2.prepare(r3, r5)
            int r1 = r1 + 1
            goto Ld
        L17:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
            r8 = this;
            com.google.android.exoplayer2.source.MediaPeriod[] r0 = r8.periods
            r1 = 0
            r0 = r0[r1]
            long r2 = r0.readDiscontinuity()
            r0 = 1
        La:
            com.google.android.exoplayer2.source.MediaPeriod[] r4 = r8.periods
            int r5 = r4.length
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 >= r5) goto L29
            r4 = r4[r0]
            long r4 = r4.readDiscontinuity()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L21
            int r0 = r0 + 1
            goto La
        L21:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Child reported discontinuity."
            r8.<init>(r0)
            throw r8
        L29:
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 == 0) goto L4f
            com.google.android.exoplayer2.source.MediaPeriod[] r0 = r8.enabledPeriods
            int r4 = r0.length
            r5 = r1
        L31:
            if (r5 >= r4) goto L4f
            r6 = r0[r5]
            com.google.android.exoplayer2.source.MediaPeriod[] r7 = r8.periods
            r7 = r7[r1]
            if (r6 == r7) goto L4c
            long r6 = r6.seekToUs(r2)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 != 0) goto L44
            goto L4c
        L44:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unexpected child seekToUs result."
            r8.<init>(r0)
            throw r8
        L4c:
            int r5 = r5 + 1
            goto L31
        L4f:
            return r2
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long r1) {
            r0 = this;
            com.google.android.exoplayer2.source.SequenceableLoader r0 = r0.compositeSequenceableLoader
            r0.reevaluateBuffer(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long r4) {
            r3 = this;
            com.google.android.exoplayer2.source.MediaPeriod[] r0 = r3.enabledPeriods
            r1 = 0
            r0 = r0[r1]
            long r4 = r0.seekToUs(r4)
            r0 = 1
        La:
            com.google.android.exoplayer2.source.MediaPeriod[] r1 = r3.enabledPeriods
            int r2 = r1.length
            if (r0 >= r2) goto L24
            r1 = r1[r0]
            long r1 = r1.seekToUs(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L1c
            int r0 = r0 + 1
            goto La
        L1c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Unexpected child seekToUs result."
            r3.<init>(r4)
            throw r3
        L24:
            return r4
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long selectTracks(com.google.android.exoplayer2.trackselection.TrackSelection[] r20, boolean[] r21, com.google.android.exoplayer2.source.SampleStream[] r22, boolean[] r23, long r24) {
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r22
            int r3 = r1.length
            int[] r3 = new int[r3]
            int r4 = r1.length
            int[] r4 = new int[r4]
            r6 = 0
        Ld:
            int r7 = r1.length
            if (r6 >= r7) goto L4a
            r7 = r2[r6]
            r8 = -1
            if (r7 != 0) goto L17
            r7 = r8
            goto L23
        L17:
            java.util.IdentityHashMap<com.google.android.exoplayer2.source.SampleStream, java.lang.Integer> r9 = r0.streamPeriodIndices
            java.lang.Object r7 = r9.get(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
        L23:
            r3[r6] = r7
            r4[r6] = r8
            r7 = r1[r6]
            if (r7 == 0) goto L47
            com.google.android.exoplayer2.source.TrackGroup r7 = r7.getTrackGroup()
            r9 = 0
        L30:
            com.google.android.exoplayer2.source.MediaPeriod[] r10 = r0.periods
            int r11 = r10.length
            if (r9 >= r11) goto L47
            r10 = r10[r9]
            com.google.android.exoplayer2.source.TrackGroupArray r10 = r10.getTrackGroups()
            int r10 = r10.indexOf(r7)
            if (r10 == r8) goto L44
            r4[r6] = r9
            goto L47
        L44:
            int r9 = r9 + 1
            goto L30
        L47:
            int r6 = r6 + 1
            goto Ld
        L4a:
            java.util.IdentityHashMap<com.google.android.exoplayer2.source.SampleStream, java.lang.Integer> r6 = r0.streamPeriodIndices
            r6.clear()
            int r6 = r1.length
            com.google.android.exoplayer2.source.SampleStream[] r7 = new com.google.android.exoplayer2.source.SampleStream[r6]
            int r8 = r1.length
            com.google.android.exoplayer2.source.SampleStream[] r12 = new com.google.android.exoplayer2.source.SampleStream[r8]
            int r8 = r1.length
            com.google.android.exoplayer2.trackselection.TrackSelection[] r10 = new com.google.android.exoplayer2.trackselection.TrackSelection[r8]
            java.util.ArrayList r8 = new java.util.ArrayList
            com.google.android.exoplayer2.source.MediaPeriod[] r9 = r0.periods
            int r9 = r9.length
            r8.<init>(r9)
            r14 = r24
            r9 = 0
        L63:
            com.google.android.exoplayer2.source.MediaPeriod[] r11 = r0.periods
            int r11 = r11.length
            if (r9 >= r11) goto Le7
            r11 = 0
        L69:
            int r13 = r1.length
            if (r11 >= r13) goto L84
            r13 = r3[r11]
            r16 = 0
            if (r13 != r9) goto L75
            r13 = r2[r11]
            goto L77
        L75:
            r13 = r16
        L77:
            r12[r11] = r13
            r13 = r4[r11]
            if (r13 != r9) goto L7f
            r16 = r1[r11]
        L7f:
            r10[r11] = r16
            int r11 = r11 + 1
            goto L69
        L84:
            com.google.android.exoplayer2.source.MediaPeriod[] r11 = r0.periods
            r11 = r11[r9]
            r13 = r23
            r5 = r9
            r9 = r11
            r11 = r21
            long r17 = r9.selectTracks(r10, r11, r12, r13, r14)
            if (r5 != 0) goto L97
            r14 = r17
            goto L9b
        L97:
            int r9 = (r17 > r14 ? 1 : (r17 == r14 ? 0 : -1))
            if (r9 != 0) goto Ldf
        L9b:
            r9 = 0
            r11 = 0
        L9d:
            int r13 = r1.length
            if (r9 >= r13) goto Ld1
            r13 = r4[r9]
            r17 = 1
            if (r13 != r5) goto Lbe
            r11 = r12[r9]
            java.lang.Object r11 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r11)
            com.google.android.exoplayer2.source.SampleStream r11 = (com.google.android.exoplayer2.source.SampleStream) r11
            r13 = r12[r9]
            r7[r9] = r13
            java.util.IdentityHashMap<com.google.android.exoplayer2.source.SampleStream, java.lang.Integer> r13 = r0.streamPeriodIndices
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r13.put(r11, r1)
            r11 = r17
            goto Lcc
        Lbe:
            r1 = r3[r9]
            if (r1 != r5) goto Lcc
            r1 = r12[r9]
            if (r1 != 0) goto Lc7
            goto Lc9
        Lc7:
            r17 = 0
        Lc9:
            com.google.android.exoplayer2.util.Assertions.checkState(r17)
        Lcc:
            int r9 = r9 + 1
            r1 = r20
            goto L9d
        Ld1:
            if (r11 == 0) goto Lda
            com.google.android.exoplayer2.source.MediaPeriod[] r1 = r0.periods
            r1 = r1[r5]
            r8.add(r1)
        Lda:
            int r9 = r5 + 1
            r1 = r20
            goto L63
        Ldf:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Children enabled at different positions."
            r0.<init>(r1)
            throw r0
        Le7:
            r1 = 0
            java.lang.System.arraycopy(r7, r1, r2, r1, r6)
            int r1 = r8.size()
            com.google.android.exoplayer2.source.MediaPeriod[] r1 = new com.google.android.exoplayer2.source.MediaPeriod[r1]
            r0.enabledPeriods = r1
            r8.toArray(r1)
            com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory r1 = r0.compositeSequenceableLoaderFactory
            com.google.android.exoplayer2.source.MediaPeriod[] r2 = r0.enabledPeriods
            com.google.android.exoplayer2.source.SequenceableLoader r1 = r1.createCompositeSequenceableLoader(r2)
            r0.compositeSequenceableLoader = r1
            return r14
    }
}
