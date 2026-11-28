package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SilenceMediaSource extends com.google.android.exoplayer2.source.BaseMediaSource {
    private static final int CHANNEL_COUNT = 2;
    private static final int ENCODING = 2;
    private static final com.google.android.exoplayer2.Format FORMAT = null;
    private static final int SAMPLE_RATE_HZ = 44100;
    private static final byte[] SILENCE_SAMPLE = null;
    private final long durationUs;

    /* JADX INFO: compiled from: MusicApp */
    public static final class SilenceMediaPeriod implements com.google.android.exoplayer2.source.MediaPeriod {
        private static final com.google.android.exoplayer2.source.TrackGroupArray TRACKS = null;
        private final long durationUs;
        private final java.util.ArrayList<com.google.android.exoplayer2.source.SampleStream> sampleStreams;

        static {
                com.google.android.exoplayer2.source.TrackGroupArray r0 = new com.google.android.exoplayer2.source.TrackGroupArray
                com.google.android.exoplayer2.source.TrackGroup r1 = new com.google.android.exoplayer2.source.TrackGroup
                com.google.android.exoplayer2.Format r2 = com.google.android.exoplayer2.source.SilenceMediaSource.access$000()
                com.google.android.exoplayer2.Format[] r2 = new com.google.android.exoplayer2.Format[]{r2}
                r1.<init>(r2)
                com.google.android.exoplayer2.source.TrackGroup[] r1 = new com.google.android.exoplayer2.source.TrackGroup[]{r1}
                r0.<init>(r1)
                com.google.android.exoplayer2.source.SilenceMediaSource.SilenceMediaPeriod.TRACKS = r0
                return
        }

        public SilenceMediaPeriod(long r1) {
                r0 = this;
                r0.<init>()
                r0.durationUs = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.sampleStreams = r1
                return
        }

        private long constrainSeekPosition(long r7) {
                r6 = this;
                r2 = 0
                long r4 = r6.durationUs
                r0 = r7
                long r6 = com.google.android.exoplayer2.util.Util.constrainValue(r0, r2, r4)
                return r6
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public boolean continueLoading(long r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public void discardBuffer(long r1, boolean r3) {
                r0 = this;
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long getAdjustedSeekPositionUs(long r1, com.google.android.exoplayer2.SeekParameters r3) {
                r0 = this;
                long r0 = r0.constrainSeekPosition(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public long getBufferedPositionUs() {
                r2 = this;
                r0 = -9223372036854775808
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public long getNextLoadPositionUs() {
                r2 = this;
                r0 = -9223372036854775808
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public com.google.android.exoplayer2.source.TrackGroupArray getTrackGroups() {
                r0 = this;
                com.google.android.exoplayer2.source.TrackGroupArray r0 = com.google.android.exoplayer2.source.SilenceMediaSource.SilenceMediaPeriod.TRACKS
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public boolean isLoading() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public boolean isReadingFromNetwork() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public void maybeThrowPrepareError() {
                r0 = this;
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public void prepare(com.google.android.exoplayer2.source.MediaPeriod.Callback r1, long r2) {
                r0 = this;
                r1.onPrepared(r0)
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long readDiscontinuity() {
                r2 = this;
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                return r0
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public void reevaluateBuffer(long r1) {
                r0 = this;
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long seekToUs(long r3) {
                r2 = this;
                long r3 = r2.constrainSeekPosition(r3)
                r0 = 0
            L5:
                java.util.ArrayList<com.google.android.exoplayer2.source.SampleStream> r1 = r2.sampleStreams
                int r1 = r1.size()
                if (r0 >= r1) goto L1b
                java.util.ArrayList<com.google.android.exoplayer2.source.SampleStream> r1 = r2.sampleStreams
                java.lang.Object r1 = r1.get(r0)
                com.google.android.exoplayer2.source.SilenceMediaSource$SilenceSampleStream r1 = (com.google.android.exoplayer2.source.SilenceMediaSource.SilenceSampleStream) r1
                r1.seekTo(r3)
                int r0 = r0 + 1
                goto L5
            L1b:
                return r3
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long selectTracks(com.google.android.exoplayer2.trackselection.TrackSelection[] r5, boolean[] r6, com.google.android.exoplayer2.source.SampleStream[] r7, boolean[] r8, long r9) {
                r4 = this;
                long r9 = r4.constrainSeekPosition(r9)
                r0 = 0
            L5:
                int r1 = r5.length
                if (r0 >= r1) goto L3b
                r1 = r7[r0]
                if (r1 == 0) goto L1c
                r2 = r5[r0]
                if (r2 == 0) goto L14
                boolean r2 = r6[r0]
                if (r2 != 0) goto L1c
            L14:
                java.util.ArrayList<com.google.android.exoplayer2.source.SampleStream> r2 = r4.sampleStreams
                r2.remove(r1)
                r1 = 0
                r7[r0] = r1
            L1c:
                r1 = r7[r0]
                if (r1 != 0) goto L38
                r1 = r5[r0]
                if (r1 == 0) goto L38
                com.google.android.exoplayer2.source.SilenceMediaSource$SilenceSampleStream r1 = new com.google.android.exoplayer2.source.SilenceMediaSource$SilenceSampleStream
                long r2 = r4.durationUs
                r1.<init>(r2)
                r1.seekTo(r9)
                java.util.ArrayList<com.google.android.exoplayer2.source.SampleStream> r2 = r4.sampleStreams
                r2.add(r1)
                r7[r0] = r1
                r1 = 1
                r8[r0] = r1
            L38:
                int r0 = r0 + 1
                goto L5
            L3b:
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SilenceSampleStream implements com.google.android.exoplayer2.source.SampleStream {
        private final long durationBytes;
        private long positionBytes;
        private boolean sentFormat;

        public SilenceSampleStream(long r1) {
                r0 = this;
                r0.<init>()
                long r1 = com.google.android.exoplayer2.source.SilenceMediaSource.access$100(r1)
                r0.durationBytes = r1
                r1 = 0
                r0.seekTo(r1)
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
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() {
                r0 = this;
                return
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int readData(com.google.android.exoplayer2.FormatHolder r7, com.google.android.exoplayer2.decoder.DecoderInputBuffer r8, boolean r9) {
                r6 = this;
                boolean r0 = r6.sentFormat
                r1 = 1
                if (r0 == 0) goto L43
                if (r9 == 0) goto L8
                goto L43
            L8:
                long r2 = r6.durationBytes
                long r4 = r6.positionBytes
                long r2 = r2 - r4
                r4 = 0
                int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                r9 = -4
                if (r7 != 0) goto L19
                r6 = 4
                r8.addFlag(r6)
                return r9
            L19:
                byte[] r7 = com.google.android.exoplayer2.source.SilenceMediaSource.access$200()
                int r7 = r7.length
                long r4 = (long) r7
                long r2 = java.lang.Math.min(r4, r2)
                int r7 = (int) r2
                r8.ensureSpaceForWrite(r7)
                java.nio.ByteBuffer r0 = r8.data
                byte[] r2 = com.google.android.exoplayer2.source.SilenceMediaSource.access$200()
                r3 = 0
                r0.put(r2, r3, r7)
                long r2 = r6.positionBytes
                long r2 = com.google.android.exoplayer2.source.SilenceMediaSource.access$300(r2)
                r8.timeUs = r2
                r8.addFlag(r1)
                long r0 = r6.positionBytes
                long r7 = (long) r7
                long r0 = r0 + r7
                r6.positionBytes = r0
                return r9
            L43:
                com.google.android.exoplayer2.Format r8 = com.google.android.exoplayer2.source.SilenceMediaSource.access$000()
                r7.format = r8
                r6.sentFormat = r1
                r6 = -5
                return r6
        }

        public void seekTo(long r7) {
                r6 = this;
                long r0 = com.google.android.exoplayer2.source.SilenceMediaSource.access$100(r7)
                r2 = 0
                long r4 = r6.durationBytes
                long r7 = com.google.android.exoplayer2.util.Util.constrainValue(r0, r2, r4)
                r6.positionBytes = r7
                return
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long r3) {
                r2 = this;
                long r0 = r2.positionBytes
                r2.seekTo(r3)
                long r2 = r2.positionBytes
                long r2 = r2 - r0
                byte[] r4 = com.google.android.exoplayer2.source.SilenceMediaSource.access$200()
                int r4 = r4.length
                long r0 = (long) r4
                long r2 = r2 / r0
                int r2 = (int) r2
                return r2
        }
    }

    static {
            r10 = 0
            r11 = 0
            r0 = 0
            java.lang.String r1 = "audio/raw"
            r2 = 0
            r3 = -1
            r4 = -1
            r5 = 2
            r6 = 44100(0xac44, float:6.1797E-41)
            r7 = 2
            r8 = 0
            r9 = 0
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            com.google.android.exoplayer2.source.SilenceMediaSource.FORMAT = r0
            r0 = 2
            int r0 = com.google.android.exoplayer2.util.Util.getPcmFrameSize(r0, r0)
            int r0 = r0 * 1024
            byte[] r0 = new byte[r0]
            com.google.android.exoplayer2.source.SilenceMediaSource.SILENCE_SAMPLE = r0
            return
    }

    public SilenceMediaSource(long r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            r2.durationUs = r3
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.Format access$000() {
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.source.SilenceMediaSource.FORMAT
            return r0
    }

    public static /* synthetic */ long access$100(long r0) {
            long r0 = getAudioByteCount(r0)
            return r0
    }

    public static /* synthetic */ byte[] access$200() {
            byte[] r0 = com.google.android.exoplayer2.source.SilenceMediaSource.SILENCE_SAMPLE
            return r0
    }

    public static /* synthetic */ long access$300(long r0) {
            long r0 = getAudioPositionUs(r0)
            return r0
    }

    private static long getAudioByteCount(long r2) {
            r0 = 44100(0xac44, double:2.17883E-319)
            long r2 = r2 * r0
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r2 / r0
            r0 = 2
            int r0 = com.google.android.exoplayer2.util.Util.getPcmFrameSize(r0, r0)
            long r0 = (long) r0
            long r0 = r0 * r2
            return r0
    }

    private static long getAudioPositionUs(long r2) {
            r0 = 2
            int r0 = com.google.android.exoplayer2.util.Util.getPcmFrameSize(r0, r0)
            long r0 = (long) r0
            long r2 = r2 / r0
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r2 * r0
            r0 = 44100(0xac44, double:2.17883E-319)
            long r2 = r2 / r0
            return r2
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1, com.google.android.exoplayer2.upstream.Allocator r2, long r3) {
            r0 = this;
            com.google.android.exoplayer2.source.SilenceMediaSource$SilenceMediaPeriod r1 = new com.google.android.exoplayer2.source.SilenceMediaSource$SilenceMediaPeriod
            long r2 = r0.durationUs
            r1.<init>(r2)
            return r1
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(com.google.android.exoplayer2.upstream.TransferListener r7) {
            r6 = this;
            com.google.android.exoplayer2.source.SinglePeriodTimeline r0 = new com.google.android.exoplayer2.source.SinglePeriodTimeline
            long r1 = r6.durationUs
            r4 = 0
            r5 = 0
            r3 = 1
            r0.<init>(r1, r3, r4, r5)
            r6.refreshSourceInfo(r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void releaseSourceInternal() {
            r0 = this;
            return
    }
}
