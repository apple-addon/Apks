package X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H {
    public static final X.C2685l a(W.X r10, int r11, long r12, X.F r14, long r15, O.D0 r17, O0.e.b r18, O1.n r19, int r20, F.B r21) {
            r0 = r21
            java.lang.Object r6 = r14.f(r11)
            java.lang.Object r14 = r0.b(r11)
            java.util.List r14 = (java.util.List) r14
            if (r14 == 0) goto L10
            r3 = r14
            goto L34
        L10:
            java.util.List r10 = r10.b(r11)
            int r14 = r10.size()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r14)
            r2 = 0
        L1e:
            if (r2 >= r14) goto L30
            java.lang.Object r3 = r10.get(r2)
            m1.Z r3 = (p252m1.Z) r3
            m1.y0 r3 = r3.z(r12)
            r1.add(r3)
            int r2 = r2 + 1
            goto L1e
        L30:
            r0.i(r11, r1)
            r3 = r1
        L34:
            X.l r0 = new X.l
            r1 = r11
            r4 = r15
            r7 = r17
            r8 = r18
            r9 = r19
            r2 = r20
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9)
            return r0
    }
}
