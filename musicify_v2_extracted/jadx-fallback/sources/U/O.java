package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U.z f21635a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p252m1.InterfaceC5436b0 {
        @Override // p252m1.InterfaceC5436b0
        public final int e() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p252m1.InterfaceC5436b0
        public final int g() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p252m1.InterfaceC5436b0
        public final java.util.Map<p252m1.AbstractC5433a, java.lang.Integer> j() {
                r0 = this;
                bi.y r0 = p042bi.y.f36259a
                return r0
        }

        @Override // p252m1.InterfaceC5436b0
        public final void n() {
                r0 = this;
                return
        }
    }

    static {
            U.O$a r5 = new U.O$a
            r5.<init>()
            bi.x r12 = p042bi.x.f36258a
            O.D0 r16 = O.D0.Vertical
            ei.f r0 = p108ei.f.f57341a
            Uj.d r8 = Nj.H.a(r0)
            O1.d r9 = p133g1.c.b()
            r0 = 15
            r1 = 0
            long r10 = O1.b.b(r1, r1, r0)
            U.z r0 = new U.z
            r15 = 0
            r17 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r13 = 0
            r14 = 0
            r18 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17, r18)
            U.O.f21635a = r0
            return
    }

    public static final U.L a(int r4, p506z0.InterfaceC6988n r5, int r6) {
            r6 = r6 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r4 = r0
        L6:
            java.lang.Object[] r6 = new java.lang.Object[r0]
            L0.u r1 = U.L.f21602x
            boolean r2 = r5.e(r4)
            boolean r3 = r5.e(r0)
            r2 = r2 | r3
            java.lang.Object r3 = r5.A()
            if (r2 != 0) goto L1d
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r2) goto L25
        L1d:
            U.N r3 = new U.N
            r3.<init>(r4)
            r5.t(r3)
        L25:
            oi.a r3 = (p308oi.a) r3
            java.lang.Object r4 = L0.d.b(r6, r1, r3, r5, r0)
            U.L r4 = (U.L) r4
            return r4
    }
}
