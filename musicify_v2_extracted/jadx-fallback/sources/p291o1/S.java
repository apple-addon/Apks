package p291o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p291o1.E f66608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p291o1.C5579o f66609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f66610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f66611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V.P f66612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B0.c<o1.q0.a> f66613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f66614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final B0.c<o1.S.a> f66615h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public O1.a f66616i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p291o1.E f66617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f66618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f66619c;

        public a(p291o1.E r1, boolean r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f66617a = r1
                r0.f66618b = r2
                r0.f66619c = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66620a = null;

        static {
                o1.E$d[] r0 = o1.E.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                o1.E$d r1 = o1.E.d.LookaheadMeasuring     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                o1.E$d r1 = o1.E.d.Measuring     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                o1.E$d r1 = o1.E.d.LookaheadLayingOut     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                o1.E$d r1 = o1.E.d.LayingOut     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                o1.E$d r1 = o1.E.d.Idle     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                o1.S.b.f66620a = r0
                return
        }
    }

    public S(p291o1.E r6) {
            r5 = this;
            r5.<init>()
            r5.f66608a = r6
            o1.o r6 = new o1.o
            r6.<init>()
            r5.f66609b = r6
            V.P r6 = new V.P
            r6.<init>()
            B0.c r0 = new B0.c
            r1 = 16
            o1.E[] r1 = new p291o1.E[r1]
            r2 = 0
            r0.<init>(r2, r1)
            r6.f23050a = r0
            r5.f66612e = r6
            B0.c r6 = new B0.c
            r0 = 16
            o1.q0$a[] r1 = new o1.q0.a[r0]
            r2 = 0
            r6.<init>(r2, r1)
            r5.f66613f = r6
            r3 = 1
            r5.f66614g = r3
            B0.c r6 = new B0.c
            o1.S$a[] r0 = new o1.S.a[r0]
            r6.<init>(r2, r0)
            r5.f66615h = r6
            return
    }

    public static boolean b(p291o1.E r5, O1.a r6) {
            o1.E r0 = r5.f66495j
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            o1.J r2 = r5.f66496j0
            if (r6 == 0) goto L1a
            if (r0 == 0) goto L18
            o1.O r0 = r2.f66544q
            kotlin.jvm.internal.l.d(r0)
            long r2 = r6.f14391a
            boolean r6 = r0.A0(r2)
            goto L2f
        L18:
            r6 = r1
            goto L2f
        L1a:
            o1.O r6 = r2.f66544q
            if (r6 == 0) goto L21
            O1.a r2 = r6.f66577H
            goto L22
        L21:
            r2 = 0
        L22:
            if (r2 == 0) goto L18
            if (r0 == 0) goto L18
            kotlin.jvm.internal.l.d(r6)
            long r2 = r2.f14391a
            boolean r6 = r6.A0(r2)
        L2f:
            o1.E r0 = r5.H()
            if (r6 == 0) goto L57
            if (r0 == 0) goto L57
            o1.E r2 = r0.f66495j
            r3 = 3
            if (r2 != 0) goto L40
            p291o1.E.g0(r0, r1, r3)
            return r6
        L40:
            o1.E$f r2 = r5.F()
            o1.E$f r4 = o1.E.f.InMeasureBlock
            if (r2 != r4) goto L4c
            p291o1.E.e0(r0, r1, r3)
            return r6
        L4c:
            o1.E$f r5 = r5.F()
            o1.E$f r2 = o1.E.f.InLayoutBlock
            if (r5 != r2) goto L57
            r0.d0(r1)
        L57:
            return r6
    }

    public static boolean c(p291o1.E r4, O1.a r5) {
            if (r5 == 0) goto L7
            boolean r5 = r4.Y(r5)
            goto Lb
        L7:
            boolean r5 = p291o1.E.Z(r4)
        Lb:
            o1.E r0 = r4.H()
            if (r5 == 0) goto L2c
            if (r0 == 0) goto L2c
            o1.E$f r1 = r4.E()
            o1.E$f r2 = o1.E.f.InMeasureBlock
            r3 = 0
            if (r1 != r2) goto L21
            r4 = 3
            p291o1.E.g0(r0, r3, r4)
            return r5
        L21:
            o1.E$f r4 = r4.E()
            o1.E$f r1 = o1.E.f.InLayoutBlock
            if (r4 != r1) goto L2c
            r0.f0(r3)
        L2c:
            return r5
    }

    public static boolean h(p291o1.E r3) {
            o1.J r0 = r3.f66496j0
            boolean r0 = r0.f66533e
            if (r0 == 0) goto L20
            o1.E$f r0 = r3.F()
            o1.E$f r1 = o1.E.f.NotUsed
            r2 = 1
            if (r0 != r1) goto L1f
            o1.J r3 = r3.f66496j0
            o1.O r3 = r3.f66544q
            if (r3 == 0) goto L20
            o1.K r3 = r3.f66582U
            if (r3 == 0) goto L20
            boolean r3 = r3.f()
            if (r3 != r2) goto L20
        L1f:
            return r2
        L20:
            r3 = 0
            return r3
    }

    public static boolean i(p291o1.E r2) {
            boolean r0 = r2.D()
            if (r0 == 0) goto L39
        L6:
            o1.E$f r0 = r2.E()
            o1.E$f r1 = o1.E.f.NotUsed
            if (r0 != r1) goto L2a
            o1.J r0 = r2.f66496j0
            o1.T r0 = r0.f66543p
            o1.G r0 = r0.f66632a0
            boolean r0 = r0.f()
            if (r0 != 0) goto L2a
            o1.E r0 = r2.H()
            if (r0 == 0) goto L25
            o1.J r0 = r0.f66496j0
            o1.E$d r0 = r0.f66532d
            goto L26
        L25:
            r0 = 0
        L26:
            o1.E$d r1 = o1.E.d.Measuring
            if (r0 != r1) goto L39
        L2a:
            o1.E r2 = r2.H()
            if (r2 != 0) goto L31
            goto L39
        L31:
            boolean r0 = r2.h()
            if (r0 == 0) goto L6
            r2 = 1
            return r2
        L39:
            r2 = 0
            return r2
    }

    public final void a(boolean r7) {
            r6 = this;
            r0 = 1
            V.P r1 = r6.f66612e
            if (r7 == 0) goto L1a
            r1.getClass()
            o1.E r6 = r6.f66608a
            int r7 = r6.f66506s0
            if (r7 <= 0) goto L1a
            java.lang.Object r7 = r1.f23050a
            B0.c r7 = (B0.c) r7
            r7.o()
            r7.e(r6)
            r6.f66505r0 = r0
        L1a:
            java.lang.Object r6 = r1.f23050a
            B0.c r6 = (B0.c) r6
            int r7 = r6.f757c
            if (r7 == 0) goto L65
            o1.n0 r2 = p291o1.C5578n0.f66787a
            T[] r3 = r6.f755a
            r4 = 0
            p242la.C5335f0.I(r3, r2, r4, r7)
            int r7 = r6.f757c
            java.io.Serializable r2 = r1.f23051b
            o1.E[] r2 = (p291o1.E[]) r2
            if (r2 == 0) goto L35
            int r3 = r2.length
            if (r3 >= r7) goto L3d
        L35:
            r2 = 16
            int r2 = java.lang.Math.max(r2, r7)
            o1.E[] r2 = new p291o1.E[r2]
        L3d:
            r3 = 0
            r1.f23051b = r3
        L40:
            if (r4 >= r7) goto L4b
            T[] r5 = r6.f755a
            r5 = r5[r4]
            r2[r4] = r5
            int r4 = r4 + 1
            goto L40
        L4b:
            r6.o()
            int r7 = r7 - r0
        L4f:
            r6 = -1
            if (r6 >= r7) goto L63
            r6 = r2[r7]
            kotlin.jvm.internal.l.d(r6)
            boolean r0 = r6.f66505r0
            if (r0 == 0) goto L5e
            V.P.a(r6)
        L5e:
            r2[r7] = r3
            int r7 = r7 + (-1)
            goto L4f
        L63:
            r1.f23051b = r2
        L65:
            return
    }

    public final void d() {
            r7 = this;
            B0.c<o1.S$a> r7 = r7.f66615h
            int r0 = r7.f757c
            if (r0 == 0) goto L2d
            T[] r1 = r7.f755a
            r2 = 0
        L9:
            if (r2 >= r0) goto L2a
            r3 = r1[r2]
            o1.S$a r3 = (o1.S.a) r3
            o1.E r4 = r3.f66617a
            boolean r4 = r4.b()
            if (r4 == 0) goto L27
            boolean r4 = r3.f66618b
            r5 = 2
            boolean r6 = r3.f66619c
            o1.E r3 = r3.f66617a
            if (r4 != 0) goto L24
            p291o1.E.g0(r3, r6, r5)
            goto L27
        L24:
            p291o1.E.e0(r3, r6, r5)
        L27:
            int r2 = r2 + 1
            goto L9
        L2a:
            r7.o()
        L2d:
            return
    }

    public final void e(p291o1.E r6) {
            r5 = this;
            B0.c r6 = r6.K()
            T[] r0 = r6.f755a
            int r6 = r6.f757c
            r1 = 0
        L9:
            if (r1 >= r6) goto L30
            r2 = r0[r1]
            o1.E r2 = (p291o1.E) r2
            java.lang.Boolean r3 = r2.S()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L2d
            boolean r3 = r2.f66507t0
            if (r3 != 0) goto L2d
            o1.o r3 = r5.f66609b
            boolean r3 = r3.b(r2)
            if (r3 == 0) goto L2a
            r2.T()
        L2a:
            r5.e(r2)
        L2d:
            int r1 = r1 + 1
            goto L9
        L30:
            return
    }

    public final void f(p291o1.E r2, boolean r3) {
            r1 = this;
            boolean r0 = r1.f66610c
            if (r0 != 0) goto L9
            java.lang.String r0 = "forceMeasureTheSubtree should be executed during the measureAndLayout pass"
            p234l1.a.b(r0)
        L9:
            if (r3 == 0) goto L10
            o1.J r0 = r2.f66496j0
            boolean r0 = r0.f66533e
            goto L14
        L10:
            boolean r0 = r2.D()
        L14:
            if (r0 == 0) goto L1b
            java.lang.String r0 = "node not yet measured"
            p234l1.a.a(r0)
        L1b:
            r1.g(r2, r3)
            return
    }

    public final void g(p291o1.E r9, boolean r10) {
            r8 = this;
            B0.c r0 = r9.K()
            T[] r1 = r0.f755a
            int r0 = r0.f757c
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r0) goto L7e
            r4 = r1[r3]
            o1.E r4 = (p291o1.E) r4
            r5 = 1
            if (r10 != 0) goto L28
            o1.E$f r6 = r4.E()
            o1.E$f r7 = o1.E.f.InMeasureBlock
            if (r6 == r7) goto L42
            o1.J r6 = r4.f66496j0
            o1.T r6 = r6.f66543p
            o1.G r6 = r6.f66632a0
            boolean r6 = r6.f()
            if (r6 == 0) goto L28
            goto L42
        L28:
            if (r10 == 0) goto L7b
            o1.E$f r6 = r4.F()
            o1.E$f r7 = o1.E.f.InMeasureBlock
            if (r6 == r7) goto L42
            o1.J r6 = r4.f66496j0
            o1.O r6 = r6.f66544q
            if (r6 == 0) goto L7b
            o1.K r6 = r6.f66582U
            if (r6 == 0) goto L7b
            boolean r6 = r6.f()
            if (r6 != r5) goto L7b
        L42:
            boolean r6 = com.google.android.gms.internal.measurement.C4625j2.e(r4)
            o1.J r7 = r4.f66496j0
            if (r6 == 0) goto L5f
            if (r10 != 0) goto L5f
            boolean r6 = r7.f66533e
            if (r6 == 0) goto L5c
            o1.o r6 = r8.f66609b
            boolean r6 = r6.b(r4)
            if (r6 == 0) goto L5c
            r8.m(r4, r5, r2)
            goto L5f
        L5c:
            r8.f(r4, r5)
        L5f:
            if (r10 == 0) goto L64
            boolean r5 = r7.f66533e
            goto L68
        L64:
            boolean r5 = r4.D()
        L68:
            if (r5 == 0) goto L6d
            r8.m(r4, r10, r2)
        L6d:
            if (r10 == 0) goto L72
            boolean r5 = r7.f66533e
            goto L76
        L72:
            boolean r5 = r4.D()
        L76:
            if (r5 != 0) goto L7b
            r8.g(r4, r10)
        L7b:
            int r3 = r3 + 1
            goto La
        L7e:
            if (r10 == 0) goto L85
            o1.J r0 = r9.f66496j0
            boolean r0 = r0.f66533e
            goto L89
        L85:
            boolean r0 = r9.D()
        L89:
            if (r0 == 0) goto L8e
            r8.m(r9, r10, r2)
        L8e:
            return
    }

    public final boolean j(p308oi.a<kotlin.Unit> r10) {
            r9 = this;
            o1.o r0 = r9.f66609b
            o1.E r1 = r9.f66608a
            boolean r2 = r1.b()
            if (r2 != 0) goto Lf
            java.lang.String r2 = "performMeasureAndLayout called with unattached root"
            p234l1.a.a(r2)
        Lf:
            boolean r2 = r1.h()
            if (r2 != 0) goto L1a
            java.lang.String r2 = "performMeasureAndLayout called with unplaced root"
            p234l1.a.a(r2)
        L1a:
            boolean r2 = r9.f66610c
            if (r2 == 0) goto L23
            java.lang.String r2 = "performMeasureAndLayout called during measure layout"
            p234l1.a.a(r2)
        L23:
            O1.a r2 = r9.f66616i
            r3 = 0
            if (r2 == 0) goto Lcd
            r2 = 1
            r9.f66610c = r2
            r9.f66611d = r2
            boolean r4 = r0.c()     // Catch: java.lang.Throwable -> La6
            sa.d r5 = r0.f66788a
            if (r4 == 0) goto Lc0
            r4 = r3
        L36:
            sa.d r6 = r0.f66790c
            sa.d r7 = r0.f66789b
            java.lang.Object r8 = r5.f75504b     // Catch: java.lang.Throwable -> La6
            o1.H0 r8 = (p291o1.H0) r8     // Catch: java.lang.Throwable -> La6
            boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> La6
            if (r8 != 0) goto L5a
            java.lang.Object r6 = r5.f75504b     // Catch: java.lang.Throwable -> La6
            o1.H0 r6 = (p291o1.H0) r6     // Catch: java.lang.Throwable -> La6
            java.lang.Object r6 = r6.first()     // Catch: java.lang.Throwable -> La6
            o1.E r6 = (p291o1.E) r6     // Catch: java.lang.Throwable -> La6
            r5.c(r6)     // Catch: java.lang.Throwable -> La6
            o1.E r7 = r6.f66495j     // Catch: java.lang.Throwable -> La6
            if (r7 == 0) goto L57
            r7 = r2
            goto L58
        L57:
            r7 = r3
        L58:
            r8 = r3
            goto L94
        L5a:
            java.lang.Object r8 = r7.f75504b     // Catch: java.lang.Throwable -> La6
            o1.H0 r8 = (p291o1.H0) r8     // Catch: java.lang.Throwable -> La6
            boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> La6
            if (r8 != 0) goto L7a
            java.lang.Object r6 = r7.f75504b     // Catch: java.lang.Throwable -> La6
            o1.H0 r6 = (p291o1.H0) r6     // Catch: java.lang.Throwable -> La6
            java.lang.Object r6 = r6.first()     // Catch: java.lang.Throwable -> La6
            o1.E r6 = (p291o1.E) r6     // Catch: java.lang.Throwable -> La6
            r7.c(r6)     // Catch: java.lang.Throwable -> La6
            o1.E r7 = r6.f66495j     // Catch: java.lang.Throwable -> La6
            if (r7 == 0) goto L77
            r7 = r2
            goto L78
        L77:
            r7 = r3
        L78:
            r8 = r2
            goto L94
        L7a:
            java.lang.Object r7 = r6.f75504b     // Catch: java.lang.Throwable -> La6
            o1.H0 r7 = (p291o1.H0) r7     // Catch: java.lang.Throwable -> La6
            boolean r7 = r7.isEmpty()     // Catch: java.lang.Throwable -> La6
            if (r7 != 0) goto Lba
            java.lang.Object r7 = r6.f75504b     // Catch: java.lang.Throwable -> La6
            o1.H0 r7 = (p291o1.H0) r7     // Catch: java.lang.Throwable -> La6
            java.lang.Object r7 = r7.first()     // Catch: java.lang.Throwable -> La6
            o1.E r7 = (p291o1.E) r7     // Catch: java.lang.Throwable -> La6
            r6.c(r7)     // Catch: java.lang.Throwable -> La6
            r8 = r2
            r6 = r7
            r7 = r3
        L94:
            boolean r7 = r9.m(r6, r7, r8)     // Catch: java.lang.Throwable -> La6
            if (r8 != 0) goto Lb3
            o1.J r8 = r6.f66496j0     // Catch: java.lang.Throwable -> La6
            boolean r8 = r8.f66534f     // Catch: java.lang.Throwable -> La6
            if (r8 == 0) goto La8
            o1.y r8 = p291o1.EnumC5589y.LookaheadPlacement     // Catch: java.lang.Throwable -> La6
            r0.a(r6, r8)     // Catch: java.lang.Throwable -> La6
            goto La8
        La6:
            r10 = move-exception
            goto Lc6
        La8:
            boolean r8 = r6.C()     // Catch: java.lang.Throwable -> La6
            if (r8 == 0) goto Lb3
            o1.y r8 = p291o1.EnumC5589y.Placement     // Catch: java.lang.Throwable -> La6
            r0.a(r6, r8)     // Catch: java.lang.Throwable -> La6
        Lb3:
            if (r6 != r1) goto L36
            if (r7 == 0) goto L36
            r4 = r2
            goto L36
        Lba:
            if (r10 == 0) goto Lc1
            r10.invoke()     // Catch: java.lang.Throwable -> La6
            goto Lc1
        Lc0:
            r4 = r3
        Lc1:
            r9.f66610c = r3
            r9.f66611d = r3
            goto Lce
        Lc6:
            throw r10     // Catch: java.lang.Throwable -> Lc7
        Lc7:
            r10 = move-exception
            r9.f66610c = r3
            r9.f66611d = r3
            throw r10
        Lcd:
            r4 = r3
        Lce:
            B0.c<o1.q0$a> r9 = r9.f66613f
            T[] r10 = r9.f755a
            int r0 = r9.f757c
        Ld4:
            if (r3 >= r0) goto Le0
            r1 = r10[r3]
            o1.q0$a r1 = (o1.q0.a) r1
            r1.i()
            int r3 = r3 + 1
            goto Ld4
        Le0:
            r9.o()
            return r4
    }

    public final void k(p291o1.E r5, long r6) {
            r4 = this;
            boolean r0 = r5.f66507t0
            if (r0 == 0) goto L5
            return
        L5:
            o1.E r0 = r4.f66608a
            boolean r1 = r5.equals(r0)
            if (r1 == 0) goto L12
            java.lang.String r1 = "measureAndLayout called on root"
            p234l1.a.a(r1)
        L12:
            boolean r1 = r0.b()
            if (r1 != 0) goto L1d
            java.lang.String r1 = "performMeasureAndLayout called with unattached root"
            p234l1.a.a(r1)
        L1d:
            boolean r0 = r0.h()
            if (r0 != 0) goto L28
            java.lang.String r0 = "performMeasureAndLayout called with unplaced root"
            p234l1.a.a(r0)
        L28:
            boolean r0 = r4.f66610c
            if (r0 == 0) goto L31
            java.lang.String r0 = "performMeasureAndLayout called during measure layout"
            p234l1.a.a(r0)
        L31:
            O1.a r0 = r4.f66616i
            r1 = 0
            if (r0 == 0) goto Laa
            r0 = 1
            r4.f66610c = r0
            r4.f66611d = r1
            o1.o r2 = r4.f66609b     // Catch: java.lang.Throwable -> L6d
            sa.d r3 = r2.f66788a     // Catch: java.lang.Throwable -> L6d
            r3.c(r5)     // Catch: java.lang.Throwable -> L6d
            sa.d r3 = r2.f66789b     // Catch: java.lang.Throwable -> L6d
            r3.c(r5)     // Catch: java.lang.Throwable -> L6d
            sa.d r2 = r2.f66790c     // Catch: java.lang.Throwable -> L6d
            r2.c(r5)     // Catch: java.lang.Throwable -> L6d
            O1.a r2 = new O1.a     // Catch: java.lang.Throwable -> L6d
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L6d
            boolean r2 = b(r5, r2)     // Catch: java.lang.Throwable -> L6d
            if (r2 != 0) goto L5d
            o1.J r2 = r5.f66496j0     // Catch: java.lang.Throwable -> L6d
            boolean r2 = r2.f66534f     // Catch: java.lang.Throwable -> L6d
            if (r2 == 0) goto L6f
        L5d:
            java.lang.Boolean r2 = r5.S()     // Catch: java.lang.Throwable -> L6d
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L6d
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)     // Catch: java.lang.Throwable -> L6d
            if (r2 == 0) goto L6f
            r5.T()     // Catch: java.lang.Throwable -> L6d
            goto L6f
        L6d:
            r5 = move-exception
            goto La3
        L6f:
            r4.e(r5)     // Catch: java.lang.Throwable -> L6d
            O1.a r2 = new O1.a     // Catch: java.lang.Throwable -> L6d
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L6d
            c(r5, r2)     // Catch: java.lang.Throwable -> L6d
            boolean r6 = r5.C()     // Catch: java.lang.Throwable -> L6d
            if (r6 == 0) goto L9b
            boolean r6 = r5.h()     // Catch: java.lang.Throwable -> L6d
            if (r6 == 0) goto L9b
            r5.c0()     // Catch: java.lang.Throwable -> L6d
            V.P r6 = r4.f66612e     // Catch: java.lang.Throwable -> L6d
            r6.getClass()     // Catch: java.lang.Throwable -> L6d
            int r7 = r5.f66506s0     // Catch: java.lang.Throwable -> L6d
            if (r7 <= 0) goto L9b
            java.lang.Object r6 = r6.f23050a     // Catch: java.lang.Throwable -> L6d
            B0.c r6 = (B0.c) r6     // Catch: java.lang.Throwable -> L6d
            r6.e(r5)     // Catch: java.lang.Throwable -> L6d
            r5.f66505r0 = r0     // Catch: java.lang.Throwable -> L6d
        L9b:
            r4.d()     // Catch: java.lang.Throwable -> L6d
            r4.f66610c = r1
            r4.f66611d = r1
            goto Laa
        La3:
            throw r5     // Catch: java.lang.Throwable -> La4
        La4:
            r5 = move-exception
            r4.f66610c = r1
            r4.f66611d = r1
            throw r5
        Laa:
            B0.c<o1.q0$a> r4 = r4.f66613f
            T[] r5 = r4.f755a
            int r6 = r4.f757c
        Lb0:
            if (r1 >= r6) goto Lbc
            r7 = r5[r1]
            o1.q0$a r7 = (o1.q0.a) r7
            r7.i()
            int r1 = r1 + 1
            goto Lb0
        Lbc:
            r4.o()
            return
    }

    public final void l() {
            r5 = this;
            o1.o r0 = r5.f66609b
            boolean r1 = r0.c()
            if (r1 == 0) goto L67
            o1.E r1 = r5.f66608a
            boolean r2 = r1.b()
            if (r2 != 0) goto L15
            java.lang.String r2 = "performMeasureAndLayout called with unattached root"
            p234l1.a.a(r2)
        L15:
            boolean r2 = r1.h()
            if (r2 != 0) goto L20
            java.lang.String r2 = "performMeasureAndLayout called with unplaced root"
            p234l1.a.a(r2)
        L20:
            boolean r2 = r5.f66610c
            if (r2 == 0) goto L29
            java.lang.String r2 = "performMeasureAndLayout called during measure layout"
            p234l1.a.a(r2)
        L29:
            O1.a r2 = r5.f66616i
            if (r2 == 0) goto L67
            r2 = 1
            r5.f66610c = r2
            r3 = 0
            r5.f66611d = r3
            sa.d r4 = r0.f66790c     // Catch: java.lang.Throwable -> L53
            java.lang.Object r4 = r4.f75504b     // Catch: java.lang.Throwable -> L53
            o1.H0 r4 = (p291o1.H0) r4     // Catch: java.lang.Throwable -> L53
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L53
            if (r4 != 0) goto L58
            sa.d r0 = r0.f66788a     // Catch: java.lang.Throwable -> L53
            java.lang.Object r0 = r0.f75504b     // Catch: java.lang.Throwable -> L53
            o1.H0 r0 = (p291o1.H0) r0     // Catch: java.lang.Throwable -> L53
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L53
            if (r0 != 0) goto L58
            o1.E r0 = r1.f66495j     // Catch: java.lang.Throwable -> L53
            if (r0 == 0) goto L55
            r5.o(r1, r2)     // Catch: java.lang.Throwable -> L53
            goto L58
        L53:
            r0 = move-exception
            goto L60
        L55:
            r5.n(r1)     // Catch: java.lang.Throwable -> L53
        L58:
            r5.o(r1, r3)     // Catch: java.lang.Throwable -> L53
            r5.f66610c = r3
            r5.f66611d = r3
            return
        L60:
            throw r0     // Catch: java.lang.Throwable -> L61
        L61:
            r0 = move-exception
            r5.f66610c = r3
            r5.f66611d = r3
            throw r0
        L67:
            return
    }

    public final boolean m(p291o1.E r6, boolean r7, boolean r8) {
            r5 = this;
            boolean r0 = r6.f66507t0
            r1 = 0
            if (r0 == 0) goto L6
            goto L46
        L6:
            boolean r0 = r6.h()
            r2 = 1
            o1.J r3 = r6.f66496j0
            if (r0 != 0) goto L47
            o1.T r0 = r3.f66543p
            boolean r0 = r0.f66628W
            if (r0 != 0) goto L47
            boolean r0 = i(r6)
            if (r0 != 0) goto L47
            java.lang.Boolean r0 = r6.S()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r4)
            if (r0 != 0) goto L47
            boolean r0 = h(r6)
            if (r0 != 0) goto L47
            o1.T r0 = r3.f66543p
            o1.G r0 = r0.f66632a0
            boolean r0 = r0.f()
            if (r0 != 0) goto L47
            o1.O r0 = r3.f66544q
            if (r0 == 0) goto L46
            o1.K r0 = r0.f66582U
            if (r0 == 0) goto L46
            boolean r0 = r0.f()
            if (r0 != r2) goto L46
            goto L47
        L46:
            return r1
        L47:
            o1.E r0 = r5.f66608a
            if (r6 != r0) goto L51
            O1.a r4 = r5.f66616i
            kotlin.jvm.internal.l.d(r4)
            goto L52
        L51:
            r4 = 0
        L52:
            if (r7 == 0) goto L74
            boolean r7 = r3.f66533e
            if (r7 == 0) goto L5c
            boolean r1 = b(r6, r4)
        L5c:
            if (r8 == 0) goto Ldb
            if (r1 != 0) goto L64
            boolean r7 = r3.f66534f
            if (r7 == 0) goto Ldb
        L64:
            java.lang.Boolean r7 = r6.S()
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto Ldb
            r6.T()
            goto Ldb
        L74:
            boolean r7 = r6.D()
            if (r7 == 0) goto L7f
            boolean r7 = c(r6, r4)
            goto L80
        L7f:
            r7 = r1
        L80:
            if (r8 == 0) goto Lda
            boolean r8 = r6.C()
            if (r8 == 0) goto Lda
            if (r6 == r0) goto L9c
            o1.E r8 = r6.H()
            if (r8 == 0) goto Lda
            boolean r8 = r8.h()
            if (r8 != r2) goto Lda
            o1.T r8 = r3.f66543p
            boolean r8 = r8.f66628W
            if (r8 == 0) goto Lda
        L9c:
            if (r6 != r0) goto Lc5
            o1.E$f r8 = r6.f66489f0
            o1.E$f r0 = o1.E.f.NotUsed
            if (r8 != r0) goto La7
            r6.p()
        La7:
            o1.E r8 = r6.H()
            if (r8 == 0) goto Lb7
            o1.b0 r8 = r8.f66494i0
            o1.v r8 = r8.f66677c
            if (r8 == 0) goto Lb7
            m1.X r8 = r8.f66554x
            if (r8 != 0) goto Lbf
        Lb7:
            o1.q0 r8 = p291o1.I.a(r6)
            m1.y0$a r8 = r8.getPlacementScope()
        Lbf:
            o1.T r0 = r3.f66543p
            m1.y0.a.k(r8, r0, r1, r1)
            goto Lc8
        Lc5:
            r6.c0()
        Lc8:
            V.P r8 = r5.f66612e
            r8.getClass()
            int r0 = r6.f66506s0
            if (r0 <= 0) goto Lda
            java.lang.Object r8 = r8.f23050a
            B0.c r8 = (B0.c) r8
            r8.e(r6)
            r6.f66505r0 = r2
        Lda:
            r1 = r7
        Ldb:
            r5.d()
            return r1
    }

    public final void n(p291o1.E r6) {
            r5 = this;
            B0.c r6 = r6.K()
            T[] r0 = r6.f755a
            int r6 = r6.f757c
            r1 = 0
        L9:
            if (r1 >= r6) goto L34
            r2 = r0[r1]
            o1.E r2 = (p291o1.E) r2
            o1.E$f r3 = r2.E()
            o1.E$f r4 = o1.E.f.InMeasureBlock
            if (r3 == r4) goto L23
            o1.J r3 = r2.f66496j0
            o1.T r3 = r3.f66543p
            o1.G r3 = r3.f66632a0
            boolean r3 = r3.f()
            if (r3 == 0) goto L31
        L23:
            boolean r3 = com.google.android.gms.internal.measurement.C4625j2.e(r2)
            if (r3 == 0) goto L2e
            r3 = 1
            r5.o(r2, r3)
            goto L31
        L2e:
            r5.n(r2)
        L31:
            int r1 = r1 + 1
            goto L9
        L34:
            return
    }

    public final void o(p291o1.E r2, boolean r3) {
            r1 = this;
            boolean r0 = r2.f66507t0
            if (r0 == 0) goto L5
            return
        L5:
            o1.E r0 = r1.f66608a
            if (r2 != r0) goto Lf
            O1.a r1 = r1.f66616i
            kotlin.jvm.internal.l.d(r1)
            goto L10
        Lf:
            r1 = 0
        L10:
            if (r3 == 0) goto L16
            b(r2, r1)
            return
        L16:
            c(r2, r1)
            return
    }

    public final boolean p(p291o1.E r5, boolean r6) {
            r4 = this;
            o1.J r0 = r5.f66496j0
            o1.E$d r0 = r0.f66532d
            int[] r1 = o1.S.b.f66620a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L65
            r3 = 2
            if (r0 == r3) goto L65
            r3 = 3
            if (r0 == r3) goto L5b
            r3 = 4
            if (r0 == r3) goto L5b
            r3 = 5
            if (r0 != r3) goto L55
            boolean r0 = r5.D()
            if (r0 == 0) goto L25
            if (r6 != 0) goto L25
            goto L65
        L25:
            o1.J r6 = r5.f66496j0
            o1.T r6 = r6.f66543p
            r6.f66629X = r1
            boolean r6 = r5.f66507t0
            if (r6 == 0) goto L30
            goto L65
        L30:
            boolean r6 = r5.h()
            if (r6 != 0) goto L3c
            boolean r6 = i(r5)
            if (r6 == 0) goto L65
        L3c:
            o1.E r6 = r5.H()
            if (r6 == 0) goto L49
            boolean r6 = r6.D()
            if (r6 != r1) goto L49
            goto L50
        L49:
            o1.o r6 = r4.f66609b
            o1.y r0 = p291o1.EnumC5589y.Measurement
            r6.a(r5, r0)
        L50:
            boolean r4 = r4.f66611d
            if (r4 != 0) goto L65
            return r1
        L55:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L5b:
            o1.S$a r0 = new o1.S$a
            r0.<init>(r5, r2, r6)
            B0.c<o1.S$a> r4 = r4.f66615h
            r4.e(r0)
        L65:
            return r2
    }

    public final void q(long r3) {
            r2 = this;
            O1.a r0 = r2.f66616i
            if (r0 != 0) goto L6
            r0 = 0
            goto Lc
        L6:
            long r0 = r0.f14391a
            boolean r0 = O1.a.b(r0, r3)
        Lc:
            if (r0 != 0) goto L39
            boolean r0 = r2.f66610c
            if (r0 == 0) goto L17
            java.lang.String r0 = "updateRootConstraints called while measuring"
            p234l1.a.a(r0)
        L17:
            O1.a r0 = new O1.a
            r0.<init>(r3)
            r2.f66616i = r0
            o1.E r3 = r2.f66608a
            o1.E r4 = r3.f66495j
            r0 = 1
            o1.J r1 = r3.f66496j0
            if (r4 == 0) goto L29
            r1.f66533e = r0
        L29:
            o1.T r1 = r1.f66543p
            r1.f66629X = r0
            if (r4 == 0) goto L32
            o1.y r4 = p291o1.EnumC5589y.LookaheadMeasurement
            goto L34
        L32:
            o1.y r4 = p291o1.EnumC5589y.Measurement
        L34:
            o1.o r2 = r2.f66609b
            r2.a(r3, r4)
        L39:
            return
    }
}
