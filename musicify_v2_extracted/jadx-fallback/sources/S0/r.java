package S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static O0.i a(O0.i r6, Z0.c r7, O0.c r8, p252m1.InterfaceC5453k r9, float r10, V0.C2559z r11, int r12) {
            r0 = r12 & 4
            if (r0 == 0) goto L6
            O0.e r8 = O0.c.a.f14343e
        L6:
            r2 = r8
            r8 = r12 & 8
            if (r8 == 0) goto Ld
            m1.k$a$f r9 = p252m1.InterfaceC5453k.a.f64983e
        Ld:
            r3 = r9
            r8 = r12 & 16
            if (r8 == 0) goto L14
            r10 = 1065353216(0x3f800000, float:1.0)
        L14:
            r4 = r10
            r8 = r12 & 32
            if (r8 == 0) goto L1a
            r11 = 0
        L1a:
            r5 = r11
            S0.q r0 = new S0.q
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            O0.i r6 = r6.d1(r0)
            return r6
    }
}
