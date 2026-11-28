package S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w {
    public static O0.i a(O0.i r9, float r10, V0.f0 r11, boolean r12, long r13, int r15) {
            r1 = r15 & 4
            r3 = 0
            if (r1 == 0) goto L11
            float r1 = (float) r3
            int r1 = O1.f.a(r10, r1)
            if (r1 <= 0) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = r3
        Lf:
            r4 = r1
            goto L12
        L11:
            r4 = r12
        L12:
            long r5 = V0.N.f23197a
            r1 = r15 & 16
            if (r1 == 0) goto L1a
            r7 = r5
            goto L1b
        L1a:
            r7 = r13
        L1b:
            float r1 = (float) r3
            int r1 = O1.f.a(r10, r1)
            if (r1 > 0) goto L26
            if (r4 == 0) goto L25
            goto L26
        L25:
            return r9
        L26:
            S0.v r1 = new S0.v
            r2 = r10
            r3 = r11
            r1.<init>(r2, r3, r4, r5, r7)
            O0.i r0 = r9.d1(r1)
            return r0
    }
}
