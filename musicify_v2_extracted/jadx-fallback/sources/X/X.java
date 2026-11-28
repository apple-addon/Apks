package X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f25267a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final X.X.b f25268b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final X.J f25269c = null;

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

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements O1.c {
        @Override // O1.c
        public final float getDensity() {
                r0 = this;
                r0 = 1065353216(0x3f800000, float:1.0)
                return r0
        }

        @Override // O1.c
        public final float y1() {
                r0 = this;
                r0 = 1065353216(0x3f800000, float:1.0)
                return r0
        }
    }

    static {
            r0 = 56
            float r0 = (float) r0
            X.X.f25267a = r0
            X.X$b r12 = new X.X$b
            r12.<init>()
            X.X.f25268b = r12
            O.D0 r5 = O.D0.Horizontal
            P.o$a r9 = P.o.a.f15244a
            X.X$a r10 = new X.X$a
            r10.<init>()
            ei.f r0 = p108ei.f.f57341a
            Uj.d r11 = Nj.H.a(r0)
            r0 = 15
            r1 = 0
            long r13 = O1.b.b(r1, r1, r0)
            X.J r1 = new X.J
            r7 = 0
            r8 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            X.X.f25269c = r1
            return
    }

    public static final long a(X.B r6, int r7) {
            int r0 = r6.k()
            int r1 = r6.h()
            int r1 = r1 + r0
            long r2 = (long) r7
            long r0 = (long) r1
            long r2 = r2 * r0
            int r7 = r6.d()
            long r0 = (long) r7
            long r2 = r2 + r0
            int r7 = r6.f()
            long r0 = (long) r7
            long r2 = r2 + r0
            int r7 = r6.k()
            long r0 = (long) r7
            long r2 = r2 - r0
            O.D0 r7 = r6.a()
            O.D0 r0 = O.D0.Horizontal
            if (r7 != r0) goto L2f
            long r0 = r6.c()
            r7 = 32
            long r0 = r0 >> r7
        L2d:
            int r7 = (int) r0
            goto L3a
        L2f:
            long r0 = r6.c()
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            goto L2d
        L3a:
            P.o r6 = r6.l()
            r6.getClass()
            r6 = 0
            int r6 = p425ui.j.h(r6, r6, r7)
            int r7 = r7 - r6
            long r6 = (long) r7
            long r2 = r2 - r6
            r6 = 0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 >= 0) goto L50
            return r6
        L50:
            return r2
    }

    public static final X.C2677d b(p308oi.a r6, int r7, p506z0.InterfaceC6988n r8, int r9) {
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            L0.u r2 = X.C2677d.f25279K
            r3 = r9 & 14
            r3 = r3 ^ 6
            r4 = 4
            r5 = 1
            if (r3 <= r4) goto L13
            boolean r3 = r8.e(r7)
            if (r3 != 0) goto L19
        L13:
            r9 = r9 & 6
            if (r9 != r4) goto L18
            goto L19
        L18:
            r5 = r0
        L19:
            r9 = 0
            boolean r9 = r8.d(r9)
            r9 = r9 | r5
            boolean r3 = r8.O(r6)
            r9 = r9 | r3
            java.lang.Object r3 = r8.A()
            if (r9 != 0) goto L2e
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r9) goto L36
        L2e:
            X.W r3 = new X.W
            r3.<init>(r7, r6)
            r8.t(r3)
        L36:
            oi.a r3 = (p308oi.a) r3
            java.lang.Object r7 = L0.d.b(r1, r2, r3, r8, r0)
            X.d r7 = (X.C2677d) r7
            z0.C0 r8 = r7.f25280J
            r8.setValue(r6)
            return r7
    }
}
