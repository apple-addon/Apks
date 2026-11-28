package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i1 {
    public static O0.i a(O0.i r1, K.p1 r2, int r3) {
            r3 = r3 & 2
            r0 = 0
            if (r3 == 0) goto L7
            r3 = 1
            goto L8
        L7:
            r3 = r0
        L8:
            O0.i r1 = c(r1, r2, r3, r0)
            return r1
    }

    public static final K.p1 b(p506z0.InterfaceC6988n r5) {
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            L0.u r2 = K.p1.f9758j
            boolean r3 = r5.e(r0)
            java.lang.Object r4 = r5.A()
            if (r3 != 0) goto L13
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r3) goto L1c
        L13:
            K.h1 r4 = new K.h1
            r3 = 0
            r4.<init>(r3)
            r5.t(r4)
        L1c:
            oi.a r4 = (p308oi.a) r4
            java.lang.Object r5 = L0.d.b(r1, r2, r4, r5, r0)
            K.p1 r5 = (K.p1) r5
            return r5
    }

    public static O0.i c(O0.i r10, K.p1 r11, boolean r12, boolean r13) {
            if (r13 == 0) goto L6
            O.D0 r0 = O.D0.Vertical
        L4:
            r4 = r0
            goto L9
        L6:
            O.D0 r0 = O.D0.Horizontal
            goto L4
        L9:
            Q.l r6 = r11.f9762d
            float r0 = K.X.f9558a
            O.D0 r0 = O.D0.Vertical
            O0.i$a r1 = O0.i.a.f14365a
            if (r4 != r0) goto L1a
            K.x1 r0 = K.x1.f9836a
            O0.i r0 = Kf.f.f(r1, r0)
            goto L20
        L1a:
            K.q0 r0 = K.C1555q0.f9772a
            O0.i r0 = Kf.f.f(r1, r0)
        L20:
            O0.i r10 = r10.d1(r0)
            K.q1 r1 = new K.q1
            r7 = 0
            r9 = 1
            r3 = 0
            r2 = 0
            r5 = r11
            r8 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            O0.i r10 = r10.d1(r1)
            K.t1 r11 = new K.t1
            r11.<init>(r5, r13)
            O0.i r10 = r10.d1(r11)
            return r10
    }
}
