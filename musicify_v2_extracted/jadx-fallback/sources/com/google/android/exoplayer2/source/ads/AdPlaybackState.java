package com.google.android.exoplayer2.source.ads;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AdPlaybackState {
    public static final int AD_STATE_AVAILABLE = 1;
    public static final int AD_STATE_ERROR = 4;
    public static final int AD_STATE_PLAYED = 3;
    public static final int AD_STATE_SKIPPED = 2;
    public static final int AD_STATE_UNAVAILABLE = 0;
    public static final com.google.android.exoplayer2.source.ads.AdPlaybackState NONE = null;
    public final int adGroupCount;
    public final long[] adGroupTimesUs;
    public final com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup[] adGroups;
    public final long adResumePositionUs;
    public final long contentDurationUs;

    /* JADX INFO: compiled from: MusicApp */
    public static final class AdGroup {
        public final int count;
        public final long[] durationsUs;
        public final int[] states;
        public final android.net.Uri[] uris;

        public AdGroup() {
                r4 = this;
                r0 = 0
                int[] r1 = new int[r0]
                android.net.Uri[] r2 = new android.net.Uri[r0]
                long[] r0 = new long[r0]
                r3 = -1
                r4.<init>(r3, r1, r2, r0)
                return
        }

        private AdGroup(int r3, int[] r4, android.net.Uri[] r5, long[] r6) {
                r2 = this;
                r2.<init>()
                int r0 = r4.length
                int r1 = r5.length
                if (r0 != r1) goto L9
                r0 = 1
                goto La
            L9:
                r0 = 0
            La:
                com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
                r2.count = r3
                r2.states = r4
                r2.uris = r5
                r2.durationsUs = r6
                return
        }

        private static long[] copyDurationsUsWithSpaceForAdCount(long[] r3, int r4) {
                int r0 = r3.length
                int r4 = java.lang.Math.max(r4, r0)
                long[] r3 = java.util.Arrays.copyOf(r3, r4)
                r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                java.util.Arrays.fill(r3, r0, r4, r1)
                return r3
        }

        private static int[] copyStatesWithSpaceForAdCount(int[] r2, int r3) {
                int r0 = r2.length
                int r3 = java.lang.Math.max(r3, r0)
                int[] r2 = java.util.Arrays.copyOf(r2, r3)
                r1 = 0
                java.util.Arrays.fill(r2, r0, r3, r1)
                return r2
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L37
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup> r3 = com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup.class
                if (r3 == r2) goto L10
                goto L37
            L10:
                com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup r5 = (com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup) r5
                int r2 = r4.count
                int r3 = r5.count
                if (r2 != r3) goto L37
                android.net.Uri[] r2 = r4.uris
                android.net.Uri[] r3 = r5.uris
                boolean r2 = java.util.Arrays.equals(r2, r3)
                if (r2 == 0) goto L37
                int[] r2 = r4.states
                int[] r3 = r5.states
                boolean r2 = java.util.Arrays.equals(r2, r3)
                if (r2 == 0) goto L37
                long[] r4 = r4.durationsUs
                long[] r5 = r5.durationsUs
                boolean r4 = java.util.Arrays.equals(r4, r5)
                if (r4 == 0) goto L37
                return r0
            L37:
                return r1
        }

        public int getFirstAdIndexToPlay() {
                r1 = this;
                r0 = -1
                int r1 = r1.getNextAdIndexToPlay(r0)
                return r1
        }

        public int getNextAdIndexToPlay(int r4) {
                r3 = this;
                r0 = 1
                int r4 = r4 + r0
            L2:
                int[] r1 = r3.states
                int r2 = r1.length
                if (r4 >= r2) goto L11
                r1 = r1[r4]
                if (r1 == 0) goto L11
                if (r1 != r0) goto Le
                goto L11
            Le:
                int r4 = r4 + 1
                goto L2
            L11:
                return r4
        }

        public boolean hasUnplayedAds() {
                r2 = this;
                int r0 = r2.count
                r1 = -1
                if (r0 == r1) goto L10
                int r0 = r2.getFirstAdIndexToPlay()
                int r2 = r2.count
                if (r0 >= r2) goto Le
                goto L10
            Le:
                r2 = 0
                return r2
            L10:
                r2 = 1
                return r2
        }

        public int hashCode() {
                r2 = this;
                int r0 = r2.count
                int r0 = r0 * 31
                android.net.Uri[] r1 = r2.uris
                int r1 = java.util.Arrays.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                int[] r1 = r2.states
                int r1 = java.util.Arrays.hashCode(r1)
                int r1 = r1 + r0
                int r1 = r1 * 31
                long[] r2 = r2.durationsUs
                int r2 = java.util.Arrays.hashCode(r2)
                int r2 = r2 + r1
                return r2
        }

        public com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup withAdCount(int r4) {
                r3 = this;
                int r0 = r3.count
                r1 = -1
                if (r0 != r1) goto Lc
                int[] r0 = r3.states
                int r0 = r0.length
                if (r0 > r4) goto Lc
                r0 = 1
                goto Ld
            Lc:
                r0 = 0
            Ld:
                com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
                int[] r0 = r3.states
                int[] r0 = copyStatesWithSpaceForAdCount(r0, r4)
                long[] r1 = r3.durationsUs
                long[] r1 = copyDurationsUsWithSpaceForAdCount(r1, r4)
                android.net.Uri[] r3 = r3.uris
                java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
                android.net.Uri[] r3 = (android.net.Uri[]) r3
                com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup r2 = new com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup
                r2.<init>(r4, r0, r3, r1)
                return r2
        }

        public com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup withAdDurationsUs(long[] r4) {
                r3 = this;
                int r0 = r3.count
                r1 = -1
                if (r0 == r1) goto Le
                int r0 = r4.length
                android.net.Uri[] r1 = r3.uris
                int r1 = r1.length
                if (r0 > r1) goto Lc
                goto Le
            Lc:
                r0 = 0
                goto Lf
            Le:
                r0 = 1
            Lf:
                com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
                int r0 = r4.length
                android.net.Uri[] r1 = r3.uris
                int r2 = r1.length
                if (r0 >= r2) goto L1d
                int r0 = r1.length
                long[] r4 = copyDurationsUsWithSpaceForAdCount(r4, r0)
            L1d:
                com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup r0 = new com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup
                int r1 = r3.count
                int[] r2 = r3.states
                android.net.Uri[] r3 = r3.uris
                r0.<init>(r1, r2, r3, r4)
                return r0
        }

        public com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup withAdState(int r6, int r7) {
                r5 = this;
                int r0 = r5.count
                r1 = -1
                r2 = 0
                r3 = 1
                if (r0 == r1) goto Lc
                if (r7 >= r0) goto La
                goto Lc
            La:
                r0 = r2
                goto Ld
            Lc:
                r0 = r3
            Ld:
                com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
                int[] r0 = r5.states
                int r1 = r7 + 1
                int[] r0 = copyStatesWithSpaceForAdCount(r0, r1)
                r1 = r0[r7]
                if (r1 == 0) goto L20
                if (r1 == r3) goto L20
                if (r1 != r6) goto L21
            L20:
                r2 = r3
            L21:
                com.google.android.exoplayer2.util.Assertions.checkArgument(r2)
                long[] r1 = r5.durationsUs
                int r2 = r1.length
                int r3 = r0.length
                if (r2 != r3) goto L2b
                goto L30
            L2b:
                int r2 = r0.length
                long[] r1 = copyDurationsUsWithSpaceForAdCount(r1, r2)
            L30:
                android.net.Uri[] r2 = r5.uris
                int r3 = r2.length
                int r4 = r0.length
                if (r3 != r4) goto L37
                goto L3e
            L37:
                int r3 = r0.length
                java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
                android.net.Uri[] r2 = (android.net.Uri[]) r2
            L3e:
                r0[r7] = r6
                com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup r6 = new com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup
                int r5 = r5.count
                r6.<init>(r5, r0, r2, r1)
                return r6
        }

        public com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup withAdUri(android.net.Uri r6, int r7) {
                r5 = this;
                int r0 = r5.count
                r1 = -1
                r2 = 0
                r3 = 1
                if (r0 == r1) goto Lc
                if (r7 >= r0) goto La
                goto Lc
            La:
                r0 = r2
                goto Ld
            Lc:
                r0 = r3
            Ld:
                com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
                int[] r0 = r5.states
                int r1 = r7 + 1
                int[] r0 = copyStatesWithSpaceForAdCount(r0, r1)
                r1 = r0[r7]
                if (r1 != 0) goto L1d
                r2 = r3
            L1d:
                com.google.android.exoplayer2.util.Assertions.checkArgument(r2)
                long[] r1 = r5.durationsUs
                int r2 = r1.length
                int r4 = r0.length
                if (r2 != r4) goto L27
                goto L2c
            L27:
                int r2 = r0.length
                long[] r1 = copyDurationsUsWithSpaceForAdCount(r1, r2)
            L2c:
                android.net.Uri[] r2 = r5.uris
                int r4 = r0.length
                java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r4)
                android.net.Uri[] r2 = (android.net.Uri[]) r2
                r2[r7] = r6
                r0[r7] = r3
                com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup r6 = new com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup
                int r5 = r5.count
                r6.<init>(r5, r0, r2, r1)
                return r6
        }

        public com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup withAllAdsSkipped() {
                r5 = this;
                int r0 = r5.count
                r1 = -1
                r2 = 0
                if (r0 != r1) goto L12
                com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup r5 = new com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup
                int[] r0 = new int[r2]
                android.net.Uri[] r1 = new android.net.Uri[r2]
                long[] r3 = new long[r2]
                r5.<init>(r2, r0, r1, r3)
                return r5
            L12:
                int[] r0 = r5.states
                int r1 = r0.length
                int[] r0 = java.util.Arrays.copyOf(r0, r1)
            L19:
                if (r2 >= r1) goto L28
                r3 = r0[r2]
                r4 = 1
                if (r3 == r4) goto L22
                if (r3 != 0) goto L25
            L22:
                r3 = 2
                r0[r2] = r3
            L25:
                int r2 = r2 + 1
                goto L19
            L28:
                com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup r2 = new com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup
                android.net.Uri[] r3 = r5.uris
                long[] r5 = r5.durationsUs
                r2.<init>(r1, r0, r3, r5)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface AdState {
    }

    static {
            com.google.android.exoplayer2.source.ads.AdPlaybackState r0 = new com.google.android.exoplayer2.source.ads.AdPlaybackState
            r1 = 0
            long[] r1 = new long[r1]
            r0.<init>(r1)
            com.google.android.exoplayer2.source.ads.AdPlaybackState.NONE = r0
            return
    }

    public AdPlaybackState(long... r4) {
            r3 = this;
            r3.<init>()
            int r0 = r4.length
            r3.adGroupCount = r0
            long[] r4 = java.util.Arrays.copyOf(r4, r0)
            r3.adGroupTimesUs = r4
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r4 = new com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup[r0]
            r3.adGroups = r4
            r4 = 0
        L11:
            if (r4 >= r0) goto L1f
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r1 = r3.adGroups
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup r2 = new com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup
            r2.<init>()
            r1[r4] = r2
            int r4 = r4 + 1
            goto L11
        L1f:
            r0 = 0
            r3.adResumePositionUs = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.contentDurationUs = r0
            return
    }

    private AdPlaybackState(long[] r2, com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup[] r3, long r4, long r6) {
            r1 = this;
            r1.<init>()
            int r0 = r3.length
            r1.adGroupCount = r0
            r1.adGroupTimesUs = r2
            r1.adGroups = r3
            r1.adResumePositionUs = r4
            r1.contentDurationUs = r6
            return
    }

    private boolean isPositionBeforeAdGroup(long r7, int r9) {
            r6 = this;
            r0 = -9223372036854775808
            int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto L8
            return r3
        L8:
            long[] r2 = r6.adGroupTimesUs
            r4 = r2[r9]
            int r9 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            r0 = 1
            if (r9 != 0) goto L23
            long r1 = r6.contentDurationUs
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r6 == 0) goto L22
            int r6 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r6 >= 0) goto L21
            goto L22
        L21:
            return r3
        L22:
            return r0
        L23:
            int r6 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r6 >= 0) goto L28
            return r0
        L28:
            return r3
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L3d
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<com.google.android.exoplayer2.source.ads.AdPlaybackState> r3 = com.google.android.exoplayer2.source.ads.AdPlaybackState.class
            if (r3 == r2) goto L10
            goto L3d
        L10:
            com.google.android.exoplayer2.source.ads.AdPlaybackState r7 = (com.google.android.exoplayer2.source.ads.AdPlaybackState) r7
            int r2 = r6.adGroupCount
            int r3 = r7.adGroupCount
            if (r2 != r3) goto L3d
            long r2 = r6.adResumePositionUs
            long r4 = r7.adResumePositionUs
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L3d
            long r2 = r6.contentDurationUs
            long r4 = r7.contentDurationUs
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L3d
            long[] r2 = r6.adGroupTimesUs
            long[] r3 = r7.adGroupTimesUs
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 == 0) goto L3d
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r6 = r6.adGroups
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r7 = r7.adGroups
            boolean r6 = java.util.Arrays.equals(r6, r7)
            if (r6 == 0) goto L3d
            return r0
        L3d:
            return r1
    }

    public int getAdGroupIndexAfterPositionUs(long r7, long r9) {
            r6 = this;
            r0 = -9223372036854775808
            int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r3 = -1
            if (r2 == 0) goto L38
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r2 == 0) goto L15
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r9 < 0) goto L15
            goto L38
        L15:
            r9 = 0
        L16:
            long[] r10 = r6.adGroupTimesUs
            int r2 = r10.length
            if (r9 >= r2) goto L32
            r4 = r10[r9]
            int r10 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r10 == 0) goto L32
            int r10 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r10 >= 0) goto L2f
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r10 = r6.adGroups
            r10 = r10[r9]
            boolean r10 = r10.hasUnplayedAds()
            if (r10 != 0) goto L32
        L2f:
            int r9 = r9 + 1
            goto L16
        L32:
            long[] r6 = r6.adGroupTimesUs
            int r6 = r6.length
            if (r9 >= r6) goto L38
            return r9
        L38:
            return r3
    }

    public int getAdGroupIndexForPositionUs(long r3) {
            r2 = this;
            long[] r0 = r2.adGroupTimesUs
            int r0 = r0.length
            int r0 = r0 + (-1)
        L5:
            if (r0 < 0) goto L10
            boolean r1 = r2.isPositionBeforeAdGroup(r3, r0)
            if (r1 == 0) goto L10
            int r0 = r0 + (-1)
            goto L5
        L10:
            if (r0 < 0) goto L1d
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r2 = r2.adGroups
            r2 = r2[r0]
            boolean r2 = r2.hasUnplayedAds()
            if (r2 == 0) goto L1d
            return r0
        L1d:
            r2 = -1
            return r2
    }

    public int hashCode() {
            r3 = this;
            int r0 = r3.adGroupCount
            int r0 = r0 * 31
            long r1 = r3.adResumePositionUs
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.contentDurationUs
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            long[] r1 = r3.adGroupTimesUs
            int r1 = java.util.Arrays.hashCode(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r3 = r3.adGroups
            int r3 = java.util.Arrays.hashCode(r3)
            int r3 = r3 + r1
            return r3
    }

    public com.google.android.exoplayer2.source.ads.AdPlaybackState withAdCount(int r9, int r10) {
            r8 = this;
            if (r10 <= 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r0 = r8.adGroups
            r1 = r0[r9]
            int r1 = r1.count
            if (r1 != r10) goto L11
            return r8
        L11:
            int r1 = r0.length
            java.lang.Object[] r0 = com.google.android.exoplayer2.util.Util.nullSafeArrayCopy(r0, r1)
            r3 = r0
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r3 = (com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup[]) r3
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r0 = r8.adGroups
            r0 = r0[r9]
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup r10 = r0.withAdCount(r10)
            r3[r9] = r10
            com.google.android.exoplayer2.source.ads.AdPlaybackState r1 = new com.google.android.exoplayer2.source.ads.AdPlaybackState
            long[] r2 = r8.adGroupTimesUs
            long r4 = r8.adResumePositionUs
            long r6 = r8.contentDurationUs
            r1.<init>(r2, r3, r4, r6)
            return r1
    }

    public com.google.android.exoplayer2.source.ads.AdPlaybackState withAdDurationsUs(long[][] r9) {
            r8 = this;
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r0 = r8.adGroups
            int r1 = r0.length
            java.lang.Object[] r0 = com.google.android.exoplayer2.util.Util.nullSafeArrayCopy(r0, r1)
            r3 = r0
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r3 = (com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup[]) r3
            r0 = 0
        Lb:
            int r1 = r8.adGroupCount
            if (r0 >= r1) goto L1c
            r1 = r3[r0]
            r2 = r9[r0]
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup r1 = r1.withAdDurationsUs(r2)
            r3[r0] = r1
            int r0 = r0 + 1
            goto Lb
        L1c:
            com.google.android.exoplayer2.source.ads.AdPlaybackState r1 = new com.google.android.exoplayer2.source.ads.AdPlaybackState
            long[] r2 = r8.adGroupTimesUs
            long r4 = r8.adResumePositionUs
            long r6 = r8.contentDurationUs
            r1.<init>(r2, r3, r4, r6)
            return r1
    }

    public com.google.android.exoplayer2.source.ads.AdPlaybackState withAdLoadError(int r9, int r10) {
            r8 = this;
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r0 = r8.adGroups
            int r1 = r0.length
            java.lang.Object[] r0 = com.google.android.exoplayer2.util.Util.nullSafeArrayCopy(r0, r1)
            r3 = r0
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r3 = (com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup[]) r3
            r0 = r3[r9]
            r1 = 4
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup r10 = r0.withAdState(r1, r10)
            r3[r9] = r10
            com.google.android.exoplayer2.source.ads.AdPlaybackState r1 = new com.google.android.exoplayer2.source.ads.AdPlaybackState
            long[] r2 = r8.adGroupTimesUs
            long r4 = r8.adResumePositionUs
            long r6 = r8.contentDurationUs
            r1.<init>(r2, r3, r4, r6)
            return r1
    }

    public com.google.android.exoplayer2.source.ads.AdPlaybackState withAdResumePositionUs(long r9) {
            r8 = this;
            long r0 = r8.adResumePositionUs
            int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r0 != 0) goto L7
            return r8
        L7:
            com.google.android.exoplayer2.source.ads.AdPlaybackState r1 = new com.google.android.exoplayer2.source.ads.AdPlaybackState
            long[] r2 = r8.adGroupTimesUs
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r3 = r8.adGroups
            long r6 = r8.contentDurationUs
            r4 = r9
            r1.<init>(r2, r3, r4, r6)
            return r1
    }

    public com.google.android.exoplayer2.source.ads.AdPlaybackState withAdUri(int r9, int r10, android.net.Uri r11) {
            r8 = this;
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r0 = r8.adGroups
            int r1 = r0.length
            java.lang.Object[] r0 = com.google.android.exoplayer2.util.Util.nullSafeArrayCopy(r0, r1)
            r3 = r0
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r3 = (com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup[]) r3
            r0 = r3[r9]
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup r10 = r0.withAdUri(r11, r10)
            r3[r9] = r10
            com.google.android.exoplayer2.source.ads.AdPlaybackState r1 = new com.google.android.exoplayer2.source.ads.AdPlaybackState
            long[] r2 = r8.adGroupTimesUs
            long r4 = r8.adResumePositionUs
            long r6 = r8.contentDurationUs
            r1.<init>(r2, r3, r4, r6)
            return r1
    }

    public com.google.android.exoplayer2.source.ads.AdPlaybackState withContentDurationUs(long r9) {
            r8 = this;
            long r0 = r8.contentDurationUs
            int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r0 != 0) goto L7
            return r8
        L7:
            com.google.android.exoplayer2.source.ads.AdPlaybackState r1 = new com.google.android.exoplayer2.source.ads.AdPlaybackState
            long[] r2 = r8.adGroupTimesUs
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r3 = r8.adGroups
            long r4 = r8.adResumePositionUs
            r6 = r9
            r1.<init>(r2, r3, r4, r6)
            return r1
    }

    public com.google.android.exoplayer2.source.ads.AdPlaybackState withPlayedAd(int r9, int r10) {
            r8 = this;
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r0 = r8.adGroups
            int r1 = r0.length
            java.lang.Object[] r0 = com.google.android.exoplayer2.util.Util.nullSafeArrayCopy(r0, r1)
            r3 = r0
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r3 = (com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup[]) r3
            r0 = r3[r9]
            r1 = 3
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup r10 = r0.withAdState(r1, r10)
            r3[r9] = r10
            com.google.android.exoplayer2.source.ads.AdPlaybackState r1 = new com.google.android.exoplayer2.source.ads.AdPlaybackState
            long[] r2 = r8.adGroupTimesUs
            long r4 = r8.adResumePositionUs
            long r6 = r8.contentDurationUs
            r1.<init>(r2, r3, r4, r6)
            return r1
    }

    public com.google.android.exoplayer2.source.ads.AdPlaybackState withSkippedAd(int r9, int r10) {
            r8 = this;
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r0 = r8.adGroups
            int r1 = r0.length
            java.lang.Object[] r0 = com.google.android.exoplayer2.util.Util.nullSafeArrayCopy(r0, r1)
            r3 = r0
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r3 = (com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup[]) r3
            r0 = r3[r9]
            r1 = 2
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup r10 = r0.withAdState(r1, r10)
            r3[r9] = r10
            com.google.android.exoplayer2.source.ads.AdPlaybackState r1 = new com.google.android.exoplayer2.source.ads.AdPlaybackState
            long[] r2 = r8.adGroupTimesUs
            long r4 = r8.adResumePositionUs
            long r6 = r8.contentDurationUs
            r1.<init>(r2, r3, r4, r6)
            return r1
    }

    public com.google.android.exoplayer2.source.ads.AdPlaybackState withSkippedAdGroup(int r9) {
            r8 = this;
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r0 = r8.adGroups
            int r1 = r0.length
            java.lang.Object[] r0 = com.google.android.exoplayer2.util.Util.nullSafeArrayCopy(r0, r1)
            r3 = r0
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r3 = (com.google.android.exoplayer2.source.ads.AdPlaybackState.AdGroup[]) r3
            r0 = r3[r9]
            com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup r0 = r0.withAllAdsSkipped()
            r3[r9] = r0
            com.google.android.exoplayer2.source.ads.AdPlaybackState r1 = new com.google.android.exoplayer2.source.ads.AdPlaybackState
            long[] r2 = r8.adGroupTimesUs
            long r4 = r8.adResumePositionUs
            long r6 = r8.contentDurationUs
            r1.<init>(r2, r3, r4, r6)
            return r1
    }
}
