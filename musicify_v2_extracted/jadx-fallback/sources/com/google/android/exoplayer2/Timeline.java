package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Timeline {
    public static final com.google.android.exoplayer2.Timeline EMPTY = null;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Period {
        private com.google.android.exoplayer2.source.ads.AdPlaybackState adPlaybackState;
        public long durationUs;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public java.lang.Object f52482id;
        private long positionInWindowUs;
        public java.lang.Object uid;
        public int windowIndex;

        public Period() {
                r1 = this;
                r1.<init>()
                com.google.android.exoplayer2.source.ads.AdPlaybackState r0 = com.google.android.exoplayer2.source.ads.AdPlaybackState.NONE
                r1.adPlaybackState = r0
                return
        }

        public int getAdCountInAdGroup(int r1) {
                r0 = this;
                com.google.android.exoplayer2.source.ads.AdPlaybackState r0 = r0.adPlaybackState
                com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r0 = r0.adGroups
                r0 = r0[r1]
                int r0 = r0.count
                return r0
        }

        public long getAdDurationUs(int r2, int r3) {
                r1 = this;
                com.google.android.exoplayer2.source.ads.AdPlaybackState r1 = r1.adPlaybackState
                com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r1 = r1.adGroups
                r1 = r1[r2]
                int r2 = r1.count
                r0 = -1
                if (r2 == r0) goto L10
                long[] r1 = r1.durationsUs
                r1 = r1[r3]
                return r1
            L10:
                r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                return r1
        }

        public int getAdGroupCount() {
                r0 = this;
                com.google.android.exoplayer2.source.ads.AdPlaybackState r0 = r0.adPlaybackState
                int r0 = r0.adGroupCount
                return r0
        }

        public int getAdGroupIndexAfterPositionUs(long r4) {
                r3 = this;
                com.google.android.exoplayer2.source.ads.AdPlaybackState r0 = r3.adPlaybackState
                long r1 = r3.durationUs
                int r3 = r0.getAdGroupIndexAfterPositionUs(r4, r1)
                return r3
        }

        public int getAdGroupIndexForPositionUs(long r1) {
                r0 = this;
                com.google.android.exoplayer2.source.ads.AdPlaybackState r0 = r0.adPlaybackState
                int r0 = r0.getAdGroupIndexForPositionUs(r1)
                return r0
        }

        public long getAdGroupTimeUs(int r1) {
                r0 = this;
                com.google.android.exoplayer2.source.ads.AdPlaybackState r0 = r0.adPlaybackState
                long[] r0 = r0.adGroupTimesUs
                r0 = r0[r1]
                return r0
        }

        public long getAdResumePositionUs() {
                r2 = this;
                com.google.android.exoplayer2.source.ads.AdPlaybackState r2 = r2.adPlaybackState
                long r0 = r2.adResumePositionUs
                return r0
        }

        public long getDurationMs() {
                r2 = this;
                long r0 = r2.durationUs
                long r0 = com.google.android.exoplayer2.C.usToMs(r0)
                return r0
        }

        public long getDurationUs() {
                r2 = this;
                long r0 = r2.durationUs
                return r0
        }

        public int getFirstAdIndexToPlay(int r1) {
                r0 = this;
                com.google.android.exoplayer2.source.ads.AdPlaybackState r0 = r0.adPlaybackState
                com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r0 = r0.adGroups
                r0 = r0[r1]
                int r0 = r0.getFirstAdIndexToPlay()
                return r0
        }

        public int getNextAdIndexToPlay(int r1, int r2) {
                r0 = this;
                com.google.android.exoplayer2.source.ads.AdPlaybackState r0 = r0.adPlaybackState
                com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r0 = r0.adGroups
                r0 = r0[r1]
                int r0 = r0.getNextAdIndexToPlay(r2)
                return r0
        }

        public long getPositionInWindowMs() {
                r2 = this;
                long r0 = r2.positionInWindowUs
                long r0 = com.google.android.exoplayer2.C.usToMs(r0)
                return r0
        }

        public long getPositionInWindowUs() {
                r2 = this;
                long r0 = r2.positionInWindowUs
                return r0
        }

        public boolean hasPlayedAdGroup(int r1) {
                r0 = this;
                com.google.android.exoplayer2.source.ads.AdPlaybackState r0 = r0.adPlaybackState
                com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r0 = r0.adGroups
                r0 = r0[r1]
                boolean r0 = r0.hasUnplayedAds()
                r0 = r0 ^ 1
                return r0
        }

        public boolean isAdAvailable(int r2, int r3) {
                r1 = this;
                com.google.android.exoplayer2.source.ads.AdPlaybackState r1 = r1.adPlaybackState
                com.google.android.exoplayer2.source.ads.AdPlaybackState$AdGroup[] r1 = r1.adGroups
                r1 = r1[r2]
                int r2 = r1.count
                r0 = -1
                if (r2 == r0) goto L13
                int[] r1 = r1.states
                r1 = r1[r3]
                if (r1 == 0) goto L13
                r1 = 1
                return r1
            L13:
                r1 = 0
                return r1
        }

        public com.google.android.exoplayer2.Timeline.Period set(java.lang.Object r10, java.lang.Object r11, int r12, long r13, long r15) {
                r9 = this;
                com.google.android.exoplayer2.source.ads.AdPlaybackState r8 = com.google.android.exoplayer2.source.ads.AdPlaybackState.NONE
                r0 = r9
                r1 = r10
                r2 = r11
                r3 = r12
                r4 = r13
                r6 = r15
                com.google.android.exoplayer2.Timeline$Period r9 = r0.set(r1, r2, r3, r4, r6, r8)
                return r9
        }

        public com.google.android.exoplayer2.Timeline.Period set(java.lang.Object r1, java.lang.Object r2, int r3, long r4, long r6, com.google.android.exoplayer2.source.ads.AdPlaybackState r8) {
                r0 = this;
                r0.f52482id = r1
                r0.uid = r2
                r0.windowIndex = r3
                r0.durationUs = r4
                r0.positionInWindowUs = r6
                r0.adPlaybackState = r8
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Window {
        public static final java.lang.Object SINGLE_WINDOW_UID = null;
        public long defaultPositionUs;
        public long durationUs;
        public int firstPeriodIndex;
        public boolean isDynamic;
        public boolean isLive;
        public boolean isSeekable;
        public int lastPeriodIndex;
        public java.lang.Object manifest;
        public long positionInFirstPeriodUs;
        public long presentationStartTimeMs;
        public java.lang.Object tag;
        public java.lang.Object uid;
        public long windowStartTimeMs;

        static {
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                com.google.android.exoplayer2.Timeline.Window.SINGLE_WINDOW_UID = r0
                return
        }

        public Window() {
                r1 = this;
                r1.<init>()
                java.lang.Object r0 = com.google.android.exoplayer2.Timeline.Window.SINGLE_WINDOW_UID
                r1.uid = r0
                return
        }

        public long getDefaultPositionMs() {
                r2 = this;
                long r0 = r2.defaultPositionUs
                long r0 = com.google.android.exoplayer2.C.usToMs(r0)
                return r0
        }

        public long getDefaultPositionUs() {
                r2 = this;
                long r0 = r2.defaultPositionUs
                return r0
        }

        public long getDurationMs() {
                r2 = this;
                long r0 = r2.durationUs
                long r0 = com.google.android.exoplayer2.C.usToMs(r0)
                return r0
        }

        public long getDurationUs() {
                r2 = this;
                long r0 = r2.durationUs
                return r0
        }

        public long getPositionInFirstPeriodMs() {
                r2 = this;
                long r0 = r2.positionInFirstPeriodUs
                long r0 = com.google.android.exoplayer2.C.usToMs(r0)
                return r0
        }

        public long getPositionInFirstPeriodUs() {
                r2 = this;
                long r0 = r2.positionInFirstPeriodUs
                return r0
        }

        public com.google.android.exoplayer2.Timeline.Window set(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, long r4, long r6, boolean r8, boolean r9, boolean r10, long r11, long r13, int r15, int r16, long r17) {
                r0 = this;
                r0.uid = r1
                r0.tag = r2
                r0.manifest = r3
                r0.presentationStartTimeMs = r4
                r0.windowStartTimeMs = r6
                r0.isSeekable = r8
                r0.isDynamic = r9
                r0.isLive = r10
                r0.defaultPositionUs = r11
                r0.durationUs = r13
                r0.firstPeriodIndex = r15
                r1 = r16
                r0.lastPeriodIndex = r1
                r1 = r17
                r0.positionInFirstPeriodUs = r1
                return r0
        }
    }

    static {
            com.google.android.exoplayer2.Timeline$1 r0 = new com.google.android.exoplayer2.Timeline$1
            r0.<init>()
            com.google.android.exoplayer2.Timeline.EMPTY = r0
            return
    }

    public Timeline() {
            r0 = this;
            r0.<init>()
            return
    }

    public int getFirstWindowIndex(boolean r1) {
            r0 = this;
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L8
            r0 = -1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public abstract int getIndexOfPeriod(java.lang.Object r1);

    public int getLastWindowIndex(boolean r1) {
            r0 = this;
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L8
            r0 = -1
            return r0
        L8:
            int r0 = r0.getWindowCount()
            int r0 = r0 + (-1)
            return r0
    }

    public final int getNextPeriodIndex(int r2, com.google.android.exoplayer2.Timeline.Period r3, com.google.android.exoplayer2.Timeline.Window r4, int r5, boolean r6) {
            r1 = this;
            com.google.android.exoplayer2.Timeline$Period r3 = r1.getPeriod(r2, r3)
            int r3 = r3.windowIndex
            com.google.android.exoplayer2.Timeline$Window r0 = r1.getWindow(r3, r4)
            int r0 = r0.lastPeriodIndex
            if (r0 != r2) goto L1d
            int r2 = r1.getNextWindowIndex(r3, r5, r6)
            r3 = -1
            if (r2 != r3) goto L16
            return r3
        L16:
            com.google.android.exoplayer2.Timeline$Window r1 = r1.getWindow(r2, r4)
            int r1 = r1.firstPeriodIndex
            return r1
        L1d:
            int r2 = r2 + 1
            return r2
    }

    public int getNextWindowIndex(int r3, int r4, boolean r5) {
            r2 = this;
            r0 = 1
            if (r4 == 0) goto L1c
            if (r4 == r0) goto L1b
            r1 = 2
            if (r4 != r1) goto L15
            int r4 = r2.getLastWindowIndex(r5)
            if (r3 != r4) goto L13
            int r2 = r2.getFirstWindowIndex(r5)
            return r2
        L13:
            int r3 = r3 + r0
            return r3
        L15:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>()
            throw r2
        L1b:
            return r3
        L1c:
            int r2 = r2.getLastWindowIndex(r5)
            if (r3 != r2) goto L24
            r2 = -1
            return r2
        L24:
            int r3 = r3 + r0
            return r3
    }

    public final com.google.android.exoplayer2.Timeline.Period getPeriod(int r2, com.google.android.exoplayer2.Timeline.Period r3) {
            r1 = this;
            r0 = 0
            com.google.android.exoplayer2.Timeline$Period r1 = r1.getPeriod(r2, r3, r0)
            return r1
    }

    public abstract com.google.android.exoplayer2.Timeline.Period getPeriod(int r1, com.google.android.exoplayer2.Timeline.Period r2, boolean r3);

    public com.google.android.exoplayer2.Timeline.Period getPeriodByUid(java.lang.Object r2, com.google.android.exoplayer2.Timeline.Period r3) {
            r1 = this;
            int r2 = r1.getIndexOfPeriod(r2)
            r0 = 1
            com.google.android.exoplayer2.Timeline$Period r1 = r1.getPeriod(r2, r3, r0)
            return r1
    }

    public abstract int getPeriodCount();

    public final android.util.Pair<java.lang.Object, java.lang.Long> getPeriodPosition(com.google.android.exoplayer2.Timeline.Window r9, com.google.android.exoplayer2.Timeline.Period r10, int r11, long r12) {
            r8 = this;
            r6 = 0
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            android.util.Pair r8 = r0.getPeriodPosition(r1, r2, r3, r4, r6)
            java.lang.Object r8 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r8)
            android.util.Pair r8 = (android.util.Pair) r8
            return r8
    }

    public final android.util.Pair<java.lang.Object, java.lang.Long> getPeriodPosition(com.google.android.exoplayer2.Timeline.Window r5, com.google.android.exoplayer2.Timeline.Period r6, int r7, long r8, long r10) {
            r4 = this;
            r0 = 0
            int r1 = r4.getWindowCount()
            com.google.android.exoplayer2.util.Assertions.checkIndex(r7, r0, r1)
            r4.getWindow(r7, r5, r10)
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r7 != 0) goto L1e
            long r8 = r5.getDefaultPositionUs()
            int r7 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r7 != 0) goto L1e
            r4 = 0
            return r4
        L1e:
            int r7 = r5.firstPeriodIndex
            long r0 = r5.getPositionInFirstPeriodUs()
            long r0 = r0 + r8
            r8 = 1
            com.google.android.exoplayer2.Timeline$Period r9 = r4.getPeriod(r7, r6, r8)
            long r2 = r9.getDurationUs()
        L2e:
            int r9 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r9 == 0) goto L46
            int r9 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r9 < 0) goto L46
            int r9 = r5.lastPeriodIndex
            if (r7 >= r9) goto L46
            long r0 = r0 - r2
            int r7 = r7 + 1
            com.google.android.exoplayer2.Timeline$Period r9 = r4.getPeriod(r7, r6, r8)
            long r2 = r9.getDurationUs()
            goto L2e
        L46:
            java.lang.Object r4 = r6.uid
            java.lang.Object r4 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            android.util.Pair r4 = android.util.Pair.create(r4, r5)
            return r4
    }

    public int getPreviousWindowIndex(int r3, int r4, boolean r5) {
            r2 = this;
            r0 = 1
            if (r4 == 0) goto L1c
            if (r4 == r0) goto L1b
            r1 = 2
            if (r4 != r1) goto L15
            int r4 = r2.getFirstWindowIndex(r5)
            if (r3 != r4) goto L13
            int r2 = r2.getLastWindowIndex(r5)
            return r2
        L13:
            int r3 = r3 - r0
            return r3
        L15:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>()
            throw r2
        L1b:
            return r3
        L1c:
            int r2 = r2.getFirstWindowIndex(r5)
            if (r3 != r2) goto L24
            r2 = -1
            return r2
        L24:
            int r3 = r3 - r0
            return r3
    }

    public abstract java.lang.Object getUidOfPeriod(int r1);

    public final com.google.android.exoplayer2.Timeline.Window getWindow(int r3, com.google.android.exoplayer2.Timeline.Window r4) {
            r2 = this;
            r0 = 0
            com.google.android.exoplayer2.Timeline$Window r2 = r2.getWindow(r3, r4, r0)
            return r2
    }

    public abstract com.google.android.exoplayer2.Timeline.Window getWindow(int r1, com.google.android.exoplayer2.Timeline.Window r2, long r3);

    @java.lang.Deprecated
    public final com.google.android.exoplayer2.Timeline.Window getWindow(int r3, com.google.android.exoplayer2.Timeline.Window r4, boolean r5) {
            r2 = this;
            r0 = 0
            com.google.android.exoplayer2.Timeline$Window r2 = r2.getWindow(r3, r4, r0)
            return r2
    }

    public abstract int getWindowCount();

    public final boolean isEmpty() {
            r0 = this;
            int r0 = r0.getWindowCount()
            if (r0 != 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public final boolean isLastPeriod(int r1, com.google.android.exoplayer2.Timeline.Period r2, com.google.android.exoplayer2.Timeline.Window r3, int r4, boolean r5) {
            r0 = this;
            int r0 = r0.getNextPeriodIndex(r1, r2, r3, r4, r5)
            r1 = -1
            if (r0 != r1) goto L9
            r0 = 1
            return r0
        L9:
            r0 = 0
            return r0
    }
}
