package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SeekPoint {
    public static final com.google.android.exoplayer2.extractor.SeekPoint START = null;
    public final long position;
    public final long timeUs;

    static {
            com.google.android.exoplayer2.extractor.SeekPoint r0 = new com.google.android.exoplayer2.extractor.SeekPoint
            r1 = 0
            r0.<init>(r1, r1)
            com.google.android.exoplayer2.extractor.SeekPoint.START = r0
            return
    }

    public SeekPoint(long r1, long r3) {
            r0 = this;
            r0.<init>()
            r0.timeUs = r1
            r0.position = r3
            return
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L23
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<com.google.android.exoplayer2.extractor.SeekPoint> r3 = com.google.android.exoplayer2.extractor.SeekPoint.class
            if (r3 == r2) goto L10
            goto L23
        L10:
            com.google.android.exoplayer2.extractor.SeekPoint r7 = (com.google.android.exoplayer2.extractor.SeekPoint) r7
            long r2 = r6.timeUs
            long r4 = r7.timeUs
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L23
            long r2 = r6.position
            long r6 = r7.position
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 != 0) goto L23
            return r0
        L23:
            return r1
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.timeUs
            int r0 = (int) r0
            int r0 = r0 * 31
            long r1 = r3.position
            int r3 = (int) r1
            int r0 = r0 + r3
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[timeUs="
            r0.<init>(r1)
            long r1 = r3.timeUs
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            long r1 = r3.position
            java.lang.String r3 = "]"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
