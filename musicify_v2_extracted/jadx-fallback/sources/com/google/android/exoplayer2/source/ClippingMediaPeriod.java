package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ClippingMediaPeriod implements com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.MediaPeriod.Callback {
    private com.google.android.exoplayer2.source.MediaPeriod.Callback callback;
    long endUs;
    public final com.google.android.exoplayer2.source.MediaPeriod mediaPeriod;
    private long pendingInitialDiscontinuityPositionUs;
    private com.google.android.exoplayer2.source.ClippingMediaPeriod.ClippingSampleStream[] sampleStreams;
    long startUs;

    /* JADX INFO: compiled from: MusicApp */
    public final class ClippingSampleStream implements com.google.android.exoplayer2.source.SampleStream {
        public final com.google.android.exoplayer2.source.SampleStream childStream;
        private boolean sentEos;
        final /* synthetic */ com.google.android.exoplayer2.source.ClippingMediaPeriod this$0;

        public ClippingSampleStream(com.google.android.exoplayer2.source.ClippingMediaPeriod r1, com.google.android.exoplayer2.source.SampleStream r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.childStream = r2
                return
        }

        public void clearSentEos() {
                r1 = this;
                r0 = 0
                r1.sentEos = r0
                return
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int getTrack() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
                r1 = this;
                com.google.android.exoplayer2.source.ClippingMediaPeriod r0 = r1.this$0
                boolean r0 = r0.isPendingInitialDiscontinuity()
                if (r0 != 0) goto L12
                com.google.android.exoplayer2.source.SampleStream r1 = r1.childStream
                boolean r1 = r1.isReady()
                if (r1 == 0) goto L12
                r1 = 1
                return r1
            L12:
                r1 = 0
                return r1
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() throws java.io.IOException {
                r0 = this;
                com.google.android.exoplayer2.source.SampleStream r0 = r0.childStream
                r0.maybeThrowError()
                return
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int readData(com.google.android.exoplayer2.FormatHolder r11, com.google.android.exoplayer2.decoder.DecoderInputBuffer r12, boolean r13) {
                r10 = this;
                com.google.android.exoplayer2.source.ClippingMediaPeriod r0 = r10.this$0
                boolean r0 = r0.isPendingInitialDiscontinuity()
                r1 = -3
                if (r0 == 0) goto La
                return r1
            La:
                boolean r0 = r10.sentEos
                r2 = 4
                r3 = -4
                if (r0 == 0) goto L14
                r12.setFlags(r2)
                return r3
            L14:
                com.google.android.exoplayer2.source.SampleStream r0 = r10.childStream
                int r13 = r0.readData(r11, r12, r13)
                r0 = -5
                r4 = -9223372036854775808
                if (r13 != r0) goto L4b
                com.google.android.exoplayer2.Format r12 = r11.format
                java.lang.Object r12 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r12)
                com.google.android.exoplayer2.Format r12 = (com.google.android.exoplayer2.Format) r12
                int r13 = r12.encoderDelay
                if (r13 != 0) goto L2f
                int r1 = r12.encoderPadding
                if (r1 == 0) goto L4a
            L2f:
                com.google.android.exoplayer2.source.ClippingMediaPeriod r10 = r10.this$0
                long r1 = r10.startUs
                r6 = 0
                int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                r2 = 0
                if (r1 == 0) goto L3b
                r13 = r2
            L3b:
                long r6 = r10.endUs
                int r10 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                if (r10 == 0) goto L42
                goto L44
            L42:
                int r2 = r12.encoderPadding
            L44:
                com.google.android.exoplayer2.Format r10 = r12.copyWithGaplessInfo(r13, r2)
                r11.format = r10
            L4a:
                return r0
            L4b:
                com.google.android.exoplayer2.source.ClippingMediaPeriod r11 = r10.this$0
                long r6 = r11.endUs
                int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                if (r0 == 0) goto L6f
                if (r13 != r3) goto L5b
                long r8 = r12.timeUs
                int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r0 >= 0) goto L65
            L5b:
                if (r13 != r1) goto L6f
                long r0 = r11.getBufferedPositionUs()
                int r11 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r11 != 0) goto L6f
            L65:
                r12.clear()
                r12.setFlags(r2)
                r11 = 1
                r10.sentEos = r11
                return r3
            L6f:
                return r13
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long r2) {
                r1 = this;
                com.google.android.exoplayer2.source.ClippingMediaPeriod r0 = r1.this$0
                boolean r0 = r0.isPendingInitialDiscontinuity()
                if (r0 == 0) goto La
                r1 = -3
                return r1
            La:
                com.google.android.exoplayer2.source.SampleStream r1 = r1.childStream
                int r1 = r1.skipData(r2)
                return r1
        }
    }

    public ClippingMediaPeriod(com.google.android.exoplayer2.source.MediaPeriod r1, boolean r2, long r3, long r5) {
            r0 = this;
            r0.<init>()
            r0.mediaPeriod = r1
            r1 = 0
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream[] r1 = new com.google.android.exoplayer2.source.ClippingMediaPeriod.ClippingSampleStream[r1]
            r0.sampleStreams = r1
            if (r2 == 0) goto Le
            r1 = r3
            goto L13
        Le:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L13:
            r0.pendingInitialDiscontinuityPositionUs = r1
            r0.startUs = r3
            r0.endUs = r5
            return
    }

    private com.google.android.exoplayer2.SeekParameters clipSeekParameters(long r9, com.google.android.exoplayer2.SeekParameters r11) {
            r8 = this;
            long r0 = r11.toleranceBeforeUs
            long r2 = r8.startUs
            long r4 = r9 - r2
            r2 = 0
            long r0 = com.google.android.exoplayer2.util.Util.constrainValue(r0, r2, r4)
            long r2 = r11.toleranceAfterUs
            long r4 = r8.endUs
            r6 = -9223372036854775808
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L1d
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L1b:
            r6 = r8
            goto L20
        L1d:
            long r8 = r4 - r9
            goto L1b
        L20:
            r4 = 0
            long r8 = com.google.android.exoplayer2.util.Util.constrainValue(r2, r4, r6)
            long r2 = r11.toleranceBeforeUs
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 != 0) goto L33
            long r2 = r11.toleranceAfterUs
            int r10 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r10 != 0) goto L33
            return r11
        L33:
            com.google.android.exoplayer2.SeekParameters r10 = new com.google.android.exoplayer2.SeekParameters
            r10.<init>(r0, r8)
            return r10
    }

    private static boolean shouldKeepInitialDiscontinuity(long r2, com.google.android.exoplayer2.trackselection.TrackSelection[] r4) {
            r0 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            r3 = 0
            if (r2 == 0) goto L20
            int r2 = r4.length
            r0 = r3
        L9:
            if (r0 >= r2) goto L20
            r1 = r4[r0]
            if (r1 == 0) goto L1d
            com.google.android.exoplayer2.Format r1 = r1.getSelectedFormat()
            java.lang.String r1 = r1.sampleMimeType
            boolean r1 = com.google.android.exoplayer2.util.MimeTypes.isAudio(r1)
            if (r1 != 0) goto L1d
            r2 = 1
            return r2
        L1d:
            int r0 = r0 + 1
            goto L9
        L20:
            return r3
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            boolean r0 = r0.continueLoading(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long r1, boolean r3) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            r0.discardBuffer(r1, r3)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long r4, com.google.android.exoplayer2.SeekParameters r6) {
            r3 = this;
            long r0 = r3.startUs
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 != 0) goto L7
            return r0
        L7:
            com.google.android.exoplayer2.SeekParameters r6 = r3.clipSeekParameters(r4, r6)
            com.google.android.exoplayer2.source.MediaPeriod r3 = r3.mediaPeriod
            long r3 = r3.getAdjustedSeekPositionUs(r4, r6)
            return r3
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
            r6 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r6.mediaPeriod
            long r0 = r0.getBufferedPositionUs()
            r2 = -9223372036854775808
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L18
            long r4 = r6.endUs
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L17
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 < 0) goto L17
            goto L18
        L17:
            return r0
        L18:
            return r2
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
            r6 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r6.mediaPeriod
            long r0 = r0.getNextLoadPositionUs()
            r2 = -9223372036854775808
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L18
            long r4 = r6.endUs
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L17
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 < 0) goto L17
            goto L18
        L17:
            return r0
        L18:
            return r2
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public com.google.android.exoplayer2.source.TrackGroupArray getTrackGroups() {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.getTrackGroups()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            boolean r0 = r0.isLoading()
            return r0
    }

    public boolean isPendingInitialDiscontinuity() {
            r4 = this;
            long r0 = r4.pendingInitialDiscontinuityPositionUs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Ld
            r4 = 1
            return r4
        Ld:
            r4 = 0
            return r4
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public boolean isReadingFromNetwork() {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            boolean r0 = r0.isReadingFromNetwork()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws java.io.IOException {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            r0.maybeThrowPrepareError()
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
    public void onPrepared(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod$Callback r1 = r0.callback
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.source.MediaPeriod$Callback r1 = (com.google.android.exoplayer2.source.MediaPeriod.Callback) r1
            r1.onPrepared(r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void prepare(com.google.android.exoplayer2.source.MediaPeriod.Callback r1, long r2) {
            r0 = this;
            r0.callback = r1
            com.google.android.exoplayer2.source.MediaPeriod r1 = r0.mediaPeriod
            r1.prepare(r0, r2)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
            r9 = this;
            boolean r0 = r9.isPendingInitialDiscontinuity()
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == 0) goto L19
            long r3 = r9.pendingInitialDiscontinuityPositionUs
            r9.pendingInitialDiscontinuityPositionUs = r1
            long r5 = r9.readDiscontinuity()
            int r9 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r9 == 0) goto L18
            return r5
        L18:
            return r3
        L19:
            com.google.android.exoplayer2.source.MediaPeriod r0 = r9.mediaPeriod
            long r3 = r0.readDiscontinuity()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L24
            return r1
        L24:
            long r0 = r9.startUs
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 < 0) goto L2e
            r0 = r2
            goto L2f
        L2e:
            r0 = r1
        L2f:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            long r5 = r9.endUs
            r7 = -9223372036854775808
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 == 0) goto L3e
            int r9 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r9 > 0) goto L3f
        L3e:
            r1 = r2
        L3f:
            com.google.android.exoplayer2.util.Assertions.checkState(r1)
            return r3
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            r0.reevaluateBuffer(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long r6) {
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.pendingInitialDiscontinuityPositionUs = r0
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream[] r0 = r5.sampleStreams
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.clearSentEos()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            com.google.android.exoplayer2.source.MediaPeriod r0 = r5.mediaPeriod
            long r0 = r0.seekToUs(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L34
            long r6 = r5.startUs
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L35
            long r5 = r5.endUs
            r3 = -9223372036854775808
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 == 0) goto L34
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 > 0) goto L35
        L34:
            r2 = 1
        L35:
            com.google.android.exoplayer2.util.Assertions.checkState(r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long selectTracks(com.google.android.exoplayer2.trackselection.TrackSelection[] r10, boolean[] r11, com.google.android.exoplayer2.source.SampleStream[] r12, boolean[] r13, long r14) {
            r9 = this;
            int r0 = r12.length
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream[] r0 = new com.google.android.exoplayer2.source.ClippingMediaPeriod.ClippingSampleStream[r0]
            r9.sampleStreams = r0
            int r0 = r12.length
            com.google.android.exoplayer2.source.SampleStream[] r4 = new com.google.android.exoplayer2.source.SampleStream[r0]
            r0 = 0
            r1 = r0
        La:
            int r2 = r12.length
            r8 = 0
            if (r1 >= r2) goto L1f
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream[] r2 = r9.sampleStreams
            r3 = r12[r1]
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream r3 = (com.google.android.exoplayer2.source.ClippingMediaPeriod.ClippingSampleStream) r3
            r2[r1] = r3
            if (r3 == 0) goto L1a
            com.google.android.exoplayer2.source.SampleStream r8 = r3.childStream
        L1a:
            r4[r1] = r8
            int r1 = r1 + 1
            goto La
        L1f:
            com.google.android.exoplayer2.source.MediaPeriod r1 = r9.mediaPeriod
            r2 = r10
            r3 = r11
            r5 = r13
            r6 = r14
            long r10 = r1.selectTracks(r2, r3, r4, r5, r6)
            boolean r13 = r9.isPendingInitialDiscontinuity()
            if (r13 == 0) goto L3d
            long r13 = r9.startUs
            int r15 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r15 != 0) goto L3d
            boolean r13 = shouldKeepInitialDiscontinuity(r13, r2)
            if (r13 == 0) goto L3d
            r13 = r10
            goto L42
        L3d:
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L42:
            r9.pendingInitialDiscontinuityPositionUs = r13
            int r13 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r13 == 0) goto L5d
            long r13 = r9.startUs
            int r13 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r13 < 0) goto L5b
            long r13 = r9.endUs
            r1 = -9223372036854775808
            int r15 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r15 == 0) goto L5d
            int r13 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r13 > 0) goto L5b
            goto L5d
        L5b:
            r13 = r0
            goto L5e
        L5d:
            r13 = 1
        L5e:
            com.google.android.exoplayer2.util.Assertions.checkState(r13)
        L61:
            int r13 = r12.length
            if (r0 >= r13) goto L87
            r13 = r4[r0]
            if (r13 != 0) goto L6d
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream[] r13 = r9.sampleStreams
            r13[r0] = r8
            goto L7e
        L6d:
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream[] r14 = r9.sampleStreams
            r15 = r14[r0]
            if (r15 == 0) goto L77
            com.google.android.exoplayer2.source.SampleStream r15 = r15.childStream
            if (r15 == r13) goto L7e
        L77:
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream r15 = new com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream
            r15.<init>(r9, r13)
            r14[r0] = r15
        L7e:
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream[] r13 = r9.sampleStreams
            r13 = r13[r0]
            r12[r0] = r13
            int r0 = r0 + 1
            goto L61
        L87:
            return r10
    }

    public void updateClipping(long r1, long r3) {
            r0 = this;
            r0.startUs = r1
            r0.endUs = r3
            return
    }
}
