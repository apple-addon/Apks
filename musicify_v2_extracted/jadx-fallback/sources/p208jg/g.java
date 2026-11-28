package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends p208jg.h {
    @Override // p208jg.h
    public final int[] d(int r5, int[] r6) {
            r4 = this;
            int r0 = r6.length
            r1 = 3
            if (r0 != r1) goto L22
            r0 = 16
            int[] r0 = new int[r0]
            int[] r4 = r4.f61220a
            int[] r1 = p208jg.h.f61219c
            int r2 = r1.length
            r3 = 0
            java.lang.System.arraycopy(r1, r3, r0, r3, r2)
            int r1 = r1.length
            r2 = 8
            java.lang.System.arraycopy(r4, r3, r0, r1, r2)
            r4 = 12
            r0[r4] = r5
            r4 = 13
            int r5 = r6.length
            java.lang.System.arraycopy(r6, r3, r0, r4, r5)
            return r0
        L22:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            int r5 = r6.length
            int r5 = r5 * 32
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r6 = "ChaCha20 uses 96-bit nonces, but got a %d-bit nonce"
            java.lang.String r5 = java.lang.String.format(r6, r5)
            r4.<init>(r5)
            throw r4
    }

    @Override // p208jg.h
    public final int g() {
            r0 = this;
            r0 = 12
            return r0
    }
}
