package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class MediaPeriodQueue {
    private static final int MAXIMUM_BUFFER_AHEAD_PERIODS = 100;
    private static final java.lang.String TAG = "MediaPeriodQueue";
    private com.google.android.exoplayer2.MediaPeriodHolder caching;
    private int length;
    private com.google.android.exoplayer2.MediaPeriodHolder loading;
    private long nextWindowSequenceNumber;
    private java.lang.Object oldFrontPeriodUid;
    private long oldFrontPeriodWindowSequenceNumber;
    private final com.google.android.exoplayer2.Timeline.Period period;
    private com.google.android.exoplayer2.MediaPeriodHolder playing;
    private com.google.android.exoplayer2.MediaPeriodHolder reading;
    private int repeatMode;
    private boolean shuffleModeEnabled;
    private com.google.android.exoplayer2.Timeline timeline;
    private final com.google.android.exoplayer2.Timeline.Window window;

    public MediaPeriodQueue() {
            r1 = this;
            r1.<init>()
            com.google.android.exoplayer2.Timeline$Period r0 = new com.google.android.exoplayer2.Timeline$Period
            r0.<init>()
            r1.period = r0
            com.google.android.exoplayer2.Timeline$Window r0 = new com.google.android.exoplayer2.Timeline$Window
            r0.<init>()
            r1.window = r0
            com.google.android.exoplayer2.Timeline r0 = com.google.android.exoplayer2.Timeline.EMPTY
            r1.timeline = r0
            return
    }

    private boolean areDurationsCompatible(long r3, long r5) {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 == 0) goto L10
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 != 0) goto Le
            goto L10
        Le:
            r2 = 0
            return r2
        L10:
            r2 = 1
            return r2
    }

    private boolean areDurationsSecondRoundCompatible(long r4, long r6) {
            r3 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            r0 = 1
            if (r3 != 0) goto Lb
            return r0
        Lb:
            r1 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = r4 / r1
            long r6 = r6 / r1
            long r4 = r4 - r6
            long r3 = java.lang.Math.abs(r4)
            r5 = 1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L1c
            return r0
        L1c:
            r3 = 0
            return r3
    }

    private boolean canKeepMediaPeriodHolder(com.google.android.exoplayer2.MediaPeriodInfo r5, com.google.android.exoplayer2.MediaPeriodInfo r6) {
            r4 = this;
            long r0 = r5.startPositionUs
            long r2 = r6.startPositionUs
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L14
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r4 = r5.f52481id
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r5 = r6.f52481id
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L14
            r4 = 1
            return r4
        L14:
            r4 = 0
            return r4
    }

    private com.google.android.exoplayer2.MediaPeriodInfo getFirstMediaPeriodInfo(com.google.android.exoplayer2.PlaybackInfo r7) {
            r6 = this;
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r7.periodId
            long r2 = r7.contentPositionUs
            long r4 = r7.startPositionUs
            r0 = r6
            com.google.android.exoplayer2.MediaPeriodInfo r6 = r0.getMediaPeriodInfo(r1, r2, r4)
            return r6
    }

    private com.google.android.exoplayer2.MediaPeriodInfo getFollowingMediaPeriodInfo(com.google.android.exoplayer2.MediaPeriodHolder r23, long r24) {
            r22 = this;
            r0 = r22
            r1 = r23
            com.google.android.exoplayer2.MediaPeriodInfo r2 = r1.info
            long r3 = r1.getRendererOffset()
            long r5 = r2.durationUs
            long r3 = r3 + r5
            long r3 = r3 - r24
            boolean r5 = r2.isLastInTimelinePeriod
            r8 = -1
            r9 = 0
            r11 = 0
            if (r5 == 0) goto Laf
            com.google.android.exoplayer2.Timeline r5 = r0.timeline
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r12 = r2.f52481id
            java.lang.Object r12 = r12.periodUid
            int r14 = r5.getIndexOfPeriod(r12)
            com.google.android.exoplayer2.Timeline r13 = r0.timeline
            com.google.android.exoplayer2.Timeline$Period r15 = r0.period
            com.google.android.exoplayer2.Timeline$Window r5 = r0.window
            int r12 = r0.repeatMode
            r24 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            boolean r6 = r0.shuffleModeEnabled
            r16 = r5
            r18 = r6
            r17 = r12
            int r5 = r13.getNextPeriodIndex(r14, r15, r16, r17, r18)
            if (r5 != r8) goto L3d
            return r11
        L3d:
            com.google.android.exoplayer2.Timeline r6 = r0.timeline
            com.google.android.exoplayer2.Timeline$Period r7 = r0.period
            r8 = 1
            com.google.android.exoplayer2.Timeline$Period r6 = r6.getPeriod(r5, r7, r8)
            int r15 = r6.windowIndex
            com.google.android.exoplayer2.Timeline$Period r6 = r0.period
            java.lang.Object r6 = r6.uid
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r2.f52481id
            long r7 = r2.windowSequenceNumber
            com.google.android.exoplayer2.Timeline r2 = r0.timeline
            com.google.android.exoplayer2.Timeline$Window r12 = r0.window
            com.google.android.exoplayer2.Timeline$Window r2 = r2.getWindow(r15, r12)
            int r2 = r2.firstPeriodIndex
            if (r2 != r5) goto La0
            com.google.android.exoplayer2.Timeline r12 = r0.timeline
            com.google.android.exoplayer2.Timeline$Window r13 = r0.window
            com.google.android.exoplayer2.Timeline$Period r14 = r0.period
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r18 = java.lang.Math.max(r9, r3)
            android.util.Pair r2 = r12.getPeriodPosition(r13, r14, r15, r16, r18)
            if (r2 != 0) goto L72
            return r11
        L72:
            java.lang.Object r6 = r2.first
            java.lang.Object r2 = r2.second
            java.lang.Long r2 = (java.lang.Long) r2
            long r9 = r2.longValue()
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r1.getNext()
            if (r1 == 0) goto L92
            java.lang.Object r2 = r1.uid
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto L92
            com.google.android.exoplayer2.MediaPeriodInfo r1 = r1.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.f52481id
            long r1 = r1.windowSequenceNumber
        L90:
            r7 = r1
            goto L9a
        L92:
            long r1 = r0.nextWindowSequenceNumber
            r3 = 1
            long r3 = r3 + r1
            r0.nextWindowSequenceNumber = r3
            goto L90
        L9a:
            r1 = r6
            r4 = r7
            r2 = r9
            r6 = r24
            goto La4
        La0:
            r1 = r6
            r4 = r7
            r2 = r9
            r6 = r2
        La4:
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r0.resolveMediaPeriodIdForAds(r1, r2, r4)
            r4 = r2
            r2 = r6
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r0.getMediaPeriodInfo(r1, r2, r4)
            return r0
        Laf:
            r24 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r2.f52481id
            com.google.android.exoplayer2.Timeline r5 = r0.timeline
            java.lang.Object r6 = r1.periodUid
            com.google.android.exoplayer2.Timeline$Period r7 = r0.period
            r5.getPeriodByUid(r6, r7)
            boolean r5 = r1.isAd()
            if (r5 == 0) goto L125
            int r5 = r1.adGroupIndex
            com.google.android.exoplayer2.Timeline$Period r6 = r0.period
            int r6 = r6.getAdCountInAdGroup(r5)
            if (r6 != r8) goto Ld0
            return r11
        Ld0:
            com.google.android.exoplayer2.Timeline$Period r7 = r0.period
            int r8 = r1.adIndexInAdGroup
            int r7 = r7.getNextAdIndexToPlay(r5, r8)
            if (r7 >= r6) goto Lf3
            com.google.android.exoplayer2.Timeline$Period r3 = r0.period
            boolean r3 = r3.isAdAvailable(r5, r7)
            if (r3 != 0) goto Le3
            return r11
        Le3:
            java.lang.Object r3 = r1.periodUid
            r6 = r5
            long r4 = r2.contentPositionUs
            r8 = r3
            r2 = r6
            r3 = r7
            long r6 = r1.windowSequenceNumber
            r1 = r8
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r0.getMediaPeriodInfoForAd(r1, r2, r3, r4, r6)
            return r0
        Lf3:
            long r5 = r2.contentPositionUs
            int r2 = (r5 > r24 ? 1 : (r5 == r24 ? 0 : -1))
            if (r2 != 0) goto L119
            com.google.android.exoplayer2.Timeline r12 = r0.timeline
            com.google.android.exoplayer2.Timeline$Window r13 = r0.window
            com.google.android.exoplayer2.Timeline$Period r14 = r0.period
            int r15 = r14.windowIndex
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r18 = java.lang.Math.max(r9, r3)
            android.util.Pair r2 = r12.getPeriodPosition(r13, r14, r15, r16, r18)
            if (r2 != 0) goto L111
            return r11
        L111:
            java.lang.Object r2 = r2.second
            java.lang.Long r2 = (java.lang.Long) r2
            long r5 = r2.longValue()
        L119:
            r2 = r5
            java.lang.Object r4 = r1.periodUid
            r6 = r4
            long r4 = r1.windowSequenceNumber
            r1 = r6
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r0.getMediaPeriodInfoForContent(r1, r2, r4)
            return r0
        L125:
            com.google.android.exoplayer2.Timeline$Period r3 = r0.period
            long r4 = r2.endPositionUs
            int r3 = r3.getAdGroupIndexForPositionUs(r4)
            if (r3 != r8) goto L13d
            java.lang.Object r3 = r1.periodUid
            r4 = r3
            long r2 = r2.durationUs
            r6 = r4
            long r4 = r1.windowSequenceNumber
            r1 = r6
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r0.getMediaPeriodInfoForContent(r1, r2, r4)
            return r0
        L13d:
            com.google.android.exoplayer2.Timeline$Period r4 = r0.period
            int r4 = r4.getFirstAdIndexToPlay(r3)
            com.google.android.exoplayer2.Timeline$Period r5 = r0.period
            boolean r5 = r5.isAdAvailable(r3, r4)
            if (r5 != 0) goto L14c
            return r11
        L14c:
            java.lang.Object r5 = r1.periodUid
            long r6 = r2.durationUs
            long r1 = r1.windowSequenceNumber
            r20 = r1
            r2 = r3
            r3 = r4
            r1 = r5
            r4 = r6
            r6 = r20
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r0.getMediaPeriodInfoForAd(r1, r2, r3, r4, r6)
            return r0
    }

    private com.google.android.exoplayer2.MediaPeriodInfo getMediaPeriodInfo(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r9, long r10, long r12) {
            r8 = this;
            com.google.android.exoplayer2.Timeline r0 = r8.timeline
            java.lang.Object r1 = r9.periodUid
            com.google.android.exoplayer2.Timeline$Period r2 = r8.period
            r0.getPeriodByUid(r1, r2)
            boolean r0 = r9.isAd()
            if (r0 == 0) goto L2c
            com.google.android.exoplayer2.Timeline$Period r12 = r8.period
            int r13 = r9.adGroupIndex
            int r0 = r9.adIndexInAdGroup
            boolean r12 = r12.isAdAvailable(r13, r0)
            if (r12 != 0) goto L1d
            r8 = 0
            return r8
        L1d:
            java.lang.Object r1 = r9.periodUid
            int r2 = r9.adGroupIndex
            int r3 = r9.adIndexInAdGroup
            long r6 = r9.windowSequenceNumber
            r0 = r8
            r4 = r10
            com.google.android.exoplayer2.MediaPeriodInfo r8 = r0.getMediaPeriodInfoForAd(r1, r2, r3, r4, r6)
            return r8
        L2c:
            r0 = r8
            java.lang.Object r1 = r9.periodUid
            long r4 = r9.windowSequenceNumber
            r2 = r12
            com.google.android.exoplayer2.MediaPeriodInfo r8 = r0.getMediaPeriodInfoForContent(r1, r2, r4)
            return r8
    }

    private com.google.android.exoplayer2.MediaPeriodInfo getMediaPeriodInfoForAd(java.lang.Object r13, int r14, int r15, long r16, long r18) {
            r12 = this;
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r18
            r0.<init>(r1, r2, r3, r4)
            com.google.android.exoplayer2.Timeline r13 = r12.timeline
            java.lang.Object r1 = r0.periodUid
            com.google.android.exoplayer2.Timeline$Period r4 = r12.period
            com.google.android.exoplayer2.Timeline$Period r13 = r13.getPeriodByUid(r1, r4)
            int r1 = r0.adGroupIndex
            int r4 = r0.adIndexInAdGroup
            long r8 = r13.getAdDurationUs(r1, r4)
            com.google.android.exoplayer2.Timeline$Period r13 = r12.period
            int r13 = r13.getFirstAdIndexToPlay(r14)
            if (r15 != r13) goto L2d
            com.google.android.exoplayer2.Timeline$Period r12 = r12.period
            long r12 = r12.getAdResumePositionUs()
        L2a:
            r2 = r12
            r1 = r0
            goto L30
        L2d:
            r12 = 0
            goto L2a
        L30:
            com.google.android.exoplayer2.MediaPeriodInfo r0 = new com.google.android.exoplayer2.MediaPeriodInfo
            r10 = 0
            r11 = 0
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4 = r16
            r0.<init>(r1, r2, r4, r6, r8, r10, r11)
            return r0
    }

    private com.google.android.exoplayer2.MediaPeriodInfo getMediaPeriodInfoForContent(java.lang.Object r14, long r15, long r17) {
            r13 = this;
            com.google.android.exoplayer2.Timeline$Period r0 = r13.period
            r3 = r15
            int r0 = r0.getAdGroupIndexAfterPositionUs(r3)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId
            r5 = r17
            r2.<init>(r14, r5, r0)
            boolean r11 = r13.isLastInPeriod(r2)
            boolean r12 = r13.isLastInTimeline(r2, r11)
            r14 = -1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == r14) goto L26
            com.google.android.exoplayer2.Timeline$Period r14 = r13.period
            long r0 = r14.getAdGroupTimeUs(r0)
            r7 = r0
            goto L27
        L26:
            r7 = r5
        L27:
            int r14 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r14 == 0) goto L34
            r0 = -9223372036854775808
            int r14 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r14 != 0) goto L32
            goto L34
        L32:
            r9 = r7
            goto L39
        L34:
            com.google.android.exoplayer2.Timeline$Period r13 = r13.period
            long r13 = r13.durationUs
            r9 = r13
        L39:
            com.google.android.exoplayer2.MediaPeriodInfo r1 = new com.google.android.exoplayer2.MediaPeriodInfo
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.<init>(r2, r3, r5, r7, r9, r11, r12)
            return r1
    }

    private boolean isLastInPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1) {
            r0 = this;
            boolean r0 = r1.isAd()
            if (r0 != 0) goto Ld
            int r0 = r1.nextAdGroupIndex
            r1 = -1
            if (r0 != r1) goto Ld
            r0 = 1
            return r0
        Ld:
            r0 = 0
            return r0
    }

    private boolean isLastInTimeline(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r8, boolean r9) {
            r7 = this;
            com.google.android.exoplayer2.Timeline r0 = r7.timeline
            java.lang.Object r8 = r8.periodUid
            int r2 = r0.getIndexOfPeriod(r8)
            com.google.android.exoplayer2.Timeline r8 = r7.timeline
            com.google.android.exoplayer2.Timeline$Period r0 = r7.period
            com.google.android.exoplayer2.Timeline$Period r8 = r8.getPeriod(r2, r0)
            int r8 = r8.windowIndex
            com.google.android.exoplayer2.Timeline r0 = r7.timeline
            com.google.android.exoplayer2.Timeline$Window r1 = r7.window
            com.google.android.exoplayer2.Timeline$Window r8 = r0.getWindow(r8, r1)
            boolean r8 = r8.isDynamic
            if (r8 != 0) goto L32
            com.google.android.exoplayer2.Timeline r1 = r7.timeline
            com.google.android.exoplayer2.Timeline$Period r3 = r7.period
            com.google.android.exoplayer2.Timeline$Window r4 = r7.window
            int r5 = r7.repeatMode
            boolean r6 = r7.shuffleModeEnabled
            boolean r7 = r1.isLastPeriod(r2, r3, r4, r5, r6)
            if (r7 == 0) goto L32
            if (r9 == 0) goto L32
            r7 = 1
            return r7
        L32:
            r7 = 0
            return r7
    }

    private com.google.android.exoplayer2.source.MediaSource.MediaPeriodId resolveMediaPeriodIdForAds(java.lang.Object r3, long r4, long r6) {
            r2 = this;
            com.google.android.exoplayer2.Timeline r0 = r2.timeline
            com.google.android.exoplayer2.Timeline$Period r1 = r2.period
            r0.getPeriodByUid(r3, r1)
            com.google.android.exoplayer2.Timeline$Period r0 = r2.period
            int r0 = r0.getAdGroupIndexForPositionUs(r4)
            r1 = -1
            if (r0 != r1) goto L1c
            com.google.android.exoplayer2.Timeline$Period r2 = r2.period
            int r2 = r2.getAdGroupIndexAfterPositionUs(r4)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r4 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId
            r4.<init>(r3, r6, r2)
            return r4
        L1c:
            com.google.android.exoplayer2.Timeline$Period r2 = r2.period
            int r5 = r2.getFirstAdIndexToPlay(r0)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId
            r4 = r0
            r2.<init>(r3, r4, r5, r6)
            return r2
    }

    private long resolvePeriodIndexToWindowSequenceNumber(java.lang.Object r7) {
            r6 = this;
            com.google.android.exoplayer2.Timeline r0 = r6.timeline
            com.google.android.exoplayer2.Timeline$Period r1 = r6.period
            com.google.android.exoplayer2.Timeline$Period r0 = r0.getPeriodByUid(r7, r1)
            int r0 = r0.windowIndex
            java.lang.Object r1 = r6.oldFrontPeriodUid
            r2 = -1
            if (r1 == 0) goto L26
            com.google.android.exoplayer2.Timeline r3 = r6.timeline
            int r1 = r3.getIndexOfPeriod(r1)
            if (r1 == r2) goto L26
            com.google.android.exoplayer2.Timeline r3 = r6.timeline
            com.google.android.exoplayer2.Timeline$Period r4 = r6.period
            com.google.android.exoplayer2.Timeline$Period r1 = r3.getPeriod(r1, r4)
            int r1 = r1.windowIndex
            if (r1 != r0) goto L26
            long r6 = r6.oldFrontPeriodWindowSequenceNumber
            return r6
        L26:
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r6.playing
        L28:
            if (r1 == 0) goto L3e
            java.lang.Object r3 = r1.uid
            boolean r3 = r3.equals(r7)
            if (r3 == 0) goto L39
            com.google.android.exoplayer2.MediaPeriodInfo r6 = r1.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r6 = r6.f52481id
            long r6 = r6.windowSequenceNumber
            return r6
        L39:
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r1.getNext()
            goto L28
        L3e:
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r6.playing
        L40:
            if (r1 == 0) goto L64
            com.google.android.exoplayer2.Timeline r3 = r6.timeline
            java.lang.Object r4 = r1.uid
            int r3 = r3.getIndexOfPeriod(r4)
            if (r3 == r2) goto L5f
            com.google.android.exoplayer2.Timeline r4 = r6.timeline
            com.google.android.exoplayer2.Timeline$Period r5 = r6.period
            com.google.android.exoplayer2.Timeline$Period r3 = r4.getPeriod(r3, r5)
            int r3 = r3.windowIndex
            if (r3 != r0) goto L5f
            com.google.android.exoplayer2.MediaPeriodInfo r6 = r1.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r6 = r6.f52481id
            long r6 = r6.windowSequenceNumber
            return r6
        L5f:
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r1.getNext()
            goto L40
        L64:
            long r0 = r6.nextWindowSequenceNumber
            r2 = 1
            long r2 = r2 + r0
            r6.nextWindowSequenceNumber = r2
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r6.playing
            if (r2 != 0) goto L73
            r6.oldFrontPeriodUid = r7
            r6.oldFrontPeriodWindowSequenceNumber = r0
        L73:
            return r0
    }

    private boolean updateForPlaybackModeChange() {
            r8 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r8.playing
            r1 = 1
            if (r0 != 0) goto L6
            return r1
        L6:
            com.google.android.exoplayer2.Timeline r2 = r8.timeline
            java.lang.Object r3 = r0.uid
            int r2 = r2.getIndexOfPeriod(r3)
            r3 = r2
        Lf:
            com.google.android.exoplayer2.Timeline r2 = r8.timeline
            com.google.android.exoplayer2.Timeline$Period r4 = r8.period
            com.google.android.exoplayer2.Timeline$Window r5 = r8.window
            int r6 = r8.repeatMode
            boolean r7 = r8.shuffleModeEnabled
            int r3 = r2.getNextPeriodIndex(r3, r4, r5, r6, r7)
        L1d:
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r0.getNext()
            if (r2 == 0) goto L2e
            com.google.android.exoplayer2.MediaPeriodInfo r2 = r0.info
            boolean r2 = r2.isLastInTimelinePeriod
            if (r2 != 0) goto L2e
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getNext()
            goto L1d
        L2e:
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r0.getNext()
            r4 = -1
            if (r3 == r4) goto L45
            if (r2 != 0) goto L38
            goto L45
        L38:
            com.google.android.exoplayer2.Timeline r4 = r8.timeline
            java.lang.Object r5 = r2.uid
            int r4 = r4.getIndexOfPeriod(r5)
            if (r4 == r3) goto L43
            goto L45
        L43:
            r0 = r2
            goto Lf
        L45:
            boolean r2 = r8.removeAfter(r0)
            com.google.android.exoplayer2.MediaPeriodInfo r3 = r0.info
            com.google.android.exoplayer2.MediaPeriodInfo r8 = r8.getUpdatedMediaPeriodInfo(r3)
            r0.info = r8
            r8 = r2 ^ 1
            return r8
    }

    public com.google.android.exoplayer2.MediaPeriodHolder advancePlayingPeriod() {
            r3 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r3.playing
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r3.reading
            if (r0 != r2) goto L10
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getNext()
            r3.reading = r0
        L10:
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r3.playing
            r0.release()
            int r0 = r3.length
            int r0 = r0 + (-1)
            r3.length = r0
            if (r0 != 0) goto L2d
            r3.loading = r1
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r3.playing
            java.lang.Object r1 = r0.uid
            r3.oldFrontPeriodUid = r1
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r0.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.f52481id
            long r0 = r0.windowSequenceNumber
            r3.oldFrontPeriodWindowSequenceNumber = r0
        L2d:
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r3.playing
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getNext()
            r3.playing = r0
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r3.reading
            if (r1 == 0) goto L45
            java.lang.Object r0 = r0.uid
            java.util.Objects.toString(r0)
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r3.reading
            java.lang.Object r0 = r0.uid
            java.util.Objects.toString(r0)
        L45:
            com.google.android.exoplayer2.MediaPeriodHolder r3 = r3.playing
            return r3
    }

    public com.google.android.exoplayer2.MediaPeriodHolder advancePlayingPeriodWithoutReleasing() {
            r3 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r3.playing
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r3.reading
            if (r0 != r2) goto L10
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getNext()
            r3.reading = r0
        L10:
            int r0 = r3.length
            int r0 = r0 + (-1)
            r3.length = r0
            if (r0 != 0) goto L28
            r3.loading = r1
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r3.playing
            java.lang.Object r1 = r0.uid
            r3.oldFrontPeriodUid = r1
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r0.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.f52481id
            long r0 = r0.windowSequenceNumber
            r3.oldFrontPeriodWindowSequenceNumber = r0
        L28:
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r3.playing
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getNext()
            r3.playing = r0
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r3.reading
            if (r1 == 0) goto L40
            java.lang.Object r0 = r0.uid
            java.util.Objects.toString(r0)
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r3.reading
            java.lang.Object r0 = r0.uid
            java.util.Objects.toString(r0)
        L40:
            com.google.android.exoplayer2.MediaPeriodHolder r3 = r3.playing
            return r3
    }

    public com.google.android.exoplayer2.MediaPeriodHolder advanceReadingPeriod() {
            r1 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r1.reading
            if (r0 == 0) goto Lc
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getNext()
            if (r0 == 0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r1.reading
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getNext()
            r1.reading = r0
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r1.playing
            java.lang.Object r0 = r0.uid
            java.util.Objects.toString(r0)
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r1.reading
            java.lang.Object r0 = r0.uid
            java.util.Objects.toString(r0)
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r1.reading
            return r1
    }

    public void clear(boolean r5) {
            r4 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r4.playing
            r1 = 0
            if (r0 == 0) goto L1c
            if (r5 == 0) goto La
            java.lang.Object r5 = r0.uid
            goto Lb
        La:
            r5 = r1
        Lb:
            r4.oldFrontPeriodUid = r5
            com.google.android.exoplayer2.MediaPeriodInfo r5 = r0.info
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r5 = r5.f52481id
            long r2 = r5.windowSequenceNumber
            r4.oldFrontPeriodWindowSequenceNumber = r2
            r4.removeAfter(r0)
            r0.release()
            goto L20
        L1c:
            if (r5 != 0) goto L20
            r4.oldFrontPeriodUid = r1
        L20:
            r4.playing = r1
            r4.loading = r1
            r4.reading = r1
            r5 = 0
            r4.length = r5
            r4.resetCaching()
            return
    }

    public com.google.android.exoplayer2.MediaPeriodHolder enqueueNextCachingMediaPeriodHolder(com.google.android.exoplayer2.Renderer[] r14, com.google.android.exoplayer2.RendererCapabilities[] r15, com.google.android.exoplayer2.trackselection.TrackSelector r16, com.google.android.exoplayer2.upstream.Allocator r17, com.google.android.exoplayer2.source.MediaSource r18, com.google.android.exoplayer2.MediaPeriodInfo r19, com.google.android.exoplayer2.trackselection.TrackSelectorResult r20) {
            r13 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r14 = r13.loading
            long r0 = r14.getRendererOffset()
            com.google.android.exoplayer2.MediaPeriodHolder r14 = r13.loading
            com.google.android.exoplayer2.MediaPeriodInfo r14 = r14.info
            long r2 = r14.durationUs
            long r6 = r0 + r2
            r13.resetCaching()
            com.google.android.exoplayer2.MediaPeriodHolder r4 = new com.google.android.exoplayer2.MediaPeriodHolder
            r5 = r15
            r8 = r16
            r9 = r17
            r10 = r18
            r11 = r19
            r12 = r20
            r4.<init>(r5, r6, r8, r9, r10, r11, r12)
            r13.caching = r4
            return r4
    }

    public com.google.android.exoplayer2.MediaPeriodHolder enqueueNextMediaPeriodHolder(com.google.android.exoplayer2.RendererCapabilities[] r11, com.google.android.exoplayer2.trackselection.TrackSelector r12, com.google.android.exoplayer2.upstream.Allocator r13, com.google.android.exoplayer2.source.MediaSource r14, com.google.android.exoplayer2.MediaPeriodInfo r15, com.google.android.exoplayer2.trackselection.TrackSelectorResult r16) {
            r10 = this;
            r10.resetCaching()
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r10.loading
            if (r1 != 0) goto L1f
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r15.f52481id
            boolean r1 = r1.isAd()
            if (r1 == 0) goto L1c
            long r1 = r15.contentPositionUs
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L1c
        L1a:
            r3 = r1
            goto L2e
        L1c:
            r1 = 0
            goto L1a
        L1f:
            long r1 = r1.getRendererOffset()
            com.google.android.exoplayer2.MediaPeriodHolder r3 = r10.loading
            com.google.android.exoplayer2.MediaPeriodInfo r3 = r3.info
            long r3 = r3.durationUs
            long r1 = r1 + r3
            long r3 = r15.startPositionUs
            long r1 = r1 - r3
            goto L1a
        L2e:
            com.google.android.exoplayer2.MediaPeriodHolder r1 = new com.google.android.exoplayer2.MediaPeriodHolder
            r2 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            r9 = r16
            r1.<init>(r2, r3, r5, r6, r7, r8, r9)
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r10.loading
            if (r2 == 0) goto L47
            r1.setPrevious(r2)
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r10.loading
            r2.setNext(r1)
            goto L4b
        L47:
            r10.playing = r1
            r10.reading = r1
        L4b:
            r2 = 0
            r10.oldFrontPeriodUid = r2
            r10.loading = r1
            int r2 = r10.length
            int r2 = r2 + 1
            r10.length = r2
            java.lang.Object r0 = r1.uid
            java.util.Objects.toString(r0)
            return r1
    }

    public int getBufferAheadPeriods() {
            r0 = this;
            int r0 = r0.length
            return r0
    }

    public com.google.android.exoplayer2.MediaPeriodHolder getCachingPeriod() {
            r0 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.caching
            return r0
    }

    public int getLength() {
            r0 = this;
            int r0 = r0.length
            return r0
    }

    public com.google.android.exoplayer2.MediaPeriodHolder getLoadingPeriod() {
            r0 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.loading
            return r0
    }

    public com.google.android.exoplayer2.MediaPeriodInfo getNextCachingMediaPeriodInfo() {
            r8 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r8.loading
            r1 = 0
            if (r0 == 0) goto L44
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r8.playing
            if (r2 != 0) goto La
            goto L44
        La:
            long r2 = r0.getRendererOffset()
            com.google.android.exoplayer2.MediaPeriodHolder r4 = r8.loading
            com.google.android.exoplayer2.MediaPeriodInfo r4 = r4.info
            long r4 = r4.durationUs
            long r2 = r2 + r4
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r8.getFollowingMediaPeriodInfo(r0, r2)
            if (r0 != 0) goto L1c
            return r1
        L1c:
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r0.f52481id     // Catch: java.lang.Exception -> L44
            java.lang.Object r2 = r2.periodUid     // Catch: java.lang.Exception -> L44
            java.lang.Long r2 = (java.lang.Long) r2     // Catch: java.lang.Exception -> L44
            long r2 = r2.longValue()     // Catch: java.lang.Exception -> L44
            com.google.android.exoplayer2.MediaPeriodHolder r4 = r8.loading     // Catch: java.lang.Exception -> L44
            java.lang.Object r4 = r4.uid     // Catch: java.lang.Exception -> L44
            java.lang.Long r4 = (java.lang.Long) r4     // Catch: java.lang.Exception -> L44
            long r4 = r4.longValue()     // Catch: java.lang.Exception -> L44
            com.google.android.exoplayer2.MediaPeriodHolder r8 = r8.playing     // Catch: java.lang.Exception -> L44
            java.lang.Object r8 = r8.uid     // Catch: java.lang.Exception -> L44
            java.lang.Long r8 = (java.lang.Long) r8     // Catch: java.lang.Exception -> L44
            long r6 = r8.longValue()     // Catch: java.lang.Exception -> L44
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 == 0) goto L44
            int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r8 != 0) goto L43
            goto L44
        L43:
            return r0
        L44:
            return r1
    }

    public com.google.android.exoplayer2.MediaPeriodInfo getNextMediaPeriodInfo(long r2, com.google.android.exoplayer2.PlaybackInfo r4) {
            r1 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r1.loading
            if (r0 != 0) goto L9
            com.google.android.exoplayer2.MediaPeriodInfo r1 = r1.getFirstMediaPeriodInfo(r4)
            return r1
        L9:
            com.google.android.exoplayer2.MediaPeriodInfo r1 = r1.getFollowingMediaPeriodInfo(r0, r2)
            return r1
    }

    public com.google.android.exoplayer2.MediaPeriodHolder getPlayingPeriod() {
            r0 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.playing
            return r0
    }

    public com.google.android.exoplayer2.MediaPeriodHolder getReadingPeriod() {
            r0 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.reading
            return r0
    }

    public com.google.android.exoplayer2.MediaPeriodInfo getUpdatedMediaPeriodInfo(com.google.android.exoplayer2.MediaPeriodInfo r13) {
            r12 = this;
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r13.f52481id
            boolean r10 = r12.isLastInPeriod(r1)
            boolean r11 = r12.isLastInTimeline(r1, r10)
            com.google.android.exoplayer2.Timeline r0 = r12.timeline
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r13.f52481id
            java.lang.Object r2 = r2.periodUid
            com.google.android.exoplayer2.Timeline$Period r3 = r12.period
            r0.getPeriodByUid(r2, r3)
            boolean r0 = r1.isAd()
            if (r0 == 0) goto L27
            com.google.android.exoplayer2.Timeline$Period r12 = r12.period
            int r0 = r1.adGroupIndex
            int r2 = r1.adIndexInAdGroup
            long r2 = r12.getAdDurationUs(r0, r2)
        L25:
            r8 = r2
            goto L3f
        L27:
            long r2 = r13.endPositionUs
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L38
            r4 = -9223372036854775808
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L25
        L38:
            com.google.android.exoplayer2.Timeline$Period r12 = r12.period
            long r2 = r12.getDurationUs()
            goto L25
        L3f:
            com.google.android.exoplayer2.MediaPeriodInfo r0 = new com.google.android.exoplayer2.MediaPeriodInfo
            long r2 = r13.startPositionUs
            long r4 = r13.contentPositionUs
            long r6 = r13.endPositionUs
            r0.<init>(r1, r2, r4, r6, r8, r10, r11)
            return r0
    }

    public boolean isLoading(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.loading
            if (r0 == 0) goto La
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.mediaPeriod
            if (r0 != r1) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public void reevaluateBuffer(long r1) {
            r0 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.loading
            if (r0 == 0) goto L7
            r0.reevaluateBuffer(r1)
        L7:
            return
    }

    public boolean removeAfter(com.google.android.exoplayer2.MediaPeriodHolder r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 == 0) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            com.google.android.exoplayer2.util.Assertions.checkState(r2)
            r3.loading = r4
        Lc:
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r4.getNext()
            if (r2 == 0) goto L28
            com.google.android.exoplayer2.MediaPeriodHolder r4 = r4.getNext()
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r3.reading
            if (r4 != r2) goto L1f
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r3.playing
            r3.reading = r0
            r0 = r1
        L1f:
            r4.release()
            int r2 = r3.length
            int r2 = r2 - r1
            r3.length = r2
            goto Lc
        L28:
            com.google.android.exoplayer2.MediaPeriodHolder r3 = r3.loading
            r4 = 0
            r3.setNext(r4)
            return r0
    }

    public void resetCaching() {
            r1 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r1.caching
            if (r0 == 0) goto La
            r0.release()
            r0 = 0
            r1.caching = r0
        La:
            return
    }

    public com.google.android.exoplayer2.source.MediaSource.MediaPeriodId resolveMediaPeriodIdForAds(java.lang.Object r7, long r8) {
            r6 = this;
            long r4 = r6.resolvePeriodIndexToWindowSequenceNumber(r7)
            r0 = r6
            r1 = r7
            r2 = r8
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r6 = r0.resolveMediaPeriodIdForAds(r1, r2, r4)
            return r6
    }

    public com.google.android.exoplayer2.MediaPeriodHolder setReadingPeriodAsPlayingPeriod() {
            r2 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r2.playing
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r2.reading
            if (r0 != r1) goto L10
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getNext()
            r2.reading = r0
        L10:
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r2.playing
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r0.getNext()
            r2.playing = r0
            java.lang.Object r0 = r0.uid
            java.util.Objects.toString(r0)
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r2.reading
            java.lang.Object r0 = r0.uid
            java.util.Objects.toString(r0)
            com.google.android.exoplayer2.MediaPeriodHolder r2 = r2.playing
            return r2
    }

    public void setTimeline(com.google.android.exoplayer2.Timeline r1) {
            r0 = this;
            r0.timeline = r1
            return
    }

    public boolean shouldLoadNextMediaPeriod() {
            r7 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r7.loading
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2a
            com.google.android.exoplayer2.MediaPeriodInfo r3 = r0.info
            boolean r3 = r3.isFinal
            if (r3 != 0) goto L28
            boolean r0 = r0.isFullyBuffered()
            if (r0 == 0) goto L28
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r7.loading
            com.google.android.exoplayer2.MediaPeriodInfo r0 = r0.info
            long r3 = r0.durationUs
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L28
            int r0 = r7.length
            r3 = 100
            if (r0 >= r3) goto L28
            goto L2a
        L28:
            r0 = r2
            goto L2b
        L2a:
            r0 = r1
        L2b:
            if (r0 == 0) goto L42
            com.google.android.exoplayer2.MediaPeriodHolder r3 = r7.loading
            if (r3 != 0) goto L32
            goto L33
        L32:
            r1 = r2
        L33:
            if (r1 != 0) goto L42
            com.google.android.exoplayer2.MediaPeriodInfo r1 = r3.info
            boolean r1 = r1.isFinal
            r3.isFullyBuffered()
            com.google.android.exoplayer2.MediaPeriodHolder r7 = r7.loading
            com.google.android.exoplayer2.MediaPeriodInfo r7 = r7.info
            long r1 = r7.durationUs
        L42:
            return r0
    }

    public boolean updateQueuedPeriods(long r9, long r11) {
            r8 = this;
            com.google.android.exoplayer2.MediaPeriodHolder r0 = r8.playing
            r1 = 0
        L3:
            r2 = 1
            if (r0 == 0) goto L73
            com.google.android.exoplayer2.MediaPeriodInfo r3 = r0.info
            if (r1 != 0) goto Lf
            com.google.android.exoplayer2.MediaPeriodInfo r1 = r8.getUpdatedMediaPeriodInfo(r3)
            goto L28
        Lf:
            com.google.android.exoplayer2.MediaPeriodInfo r4 = r8.getFollowingMediaPeriodInfo(r1, r9)
            if (r4 != 0) goto L1b
            boolean r8 = r8.removeAfter(r1)
            r8 = r8 ^ r2
            return r8
        L1b:
            boolean r5 = r8.canKeepMediaPeriodHolder(r3, r4)
            if (r5 != 0) goto L27
            boolean r8 = r8.removeAfter(r1)
            r8 = r8 ^ r2
            return r8
        L27:
            r1 = r4
        L28:
            long r4 = r3.contentPositionUs
            com.google.android.exoplayer2.MediaPeriodInfo r4 = r1.copyWithContentPositionUs(r4)
            r0.info = r4
            long r3 = r3.durationUs
            long r5 = r1.durationUs
            boolean r3 = r8.areDurationsSecondRoundCompatible(r3, r5)
            if (r3 != 0) goto L6b
            long r9 = r1.durationUs
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r1 != 0) goto L4b
            r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L4f
        L4b:
            long r9 = r0.toRendererTime(r9)
        L4f:
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r8.reading
            r3 = 0
            if (r0 != r1) goto L60
            r4 = -9223372036854775808
            int r1 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r1 == 0) goto L5e
            int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r9 < 0) goto L60
        L5e:
            r9 = r2
            goto L61
        L60:
            r9 = r3
        L61:
            boolean r8 = r8.removeAfter(r0)
            if (r8 != 0) goto L6a
            if (r9 != 0) goto L6a
            return r2
        L6a:
            return r3
        L6b:
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r0.getNext()
            r7 = r1
            r1 = r0
            r0 = r7
            goto L3
        L73:
            return r2
    }

    public boolean updateRepeatMode(int r1) {
            r0 = this;
            r0.repeatMode = r1
            boolean r0 = r0.updateForPlaybackModeChange()
            return r0
    }

    public boolean updateShuffleModeEnabled(boolean r1) {
            r0 = this;
            r0.shuffleModeEnabled = r1
            boolean r0 = r0.updateForPlaybackModeChange()
            return r0
    }
}
