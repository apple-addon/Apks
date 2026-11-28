package S;

/* JADX INFO: renamed from: S.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2076l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F.K<O0.c, p252m1.InterfaceC5434a0> f18798a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F.K<O0.c, p252m1.InterfaceC5434a0> f18799b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final S.C2082o f18800c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final S.C2076l.a f18801d = null;

    /* JADX INFO: renamed from: S.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p252m1.InterfaceC5434a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final S.C2076l.a f18802a = null;

        static {
                S.l$a r0 = new S.l$a
                r0.<init>()
                S.C2076l.a.f18802a = r0
                return
        }

        @Override // p252m1.InterfaceC5434a0
        public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r1, java.util.List<? extends p252m1.Z> r2, long r3) {
                r0 = this;
                int r0 = O1.a.j(r3)
                int r2 = O1.a.i(r3)
                S.k r3 = new S.k
                r4 = 0
                r3.<init>(r4)
                bi.y r4 = p042bi.y.f36259a
                m1.b0 r0 = r1.G0(r0, r2, r4, r3)
                return r0
        }
    }

    static {
            r0 = 1
            F.K r0 = c(r0)
            S.C2076l.f18798a = r0
            r0 = 0
            F.K r1 = c(r0)
            S.C2076l.f18799b = r1
            S.o r1 = new S.o
            O0.e r2 = O0.c.a.f14339a
            r1.<init>(r2, r0)
            S.C2076l.f18800c = r1
            S.l$a r0 = S.C2076l.a.f18802a
            S.C2076l.f18801d = r0
            return
    }

    public static final void a(O0.i r6, p506z0.InterfaceC6988n r7, int r8) {
            r0 = -211209833(0xfffffffff3693197, float:-1.8475509E31)
            z0.q r7 = r7.i(r0)
            r0 = r8 & 6
            r1 = 2
            if (r0 != 0) goto L17
            boolean r0 = r7.O(r6)
            if (r0 == 0) goto L14
            r0 = 4
            goto L15
        L14:
            r0 = r1
        L15:
            r0 = r0 | r8
            goto L18
        L17:
            r0 = r8
        L18:
            r2 = r0 & 3
            r3 = 1
            if (r2 == r1) goto L1f
            r1 = r3
            goto L20
        L1f:
            r1 = 0
        L20:
            r0 = r0 & r3
            boolean r0 = r7.s(r0, r1)
            if (r0 == 0) goto L6d
            long r0 = r7.f86140T
            int r0 = java.lang.Long.hashCode(r0)
            O0.i r1 = O0.h.c(r6, r7)
            z0.J0 r2 = r7.T()
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            r7.G()
            boolean r5 = r7.f86139S
            if (r5 == 0) goto L47
            r7.H(r4)
            goto L4a
        L47:
            r7.r()
        L4a:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            S.l$a r5 = S.C2076l.f18801d
            p506z0.H1.c(r5, r4, r7)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r4, r7)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r7)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r0, r1)
            r7.Y(r3)
            goto L70
        L6d:
            r7.I()
        L70:
            z0.S0 r7 = r7.a0()
            if (r7 == 0) goto L7d
            S.j r0 = new S.j
            r0.<init>(r6, r8)
            r7.f85921d = r0
        L7d:
            return
    }

    public static final void b(m1.y0.a r7, p252m1.y0 r8, p252m1.Z r9, O1.n r10, int r11, int r12, O0.c r13) {
            java.lang.Object r9 = r9.d()
            boolean r0 = r9 instanceof S.C2069i
            if (r0 == 0) goto Lb
            S.i r9 = (S.C2069i) r9
            goto Lc
        Lb:
            r9 = 0
        Lc:
            if (r9 == 0) goto L15
            O0.e r9 = r9.f18780L
            if (r9 != 0) goto L13
            goto L15
        L13:
            r0 = r9
            goto L16
        L15:
            r0 = r13
        L16:
            int r9 = r8.f65019a
            int r13 = r8.f65020b
            long r1 = (long) r9
            r9 = 32
            long r1 = r1 << r9
            long r3 = (long) r13
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            long r1 = r1 | r3
            long r3 = (long) r11
            long r3 = r3 << r9
            long r11 = (long) r12
            long r11 = r11 & r5
            long r3 = r3 | r11
            r5 = r10
            long r9 = r0.a(r1, r3, r5)
            m1.y0.a.j(r7, r8, r9)
            return
    }

    public static final F.K<O0.c, p252m1.InterfaceC5434a0> c(boolean r3) {
            F.K r0 = new F.K
            r1 = 9
            r0.<init>(r1)
            O0.e r1 = O0.c.a.f14339a
            S.o r2 = new S.o
            r2.<init>(r1, r3)
            r0.m(r1, r2)
            O0.e r1 = O0.c.a.f14340b
            S.o r2 = new S.o
            r2.<init>(r1, r3)
            r0.m(r1, r2)
            O0.e r1 = O0.c.a.f14341c
            S.o r2 = new S.o
            r2.<init>(r1, r3)
            r0.m(r1, r2)
            O0.e r1 = O0.c.a.f14342d
            S.o r2 = new S.o
            r2.<init>(r1, r3)
            r0.m(r1, r2)
            O0.e r1 = O0.c.a.f14343e
            S.o r2 = new S.o
            r2.<init>(r1, r3)
            r0.m(r1, r2)
            O0.e r1 = O0.c.a.f14344f
            S.o r2 = new S.o
            r2.<init>(r1, r3)
            r0.m(r1, r2)
            O0.e r1 = O0.c.a.f14345g
            S.o r2 = new S.o
            r2.<init>(r1, r3)
            r0.m(r1, r2)
            O0.e r1 = O0.c.a.f14346h
            S.o r2 = new S.o
            r2.<init>(r1, r3)
            r0.m(r1, r2)
            O0.e r1 = O0.c.a.f14347i
            S.o r2 = new S.o
            r2.<init>(r1, r3)
            r0.m(r1, r2)
            return r0
    }

    public static final p252m1.InterfaceC5434a0 d(O0.c r1, boolean r2) {
            if (r2 == 0) goto L5
            F.K<O0.c, m1.a0> r0 = S.C2076l.f18798a
            goto L7
        L5:
            F.K<O0.c, m1.a0> r0 = S.C2076l.f18799b
        L7:
            java.lang.Object r0 = r0.d(r1)
            m1.a0 r0 = (p252m1.InterfaceC5434a0) r0
            if (r0 != 0) goto L14
            S.o r0 = new S.o
            r0.<init>(r1, r2)
        L14:
            return r0
    }
}
