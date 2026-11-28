package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SampleQueue implements com.google.android.exoplayer2.extractor.TrackOutput {
    static final int SAMPLE_CAPACITY_INCREMENT = 1000;
    private int absoluteFirstIndex;
    private int capacity;
    private com.google.android.exoplayer2.extractor.TrackOutput.CryptoData[] cryptoDatas;
    private com.google.android.exoplayer2.drm.DrmSession<?> currentDrmSession;
    private com.google.android.exoplayer2.Format downstreamFormat;
    private final com.google.android.exoplayer2.drm.DrmSessionManager<?> drmSessionManager;
    private final com.google.android.exoplayer2.source.SampleQueue.SampleExtrasHolder extrasHolder;
    private int[] flags;
    private com.google.android.exoplayer2.Format[] formats;
    private boolean isLastSampleQueued;
    private long largestDiscardedTimestampUs;
    private long largestQueuedTimestampUs;
    private int length;
    private long[] offsets;
    private boolean pendingSplice;
    private boolean pendingUpstreamFormatAdjustment;
    private int readPosition;
    private int relativeFirstIndex;
    private final com.google.android.exoplayer2.source.SampleDataQueue sampleDataQueue;
    private long sampleOffsetUs;
    private int[] sizes;
    private int[] sourceIds;
    private long[] timesUs;
    private com.google.android.exoplayer2.Format unadjustedUpstreamFormat;
    private com.google.android.exoplayer2.Format upstreamCommittedFormat;
    private com.google.android.exoplayer2.Format upstreamFormat;
    private com.google.android.exoplayer2.source.SampleQueue.UpstreamFormatChangedListener upstreamFormatChangeListener;
    private boolean upstreamFormatRequired;
    private boolean upstreamKeyframeRequired;
    private int upstreamSourceId;

    /* JADX INFO: compiled from: MusicApp */
    public static final class SampleExtrasHolder {
        public com.google.android.exoplayer2.extractor.TrackOutput.CryptoData cryptoData;
        public long offset;
        public int size;

        public SampleExtrasHolder() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface UpstreamFormatChangedListener {
        void onUpstreamFormatChanged(com.google.android.exoplayer2.Format r1);
    }

    public SampleQueue(com.google.android.exoplayer2.upstream.Allocator r2, com.google.android.exoplayer2.drm.DrmSessionManager<?> r3) {
            r1 = this;
            r1.<init>()
            com.google.android.exoplayer2.source.SampleDataQueue r0 = new com.google.android.exoplayer2.source.SampleDataQueue
            r0.<init>(r2)
            r1.sampleDataQueue = r0
            r1.drmSessionManager = r3
            com.google.android.exoplayer2.source.SampleQueue$SampleExtrasHolder r2 = new com.google.android.exoplayer2.source.SampleQueue$SampleExtrasHolder
            r2.<init>()
            r1.extrasHolder = r2
            r2 = 1000(0x3e8, float:1.401E-42)
            r1.capacity = r2
            int[] r3 = new int[r2]
            r1.sourceIds = r3
            long[] r3 = new long[r2]
            r1.offsets = r3
            long[] r3 = new long[r2]
            r1.timesUs = r3
            int[] r3 = new int[r2]
            r1.flags = r3
            int[] r3 = new int[r2]
            r1.sizes = r3
            com.google.android.exoplayer2.extractor.TrackOutput$CryptoData[] r3 = new com.google.android.exoplayer2.extractor.TrackOutput.CryptoData[r2]
            r1.cryptoDatas = r3
            com.google.android.exoplayer2.Format[] r2 = new com.google.android.exoplayer2.Format[r2]
            r1.formats = r2
            r2 = -9223372036854775808
            r1.largestDiscardedTimestampUs = r2
            r1.largestQueuedTimestampUs = r2
            r2 = 1
            r1.upstreamFormatRequired = r2
            r1.upstreamKeyframeRequired = r2
            return
    }

    private synchronized boolean attemptSplice(long r8) {
            r7 = this;
            monitor-enter(r7)
            int r0 = r7.length     // Catch: java.lang.Throwable -> L10
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L12
            long r3 = r7.largestDiscardedTimestampUs     // Catch: java.lang.Throwable -> L10
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 <= 0) goto Le
            r1 = r2
        Le:
            monitor-exit(r7)
            return r1
        L10:
            r8 = move-exception
            goto L4b
        L12:
            long r3 = r7.largestDiscardedTimestampUs     // Catch: java.lang.Throwable -> L10
            int r0 = r7.readPosition     // Catch: java.lang.Throwable -> L10
            long r5 = r7.getLargestTimestamp(r0)     // Catch: java.lang.Throwable -> L10
            long r3 = java.lang.Math.max(r3, r5)     // Catch: java.lang.Throwable -> L10
            int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r0 < 0) goto L24
            monitor-exit(r7)
            return r1
        L24:
            int r0 = r7.length     // Catch: java.lang.Throwable -> L10
            int r1 = r0 + (-1)
            int r1 = r7.getRelativeIndex(r1)     // Catch: java.lang.Throwable -> L10
        L2c:
            int r3 = r7.readPosition     // Catch: java.lang.Throwable -> L10
            if (r0 <= r3) goto L43
            long[] r3 = r7.timesUs     // Catch: java.lang.Throwable -> L10
            r3 = r3[r1]     // Catch: java.lang.Throwable -> L10
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 < 0) goto L43
            int r0 = r0 + (-1)
            int r1 = r1 + (-1)
            r3 = -1
            if (r1 != r3) goto L2c
            int r1 = r7.capacity     // Catch: java.lang.Throwable -> L10
            int r1 = r1 - r2
            goto L2c
        L43:
            int r8 = r7.absoluteFirstIndex     // Catch: java.lang.Throwable -> L10
            int r8 = r8 + r0
            r7.discardUpstreamSampleMetadata(r8)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r7)
            return r2
        L4b:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L10
            throw r8
    }

    private synchronized void commitSample(long r6, int r8, long r9, int r11, com.google.android.exoplayer2.extractor.TrackOutput.CryptoData r12) {
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.upstreamKeyframeRequired     // Catch: java.lang.Throwable -> Lf
            r1 = 0
            if (r0 == 0) goto L12
            r0 = r8 & 1
            if (r0 != 0) goto Lc
            monitor-exit(r5)
            return
        Lc:
            r5.upstreamKeyframeRequired = r1     // Catch: java.lang.Throwable -> Lf
            goto L12
        Lf:
            r6 = move-exception
            goto Ld5
        L12:
            boolean r0 = r5.upstreamFormatRequired     // Catch: java.lang.Throwable -> Lf
            r2 = 1
            r0 = r0 ^ r2
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> Lf
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r0 & r8
            if (r0 == 0) goto L20
            r0 = r2
            goto L21
        L20:
            r0 = r1
        L21:
            r5.isLastSampleQueued = r0     // Catch: java.lang.Throwable -> Lf
            long r3 = r5.largestQueuedTimestampUs     // Catch: java.lang.Throwable -> Lf
            long r3 = java.lang.Math.max(r3, r6)     // Catch: java.lang.Throwable -> Lf
            r5.largestQueuedTimestampUs = r3     // Catch: java.lang.Throwable -> Lf
            int r0 = r5.length     // Catch: java.lang.Throwable -> Lf
            int r0 = r5.getRelativeIndex(r0)     // Catch: java.lang.Throwable -> Lf
            long[] r3 = r5.timesUs     // Catch: java.lang.Throwable -> Lf
            r3[r0] = r6     // Catch: java.lang.Throwable -> Lf
            long[] r6 = r5.offsets     // Catch: java.lang.Throwable -> Lf
            r6[r0] = r9     // Catch: java.lang.Throwable -> Lf
            int[] r7 = r5.sizes     // Catch: java.lang.Throwable -> Lf
            r7[r0] = r11     // Catch: java.lang.Throwable -> Lf
            int[] r7 = r5.flags     // Catch: java.lang.Throwable -> Lf
            r7[r0] = r8     // Catch: java.lang.Throwable -> Lf
            com.google.android.exoplayer2.extractor.TrackOutput$CryptoData[] r7 = r5.cryptoDatas     // Catch: java.lang.Throwable -> Lf
            r7[r0] = r12     // Catch: java.lang.Throwable -> Lf
            com.google.android.exoplayer2.Format[] r7 = r5.formats     // Catch: java.lang.Throwable -> Lf
            com.google.android.exoplayer2.Format r8 = r5.upstreamFormat     // Catch: java.lang.Throwable -> Lf
            r7[r0] = r8     // Catch: java.lang.Throwable -> Lf
            int[] r7 = r5.sourceIds     // Catch: java.lang.Throwable -> Lf
            int r9 = r5.upstreamSourceId     // Catch: java.lang.Throwable -> Lf
            r7[r0] = r9     // Catch: java.lang.Throwable -> Lf
            r5.upstreamCommittedFormat = r8     // Catch: java.lang.Throwable -> Lf
            int r7 = r5.length     // Catch: java.lang.Throwable -> Lf
            int r7 = r7 + r2
            r5.length = r7     // Catch: java.lang.Throwable -> Lf
            int r8 = r5.capacity     // Catch: java.lang.Throwable -> Lf
            if (r7 != r8) goto Ld3
            int r7 = r8 + 1000
            int[] r9 = new int[r7]     // Catch: java.lang.Throwable -> Lf
            long[] r10 = new long[r7]     // Catch: java.lang.Throwable -> Lf
            long[] r11 = new long[r7]     // Catch: java.lang.Throwable -> Lf
            int[] r12 = new int[r7]     // Catch: java.lang.Throwable -> Lf
            int[] r0 = new int[r7]     // Catch: java.lang.Throwable -> Lf
            com.google.android.exoplayer2.extractor.TrackOutput$CryptoData[] r2 = new com.google.android.exoplayer2.extractor.TrackOutput.CryptoData[r7]     // Catch: java.lang.Throwable -> Lf
            com.google.android.exoplayer2.Format[] r3 = new com.google.android.exoplayer2.Format[r7]     // Catch: java.lang.Throwable -> Lf
            int r4 = r5.relativeFirstIndex     // Catch: java.lang.Throwable -> Lf
            int r8 = r8 - r4
            java.lang.System.arraycopy(r6, r4, r10, r1, r8)     // Catch: java.lang.Throwable -> Lf
            long[] r6 = r5.timesUs     // Catch: java.lang.Throwable -> Lf
            int r4 = r5.relativeFirstIndex     // Catch: java.lang.Throwable -> Lf
            java.lang.System.arraycopy(r6, r4, r11, r1, r8)     // Catch: java.lang.Throwable -> Lf
            int[] r6 = r5.flags     // Catch: java.lang.Throwable -> Lf
            int r4 = r5.relativeFirstIndex     // Catch: java.lang.Throwable -> Lf
            java.lang.System.arraycopy(r6, r4, r12, r1, r8)     // Catch: java.lang.Throwable -> Lf
            int[] r6 = r5.sizes     // Catch: java.lang.Throwable -> Lf
            int r4 = r5.relativeFirstIndex     // Catch: java.lang.Throwable -> Lf
            java.lang.System.arraycopy(r6, r4, r0, r1, r8)     // Catch: java.lang.Throwable -> Lf
            com.google.android.exoplayer2.extractor.TrackOutput$CryptoData[] r6 = r5.cryptoDatas     // Catch: java.lang.Throwable -> Lf
            int r4 = r5.relativeFirstIndex     // Catch: java.lang.Throwable -> Lf
            java.lang.System.arraycopy(r6, r4, r2, r1, r8)     // Catch: java.lang.Throwable -> Lf
            com.google.android.exoplayer2.Format[] r6 = r5.formats     // Catch: java.lang.Throwable -> Lf
            int r4 = r5.relativeFirstIndex     // Catch: java.lang.Throwable -> Lf
            java.lang.System.arraycopy(r6, r4, r3, r1, r8)     // Catch: java.lang.Throwable -> Lf
            int[] r6 = r5.sourceIds     // Catch: java.lang.Throwable -> Lf
            int r4 = r5.relativeFirstIndex     // Catch: java.lang.Throwable -> Lf
            java.lang.System.arraycopy(r6, r4, r9, r1, r8)     // Catch: java.lang.Throwable -> Lf
            int r6 = r5.relativeFirstIndex     // Catch: java.lang.Throwable -> Lf
            long[] r4 = r5.offsets     // Catch: java.lang.Throwable -> Lf
            java.lang.System.arraycopy(r4, r1, r10, r8, r6)     // Catch: java.lang.Throwable -> Lf
            long[] r4 = r5.timesUs     // Catch: java.lang.Throwable -> Lf
            java.lang.System.arraycopy(r4, r1, r11, r8, r6)     // Catch: java.lang.Throwable -> Lf
            int[] r4 = r5.flags     // Catch: java.lang.Throwable -> Lf
            java.lang.System.arraycopy(r4, r1, r12, r8, r6)     // Catch: java.lang.Throwable -> Lf
            int[] r4 = r5.sizes     // Catch: java.lang.Throwable -> Lf
            java.lang.System.arraycopy(r4, r1, r0, r8, r6)     // Catch: java.lang.Throwable -> Lf
            com.google.android.exoplayer2.extractor.TrackOutput$CryptoData[] r4 = r5.cryptoDatas     // Catch: java.lang.Throwable -> Lf
            java.lang.System.arraycopy(r4, r1, r2, r8, r6)     // Catch: java.lang.Throwable -> Lf
            com.google.android.exoplayer2.Format[] r4 = r5.formats     // Catch: java.lang.Throwable -> Lf
            java.lang.System.arraycopy(r4, r1, r3, r8, r6)     // Catch: java.lang.Throwable -> Lf
            int[] r4 = r5.sourceIds     // Catch: java.lang.Throwable -> Lf
            java.lang.System.arraycopy(r4, r1, r9, r8, r6)     // Catch: java.lang.Throwable -> Lf
            r5.offsets = r10     // Catch: java.lang.Throwable -> Lf
            r5.timesUs = r11     // Catch: java.lang.Throwable -> Lf
            r5.flags = r12     // Catch: java.lang.Throwable -> Lf
            r5.sizes = r0     // Catch: java.lang.Throwable -> Lf
            r5.cryptoDatas = r2     // Catch: java.lang.Throwable -> Lf
            r5.formats = r3     // Catch: java.lang.Throwable -> Lf
            r5.sourceIds = r9     // Catch: java.lang.Throwable -> Lf
            r5.relativeFirstIndex = r1     // Catch: java.lang.Throwable -> Lf
            r5.capacity = r7     // Catch: java.lang.Throwable -> Lf
        Ld3:
            monitor-exit(r5)
            return
        Ld5:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lf
            throw r6
    }

    private synchronized long discardSampleMetadataTo(long r11, boolean r13, boolean r14) {
            r10 = this;
            monitor-enter(r10)
            int r0 = r10.length     // Catch: java.lang.Throwable -> L36
            r1 = -1
            if (r0 == 0) goto L11
            long[] r3 = r10.timesUs     // Catch: java.lang.Throwable -> L36
            int r5 = r10.relativeFirstIndex     // Catch: java.lang.Throwable -> L36
            r3 = r3[r5]     // Catch: java.lang.Throwable -> L36
            int r3 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r3 >= 0) goto L13
        L11:
            r4 = r10
            goto L39
        L13:
            if (r14 == 0) goto L1b
            int r14 = r10.readPosition     // Catch: java.lang.Throwable -> L20
            if (r14 == r0) goto L1b
            int r0 = r14 + 1
        L1b:
            r4 = r10
            r7 = r11
            r9 = r13
            r6 = r0
            goto L24
        L20:
            r0 = move-exception
            r11 = r0
            r4 = r10
            goto L3b
        L24:
            int r10 = r4.findSampleBefore(r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L33
            r11 = -1
            if (r10 != r11) goto L2d
            monitor-exit(r4)
            return r1
        L2d:
            long r10 = r4.discardSamples(r10)     // Catch: java.lang.Throwable -> L33
            monitor-exit(r4)
            return r10
        L33:
            r0 = move-exception
        L34:
            r11 = r0
            goto L3b
        L36:
            r0 = move-exception
            r4 = r10
            goto L34
        L39:
            monitor-exit(r4)
            return r1
        L3b:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L33
            throw r11
    }

    private synchronized long discardSampleMetadataToEnd() {
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.length     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L9
            monitor-exit(r2)
            r0 = -1
            return r0
        L9:
            long r0 = r2.discardSamples(r0)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)
            return r0
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }

    private long discardSamples(int r5) {
            r4 = this;
            long r0 = r4.largestDiscardedTimestampUs
            long r2 = r4.getLargestTimestamp(r5)
            long r0 = java.lang.Math.max(r0, r2)
            r4.largestDiscardedTimestampUs = r0
            int r0 = r4.length
            int r0 = r0 - r5
            r4.length = r0
            int r1 = r4.absoluteFirstIndex
            int r1 = r1 + r5
            r4.absoluteFirstIndex = r1
            int r1 = r4.relativeFirstIndex
            int r1 = r1 + r5
            r4.relativeFirstIndex = r1
            int r2 = r4.capacity
            if (r1 < r2) goto L22
            int r1 = r1 - r2
            r4.relativeFirstIndex = r1
        L22:
            int r1 = r4.readPosition
            int r1 = r1 - r5
            r4.readPosition = r1
            if (r1 >= 0) goto L2c
            r5 = 0
            r4.readPosition = r5
        L2c:
            if (r0 != 0) goto L41
            int r5 = r4.relativeFirstIndex
            if (r5 != 0) goto L33
            goto L34
        L33:
            r2 = r5
        L34:
            int r2 = r2 + (-1)
            long[] r5 = r4.offsets
            r0 = r5[r2]
            int[] r4 = r4.sizes
            r4 = r4[r2]
            long r4 = (long) r4
            long r0 = r0 + r4
            return r0
        L41:
            long[] r5 = r4.offsets
            int r4 = r4.relativeFirstIndex
            r4 = r5[r4]
            return r4
    }

    private long discardUpstreamSampleMetadata(int r8) {
            r7 = this;
            int r0 = r7.getWriteIndex()
            int r0 = r0 - r8
            r8 = 0
            r1 = 1
            if (r0 < 0) goto L12
            int r2 = r7.length
            int r3 = r7.readPosition
            int r2 = r2 - r3
            if (r0 > r2) goto L12
            r2 = r1
            goto L13
        L12:
            r2 = r8
        L13:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r2)
            int r2 = r7.length
            int r2 = r2 - r0
            r7.length = r2
            long r3 = r7.largestDiscardedTimestampUs
            long r5 = r7.getLargestTimestamp(r2)
            long r2 = java.lang.Math.max(r3, r5)
            r7.largestQueuedTimestampUs = r2
            if (r0 != 0) goto L2e
            boolean r0 = r7.isLastSampleQueued
            if (r0 == 0) goto L2e
            r8 = r1
        L2e:
            r7.isLastSampleQueued = r8
            int r8 = r7.length
            if (r8 == 0) goto L44
            int r8 = r8 - r1
            int r8 = r7.getRelativeIndex(r8)
            long[] r0 = r7.offsets
            r0 = r0[r8]
            int[] r7 = r7.sizes
            r7 = r7[r8]
            long r7 = (long) r7
            long r0 = r0 + r7
            return r0
        L44:
            r7 = 0
            return r7
    }

    private int findSampleBefore(int r6, int r7, long r8, boolean r10) {
            r5 = this;
            r0 = -1
            r1 = 0
            r2 = r1
        L3:
            if (r2 >= r7) goto L22
            long[] r3 = r5.timesUs
            r3 = r3[r6]
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 > 0) goto L22
            if (r10 == 0) goto L17
            int[] r3 = r5.flags
            r3 = r3[r6]
            r3 = r3 & 1
            if (r3 == 0) goto L18
        L17:
            r0 = r2
        L18:
            int r6 = r6 + 1
            int r3 = r5.capacity
            if (r6 != r3) goto L1f
            r6 = r1
        L1f:
            int r2 = r2 + 1
            goto L3
        L22:
            return r0
    }

    private long getLargestTimestamp(int r7) {
            r6 = this;
            r0 = -9223372036854775808
            if (r7 != 0) goto L5
            return r0
        L5:
            int r2 = r7 + (-1)
            int r2 = r6.getRelativeIndex(r2)
            r3 = 0
        Lc:
            if (r3 >= r7) goto L2b
            long[] r4 = r6.timesUs
            r4 = r4[r2]
            long r0 = java.lang.Math.max(r0, r4)
            int[] r4 = r6.flags
            r4 = r4[r2]
            r4 = r4 & 1
            if (r4 == 0) goto L1f
            return r0
        L1f:
            int r2 = r2 + (-1)
            r4 = -1
            if (r2 != r4) goto L28
            int r2 = r6.capacity
            int r2 = r2 + (-1)
        L28:
            int r3 = r3 + 1
            goto Lc
        L2b:
            return r0
    }

    private int getRelativeIndex(int r2) {
            r1 = this;
            int r0 = r1.relativeFirstIndex
            int r0 = r0 + r2
            int r1 = r1.capacity
            if (r0 >= r1) goto L8
            return r0
        L8:
            int r0 = r0 - r1
            return r0
    }

    private boolean hasNextSample() {
            r1 = this;
            int r0 = r1.readPosition
            int r1 = r1.length
            if (r0 == r1) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    private boolean mayReadSample(int r4) {
            r3 = this;
            com.google.android.exoplayer2.drm.DrmSessionManager<?> r0 = r3.drmSessionManager
            com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = com.google.android.exoplayer2.drm.DrmSessionManager.DUMMY
            r2 = 1
            if (r0 != r1) goto L8
            return r2
        L8:
            com.google.android.exoplayer2.drm.DrmSession<?> r0 = r3.currentDrmSession
            if (r0 == 0) goto L27
            int r0 = r0.getState()
            r1 = 4
            if (r0 == r1) goto L27
            int[] r0 = r3.flags
            r4 = r0[r4]
            r0 = 1073741824(0x40000000, float:2.0)
            r4 = r4 & r0
            if (r4 != 0) goto L25
            com.google.android.exoplayer2.drm.DrmSession<?> r3 = r3.currentDrmSession
            boolean r3 = r3.playClearSamplesWithoutKeys()
            if (r3 == 0) goto L25
            goto L27
        L25:
            r3 = 0
            return r3
        L27:
            return r2
    }

    private void onFormatResult(com.google.android.exoplayer2.Format r6, com.google.android.exoplayer2.FormatHolder r7) {
            r5 = this;
            r7.format = r6
            com.google.android.exoplayer2.Format r0 = r5.downstreamFormat
            r1 = 1
            if (r0 != 0) goto L9
            r2 = r1
            goto La
        L9:
            r2 = 0
        La:
            if (r2 == 0) goto Le
            r0 = 0
            goto L10
        Le:
            com.google.android.exoplayer2.drm.DrmInitData r0 = r0.drmInitData
        L10:
            r5.downstreamFormat = r6
            com.google.android.exoplayer2.drm.DrmSessionManager<?> r3 = r5.drmSessionManager
            com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> r4 = com.google.android.exoplayer2.drm.DrmSessionManager.DUMMY
            if (r3 != r4) goto L19
            goto L54
        L19:
            com.google.android.exoplayer2.drm.DrmInitData r3 = r6.drmInitData
            r7.includesDrmSession = r1
            com.google.android.exoplayer2.drm.DrmSession<?> r1 = r5.currentDrmSession
            r7.drmSession = r1
            if (r2 != 0) goto L2a
            boolean r0 = com.google.android.exoplayer2.util.Util.areEqual(r0, r3)
            if (r0 == 0) goto L2a
            goto L54
        L2a:
            com.google.android.exoplayer2.drm.DrmSession<?> r0 = r5.currentDrmSession
            android.os.Looper r1 = android.os.Looper.myLooper()
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            android.os.Looper r1 = (android.os.Looper) r1
            if (r3 == 0) goto L3f
            com.google.android.exoplayer2.drm.DrmSessionManager<?> r6 = r5.drmSessionManager
            com.google.android.exoplayer2.drm.DrmSession r6 = r6.acquireSession(r1, r3)
            goto L4b
        L3f:
            com.google.android.exoplayer2.drm.DrmSessionManager<?> r2 = r5.drmSessionManager
            java.lang.String r6 = r6.sampleMimeType
            int r6 = com.google.android.exoplayer2.util.MimeTypes.getTrackType(r6)
            com.google.android.exoplayer2.drm.DrmSession r6 = r2.acquirePlaceholderSession(r1, r6)
        L4b:
            r5.currentDrmSession = r6
            r7.drmSession = r6
            if (r0 == 0) goto L54
            r0.release()
        L54:
            return
    }

    private synchronized int readSampleMetadata(com.google.android.exoplayer2.FormatHolder r6, com.google.android.exoplayer2.decoder.DecoderInputBuffer r7, boolean r8, boolean r9, long r10, com.google.android.exoplayer2.source.SampleQueue.SampleExtrasHolder r12) {
            r5 = this;
            monitor-enter(r5)
            r0 = -1
        L2:
            boolean r1 = r5.hasNextSample()     // Catch: java.lang.Throwable -> L29
            if (r1 == 0) goto L2c
            int r0 = r5.readPosition     // Catch: java.lang.Throwable -> L29
            int r0 = r5.getRelativeIndex(r0)     // Catch: java.lang.Throwable -> L29
            long[] r2 = r5.timesUs     // Catch: java.lang.Throwable -> L29
            r2 = r2[r0]     // Catch: java.lang.Throwable -> L29
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r2 >= 0) goto L2c
            com.google.android.exoplayer2.Format[] r2 = r5.formats     // Catch: java.lang.Throwable -> L29
            r2 = r2[r0]     // Catch: java.lang.Throwable -> L29
            java.lang.String r2 = r2.sampleMimeType     // Catch: java.lang.Throwable -> L29
            boolean r2 = com.google.android.exoplayer2.util.MimeTypes.allSamplesAreSyncSamples(r2)     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L2c
            int r1 = r5.readPosition     // Catch: java.lang.Throwable -> L29
            int r1 = r1 + 1
            r5.readPosition = r1     // Catch: java.lang.Throwable -> L29
            goto L2
        L29:
            r6 = move-exception
            goto La9
        L2c:
            r2 = -3
            r3 = -5
            r4 = -4
            if (r1 != 0) goto L55
            if (r9 != 0) goto L4f
            boolean r9 = r5.isLastSampleQueued     // Catch: java.lang.Throwable -> L29
            if (r9 == 0) goto L38
            goto L4f
        L38:
            com.google.android.exoplayer2.Format r7 = r5.upstreamFormat     // Catch: java.lang.Throwable -> L29
            if (r7 == 0) goto L4d
            if (r8 != 0) goto L42
            com.google.android.exoplayer2.Format r8 = r5.downstreamFormat     // Catch: java.lang.Throwable -> L29
            if (r7 == r8) goto L4d
        L42:
            java.lang.Object r7 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r7)     // Catch: java.lang.Throwable -> L29
            com.google.android.exoplayer2.Format r7 = (com.google.android.exoplayer2.Format) r7     // Catch: java.lang.Throwable -> L29
            r5.onFormatResult(r7, r6)     // Catch: java.lang.Throwable -> L29
            monitor-exit(r5)
            return r3
        L4d:
            monitor-exit(r5)
            return r2
        L4f:
            r6 = 4
            r7.setFlags(r6)     // Catch: java.lang.Throwable -> L29
            monitor-exit(r5)
            return r4
        L55:
            if (r8 != 0) goto La0
            com.google.android.exoplayer2.Format[] r8 = r5.formats     // Catch: java.lang.Throwable -> L29
            r8 = r8[r0]     // Catch: java.lang.Throwable -> L29
            com.google.android.exoplayer2.Format r9 = r5.downstreamFormat     // Catch: java.lang.Throwable -> L29
            if (r8 == r9) goto L60
            goto La0
        L60:
            boolean r6 = r5.mayReadSample(r0)     // Catch: java.lang.Throwable -> L29
            if (r6 != 0) goto L68
            monitor-exit(r5)
            return r2
        L68:
            int[] r6 = r5.flags     // Catch: java.lang.Throwable -> L29
            r6 = r6[r0]     // Catch: java.lang.Throwable -> L29
            r7.setFlags(r6)     // Catch: java.lang.Throwable -> L29
            long[] r6 = r5.timesUs     // Catch: java.lang.Throwable -> L29
            r8 = r6[r0]     // Catch: java.lang.Throwable -> L29
            r7.timeUs = r8     // Catch: java.lang.Throwable -> L29
            int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r6 >= 0) goto L7e
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7.addFlag(r6)     // Catch: java.lang.Throwable -> L29
        L7e:
            boolean r6 = r7.isFlagsOnly()     // Catch: java.lang.Throwable -> L29
            if (r6 == 0) goto L86
            monitor-exit(r5)
            return r4
        L86:
            int[] r6 = r5.sizes     // Catch: java.lang.Throwable -> L29
            r6 = r6[r0]     // Catch: java.lang.Throwable -> L29
            r12.size = r6     // Catch: java.lang.Throwable -> L29
            long[] r6 = r5.offsets     // Catch: java.lang.Throwable -> L29
            r6 = r6[r0]     // Catch: java.lang.Throwable -> L29
            r12.offset = r6     // Catch: java.lang.Throwable -> L29
            com.google.android.exoplayer2.extractor.TrackOutput$CryptoData[] r6 = r5.cryptoDatas     // Catch: java.lang.Throwable -> L29
            r6 = r6[r0]     // Catch: java.lang.Throwable -> L29
            r12.cryptoData = r6     // Catch: java.lang.Throwable -> L29
            int r6 = r5.readPosition     // Catch: java.lang.Throwable -> L29
            int r6 = r6 + 1
            r5.readPosition = r6     // Catch: java.lang.Throwable -> L29
            monitor-exit(r5)
            return r4
        La0:
            com.google.android.exoplayer2.Format[] r7 = r5.formats     // Catch: java.lang.Throwable -> L29
            r7 = r7[r0]     // Catch: java.lang.Throwable -> L29
            r5.onFormatResult(r7, r6)     // Catch: java.lang.Throwable -> L29
            monitor-exit(r5)
            return r3
        La9:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L29
            throw r6
    }

    private void releaseDrmSessionReferences() {
            r1 = this;
            com.google.android.exoplayer2.drm.DrmSession<?> r0 = r1.currentDrmSession
            if (r0 == 0) goto Lc
            r0.release()
            r0 = 0
            r1.currentDrmSession = r0
            r1.downstreamFormat = r0
        Lc:
            return
    }

    private synchronized void rewind() {
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            r2.readPosition = r0     // Catch: java.lang.Throwable -> L1a
            com.google.android.exoplayer2.source.SampleDataQueue r0 = r2.sampleDataQueue     // Catch: java.lang.Throwable -> L1a
            r0.rewind()     // Catch: java.lang.Throwable -> L1a
            com.google.android.exoplayer2.Format r0 = r2.upstreamFormat     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.sampleMimeType     // Catch: java.lang.Throwable -> L1a
            int r0 = com.google.android.exoplayer2.util.MimeTypes.getTrackType(r0)     // Catch: java.lang.Throwable -> L1a
            r1 = 3
            if (r0 != r1) goto L1c
            r0 = 0
            r2.downstreamFormat = r0     // Catch: java.lang.Throwable -> L1a
            goto L1c
        L1a:
            r0 = move-exception
            goto L1e
        L1c:
            monitor-exit(r2)
            return
        L1e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            throw r0
    }

    private synchronized boolean setUpstreamFormat(com.google.android.exoplayer2.Format r4) {
            r3 = this;
            monitor-enter(r3)
            r0 = 0
            r1 = 1
            if (r4 != 0) goto Lb
            r3.upstreamFormatRequired = r1     // Catch: java.lang.Throwable -> L9
            monitor-exit(r3)
            return r0
        L9:
            r4 = move-exception
            goto L29
        Lb:
            r3.upstreamFormatRequired = r0     // Catch: java.lang.Throwable -> L9
            com.google.android.exoplayer2.Format r2 = r3.upstreamFormat     // Catch: java.lang.Throwable -> L9
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r4, r2)     // Catch: java.lang.Throwable -> L9
            if (r2 == 0) goto L17
            monitor-exit(r3)
            return r0
        L17:
            com.google.android.exoplayer2.Format r0 = r3.upstreamCommittedFormat     // Catch: java.lang.Throwable -> L9
            boolean r0 = com.google.android.exoplayer2.util.Util.areEqual(r4, r0)     // Catch: java.lang.Throwable -> L9
            if (r0 == 0) goto L25
            com.google.android.exoplayer2.Format r4 = r3.upstreamCommittedFormat     // Catch: java.lang.Throwable -> L9
            r3.upstreamFormat = r4     // Catch: java.lang.Throwable -> L9
            monitor-exit(r3)
            return r1
        L25:
            r3.upstreamFormat = r4     // Catch: java.lang.Throwable -> L9
            monitor-exit(r3)
            return r1
        L29:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L9
            throw r4
    }

    public final synchronized int advanceTo(long r9) {
            r8 = this;
            monitor-enter(r8)
            int r0 = r8.readPosition     // Catch: java.lang.Throwable -> L34
            int r2 = r8.getRelativeIndex(r0)     // Catch: java.lang.Throwable -> L34
            boolean r0 = r8.hasNextSample()     // Catch: java.lang.Throwable -> L34
            r7 = 0
            if (r0 == 0) goto L16
            long[] r0 = r8.timesUs     // Catch: java.lang.Throwable -> L34
            r0 = r0[r2]     // Catch: java.lang.Throwable -> L34
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 >= 0) goto L18
        L16:
            r1 = r8
            goto L37
        L18:
            int r0 = r8.length     // Catch: java.lang.Throwable -> L34
            int r1 = r8.readPosition     // Catch: java.lang.Throwable -> L34
            int r3 = r0 - r1
            r6 = 1
            r1 = r8
            r4 = r9
            int r8 = r1.findSampleBefore(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L31
            r9 = -1
            if (r8 != r9) goto L2a
            monitor-exit(r1)
            return r7
        L2a:
            int r9 = r1.readPosition     // Catch: java.lang.Throwable -> L31
            int r9 = r9 + r8
            r1.readPosition = r9     // Catch: java.lang.Throwable -> L31
            monitor-exit(r1)
            return r8
        L31:
            r0 = move-exception
        L32:
            r8 = r0
            goto L39
        L34:
            r0 = move-exception
            r1 = r8
            goto L32
        L37:
            monitor-exit(r1)
            return r7
        L39:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L31
            throw r8
    }

    public final synchronized int advanceToEnd() {
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.length     // Catch: java.lang.Throwable -> Lb
            int r1 = r2.readPosition     // Catch: java.lang.Throwable -> Lb
            int r1 = r0 - r1
            r2.readPosition = r0     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r2)
            return r1
        Lb:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    public synchronized long discardSampleMetadataToRead() {
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.readPosition     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L9
            monitor-exit(r2)
            r0 = -1
            return r0
        L9:
            long r0 = r2.discardSamples(r0)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)
            return r0
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }

    public final void discardTo(long r2, boolean r4, boolean r5) {
            r1 = this;
            com.google.android.exoplayer2.source.SampleDataQueue r0 = r1.sampleDataQueue
            long r1 = r1.discardSampleMetadataTo(r2, r4, r5)
            r0.discardDownstreamTo(r1)
            return
    }

    public final void discardToEnd() {
            r3 = this;
            com.google.android.exoplayer2.source.SampleDataQueue r0 = r3.sampleDataQueue
            long r1 = r3.discardSampleMetadataToEnd()
            r0.discardDownstreamTo(r1)
            return
    }

    public final void discardToRead() {
            r3 = this;
            com.google.android.exoplayer2.source.SampleDataQueue r0 = r3.sampleDataQueue
            long r1 = r3.discardSampleMetadataToRead()
            r0.discardDownstreamTo(r1)
            return
    }

    public final void discardUpstreamSamples(int r2) {
            r1 = this;
            com.google.android.exoplayer2.source.SampleDataQueue r0 = r1.sampleDataQueue
            long r1 = r1.discardUpstreamSampleMetadata(r2)
            r0.discardUpstreamSampleBytes(r1)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    public final void format(com.google.android.exoplayer2.Format r3) {
            r2 = this;
            com.google.android.exoplayer2.Format r0 = r2.getAdjustedUpstreamFormat(r3)
            r1 = 0
            r2.pendingUpstreamFormatAdjustment = r1
            r2.unadjustedUpstreamFormat = r3
            boolean r3 = r2.setUpstreamFormat(r0)
            com.google.android.exoplayer2.source.SampleQueue$UpstreamFormatChangedListener r2 = r2.upstreamFormatChangeListener
            if (r2 == 0) goto L16
            if (r3 == 0) goto L16
            r2.onUpstreamFormatChanged(r0)
        L16:
            return
    }

    public com.google.android.exoplayer2.Format getAdjustedUpstreamFormat(com.google.android.exoplayer2.Format r7) {
            r6 = this;
            long r0 = r6.sampleOffsetUs
            r2 = 0
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L19
            long r2 = r7.subsampleOffsetUs
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L19
            long r2 = r2 + r0
            com.google.android.exoplayer2.Format r6 = r7.copyWithSubsampleOffsetUs(r2)
            return r6
        L19:
            return r7
    }

    public final int getFirstIndex() {
            r0 = this;
            int r0 = r0.absoluteFirstIndex
            return r0
    }

    public final synchronized long getFirstTimestampUs() {
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.length     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L8
            r0 = -9223372036854775808
            goto Le
        L8:
            long[] r0 = r2.timesUs     // Catch: java.lang.Throwable -> L10
            int r1 = r2.relativeFirstIndex     // Catch: java.lang.Throwable -> L10
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L10
        Le:
            monitor-exit(r2)
            return r0
        L10:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
            throw r0
    }

    public final synchronized long getLargestQueuedTimestampUs() {
            r2 = this;
            monitor-enter(r2)
            long r0 = r2.largestQueuedTimestampUs     // Catch: java.lang.Throwable -> L5
            monitor-exit(r2)
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    public final int getReadIndex() {
            r1 = this;
            int r0 = r1.absoluteFirstIndex
            int r1 = r1.readPosition
            int r0 = r0 + r1
            return r0
    }

    public final synchronized com.google.android.exoplayer2.Format getUpstreamFormat() {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.upstreamFormatRequired     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto L7
            r0 = 0
            goto L9
        L7:
            com.google.android.exoplayer2.Format r0 = r1.upstreamFormat     // Catch: java.lang.Throwable -> Lb
        L9:
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    public final int getWriteIndex() {
            r1 = this;
            int r0 = r1.absoluteFirstIndex
            int r1 = r1.length
            int r0 = r0 + r1
            return r0
    }

    public final void invalidateUpstreamFormatAdjustment() {
            r1 = this;
            r0 = 1
            r1.pendingUpstreamFormatAdjustment = r0
            return
    }

    public final synchronized boolean isLastSampleQueued() {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.isLastSampleQueued     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    public synchronized boolean isReady(boolean r4) {
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.hasNextSample()     // Catch: java.lang.Throwable -> L17
            r1 = 1
            if (r0 != 0) goto L1c
            if (r4 != 0) goto L1a
            boolean r4 = r3.isLastSampleQueued     // Catch: java.lang.Throwable -> L17
            if (r4 != 0) goto L1a
            com.google.android.exoplayer2.Format r4 = r3.upstreamFormat     // Catch: java.lang.Throwable -> L17
            if (r4 == 0) goto L19
            com.google.android.exoplayer2.Format r0 = r3.downstreamFormat     // Catch: java.lang.Throwable -> L17
            if (r4 == r0) goto L19
            goto L1a
        L17:
            r4 = move-exception
            goto L32
        L19:
            r1 = 0
        L1a:
            monitor-exit(r3)
            return r1
        L1c:
            int r4 = r3.readPosition     // Catch: java.lang.Throwable -> L17
            int r4 = r3.getRelativeIndex(r4)     // Catch: java.lang.Throwable -> L17
            com.google.android.exoplayer2.Format[] r0 = r3.formats     // Catch: java.lang.Throwable -> L17
            r0 = r0[r4]     // Catch: java.lang.Throwable -> L17
            com.google.android.exoplayer2.Format r2 = r3.downstreamFormat     // Catch: java.lang.Throwable -> L17
            if (r0 == r2) goto L2c
            monitor-exit(r3)
            return r1
        L2c:
            boolean r4 = r3.mayReadSample(r4)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r3)
            return r4
        L32:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            throw r4
    }

    public void maybeThrowError() throws java.io.IOException {
            r2 = this;
            com.google.android.exoplayer2.drm.DrmSession<?> r0 = r2.currentDrmSession
            if (r0 == 0) goto L19
            int r0 = r0.getState()
            r1 = 1
            if (r0 == r1) goto Lc
            goto L19
        Lc:
            com.google.android.exoplayer2.drm.DrmSession<?> r2 = r2.currentDrmSession
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r2 = r2.getError()
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r2 = (com.google.android.exoplayer2.drm.DrmSession.DrmSessionException) r2
            throw r2
        L19:
            return
    }

    public final synchronized int peekSourceId() {
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.readPosition     // Catch: java.lang.Throwable -> L12
            int r0 = r2.getRelativeIndex(r0)     // Catch: java.lang.Throwable -> L12
            boolean r1 = r2.hasNextSample()     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L14
            int[] r1 = r2.sourceIds     // Catch: java.lang.Throwable -> L12
            r0 = r1[r0]     // Catch: java.lang.Throwable -> L12
            goto L16
        L12:
            r0 = move-exception
            goto L18
        L14:
            int r0 = r2.upstreamSourceId     // Catch: java.lang.Throwable -> L12
        L16:
            monitor-exit(r2)
            return r0
        L18:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r0
    }

    public void preRelease() {
            r0 = this;
            r0.discardToEnd()
            r0.releaseDrmSessionReferences()
            return
    }

    public int read(com.google.android.exoplayer2.FormatHolder r9, com.google.android.exoplayer2.decoder.DecoderInputBuffer r10, boolean r11, boolean r12, long r13) {
            r8 = this;
            com.google.android.exoplayer2.source.SampleQueue$SampleExtrasHolder r7 = r8.extrasHolder
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            int r8 = r0.readSampleMetadata(r1, r2, r3, r4, r5, r7)
            r9 = -4
            if (r8 != r9) goto L22
            boolean r9 = r2.isEndOfStream()
            if (r9 != 0) goto L22
            boolean r9 = r2.isFlagsOnly()
            if (r9 != 0) goto L22
            com.google.android.exoplayer2.source.SampleDataQueue r9 = r0.sampleDataQueue
            com.google.android.exoplayer2.source.SampleQueue$SampleExtrasHolder r10 = r0.extrasHolder
            r9.readToBuffer(r2, r10)
        L22:
            return r8
    }

    public void release() {
            r1 = this;
            r0 = 1
            r1.reset(r0)
            r1.releaseDrmSessionReferences()
            return
    }

    public final void reset() {
            r1 = this;
            r0 = 0
            r1.reset(r0)
            return
    }

    public void reset(boolean r5) {
            r4 = this;
            com.google.android.exoplayer2.source.SampleDataQueue r0 = r4.sampleDataQueue
            r0.reset()
            r0 = 0
            r4.length = r0
            r4.absoluteFirstIndex = r0
            r4.relativeFirstIndex = r0
            r4.readPosition = r0
            r1 = 1
            r4.upstreamKeyframeRequired = r1
            r2 = -9223372036854775808
            r4.largestDiscardedTimestampUs = r2
            r4.largestQueuedTimestampUs = r2
            r4.isLastSampleQueued = r0
            r0 = 0
            r4.upstreamCommittedFormat = r0
            if (r5 == 0) goto L24
            r4.unadjustedUpstreamFormat = r0
            r4.upstreamFormat = r0
            r4.upstreamFormatRequired = r1
        L24:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    public final int sampleData(com.google.android.exoplayer2.extractor.ExtractorInput r1, int r2, boolean r3) throws java.io.IOException, java.lang.InterruptedException {
            r0 = this;
            com.google.android.exoplayer2.source.SampleDataQueue r0 = r0.sampleDataQueue
            int r0 = r0.sampleData(r1, r2, r3)
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    public final void sampleData(com.google.android.exoplayer2.util.ParsableByteArray r1, int r2) {
            r0 = this;
            com.google.android.exoplayer2.source.SampleDataQueue r0 = r0.sampleDataQueue
            r0.sampleData(r1, r2)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    public final void sampleMetadata(long r10, int r12, int r13, int r14, com.google.android.exoplayer2.extractor.TrackOutput.CryptoData r15) {
            r9 = this;
            boolean r1 = r9.pendingUpstreamFormatAdjustment
            if (r1 == 0) goto L9
            com.google.android.exoplayer2.Format r1 = r9.unadjustedUpstreamFormat
            r9.format(r1)
        L9:
            long r1 = r9.sampleOffsetUs
            long r1 = r1 + r10
            boolean r3 = r9.pendingSplice
            if (r3 == 0) goto L20
            r3 = r12 & 1
            if (r3 == 0) goto L1f
            boolean r3 = r9.attemptSplice(r1)
            if (r3 != 0) goto L1b
            goto L1f
        L1b:
            r3 = 0
            r9.pendingSplice = r3
            goto L20
        L1f:
            return
        L20:
            com.google.android.exoplayer2.source.SampleDataQueue r3 = r9.sampleDataQueue
            long r3 = r3.getTotalBytesWritten()
            long r7 = (long) r13
            long r3 = r3 - r7
            long r7 = (long) r14
            long r4 = r3 - r7
            r0 = r9
            r3 = r12
            r6 = r13
            r7 = r15
            r0.commitSample(r1, r3, r4, r6, r7)
            return
    }

    public final synchronized boolean seekTo(int r3) {
            r2 = this;
            monitor-enter(r2)
            r2.rewind()     // Catch: java.lang.Throwable -> L14
            int r0 = r2.absoluteFirstIndex     // Catch: java.lang.Throwable -> L14
            if (r3 < r0) goto L16
            int r1 = r2.length     // Catch: java.lang.Throwable -> L14
            int r1 = r1 + r0
            if (r3 <= r1) goto Le
            goto L16
        Le:
            int r3 = r3 - r0
            r2.readPosition = r3     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)
            r2 = 1
            return r2
        L14:
            r3 = move-exception
            goto L19
        L16:
            monitor-exit(r2)
            r2 = 0
            return r2
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r3
    }

    public final synchronized boolean seekTo(long r9, boolean r11) {
            r8 = this;
            monitor-enter(r8)
            r8.rewind()     // Catch: java.lang.Throwable -> L40
            int r0 = r8.readPosition     // Catch: java.lang.Throwable -> L40
            int r2 = r8.getRelativeIndex(r0)     // Catch: java.lang.Throwable -> L40
            boolean r0 = r8.hasNextSample()     // Catch: java.lang.Throwable -> L40
            r7 = 0
            if (r0 == 0) goto L21
            long[] r0 = r8.timesUs     // Catch: java.lang.Throwable -> L40
            r0 = r0[r2]     // Catch: java.lang.Throwable -> L40
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 < 0) goto L21
            long r0 = r8.largestQueuedTimestampUs     // Catch: java.lang.Throwable -> L40
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L23
            if (r11 != 0) goto L23
        L21:
            r1 = r8
            goto L43
        L23:
            int r11 = r8.length     // Catch: java.lang.Throwable -> L40
            int r0 = r8.readPosition     // Catch: java.lang.Throwable -> L40
            int r3 = r11 - r0
            r6 = 1
            r1 = r8
            r4 = r9
            int r8 = r1.findSampleBefore(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L3d
            r9 = -1
            if (r8 != r9) goto L35
            monitor-exit(r1)
            return r7
        L35:
            int r9 = r1.readPosition     // Catch: java.lang.Throwable -> L3d
            int r9 = r9 + r8
            r1.readPosition = r9     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r1)
            r8 = 1
            return r8
        L3d:
            r0 = move-exception
        L3e:
            r8 = r0
            goto L45
        L40:
            r0 = move-exception
            r1 = r8
            goto L3e
        L43:
            monitor-exit(r1)
            return r7
        L45:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3d
            throw r8
    }

    public final void setSampleOffsetUs(long r3) {
            r2 = this;
            long r0 = r2.sampleOffsetUs
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 == 0) goto Lb
            r2.sampleOffsetUs = r3
            r2.invalidateUpstreamFormatAdjustment()
        Lb:
            return
    }

    public final void setUpstreamFormatChangeListener(com.google.android.exoplayer2.source.SampleQueue.UpstreamFormatChangedListener r1) {
            r0 = this;
            r0.upstreamFormatChangeListener = r1
            return
    }

    public final void sourceId(int r1) {
            r0 = this;
            r0.upstreamSourceId = r1
            return
    }

    public final void splice() {
            r1 = this;
            r0 = 1
            r1.pendingSplice = r0
            return
    }
}
