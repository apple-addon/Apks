package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface MediaSource {

    /* JADX INFO: compiled from: MusicApp */
    public static final class MediaPeriodId {
        public final int adGroupIndex;
        public final int adIndexInAdGroup;
        public final int nextAdGroupIndex;
        public final java.lang.Object periodUid;
        public final long windowSequenceNumber;

        public MediaPeriodId(java.lang.Object r3) {
                r2 = this;
                r0 = -1
                r2.<init>(r3, r0)
                return
        }

        public MediaPeriodId(java.lang.Object r8, int r9, int r10, long r11) {
                r7 = this;
                r6 = -1
                r0 = r7
                r1 = r8
                r2 = r9
                r3 = r10
                r4 = r11
                r0.<init>(r1, r2, r3, r4, r6)
                return
        }

        private MediaPeriodId(java.lang.Object r1, int r2, int r3, long r4, int r6) {
                r0 = this;
                r0.<init>()
                r0.periodUid = r1
                r0.adGroupIndex = r2
                r0.adIndexInAdGroup = r3
                r0.windowSequenceNumber = r4
                r0.nextAdGroupIndex = r6
                return
        }

        public MediaPeriodId(java.lang.Object r8, long r9) {
                r7 = this;
                r3 = -1
                r6 = -1
                r2 = -1
                r0 = r7
                r1 = r8
                r4 = r9
                r0.<init>(r1, r2, r3, r4, r6)
                return
        }

        public MediaPeriodId(java.lang.Object r8, long r9, int r11) {
                r7 = this;
                r2 = -1
                r3 = -1
                r0 = r7
                r1 = r8
                r4 = r9
                r6 = r11
                r0.<init>(r1, r2, r3, r4, r6)
                return
        }

        public com.google.android.exoplayer2.source.MediaSource.MediaPeriodId copyWithPeriodUid(java.lang.Object r9) {
                r8 = this;
                java.lang.Object r0 = r8.periodUid
                boolean r0 = r0.equals(r9)
                if (r0 == 0) goto L9
                return r8
            L9:
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = new com.google.android.exoplayer2.source.MediaSource$MediaPeriodId
                int r3 = r8.adGroupIndex
                int r4 = r8.adIndexInAdGroup
                long r5 = r8.windowSequenceNumber
                int r7 = r8.nextAdGroupIndex
                r2 = r9
                r1.<init>(r2, r3, r4, r5, r7)
                return r1
        }

        public boolean equals(java.lang.Object r7) {
                r6 = this;
                r0 = 1
                if (r6 != r7) goto L4
                return r0
            L4:
                r1 = 0
                if (r7 == 0) goto L37
                java.lang.Class r2 = r7.getClass()
                java.lang.Class<com.google.android.exoplayer2.source.MediaSource$MediaPeriodId> r3 = com.google.android.exoplayer2.source.MediaSource.MediaPeriodId.class
                if (r3 == r2) goto L10
                goto L37
            L10:
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r7 = (com.google.android.exoplayer2.source.MediaSource.MediaPeriodId) r7
                java.lang.Object r2 = r6.periodUid
                java.lang.Object r3 = r7.periodUid
                boolean r2 = r2.equals(r3)
                if (r2 == 0) goto L37
                int r2 = r6.adGroupIndex
                int r3 = r7.adGroupIndex
                if (r2 != r3) goto L37
                int r2 = r6.adIndexInAdGroup
                int r3 = r7.adIndexInAdGroup
                if (r2 != r3) goto L37
                long r2 = r6.windowSequenceNumber
                long r4 = r7.windowSequenceNumber
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L37
                int r6 = r6.nextAdGroupIndex
                int r7 = r7.nextAdGroupIndex
                if (r6 != r7) goto L37
                return r0
            L37:
                return r1
        }

        public int hashCode() {
                r3 = this;
                java.lang.Object r0 = r3.periodUid
                int r0 = r0.hashCode()
                int r0 = r0 + 527
                int r0 = r0 * 31
                int r1 = r3.adGroupIndex
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r3.adIndexInAdGroup
                int r0 = r0 + r1
                int r0 = r0 * 31
                long r1 = r3.windowSequenceNumber
                int r1 = (int) r1
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r3 = r3.nextAdGroupIndex
                int r0 = r0 + r3
                return r0
        }

        public boolean isAd() {
                r1 = this;
                int r1 = r1.adGroupIndex
                r0 = -1
                if (r1 == r0) goto L7
                r1 = 1
                return r1
            L7:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface MediaSourceCaller {
        void onSourceInfoRefreshed(com.google.android.exoplayer2.source.MediaSource r1, com.google.android.exoplayer2.Timeline r2);
    }

    void addEventListener(android.os.Handler r1, com.google.android.exoplayer2.source.MediaSourceEventListener r2);

    com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1, com.google.android.exoplayer2.upstream.Allocator r2, long r3);

    void disable(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r1);

    void enable(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r1);

    default java.lang.Object getTag() {
            r0 = this;
            r0 = 0
            return r0
    }

    void maybeThrowSourceInfoRefreshError() throws java.io.IOException;

    void prepareSource(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r1, com.google.android.exoplayer2.upstream.TransferListener r2);

    void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r1);

    void releaseSource(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r1);

    void removeEventListener(com.google.android.exoplayer2.source.MediaSourceEventListener r1);
}
