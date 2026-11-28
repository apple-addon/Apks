package Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final O0.i a(O0.i r9, boolean r10, Q.k r11, p446w0.D3 r12, boolean r13, p447w1.C6557l r14, p308oi.a r15) {
            if (r12 == 0) goto Lf
            Z.a r0 = new Z.a
            r4 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            goto L43
        Lf:
            r2 = r10
            r3 = r11
            r11 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            if (r11 != 0) goto L20
            Z.a r1 = new Z.a
            r5 = 0
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r0 = r1
            goto L43
        L20:
            O0.i$a r0 = O0.i.a.f14365a
            if (r3 == 0) goto L34
            O0.i r10 = K.E0.a(r0, r3, r11)
            Z.a r1 = new Z.a
            r5 = 0
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            O0.i r0 = r10.d1(r1)
            goto L43
        L34:
            Z.b r10 = new Z.b
            r12 = r2
            r13 = r6
            r14 = r7
            r15 = r8
            r10.<init>(r11, r12, r13, r14, r15)
            p1.G0$a r11 = p312p1.G0.f67799a
            O0.i r0 = O0.h.a(r0, r11, r10)
        L43:
            O0.i r9 = r9.d1(r0)
            return r9
    }

    public static O0.i b(O0.i r8, boolean r9, boolean r10, p447w1.C6557l r11, p308oi.a r12, int r13) {
            r13 = r13 & 2
            if (r13 == 0) goto L5
            r10 = 1
        L5:
            r5 = r10
            Z.a r0 = new Z.a
            r3 = 0
            r4 = 1
            r2 = 0
            r1 = r9
            r6 = r11
            r7 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            O0.i r8 = r8.d1(r0)
            return r8
    }
}
