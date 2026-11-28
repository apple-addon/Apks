package com.google.android.exoplayer2.trackselection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class AdaptiveTrackSelection extends com.google.android.exoplayer2.trackselection.BaseTrackSelection {
    public static final float DEFAULT_BANDWIDTH_FRACTION = 0.7f;
    public static final float DEFAULT_BUFFERED_FRACTION_TO_LIVE_EDGE_FOR_QUALITY_INCREASE = 0.75f;
    public static final int DEFAULT_MAX_DURATION_FOR_QUALITY_DECREASE_MS = 25000;
    public static final int DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS = 10000;
    public static final int DEFAULT_MIN_DURATION_TO_RETAIN_AFTER_DISCARD_MS = 25000;
    public static final long DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS = 2000;
    private static java.lang.String TAG = "AdaptiveTrackSelection";
    private static boolean useExperimental = false;
    private final com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection.BandwidthProvider bandwidthProvider;
    private final float bufferedFractionToLiveEdgeForQualityIncrease;
    private final com.google.android.exoplayer2.util.Clock clock;
    private long lastBufferEvaluationMs;
    private final long maxDurationForQualityDecreaseUs;
    private final long minDurationForQualityIncreaseUs;
    private final long minDurationToRetainAfterDiscardUs;
    private final long minTimeBetweenBufferReevaluationMs;
    private float playbackSpeed;
    private int reason;
    private int selectedIndex;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface BandwidthProvider {
        long getAllocatedBandwidth();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class DefaultBandwidthProvider implements com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection.BandwidthProvider {
        private long[][] allocationCheckpoints;
        private final float bandwidthFraction;
        private final com.google.android.exoplayer2.upstream.BandwidthMeter bandwidthMeter;
        private final long reservedBandwidth;

        public DefaultBandwidthProvider(com.google.android.exoplayer2.upstream.BandwidthMeter r1, float r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.bandwidthMeter = r1
                r0.bandwidthFraction = r2
                r0.reservedBandwidth = r3
                return
        }

        public void experimental_setBandwidthAllocationCheckpoints(long[][] r3) {
                r2 = this;
                int r0 = r3.length
                r1 = 2
                if (r0 < r1) goto L6
                r0 = 1
                goto L7
            L6:
                r0 = 0
            L7:
                com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
                r2.allocationCheckpoints = r3
                return
        }

        @Override // com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection.BandwidthProvider
        public long getAllocatedBandwidth() {
                r9 = this;
                com.google.android.exoplayer2.upstream.BandwidthMeter r0 = r9.bandwidthMeter
                long r0 = r0.getBitrateEstimate()
                float r0 = (float) r0
                float r1 = r9.bandwidthFraction
                float r0 = r0 * r1
                long r0 = (long) r0
                long r2 = r9.reservedBandwidth
                long r0 = r0 - r2
                r2 = 0
                long r0 = java.lang.Math.max(r2, r0)
                long[][] r2 = r9.allocationCheckpoints
                if (r2 != 0) goto L19
                return r0
            L19:
                r2 = 1
                r3 = r2
            L1b:
                long[][] r4 = r9.allocationCheckpoints
                int r5 = r4.length
                int r5 = r5 - r2
                r6 = 0
                if (r3 >= r5) goto L2d
                r5 = r4[r3]
                r7 = r5[r6]
                int r5 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                if (r5 >= 0) goto L2d
                int r3 = r3 + 1
                goto L1b
            L2d:
                int r9 = r3 + (-1)
                r9 = r4[r9]
                r3 = r4[r3]
                r4 = r9[r6]
                long r0 = r0 - r4
                float r0 = (float) r0
                r6 = r3[r6]
                long r6 = r6 - r4
                float r1 = (float) r6
                float r0 = r0 / r1
                r4 = r9[r2]
                r1 = r3[r2]
                long r1 = r1 - r4
                float r9 = (float) r1
                float r0 = r0 * r9
                long r0 = (long) r0
                long r4 = r4 + r0
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Factory implements com.google.android.exoplayer2.trackselection.TrackSelection.Factory {
        private final float bandwidthFraction;
        private final com.google.android.exoplayer2.upstream.BandwidthMeter bandwidthMeter;
        private final float bufferedFractionToLiveEdgeForQualityIncrease;
        private final com.google.android.exoplayer2.util.Clock clock;
        private final int maxDurationForQualityDecreaseMs;
        private final int minDurationForQualityIncreaseMs;
        private final int minDurationToRetainAfterDiscardMs;
        private final long minTimeBetweenBufferReevaluationMs;

        public Factory() {
                r9 = this;
                r6 = 2000(0x7d0, double:9.88E-321)
                com.google.android.exoplayer2.util.Clock r8 = com.google.android.exoplayer2.util.Clock.DEFAULT
                r1 = 10000(0x2710, float:1.4013E-41)
                r2 = 25000(0x61a8, float:3.5032E-41)
                r3 = 25000(0x61a8, float:3.5032E-41)
                r4 = 1060320051(0x3f333333, float:0.7)
                r5 = 1061158912(0x3f400000, float:0.75)
                r0 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6, r8)
                return
        }

        public Factory(int r10, int r11, int r12, float r13) {
                r9 = this;
                r6 = 2000(0x7d0, double:9.88E-321)
                com.google.android.exoplayer2.util.Clock r8 = com.google.android.exoplayer2.util.Clock.DEFAULT
                r5 = 1061158912(0x3f400000, float:0.75)
                r0 = r9
                r1 = r10
                r2 = r11
                r3 = r12
                r4 = r13
                r0.<init>(r1, r2, r3, r4, r5, r6, r8)
                return
        }

        public Factory(int r11, int r12, int r13, float r14, float r15, long r16, com.google.android.exoplayer2.util.Clock r18) {
                r10 = this;
                r1 = 0
                r0 = r10
                r2 = r11
                r3 = r12
                r4 = r13
                r5 = r14
                r6 = r15
                r7 = r16
                r9 = r18
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9)
                return
        }

        @java.lang.Deprecated
        public Factory(com.google.android.exoplayer2.upstream.BandwidthMeter r11) {
                r10 = this;
                r7 = 2000(0x7d0, double:9.88E-321)
                com.google.android.exoplayer2.util.Clock r9 = com.google.android.exoplayer2.util.Clock.DEFAULT
                r2 = 10000(0x2710, float:1.4013E-41)
                r3 = 25000(0x61a8, float:3.5032E-41)
                r4 = 25000(0x61a8, float:3.5032E-41)
                r5 = 1060320051(0x3f333333, float:0.7)
                r6 = 1061158912(0x3f400000, float:0.75)
                r0 = r10
                r1 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9)
                return
        }

        @java.lang.Deprecated
        public Factory(com.google.android.exoplayer2.upstream.BandwidthMeter r11, int r12, int r13, int r14, float r15) {
                r10 = this;
                r7 = 2000(0x7d0, double:9.88E-321)
                com.google.android.exoplayer2.util.Clock r9 = com.google.android.exoplayer2.util.Clock.DEFAULT
                r6 = 1061158912(0x3f400000, float:0.75)
                r0 = r10
                r1 = r11
                r2 = r12
                r3 = r13
                r4 = r14
                r5 = r15
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9)
                return
        }

        @java.lang.Deprecated
        public Factory(com.google.android.exoplayer2.upstream.BandwidthMeter r1, int r2, int r3, int r4, float r5, float r6, long r7, com.google.android.exoplayer2.util.Clock r9) {
                r0 = this;
                r0.<init>()
                r0.bandwidthMeter = r1
                r0.minDurationForQualityIncreaseMs = r2
                r0.maxDurationForQualityDecreaseMs = r3
                r0.minDurationToRetainAfterDiscardMs = r4
                r0.bandwidthFraction = r5
                r0.bufferedFractionToLiveEdgeForQualityIncrease = r6
                r0.minTimeBetweenBufferReevaluationMs = r7
                r0.clock = r9
                return
        }

        public com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection createAdaptiveTrackSelection(com.google.android.exoplayer2.source.TrackGroup r16, com.google.android.exoplayer2.upstream.BandwidthMeter r17, int[] r18, int r19) {
                r15 = this;
                com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection r0 = new com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection
                com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$DefaultBandwidthProvider r3 = new com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$DefaultBandwidthProvider
                float r1 = r15.bandwidthFraction
                r2 = r19
                long r4 = (long) r2
                r2 = r17
                r3.<init>(r2, r1, r4)
                int r1 = r15.minDurationForQualityIncreaseMs
                long r4 = (long) r1
                int r1 = r15.maxDurationForQualityDecreaseMs
                long r6 = (long) r1
                int r1 = r15.minDurationToRetainAfterDiscardMs
                long r8 = (long) r1
                float r10 = r15.bufferedFractionToLiveEdgeForQualityIncrease
                long r11 = r15.minTimeBetweenBufferReevaluationMs
                com.google.android.exoplayer2.util.Clock r13 = r15.clock
                r14 = 0
                r1 = r16
                r2 = r18
                r0.<init>(r1, r2, r3, r4, r6, r8, r10, r11, r13, r14)
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection.Factory
        public final com.google.android.exoplayer2.trackselection.TrackSelection[] createTrackSelections(com.google.android.exoplayer2.trackselection.TrackSelection.Definition[] r11, com.google.android.exoplayer2.upstream.BandwidthMeter r12) {
                r10 = this;
                com.google.android.exoplayer2.upstream.BandwidthMeter r0 = r10.bandwidthMeter
                if (r0 == 0) goto L5
                r12 = r0
            L5:
                int r0 = r11.length
                com.google.android.exoplayer2.trackselection.TrackSelection[] r0 = new com.google.android.exoplayer2.trackselection.TrackSelection[r0]
                r1 = 0
                r2 = r1
                r3 = r2
            Lb:
                int r4 = r11.length
                r5 = 1
                if (r2 >= r4) goto L3a
                r4 = r11[r2]
                if (r4 == 0) goto L37
                int[] r6 = r4.tracks
                int r7 = r6.length
                if (r7 != r5) goto L37
                com.google.android.exoplayer2.trackselection.FixedTrackSelection r5 = new com.google.android.exoplayer2.trackselection.FixedTrackSelection
                com.google.android.exoplayer2.source.TrackGroup r7 = r4.group
                r6 = r6[r1]
                int r8 = r4.reason
                java.lang.Object r9 = r4.data
                r5.<init>(r7, r6, r8, r9)
                r0[r2] = r5
                com.google.android.exoplayer2.source.TrackGroup r5 = r4.group
                int[] r4 = r4.tracks
                r4 = r4[r1]
                com.google.android.exoplayer2.Format r4 = r5.getFormat(r4)
                int r4 = r4.bitrate
                r5 = -1
                if (r4 == r5) goto L37
                int r3 = r3 + r4
            L37:
                int r2 = r2 + 1
                goto Lb
            L3a:
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r4 = r1
            L40:
                int r6 = r11.length
                if (r4 >= r6) goto L5a
                r6 = r11[r4]
                if (r6 == 0) goto L57
                int[] r7 = r6.tracks
                int r8 = r7.length
                if (r8 <= r5) goto L57
                com.google.android.exoplayer2.source.TrackGroup r6 = r6.group
                com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection r6 = r10.createAdaptiveTrackSelection(r6, r12, r7, r3)
                r2.add(r6)
                r0[r4] = r6
            L57:
                int r4 = r4 + 1
                goto L40
            L5a:
                int r10 = r2.size()
                if (r10 <= r5) goto Lb1
                int r10 = r2.size()
                long[][] r10 = new long[r10][]
                r11 = r1
            L67:
                int r12 = r2.size()
                if (r11 >= r12) goto L99
                java.lang.Object r12 = r2.get(r11)
                com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection r12 = (com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection) r12
                int r3 = r12.length()
                long[] r3 = new long[r3]
                r10[r11] = r3
                r3 = r1
            L7c:
                int r4 = r12.length()
                if (r3 >= r4) goto L96
                r4 = r10[r11]
                int r6 = r12.length()
                int r6 = r6 - r3
                int r6 = r6 - r5
                com.google.android.exoplayer2.Format r6 = r12.getFormat(r6)
                int r6 = r6.bitrate
                long r6 = (long) r6
                r4[r3] = r6
                int r3 = r3 + 1
                goto L7c
            L96:
                int r11 = r11 + 1
                goto L67
            L99:
                long[][][] r10 = com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection.access$000(r10)
            L9d:
                int r11 = r2.size()
                if (r1 >= r11) goto Lb1
                java.lang.Object r11 = r2.get(r1)
                com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection r11 = (com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection) r11
                r12 = r10[r1]
                r11.experimental_setBandwidthAllocationCheckpoints(r12)
                int r1 = r1 + 1
                goto L9d
            Lb1:
                return r0
        }
    }

    private AdaptiveTrackSelection(com.google.android.exoplayer2.source.TrackGroup r1, int[] r2, com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection.BandwidthProvider r3, long r4, long r6, long r8, float r10, long r11, com.google.android.exoplayer2.util.Clock r13) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.bandwidthProvider = r3
            r1 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 * r1
            r0.minDurationForQualityIncreaseUs = r4
            long r6 = r6 * r1
            r0.maxDurationForQualityDecreaseUs = r6
            long r8 = r8 * r1
            r0.minDurationToRetainAfterDiscardUs = r8
            r0.bufferedFractionToLiveEdgeForQualityIncrease = r10
            r0.minTimeBetweenBufferReevaluationMs = r11
            r0.clock = r13
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.playbackSpeed = r1
            r1 = 0
            r0.reason = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.lastBufferEvaluationMs = r1
            return
    }

    public /* synthetic */ AdaptiveTrackSelection(com.google.android.exoplayer2.source.TrackGroup r1, int[] r2, com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection.BandwidthProvider r3, long r4, long r6, long r8, float r10, long r11, com.google.android.exoplayer2.util.Clock r13, com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection.AnonymousClass1 r14) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r6, r8, r10, r11, r13)
            return
    }

    public AdaptiveTrackSelection(com.google.android.exoplayer2.source.TrackGroup r18, int[] r19, com.google.android.exoplayer2.upstream.BandwidthMeter r20) {
            r17 = this;
            r14 = 2000(0x7d0, double:9.88E-321)
            com.google.android.exoplayer2.util.Clock r16 = com.google.android.exoplayer2.util.Clock.DEFAULT
            r4 = 0
            r6 = 10000(0x2710, double:4.9407E-320)
            r8 = 25000(0x61a8, double:1.23516E-319)
            r10 = 25000(0x61a8, double:1.23516E-319)
            r12 = 1060320051(0x3f333333, float:0.7)
            r13 = 1061158912(0x3f400000, float:0.75)
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r0.<init>(r1, r2, r3, r4, r6, r8, r10, r12, r13, r14, r16)
            return
    }

    public AdaptiveTrackSelection(com.google.android.exoplayer2.source.TrackGroup r15, int[] r16, com.google.android.exoplayer2.upstream.BandwidthMeter r17, long r18, long r20, long r22, long r24, float r26, float r27, long r28, com.google.android.exoplayer2.util.Clock r30) {
            r14 = this;
            com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$DefaultBandwidthProvider r3 = new com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$DefaultBandwidthProvider
            r0 = r17
            r1 = r18
            r4 = r26
            r3.<init>(r0, r4, r1)
            r0 = r14
            r1 = r15
            r2 = r16
            r4 = r20
            r6 = r22
            r8 = r24
            r10 = r27
            r11 = r28
            r13 = r30
            r0.<init>(r1, r2, r3, r4, r6, r8, r10, r11, r13)
            return
    }

    public static /* synthetic */ long[][][] access$000(long[][] r0) {
            long[][][] r0 = getAllocationCheckpoints(r0)
            return r0
    }

    private static int countArrayElements(double[][] r4) {
            int r0 = r4.length
            r1 = 0
            r2 = r1
        L3:
            if (r1 >= r0) goto Lc
            r3 = r4[r1]
            int r3 = r3.length
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L3
        Lc:
            return r2
    }

    private int determineIdealSelectedIndex(long r2, long r4, long r6, long r8) {
            r1 = this;
            boolean r0 = com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection.useExperimental
            if (r0 == 0) goto L9
            int r1 = r1.determineIdealSelectedIndexApple(r2, r4, r6, r8)
            return r1
        L9:
            int r1 = r1.determineIdealSelectedIndexGoogle(r2)
            return r1
    }

    private int determineIdealSelectedIndexApple(long r15, long r17, long r19, long r21) {
            r14 = this;
            r0 = r15
            com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$BandwidthProvider r2 = r14.bandwidthProvider
            long r7 = r2.getAllocatedBandwidth()
            r2 = 0
            r3 = r2
        L9:
            int r4 = r14.length
            if (r3 >= r4) goto L16
            com.google.android.exoplayer2.Format r4 = r14.getFormat(r3)
            int r4 = r4.bitrate
            int r3 = r3 + 1
            goto L9
        L16:
            r3 = 1000(0x3e8, double:4.94E-321)
            long r9 = r21 * r3
            r3 = r2
            r11 = r3
        L1c:
            int r4 = r14.length
            if (r11 >= r4) goto L5a
            r4 = -9223372036854775808
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 == 0) goto L2c
            boolean r4 = r14.isBlacklisted(r11, r0)
            if (r4 != 0) goto L57
        L2c:
            com.google.android.exoplayer2.Format r4 = r14.getFormat(r11)
            long r5 = r19 - r17
            r12 = 0
            int r3 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r3 <= 0) goto L47
            int r3 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r3 <= 0) goto L47
            int r3 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r3 >= 0) goto L47
            int r3 = (r17 > r9 ? 1 : (r17 == r9 ? 0 : -1))
            if (r3 < 0) goto L47
            r3 = 1
            r12 = r3
            goto L48
        L47:
            r12 = r2
        L48:
            int r5 = r4.bitrate
            float r6 = r14.playbackSpeed
            r3 = r14
            boolean r4 = r3.canSelectFormat(r4, r5, r6, r7)
            if (r4 == 0) goto L56
            if (r12 != 0) goto L56
            return r11
        L56:
            r3 = r11
        L57:
            int r11 = r11 + 1
            goto L1c
        L5a:
            return r3
    }

    private int determineIdealSelectedIndexGoogle(long r8) {
            r7 = this;
            com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$BandwidthProvider r0 = r7.bandwidthProvider
            long r5 = r0.getAllocatedBandwidth()
            r0 = 0
            r1 = r0
        L8:
            int r2 = r7.length
            if (r0 >= r2) goto L31
            r2 = -9223372036854775808
            int r2 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r2 == 0) goto L1b
            boolean r2 = r7.isBlacklisted(r0, r8)
            if (r2 != 0) goto L19
            goto L1b
        L19:
            r2 = r7
            goto L2d
        L1b:
            com.google.android.exoplayer2.Format r2 = r7.getFormat(r0)
            int r3 = r2.bitrate
            float r4 = r7.playbackSpeed
            r1 = r7
            boolean r7 = r1.canSelectFormat(r2, r3, r4, r5)
            r2 = r1
            if (r7 == 0) goto L2c
            return r0
        L2c:
            r1 = r0
        L2d:
            int r0 = r0 + 1
            r7 = r2
            goto L8
        L31:
            return r1
    }

    private static long[][][] getAllocationCheckpoints(long[][] r15) {
            double[][] r0 = getLogArrayValues(r15)
            double[][] r1 = getSwitchPoints(r0)
            int r2 = countArrayElements(r1)
            int r3 = r2 + 3
            int r4 = r0.length
            r5 = 3
            int[] r5 = new int[r5]
            r6 = 2
            r5[r6] = r6
            r7 = 1
            r5[r7] = r3
            r3 = 0
            r5[r3] = r4
            java.lang.Class r4 = java.lang.Long.TYPE
            java.lang.Object r4 = java.lang.reflect.Array.newInstance(r4, r5)
            long[][][] r4 = (long[][][]) r4
            int r5 = r0.length
            int[] r5 = new int[r5]
            setCheckpointValues(r4, r7, r15, r5)
        L29:
            int r8 = r2 + 2
            if (r6 >= r8) goto L59
            r8 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            r10 = r3
            r11 = r10
        L34:
            int r12 = r0.length
            if (r10 >= r12) goto L4e
            r12 = r5[r10]
            int r13 = r12 + 1
            r14 = r0[r10]
            int r14 = r14.length
            if (r13 != r14) goto L41
            goto L4b
        L41:
            r13 = r1[r10]
            r12 = r13[r12]
            int r14 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r14 >= 0) goto L4b
            r11 = r10
            r8 = r12
        L4b:
            int r10 = r10 + 1
            goto L34
        L4e:
            r8 = r5[r11]
            int r8 = r8 + r7
            r5[r11] = r8
            setCheckpointValues(r4, r6, r15, r5)
            int r6 = r6 + 1
            goto L29
        L59:
            int r15 = r4.length
            r0 = r3
        L5b:
            if (r0 >= r15) goto L74
            r1 = r4[r0]
            r5 = r1[r8]
            int r6 = r2 + 1
            r1 = r1[r6]
            r9 = r1[r3]
            r11 = 2
            long r9 = r9 * r11
            r5[r3] = r9
            r9 = r1[r7]
            long r9 = r9 * r11
            r5[r7] = r9
            int r0 = r0 + 1
            goto L5b
        L74:
            return r4
    }

    private static double[][] getLogArrayValues(long[][] r10) {
            int r0 = r10.length
            double[][] r0 = new double[r0][]
            r1 = 0
            r2 = r1
        L5:
            int r3 = r10.length
            if (r2 >= r3) goto L2f
            r3 = r10[r2]
            int r3 = r3.length
            double[] r3 = new double[r3]
            r0[r2] = r3
            r3 = r1
        L10:
            r4 = r10[r2]
            int r5 = r4.length
            if (r3 >= r5) goto L2c
            r5 = r0[r2]
            r6 = r4[r3]
            r8 = -1
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 != 0) goto L22
            r6 = 0
            goto L27
        L22:
            double r6 = (double) r6
            double r6 = java.lang.Math.log(r6)
        L27:
            r5[r3] = r6
            int r3 = r3 + 1
            goto L10
        L2c:
            int r2 = r2 + 1
            goto L5
        L2f:
            return r0
    }

    private static double[][] getSwitchPoints(double[][] r13) {
            int r0 = r13.length
            double[][] r0 = new double[r0][]
            r1 = 0
            r2 = r1
        L5:
            int r3 = r13.length
            if (r2 >= r3) goto L48
            r3 = r13[r2]
            int r3 = r3.length
            int r3 = r3 + (-1)
            double[] r3 = new double[r3]
            r0[r2] = r3
            int r3 = r3.length
            if (r3 != 0) goto L15
            goto L45
        L15:
            r3 = r13[r2]
            int r4 = r3.length
            int r4 = r4 + (-1)
            r4 = r3[r4]
            r6 = r3[r1]
            double r4 = r4 - r6
            r3 = r1
        L20:
            r6 = r13[r2]
            int r7 = r6.length
            int r7 = r7 + (-1)
            if (r3 >= r7) goto L45
            r7 = r6[r3]
            int r9 = r3 + 1
            r10 = r6[r9]
            double r7 = r7 + r10
            r10 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r7 = r7 * r10
            r10 = r0[r2]
            r11 = 0
            int r11 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r11 != 0) goto L3c
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            goto L41
        L3c:
            r11 = r6[r1]
            double r7 = r7 - r11
            double r6 = r7 / r4
        L41:
            r10[r3] = r6
            r3 = r9
            goto L20
        L45:
            int r2 = r2 + 1
            goto L5
        L48:
            return r0
    }

    private long minDurationForQualityIncreaseUs(long r3) {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L15
            long r0 = r2.minDurationForQualityIncreaseUs
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto L15
            float r3 = (float) r3
            float r2 = r2.bufferedFractionToLiveEdgeForQualityIncrease
            float r3 = r3 * r2
            long r2 = (long) r3
            return r2
        L15:
            long r2 = r2.minDurationForQualityIncreaseUs
            return r2
    }

    private java.lang.String queueToString(java.util.List<? extends com.google.android.exoplayer2.source.chunk.MediaChunk> r4) {
            r3 = this;
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r0 = 0
        L6:
            int r1 = r4.size()
            if (r0 >= r1) goto L4e
            java.lang.String r1 = "\n"
            r3.append(r1)
            java.lang.Object r1 = r4.get(r0)
            com.google.android.exoplayer2.source.chunk.MediaChunk r1 = (com.google.android.exoplayer2.source.chunk.MediaChunk) r1
            com.google.android.exoplayer2.upstream.DataSpec r1 = r1.dataSpec
            android.net.Uri r1 = r1.uri
            java.lang.String r1 = r1.toString()
            r3.append(r1)
            java.lang.String r1 = " ["
            r3.append(r1)
            java.lang.Object r1 = r4.get(r0)
            com.google.android.exoplayer2.source.chunk.MediaChunk r1 = (com.google.android.exoplayer2.source.chunk.MediaChunk) r1
            com.google.android.exoplayer2.upstream.DataSpec r1 = r1.dataSpec
            long r1 = r1.position
            r3.append(r1)
            java.lang.String r1 = ":"
            r3.append(r1)
            java.lang.Object r1 = r4.get(r0)
            com.google.android.exoplayer2.source.chunk.MediaChunk r1 = (com.google.android.exoplayer2.source.chunk.MediaChunk) r1
            com.google.android.exoplayer2.upstream.DataSpec r1 = r1.dataSpec
            long r1 = r1.length
            r3.append(r1)
            java.lang.String r1 = "]"
            r3.append(r1)
            int r0 = r0 + 1
            goto L6
        L4e:
            java.lang.String r3 = r3.toString()
            return r3
    }

    private static void setCheckpointValues(long[][][] r8, int r9, long[][] r10, int[] r11) {
            r0 = 0
            r2 = 0
            r3 = r2
        L4:
            int r4 = r8.length
            if (r3 >= r4) goto L18
            r4 = r8[r3]
            r4 = r4[r9]
            r5 = r10[r3]
            r6 = r11[r3]
            r5 = r5[r6]
            r7 = 1
            r4[r7] = r5
            long r0 = r0 + r5
            int r3 = r3 + 1
            goto L4
        L18:
            int r10 = r8.length
            r11 = r2
        L1a:
            if (r11 >= r10) goto L25
            r3 = r8[r11]
            r3 = r3[r9]
            r3[r2] = r0
            int r11 = r11 + 1
            goto L1a
        L25:
            return
    }

    public static void useExperimental(boolean r0) {
            com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection.useExperimental = r0
            return
    }

    public boolean canSelectFormat(com.google.android.exoplayer2.Format r1, int r2, float r3, long r4) {
            r0 = this;
            float r0 = (float) r2
            float r0 = r0 * r3
            int r0 = java.lang.Math.round(r0)
            long r0 = (long) r0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto Ld
            r0 = 1
            return r0
        Ld:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.TrackSelection
    public void enable() {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.lastBufferEvaluationMs = r0
            return
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.TrackSelection
    public int evaluateQueueSize(long r11, java.util.List<? extends com.google.android.exoplayer2.source.chunk.MediaChunk> r13) {
            r10 = this;
            com.google.android.exoplayer2.util.Clock r0 = r10.clock
            long r0 = r0.elapsedRealtime()
            boolean r2 = r10.shouldEvaluateQueueSize(r0)
            if (r2 != 0) goto L11
            int r10 = r13.size()
            return r10
        L11:
            r10.lastBufferEvaluationMs = r0
            boolean r2 = r13.isEmpty()
            r3 = 0
            if (r2 == 0) goto L1b
            return r3
        L1b:
            int r2 = r13.size()
            int r4 = r2 + (-1)
            java.lang.Object r4 = r13.get(r4)
            com.google.android.exoplayer2.source.chunk.MediaChunk r4 = (com.google.android.exoplayer2.source.chunk.MediaChunk) r4
            long r4 = r4.startTimeUs
            long r4 = r4 - r11
            float r6 = r10.playbackSpeed
            long r4 = com.google.android.exoplayer2.util.Util.getPlayoutDurationForMediaDuration(r4, r6)
            long r6 = r10.getMinDurationToRetainAfterDiscardUs()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto L39
            goto L77
        L39:
            int r0 = r10.determineIdealSelectedIndexGoogle(r0)
            com.google.android.exoplayer2.Format r0 = r10.getFormat(r0)
        L41:
            if (r3 >= r2) goto L77
            java.lang.Object r1 = r13.get(r3)
            com.google.android.exoplayer2.source.chunk.MediaChunk r1 = (com.google.android.exoplayer2.source.chunk.MediaChunk) r1
            com.google.android.exoplayer2.Format r4 = r1.trackFormat
            long r8 = r1.startTimeUs
            long r8 = r8 - r11
            float r1 = r10.playbackSpeed
            long r8 = com.google.android.exoplayer2.util.Util.getPlayoutDurationForMediaDuration(r8, r1)
            int r1 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r1 < 0) goto L74
            int r1 = r4.bitrate
            int r5 = r0.bitrate
            if (r1 >= r5) goto L74
            int r1 = r4.height
            r5 = -1
            if (r1 == r5) goto L74
            r8 = 720(0x2d0, float:1.009E-42)
            if (r1 >= r8) goto L74
            int r4 = r4.width
            if (r4 == r5) goto L74
            r5 = 1280(0x500, float:1.794E-42)
            if (r4 >= r5) goto L74
            int r4 = r0.height
            if (r1 >= r4) goto L74
            return r3
        L74:
            int r3 = r3 + 1
            goto L41
        L77:
            return r2
    }

    public void experimental_setBandwidthAllocationCheckpoints(long[][] r1) {
            r0 = this;
            com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$BandwidthProvider r0 = r0.bandwidthProvider
            com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection$DefaultBandwidthProvider r0 = (com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection.DefaultBandwidthProvider) r0
            r0.experimental_setBandwidthAllocationCheckpoints(r1)
            return
    }

    public long getMinDurationToRetainAfterDiscardUs() {
            r2 = this;
            long r0 = r2.minDurationToRetainAfterDiscardUs
            return r0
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
            int r0 = r0.reason
            return r0
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.TrackSelection
    public void onPlaybackSpeed(float r1) {
            r0 = this;
            r0.playbackSpeed = r1
            return
    }

    public boolean shouldEvaluateQueueSize(long r5) {
            r4 = this;
            long r0 = r4.lastBufferEvaluationMs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L15
            long r5 = r5 - r0
            long r0 = r4.minTimeBetweenBufferReevaluationMs
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r4 < 0) goto L13
            goto L15
        L13:
            r4 = 0
            return r4
        L15:
            r4 = 1
            return r4
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public void updateSelectedTrack(long r11, long r13, long r15, java.util.List<? extends com.google.android.exoplayer2.source.chunk.MediaChunk> r17, com.google.android.exoplayer2.source.chunk.MediaChunkIterator[] r18, long r19) {
            r10 = this;
            com.google.android.exoplayer2.util.Clock r0 = r10.clock
            long r2 = r0.elapsedRealtime()
            r0 = r17
            r10.queueToString(r0)
            int r0 = r10.reason
            if (r0 != 0) goto L2a
            r0 = 1
            r10.reason = r0
            r1 = r10
            r4 = r11
            r6 = r13
            r8 = r19
            int r11 = r1.determineIdealSelectedIndex(r2, r4, r6, r8)
            r10.selectedIndex = r11
            com.google.android.exoplayer2.Format r10 = r10.getFormat(r11)
            com.google.android.exoplayer2.Format.toLogString(r10)
            com.google.android.exoplayer2.metadata.Metadata r10 = r10.metadata
            java.util.Objects.toString(r10)
            return
        L2a:
            int r0 = r10.selectedIndex
            r1 = r10
            r4 = r11
            r6 = r13
            r8 = r19
            int r11 = r1.determineIdealSelectedIndex(r2, r4, r6, r8)
            r10.selectedIndex = r11
            if (r11 != r0) goto L3a
            goto L84
        L3a:
            boolean r11 = r10.isBlacklisted(r0, r2)
            if (r11 != 0) goto L71
            com.google.android.exoplayer2.Format r11 = r10.getFormat(r0)
            int r12 = r10.selectedIndex
            com.google.android.exoplayer2.Format r12 = r10.getFormat(r12)
            int r2 = r12.bitrate
            int r3 = r11.bitrate
            if (r2 <= r3) goto L5c
            r2 = r15
            long r2 = r10.minDurationForQualityIncreaseUs(r2)
            int r2 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r2 >= 0) goto L5c
            r10.selectedIndex = r0
            goto L71
        L5c:
            int r12 = r12.bitrate
            int r11 = r11.bitrate
            if (r12 >= r11) goto L71
            r11 = -9223372036854775808
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 != 0) goto L69
            goto L71
        L69:
            long r11 = r10.maxDurationForQualityDecreaseUs
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 < 0) goto L71
            r10.selectedIndex = r0
        L71:
            int r11 = r10.selectedIndex
            if (r11 == r0) goto L84
            r12 = 3
            r10.reason = r12
            com.google.android.exoplayer2.Format r10 = r10.getFormat(r11)
            com.google.android.exoplayer2.Format.toLogString(r10)
            com.google.android.exoplayer2.metadata.Metadata r10 = r10.metadata
            java.util.Objects.toString(r10)
        L84:
            return
    }
}
