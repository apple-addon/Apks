package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SeekParameters {
    public static final com.google.android.exoplayer2.SeekParameters CLOSEST_SYNC = null;
    public static final com.google.android.exoplayer2.SeekParameters DEFAULT = null;
    public static final com.google.android.exoplayer2.SeekParameters EXACT = null;
    public static final com.google.android.exoplayer2.SeekParameters NEXT_SYNC = null;
    public static final com.google.android.exoplayer2.SeekParameters PREVIOUS_SYNC = null;
    public final long toleranceAfterUs;
    public final long toleranceBeforeUs;

    static {
            com.google.android.exoplayer2.SeekParameters r0 = new com.google.android.exoplayer2.SeekParameters
            r1 = 0
            r0.<init>(r1, r1)
            com.google.android.exoplayer2.SeekParameters.EXACT = r0
            com.google.android.exoplayer2.SeekParameters r3 = new com.google.android.exoplayer2.SeekParameters
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3.<init>(r4, r4)
            com.google.android.exoplayer2.SeekParameters.CLOSEST_SYNC = r3
            com.google.android.exoplayer2.SeekParameters r3 = new com.google.android.exoplayer2.SeekParameters
            r3.<init>(r4, r1)
            com.google.android.exoplayer2.SeekParameters.PREVIOUS_SYNC = r3
            com.google.android.exoplayer2.SeekParameters r3 = new com.google.android.exoplayer2.SeekParameters
            r3.<init>(r1, r4)
            com.google.android.exoplayer2.SeekParameters.NEXT_SYNC = r3
            com.google.android.exoplayer2.SeekParameters.DEFAULT = r0
            return
    }

    public SeekParameters(long r6, long r8) {
            r5 = this;
            r5.<init>()
            r0 = 0
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 < 0) goto Ld
            r2 = r4
            goto Le
        Ld:
            r2 = r3
        Le:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r2)
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 < 0) goto L16
            r3 = r4
        L16:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r3)
            r5.toleranceBeforeUs = r6
            r5.toleranceAfterUs = r8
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
            java.lang.Class<com.google.android.exoplayer2.SeekParameters> r3 = com.google.android.exoplayer2.SeekParameters.class
            if (r3 == r2) goto L10
            goto L23
        L10:
            com.google.android.exoplayer2.SeekParameters r7 = (com.google.android.exoplayer2.SeekParameters) r7
            long r2 = r6.toleranceBeforeUs
            long r4 = r7.toleranceBeforeUs
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L23
            long r2 = r6.toleranceAfterUs
            long r6 = r7.toleranceAfterUs
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 != 0) goto L23
            return r0
        L23:
            return r1
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.toleranceBeforeUs
            int r0 = (int) r0
            int r0 = r0 * 31
            long r1 = r3.toleranceAfterUs
            int r3 = (int) r1
            int r0 = r0 + r3
            return r0
    }
}
