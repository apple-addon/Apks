package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P implements p506z0.InterfaceC6980j {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f64863H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f64864L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final java.lang.String f64865M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p291o1.E f64866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p506z0.AbstractC7007x f64867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p252m1.O0 f64868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f64869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f64870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F.K<p291o1.E, m1.P.b> f64871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F.K<java.lang.Object, p291o1.E> f64872g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m1.P.c f64873h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m1.P.a f64874j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final F.K<java.lang.Object, p291o1.E> f64875k;
    public final m1.O0.a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final F.K<java.lang.Object, m1.M0.b> f64876x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final B0.c<java.lang.Object> f64877y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements p252m1.N0, p252m1.InterfaceC5440d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m1.P.c f64878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p252m1.P f64879b;

        public a(p252m1.P r1) {
                r0 = this;
                r0.<init>()
                r0.f64879b = r1
                m1.P$c r1 = r1.f64873h
                r0.f64878a = r1
                return
        }

        @Override // O1.c
        public final float A1(float r1) {
                r0 = this;
                m1.P$c r0 = r0.f64878a
                float r0 = r0.getDensity()
                float r0 = r0 * r1
                return r0
        }

        @Override // O1.c
        public final long B(float r1) {
                r0 = this;
                m1.P$c r0 = r0.f64878a
                long r0 = r0.B(r1)
                return r0
        }

        @Override // O1.c
        public final long C(long r1) {
                r0 = this;
                m1.P$c r0 = r0.f64878a
                long r0 = r0.C(r1)
                return r0
        }

        @Override // p252m1.InterfaceC5440d0
        public final p252m1.InterfaceC5436b0 G0(int r7, int r8, java.util.Map<p252m1.AbstractC5433a, java.lang.Integer> r9, p308oi.l<? super m1.y0.a, kotlin.Unit> r10) {
                r6 = this;
                r4 = 0
                m1.P$c r0 = r6.f64878a
                r1 = r7
                r2 = r8
                r3 = r9
                r5 = r10
                m1.b0 r6 = r0.e2(r1, r2, r3, r4, r5)
                return r6
        }

        @Override // O1.c
        public final float H0(long r1) {
                r0 = this;
                m1.P$c r0 = r0.f64878a
                float r0 = r0.H0(r1)
                return r0
        }

        @Override // O1.c
        public final float K(long r1) {
                r0 = this;
                m1.P$c r0 = r0.f64878a
                float r0 = r0.K(r1)
                return r0
        }

        @Override // p252m1.N0
        public final java.util.List<p252m1.Z> S(java.lang.Object r10, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r11) {
                r9 = this;
                m1.P r9 = r9.f64879b
                F.K<java.lang.Object, o1.E> r0 = r9.f64872g
                java.lang.Object r0 = r0.d(r10)
                o1.E r0 = (p291o1.E) r0
                o1.E r1 = r9.f64866a
                if (r0 == 0) goto L23
                java.util.List r2 = r1.B()
                B0.c$a r2 = (B0.c.a) r2
                B0.c<T> r2 = r2.f758a
                int r2 = r2.r(r0)
                int r3 = r9.f64869d
                if (r2 >= r3) goto L23
                java.util.List r9 = r0.z()
                return r9
            L23:
                B0.c<java.lang.Object> r0 = r9.f64877y
                int r2 = r0.f757c
                int r3 = r9.f64870e
                if (r2 < r3) goto L2c
                goto L31
            L2c:
                java.lang.String r2 = "Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list."
                p234l1.a.a(r2)
            L31:
                F.K<java.lang.Object, o1.E> r2 = r9.f64872g
                java.lang.Object r3 = r2.d(r10)
                o1.E r3 = (p291o1.E) r3
                int r4 = r0.f757c
                int r5 = r9.f64870e
                if (r4 != r5) goto L43
                r0.e(r10)
                goto L49
            L43:
                T[] r0 = r0.f755a
                r4 = r0[r5]
                r0[r5] = r10
            L49:
                int r0 = r9.f64870e
                r4 = 1
                int r0 = r0 + r4
                r9.f64870e = r0
                F.K<java.lang.Object, o1.E> r0 = r9.f64875k
                boolean r5 = r0.a(r10)
                r6 = 0
                F.K<java.lang.Object, m1.M0$b> r7 = r9.f64876x
                if (r5 != 0) goto L67
                if (r3 != 0) goto L67
                r9.l(r10, r11, r6)
                m1.M0$b r9 = r9.f(r10)
                r7.m(r10, r9)
                goto Lba
            L67:
                if (r5 != 0) goto L9f
                if (r3 == 0) goto L9f
                java.util.List r5 = r1.B()
                B0.c$a r5 = (B0.c.a) r5
                B0.c<T> r5 = r5.f758a
                int r5 = r5.r(r3)
                java.util.List r8 = r1.B()
                B0.c$a r8 = (B0.c.a) r8
                B0.c<T> r8 = r8.f758a
                int r8 = r8.f757c
                r9.k(r5, r8)
                int r5 = r9.f64864L
                int r5 = r5 + r4
                r9.f64864L = r5
                r2.k(r10)
                r0.m(r10, r3)
                m1.M0$b r2 = r9.f(r10)
                r7.m(r10, r2)
                boolean r1 = r1.b()
                if (r1 == 0) goto L9f
                r9.i()
            L9f:
                java.lang.Object r1 = r0.d(r10)
                o1.E r1 = (p291o1.E) r1
                if (r1 == 0) goto Lb0
                F.K<o1.E, m1.P$b> r2 = r9.f64871f
                java.lang.Object r2 = r2.d(r1)
                m1.P$b r2 = (m1.P.b) r2
                goto Lb1
            Lb0:
                r2 = 0
            Lb1:
                if (r2 == 0) goto Lba
                boolean r2 = r2.f64883d
                if (r2 != r4) goto Lba
                r9.n(r1, r10, r6, r11)
            Lba:
                java.lang.Object r9 = r0.d(r10)
                o1.E r9 = (p291o1.E) r9
                if (r9 == 0) goto Le1
                o1.J r9 = r9.f66496j0
                o1.T r9 = r9.f66543p
                java.util.List r9 = r9.c0()
                int r10 = r9.size()
            Lce:
                if (r6 >= r10) goto Le0
                r11 = r9
                B0.c$a r11 = (B0.c.a) r11
                java.lang.Object r11 = r11.get(r6)
                o1.T r11 = (p291o1.T) r11
                o1.J r11 = r11.f66637f
                r11.f66530b = r4
                int r6 = r6 + 1
                goto Lce
            Le0:
                return r9
            Le1:
                bi.x r9 = p042bi.x.f36258a
                return r9
        }

        @Override // O1.c
        public final long U(float r1) {
                r0 = this;
                m1.P$c r0 = r0.f64878a
                long r0 = r0.U(r1)
                return r0
        }

        @Override // O1.c
        public final long U1(long r1) {
                r0 = this;
                m1.P$c r0 = r0.f64878a
                long r0 = r0.U1(r1)
                return r0
        }

        @Override // p252m1.InterfaceC5440d0
        public final p252m1.InterfaceC5436b0 e2(int r1, int r2, java.util.Map r3, androidx.compose.ui.platform.a.C0347a.c r4, p308oi.l r5) {
                r0 = this;
                m1.P$c r0 = r0.f64878a
                m1.b0 r0 = r0.e2(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // O1.c
        public final float getDensity() {
                r0 = this;
                m1.P$c r0 = r0.f64878a
                float r0 = r0.f64889b
                return r0
        }

        @Override // p252m1.InterfaceC5474v
        public final O1.n getLayoutDirection() {
                r0 = this;
                m1.P$c r0 = r0.f64878a
                O1.n r0 = r0.f64888a
                return r0
        }

        @Override // p252m1.InterfaceC5474v
        public final boolean k0() {
                r0 = this;
                m1.P$c r0 = r0.f64878a
                boolean r0 = r0.k0()
                return r0
        }

        @Override // O1.c
        public final float q1(int r1) {
                r0 = this;
                m1.P$c r0 = r0.f64878a
                float r0 = r0.q1(r1)
                return r0
        }

        @Override // O1.c
        public final float r1(float r1) {
                r0 = this;
                m1.P$c r0 = r0.f64878a
                float r0 = r0.getDensity()
                float r1 = r1 / r0
                return r1
        }

        @Override // O1.c
        public final int x0(float r1) {
                r0 = this;
                m1.P$c r0 = r0.f64878a
                int r0 = r0.x0(r1)
                return r0
        }

        @Override // O1.c
        public final float y1() {
                r0 = this;
                m1.P$c r0 = r0.f64878a
                float r0 = r0.f64890c
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f64880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> f64881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p506z0.InterfaceC6970f1 f64882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f64883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f64884e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p506z0.F0 f64885f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public p506z0.C0 f64886g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f64887h;

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements p252m1.N0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public O1.n f64888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f64889b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f64890c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p252m1.P f64891d;

        public c(p252m1.P r1) {
                r0 = this;
                r0.<init>()
                r0.f64891d = r1
                O1.n r1 = O1.n.Rtl
                r0.f64888a = r1
                return
        }

        @Override // p252m1.N0
        public final java.util.List<p252m1.Z> S(java.lang.Object r10, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r11) {
                r9 = this;
                m1.P r9 = r9.f64891d
                r9.i()
                o1.E r0 = r9.f64866a
                o1.J r1 = r0.f66496j0
                o1.E$d r1 = r1.f66532d
                o1.E$d r2 = o1.E.d.Measuring
                if (r1 == r2) goto L21
                o1.E$d r3 = o1.E.d.LayingOut
                if (r1 == r3) goto L21
                o1.E$d r3 = o1.E.d.LookaheadMeasuring
                if (r1 == r3) goto L21
                o1.E$d r3 = o1.E.d.LookaheadLayingOut
                if (r1 != r3) goto L1c
                goto L21
            L1c:
                java.lang.String r3 = "subcompose can only be used inside the measure or layout blocks"
                p234l1.a.b(r3)
            L21:
                F.K<java.lang.Object, o1.E> r3 = r9.f64872g
                java.lang.Object r4 = r3.d(r10)
                r5 = 0
                r6 = 1
                if (r4 != 0) goto L69
                F.K<java.lang.Object, o1.E> r4 = r9.f64875k
                java.lang.Object r4 = r4.k(r10)
                o1.E r4 = (p291o1.E) r4
                if (r4 == 0) goto L4e
                F.K<o1.E, m1.P$b> r7 = r9.f64871f
                java.lang.Object r7 = r7.d(r4)
                m1.P$b r7 = (m1.P.b) r7
                int r7 = r9.f64864L
                if (r7 <= 0) goto L42
                goto L47
            L42:
                java.lang.String r7 = "Check failed."
                p234l1.a.b(r7)
            L47:
                int r7 = r9.f64864L
                int r7 = r7 + (-1)
                r9.f64864L = r7
                goto L66
            L4e:
                o1.E r4 = r9.o(r10)
                if (r4 != 0) goto L66
                int r4 = r9.f64869d
                o1.E r7 = new o1.E
                r8 = 2
                r7.<init>(r8)
                r0.f66471T = r6
                r0.M(r4, r7)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                r0.f66471T = r5
                r4 = r7
            L66:
                r3.m(r10, r4)
            L69:
                o1.E r4 = (p291o1.E) r4
                java.util.List r3 = r0.B()
                int r7 = r9.f64869d
                java.lang.Object r3 = p042bi.v.e0(r7, r3)
                if (r3 == r4) goto La5
                java.util.List r0 = r0.B()
                B0.c$a r0 = (B0.c.a) r0
                B0.c<T> r0 = r0.f758a
                int r0 = r0.r(r4)
                int r3 = r9.f64869d
                if (r0 < r3) goto L88
                goto L9e
            L88:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r7 = "Key \""
                r3.<init>(r7)
                r3.append(r10)
                java.lang.String r7 = "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item."
                r3.append(r7)
                java.lang.String r3 = r3.toString()
                p234l1.a.a(r3)
            L9e:
                int r3 = r9.f64869d
                if (r3 == r0) goto La5
                r9.k(r0, r3)
            La5:
                int r0 = r9.f64869d
                int r0 = r0 + r6
                r9.f64869d = r0
                r9.n(r4, r10, r5, r11)
                if (r1 == r2) goto Lb9
                o1.E$d r9 = o1.E.d.LayingOut
                if (r1 != r9) goto Lb4
                goto Lb9
            Lb4:
                java.util.List r9 = r4.y()
                return r9
            Lb9:
                java.util.List r9 = r4.z()
                return r9
        }

        @Override // p252m1.InterfaceC5440d0
        public final p252m1.InterfaceC5436b0 e2(int r10, int r11, java.util.Map r12, androidx.compose.ui.platform.a.C0347a.c r13, p308oi.l r14) {
                r9 = this;
                r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                r1 = r10 & r0
                if (r1 != 0) goto La
                r0 = r0 & r11
                if (r0 != 0) goto La
                goto L28
            La:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Size("
                r0.<init>(r1)
                r0.append(r10)
                java.lang.String r1 = " x "
                r0.append(r1)
                r0.append(r11)
                java.lang.String r1 = ") is out of range. Each dimension must be between 0 and 16777215."
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                p234l1.a.b(r0)
            L28:
                m1.Q r1 = new m1.Q
                m1.P r7 = r9.f64891d
                r6 = r9
                r2 = r10
                r3 = r11
                r4 = r12
                r5 = r13
                r8 = r14
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                return r1
        }

        @Override // O1.c
        public final float getDensity() {
                r0 = this;
                float r0 = r0.f64889b
                return r0
        }

        @Override // p252m1.InterfaceC5474v
        public final O1.n getLayoutDirection() {
                r0 = this;
                O1.n r0 = r0.f64888a
                return r0
        }

        @Override // p252m1.InterfaceC5474v
        public final boolean k0() {
                r1 = this;
                m1.P r1 = r1.f64891d
                o1.E r1 = r1.f64866a
                o1.J r1 = r1.f66496j0
                o1.E$d r1 = r1.f66532d
                o1.E$d r0 = o1.E.d.LookaheadLayingOut
                if (r1 == r0) goto L13
                o1.E$d r0 = o1.E.d.LookaheadMeasuring
                if (r1 != r0) goto L11
                goto L13
            L11:
                r1 = 0
                return r1
            L13:
                r1 = 1
                return r1
        }

        @Override // O1.c
        public final float y1() {
                r0 = this;
                float r0 = r0.f64890c
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements m1.M0.b {
        @Override // m1.M0.b
        public final void dispose() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements m1.M0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final F.C f64892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p252m1.P f64893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f64894c;

        public e(p252m1.P r1, java.lang.Object r2) {
                r0 = this;
                r0.<init>()
                r0.f64893b = r1
                r0.f64894c = r2
                int[] r1 = F.C1106n.f3649a
                F.C r1 = new F.C
                r2 = 0
                r1.<init>(r2)
                r0.f64892a = r1
                return
        }

        @Override // m1.M0.b
        public final long a(int r5) {
                r4 = this;
                m1.P r0 = r4.f64893b
                F.K<java.lang.Object, o1.E> r0 = r0.f64875k
                java.lang.Object r1 = r4.f64894c
                java.lang.Object r0 = r0.d(r1)
                o1.E r0 = (p291o1.E) r0
                if (r0 == 0) goto L79
                boolean r1 = r0.b()
                if (r1 == 0) goto L79
                java.util.List r1 = r0.A()
                B0.c$a r1 = (B0.c.a) r1
                B0.c<T> r1 = r1.f758a
                int r1 = r1.f757c
                if (r5 < 0) goto L22
                if (r5 < r1) goto L40
            L22:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "Index ("
                r2.<init>(r3)
                r2.append(r5)
                java.lang.String r3 = ") is out of bound of [0, "
                r2.append(r3)
                r2.append(r1)
                r1 = 41
                r2.append(r1)
                java.lang.String r1 = r2.toString()
                p234l1.a.d(r1)
            L40:
                F.C r4 = r4.f64892a
                boolean r4 = r4.a(r5)
                if (r4 == 0) goto L79
                java.util.List r4 = r0.A()
                B0.c$a r4 = (B0.c.a) r4
                java.lang.Object r4 = r4.get(r5)
                o1.E r4 = (p291o1.E) r4
                o1.J r4 = r4.f66496j0
                o1.T r4 = r4.f66543p
                int r4 = r4.f65019a
                java.util.List r0 = r0.A()
                B0.c$a r0 = (B0.c.a) r0
                java.lang.Object r5 = r0.get(r5)
                o1.E r5 = (p291o1.E) r5
                o1.J r5 = r5.f66496j0
                o1.T r5 = r5.f66543p
                int r5 = r5.f65020b
                long r0 = (long) r4
                r4 = 32
                long r0 = r0 << r4
                long r4 = (long) r5
                r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r4 = r4 & r2
                long r4 = r4 | r0
                return r4
            L79:
                r4 = 0
                return r4
        }

        @Override // m1.M0.b
        public final int b() {
                r1 = this;
                m1.P r0 = r1.f64893b
                F.K<java.lang.Object, o1.E> r0 = r0.f64875k
                java.lang.Object r1 = r1.f64894c
                java.lang.Object r1 = r0.d(r1)
                o1.E r1 = (p291o1.E) r1
                if (r1 == 0) goto L19
                java.util.List r1 = r1.A()
                B0.c$a r1 = (B0.c.a) r1
                B0.c<T> r1 = r1.f758a
                int r1 = r1.f757c
                return r1
            L19:
                r1 = 0
                return r1
        }

        @Override // m1.M0.b
        public final void c(R4.n r2) {
                r1 = this;
                m1.P r0 = r1.f64893b
                F.K<java.lang.Object, o1.E> r0 = r0.f64875k
                java.lang.Object r1 = r1.f64894c
                java.lang.Object r1 = r0.d(r1)
                o1.E r1 = (p291o1.E) r1
                if (r1 == 0) goto L1b
                o1.b0 r1 = r1.f66494i0
                if (r1 == 0) goto L1b
                O0.i$c r1 = r1.f66680f
                if (r1 == 0) goto L1b
                java.lang.String r0 = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"
                R6.b.k(r1, r0, r2)
            L1b:
                return
        }

        @Override // m1.M0.b
        public final void d(int r6, long r7) {
                r5 = this;
                m1.P r0 = r5.f64893b
                F.K<java.lang.Object, o1.E> r1 = r0.f64875k
                java.lang.Object r2 = r5.f64894c
                java.lang.Object r1 = r1.d(r2)
                o1.E r1 = (p291o1.E) r1
                if (r1 == 0) goto L6f
                boolean r2 = r1.b()
                if (r2 == 0) goto L6f
                java.util.List r2 = r1.A()
                B0.c$a r2 = (B0.c.a) r2
                B0.c<T> r2 = r2.f758a
                int r2 = r2.f757c
                if (r6 < 0) goto L22
                if (r6 < r2) goto L40
            L22:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "Index ("
                r3.<init>(r4)
                r3.append(r6)
                java.lang.String r4 = ") is out of bound of [0, "
                r3.append(r4)
                r3.append(r2)
                r2 = 41
                r3.append(r2)
                java.lang.String r2 = r3.toString()
                p234l1.a.d(r2)
            L40:
                boolean r2 = r1.h()
                if (r2 == 0) goto L4b
                java.lang.String r2 = "Pre-measure called on node that is not placed"
                p234l1.a.a(r2)
            L4b:
                r2 = 1
                o1.E r0 = r0.f64866a
                r0.f66471T = r2
                o1.q0 r2 = p291o1.I.a(r1)
                java.util.List r1 = r1.A()
                B0.c$a r1 = (B0.c.a) r1
                java.lang.Object r1 = r1.get(r6)
                o1.E r1 = (p291o1.E) r1
                androidx.compose.ui.platform.a r2 = (androidx.compose.ui.platform.a) r2
                r2.y(r1, r7)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                r7 = 0
                r0.f66471T = r7
                F.C r5 = r5.f64892a
                r5.b(r6)
            L6f:
                return
        }

        @Override // m1.M0.b
        public final void dispose() {
                r1 = this;
                m1.P r0 = r1.f64893b
                java.lang.Object r1 = r1.f64894c
                p252m1.P.b(r0, r1)
                return
        }
    }

    public P(p291o1.E r2, p252m1.O0 r3) {
            r1 = this;
            r1.<init>()
            r1.f64866a = r2
            r1.f64868c = r3
            F.K r2 = F.W.b()
            r1.f64871f = r2
            F.K r2 = F.W.b()
            r1.f64872g = r2
            m1.P$c r2 = new m1.P$c
            r2.<init>(r1)
            r1.f64873h = r2
            m1.P$a r2 = new m1.P$a
            r2.<init>(r1)
            r1.f64874j = r2
            F.K r2 = F.W.b()
            r1.f64875k = r2
            m1.O0$a r2 = new m1.O0$a
            r3 = 0
            r2.<init>(r3)
            r1.l = r2
            F.K r2 = F.W.b()
            r1.f64876x = r2
            B0.c r2 = new B0.c
            r0 = 16
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2.<init>(r3, r0)
            r1.f64877y = r2
            java.lang.String r2 = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement."
            r1.f64865M = r2
            return
    }

    public static final void b(p252m1.P r6, java.lang.Object r7) {
            r6.i()
            F.K<java.lang.Object, o1.E> r0 = r6.f64875k
            java.lang.Object r0 = r0.k(r7)
            o1.E r0 = (p291o1.E) r0
            r1 = 1
            o1.E r2 = r6.f64866a
            if (r0 == 0) goto L69
            int r3 = r6.f64864L
            if (r3 <= 0) goto L15
            goto L1a
        L15:
            java.lang.String r3 = "No pre-composed items to dispose"
            p234l1.a.b(r3)
        L1a:
            java.util.List r3 = r2.B()
            B0.c$a r3 = (B0.c.a) r3
            B0.c<T> r3 = r3.f758a
            int r3 = r3.r(r0)
            java.util.List r4 = r2.B()
            B0.c$a r4 = (B0.c.a) r4
            B0.c<T> r4 = r4.f758a
            int r4 = r4.f757c
            int r5 = r6.f64864L
            int r4 = r4 - r5
            if (r3 < r4) goto L36
            goto L3b
        L36:
            java.lang.String r4 = "Item is not in pre-composed item range"
            p234l1.a.b(r4)
        L3b:
            int r4 = r6.f64863H
            int r4 = r4 + r1
            r6.f64863H = r4
            int r4 = r6.f64864L
            int r4 = r4 + (-1)
            r6.f64864L = r4
            F.K<o1.E, m1.P$b> r4 = r6.f64871f
            java.lang.Object r0 = r4.d(r0)
            m1.P$b r0 = (m1.P.b) r0
            if (r0 == 0) goto L53
            d(r0)
        L53:
            java.util.List r0 = r2.B()
            B0.c$a r0 = (B0.c.a) r0
            B0.c<T> r0 = r0.f758a
            int r0 = r0.f757c
            int r4 = r6.f64864L
            int r0 = r0 - r4
            int r4 = r6.f64863H
            int r0 = r0 - r4
            r6.k(r3, r0)
            r6.h(r0)
        L69:
            B0.c<java.lang.Object> r6 = r6.f64877y
            boolean r6 = r6.q(r7)
            if (r6 == 0) goto L75
            r6 = 6
            p291o1.E.g0(r2, r1, r6)
        L75:
            return
    }

    public static void d(m1.P.b r2) {
            z0.F0 r0 = r2.f64885f
            if (r0 == 0) goto L13
            r0.cancel()
            r0 = 0
            r2.f64885f = r0
            z0.f1 r1 = r2.f64882c
            if (r1 == 0) goto L11
            r1.dispose()
        L11:
            r2.f64882c = r0
        L13:
            return
    }

    @Override // p506z0.InterfaceC6980j
    public final void a() {
            r18 = this;
            r0 = r18
            r1 = 1
            o1.E r2 = r0.f64866a
            r2.f66471T = r1
            F.K<o1.E, m1.P$b> r3 = r0.f64871f
            java.lang.Object[] r4 = r3.f3549c
            long[] r5 = r3.f3547a
            int r6 = r5.length
            int r6 = r6 + (-2)
            r7 = 0
            if (r6 < 0) goto L50
            r8 = r7
        L14:
            r9 = r5[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L4c
            int r11 = r8 - r6
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r7
        L2e:
            if (r13 >= r11) goto L4a
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L47
            int r14 = r8 << 3
            int r14 = r14 + r13
            r14 = r4[r14]
            m1.P$b r14 = (m1.P.b) r14
            z0.f1 r14 = r14.f64882c
            if (r14 == 0) goto L47
            r14.dispose()
        L47:
            long r9 = r9 >> r12
            int r13 = r13 + r1
            goto L2e
        L4a:
            if (r11 != r12) goto L50
        L4c:
            if (r8 == r6) goto L50
            int r8 = r8 + r1
            goto L14
        L50:
            r2.a0()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r2.f66471T = r7
            r3.g()
            F.K<java.lang.Object, o1.E> r1 = r0.f64872g
            r1.g()
            r0.f64864L = r7
            r0.f64863H = r7
            F.K<java.lang.Object, o1.E> r1 = r0.f64875k
            r1.g()
            r0.i()
            return
    }

    public final void c(m1.P.b r7, boolean r8) {
            r6 = this;
            z0.F0 r0 = r7.f64885f
            if (r0 == 0) goto L43
            M0.g r1 = M0.g.a.a()
            r2 = 0
            if (r1 == 0) goto L10
            oi.l r3 = r1.e()
            goto L11
        L10:
            r3 = r2
        L11:
            M0.g r4 = M0.g.a.b(r1)
            o1.E r6 = r6.f64866a     // Catch: java.lang.Throwable -> L3c
            r5 = 1
            r6.f66471T = r5     // Catch: java.lang.Throwable -> L3c
            if (r8 == 0) goto L2e
        L1c:
            boolean r8 = r0.a()     // Catch: java.lang.Throwable -> L2c
            if (r8 != 0) goto L2e
            A.e r8 = new A.e     // Catch: java.lang.Throwable -> L2c
            r5 = 7
            r8.<init>(r5)     // Catch: java.lang.Throwable -> L2c
            r0.b(r8)     // Catch: java.lang.Throwable -> L2c
            goto L1c
        L2c:
            r6 = move-exception
            goto L3e
        L2e:
            r0.apply()     // Catch: java.lang.Throwable -> L2c
            r7.f64885f = r2     // Catch: java.lang.Throwable -> L3c
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3c
            r7 = 0
            r6.f66471T = r7     // Catch: java.lang.Throwable -> L3c
            M0.g.a.d(r1, r4, r3)
            return
        L3c:
            r6 = move-exception
            goto L3f
        L3e:
            throw r6     // Catch: java.lang.Throwable -> L3c
        L3f:
            M0.g.a.d(r1, r4, r3)
            throw r6
        L43:
            return
    }

    @Override // p506z0.InterfaceC6980j
    public final void e() {
            r1 = this;
            r0 = 1
            r1.j(r0)
            return
    }

    public final m1.M0.b f(java.lang.Object r2) {
            r1 = this;
            o1.E r0 = r1.f64866a
            boolean r0 = r0.b()
            if (r0 != 0) goto Le
            m1.P$d r1 = new m1.P$d
            r1.<init>()
            return r1
        Le:
            m1.P$e r0 = new m1.P$e
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p506z0.InterfaceC6980j
    public final void g() {
            r1 = this;
            r0 = 0
            r1.j(r0)
            return
    }

    public final void h(int r14) {
            r13 = this;
            r0 = 1
            r1 = 0
            r13.f64863H = r1
            o1.E r2 = r13.f64866a
            java.util.List r2 = r2.B()
            r3 = r2
            B0.c$a r3 = (B0.c.a) r3
            B0.c<T> r4 = r3.f758a
            int r4 = r4.f757c
            int r5 = r13.f64864L
            int r4 = r4 - r5
            int r4 = r4 - r0
            if (r14 > r4) goto Lce
            m1.O0$a r5 = r13.l
            r5.clear()
            if (r14 > r4) goto L3d
            r5 = r14
        L1f:
            java.lang.Object r6 = r3.get(r5)
            o1.E r6 = (p291o1.E) r6
            F.K<o1.E, m1.P$b> r7 = r13.f64871f
            java.lang.Object r6 = r7.d(r6)
            kotlin.jvm.internal.l.d(r6)
            m1.P$b r6 = (m1.P.b) r6
            java.lang.Object r6 = r6.f64880a
            m1.O0$a r7 = r13.l
            F.I<java.lang.Object> r7 = r7.f64862a
            r7.b(r6)
            if (r5 == r4) goto L3d
            int r5 = r5 + r0
            goto L1f
        L3d:
            m1.O0 r3 = r13.f64868c
            m1.O0$a r5 = r13.l
            r3.a(r5)
            M0.g r3 = M0.g.a.a()
            if (r3 == 0) goto L4f
            oi.l r5 = r3.e()
            goto L50
        L4f:
            r5 = 0
        L50:
            M0.g r6 = M0.g.a.b(r3)
            r7 = r1
        L55:
            if (r4 < r14) goto Lc4
            r8 = r2
            B0.c$a r8 = (B0.c.a) r8     // Catch: java.lang.Throwable -> La1
            java.lang.Object r8 = r8.get(r4)     // Catch: java.lang.Throwable -> La1
            o1.E r8 = (p291o1.E) r8     // Catch: java.lang.Throwable -> La1
            F.K<o1.E, m1.P$b> r9 = r13.f64871f     // Catch: java.lang.Throwable -> La1
            java.lang.Object r9 = r9.d(r8)     // Catch: java.lang.Throwable -> La1
            kotlin.jvm.internal.l.d(r9)     // Catch: java.lang.Throwable -> La1
            m1.P$b r9 = (m1.P.b) r9     // Catch: java.lang.Throwable -> La1
            java.lang.Object r10 = r9.f64880a     // Catch: java.lang.Throwable -> La1
            m1.O0$a r11 = r13.l     // Catch: java.lang.Throwable -> La1
            F.I<java.lang.Object> r11 = r11.f64862a     // Catch: java.lang.Throwable -> La1
            boolean r11 = r11.a(r10)     // Catch: java.lang.Throwable -> La1
            if (r11 == 0) goto La3
            int r11 = r13.f64863H     // Catch: java.lang.Throwable -> La1
            int r11 = r11 + r0
            r13.f64863H = r11     // Catch: java.lang.Throwable -> La1
            z0.C0 r11 = r9.f64886g     // Catch: java.lang.Throwable -> La1
            java.lang.Object r11 = r11.getValue()     // Catch: java.lang.Throwable -> La1
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> La1
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> La1
            if (r11 == 0) goto Lbc
            o1.J r8 = r8.f66496j0     // Catch: java.lang.Throwable -> La1
            o1.T r11 = r8.f66543p     // Catch: java.lang.Throwable -> La1
            o1.E$f r12 = o1.E.f.NotUsed     // Catch: java.lang.Throwable -> La1
            r11.f66652x = r12     // Catch: java.lang.Throwable -> La1
            o1.O r8 = r8.f66544q     // Catch: java.lang.Throwable -> La1
            if (r8 == 0) goto L98
            r8.f66597k = r12     // Catch: java.lang.Throwable -> La1
        L98:
            r13.m(r9, r1)     // Catch: java.lang.Throwable -> La1
            boolean r8 = r9.f64887h     // Catch: java.lang.Throwable -> La1
            if (r8 == 0) goto Lbc
            r7 = r0
            goto Lbc
        La1:
            r13 = move-exception
            goto Lca
        La3:
            o1.E r11 = r13.f64866a     // Catch: java.lang.Throwable -> La1
            r11.f66471T = r0     // Catch: java.lang.Throwable -> La1
            F.K<o1.E, m1.P$b> r12 = r13.f64871f     // Catch: java.lang.Throwable -> La1
            r12.k(r8)     // Catch: java.lang.Throwable -> La1
            z0.f1 r8 = r9.f64882c     // Catch: java.lang.Throwable -> La1
            if (r8 == 0) goto Lb3
            r8.dispose()     // Catch: java.lang.Throwable -> La1
        Lb3:
            o1.E r8 = r13.f64866a     // Catch: java.lang.Throwable -> La1
            r8.b0(r4, r0)     // Catch: java.lang.Throwable -> La1
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> La1
            r11.f66471T = r1     // Catch: java.lang.Throwable -> La1
        Lbc:
            F.K<java.lang.Object, o1.E> r8 = r13.f64872g     // Catch: java.lang.Throwable -> La1
            r8.k(r10)     // Catch: java.lang.Throwable -> La1
            int r4 = r4 + (-1)
            goto L55
        Lc4:
            kotlin.Unit r14 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> La1
            M0.g.a.d(r3, r6, r5)
            goto Lcf
        Lca:
            M0.g.a.d(r3, r6, r5)
            throw r13
        Lce:
            r7 = r1
        Lcf:
            if (r7 == 0) goto Lee
            java.lang.Object r14 = M0.n.f11908c
            monitor-enter(r14)
            M0.a r2 = M0.n.f11915j     // Catch: java.lang.Throwable -> Le3
            F.L<M0.w> r2 = r2.f11869h     // Catch: java.lang.Throwable -> Le3
            if (r2 == 0) goto Le1
            boolean r2 = r2.c()     // Catch: java.lang.Throwable -> Le3
            if (r2 != r0) goto Le1
            goto Le5
        Le1:
            r0 = r1
            goto Le5
        Le3:
            r13 = move-exception
            goto Lec
        Le5:
            monitor-exit(r14)
            if (r0 == 0) goto Lee
            M0.n.a()
            goto Lee
        Lec:
            monitor-exit(r14)
            throw r13
        Lee:
            r13.i()
            return
    }

    public final void i() {
            r4 = this;
            o1.E r0 = r4.f64866a
            java.util.List r0 = r0.B()
            B0.c$a r0 = (B0.c.a) r0
            B0.c<T> r0 = r0.f758a
            int r0 = r0.f757c
            F.K<o1.E, m1.P$b> r1 = r4.f64871f
            int r2 = r1.f3551e
            if (r2 != r0) goto L13
            goto L33
        L13:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Inconsistency between the count of nodes tracked by the state ("
            r2.<init>(r3)
            int r1 = r1.f3551e
            r2.append(r1)
            java.lang.String r1 = ") and the children count on the SubcomposeLayout ("
            r2.append(r1)
            r2.append(r0)
            java.lang.String r1 = "). Are you trying to use the state of the disposed SubcomposeLayout?"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            p234l1.a.a(r1)
        L33:
            int r1 = r4.f64863H
            int r1 = r0 - r1
            int r2 = r4.f64864L
            int r1 = r1 - r2
            if (r1 < 0) goto L3d
            goto L5b
        L3d:
            java.lang.String r1 = "Incorrect state. Total children "
            java.lang.String r2 = ". Reusable children "
            java.lang.StringBuilder r0 = J3.C1334e.c(r0, r1, r2)
            int r1 = r4.f64863H
            r0.append(r1)
            java.lang.String r1 = ". Precomposed children "
            r0.append(r1)
            int r1 = r4.f64864L
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            p234l1.a.a(r0)
        L5b:
            F.K<java.lang.Object, o1.E> r0 = r4.f64875k
            int r1 = r0.f3551e
            int r2 = r4.f64864L
            if (r1 != r2) goto L64
            return
        L64:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Incorrect state. Precomposed children "
            r1.<init>(r2)
            int r4 = r4.f64864L
            r1.append(r4)
            java.lang.String r4 = ". Map size "
            r1.append(r4)
            int r4 = r0.f3551e
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            p234l1.a.a(r4)
            return
    }

    public final void j(boolean r11) {
            r10 = this;
            r0 = 0
            r10.f64864L = r0
            F.K<java.lang.Object, o1.E> r1 = r10.f64875k
            r1.g()
            o1.E r1 = r10.f64866a
            java.util.List r1 = r1.B()
            r2 = r1
            B0.c$a r2 = (B0.c.a) r2
            B0.c<T> r2 = r2.f758a
            int r2 = r2.f757c
            int r3 = r10.f64863H
            if (r3 == r2) goto L78
            r10.f64863H = r2
            M0.g r3 = M0.g.a.a()
            if (r3 == 0) goto L26
            oi.l r4 = r3.e()
            goto L27
        L26:
            r4 = 0
        L27:
            M0.g r5 = M0.g.a.b(r3)
        L2b:
            if (r0 >= r2) goto L69
            r6 = r1
            B0.c$a r6 = (B0.c.a) r6     // Catch: java.lang.Throwable -> L64
            java.lang.Object r6 = r6.get(r0)     // Catch: java.lang.Throwable -> L64
            o1.E r6 = (p291o1.E) r6     // Catch: java.lang.Throwable -> L64
            F.K<o1.E, m1.P$b> r7 = r10.f64871f     // Catch: java.lang.Throwable -> L64
            java.lang.Object r7 = r7.d(r6)     // Catch: java.lang.Throwable -> L64
            m1.P$b r7 = (m1.P.b) r7     // Catch: java.lang.Throwable -> L64
            if (r7 == 0) goto L66
            z0.C0 r8 = r7.f64886g     // Catch: java.lang.Throwable -> L64
            java.lang.Object r8 = r8.getValue()     // Catch: java.lang.Throwable -> L64
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L64
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L64
            if (r8 == 0) goto L66
            o1.J r6 = r6.f66496j0     // Catch: java.lang.Throwable -> L64
            o1.T r8 = r6.f66543p     // Catch: java.lang.Throwable -> L64
            o1.E$f r9 = o1.E.f.NotUsed     // Catch: java.lang.Throwable -> L64
            r8.f66652x = r9     // Catch: java.lang.Throwable -> L64
            o1.O r6 = r6.f66544q     // Catch: java.lang.Throwable -> L64
            if (r6 == 0) goto L5c
            r6.f66597k = r9     // Catch: java.lang.Throwable -> L64
        L5c:
            r10.m(r7, r11)     // Catch: java.lang.Throwable -> L64
            m1.K0$a r6 = p252m1.K0.f64843a     // Catch: java.lang.Throwable -> L64
            r7.f64880a = r6     // Catch: java.lang.Throwable -> L64
            goto L66
        L64:
            r10 = move-exception
            goto L74
        L66:
            int r0 = r0 + 1
            goto L2b
        L69:
            kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L64
            M0.g.a.d(r3, r5, r4)
            F.K<java.lang.Object, o1.E> r11 = r10.f64872g
            r11.g()
            goto L78
        L74:
            M0.g.a.d(r3, r5, r4)
            throw r10
        L78:
            r10.i()
            return
    }

    public final void k(int r2, int r3) {
            r1 = this;
            o1.E r1 = r1.f64866a
            r0 = 1
            r1.f66471T = r0
            r1.U(r2, r3, r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r2 = 0
            r1.f66471T = r2
            return
    }

    public final void l(java.lang.Object r7, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r8, boolean r9) {
            r6 = this;
            o1.E r0 = r6.f64866a
            boolean r1 = r0.b()
            if (r1 != 0) goto L9
            goto L6f
        L9:
            r6.i()
            F.K<java.lang.Object, o1.E> r1 = r6.f64872g
            boolean r1 = r1.b(r7)
            if (r1 != 0) goto L6f
            F.K<java.lang.Object, m1.M0$b> r1 = r6.f64876x
            r1.k(r7)
            F.K<java.lang.Object, o1.E> r1 = r6.f64875k
            java.lang.Object r2 = r1.d(r7)
            if (r2 != 0) goto L6a
            o1.E r2 = r6.o(r7)
            r3 = 1
            if (r2 == 0) goto L47
            java.util.List r4 = r0.B()
            B0.c$a r4 = (B0.c.a) r4
            B0.c<T> r4 = r4.f758a
            int r4 = r4.r(r2)
            java.util.List r0 = r0.B()
            B0.c$a r0 = (B0.c.a) r0
            B0.c<T> r0 = r0.f758a
            int r0 = r0.f757c
            r6.k(r4, r0)
            int r0 = r6.f64864L
            int r0 = r0 + r3
            r6.f64864L = r0
            goto L67
        L47:
            java.util.List r2 = r0.B()
            B0.c$a r2 = (B0.c.a) r2
            B0.c<T> r2 = r2.f758a
            int r2 = r2.f757c
            o1.E r4 = new o1.E
            r5 = 2
            r4.<init>(r5)
            r0.f66471T = r3
            r0.M(r2, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r2 = 0
            r0.f66471T = r2
            int r0 = r6.f64864L
            int r0 = r0 + r3
            r6.f64864L = r0
            r2 = r4
        L67:
            r1.m(r7, r2)
        L6a:
            o1.E r2 = (p291o1.E) r2
            r6.n(r2, r7, r9, r8)
        L6f:
            return
    }

    public final void m(m1.P.b r3, boolean r4) {
            r2 = this;
            if (r4 != 0) goto Le
            boolean r0 = r3.f64887h
            if (r0 == 0) goto Le
            z0.C0 r0 = r3.f64886g
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            goto L16
        Le:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r3.f64886g = r0
        L16:
            z0.F0 r0 = r3.f64885f
            if (r0 == 0) goto L1e
            d(r3)
            return
        L1e:
            if (r4 == 0) goto L28
            z0.f1 r2 = r3.f64882c
            if (r2 == 0) goto L48
            r2.w()
            return
        L28:
            o1.E r2 = r2.f64866a
            o1.q0 r2 = p291o1.I.a(r2)
            o1.o0 r2 = r2.getOutOfFrameExecutor()
            if (r2 == 0) goto L3d
            m1.T r4 = new m1.T
            r4.<init>(r3)
            r2.d(r4)
            return
        L3d:
            boolean r2 = r3.f64887h
            if (r2 != 0) goto L48
            z0.f1 r2 = r3.f64882c
            if (r2 == 0) goto L48
            r2.w()
        L48:
            return
    }

    public final void n(p291o1.E r8, java.lang.Object r9, boolean r10, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r11) {
            r7 = this;
            o1.E r0 = r7.f64866a
            F.K<o1.E, m1.P$b> r1 = r7.f64871f
            java.lang.Object r2 = r1.d(r8)
            r3 = 0
            if (r2 != 0) goto L23
            m1.P$b r2 = new m1.P$b
            H0.h r4 = p252m1.C5451j.f64976a
            r2.<init>()
            r2.f64880a = r9
            r2.f64881b = r4
            r2.f64882c = r3
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            z0.C0 r9 = C4.f.h(r9)
            r2.f64886g = r9
            r1.m(r8, r2)
        L23:
            m1.P$b r2 = (m1.P.b) r2
            oi.p<? super z0.n, ? super java.lang.Integer, kotlin.Unit> r9 = r2.f64881b
            r1 = 0
            r4 = 1
            if (r9 == r11) goto L2d
            r9 = r4
            goto L2e
        L2d:
            r9 = r1
        L2e:
            z0.F0 r5 = r2.f64885f
            if (r5 == 0) goto L3e
            if (r9 == 0) goto L38
            d(r2)
            goto L3e
        L38:
            if (r10 == 0) goto L3b
            goto L51
        L3b:
            r7.c(r2, r4)
        L3e:
            z0.f1 r5 = r2.f64882c
            if (r5 == 0) goto L47
            boolean r5 = r5.x()
            goto L48
        L47:
            r5 = r4
        L48:
            if (r9 != 0) goto L52
            if (r5 != 0) goto L52
            boolean r9 = r2.f64883d
            if (r9 == 0) goto L51
            goto L52
        L51:
            return
        L52:
            r2.f64881b = r11
            z0.F0 r9 = r2.f64885f
            if (r9 != 0) goto L59
            goto L5e
        L59:
            java.lang.String r9 = "new subcompose call while paused composition is still active"
            p234l1.a.a(r9)
        L5e:
            M0.g r9 = M0.g.a.a()
            if (r9 == 0) goto L68
            oi.l r3 = r9.e()
        L68:
            M0.g r11 = M0.g.a.b(r9)
            r0.f66471T = r4     // Catch: java.lang.Throwable -> L7d
            z0.f1 r5 = r2.f64882c     // Catch: java.lang.Throwable -> L7d
            z0.x r7 = r7.f64867b     // Catch: java.lang.Throwable -> L7d
            if (r7 == 0) goto Lef
            if (r5 == 0) goto L80
            boolean r6 = r5.e()     // Catch: java.lang.Throwable -> L7d
            if (r6 == 0) goto L9d
            goto L80
        L7d:
            r7 = move-exception
            goto Lfa
        L80:
            if (r10 == 0) goto L90
            android.view.ViewGroup$LayoutParams r5 = androidx.compose.ui.platform.j.f30174a     // Catch: java.lang.Throwable -> L7d
            o1.M0 r5 = new o1.M0     // Catch: java.lang.Throwable -> L7d
            r5.<init>(r8)     // Catch: java.lang.Throwable -> L7d
            z0.A r8 = new z0.A     // Catch: java.lang.Throwable -> L7d
            r8.<init>(r7, r5)     // Catch: java.lang.Throwable -> L7d
        L8e:
            r5 = r8
            goto L9d
        L90:
            android.view.ViewGroup$LayoutParams r5 = androidx.compose.ui.platform.j.f30174a     // Catch: java.lang.Throwable -> L7d
            o1.M0 r5 = new o1.M0     // Catch: java.lang.Throwable -> L7d
            r5.<init>(r8)     // Catch: java.lang.Throwable -> L7d
            z0.A r8 = new z0.A     // Catch: java.lang.Throwable -> L7d
            r8.<init>(r7, r5)     // Catch: java.lang.Throwable -> L7d
            goto L8e
        L9d:
            r2.f64882c = r5     // Catch: java.lang.Throwable -> L7d
            oi.p<? super z0.n, ? super java.lang.Integer, kotlin.Unit> r7 = r2.f64881b     // Catch: java.lang.Throwable -> L7d
            o1.q0 r8 = p291o1.I.a(r0)     // Catch: java.lang.Throwable -> L7d
            o1.o0 r8 = r8.getOutOfFrameExecutor()     // Catch: java.lang.Throwable -> L7d
            if (r8 == 0) goto Lae
            r2.f64887h = r1     // Catch: java.lang.Throwable -> L7d
            goto Lbd
        Lae:
            r2.f64887h = r4     // Catch: java.lang.Throwable -> L7d
            m1.W r8 = new m1.W     // Catch: java.lang.Throwable -> L7d
            r8.<init>(r2, r7)     // Catch: java.lang.Throwable -> L7d
            H0.h r7 = new H0.h     // Catch: java.lang.Throwable -> L7d
            r6 = 1524156494(0x5ad8c84e, float:3.0509416E16)
            r7.<init>(r6, r8, r4)     // Catch: java.lang.Throwable -> L7d
        Lbd:
            if (r10 == 0) goto Ld8
            r8 = r5
            z0.D0 r8 = (p506z0.D0) r8     // Catch: java.lang.Throwable -> L7d
            boolean r8 = r2.f64884e     // Catch: java.lang.Throwable -> L7d
            if (r8 == 0) goto Lcf
            z0.D0 r5 = (p506z0.D0) r5     // Catch: java.lang.Throwable -> L7d
            z0.G0 r7 = r5.k(r7)     // Catch: java.lang.Throwable -> L7d
            r2.f64885f = r7     // Catch: java.lang.Throwable -> L7d
            goto Le3
        Lcf:
            z0.D0 r5 = (p506z0.D0) r5     // Catch: java.lang.Throwable -> L7d
            z0.G0 r7 = r5.p(r7)     // Catch: java.lang.Throwable -> L7d
            r2.f64885f = r7     // Catch: java.lang.Throwable -> L7d
            goto Le3
        Ld8:
            boolean r8 = r2.f64884e     // Catch: java.lang.Throwable -> L7d
            if (r8 == 0) goto Le0
            r5.b(r7)     // Catch: java.lang.Throwable -> L7d
            goto Le3
        Le0:
            r5.c(r7)     // Catch: java.lang.Throwable -> L7d
        Le3:
            r2.f64884e = r1     // Catch: java.lang.Throwable -> L7d
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L7d
            r0.f66471T = r1     // Catch: java.lang.Throwable -> L7d
            M0.g.a.d(r9, r11, r3)
            r2.f64883d = r1
            return
        Lef:
            java.lang.String r7 = "parent composition reference not set"
            p234l1.a.c(r7)     // Catch: java.lang.Throwable -> L7d
            ai.h r7 = new ai.h     // Catch: java.lang.Throwable -> L7d
            r7.<init>()     // Catch: java.lang.Throwable -> L7d
            throw r7     // Catch: java.lang.Throwable -> L7d
        Lfa:
            M0.g.a.d(r9, r11, r3)
            throw r7
    }

    public final p291o1.E o(java.lang.Object r11) {
            r10 = this;
            int r0 = r10.f64863H
            if (r0 != 0) goto L6
            goto L6b
        L6:
            o1.E r0 = r10.f64866a
            java.util.List r0 = r0.B()
            B0.c$a r0 = (B0.c.a) r0
            B0.c<T> r1 = r0.f758a
            int r1 = r1.f757c
            int r2 = r10.f64864L
            int r1 = r1 - r2
            int r2 = r10.f64863H
            int r2 = r1 - r2
            r3 = 1
            int r1 = r1 - r3
            r4 = r1
        L1c:
            F.K<o1.E, m1.P$b> r5 = r10.f64871f
            r6 = -1
            if (r4 < r2) goto L3d
            java.lang.Object r7 = r0.get(r4)
            o1.E r7 = (p291o1.E) r7
            java.lang.Object r7 = r5.d(r7)
            kotlin.jvm.internal.l.d(r7)
            m1.P$b r7 = (m1.P.b) r7
            java.lang.Object r7 = r7.f64880a
            boolean r7 = kotlin.jvm.internal.l.c(r7, r11)
            if (r7 == 0) goto L3a
            r7 = r4
            goto L3e
        L3a:
            int r4 = r4 + (-1)
            goto L1c
        L3d:
            r7 = r6
        L3e:
            if (r7 != r6) goto L69
        L40:
            if (r1 < r2) goto L68
            java.lang.Object r4 = r0.get(r1)
            o1.E r4 = (p291o1.E) r4
            java.lang.Object r4 = r5.d(r4)
            kotlin.jvm.internal.l.d(r4)
            m1.P$b r4 = (m1.P.b) r4
            java.lang.Object r8 = r4.f64880a
            m1.K0$a r9 = p252m1.K0.f64843a
            if (r8 == r9) goto L63
            m1.O0 r9 = r10.f64868c
            boolean r8 = r9.b(r11, r8)
            if (r8 == 0) goto L60
            goto L63
        L60:
            int r1 = r1 + (-1)
            goto L40
        L63:
            r4.f64880a = r11
            r4 = r1
            r7 = r4
            goto L69
        L68:
            r4 = r1
        L69:
            if (r7 != r6) goto L6d
        L6b:
            r10 = 0
            return r10
        L6d:
            if (r4 == r2) goto L72
            r10.k(r4, r2)
        L72:
            int r11 = r10.f64863H
            int r11 = r11 + r6
            r10.f64863H = r11
            java.lang.Object r10 = r0.get(r2)
            o1.E r10 = (p291o1.E) r10
            java.lang.Object r11 = r5.d(r10)
            kotlin.jvm.internal.l.d(r11)
            m1.P$b r11 = (m1.P.b) r11
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            z0.C0 r0 = C4.f.h(r0)
            r11.f64886g = r0
            r11.f64884e = r3
            r11.f64883d = r3
            return r10
    }
}
