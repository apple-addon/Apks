package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SinglePeriodTimeline extends com.google.android.exoplayer2.Timeline {
    private static final java.lang.Object UID = null;
    private final boolean isDynamic;
    private final boolean isLive;
    private final boolean isSeekable;
    private final java.lang.Object manifest;
    private final long periodDurationUs;
    private final long presentationStartTimeMs;
    private final java.lang.Object tag;
    private final long windowDefaultStartPositionUs;
    private final long windowDurationUs;
    private final long windowPositionInPeriodUs;
    private final long windowStartTimeMs;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.google.android.exoplayer2.source.SinglePeriodTimeline.UID = r0
            return
    }

    public SinglePeriodTimeline(long r1, long r3, long r5, long r7, long r9, long r11, boolean r13, boolean r14, boolean r15, java.lang.Object r16, java.lang.Object r17) {
            r0 = this;
            r0.<init>()
            r0.presentationStartTimeMs = r1
            r0.windowStartTimeMs = r3
            r0.periodDurationUs = r5
            r0.windowDurationUs = r7
            r0.windowPositionInPeriodUs = r9
            r0.windowDefaultStartPositionUs = r11
            r0.isSeekable = r13
            r0.isDynamic = r14
            r0.isLive = r15
            r1 = r16
            r0.manifest = r1
            r1 = r17
            r0.tag = r1
            return
    }

    public SinglePeriodTimeline(long r19, long r21, long r23, long r25, boolean r27, boolean r28, boolean r29, java.lang.Object r30, java.lang.Object r31) {
            r18 = this;
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0 = r18
            r5 = r19
            r7 = r21
            r9 = r23
            r11 = r25
            r13 = r27
            r14 = r28
            r15 = r29
            r16 = r30
            r17 = r31
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r14, r15, r16, r17)
            return
    }

    public SinglePeriodTimeline(long r9, boolean r11, boolean r12, boolean r13) {
            r8 = this;
            r6 = 0
            r7 = 0
            r0 = r8
            r1 = r9
            r3 = r11
            r4 = r12
            r5 = r13
            r0.<init>(r1, r3, r4, r5, r6, r7)
            return
    }

    public SinglePeriodTimeline(long r15, boolean r17, boolean r18, boolean r19, java.lang.Object r20, java.lang.Object r21) {
            r14 = this;
            r5 = 0
            r7 = 0
            r3 = r15
            r0 = r14
            r1 = r15
            r9 = r17
            r10 = r18
            r11 = r19
            r12 = r20
            r13 = r21
            r0.<init>(r1, r3, r5, r7, r9, r10, r11, r12, r13)
            return
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getIndexOfPeriod(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = com.google.android.exoplayer2.source.SinglePeriodTimeline.UID
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La
            r0 = 0
            return r0
        La:
            r0 = -1
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public com.google.android.exoplayer2.Timeline.Period getPeriod(int r9, com.google.android.exoplayer2.Timeline.Period r10, boolean r11) {
            r8 = this;
            r0 = 0
            r1 = 1
            com.google.android.exoplayer2.util.Assertions.checkIndex(r9, r0, r1)
            if (r11 == 0) goto Lb
            java.lang.Object r9 = com.google.android.exoplayer2.source.SinglePeriodTimeline.UID
        L9:
            r2 = r9
            goto Ld
        Lb:
            r9 = 0
            goto L9
        Ld:
            long r4 = r8.periodDurationUs
            long r8 = r8.windowPositionInPeriodUs
            long r6 = -r8
            r1 = 0
            r3 = 0
            r0 = r10
            com.google.android.exoplayer2.Timeline$Period r8 = r0.set(r1, r2, r3, r4, r6)
            return r8
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getPeriodCount() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public java.lang.Object getUidOfPeriod(int r2) {
            r1 = this;
            r1 = 0
            r0 = 1
            com.google.android.exoplayer2.util.Assertions.checkIndex(r2, r1, r0)
            java.lang.Object r1 = com.google.android.exoplayer2.source.SinglePeriodTimeline.UID
            return r1
    }

    @Override // com.google.android.exoplayer2.Timeline
    public com.google.android.exoplayer2.Timeline.Window getWindow(int r23, com.google.android.exoplayer2.Timeline.Window r24, long r25) {
            r22 = this;
            r0 = r22
            r1 = 0
            r2 = 1
            r3 = r23
            com.google.android.exoplayer2.util.Assertions.checkIndex(r3, r1, r2)
            long r1 = r0.windowDefaultStartPositionUs
            boolean r12 = r0.isDynamic
            if (r12 == 0) goto L29
            r3 = 0
            int r3 = (r25 > r3 ? 1 : (r25 == r3 ? 0 : -1))
            if (r3 == 0) goto L29
            long r3 = r0.windowDurationUs
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L22
        L20:
            r14 = r5
            goto L2a
        L22:
            long r1 = r1 + r25
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L29
            goto L20
        L29:
            r14 = r1
        L2a:
            java.lang.Object r4 = com.google.android.exoplayer2.Timeline.Window.SINGLE_WINDOW_UID
            java.lang.Object r5 = r0.tag
            java.lang.Object r6 = r0.manifest
            long r7 = r0.presentationStartTimeMs
            long r9 = r0.windowStartTimeMs
            boolean r11 = r0.isSeekable
            boolean r13 = r0.isLive
            long r1 = r0.windowDurationUs
            r19 = 0
            r16 = r1
            long r0 = r0.windowPositionInPeriodUs
            r18 = 0
            r3 = r24
            r20 = r0
            com.google.android.exoplayer2.Timeline$Window r0 = r3.set(r4, r5, r6, r7, r9, r11, r12, r13, r14, r16, r18, r19, r20)
            return r0
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getWindowCount() {
            r0 = this;
            r0 = 1
            return r0
    }
}
