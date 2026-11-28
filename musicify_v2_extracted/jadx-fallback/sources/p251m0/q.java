package p251m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p233l0.m1 f64740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p233l0.l1 f64741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public O1.c f64742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f64743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f64744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p153h0.q f64745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Nj.G f64746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p311p0.InterfaceC5635s f64747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p312p1.InterfaceC5669l0 f64748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f64749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p069d1.a f64750k;
    public final p506z0.C0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p308oi.a<kotlin.Unit> f64751m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Q9.f f64752n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p506z0.C0 f64753o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p506z0.C0 f64754p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p506z0.C0 f64755q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p506z0.C0 f64756r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final p506z0.C0 f64757s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p506z0.C0 f64758t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p506z0.C0 f64759u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p311p0.d0 f64760v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Q.m.b f64761x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p506z0.M f64762y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final p251m0.C5421a f64763z;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<m0.q.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ m0.q.a[] $VALUES = null;
        public static final m0.q.a Mouse = null;
        public static final m0.q.a None = null;
        public static final m0.q.a Touch = null;

        static {
                m0.q$a r0 = new m0.q$a
                java.lang.String r1 = "None"
                r2 = 0
                r0.<init>(r1, r2)
                m0.q.a.None = r0
                m0.q$a r1 = new m0.q$a
                java.lang.String r2 = "Touch"
                r3 = 1
                r1.<init>(r2, r3)
                m0.q.a.Touch = r1
                m0.q$a r2 = new m0.q$a
                java.lang.String r3 = "Mouse"
                r4 = 2
                r2.<init>(r3, r4)
                m0.q.a.Mouse = r2
                m0.q$a[] r0 = new m0.q.a[]{r0, r1, r2}
                m0.q.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                m0.q.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static m0.q.a valueOf(java.lang.String r1) {
                java.lang.Class<m0.q$a> r0 = m0.q.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                m0.q$a r1 = (m0.q.a) r1
                return r1
        }

        public static m0.q.a[] values() {
                m0.q$a[] r0 = m0.q.a.$VALUES
                java.lang.Object r0 = r0.clone()
                m0.q$a[] r0 = (m0.q.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements p311p0.InterfaceC5634q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p033b9.C3095i f64764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f64765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f64766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f64767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p251m0.q f64768e;

        public b(p251m0.q r1, p033b9.C3095i r2) {
                r0 = this;
                r0.<init>()
                r0.f64768e = r1
                r0.f64764a = r2
                r1 = -1
                r0.f64765b = r1
                r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
                r0.f64766c = r1
                r1 = 1
                r0.f64767d = r1
                return
        }

        @Override // p311p0.InterfaceC5634q
        public final void a() {
                r3 = this;
                m0.q$a r0 = m0.q.a.None
                m0.q r1 = r3.f64768e
                z0.C0 r2 = r1.f64756r
                r2.setValue(r0)
                boolean r3 = r3.f64767d
                if (r3 == 0) goto L10
                r1.r()
            L10:
                return
        }

        @Override // p311p0.InterfaceC5634q
        public final boolean b(long r1) {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // p311p0.InterfaceC5634q
        public final boolean c(long r10, p311p0.E r12, int r13) {
                r9 = this;
                m0.q r0 = r9.f64768e
                l0.l1 r1 = r0.f64741b
                z1.Q r6 = r1.c()
                boolean r1 = r0.f64749j
                r2 = 0
                if (r1 == 0) goto L47
                if (r6 == 0) goto L47
                l0.m1 r1 = r0.f64740a
                k0.b r1 = r1.d()
                java.lang.CharSequence r1 = r1.f61738c
                int r1 = r1.length()
                if (r1 != 0) goto L1e
                goto L47
            L1e:
                r1 = 2
                r8 = 1
                if (r13 < r1) goto L23
                r2 = r8
            L23:
                r9.f64767d = r2
                m0.q$a r13 = m0.q.a.Mouse
                z0.C0 r1 = r0.f64756r
                r1.setValue(r13)
                b9.i r13 = r9.f64764a
                r13.invoke()
                r13 = -1
                r0.w = r13
                r9.f64765b = r13
                r9.f64766c = r10
                r7 = 1
                r2 = r9
                r3 = r10
                r5 = r12
                long r9 = r2.f(r3, r5, r6, r7)
                r11 = 32
                long r9 = r9 >> r11
                int r9 = (int) r9
                r2.f64765b = r9
                return r8
            L47:
                return r2
        }

        @Override // p311p0.InterfaceC5634q
        public final boolean d(long r10, p311p0.E r12) {
                r9 = this;
                m0.q r0 = r9.f64768e
                l0.l1 r1 = r0.f64741b
                z1.Q r6 = r1.c()
                boolean r1 = r0.f64749j
                r8 = 0
                if (r1 == 0) goto L36
                if (r6 == 0) goto L36
                l0.m1 r0 = r0.f64740a
                k0.b r1 = r0.d()
                java.lang.CharSequence r1 = r1.f61738c
                int r1 = r1.length()
                if (r1 != 0) goto L1e
                goto L36
            L1e:
                k0.b r0 = r0.d()
                long r0 = r0.f61739d
                r7 = 0
                r2 = r9
                r3 = r10
                r5 = r12
                long r9 = r2.f(r3, r5, r6, r7)
                boolean r9 = p507z1.W.c(r0, r9)
                if (r9 != 0) goto L34
                r2.f64767d = r8
            L34:
                r9 = 1
                return r9
            L36:
                return r8
        }

        @Override // p311p0.InterfaceC5634q
        public final boolean e(long r9) {
                r8 = this;
                m0.q r0 = r8.f64768e
                l0.l1 r1 = r0.f64741b
                z1.Q r6 = r1.c()
                boolean r1 = r0.f64749j
                r2 = 0
                if (r1 == 0) goto L2f
                if (r6 == 0) goto L2f
                l0.m1 r0 = r0.f64740a
                k0.b r0 = r0.d()
                java.lang.CharSequence r0 = r0.f61738c
                int r0 = r0.length()
                if (r0 != 0) goto L1e
                goto L2f
            L1e:
                r8.f64767d = r2
                b9.i r0 = r8.f64764a
                r0.invoke()
                J3.k r5 = p0.E.a.f67503a
                r7 = 0
                r2 = r8
                r3 = r9
                r2.f(r3, r5, r6, r7)
                r8 = 1
                return r8
            L2f:
                return r2
        }

        public final long f(long r10, p311p0.E r12, p507z1.Q r13, boolean r14) {
                r9 = this;
                z1.P r13 = r13.f86313a
                z1.c r13 = r13.f86303a
                java.lang.String r13 = r13.f86347b
                int r13 = r13.length()
                int r0 = r9.f64765b
                m0.q r1 = r9.f64768e
                r2 = 0
                if (r0 < 0) goto L15
                if (r0 > r13) goto L15
            L13:
                r3 = r0
                goto L1e
            L15:
                l0.l1 r13 = r1.f64741b
                long r3 = r9.f64766c
                int r0 = r13.d(r3, r2)
                goto L13
            L1e:
                l0.l1 r13 = r1.f64741b
                int r4 = r13.d(r10, r2)
                l0.m1 r10 = r1.f64740a
                k0.b r2 = r10.d()
                r5 = 0
                r7 = 0
                r6 = r12
                r8 = r14
                long r10 = r1.A(r2, r3, r4, r5, r6, r7, r8)
                int r12 = r9.f64765b
                r13 = -1
                r14 = 32
                if (r12 != r13) goto L44
                boolean r12 = p507z1.W.d(r10)
                if (r12 != 0) goto L44
                long r12 = r10 >> r14
                int r12 = (int) r12
                r9.f64765b = r12
            L44:
                boolean r9 = p507z1.W.h(r10)
                if (r9 == 0) goto L57
                r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r12 = r12 & r10
                int r9 = (int) r12
                long r10 = r10 >> r14
                int r10 = (int) r10
                long r10 = Nj.C1727u0.d(r9, r10)
            L57:
                l0.m1 r9 = r1.f64740a
                r9.j(r10)
                m0.L r9 = p251m0.L.Selection
                r1.w(r9)
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements p024b0.InterfaceC3024m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p033b9.C3095i f64769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f64770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f64771c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f64772d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public p024b0.F0 f64773e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f64774f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public p311p0.E f64775g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p251m0.q f64776h;

        public c(p251m0.q r1, p033b9.C3095i r2) {
                r0 = this;
                r0.<init>()
                r0.f64776h = r1
                r0.f64769a = r2
                r1 = -1
                r0.f64770b = r1
                r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
                r0.f64771c = r1
                r1 = 0
                r0.f64772d = r1
                b0.F0 r1 = p024b0.F0.SelectionEnd
                r0.f64773e = r1
                r1 = 1
                r0.f64774f = r1
                J3.k r1 = p0.E.a.f67503a
                r0.f64775g = r1
                return
        }

        @Override // p024b0.InterfaceC3024m1
        public final void a() {
                r0 = this;
                r0.f()
                return
        }

        @Override // p024b0.InterfaceC3024m1
        public final void b() {
                r0 = this;
                return
        }

        @Override // p024b0.InterfaceC3024m1
        public final void c(long r21, p311p0.E r23) {
                r20 = this;
                r0 = r20
                r1 = r21
                m0.q r3 = r0.f64776h
                boolean r4 = r3.f64749j
                if (r4 != 0) goto Lb
                goto L6a
            Lb:
                b0.F0 r4 = r0.f64773e
                r3.z(r4, r1)
                r4 = 0
                r3.v(r4)
                m0.q$a r5 = m0.q.a.Touch
                z0.C0 r6 = r3.f64756r
                r6.setValue(r5)
                r0.f64771c = r1
                r5 = 0
                r0.f64772d = r5
                r5 = -1
                r3.w = r5
                r5 = 1
                r0.f64774f = r5
                r6 = r23
                r0.f64775g = r6
                l0.l1 r6 = r3.f64741b
                z1.Q r7 = r6.c()
                if (r7 != 0) goto L34
                goto L6a
            L34:
                boolean r7 = r6.f(r1)
                l0.m1 r9 = r3.f64740a
                if (r7 != 0) goto L5e
                int r1 = r6.d(r1, r5)
                d1.a r2 = r3.f64750k
                if (r2 == 0) goto L49
                r6 = 9
                r2.a(r6)
            L49:
                r9.getClass()
                long r1 = Nj.C1727u0.d(r1, r1)
                r9.j(r1)
                r3.v(r5)
                r0.f64774f = r4
                m0.L r0 = p251m0.L.Cursor
                r3.w(r0)
                return
            L5e:
                k0.b r4 = r9.d()
                java.lang.CharSequence r4 = r4.f61738c
                int r4 = r4.length()
                if (r4 != 0) goto L6b
            L6a:
                return
            L6b:
                int r1 = r6.d(r1, r5)
                k0.b r2 = new k0.b
                l0.m1 r4 = r3.f64740a
                k0.b r11 = r4.d()
                long r12 = p507z1.W.f86327b
                r16 = 0
                r17 = 0
                r14 = 0
                r15 = 0
                r18 = 60
                r10 = r2
                r10.<init>(r11, r12, r14, r15, r16, r17, r18)
                p0.E r6 = r0.f64775g
                r8 = 0
                r7 = 0
                r5 = 0
                r4 = r1
                r19 = r3
                r3 = r1
                r1 = r19
                long r2 = r1.A(r2, r3, r4, r5, r6, r7, r8)
                r9.j(r2)
                m0.L r4 = p251m0.L.Selection
                r1.w(r4)
                r1 = 32
                long r1 = r2 >> r1
                int r1 = (int) r1
                r0.f64770b = r1
                return
        }

        @Override // p024b0.InterfaceC3024m1
        public final void d() {
                r0 = this;
                return
        }

        @Override // p024b0.InterfaceC3024m1
        public final void e(long r16) {
                r15 = this;
                m0.q r1 = r15.f64776h
                boolean r2 = r1.f64749j
                if (r2 == 0) goto L109
                l0.l1 r2 = r1.f64741b
                z1.Q r3 = r2.c()
                if (r3 == 0) goto L109
                l0.m1 r9 = r1.f64740a
                k0.b r3 = r9.d()
                java.lang.CharSequence r3 = r3.f61738c
                int r3 = r3.length()
                if (r3 != 0) goto L1e
                goto L109
            L1e:
                long r3 = r15.f64772d
                r5 = r16
                long r3 = U0.c.f(r3, r5)
                r15.f64772d = r3
                long r5 = r15.f64771c
                long r10 = U0.c.f(r5, r3)
                int r3 = r15.f64770b
                r12 = 0
                if (r3 >= 0) goto L4e
                boolean r3 = r2.f(r10)
                if (r3 != 0) goto L4e
                long r3 = r15.f64771c
                r5 = 1
                int r3 = r2.d(r3, r5)
                int r2 = r2.d(r10, r5)
                if (r3 != r2) goto L49
                J3.k r4 = p0.E.a.f67503a
                goto L4b
            L49:
                p0.E r4 = r15.f64775g
            L4b:
                r6 = r4
                r4 = r2
                goto L79
            L4e:
                int r3 = r15.f64770b
                java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
                if (r3 < 0) goto L57
                goto L58
            L57:
                r4 = 0
            L58:
                if (r4 == 0) goto L5f
                int r3 = r4.intValue()
                goto L65
            L5f:
                long r3 = r15.f64771c
                int r3 = r2.d(r3, r12)
            L65:
                int r2 = r2.d(r10, r12)
                int r4 = r15.f64770b
                if (r4 >= 0) goto L71
                if (r3 != r2) goto L71
                goto L109
            L71:
                p0.E r4 = r15.f64775g
                m0.L r5 = p251m0.L.Selection
                r1.w(r5)
                goto L4b
            L79:
                k0.b r2 = r9.d()
                long r13 = r2.f61739d
                l0.m1 r2 = r1.f64740a
                k0.b r2 = r2.d()
                r8 = 0
                r7 = 0
                r5 = 0
                long r2 = r1.A(r2, r3, r4, r5, r6, r7, r8)
                int r4 = r15.f64770b
                r5 = -1
                r6 = 32
                if (r4 != r5) goto L9e
                boolean r4 = p507z1.W.d(r2)
                if (r4 != 0) goto L9e
                long r4 = r2 >> r6
                int r4 = (int) r4
                r15.f64770b = r4
            L9e:
                boolean r4 = p507z1.W.h(r2)
                r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
                if (r4 == 0) goto Lb2
                long r4 = r2 & r7
                int r4 = (int) r4
                long r2 = r2 >> r6
                int r2 = (int) r2
                long r2 = Nj.C1727u0.d(r4, r2)
            Lb2:
                boolean r4 = p507z1.W.c(r2, r13)
                if (r4 != 0) goto Lf5
                long r4 = r2 >> r6
                int r4 = (int) r4
                long r5 = r13 >> r6
                int r5 = (int) r5
                r16 = r7
                if (r4 == r5) goto Lcd
                long r7 = r2 & r16
                int r6 = (int) r7
                long r7 = r13 & r16
                int r7 = (int) r7
                if (r6 != r7) goto Lcd
                b0.F0 r4 = p024b0.F0.SelectionStart
                goto Lf1
            Lcd:
                if (r4 != r5) goto Lda
                long r6 = r2 & r16
                int r6 = (int) r6
                long r7 = r13 & r16
                int r7 = (int) r7
                if (r6 == r7) goto Lda
                b0.F0 r4 = p024b0.F0.SelectionEnd
                goto Lf1
            Lda:
                long r6 = r2 & r16
                int r6 = (int) r6
                int r4 = r4 + r6
                float r4 = (float) r4
                r6 = 1073741824(0x40000000, float:2.0)
                float r4 = r4 / r6
                long r7 = r13 & r16
                int r7 = (int) r7
                int r5 = r5 + r7
                float r5 = (float) r5
                float r5 = r5 / r6
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 <= 0) goto Lef
                b0.F0 r4 = p024b0.F0.SelectionEnd
                goto Lf1
            Lef:
                b0.F0 r4 = p024b0.F0.SelectionStart
            Lf1:
                r15.f64773e = r4
                r15.f64774f = r12
            Lf5:
                boolean r4 = p507z1.W.d(r13)
                if (r4 != 0) goto L101
                boolean r4 = p507z1.W.d(r2)
                if (r4 != 0) goto L104
            L101:
                r9.j(r2)
            L104:
                b0.F0 r0 = r15.f64773e
                r1.z(r0, r10)
            L109:
                return
        }

        public final void f() {
                r4 = this;
                long r0 = r4.f64771c
                r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
                long r0 = r0 & r2
                r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L38
                m0.q r0 = r4.f64776h
                r0.d()
                r1 = -1
                r4.f64770b = r1
                r4.f64771c = r2
                r2 = 0
                r4.f64772d = r2
                r0.w = r1
                J3.k r1 = p0.E.a.f67503a
                r4.f64775g = r1
                m0.q$a r1 = m0.q.a.None
                z0.C0 r2 = r0.f64756r
                r2.setValue(r1)
                b9.i r1 = r4.f64769a
                r1.invoke()
                boolean r4 = r4.f64774f
                if (r4 == 0) goto L38
                r0.r()
            L38:
                return
        }

        @Override // p024b0.InterfaceC3024m1
        public final void onCancel() {
                r0 = this;
                r0.f()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64777a = null;

        static {
                l0.s0[] r0 = p233l0.EnumC5304s0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                l0.s0 r1 = p233l0.EnumC5304s0.Untransformed     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                l0.s0 r1 = p233l0.EnumC5304s0.Deletion     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                l0.s0 r1 = p233l0.EnumC5304s0.Insertion     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                l0.s0 r1 = p233l0.EnumC5304s0.Replacement     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                m0.q.d.f64777a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$maybeSuggestSelectionRange$1", f = "TextFieldSelectionState.kt", l = {1095}, m = "invokeSuspend", v = 1)
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p311p0.InterfaceC5635s f64779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.CharSequence f64780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f64781d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p251m0.q f64782e;

        public e(p311p0.InterfaceC5635s r1, java.lang.CharSequence r2, long r3, p251m0.q r5, kotlin.coroutines.Continuation<? super m0.q.e> r6) {
                r0 = this;
                r0.f64779b = r1
                r0.f64780c = r2
                r0.f64781d = r3
                r0.f64782e = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                m0.q$e r0 = new m0.q$e
                long r3 = r7.f64781d
                m0.q r5 = r7.f64782e
                p0.s r1 = r7.f64779b
                java.lang.CharSequence r2 = r7.f64780c
                r6 = r9
                r0.<init>(r1, r2, r3, r5, r6)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                m0.q$e r0 = (m0.q.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f64778a
                long r2 = r6.f64781d
                java.lang.CharSequence r4 = r6.f64780c
                r5 = 1
                if (r1 == 0) goto L19
                if (r1 != r5) goto L11
                p020ai.r.b(r7)
                goto L27
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L19:
                p020ai.r.b(r7)
                r6.f64778a = r5
                p0.s r7 = r6.f64779b
                java.lang.Object r7 = r7.b(r4, r2, r6)
                if (r7 != r0) goto L27
                return r0
            L27:
                z1.W r7 = (p507z1.W) r7
                m0.q r6 = r6.f64782e
                boolean r0 = r6.f64744e
                if (r0 != 0) goto L5c
                if (r7 == 0) goto L5c
                l0.m1 r6 = r6.f64740a
                k0.b r0 = r6.d()
                java.lang.CharSequence r0 = r0.f61738c
                boolean r0 = kotlin.jvm.internal.l.c(r0, r4)
                if (r0 == 0) goto L5c
                k0.b r0 = r6.d()
                long r0 = r0.f61739d
                boolean r0 = p507z1.W.c(r0, r2)
                if (r0 == 0) goto L5c
                k0.b r0 = r6.d()
                long r0 = r0.f61739d
                long r2 = r7.f86329a
                boolean r7 = p507z1.W.c(r2, r0)
                if (r7 != 0) goto L5c
                r6.j(r2)
            L5c:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public q(p233l0.m1 r1, p233l0.l1 r2, O1.c r3, boolean r4, boolean r5, boolean r6, p153h0.q r7, Nj.G r8, p311p0.InterfaceC5635s r9, p312p1.InterfaceC5669l0 r10) {
            r0 = this;
            r0.<init>()
            r0.f64740a = r1
            r0.f64741b = r2
            r0.f64742c = r3
            r0.f64743d = r5
            r0.f64744e = r6
            r0.f64745f = r7
            r0.f64746g = r8
            r0.f64747h = r9
            r0.f64748i = r10
            r0.f64749j = r4
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            z0.C0 r1 = C4.f.h(r1)
            r0.l = r1
            U0.c r1 = new U0.c
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r1.<init>(r2)
            z0.C0 r1 = C4.f.h(r1)
            r0.f64753o = r1
            U0.c r1 = new U0.c
            r1.<init>(r2)
            z0.C0 r1 = C4.f.h(r1)
            r0.f64754p = r1
            r1 = 0
            z0.C0 r1 = C4.f.h(r1)
            r0.f64755q = r1
            m0.q$a r1 = m0.q.a.None
            z0.C0 r1 = C4.f.h(r1)
            r0.f64756r = r1
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            z0.C0 r2 = C4.f.h(r1)
            r0.f64757s = r2
            m0.L r2 = p251m0.L.None
            z0.C0 r2 = C4.f.h(r2)
            r0.f64758t = r2
            z0.C0 r1 = C4.f.h(r1)
            r0.f64759u = r1
            r1 = -1
            r0.w = r1
            F7.g r1 = new F7.g
            r2 = 11
            r1.<init>(r0, r2)
            z0.M r1 = C4.f.f(r1)
            r0.f64762y = r1
            m0.a r1 = new m0.a
            p1.l0 r2 = r0.f64748i
            r1.<init>(r2)
            r0.f64763z = r1
            return
    }

    public static final java.lang.Object a(p251m0.q r8, p173i1.E r9, p150gi.c r10) {
            r8.getClass()
            boolean r0 = r10 instanceof p251m0.s
            if (r0 == 0) goto L17
            r0 = r10
            m0.s r0 = (p251m0.s) r0
            int r1 = r0.f64799e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L17
            int r1 = r1 - r2
            r0.f64799e = r1
        L15:
            r6 = r0
            goto L1d
        L17:
            m0.s r0 = new m0.s
            r0.<init>(r8, r10)
            goto L15
        L1d:
            java.lang.Object r10 = r6.f64797c
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f64799e
            r2 = 1
            if (r1 == 0) goto L3b
            if (r1 != r2) goto L33
            kotlin.jvm.internal.E r9 = r6.f64796b
            kotlin.jvm.internal.E r1 = r6.f64795a
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L30
            goto L77
        L30:
            r0 = move-exception
            r10 = r0
            goto L82
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            p020ai.r.b(r10)
            kotlin.jvm.internal.E r10 = new kotlin.jvm.internal.E
            r10.<init>()
            r3 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r10.f62968a = r3
            kotlin.jvm.internal.E r7 = new kotlin.jvm.internal.E
            r7.<init>()
            r7.f62968a = r3
            r1 = r2
            m0.l r2 = new m0.l     // Catch: java.lang.Throwable -> L7d
            r2.<init>(r10, r7, r8)     // Catch: java.lang.Throwable -> L7d
            m0.m r3 = new m0.m     // Catch: java.lang.Throwable -> L7d
            r3.<init>(r10, r7, r8)     // Catch: java.lang.Throwable -> L7d
            b9.l r4 = new b9.l     // Catch: java.lang.Throwable -> L7d
            r5 = 2
            r4.<init>(r10, r7, r8, r5)     // Catch: java.lang.Throwable -> L7d
            m0.n r5 = new m0.n     // Catch: java.lang.Throwable -> L7d
            r5.<init>(r7, r10, r8)     // Catch: java.lang.Throwable -> L7d
            r6.f64795a = r10     // Catch: java.lang.Throwable -> L7d
            r6.f64796b = r7     // Catch: java.lang.Throwable -> L7d
            r6.f64799e = r1     // Catch: java.lang.Throwable -> L7d
            r1 = r9
            java.lang.Object r9 = O.S.e(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L7d
            if (r9 != r0) goto L75
            return r0
        L75:
            r1 = r10
            r9 = r7
        L77:
            g(r1, r9, r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L7d:
            r0 = move-exception
            r9 = r0
            r1 = r10
            r10 = r9
            r9 = r7
        L82:
            g(r1, r9, r8)
            throw r10
    }

    public static final java.lang.Object b(p251m0.q r14, p173i1.E r15, boolean r16, p150gi.c r17) {
            r0 = r17
            r14.getClass()
            boolean r1 = r0 instanceof p251m0.t
            if (r1 == 0) goto L19
            r1 = r0
            m0.t r1 = (p251m0.t) r1
            int r2 = r1.f64805f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r2 & r3
            if (r5 == 0) goto L19
            int r2 = r2 - r3
            r1.f64805f = r2
        L17:
            r7 = r1
            goto L1f
        L19:
            m0.t r1 = new m0.t
            r1.<init>(r14, r0)
            goto L17
        L1f:
            java.lang.Object r0 = r7.f64803d
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f64805f
            r6 = 1
            if (r1 == 0) goto L40
            if (r1 != r6) goto L38
            b0.F0 r1 = r7.f64802c
            kotlin.jvm.internal.E r2 = r7.f64801b
            kotlin.jvm.internal.E r3 = r7.f64800a
            p020ai.r.b(r0)     // Catch: java.lang.Throwable -> L35
            goto L98
        L35:
            r0 = move-exception
            goto Lb0
        L38:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L40:
            p020ai.r.b(r0)
            kotlin.jvm.internal.E r2 = new kotlin.jvm.internal.E
            r2.<init>()
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r2.f62968a = r0
            kotlin.jvm.internal.E r3 = new kotlin.jvm.internal.E
            r3.<init>()
            r0 = 0
            r3.f62968a = r0
            if (r16 == 0) goto L5e
            b0.F0 r0 = p024b0.F0.SelectionStart
        L5c:
            r1 = r0
            goto L61
        L5e:
            b0.F0 r0 = p024b0.F0.SelectionEnd
            goto L5c
        L61:
            m0.o r0 = new m0.o     // Catch: java.lang.Throwable -> Lac
            r4 = r14
            r5 = r16
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> Lac
            r9 = r0
            m0.p r10 = new m0.p     // Catch: java.lang.Throwable -> Lac
            r10.<init>(r2, r3, r14)     // Catch: java.lang.Throwable -> Lac
            androidx.work.impl.utils.v r11 = new androidx.work.impl.utils.v     // Catch: java.lang.Throwable -> Lac
            r0 = 2
            r11.<init>(r2, r14, r3, r0)     // Catch: java.lang.Throwable -> Lac
            m0.k r0 = new m0.k     // Catch: java.lang.Throwable -> Lac
            r4 = r3
            r3 = r2
            r2 = r4
            r4 = r14
            r5 = r16
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> La8
            r12 = r2
            r13 = r3
            r7.f64800a = r13     // Catch: java.lang.Throwable -> La4
            r7.f64801b = r12     // Catch: java.lang.Throwable -> La4
            r7.f64802c = r1     // Catch: java.lang.Throwable -> La4
            r7.f64805f = r6     // Catch: java.lang.Throwable -> La4
            r2 = r15
            r6 = r0
            r3 = r9
            r4 = r10
            r5 = r11
            java.lang.Object r0 = O.S.e(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> La4
            if (r0 != r8) goto L96
            return r8
        L96:
            r2 = r12
            r3 = r13
        L98:
            b0.F0 r0 = r14.l()
            if (r0 != r1) goto La1
            h(r3, r2, r14)
        La1:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        La4:
            r0 = move-exception
        La5:
            r2 = r12
            r3 = r13
            goto Lb0
        La8:
            r0 = move-exception
            r12 = r2
            r13 = r3
            goto Lb0
        Lac:
            r0 = move-exception
            r13 = r2
            r12 = r3
            goto La5
        Lb0:
            b0.F0 r4 = r14.l()
            if (r4 != r1) goto Lb9
            h(r3, r2, r14)
        Lb9:
            throw r0
    }

    public static final void g(kotlin.jvm.internal.E r4, kotlin.jvm.internal.E r5, p251m0.q r6) {
            long r0 = r4.f62968a
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r0 = r0 & r2
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L18
            r4.f62968a = r2
            r5.f62968a = r2
            r6.d()
        L18:
            return
    }

    public static final void h(kotlin.jvm.internal.E r4, kotlin.jvm.internal.E r5, p251m0.q r6) {
            long r0 = r4.f62968a
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r0 = r0 & r2
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1d
            r6.d()
            r4.f62968a = r2
            r0 = 0
            r5.f62968a = r0
            r4 = -1
            r6.w = r4
        L1d:
            return
    }

    public final long A(p213k0.b r13, int r14, int r15, boolean r16, p311p0.E r17, boolean r18, boolean r19) {
            r12 = this;
            r0 = r17
            long r1 = r13.f61739d
            z1.W r3 = new z1.W
            r3.<init>(r1)
            if (r19 != 0) goto L14
            if (r18 != 0) goto L15
            boolean r1 = p507z1.W.d(r1)
            if (r1 != 0) goto L14
            goto L15
        L14:
            r3 = 0
        L15:
            l0.l1 r1 = r12.f64741b
            z1.Q r4 = r1.c()
            r1 = 0
            r2 = 1
            if (r4 != 0) goto L22
            long r3 = p507z1.W.f86327b
            goto L71
        L22:
            if (r3 != 0) goto L31
            J3.l r5 = p0.E.a.f67504b
            boolean r5 = kotlin.jvm.internal.l.c(r0, r5)
            if (r5 == 0) goto L31
            long r3 = Nj.C1727u0.d(r14, r15)
            goto L71
        L31:
            int r7 = r12.w
            if (r3 == 0) goto L39
            long r5 = r3.f86329a
        L37:
            r8 = r5
            goto L3c
        L39:
            long r5 = p507z1.W.f86327b
            goto L37
        L3c:
            if (r3 != 0) goto L44
            r10 = r2
        L3f:
            r5 = r14
            r6 = r15
            r11 = r16
            goto L46
        L44:
            r10 = r1
            goto L3f
        L46:
            p0.d0 r4 = p311p0.T.a(r4, r5, r6, r7, r8, r10, r11)
            if (r3 == 0) goto L57
            p0.d0 r5 = r12.f64760v
            boolean r5 = r4.b(r5)
            if (r5 != 0) goto L57
            long r3 = r3.f86329a
            goto L71
        L57:
            p0.D r0 = r0.c(r4)
            p0.D$a r3 = r0.f67497a
            int r3 = r3.f67501b
            p0.D$a r0 = r0.f67498b
            int r0 = r0.f67501b
            long r5 = Nj.C1727u0.d(r3, r0)
            r12.f64760v = r4
            if (r16 == 0) goto L6d
            r0 = r14
            goto L6e
        L6d:
            r0 = r15
        L6e:
            r12.w = r0
            r3 = r5
        L71:
            long r5 = r13.f61739d
            boolean r13 = p507z1.W.c(r3, r5)
            if (r13 == 0) goto L7a
            goto Lb4
        L7a:
            boolean r13 = p507z1.W.h(r3)
            boolean r0 = p507z1.W.h(r5)
            if (r13 == r0) goto L9b
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r3
            int r13 = (int) r7
            r0 = 32
            long r7 = r3 >> r0
            int r0 = (int) r7
            long r7 = Nj.C1727u0.d(r13, r0)
            boolean r13 = p507z1.W.c(r7, r5)
            if (r13 == 0) goto L9b
            r1 = r2
        L9b:
            z0.C0 r13 = r12.l
            java.lang.Object r13 = r13.getValue()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Lb4
            if (r1 != 0) goto Lb4
            d1.a r12 = r12.f64750k
            if (r12 == 0) goto Lb4
            r13 = 9
            r12.a(r13)
        Lb4:
            return r3
    }

    public final U0.d c(p507z1.Q r7, p213k0.b r8) {
            r6 = this;
            long r0 = r8.f61739d
            boolean r0 = p507z1.W.d(r0)
            if (r0 != 0) goto Lb
            U0.d r6 = U0.d.f21744e
            return r6
        Lb:
            long r0 = r8.f61739d
            r8 = 32
            long r0 = r0 >> r8
            int r0 = (int) r0
            U0.d r0 = r7.c(r0)
            O1.c r6 = r6.f64742c
            float r1 = p024b0.C3036q1.f34639a
            float r6 = r6.A1(r1)
            double r1 = (double) r6
            double r1 = java.lang.Math.floor(r1)
            float r6 = (float) r1
            r1 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r2 >= 0) goto L2a
            r6 = r1
        L2a:
            z1.P r1 = r7.f86313a
            O1.n r2 = O1.n.Ltr
            O1.n r1 = r1.f86310h
            r3 = 2
            if (r1 != r2) goto L3a
            float r1 = (float) r3
            float r1 = r6 / r1
            float r2 = r0.f21745a
            float r1 = r1 + r2
            goto L41
        L3a:
            float r1 = (float) r3
            float r1 = r6 / r1
            float r2 = r0.f21747c
            float r1 = r2 - r1
        L41:
            long r4 = r7.f86315c
            long r7 = r4 >> r8
            int r7 = (int) r7
            float r7 = (float) r7
            float r8 = (float) r3
            float r8 = r6 / r8
            float r7 = r7 - r8
            int r2 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r2 <= 0) goto L50
            r1 = r7
        L50:
            int r7 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r7 >= 0) goto L55
            r1 = r8
        L55:
            int r6 = (int) r6
            int r6 = r6 % r3
            r7 = 1
            if (r6 != r7) goto L64
            double r6 = (double) r1
            double r6 = java.lang.Math.floor(r6)
            float r6 = (float) r6
            r7 = 1056964608(0x3f000000, float:0.5)
            float r6 = r6 + r7
            goto L6a
        L64:
            double r6 = (double) r1
            double r6 = java.lang.Math.rint(r6)
            float r6 = (float) r6
        L6a:
            float r7 = r6 - r8
            float r6 = r6 + r8
            U0.d r8 = new U0.d
            float r1 = r0.f21746b
            float r0 = r0.f21748d
            r8.<init>(r7, r1, r6, r0)
            return r8
    }

    public final void d() {
            r4 = this;
            z0.C0 r0 = r4.f64755q
            r1 = 0
            r0.setValue(r1)
            U0.c r0 = new U0.c
            r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r0.<init>(r1)
            z0.C0 r3 = r4.f64754p
            r3.setValue(r0)
            U0.c r0 = new U0.c
            r0.<init>(r1)
            z0.C0 r4 = r4.f64753o
            r4.setValue(r0)
            return
    }

    public final java.lang.Object e(boolean r5, p150gi.i r6) {
            r4 = this;
            l0.m1 r6 = r4.f64740a
            k0.b r0 = r6.d()
            long r0 = r0.f61739d
            boolean r0 = p507z1.W.d(r0)
            if (r0 != 0) goto L37
            boolean r0 = r4.f64744e
            if (r0 != 0) goto L37
            k0.b r0 = r6.d()
            long r1 = r0.f61739d
            int r1 = p507z1.W.g(r1)
            long r2 = r0.f61739d
            int r2 = p507z1.W.f(r2)
            java.lang.CharSequence r0 = r0.f61738c
            java.lang.CharSequence r0 = r0.subSequence(r1, r2)
            z1.c r1 = new z1.c
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            if (r5 == 0) goto L38
            r6.a()
            goto L38
        L37:
            r1 = 0
        L38:
            if (r1 != 0) goto L3d
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L3d:
            p1.l0 r4 = r4.f64748i
            p1.j0 r5 = R.a.a(r1)
            kotlin.Unit r4 = r4.a(r5)
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            if (r4 != r5) goto L4c
            return r4
        L4c:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public final java.lang.Object f(p150gi.i r5) {
            r4 = this;
            l0.m1 r5 = r4.f64740a
            k0.b r0 = r5.d()
            long r0 = r0.f61739d
            boolean r0 = p507z1.W.d(r0)
            if (r0 != 0) goto L3b
            boolean r0 = r4.m()
            if (r0 == 0) goto L3b
            boolean r0 = r4.f64744e
            if (r0 != 0) goto L3b
            k0.b r0 = r5.d()
            long r1 = r0.f61739d
            int r1 = p507z1.W.g(r1)
            long r2 = r0.f61739d
            int r2 = p507z1.W.f(r2)
            java.lang.CharSequence r0 = r0.f61738c
            java.lang.CharSequence r0 = r0.subSequence(r1, r2)
            z1.c r1 = new z1.c
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            r5.c()
            goto L3c
        L3b:
            r1 = 0
        L3c:
            if (r1 != 0) goto L41
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L41:
            p1.l0 r4 = r4.f64748i
            p1.j0 r5 = R.a.a(r1)
            kotlin.Unit r4 = r4.a(r5)
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            if (r4 != r5) goto L50
            return r4
        L50:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public final java.lang.Object i(p173i1.E r3, p150gi.i r4) {
            r2 = this;
            m0.u r0 = new m0.u
            r1 = 0
            r0.<init>(r2, r1)
            java.lang.Object r2 = r3.F0(r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto Lf
            return r2
        Lf:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public final p251m0.C5425e j(boolean r9) {
            r8 = this;
            l0.m1 r0 = r8.f64740a
            k0.b r0 = r0.d()
            z0.C0 r1 = r8.f64757s
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            z0.C0 r2 = r8.f64756r
            java.lang.Object r2 = r2.getValue()
            m0.q$a r2 = (m0.q.a) r2
            m0.q$a r3 = m0.q.a.None
            r4 = 1
            r5 = 0
            if (r2 != r3) goto L22
            r2 = r4
            goto L23
        L22:
            r2 = r5
        L23:
            b0.F0 r3 = r8.l()
            if (r1 == 0) goto L79
            if (r2 == 0) goto L79
            long r1 = r0.f61739d
            boolean r1 = p507z1.W.d(r1)
            if (r1 == 0) goto L79
            kotlin.Pair<k0.g, z1.W> r1 = r0.f61741f
            if (r1 != 0) goto L79
            java.lang.CharSequence r0 = r0.f61738c
            int r0 = r0.length()
            if (r0 <= 0) goto L79
            b0.F0 r0 = p024b0.F0.Cursor
            if (r3 == r0) goto L7a
            M0.g r1 = M0.g.a.a()
            if (r1 == 0) goto L4f
            oi.l r0 = r1.e()
        L4d:
            r2 = r0
            goto L51
        L4f:
            r0 = 0
            goto L4d
        L51:
            M0.g r3 = M0.g.a.b(r1)
            U0.d r0 = r8.k()     // Catch: java.lang.Throwable -> L73
            long r6 = r0.c()     // Catch: java.lang.Throwable -> L73
            M0.g.a.d(r1, r3, r2)
            m1.A r0 = r8.q()
            if (r0 == 0) goto L6f
            U0.d r0 = p311p0.Y.b(r0)
            boolean r0 = p311p0.Y.a(r6, r0)
            goto L70
        L6f:
            r0 = r5
        L70:
            if (r0 == 0) goto L79
            goto L7a
        L73:
            r0 = move-exception
            r8 = r0
            M0.g.a.d(r1, r3, r2)
            throw r8
        L79:
            r4 = r5
        L7a:
            if (r4 != 0) goto L7f
            m0.e r8 = p251m0.C5425e.f64694f
            return r8
        L7f:
            m0.e r0 = new m0.e
            if (r9 == 0) goto L8d
            U0.d r8 = r8.k()
            long r8 = r8.c()
        L8b:
            r2 = r8
            goto L93
        L8d:
            r8 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            goto L8b
        L93:
            K1.g r5 = K1.g.Ltr
            r1 = 1
            r4 = 0
            r6 = 0
            r0.<init>(r1, r2, r4, r5, r6)
            return r0
    }

    public final U0.d k() {
            r2 = this;
            l0.l1 r0 = r2.f64741b
            z1.Q r0 = r0.c()
            if (r0 != 0) goto Lb
            U0.d r2 = U0.d.f21744e
            return r2
        Lb:
            l0.m1 r1 = r2.f64740a
            k0.b r1 = r1.d()
            U0.d r2 = r2.c(r0, r1)
            return r2
    }

    public final p024b0.F0 l() {
            r0 = this;
            z0.C0 r0 = r0.f64755q
            java.lang.Object r0 = r0.getValue()
            b0.F0 r0 = (p024b0.F0) r0
            return r0
    }

    public final boolean m() {
            r0 = this;
            boolean r0 = r0.f64749j
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final long n() {
            r9 = this;
            z0.C0 r0 = r9.f64754p
            java.lang.Object r1 = r0.getValue()
            U0.c r1 = (U0.c) r1
            long r1 = r1.f21743a
            r3 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r1 = r1 & r3
            r5 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto L1a
            return r5
        L1a:
            z0.C0 r1 = r9.f64753o
            java.lang.Object r2 = r1.getValue()
            U0.c r2 = (U0.c) r2
            long r7 = r2.f21743a
            long r2 = r7 & r3
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L39
            java.lang.Object r0 = r0.getValue()
            U0.c r0 = (U0.c) r0
            long r0 = r0.f21743a
            l0.l1 r9 = r9.f64741b
            long r0 = com.apple.android.music.library3.N0.f(r9, r0)
            return r0
        L39:
            java.lang.Object r0 = r0.getValue()
            U0.c r0 = (U0.c) r0
            long r2 = r0.f21743a
            java.lang.Object r0 = r1.getValue()
            U0.c r0 = (U0.c) r0
            long r0 = r0.f21743a
            m1.A r9 = r9.q()
            if (r9 == 0) goto L55
            r4 = 0
            long r5 = r9.p(r4)
        L55:
            long r0 = U0.c.e(r0, r5)
            long r0 = U0.c.f(r2, r0)
            return r0
    }

    public final long o(boolean r6) {
            r5 = this;
            l0.l1 r0 = r5.f64741b
            z1.Q r0 = r0.c()
            if (r0 != 0) goto Lb
            r5 = 0
            return r5
        Lb:
            l0.m1 r5 = r5.f64740a
            k0.b r5 = r5.d()
            long r1 = r5.f61739d
            if (r6 == 0) goto L1d
            int r5 = p507z1.W.f86328c
            r5 = 32
            long r3 = r1 >> r5
        L1b:
            int r5 = (int) r3
            goto L26
        L1d:
            int r5 = p507z1.W.f86328c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            goto L1b
        L26:
            boolean r1 = p507z1.W.h(r1)
            long r5 = com.apple.android.music.library3.N0.h(r0, r5, r6, r1)
            return r5
    }

    public final p251m0.C5425e p(boolean r18, boolean r19) {
            r17 = this;
            r0 = r17
            if (r18 == 0) goto L7
            b0.F0 r1 = p024b0.F0.SelectionStart
            goto L9
        L7:
            b0.F0 r1 = p024b0.F0.SelectionEnd
        L9:
            l0.l1 r2 = r0.f64741b
            z1.Q r2 = r2.c()
            if (r2 != 0) goto L14
            m0.e r0 = p251m0.C5425e.f64694f
            return r0
        L14:
            l0.m1 r3 = r0.f64740a
            k0.b r4 = r3.d()
            long r4 = r4.f61739d
            boolean r6 = p507z1.W.d(r4)
            if (r6 == 0) goto L25
            m0.e r0 = p251m0.C5425e.f64694f
            return r0
        L25:
            long r6 = r17.o(r18)
            z0.C0 r8 = r0.f64756r
            java.lang.Object r8 = r8.getValue()
            m0.q$a r8 = (m0.q.a) r8
            m0.q$a r9 = m0.q.a.None
            r10 = 0
            r11 = 1
            if (r8 != r9) goto L51
            b0.F0 r8 = r0.l()
            if (r8 == r1) goto L4f
            m1.A r1 = r0.q()
            if (r1 == 0) goto L4c
            U0.d r1 = p311p0.Y.b(r1)
            boolean r1 = p311p0.Y.a(r6, r1)
            goto L4d
        L4c:
            r1 = r10
        L4d:
            if (r1 == 0) goto L51
        L4f:
            r1 = r11
            goto L52
        L51:
            r1 = r10
        L52:
            if (r1 != 0) goto L57
            m0.e r0 = p251m0.C5425e.f64694f
            return r0
        L57:
            k0.b r1 = r3.d()
            kotlin.Pair<k0.g, z1.W> r1 = r1.f61741f
            if (r1 != 0) goto L61
            r1 = r11
            goto L62
        L61:
            r1 = r10
        L62:
            if (r1 != 0) goto L67
            m0.e r0 = p251m0.C5425e.f64694f
            return r0
        L67:
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r1 = 32
            if (r18 == 0) goto L74
            long r10 = r4 >> r1
            int r3 = (int) r10
            goto L7c
        L74:
            long r12 = r4 & r8
            int r3 = (int) r12
            int r3 = r3 - r11
            int r3 = java.lang.Math.max(r3, r10)
        L7c:
            K1.g r15 = r2.a(r3)
            boolean r16 = p507z1.W.h(r4)
            if (r19 == 0) goto L96
            m1.A r0 = r0.q()
            if (r0 == 0) goto L94
            U0.d r0 = p311p0.Y.b(r0)
            long r6 = com.apple.android.music.library3.N0.e(r6, r0)
        L94:
            r12 = r6
            goto L9c
        L96:
            r6 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            goto L94
        L9c:
            if (r18 == 0) goto La2
            long r0 = r4 >> r1
        La0:
            int r0 = (int) r0
            goto La5
        La2:
            long r0 = r4 & r8
            goto La0
        La5:
            m0.e r10 = new m0.e
            float r14 = p024b0.N1.a(r2, r0)
            r11 = 1
            r10.<init>(r11, r12, r14, r15, r16)
            return r10
    }

    public final p252m1.A q() {
            r1 = this;
            l0.l1 r1 = r1.f64741b
            m1.A r1 = r1.e()
            if (r1 == 0) goto Lf
            boolean r0 = r1.b()
            if (r0 == 0) goto Lf
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public final void r() {
            r8 = this;
            p0.s r1 = r8.f64747h
            if (r1 != 0) goto L5
            goto L2f
        L5:
            l0.m1 r0 = r8.f64740a
            k0.b r2 = r0.d()
            java.lang.CharSequence r2 = r2.f61738c
            k0.b r0 = r0.d()
            long r3 = r0.f61739d
            int r0 = r2.length()
            if (r0 <= 0) goto L2f
            boolean r0 = p507z1.W.d(r3)
            if (r0 != 0) goto L2f
            Nj.I r7 = Nj.I.UNDISPATCHED
            m0.q$e r0 = new m0.q$e
            r6 = 0
            r5 = r8
            r0.<init>(r1, r2, r3, r5, r6)
            Nj.G r8 = r5.f64746g
            r1 = 0
            r2 = 1
            Nj.C1699g.c(r8, r1, r7, r0, r2)
        L2f:
            return
    }

    public final java.lang.Object s(p150gi.c r7) {
            r6 = this;
            boolean r0 = r7 instanceof p251m0.y
            if (r0 == 0) goto L13
            r0 = r7
            m0.y r0 = (p251m0.y) r0
            int r1 = r0.f64815d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64815d = r1
            goto L18
        L13:
            m0.y r0 = new m0.y
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f64813b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f64815d
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            p020ai.r.b(r7)
            goto L6e
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            M.a r2 = r0.f64812a
            p020ai.r.b(r7)
            goto L5e
        L3b:
            p020ai.r.b(r7)
            goto L83
        L3f:
            p020ai.r.b(r7)
            Q9.f r7 = r6.f64752n
            if (r7 == 0) goto L7a
            java.lang.Object r7 = r7.f15749b
            l0.b1 r7 = (p233l0.b1) r7
            M.a r2 = M.c.a(r7)
            if (r2 != 0) goto L51
            goto L7a
        L51:
            p1.l0 r7 = r6.f64748i
            r0.f64812a = r2
            r0.f64815d = r4
            p1.j0 r7 = r7.b()
            if (r7 != r1) goto L5e
            goto L82
        L5e:
            p1.j0 r7 = (p312p1.C5665j0) r7
            r4 = 0
            if (r7 != 0) goto L71
            r0.f64812a = r4
            r0.f64815d = r3
            java.lang.Object r6 = r6.t(r0)
            if (r6 != r1) goto L6e
            goto L82
        L6e:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L71:
            android.content.ClipData r6 = r7.f67942a
            r6.getDescription()
            r2.a()
            throw r4
        L7a:
            r0.f64815d = r5
            java.lang.Object r6 = r6.t(r0)
            if (r6 != r1) goto L83
        L82:
            return r1
        L83:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final java.lang.Object t(p150gi.c r7) {
            r6 = this;
            boolean r0 = r7 instanceof p251m0.z
            if (r0 == 0) goto L13
            r0 = r7
            m0.z r0 = (p251m0.z) r0
            int r1 = r0.f64818c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64818c = r1
            goto L18
        L13:
            m0.z r0 = new m0.z
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f64816a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f64818c
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            p020ai.r.b(r7)
            goto L62
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p020ai.r.b(r7)
            goto L45
        L37:
            p020ai.r.b(r7)
            p1.l0 r7 = r6.f64748i
            r0.f64818c = r5
            p1.j0 r7 = r7.b()
            if (r7 != r1) goto L45
            goto L61
        L45:
            p1.j0 r7 = (p312p1.C5665j0) r7
            if (r7 == 0) goto L73
            r0.f64818c = r4
            android.content.ClipData r7 = r7.f67942a
            android.content.ClipData$Item r7 = r7.getItemAt(r3)
            if (r7 == 0) goto L5e
            java.lang.CharSequence r7 = r7.getText()
            if (r7 == 0) goto L5e
            java.lang.String r7 = r7.toString()
            goto L5f
        L5e:
            r7 = 0
        L5f:
            if (r7 != r1) goto L62
        L61:
            return r1
        L62:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L67
            goto L73
        L67:
            n0.c r0 = p270n0.c.NeverMerge
            r1 = 10
            l0.m1 r6 = r6.f64740a
            p233l0.m1.h(r6, r7, r0, r3, r1)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L73:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final boolean u(long r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            l0.l1 r3 = r0.f64741b
            z1.Q r3 = r3.c()
            r4 = 0
            if (r3 != 0) goto L10
        Ld:
            r10 = r4
            goto L10a
        L10:
            z1.s r5 = r3.f86314b
            int r5 = r5.g(r1)
            r6 = -1
            if (r5 != r6) goto L1a
            goto Ld
        L1a:
            l0.m1 r0 = r0.f64740a
            z0.M r6 = r0.f63328d
            r7 = 0
            if (r6 == 0) goto L2c
            java.lang.Object r6 = r6.getValue()
            l0.m1$b r6 = (l0.m1.b) r6
            if (r6 == 0) goto L2c
            l0.D0 r6 = r6.f63332b
            goto L2d
        L2c:
            r6 = r7
        L2d:
            if (r6 == 0) goto L34
            long r5 = r6.a(r5, r4)
            goto L38
        L34:
            long r5 = Nj.C1727u0.d(r5, r5)
        L38:
            long r8 = r0.f(r5)
            boolean r10 = p507z1.W.d(r5)
            if (r10 == 0) goto L4b
            boolean r10 = p507z1.W.d(r8)
            if (r10 == 0) goto L4b
            l0.s0 r10 = p233l0.EnumC5304s0.Untransformed
            goto L6b
        L4b:
            boolean r10 = p507z1.W.d(r5)
            if (r10 != 0) goto L5a
            boolean r10 = p507z1.W.d(r8)
            if (r10 != 0) goto L5a
            l0.s0 r10 = p233l0.EnumC5304s0.Replacement
            goto L6b
        L5a:
            boolean r10 = p507z1.W.d(r5)
            if (r10 == 0) goto L69
            boolean r10 = p507z1.W.d(r8)
            if (r10 != 0) goto L69
            l0.s0 r10 = p233l0.EnumC5304s0.Insertion
            goto L6b
        L69:
            l0.s0 r10 = p233l0.EnumC5304s0.Deletion
        L6b:
            int[] r11 = m0.q.d.f64777a
            int r10 = r10.ordinal()
            r10 = r11[r10]
            r11 = 1
            r12 = 32
            if (r10 == r11) goto Le4
            r13 = 2
            if (r10 == r13) goto Le4
            r13 = 3
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r10 == r13) goto Lb3
            r13 = 4
            if (r10 != r13) goto Lad
            r10 = r4
            r16 = r5
            long r4 = r8 >> r12
            int r4 = (int) r4
            U0.d r4 = r3.c(r4)
            long r5 = r8 & r14
            int r5 = (int) r5
            U0.d r3 = r3.c(r5)
            float r4 = O2.j.e(r1, r4)
            float r1 = O2.j.e(r1, r3)
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 != 0) goto La4
            goto Laa
        La4:
            if (r1 >= 0) goto Laa
        La6:
            long r1 = r16 >> r12
        La8:
            int r1 = (int) r1
            goto Le8
        Laa:
            long r1 = r16 & r14
            goto La8
        Lad:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        Lb3:
            r10 = r4
            r16 = r5
            long r4 = r8 >> r12
            int r4 = (int) r4
            U0.d r4 = r3.c(r4)
            long r5 = r8 & r14
            int r5 = (int) r5
            U0.d r3 = r3.c(r5)
            float r4 = O2.j.e(r1, r4)
            float r1 = O2.j.e(r1, r3)
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 != 0) goto Ld1
            goto Ldc
        Ld1:
            if (r1 >= 0) goto Ldc
            l0.G0 r1 = new l0.G0
            l0.p1 r2 = p233l0.p1.Start
            r1.<init>(r2, r2)
        Lda:
            r7 = r1
            goto La6
        Ldc:
            l0.G0 r1 = new l0.G0
            l0.p1 r2 = p233l0.p1.End
            r1.<init>(r2, r2)
            goto Lda
        Le4:
            r10 = r4
            r16 = r5
            goto La6
        Le8:
            long r1 = Nj.C1727u0.d(r1, r1)
            k0.e r3 = r0.f63325a
            k0.b r3 = r3.b()
            long r3 = r3.f61739d
            boolean r3 = p507z1.W.c(r1, r3)
            z0.C0 r4 = r0.f63329e
            if (r3 == 0) goto L10b
            if (r7 == 0) goto L10a
            java.lang.Object r3 = r4.getValue()
            l0.G0 r3 = (p233l0.G0) r3
            boolean r3 = r7.equals(r3)
            if (r3 == 0) goto L10b
        L10a:
            return r10
        L10b:
            r0.k(r1)
            if (r7 == 0) goto L113
            r4.setValue(r7)
        L113:
            return r11
    }

    public final void v(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            z0.C0 r0 = r0.f64757s
            r0.setValue(r1)
            return
    }

    public final void w(p251m0.L r1) {
            r0 = this;
            z0.C0 r0 = r0.f64758t
            r0.setValue(r1)
            return
    }

    public final java.lang.Object x(p150gi.c r8) {
            r7 = this;
            boolean r0 = r8 instanceof p251m0.B
            if (r0 == 0) goto L13
            r0 = r8
            m0.B r0 = (p251m0.B) r0
            int r1 = r0.f64637c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64637c = r1
            goto L18
        L13:
            m0.B r0 = new m0.B
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f64635a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f64637c
            h0.q r3 = r7.f64745f
            z0.C0 r4 = r7.f64758t
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L36
            if (r2 != r6) goto L2e
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L2c
            goto L48
        L2c:
            r8 = move-exception
            goto L5d
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            p020ai.r.b(r8)
            m0.C r8 = new m0.C     // Catch: java.lang.Throwable -> L2c
            r2 = 0
            r8.<init>(r7, r2)     // Catch: java.lang.Throwable -> L2c
            r0.f64637c = r6     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r8 = Nj.H.e(r8, r0)     // Catch: java.lang.Throwable -> L2c
            if (r8 != r1) goto L48
            return r1
        L48:
            Nj.r0 r8 = (Nj.InterfaceC1721r0) r8     // Catch: java.lang.Throwable -> L2c
            r7.v(r5)
            java.lang.Object r7 = r4.getValue()
            m0.L r7 = (p251m0.L) r7
            m0.L r8 = p251m0.L.None
            if (r7 == r8) goto L5a
            r3.a()
        L5a:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L5d:
            r7.v(r5)
            java.lang.Object r7 = r4.getValue()
            m0.L r7 = (p251m0.L) r7
            m0.L r0 = p251m0.L.None
            if (r7 == r0) goto L6d
            r3.a()
        L6d:
            throw r8
    }

    public final kotlin.Unit y() {
            r2 = this;
            m0.a r2 = r2.f64763z
            p1.l0 r0 = r2.f64675a
            android.content.ClipboardManager r1 = r0.c()
            boolean r1 = r1.hasPrimaryClip()
            r2.f64676b = r1
            if (r1 == 0) goto L24
            android.content.ClipboardManager r0 = r0.c()
            android.content.ClipDescription r0 = r0.getPrimaryClipDescription()
            if (r0 == 0) goto L24
            java.lang.String r1 = "text/*"
            boolean r0 = r0.hasMimeType(r1)
            r1 = 1
            if (r0 != r1) goto L24
            goto L25
        L24:
            r1 = 0
        L25:
            r2.f64677c = r1
            kotlin.Unit r2 = kotlin.Unit.f62964a
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            return r2
    }

    public final void z(p024b0.F0 r2, long r3) {
            r1 = this;
            z0.C0 r0 = r1.f64755q
            r0.setValue(r2)
            U0.c r2 = new U0.c
            r2.<init>(r3)
            z0.C0 r1 = r1.f64754p
            r1.setValue(r2)
            return
    }
}
