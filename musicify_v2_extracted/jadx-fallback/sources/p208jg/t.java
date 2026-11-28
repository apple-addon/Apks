package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends p208jg.h {
    @Override // p208jg.h
    public final int[] d(int r13, int[] r14) {
            r12 = this;
            int r0 = r14.length
            r1 = 6
            if (r0 != r1) goto L63
            r0 = 16
            int[] r2 = new int[r0]
            int[] r0 = new int[r0]
            int[] r12 = r12.f61220a
            int[] r3 = p208jg.h.f61219c
            int r4 = r3.length
            r5 = 0
            java.lang.System.arraycopy(r3, r5, r0, r5, r4)
            int r4 = r3.length
            r6 = 8
            java.lang.System.arraycopy(r12, r5, r0, r4, r6)
            r12 = r14[r5]
            r4 = 12
            r0[r4] = r12
            r12 = 1
            r12 = r14[r12]
            r7 = 13
            r0[r7] = r12
            r12 = 2
            r12 = r14[r12]
            r8 = 14
            r0[r8] = r12
            r12 = 3
            r12 = r14[r12]
            r9 = 15
            r0[r9] = r12
            p208jg.h.j(r0)
            r12 = r0[r4]
            r10 = 4
            r0[r10] = r12
            r12 = r0[r7]
            r11 = 5
            r0[r11] = r12
            r12 = r0[r8]
            r0[r1] = r12
            r12 = 7
            r1 = r0[r9]
            r0[r12] = r1
            int[] r12 = java.util.Arrays.copyOf(r0, r6)
            int r0 = r3.length
            java.lang.System.arraycopy(r3, r5, r2, r5, r0)
            int r0 = r3.length
            java.lang.System.arraycopy(r12, r5, r2, r0, r6)
            r2[r4] = r13
            r2[r7] = r5
            r12 = r14[r10]
            r2[r8] = r12
            r12 = r14[r11]
            r2[r9] = r12
            return r2
        L63:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            int r13 = r14.length
            int r13 = r13 * 32
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r14 = "XChaCha20 uses 192-bit nonces, but got a %d-bit nonce"
            java.lang.String r13 = java.lang.String.format(r14, r13)
            r12.<init>(r13)
            throw r12
    }

    @Override // p208jg.h
    public final int g() {
            r0 = this;
            r0 = 24
            return r0
    }
}
