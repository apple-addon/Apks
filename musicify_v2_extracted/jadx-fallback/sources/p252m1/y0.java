package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class y0 implements p252m1.InterfaceC5442e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f65020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f65021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f65022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f65023e;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements O1.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f65024a;

        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public static final void b(m1.y0.a r1, p252m1.y0 r2) {
                r1.getClass()
                boolean r0 = r2 instanceof p291o1.Z
                if (r0 == 0) goto Le
                o1.Z r2 = (p291o1.Z) r2
                boolean r1 = r1.f65024a
                r2.k(r1)
            Le:
                return
        }

        public static /* synthetic */ void i(m1.y0.a r1, p252m1.y0 r2, int r3, int r4) {
                r0 = 0
                r1.h(r2, r3, r4, r0)
                return
        }

        public static void j(m1.y0.a r2, p252m1.y0 r3, long r4) {
                r2.getClass()
                b(r2, r3)
                long r0 = r3.f65023e
                long r4 = O1.j.d(r4, r0)
                r2 = 0
                r0 = 0
                r3.X(r4, r0, r2)
                return
        }

        public static void k(m1.y0.a r9, p252m1.y0 r10, int r11, int r12) {
                long r0 = (long) r11
                r11 = 32
                long r0 = r0 << r11
                long r2 = (long) r12
                r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r2 = r2 & r4
                long r0 = r0 | r2
                O1.n r12 = r9.f()
                O1.n r2 = O1.n.Ltr
                r3 = 0
                r6 = 0
                if (r12 == r2) goto L3d
                int r12 = r9.g()
                if (r12 != 0) goto L1d
                goto L3d
            L1d:
                int r12 = r9.g()
                int r2 = r10.f65019a
                int r12 = r12 - r2
                long r7 = r0 >> r11
                int r2 = (int) r7
                int r12 = r12 - r2
                long r0 = r0 & r4
                int r0 = (int) r0
                long r1 = (long) r12
                long r11 = r1 << r11
                long r0 = (long) r0
                long r0 = r0 & r4
                long r11 = r11 | r0
                b(r9, r10)
                long r0 = r10.f65023e
                long r11 = O1.j.d(r11, r0)
                r10.X(r11, r3, r6)
                return
            L3d:
                b(r9, r10)
                long r11 = r10.f65023e
                long r11 = O1.j.d(r0, r11)
                r10.X(r11, r3, r6)
                return
        }

        public static void l(m1.y0.a r9, p252m1.y0 r10, int r11, int r12) {
                m1.z0$a r0 = p252m1.z0.f65027a
                long r1 = (long) r11
                r11 = 32
                long r1 = r1 << r11
                long r3 = (long) r12
                r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r3 = r3 & r5
                long r1 = r1 | r3
                O1.n r12 = r9.f()
                O1.n r3 = O1.n.Ltr
                r4 = 0
                if (r12 == r3) goto L3e
                int r12 = r9.g()
                if (r12 != 0) goto L1e
                goto L3e
            L1e:
                int r12 = r9.g()
                int r3 = r10.f65019a
                int r12 = r12 - r3
                long r7 = r1 >> r11
                int r3 = (int) r7
                int r12 = r12 - r3
                long r1 = r1 & r5
                int r1 = (int) r1
                long r2 = (long) r12
                long r11 = r2 << r11
                long r1 = (long) r1
                long r1 = r1 & r5
                long r11 = r11 | r1
                b(r9, r10)
                long r1 = r10.f65023e
                long r11 = O1.j.d(r11, r1)
                r10.X(r11, r4, r0)
                return
            L3e:
                b(r9, r10)
                long r11 = r10.f65023e
                long r11 = O1.j.d(r1, r11)
                r10.X(r11, r4, r0)
                return
        }

        public static void m(m1.y0.a r8, p252m1.y0 r9, long r10) {
                m1.z0$a r0 = p252m1.z0.f65027a
                O1.n r1 = r8.f()
                O1.n r2 = O1.n.Ltr
                r3 = 0
                if (r1 == r2) goto L39
                int r1 = r8.g()
                if (r1 != 0) goto L12
                goto L39
            L12:
                int r1 = r8.g()
                int r2 = r9.f65019a
                int r1 = r1 - r2
                r2 = 32
                long r4 = r10 >> r2
                int r4 = (int) r4
                int r1 = r1 - r4
                r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r10 = r10 & r4
                int r10 = (int) r10
                long r6 = (long) r1
                long r1 = r6 << r2
                long r10 = (long) r10
                long r10 = r10 & r4
                long r10 = r10 | r1
                b(r8, r9)
                long r1 = r9.f65023e
                long r10 = O1.j.d(r10, r1)
                r9.X(r10, r3, r0)
                return
            L39:
                b(r8, r9)
                long r1 = r9.f65023e
                long r10 = O1.j.d(r10, r1)
                r9.X(r10, r3, r0)
                return
        }

        public static void n(m1.y0.a r7, p252m1.y0 r8, long r9, Y0.e r11) {
                O1.n r0 = r7.f()
                O1.n r1 = O1.n.Ltr
                r2 = 0
                if (r0 == r1) goto L37
                int r0 = r7.g()
                if (r0 != 0) goto L10
                goto L37
            L10:
                int r0 = r7.g()
                int r1 = r8.f65019a
                int r0 = r0 - r1
                r1 = 32
                long r3 = r9 >> r1
                int r3 = (int) r3
                int r0 = r0 - r3
                r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r9 = r9 & r3
                int r9 = (int) r9
                long r5 = (long) r0
                long r0 = r5 << r1
                long r9 = (long) r9
                long r9 = r9 & r3
                long r9 = r9 | r0
                b(r7, r8)
                long r0 = r8.f65023e
                long r9 = O1.j.d(r9, r0)
                r8.W(r9, r2, r11)
                return
            L37:
                b(r7, r8)
                long r0 = r8.f65023e
                long r9 = O1.j.d(r9, r0)
                r8.W(r9, r2, r11)
                return
        }

        public static /* synthetic */ void p(m1.y0.a r6, p252m1.y0 r7, int r8, int r9, p308oi.l r10, int r11) {
                r11 = r11 & 8
                if (r11 == 0) goto L6
                m1.z0$a r10 = p252m1.z0.f65027a
            L6:
                r5 = r10
                r4 = 0
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r9
                r0.o(r1, r2, r3, r4, r5)
                return
        }

        public static void q(m1.y0.a r3, p252m1.y0 r4, long r5) {
                m1.z0$a r0 = p252m1.z0.f65027a
                r3.getClass()
                b(r3, r4)
                long r1 = r4.f65023e
                long r5 = O1.j.d(r5, r1)
                r3 = 0
                r4.X(r5, r3, r0)
                return
        }

        public float d(p252m1.F0 r1) {
                r0 = this;
                r0 = 2143289344(0x7fc00000, float:NaN)
                return r0
        }

        public abstract O1.n f();

        public abstract int g();

        @Override // O1.c
        public float getDensity() {
                r0 = this;
                r0 = 1065353216(0x3f800000, float:1.0)
                return r0
        }

        public final void h(p252m1.y0 r5, int r6, int r7, float r8) {
                r4 = this;
                long r0 = (long) r6
                r6 = 32
                long r0 = r0 << r6
                long r6 = (long) r7
                r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r6 = r6 & r2
                long r6 = r6 | r0
                b(r4, r5)
                long r0 = r5.f65023e
                long r6 = O1.j.d(r6, r0)
                r4 = 0
                r5.X(r6, r8, r4)
                return
        }

        public final void o(p252m1.y0 r5, int r6, int r7, float r8, p308oi.l<? super V0.M, kotlin.Unit> r9) {
                r4 = this;
                long r0 = (long) r6
                r6 = 32
                long r0 = r0 << r6
                long r6 = (long) r7
                r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r6 = r6 & r2
                long r6 = r6 | r0
                b(r4, r5)
                long r0 = r5.f65023e
                long r6 = O1.j.d(r6, r0)
                r5.X(r6, r8, r9)
                return
        }

        @Override // O1.c
        public float y1() {
                r0 = this;
                r0 = 1065353216(0x3f800000, float:1.0)
                return r0
        }
    }

    public y0() {
            r6 = this;
            r6.<init>()
            r0 = 0
            long r0 = (long) r0
            r2 = 32
            long r2 = r0 << r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            r6.f65021c = r0
            long r0 = p252m1.z0.f65028b
            r6.f65022d = r0
            r0 = 0
            r6.f65023e = r0
            return
    }

    public int Q() {
            r4 = this;
            long r0 = r4.f65021c
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r4 = (int) r0
            return r4
    }

    public int T() {
            r2 = this;
            long r0 = r2.f65021c
            r2 = 32
            long r0 = r0 >> r2
            int r2 = (int) r0
            return r2
    }

    public final void V() {
            r9 = this;
            long r0 = r9.f65021c
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            long r3 = r9.f65022d
            int r1 = O1.a.j(r3)
            long r3 = r9.f65022d
            int r3 = O1.a.h(r3)
            int r0 = p425ui.j.h(r0, r1, r3)
            r9.f65019a = r0
            long r0 = r9.f65021c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r0 = (int) r0
            long r5 = r9.f65022d
            int r1 = O1.a.i(r5)
            long r5 = r9.f65022d
            int r5 = O1.a.g(r5)
            int r0 = p425ui.j.h(r0, r1, r5)
            r9.f65020b = r0
            int r1 = r9.f65019a
            long r5 = r9.f65021c
            long r7 = r5 >> r2
            int r7 = (int) r7
            int r1 = r1 - r7
            int r1 = r1 / 2
            long r5 = r5 & r3
            int r5 = (int) r5
            int r0 = r0 - r5
            int r0 = r0 / 2
            long r5 = (long) r1
            long r1 = r5 << r2
            long r5 = (long) r0
            long r3 = r3 & r5
            long r0 = r1 | r3
            r9.f65023e = r0
            return
    }

    public void W(long r1, float r3, Y0.e r4) {
            r0 = this;
            r4 = 0
            r0.X(r1, r3, r4)
            return
    }

    public abstract void X(long r1, float r3, p308oi.l<? super V0.M, kotlin.Unit> r4);

    public final void Y(long r3) {
            r2 = this;
            long r0 = r2.f65021c
            boolean r0 = O1.l.b(r0, r3)
            if (r0 != 0) goto Ld
            r2.f65021c = r3
            r2.V()
        Ld:
            return
    }

    public final void Z(long r3) {
            r2 = this;
            long r0 = r2.f65022d
            boolean r0 = O1.a.b(r0, r3)
            if (r0 != 0) goto Ld
            r2.f65022d = r3
            r2.V()
        Ld:
            return
    }
}
