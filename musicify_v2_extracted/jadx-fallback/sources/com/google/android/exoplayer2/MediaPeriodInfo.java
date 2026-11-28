package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MediaPeriodInfo {
    public final long contentPositionUs;
    public final long durationUs;
    public final long endPositionUs;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.MediaSource.MediaPeriodId f52481id;
    public final boolean isFinal;
    public final boolean isLastInTimelinePeriod;
    public final long startPositionUs;

    public MediaPeriodInfo(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1, long r2, long r4, long r6, long r8, boolean r10, boolean r11) {
            r0 = this;
            r0.<init>()
            r0.f52481id = r1
            r0.startPositionUs = r2
            r0.contentPositionUs = r4
            r0.endPositionUs = r6
            r0.durationUs = r8
            r0.isLastInTimelinePeriod = r10
            r0.isFinal = r11
            return
    }

    public com.google.android.exoplayer2.MediaPeriodInfo copyWithContentPositionUs(long r14) {
            r13 = this;
            long r0 = r13.contentPositionUs
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 != 0) goto L7
            return r13
        L7:
            com.google.android.exoplayer2.MediaPeriodInfo r1 = new com.google.android.exoplayer2.MediaPeriodInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r13.f52481id
            long r3 = r13.startPositionUs
            long r7 = r13.endPositionUs
            long r9 = r13.durationUs
            boolean r11 = r13.isLastInTimelinePeriod
            boolean r12 = r13.isFinal
            r5 = r14
            r1.<init>(r2, r3, r5, r7, r9, r11, r12)
            return r1
    }

    public com.google.android.exoplayer2.MediaPeriodInfo copyWithStartPositionUs(long r14) {
            r13 = this;
            long r0 = r13.startPositionUs
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 != 0) goto L7
            return r13
        L7:
            com.google.android.exoplayer2.MediaPeriodInfo r1 = new com.google.android.exoplayer2.MediaPeriodInfo
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r13.f52481id
            long r5 = r13.contentPositionUs
            long r7 = r13.endPositionUs
            long r9 = r13.durationUs
            boolean r11 = r13.isLastInTimelinePeriod
            boolean r12 = r13.isFinal
            r3 = r14
            r1.<init>(r2, r3, r5, r7, r9, r11, r12)
            return r1
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L49
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<com.google.android.exoplayer2.MediaPeriodInfo> r3 = com.google.android.exoplayer2.MediaPeriodInfo.class
            if (r3 == r2) goto L10
            goto L49
        L10:
            com.google.android.exoplayer2.MediaPeriodInfo r7 = (com.google.android.exoplayer2.MediaPeriodInfo) r7
            long r2 = r6.startPositionUs
            long r4 = r7.startPositionUs
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L49
            long r2 = r6.contentPositionUs
            long r4 = r7.contentPositionUs
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L49
            long r2 = r6.endPositionUs
            long r4 = r7.endPositionUs
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L49
            long r2 = r6.durationUs
            long r4 = r7.durationUs
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L49
            boolean r2 = r6.isLastInTimelinePeriod
            boolean r3 = r7.isLastInTimelinePeriod
            if (r2 != r3) goto L49
            boolean r2 = r6.isFinal
            boolean r3 = r7.isFinal
            if (r2 != r3) goto L49
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r6 = r6.f52481id
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r7 = r7.f52481id
            boolean r6 = com.google.android.exoplayer2.util.Util.areEqual(r6, r7)
            if (r6 == 0) goto L49
            return r0
        L49:
            return r1
    }

    public int hashCode() {
            r3 = this;
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r3.f52481id
            int r0 = r0.hashCode()
            int r0 = r0 + 527
            int r0 = r0 * 31
            long r1 = r3.startPositionUs
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.contentPositionUs
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.endPositionUs
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.durationUs
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.isLastInTimelinePeriod
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r3 = r3.isFinal
            int r0 = r0 + r3
            return r0
    }
}
