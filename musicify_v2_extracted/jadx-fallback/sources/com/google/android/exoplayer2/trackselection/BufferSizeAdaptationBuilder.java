package com.google.android.exoplayer2.trackselection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BufferSizeAdaptationBuilder {
    public static final int DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS = 5000;
    public static final int DEFAULT_BUFFER_FOR_PLAYBACK_MS = 2500;
    public static final int DEFAULT_HYSTERESIS_BUFFER_MS = 5000;
    public static final int DEFAULT_MAX_BUFFER_MS = 50000;
    public static final int DEFAULT_MIN_BUFFER_MS = 15000;
    public static final float DEFAULT_START_UP_BANDWIDTH_FRACTION = 0.7f;
    public static final int DEFAULT_START_UP_MIN_BUFFER_FOR_QUALITY_INCREASE_MS = 10000;
    private com.google.android.exoplayer2.upstream.DefaultAllocator allocator;
    private int bufferForPlaybackAfterRebufferMs;
    private int bufferForPlaybackMs;
    private boolean buildCalled;
    private com.google.android.exoplayer2.util.Clock clock;
    private com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.DynamicFormatFilter dynamicFormatFilter;
    private int hysteresisBufferMs;
    private int maxBufferMs;
    private int minBufferMs;
    private float startUpBandwidthFraction;
    private int startUpMinBufferForQualityIncreaseMs;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public class AnonymousClass1 implements com.google.android.exoplayer2.trackselection.TrackSelection.Factory {
        final /* synthetic */ com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder this$0;

        public AnonymousClass1(com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public static /* synthetic */ com.google.android.exoplayer2.trackselection.TrackSelection a(com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.AnonymousClass1 r0, com.google.android.exoplayer2.upstream.BandwidthMeter r1, com.google.android.exoplayer2.trackselection.TrackSelection.Definition r2) {
                com.google.android.exoplayer2.trackselection.TrackSelection r0 = r0.lambda$createTrackSelections$0(r1, r2)
                return r0
        }

        private /* synthetic */ com.google.android.exoplayer2.trackselection.TrackSelection lambda$createTrackSelections$0(com.google.android.exoplayer2.upstream.BandwidthMeter r13, com.google.android.exoplayer2.trackselection.TrackSelection.Definition r14) {
                r12 = this;
                com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder$BufferSizeAdaptiveTrackSelection r0 = new com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder$BufferSizeAdaptiveTrackSelection
                com.google.android.exoplayer2.source.TrackGroup r1 = r14.group
                int[] r2 = r14.tracks
                com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder r14 = r12.this$0
                int r4 = com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.access$000(r14)
                com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder r14 = r12.this$0
                int r5 = com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.access$100(r14)
                com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder r14 = r12.this$0
                int r6 = com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.access$200(r14)
                com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder r14 = r12.this$0
                float r7 = com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.access$300(r14)
                com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder r14 = r12.this$0
                int r8 = com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.access$400(r14)
                com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder r14 = r12.this$0
                com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder$DynamicFormatFilter r9 = com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.access$500(r14)
                com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder r12 = r12.this$0
                com.google.android.exoplayer2.util.Clock r10 = com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.access$600(r12)
                r11 = 0
                r3 = r13
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection.Factory
        public com.google.android.exoplayer2.trackselection.TrackSelection[] createTrackSelections(com.google.android.exoplayer2.trackselection.TrackSelection.Definition[] r2, com.google.android.exoplayer2.upstream.BandwidthMeter r3) {
                r1 = this;
                com.google.android.exoplayer2.trackselection.a r0 = new com.google.android.exoplayer2.trackselection.a
                r0.<init>(r1, r3)
                com.google.android.exoplayer2.trackselection.TrackSelection[] r1 = com.google.android.exoplayer2.trackselection.TrackSelectionUtil.createTrackSelectionsForDefinitions(r2, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class BufferSizeAdaptiveTrackSelection extends com.google.android.exoplayer2.trackselection.BaseTrackSelection {
        private static final int BITRATE_BLACKLISTED = -1;
        private final com.google.android.exoplayer2.upstream.BandwidthMeter bandwidthMeter;
        private final double bitrateToBufferFunctionIntercept;
        private final double bitrateToBufferFunctionSlope;
        private final com.google.android.exoplayer2.util.Clock clock;
        private final com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.DynamicFormatFilter dynamicFormatFilter;
        private final int[] formatBitrates;
        private final long hysteresisBufferUs;
        private boolean isInSteadyState;
        private final int maxBitrate;
        private final long maxBufferUs;
        private final int minBitrate;
        private final long minBufferUs;
        private float playbackSpeed;
        private int selectedIndex;
        private int selectionReason;
        private final float startUpBandwidthFraction;
        private final long startUpMinBufferForQualityIncreaseUs;

        private BufferSizeAdaptiveTrackSelection(com.google.android.exoplayer2.source.TrackGroup r1, int[] r2, com.google.android.exoplayer2.upstream.BandwidthMeter r3, int r4, int r5, int r6, float r7, int r8, com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.DynamicFormatFilter r9, com.google.android.exoplayer2.util.Clock r10) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.bandwidthMeter = r3
                long r1 = (long) r4
                long r1 = com.google.android.exoplayer2.C.msToUs(r1)
                r0.minBufferUs = r1
                long r3 = (long) r5
                long r3 = com.google.android.exoplayer2.C.msToUs(r3)
                r0.maxBufferUs = r3
                long r5 = (long) r6
                long r5 = com.google.android.exoplayer2.C.msToUs(r5)
                r0.hysteresisBufferUs = r5
                r0.startUpBandwidthFraction = r7
                long r7 = (long) r8
                long r7 = com.google.android.exoplayer2.C.msToUs(r7)
                r0.startUpMinBufferForQualityIncreaseUs = r7
                r0.dynamicFormatFilter = r9
                r0.clock = r10
                int r7 = r0.length
                int[] r7 = new int[r7]
                r0.formatBitrates = r7
                r7 = 0
                com.google.android.exoplayer2.Format r8 = r0.getFormat(r7)
                int r8 = r8.bitrate
                r0.maxBitrate = r8
                int r9 = r0.length
                int r9 = r9 + (-1)
                com.google.android.exoplayer2.Format r9 = r0.getFormat(r9)
                int r9 = r9.bitrate
                r0.minBitrate = r9
                r0.selectionReason = r7
                r7 = 1065353216(0x3f800000, float:1.0)
                r0.playbackSpeed = r7
                long r3 = r3 - r5
                long r3 = r3 - r1
                double r3 = (double) r3
                double r5 = (double) r8
                double r7 = (double) r9
                double r5 = r5 / r7
                double r5 = java.lang.Math.log(r5)
                double r3 = r3 / r5
                r0.bitrateToBufferFunctionSlope = r3
                double r1 = (double) r1
                double r5 = (double) r9
                double r5 = java.lang.Math.log(r5)
                double r5 = r5 * r3
                double r1 = r1 - r5
                r0.bitrateToBufferFunctionIntercept = r1
                return
        }

        public /* synthetic */ BufferSizeAdaptiveTrackSelection(com.google.android.exoplayer2.source.TrackGroup r1, int[] r2, com.google.android.exoplayer2.upstream.BandwidthMeter r3, int r4, int r5, int r6, float r7, int r8, com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.DynamicFormatFilter r9, com.google.android.exoplayer2.util.Clock r10, com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.AnonymousClass1 r11) {
                r0 = this;
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                return
        }

        private static long getCurrentPeriodBufferedDurationUs(long r2, long r4) {
                r0 = 0
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 < 0) goto L7
                return r4
            L7:
                long r2 = r2 + r4
                return r2
        }

        private long getTargetBufferForBitrateUs(int r5) {
                r4 = this;
                int r0 = r4.minBitrate
                if (r5 > r0) goto L7
                long r4 = r4.minBufferUs
                return r4
            L7:
                int r0 = r4.maxBitrate
                if (r5 < r0) goto L11
                long r0 = r4.maxBufferUs
                long r4 = r4.hysteresisBufferUs
                long r0 = r0 - r4
                return r0
            L11:
                double r0 = r4.bitrateToBufferFunctionSlope
                double r2 = (double) r5
                double r2 = java.lang.Math.log(r2)
                double r2 = r2 * r0
                double r4 = r4.bitrateToBufferFunctionIntercept
                double r2 = r2 + r4
                int r4 = (int) r2
                long r4 = (long) r4
                return r4
        }

        private boolean isOutsideHysteresis(long r4) {
                r3 = this;
                int[] r0 = r3.formatBitrates
                int r1 = r3.selectedIndex
                r0 = r0[r1]
                r1 = -1
                r2 = 1
                if (r0 != r1) goto Lb
                return r2
            Lb:
                long r0 = r3.getTargetBufferForBitrateUs(r0)
                long r4 = r4 - r0
                long r4 = java.lang.Math.abs(r4)
                long r0 = r3.hysteresisBufferUs
                int r3 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r3 <= 0) goto L1b
                return r2
            L1b:
                r3 = 0
                return r3
        }

        private int selectIdealIndexUsingBandwidth(boolean r7) {
                r6 = this;
                com.google.android.exoplayer2.upstream.BandwidthMeter r0 = r6.bandwidthMeter
                long r0 = r0.getBitrateEstimate()
                float r0 = (float) r0
                float r1 = r6.startUpBandwidthFraction
                float r0 = r0 * r1
                long r0 = (long) r0
                r2 = 0
                r3 = r2
            Ld:
                int[] r4 = r6.formatBitrates
                int r5 = r4.length
                if (r2 >= r5) goto L39
                r4 = r4[r2]
                r5 = -1
                if (r4 == r5) goto L36
                float r3 = (float) r4
                float r4 = r6.playbackSpeed
                float r3 = r3 * r4
                int r3 = java.lang.Math.round(r3)
                long r3 = (long) r3
                int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r3 > 0) goto L35
                com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder$DynamicFormatFilter r3 = r6.dynamicFormatFilter
                com.google.android.exoplayer2.Format r4 = r6.getFormat(r2)
                int[] r5 = r6.formatBitrates
                r5 = r5[r2]
                boolean r3 = r3.isFormatAllowed(r4, r5, r7)
                if (r3 == 0) goto L35
                return r2
            L35:
                r3 = r2
            L36:
                int r2 = r2 + 1
                goto Ld
            L39:
                return r3
        }

        private int selectIdealIndexUsingBufferSize(long r6) {
                r5 = this;
                r0 = 0
                r1 = r0
                r2 = r1
            L3:
                int[] r3 = r5.formatBitrates
                int r4 = r3.length
                if (r1 >= r4) goto L2a
                r3 = r3[r1]
                r4 = -1
                if (r3 == r4) goto L27
                long r2 = r5.getTargetBufferForBitrateUs(r3)
                int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r2 > 0) goto L26
                com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder$DynamicFormatFilter r2 = r5.dynamicFormatFilter
                com.google.android.exoplayer2.Format r3 = r5.getFormat(r1)
                int[] r4 = r5.formatBitrates
                r4 = r4[r1]
                boolean r2 = r2.isFormatAllowed(r3, r4, r0)
                if (r2 == 0) goto L26
                return r1
            L26:
                r2 = r1
            L27:
                int r1 = r1 + 1
                goto L3
            L2a:
                return r2
        }

        private void selectIndexStartUpPhase(long r6) {
                r5 = this;
                r0 = 0
                int r0 = r5.selectIdealIndexUsingBandwidth(r0)
                int r1 = r5.selectIdealIndexUsingBufferSize(r6)
                int r2 = r5.selectedIndex
                if (r1 > r2) goto L13
                r5.selectedIndex = r1
                r6 = 1
                r5.isInSteadyState = r6
                return
            L13:
                long r3 = r5.startUpMinBufferForQualityIncreaseUs
                int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r6 >= 0) goto L23
                if (r0 >= r2) goto L23
                int[] r6 = r5.formatBitrates
                r6 = r6[r2]
                r7 = -1
                if (r6 == r7) goto L23
                return
            L23:
                r5.selectedIndex = r0
                return
        }

        private void selectIndexSteadyState(long r2) {
                r1 = this;
                boolean r0 = r1.isOutsideHysteresis(r2)
                if (r0 == 0) goto Lc
                int r2 = r1.selectIdealIndexUsingBufferSize(r2)
                r1.selectedIndex = r2
            Lc:
                return
        }

        private void updateFormatBitrates(long r4) {
                r3 = this;
                r0 = 0
            L1:
                int r1 = r3.length
                if (r0 >= r1) goto L25
                r1 = -9223372036854775808
                int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r1 == 0) goto L18
                boolean r1 = r3.isBlacklisted(r0, r4)
                if (r1 != 0) goto L12
                goto L18
            L12:
                int[] r1 = r3.formatBitrates
                r2 = -1
                r1[r0] = r2
                goto L22
            L18:
                int[] r1 = r3.formatBitrates
                com.google.android.exoplayer2.Format r2 = r3.getFormat(r0)
                int r2 = r2.bitrate
                r1[r0] = r2
            L22:
                int r0 = r0 + 1
                goto L1
            L25:
                return
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public int getSelectedIndex() {
                r0 = this;
                int r0 = r0.selectedIndex
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public java.lang.Object getSelectionData() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public int getSelectionReason() {
                r0 = this;
                int r0 = r0.selectionReason
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public void onDiscontinuity() {
                r1 = this;
                r0 = 0
                r1.isInSteadyState = r0
                return
        }

        @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.TrackSelection
        public void onPlaybackSpeed(float r1) {
                r0 = this;
                r0.playbackSpeed = r1
                return
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public void updateSelectedTrack(long r1, long r3, long r5, java.util.List<? extends com.google.android.exoplayer2.source.chunk.MediaChunk> r7, com.google.android.exoplayer2.source.chunk.MediaChunkIterator[] r8, long r9) {
                r0 = this;
                com.google.android.exoplayer2.util.Clock r5 = r0.clock
                long r5 = r5.elapsedRealtime()
                r0.updateFormatBitrates(r5)
                int r5 = r0.selectionReason
                if (r5 != 0) goto L17
                r1 = 1
                r0.selectionReason = r1
                int r1 = r0.selectIdealIndexUsingBandwidth(r1)
                r0.selectedIndex = r1
                return
            L17:
                long r1 = getCurrentPeriodBufferedDurationUs(r1, r3)
                int r3 = r0.selectedIndex
                boolean r4 = r0.isInSteadyState
                if (r4 == 0) goto L25
                r0.selectIndexSteadyState(r1)
                goto L28
            L25:
                r0.selectIndexStartUpPhase(r1)
            L28:
                int r1 = r0.selectedIndex
                if (r1 == r3) goto L2f
                r1 = 3
                r0.selectionReason = r1
            L2f:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface DynamicFormatFilter {
        public static final com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.DynamicFormatFilter NO_FILTER = null;

        static {
                I.B0 r0 = new I.B0
                r0.<init>()
                com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.DynamicFormatFilter.NO_FILTER = r0
                return
        }

        static /* synthetic */ boolean a(com.google.android.exoplayer2.Format r0, int r1, boolean r2) {
                boolean r0 = lambda$static$0(r0, r1, r2)
                return r0
        }

        private static /* synthetic */ boolean lambda$static$0(com.google.android.exoplayer2.Format r0, int r1, boolean r2) {
                r0 = 1
                return r0
        }

        boolean isFormatAllowed(com.google.android.exoplayer2.Format r1, int r2, boolean r3);
    }

    public BufferSizeAdaptationBuilder() {
            r1 = this;
            r1.<init>()
            com.google.android.exoplayer2.util.Clock r0 = com.google.android.exoplayer2.util.Clock.DEFAULT
            r1.clock = r0
            r0 = 15000(0x3a98, float:2.102E-41)
            r1.minBufferMs = r0
            r0 = 50000(0xc350, float:7.0065E-41)
            r1.maxBufferMs = r0
            r0 = 2500(0x9c4, float:3.503E-42)
            r1.bufferForPlaybackMs = r0
            r0 = 5000(0x1388, float:7.006E-42)
            r1.bufferForPlaybackAfterRebufferMs = r0
            r1.hysteresisBufferMs = r0
            r0 = 1060320051(0x3f333333, float:0.7)
            r1.startUpBandwidthFraction = r0
            r0 = 10000(0x2710, float:1.4013E-41)
            r1.startUpMinBufferForQualityIncreaseMs = r0
            com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder$DynamicFormatFilter r0 = com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.DynamicFormatFilter.NO_FILTER
            r1.dynamicFormatFilter = r0
            return
    }

    public static /* synthetic */ int access$000(com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder r0) {
            int r0 = r0.minBufferMs
            return r0
    }

    public static /* synthetic */ int access$100(com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder r0) {
            int r0 = r0.maxBufferMs
            return r0
    }

    public static /* synthetic */ int access$200(com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder r0) {
            int r0 = r0.hysteresisBufferMs
            return r0
    }

    public static /* synthetic */ float access$300(com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder r0) {
            float r0 = r0.startUpBandwidthFraction
            return r0
    }

    public static /* synthetic */ int access$400(com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder r0) {
            int r0 = r0.startUpMinBufferForQualityIncreaseMs
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.DynamicFormatFilter access$500(com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder r0) {
            com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder$DynamicFormatFilter r0 = r0.dynamicFormatFilter
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.util.Clock access$600(com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder r0) {
            com.google.android.exoplayer2.util.Clock r0 = r0.clock
            return r0
    }

    public android.util.Pair<com.google.android.exoplayer2.trackselection.TrackSelection.Factory, com.google.android.exoplayer2.LoadControl> buildPlayerComponents() {
            r4 = this;
            int r0 = r4.hysteresisBufferMs
            int r1 = r4.maxBufferMs
            int r2 = r4.minBufferMs
            int r1 = r1 - r2
            r2 = 1
            if (r0 >= r1) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = 0
        Ld:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            boolean r0 = r4.buildCalled
            r0 = r0 ^ r2
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r4.buildCalled = r2
            com.google.android.exoplayer2.DefaultLoadControl$Builder r0 = new com.google.android.exoplayer2.DefaultLoadControl$Builder
            r0.<init>()
            r1 = 2147483647(0x7fffffff, float:NaN)
            com.google.android.exoplayer2.DefaultLoadControl$Builder r0 = r0.setTargetBufferBytes(r1)
            int r1 = r4.maxBufferMs
            int r2 = r4.bufferForPlaybackMs
            int r3 = r4.bufferForPlaybackAfterRebufferMs
            com.google.android.exoplayer2.DefaultLoadControl$Builder r0 = r0.setBufferDurationsMs(r1, r1, r2, r3)
            com.google.android.exoplayer2.upstream.DefaultAllocator r1 = r4.allocator
            if (r1 == 0) goto L35
            r0.setAllocator(r1)
        L35:
            com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder$1 r1 = new com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder$1
            r1.<init>(r4)
            com.google.android.exoplayer2.DefaultLoadControl r4 = r0.createDefaultLoadControl()
            android.util.Pair r4 = android.util.Pair.create(r1, r4)
            return r4
    }

    public com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder setAllocator(com.google.android.exoplayer2.upstream.DefaultAllocator r2) {
            r1 = this;
            boolean r0 = r1.buildCalled
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r1.allocator = r2
            return r1
    }

    public com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder setBufferDurationsMs(int r2, int r3, int r4, int r5) {
            r1 = this;
            boolean r0 = r1.buildCalled
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r1.minBufferMs = r2
            r1.maxBufferMs = r3
            r1.bufferForPlaybackMs = r4
            r1.bufferForPlaybackAfterRebufferMs = r5
            return r1
    }

    public com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder setClock(com.google.android.exoplayer2.util.Clock r2) {
            r1 = this;
            boolean r0 = r1.buildCalled
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r1.clock = r2
            return r1
    }

    public com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder setDynamicFormatFilter(com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder.DynamicFormatFilter r2) {
            r1 = this;
            boolean r0 = r1.buildCalled
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r1.dynamicFormatFilter = r2
            return r1
    }

    public com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder setHysteresisBufferMs(int r2) {
            r1 = this;
            boolean r0 = r1.buildCalled
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r1.hysteresisBufferMs = r2
            return r1
    }

    public com.google.android.exoplayer2.trackselection.BufferSizeAdaptationBuilder setStartUpTrackSelectionParameters(float r2, int r3) {
            r1 = this;
            boolean r0 = r1.buildCalled
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r1.startUpBandwidthFraction = r2
            r1.startUpMinBufferForQualityIncreaseMs = r3
            return r1
    }
}
