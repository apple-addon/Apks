package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U0 extends p506z0.AbstractC7007x {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Qj.y0 f85927A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> f85928B = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f85929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C6965e f85930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C7006w0 f85931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f85932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Nj.InterfaceC1721r0 f85933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.Throwable f85934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f85935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.Object f85936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public F.L<java.lang.Object> f85937i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final B0.c<p506z0.L> f85938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.ArrayList f85939k;
    public final java.util.ArrayList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final F.K<java.lang.Object, java.lang.Object> f85940m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p024b0.C2991b1 f85941n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final F.K<p506z0.C6993p0, p506z0.C6991o0> f85942o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final F.K<java.lang.Object, java.lang.Object> f85943p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public java.util.ArrayList f85944q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public java.util.LinkedHashSet f85945r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Nj.C1709l f85946s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public z0.U0.b f85947t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f85948u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Qj.y0 f85949v;
    public final H0.p<F.L<p506z0.S0>> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Nj.C1725t0 f85950x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p108ei.e f85951y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final z0.U0.c f85952z;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Throwable f85953a;

        public b(java.lang.Throwable r1) {
                r0 = this;
                r0.<init>()
                r0.f85953a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<z0.U0.d> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ z0.U0.d[] $VALUES = null;
        public static final z0.U0.d Idle = null;
        public static final z0.U0.d Inactive = null;
        public static final z0.U0.d InactivePendingWork = null;
        public static final z0.U0.d PendingWork = null;
        public static final z0.U0.d ShutDown = null;
        public static final z0.U0.d ShuttingDown = null;

        static {
                z0.U0$d r0 = new z0.U0$d
                java.lang.String r1 = "ShutDown"
                r2 = 0
                r0.<init>(r1, r2)
                z0.U0.d.ShutDown = r0
                z0.U0$d r1 = new z0.U0$d
                java.lang.String r2 = "ShuttingDown"
                r3 = 1
                r1.<init>(r2, r3)
                z0.U0.d.ShuttingDown = r1
                z0.U0$d r2 = new z0.U0$d
                java.lang.String r3 = "Inactive"
                r4 = 2
                r2.<init>(r3, r4)
                z0.U0.d.Inactive = r2
                z0.U0$d r3 = new z0.U0$d
                java.lang.String r4 = "InactivePendingWork"
                r5 = 3
                r3.<init>(r4, r5)
                z0.U0.d.InactivePendingWork = r3
                z0.U0$d r4 = new z0.U0$d
                java.lang.String r5 = "Idle"
                r6 = 4
                r4.<init>(r5, r6)
                z0.U0.d.Idle = r4
                z0.U0$d r5 = new z0.U0$d
                java.lang.String r6 = "PendingWork"
                r7 = 5
                r5.<init>(r6, r7)
                z0.U0.d.PendingWork = r5
                z0.U0$d[] r0 = new z0.U0.d[]{r0, r1, r2, r3, r4, r5}
                z0.U0.d.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                z0.U0.d.$ENTRIES = r0
                return
        }

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static z0.U0.d valueOf(java.lang.String r1) {
                java.lang.Class<z0.U0$d> r0 = z0.U0.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                z0.U0$d r1 = (z0.U0.d) r1
                return r1
        }

        public static z0.U0.d[] values() {
                z0.U0$d[] r0 = z0.U0.d.$VALUES
                java.lang.Object r0 = r0.clone()
                z0.U0$d[] r0 = (z0.U0.d[]) r0
                return r0
        }
    }

    static {
            F0.b r0 = F0.b.f3694d
            Qj.y0 r0 = Qj.z0.a(r0)
            p506z0.U0.f85927A = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.<init>(r1)
            p506z0.U0.f85928B = r0
            return
    }

    public U0(p108ei.e r5) {
            r4 = this;
            r4.<init>()
            z0.e r0 = new z0.e
            Fj.m r1 = new Fj.m
            r2 = 16
            r1.<init>(r4, r2)
            r0.<init>(r1)
            r4.f85930b = r0
            z0.w0 r1 = new z0.w0
            I.q0 r2 = new I.q0
            r3 = 16
            r2.<init>(r4, r3)
            r1.<init>(r2)
            r4.f85931c = r1
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r4.f85932d = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.f85935g = r1
            F.L r1 = new F.L
            r2 = 0
            r1.<init>(r2)
            r4.f85937i = r1
            B0.c r1 = new B0.c
            r2 = 16
            z0.L[] r2 = new p506z0.L[r2]
            r3 = 0
            r1.<init>(r3, r2)
            r4.f85938j = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.f85939k = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.l = r1
            F.K r1 = B0.b.b()
            r4.f85940m = r1
            b0.b1 r1 = new b0.b1
            r1.<init>()
            r4.f85941n = r1
            F.K r1 = F.W.b()
            r4.f85942o = r1
            F.K r1 = B0.b.b()
            r4.f85943p = r1
            z0.U0$d r1 = z0.U0.d.Inactive
            Qj.y0 r1 = Qj.z0.a(r1)
            r4.f85949v = r1
            H0.p r1 = new H0.p
            r1.<init>()
            r4.w = r1
            Nj.r0$a r1 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r1 = r5.get(r1)
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            Nj.t0 r2 = new Nj.t0
            r2.<init>(r1)
            D0.b r1 = new D0.b
            r3 = 10
            r1.<init>(r4, r3)
            r2.G(r1)
            r4.f85950x = r2
            ei.e r5 = r5.plus(r0)
            ei.e r5 = r5.plus(r2)
            r4.f85951y = r5
            z0.U0$c r5 = new z0.U0$c
            r5.<init>()
            r4.f85952z = r5
            return
    }

    public static final void A(p506z0.U0 r7, p506z0.C6993p0 r8, p506z0.C6993p0 r9) {
            java.util.ArrayList r9 = r9.f86118h
            if (r9 == 0) goto L2e
            int r0 = r9.size()
            r1 = 0
        L9:
            if (r1 >= r0) goto L2e
            java.lang.Object r2 = r9.get(r1)
            z0.p0 r2 = (p506z0.C6993p0) r2
            b0.b1 r3 = r7.f85941n
            z0.n0<java.lang.Object> r4 = r2.f86111a
            z0.u0 r5 = new z0.u0
            r5.<init>(r2, r8)
            java.lang.Object r6 = r3.f34472a
            F.K r6 = (F.K) r6
            B0.b.a(r6, r4, r5)
            java.lang.Object r3 = r3.f34473b
            F.K r3 = (F.K) r3
            B0.b.a(r3, r8, r4)
            A(r7, r8, r2)
            int r1 = r1 + 1
            goto L9
        L2e:
            return
    }

    public static final void J(java.util.ArrayList r3, p506z0.U0 r4, p506z0.L r5) {
            r3.clear()
            java.lang.Object r0 = r4.f85932d
            monitor-enter(r0)
            java.util.ArrayList r4 = r4.l     // Catch: java.lang.Throwable -> L27
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L27
        Lc:
            boolean r1 = r4.hasNext()     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L29
            java.lang.Object r1 = r4.next()     // Catch: java.lang.Throwable -> L27
            z0.p0 r1 = (p506z0.C6993p0) r1     // Catch: java.lang.Throwable -> L27
            z0.L r2 = r1.f86113c     // Catch: java.lang.Throwable -> L27
            boolean r2 = kotlin.jvm.internal.l.c(r2, r5)     // Catch: java.lang.Throwable -> L27
            if (r2 == 0) goto Lc
            r3.add(r1)     // Catch: java.lang.Throwable -> L27
            r4.remove()     // Catch: java.lang.Throwable -> L27
            goto Lc
        L27:
            r3 = move-exception
            goto L2d
        L29:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L27
            monitor-exit(r0)
            return
        L2d:
            monitor-exit(r0)
            throw r3
    }

    public static void y(M0.C1640b r2) {
            M0.i r0 = r2.w()     // Catch: java.lang.Throwable -> L14
            boolean r0 = r0 instanceof M0.i.a     // Catch: java.lang.Throwable -> L14
            if (r0 != 0) goto Lc
            r2.c()
            return
        Lc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
            java.lang.String r1 = "Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition."
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L14
            throw r0     // Catch: java.lang.Throwable -> L14
        L14:
            r0 = move-exception
            r2.c()
            throw r0
    }

    public final Nj.InterfaceC1705j<kotlin.Unit> B() {
            r8 = this;
            Qj.y0 r0 = r8.f85949v
            java.lang.Object r1 = r0.getValue()
            z0.U0$d r1 = (z0.U0.d) r1
            z0.U0$d r2 = z0.U0.d.ShuttingDown
            int r1 = r1.compareTo(r2)
            java.util.ArrayList r2 = r8.l
            java.util.ArrayList r3 = r8.f85939k
            B0.c<z0.L> r4 = r8.f85938j
            r5 = 0
            if (r1 > 0) goto L55
            java.util.List r0 = r8.G()
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r6 = 0
        L23:
            if (r6 >= r1) goto L2e
            java.lang.Object r7 = r0.get(r6)
            z0.L r7 = (p506z0.L) r7
            int r6 = r6 + 1
            goto L23
        L2e:
            java.util.ArrayList r0 = r8.f85935g
            r0.clear()
            bi.x r0 = p042bi.x.f36258a
            r8.f85936h = r0
            F.L r0 = new F.L
            r0.<init>(r5)
            r8.f85937i = r0
            r4.o()
            r3.clear()
            r2.clear()
            r8.f85944q = r5
            Nj.l r0 = r8.f85946s
            if (r0 == 0) goto L50
            r0.q(r5)
        L50:
            r8.f85946s = r5
            r8.f85947t = r5
            return r5
        L55:
            z0.U0$b r1 = r8.f85947t
            if (r1 == 0) goto L5c
            z0.U0$d r1 = z0.U0.d.Inactive
            goto Lb0
        L5c:
            Nj.r0 r1 = r8.f85933e
            if (r1 != 0) goto L7d
            F.L r1 = new F.L
            r1.<init>(r5)
            r8.f85937i = r1
            r4.o()
            boolean r1 = r8.C()
            if (r1 != 0) goto L7a
            boolean r1 = r8.E()
            if (r1 == 0) goto L77
            goto L7a
        L77:
            z0.U0$d r1 = z0.U0.d.Inactive
            goto Lb0
        L7a:
            z0.U0$d r1 = z0.U0.d.InactivePendingWork
            goto Lb0
        L7d:
            int r1 = r4.f757c
            if (r1 == 0) goto L82
            goto Lae
        L82:
            F.L<java.lang.Object> r1 = r8.f85937i
            boolean r1 = r1.c()
            if (r1 != 0) goto Lae
            boolean r1 = r3.isEmpty()
            if (r1 == 0) goto Lae
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto Lae
            boolean r1 = r8.C()
            if (r1 != 0) goto Lae
            boolean r1 = r8.E()
            if (r1 != 0) goto Lae
            F.K<java.lang.Object, java.lang.Object> r1 = r8.f85940m
            boolean r1 = r1.f()
            if (r1 == 0) goto Lab
            goto Lae
        Lab:
            z0.U0$d r1 = z0.U0.d.Idle
            goto Lb0
        Lae:
            z0.U0$d r1 = z0.U0.d.PendingWork
        Lb0:
            r0.setValue(r1)
            z0.U0$d r0 = z0.U0.d.PendingWork
            if (r1 != r0) goto Lbc
            Nj.l r0 = r8.f85946s
            r8.f85946s = r5
            return r0
        Lbc:
            return r5
    }

    public final boolean C() {
            r1 = this;
            boolean r0 = r1.f85948u
            if (r0 != 0) goto L16
            z0.e r1 = r1.f85930b
            H0.c<z0.e$a<?>> r1 = r1.f86010b
            H0.a r1 = r1.f5917c
            int r1 = r1.get()
            r0 = 134217727(0x7ffffff, float:3.8518597E-34)
            r1 = r1 & r0
            if (r1 <= 0) goto L16
            r1 = 1
            return r1
        L16:
            r1 = 0
            return r1
    }

    public final boolean D() {
            r1 = this;
            B0.c<z0.L> r0 = r1.f85938j
            int r0 = r0.f757c
            if (r0 == 0) goto L7
            goto L1e
        L7:
            boolean r0 = r1.C()
            if (r0 != 0) goto L1e
            boolean r0 = r1.E()
            if (r0 != 0) goto L1e
            F.K<java.lang.Object, java.lang.Object> r1 = r1.f85940m
            boolean r1 = r1.f()
            if (r1 == 0) goto L1c
            goto L1e
        L1c:
            r1 = 0
            return r1
        L1e:
            r1 = 1
            return r1
    }

    public final boolean E() {
            r1 = this;
            boolean r0 = r1.f85948u
            if (r0 != 0) goto L16
            z0.w0 r1 = r1.f85931c
            H0.c<z0.w0$a> r1 = r1.f86202b
            H0.a r1 = r1.f5917c
            int r1 = r1.get()
            r0 = 134217727(0x7ffffff, float:3.8518597E-34)
            r1 = r1 & r0
            if (r1 <= 0) goto L16
            r1 = 1
            return r1
        L16:
            r1 = 0
            return r1
    }

    public final boolean F() {
            r2 = this;
            java.lang.Object r0 = r2.f85932d
            monitor-enter(r0)
            F.L<java.lang.Object> r1 = r2.f85937i     // Catch: java.lang.Throwable -> L21
            boolean r1 = r1.c()     // Catch: java.lang.Throwable -> L21
            if (r1 != 0) goto L23
            B0.c<z0.L> r1 = r2.f85938j     // Catch: java.lang.Throwable -> L21
            int r1 = r1.f757c     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L12
            goto L23
        L12:
            boolean r1 = r2.C()     // Catch: java.lang.Throwable -> L21
            if (r1 != 0) goto L23
            boolean r2 = r2.E()     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L1f
            goto L23
        L1f:
            r2 = 0
            goto L24
        L21:
            r2 = move-exception
            goto L26
        L23:
            r2 = 1
        L24:
            monitor-exit(r0)
            return r2
        L26:
            monitor-exit(r0)
            throw r2
    }

    public final java.util.List<p506z0.L> G() {
            r2 = this;
            java.lang.Object r0 = r2.f85936h
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.ArrayList r0 = r2.f85935g
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L10
            bi.x r0 = p042bi.x.f36258a
            goto L16
        L10:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r0 = r1
        L16:
            r2.f85936h = r0
            return r0
    }

    public final void H() {
            r4 = this;
            java.lang.Object r0 = r4.f85932d
            monitor-enter(r0)
            Nj.j r1 = r4.B()     // Catch: java.lang.Throwable -> L2b
            Qj.y0 r2 = r4.f85949v     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L2b
            z0.U0$d r2 = (z0.U0.d) r2     // Catch: java.lang.Throwable -> L2b
            z0.U0$d r3 = z0.U0.d.ShuttingDown     // Catch: java.lang.Throwable -> L2b
            int r2 = r2.compareTo(r3)     // Catch: java.lang.Throwable -> L2b
            if (r2 <= 0) goto L22
            monitor-exit(r0)
            if (r1 == 0) goto L21
            kotlin.Unit r4 = kotlin.Unit.f62964a
            Nj.l r1 = (Nj.C1709l) r1
            r1.resumeWith(r4)
        L21:
            return
        L22:
            java.lang.String r1 = "Recomposer shutdown; frame clock awaiter will never resume"
            java.lang.Throwable r4 = r4.f85934f     // Catch: java.lang.Throwable -> L2b
            java.util.concurrent.CancellationException r4 = L0.a.c(r1, r4)     // Catch: java.lang.Throwable -> L2b
            throw r4     // Catch: java.lang.Throwable -> L2b
        L2b:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }

    public final void I(p506z0.L r6) {
            r5 = this;
            java.lang.Object r0 = r5.f85932d
            monitor-enter(r0)
            java.util.ArrayList r1 = r5.l     // Catch: java.lang.Throwable -> L34
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L34
            r3 = 0
        La:
            if (r3 >= r2) goto L39
            java.lang.Object r4 = r1.get(r3)     // Catch: java.lang.Throwable -> L34
            z0.p0 r4 = (p506z0.C6993p0) r4     // Catch: java.lang.Throwable -> L34
            z0.L r4 = r4.f86113c     // Catch: java.lang.Throwable -> L34
            boolean r4 = kotlin.jvm.internal.l.c(r4, r6)     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L36
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L34
            monitor-exit(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            J(r0, r5, r6)
        L25:
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L33
            r1 = 0
            r5.K(r0, r1)
            J(r0, r5, r6)
            goto L25
        L33:
            return
        L34:
            r5 = move-exception
            goto L3b
        L36:
            int r3 = r3 + 1
            goto La
        L39:
            monitor-exit(r0)
            return
        L3b:
            monitor-exit(r0)
            throw r5
    }

    public final java.util.List<p506z0.L> K(java.util.List<p506z0.C6993p0> r17, F.L<java.lang.Object> r18) {
            r16 = this;
            r0 = r16
            r1 = r17
            java.util.HashMap r2 = new java.util.HashMap
            int r3 = r1.size()
            r2.<init>(r3)
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r5 = 0
        L15:
            if (r5 >= r3) goto L36
            java.lang.Object r6 = r1.get(r5)
            r7 = r6
            z0.p0 r7 = (p506z0.C6993p0) r7
            z0.L r7 = r7.f86113c
            java.lang.Object r8 = r2.get(r7)
            if (r8 != 0) goto L2e
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r2.put(r7, r8)
        L2e:
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            r8.add(r6)
            int r5 = r5 + 1
            goto L15
        L36:
            java.util.Set r1 = r2.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L3e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L1f8
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r5 = r3.getKey()
            z0.L r5 = (p506z0.L) r5
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            boolean r6 = r5.t()
            if (r6 == 0) goto L61
            java.lang.String r6 = "Check failed"
            p506z0.C7003v.a(r6)
        L61:
            b9.a r6 = new b9.a
            r7 = 9
            r6.<init>(r5, r7)
            com.apple.mediaservices.amsuikit.pageview.b r7 = new com.apple.mediaservices.amsuikit.pageview.b
            r8 = 2
            r9 = r18
            r7.<init>(r5, r8, r9)
            M0.g r8 = M0.n.j()
            boolean r10 = r8 instanceof M0.C1640b
            if (r10 == 0) goto L7b
            M0.b r8 = (M0.C1640b) r8
            goto L7c
        L7b:
            r8 = 0
        L7c:
            if (r8 == 0) goto L1f0
            M0.b r6 = r8.C(r6, r7)
            if (r6 == 0) goto L1f0
            M0.g r7 = r6.j()     // Catch: java.lang.Throwable -> L1eb
            java.lang.Object r8 = r0.f85932d     // Catch: java.lang.Throwable -> L19a
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L19a
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb7
            int r12 = r3.size()     // Catch: java.lang.Throwable -> Lb7
            r10.<init>(r12)     // Catch: java.lang.Throwable -> Lb7
            r12 = r3
            java.util.Collection r12 = (java.util.Collection) r12     // Catch: java.lang.Throwable -> Lb7
            int r12 = r12.size()     // Catch: java.lang.Throwable -> Lb7
            r13 = 0
        L9c:
            if (r13 >= r12) goto Lc5
            java.lang.Object r14 = r3.get(r13)     // Catch: java.lang.Throwable -> Lb7
            z0.p0 r14 = (p506z0.C6993p0) r14     // Catch: java.lang.Throwable -> Lb7
            F.K<java.lang.Object, java.lang.Object> r15 = r0.f85940m     // Catch: java.lang.Throwable -> Lb7
            z0.n0<java.lang.Object> r4 = r14.f86111a     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r4 = B0.b.c(r15, r4)     // Catch: java.lang.Throwable -> Lb7
            r15 = r4
            z0.p0 r15 = (p506z0.C6993p0) r15     // Catch: java.lang.Throwable -> Lb7
            if (r15 == 0) goto Lba
            b0.b1 r11 = r0.f85941n     // Catch: java.lang.Throwable -> Lb7
            r11.c(r15)     // Catch: java.lang.Throwable -> Lb7
            goto Lba
        Lb7:
            r0 = move-exception
            goto L1e5
        Lba:
            kotlin.Pair r11 = new kotlin.Pair     // Catch: java.lang.Throwable -> Lb7
            r11.<init>(r14, r4)     // Catch: java.lang.Throwable -> Lb7
            r10.add(r11)     // Catch: java.lang.Throwable -> Lb7
            int r13 = r13 + 1
            goto L9c
        Lc5:
            int r3 = r10.size()     // Catch: java.lang.Throwable -> Lb7
            r4 = 0
        Lca:
            if (r4 >= r3) goto L14a
            java.lang.Object r11 = r10.get(r4)     // Catch: java.lang.Throwable -> Lb7
            kotlin.Pair r11 = (kotlin.Pair) r11     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r12 = r11.getSecond()     // Catch: java.lang.Throwable -> Lb7
            if (r12 != 0) goto L147
            b0.b1 r12 = r0.f85941n     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r11 = r11.getFirst()     // Catch: java.lang.Throwable -> Lb7
            z0.p0 r11 = (p506z0.C6993p0) r11     // Catch: java.lang.Throwable -> Lb7
            z0.n0<java.lang.Object> r11 = r11.f86111a     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r12 = r12.f34472a     // Catch: java.lang.Throwable -> Lb7
            F.K r12 = (F.K) r12     // Catch: java.lang.Throwable -> Lb7
            boolean r11 = r12.a(r11)     // Catch: java.lang.Throwable -> Lb7
            if (r11 == 0) goto L147
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb7
            int r4 = r10.size()     // Catch: java.lang.Throwable -> Lb7
            r3.<init>(r4)     // Catch: java.lang.Throwable -> Lb7
            int r4 = r10.size()     // Catch: java.lang.Throwable -> Lb7
            r11 = 0
        Lfa:
            if (r11 >= r4) goto L145
            java.lang.Object r12 = r10.get(r11)     // Catch: java.lang.Throwable -> Lb7
            kotlin.Pair r12 = (kotlin.Pair) r12     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r13 = r12.getSecond()     // Catch: java.lang.Throwable -> Lb7
            if (r13 != 0) goto L13f
            b0.b1 r13 = r0.f85941n     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r14 = r12.getFirst()     // Catch: java.lang.Throwable -> Lb7
            z0.p0 r14 = (p506z0.C6993p0) r14     // Catch: java.lang.Throwable -> Lb7
            z0.n0<java.lang.Object> r14 = r14.f86111a     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r15 = r13.f34472a     // Catch: java.lang.Throwable -> Lb7
            F.K r15 = (F.K) r15     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r14 = B0.b.c(r15, r14)     // Catch: java.lang.Throwable -> Lb7
            z0.u0 r14 = (p506z0.C7002u0) r14     // Catch: java.lang.Throwable -> Lb7
            boolean r15 = r15.e()     // Catch: java.lang.Throwable -> Lb7
            if (r15 == 0) goto L129
            java.lang.Object r13 = r13.f34473b     // Catch: java.lang.Throwable -> Lb7
            F.K r13 = (F.K) r13     // Catch: java.lang.Throwable -> Lb7
            r13.g()     // Catch: java.lang.Throwable -> Lb7
        L129:
            if (r14 != 0) goto L12c
            goto L13f
        L12c:
            z0.p0 r13 = r14.f86185a     // Catch: java.lang.Throwable -> Lb7
            z0.p0 r14 = r14.f86186b     // Catch: java.lang.Throwable -> Lb7
            F.K<java.lang.Object, java.lang.Object> r15 = r0.f85943p     // Catch: java.lang.Throwable -> Lb7
            B0.b.a(r15, r14, r13)     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r12 = r12.getFirst()     // Catch: java.lang.Throwable -> Lb7
            kotlin.Pair r14 = new kotlin.Pair     // Catch: java.lang.Throwable -> Lb7
            r14.<init>(r12, r13)     // Catch: java.lang.Throwable -> Lb7
            r12 = r14
        L13f:
            r3.add(r12)     // Catch: java.lang.Throwable -> Lb7
            int r11 = r11 + 1
            goto Lfa
        L145:
            r10 = r3
            goto L14a
        L147:
            int r4 = r4 + 1
            goto Lca
        L14a:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L19a
            int r3 = r10.size()     // Catch: java.lang.Throwable -> L19a
            r4 = 0
        L150:
            if (r4 >= r3) goto L1d8
            java.lang.Object r8 = r10.get(r4)     // Catch: java.lang.Throwable -> L19a
            kotlin.Pair r8 = (kotlin.Pair) r8     // Catch: java.lang.Throwable -> L19a
            java.lang.Object r8 = r8.getSecond()     // Catch: java.lang.Throwable -> L19a
            if (r8 != 0) goto L161
            int r4 = r4 + 1
            goto L150
        L161:
            int r3 = r10.size()     // Catch: java.lang.Throwable -> L19a
            r4 = 0
        L166:
            if (r4 >= r3) goto L1d8
            java.lang.Object r8 = r10.get(r4)     // Catch: java.lang.Throwable -> L19a
            kotlin.Pair r8 = (kotlin.Pair) r8     // Catch: java.lang.Throwable -> L19a
            java.lang.Object r8 = r8.getSecond()     // Catch: java.lang.Throwable -> L19a
            if (r8 == 0) goto L177
            int r4 = r4 + 1
            goto L166
        L177:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L19a
            int r4 = r10.size()     // Catch: java.lang.Throwable -> L19a
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L19a
            int r4 = r10.size()     // Catch: java.lang.Throwable -> L19a
            r8 = 0
        L185:
            if (r8 >= r4) goto L1a5
            java.lang.Object r11 = r10.get(r8)     // Catch: java.lang.Throwable -> L19a
            kotlin.Pair r11 = (kotlin.Pair) r11     // Catch: java.lang.Throwable -> L19a
            java.lang.Object r12 = r11.getSecond()     // Catch: java.lang.Throwable -> L19a
            if (r12 != 0) goto L19c
            java.lang.Object r11 = r11.getFirst()     // Catch: java.lang.Throwable -> L19a
            z0.p0 r11 = (p506z0.C6993p0) r11     // Catch: java.lang.Throwable -> L19a
            goto L19d
        L19a:
            r0 = move-exception
            goto L1e7
        L19c:
            r11 = 0
        L19d:
            if (r11 == 0) goto L1a2
            r3.add(r11)     // Catch: java.lang.Throwable -> L19a
        L1a2:
            int r8 = r8 + 1
            goto L185
        L1a5:
            java.lang.Object r4 = r0.f85932d     // Catch: java.lang.Throwable -> L19a
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L19a
            java.util.ArrayList r8 = r0.l     // Catch: java.lang.Throwable -> L1d5
            p042bi.s.D(r3, r8)     // Catch: java.lang.Throwable -> L1d5
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1d5
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19a
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L19a
            int r4 = r10.size()     // Catch: java.lang.Throwable -> L19a
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L19a
            int r4 = r10.size()     // Catch: java.lang.Throwable -> L19a
            r8 = 0
        L1be:
            if (r8 >= r4) goto L1d3
            java.lang.Object r11 = r10.get(r8)     // Catch: java.lang.Throwable -> L19a
            r12 = r11
            kotlin.Pair r12 = (kotlin.Pair) r12     // Catch: java.lang.Throwable -> L19a
            java.lang.Object r12 = r12.getSecond()     // Catch: java.lang.Throwable -> L19a
            if (r12 == 0) goto L1d0
            r3.add(r11)     // Catch: java.lang.Throwable -> L19a
        L1d0:
            int r8 = r8 + 1
            goto L1be
        L1d3:
            r10 = r3
            goto L1d8
        L1d5:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19a
            throw r0     // Catch: java.lang.Throwable -> L19a
        L1d8:
            r5.o(r10)     // Catch: java.lang.Throwable -> L19a
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L19a
            M0.g.q(r7)     // Catch: java.lang.Throwable -> L1eb
            y(r6)
            goto L3e
        L1e5:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L19a
            throw r0     // Catch: java.lang.Throwable -> L19a
        L1e7:
            M0.g.q(r7)     // Catch: java.lang.Throwable -> L1eb
            throw r0     // Catch: java.lang.Throwable -> L1eb
        L1eb:
            r0 = move-exception
            y(r6)
            throw r0
        L1f0:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot create a mutable snapshot of an read-only snapshot"
            r0.<init>(r1)
            throw r0
        L1f8:
            java.util.Set r0 = r2.keySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = p042bi.v.M0(r0)
            return r0
    }

    public final p506z0.L L(p506z0.L r6, F.L<java.lang.Object> r7) {
            r5 = this;
            boolean r0 = r6.t()
            r1 = 0
            if (r0 != 0) goto L70
            boolean r0 = r6.e()
            if (r0 != 0) goto L70
            java.util.LinkedHashSet r5 = r5.f85945r
            r0 = 1
            if (r5 == 0) goto L19
            boolean r5 = r5.contains(r6)
            if (r5 != r0) goto L19
            goto L70
        L19:
            b9.a r5 = new b9.a
            r2 = 9
            r5.<init>(r6, r2)
            com.apple.mediaservices.amsuikit.pageview.b r2 = new com.apple.mediaservices.amsuikit.pageview.b
            r3 = 2
            r2.<init>(r6, r3, r7)
            M0.g r3 = M0.n.j()
            boolean r4 = r3 instanceof M0.C1640b
            if (r4 == 0) goto L31
            M0.b r3 = (M0.C1640b) r3
            goto L32
        L31:
            r3 = r1
        L32:
            if (r3 == 0) goto L68
            M0.b r5 = r3.C(r5, r2)
            if (r5 == 0) goto L68
            M0.g r2 = r5.j()     // Catch: java.lang.Throwable -> L63
            if (r7 == 0) goto L52
            boolean r3 = r7.c()     // Catch: java.lang.Throwable -> L50
            if (r3 != r0) goto L52
            Rb.r r0 = new Rb.r     // Catch: java.lang.Throwable -> L50
            r3 = 3
            r0.<init>(r7, r3, r6)     // Catch: java.lang.Throwable -> L50
            r6.g(r0)     // Catch: java.lang.Throwable -> L50
            goto L52
        L50:
            r6 = move-exception
            goto L5f
        L52:
            boolean r7 = r6.l()     // Catch: java.lang.Throwable -> L50
            M0.g.q(r2)     // Catch: java.lang.Throwable -> L63
            y(r5)
            if (r7 == 0) goto L70
            return r6
        L5f:
            M0.g.q(r2)     // Catch: java.lang.Throwable -> L63
            throw r6     // Catch: java.lang.Throwable -> L63
        L63:
            r6 = move-exception
            y(r5)
            throw r6
        L68:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Cannot create a mutable snapshot of an read-only snapshot"
            r5.<init>(r6)
            throw r5
        L70:
            return r1
    }

    public final void M(java.lang.Throwable r4, p506z0.L r5) {
            r3 = this;
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r0 = p506z0.U0.f85928B
            java.lang.Object r0 = r0.get()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4c
            boolean r0 = r4 instanceof p506z0.C6986m
            if (r0 != 0) goto L4c
            java.lang.Object r0 = r3.f85932d
            monitor-enter(r0)
            java.util.ArrayList r1 = r3.f85939k     // Catch: java.lang.Throwable -> L43
            r1.clear()     // Catch: java.lang.Throwable -> L43
            B0.c<z0.L> r1 = r3.f85938j     // Catch: java.lang.Throwable -> L43
            r1.o()     // Catch: java.lang.Throwable -> L43
            F.L r1 = new F.L     // Catch: java.lang.Throwable -> L43
            r2 = 0
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L43
            r3.f85937i = r1     // Catch: java.lang.Throwable -> L43
            java.util.ArrayList r1 = r3.l     // Catch: java.lang.Throwable -> L43
            r1.clear()     // Catch: java.lang.Throwable -> L43
            F.K<java.lang.Object, java.lang.Object> r1 = r3.f85940m     // Catch: java.lang.Throwable -> L43
            r1.g()     // Catch: java.lang.Throwable -> L43
            F.K<z0.p0, z0.o0> r1 = r3.f85942o     // Catch: java.lang.Throwable -> L43
            r1.g()     // Catch: java.lang.Throwable -> L43
            z0.U0$b r1 = new z0.U0$b     // Catch: java.lang.Throwable -> L43
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L43
            r3.f85947t = r1     // Catch: java.lang.Throwable -> L43
            if (r5 == 0) goto L45
            r3.O(r5)     // Catch: java.lang.Throwable -> L43
            goto L45
        L43:
            r3 = move-exception
            goto L4a
        L45:
            r3.B()     // Catch: java.lang.Throwable -> L43
            monitor-exit(r0)
            return
        L4a:
            monitor-exit(r0)
            throw r3
        L4c:
            java.lang.Object r5 = r3.f85932d
            monitor-enter(r5)
            z0.U0$b r0 = r3.f85947t     // Catch: java.lang.Throwable -> L5e
            if (r0 != 0) goto L60
            z0.U0$b r0 = new z0.U0$b     // Catch: java.lang.Throwable -> L5e
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L5e
            r3.f85947t = r0     // Catch: java.lang.Throwable -> L5e
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r5)
            throw r4
        L5e:
            r3 = move-exception
            goto L63
        L60:
            java.lang.Throwable r3 = r0.f85953a     // Catch: java.lang.Throwable -> L5e
            throw r3     // Catch: java.lang.Throwable -> L5e
        L63:
            monitor-exit(r5)
            throw r3
    }

    public final boolean N() {
            r6 = this;
            java.lang.Object r0 = r6.f85932d
            monitor-enter(r0)
            F.L<java.lang.Object> r1 = r6.f85937i     // Catch: java.lang.Throwable -> L11
            boolean r1 = r1.b()     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L14
            boolean r6 = r6.D()     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)
            return r6
        L11:
            r6 = move-exception
            goto L8a
        L14:
            java.util.List r1 = r6.G()     // Catch: java.lang.Throwable -> L11
            F.L<java.lang.Object> r2 = r6.f85937i     // Catch: java.lang.Throwable -> L11
            B0.e r3 = new B0.e     // Catch: java.lang.Throwable -> L11
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L11
            F.L r2 = new F.L     // Catch: java.lang.Throwable -> L11
            r4 = 0
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L11
            r6.f85937i = r2     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L4e
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L4e
            r2 = 0
        L30:
            if (r2 >= r0) goto L50
            java.lang.Object r4 = r1.get(r2)     // Catch: java.lang.Throwable -> L4e
            z0.L r4 = (p506z0.L) r4     // Catch: java.lang.Throwable -> L4e
            r4.h(r3)     // Catch: java.lang.Throwable -> L4e
            Qj.y0 r4 = r6.f85949v     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L4e
            z0.U0$d r4 = (z0.U0.d) r4     // Catch: java.lang.Throwable -> L4e
            z0.U0$d r5 = z0.U0.d.ShuttingDown     // Catch: java.lang.Throwable -> L4e
            int r4 = r4.compareTo(r5)     // Catch: java.lang.Throwable -> L4e
            if (r4 <= 0) goto L50
            int r2 = r2 + 1
            goto L30
        L4e:
            r0 = move-exception
            goto L6b
        L50:
            java.lang.Object r0 = r6.f85932d
            monitor-enter(r0)
            Nj.j r1 = r6.B()     // Catch: java.lang.Throwable -> L5f
            if (r1 != 0) goto L61
            boolean r6 = r6.D()     // Catch: java.lang.Throwable -> L5f
            monitor-exit(r0)
            return r6
        L5f:
            r6 = move-exception
            goto L69
        L61:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L5f
            java.lang.String r1 = "called outside of runRecomposeAndApplyChanges"
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L5f
            throw r6     // Catch: java.lang.Throwable -> L5f
        L69:
            monitor-exit(r0)
            throw r6
        L6b:
            java.lang.Object r1 = r6.f85932d
            monitor-enter(r1)
            F.L<java.lang.Object> r6 = r6.f85937i     // Catch: java.lang.Throwable -> L87
            r6.getClass()     // Catch: java.lang.Throwable -> L87
            java.util.Iterator r2 = r3.iterator()     // Catch: java.lang.Throwable -> L87
        L77:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L87
            if (r3 == 0) goto L85
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L87
            r6.k(r3)     // Catch: java.lang.Throwable -> L87
            goto L77
        L85:
            monitor-exit(r1)
            throw r0
        L87:
            r6 = move-exception
            monitor-exit(r1)
            throw r6
        L8a:
            monitor-exit(r0)
            throw r6
    }

    public final void O(p506z0.L r3) {
            r2 = this;
            java.util.ArrayList r0 = r2.f85944q
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f85944q = r0
        Lb:
            boolean r1 = r0.contains(r3)
            if (r1 != 0) goto L14
            r0.add(r3)
        L14:
            java.util.ArrayList r0 = r2.f85935g
            boolean r3 = r0.remove(r3)
            if (r3 == 0) goto L1f
            r3 = 0
            r2.f85936h = r3
        L1f:
            return
    }

    public final java.lang.Object P(p150gi.i r5) {
            r4 = this;
            z0.Y0 r0 = new z0.Y0
            r1 = 0
            r0.<init>(r4, r1)
            ei.e r2 = r5.getContext()
            z0.k0 r2 = p506z0.C6987m0.a(r2)
            z0.W0 r3 = new z0.W0
            r3.<init>(r4, r0, r2, r1)
            z0.e r4 = r4.f85930b
            java.lang.Object r4 = Nj.C1699g.f(r4, r3, r5)
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            if (r4 != r5) goto L1e
            goto L20
        L1e:
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L20:
            if (r4 != r5) goto L23
            return r4
        L23:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    @Override // p506z0.AbstractC7007x
    public final void a(p506z0.L r9, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r10) {
            r8 = this;
            boolean r0 = r9.t()
            java.lang.Object r1 = r8.f85932d
            monitor-enter(r1)
            Qj.y0 r2 = r8.f85949v     // Catch: java.lang.Throwable -> L22
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L22
            z0.U0$d r2 = (z0.U0.d) r2     // Catch: java.lang.Throwable -> L22
            z0.U0$d r3 = z0.U0.d.ShuttingDown     // Catch: java.lang.Throwable -> L22
            int r2 = r2.compareTo(r3)     // Catch: java.lang.Throwable -> L22
            r4 = 1
            if (r2 <= 0) goto L25
            java.util.List r2 = r8.G()     // Catch: java.lang.Throwable -> L22
            boolean r2 = r2.contains(r9)     // Catch: java.lang.Throwable -> L22
            r4 = r4 ^ r2
            goto L25
        L22:
            r8 = move-exception
            goto Lc9
        L25:
            monitor-exit(r1)
            b9.a r1 = new b9.a     // Catch: java.lang.Throwable -> La5
            r2 = 9
            r1.<init>(r9, r2)     // Catch: java.lang.Throwable -> La5
            com.apple.mediaservices.amsuikit.pageview.b r2 = new com.apple.mediaservices.amsuikit.pageview.b     // Catch: java.lang.Throwable -> La5
            r5 = 0
            r6 = 2
            r2.<init>(r9, r6, r5)     // Catch: java.lang.Throwable -> La5
            M0.g r6 = M0.n.j()     // Catch: java.lang.Throwable -> La5
            boolean r7 = r6 instanceof M0.C1640b     // Catch: java.lang.Throwable -> La5
            if (r7 == 0) goto L3f
            M0.b r6 = (M0.C1640b) r6     // Catch: java.lang.Throwable -> La5
            goto L40
        L3f:
            r6 = r5
        L40:
            if (r6 == 0) goto Lb1
            M0.b r1 = r6.C(r1, r2)     // Catch: java.lang.Throwable -> La5
            if (r1 == 0) goto Lb1
            M0.g r2 = r1.j()     // Catch: java.lang.Throwable -> Lac
            r9.s(r10)     // Catch: java.lang.Throwable -> La7
            kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> La7
            M0.g.q(r2)     // Catch: java.lang.Throwable -> Lac
            y(r1)     // Catch: java.lang.Throwable -> La5
            java.lang.Object r10 = r8.f85932d
            monitor-enter(r10)
            Qj.y0 r1 = r8.f85949v     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L7a
            z0.U0$d r1 = (z0.U0.d) r1     // Catch: java.lang.Throwable -> L7a
            int r1 = r1.compareTo(r3)     // Catch: java.lang.Throwable -> L7a
            if (r1 <= 0) goto L7c
            java.util.List r1 = r8.G()     // Catch: java.lang.Throwable -> L7a
            boolean r1 = r1.contains(r9)     // Catch: java.lang.Throwable -> L7a
            if (r1 != 0) goto L7c
            java.util.ArrayList r1 = r8.f85935g     // Catch: java.lang.Throwable -> L7a
            r1.add(r9)     // Catch: java.lang.Throwable -> L7a
            r8.f85936h = r5     // Catch: java.lang.Throwable -> L7a
            goto L7c
        L7a:
            r8 = move-exception
            goto La3
        L7c:
            monitor-exit(r10)
            if (r0 != 0) goto L86
            M0.g r10 = M0.n.j()
            r10.m()
        L86:
            r8.I(r9)     // Catch: java.lang.Throwable -> L9e
            r9.r()     // Catch: java.lang.Throwable -> L99
            r9.f()     // Catch: java.lang.Throwable -> L99
            if (r0 != 0) goto L9d
            M0.g r8 = M0.n.j()
            r8.m()
            return
        L99:
            r9 = move-exception
            r8.M(r9, r5)
        L9d:
            return
        L9e:
            r10 = move-exception
            r8.M(r10, r9)
            return
        La3:
            monitor-exit(r10)
            throw r8
        La5:
            r10 = move-exception
            goto Lb9
        La7:
            r10 = move-exception
            M0.g.q(r2)     // Catch: java.lang.Throwable -> Lac
            throw r10     // Catch: java.lang.Throwable -> Lac
        Lac:
            r10 = move-exception
            y(r1)     // Catch: java.lang.Throwable -> La5
            throw r10     // Catch: java.lang.Throwable -> La5
        Lb1:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> La5
            java.lang.String r0 = "Cannot create a mutable snapshot of an read-only snapshot"
            r10.<init>(r0)     // Catch: java.lang.Throwable -> La5
            throw r10     // Catch: java.lang.Throwable -> La5
        Lb9:
            if (r4 == 0) goto Lc5
            java.lang.Object r0 = r8.f85932d
            monitor-enter(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc2
            monitor-exit(r0)
            goto Lc5
        Lc2:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        Lc5:
            r8.M(r10, r9)
            return
        Lc9:
            monitor-exit(r1)
            throw r8
    }

    @Override // p506z0.AbstractC7007x
    public final F.X<p506z0.S0> b(p506z0.L r3, p506z0.InterfaceC6979i1 r4, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r5) {
            r2 = this;
            H0.p<F.L<z0.S0>> r0 = r2.w
            r1 = 0
            z0.i1 r4 = r3.q(r4)     // Catch: java.lang.Throwable -> L21
            r2.a(r3, r5)     // Catch: java.lang.Throwable -> L23
            java.lang.Object r2 = r0.a()     // Catch: java.lang.Throwable -> L23
            F.L r2 = (F.L) r2     // Catch: java.lang.Throwable -> L23
            if (r2 == 0) goto L13
            goto L1a
        L13:
            F.L<java.lang.Object> r2 = F.Y.f3559a     // Catch: java.lang.Throwable -> L23
            java.lang.String r5 = "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>"
            kotlin.jvm.internal.l.e(r2, r5)     // Catch: java.lang.Throwable -> L23
        L1a:
            r3.q(r4)     // Catch: java.lang.Throwable -> L21
            r0.b(r1)
            return r2
        L21:
            r2 = move-exception
            goto L28
        L23:
            r2 = move-exception
            r3.q(r4)     // Catch: java.lang.Throwable -> L21
            throw r2     // Catch: java.lang.Throwable -> L21
        L28:
            r0.b(r1)
            throw r2
    }

    @Override // p506z0.AbstractC7007x
    public final void c(p506z0.C6993p0 r4) {
            r3 = this;
            java.lang.Object r0 = r3.f85932d
            monitor-enter(r0)
            F.K<java.lang.Object, java.lang.Object> r1 = r3.f85940m     // Catch: java.lang.Throwable -> L12
            z0.n0<java.lang.Object> r2 = r4.f86111a     // Catch: java.lang.Throwable -> L12
            B0.b.a(r1, r2, r4)     // Catch: java.lang.Throwable -> L12
            java.util.ArrayList r1 = r4.f86118h     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L14
            A(r3, r4, r4)     // Catch: java.lang.Throwable -> L12
            goto L14
        L12:
            r3 = move-exception
            goto L23
        L14:
            Nj.j r3 = r3.B()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)
            if (r3 == 0) goto L22
            kotlin.Unit r4 = kotlin.Unit.f62964a
            Nj.l r3 = (Nj.C1709l) r3
            r3.resumeWith(r4)
        L22:
            return
        L23:
            monitor-exit(r0)
            throw r3
    }

    @Override // p506z0.AbstractC7007x
    public final boolean e() {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r0 = p506z0.U0.f85928B
            java.lang.Object r0 = r0.get()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // p506z0.AbstractC7007x
    public final boolean f() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p506z0.AbstractC7007x
    public final boolean g() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p506z0.AbstractC7007x
    public final long h() {
            r2 = this;
            r2 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r2
            return r0
    }

    @Override // p506z0.AbstractC7007x
    public final p506z0.InterfaceC7005w i() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p506z0.AbstractC7007x
    public final p108ei.e k() {
            r0 = this;
            ei.e r0 = r0.f85951y
            return r0
    }

    @Override // p506z0.AbstractC7007x
    public final boolean l() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p506z0.AbstractC7007x
    public final void m(p506z0.L r3) {
            r2 = this;
            java.lang.Object r0 = r2.f85932d
            monitor-enter(r0)
            B0.c<z0.L> r1 = r2.f85938j     // Catch: java.lang.Throwable -> L15
            boolean r1 = r1.q(r3)     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L17
            B0.c<z0.L> r1 = r2.f85938j     // Catch: java.lang.Throwable -> L15
            r1.e(r3)     // Catch: java.lang.Throwable -> L15
            Nj.j r2 = r2.B()     // Catch: java.lang.Throwable -> L15
            goto L18
        L15:
            r2 = move-exception
            goto L23
        L17:
            r2 = 0
        L18:
            monitor-exit(r0)
            if (r2 == 0) goto L22
            kotlin.Unit r3 = kotlin.Unit.f62964a
            Nj.l r2 = (Nj.C1709l) r2
            r2.resumeWith(r3)
        L22:
            return
        L23:
            monitor-exit(r0)
            throw r2
    }

    @Override // p506z0.AbstractC7007x
    public final void n(p506z0.C6993p0 r19, p506z0.C6991o0 r20, p506z0.InterfaceC6959c<?> r21) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = 1
            java.lang.Object r4 = r0.f85932d
            monitor-enter(r4)
            F.K<z0.p0, z0.o0> r5 = r0.f85942o     // Catch: java.lang.Throwable -> L82
            r5.m(r1, r2)     // Catch: java.lang.Throwable -> L82
            F.K<java.lang.Object, java.lang.Object> r5 = r0.f85943p     // Catch: java.lang.Throwable -> L82
            java.lang.Object r1 = r5.d(r1)     // Catch: java.lang.Throwable -> L82
            if (r1 != 0) goto L1f
            java.lang.String r1 = "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>"
            F.H r5 = F.Q.f3530b     // Catch: java.lang.Throwable -> L82
            kotlin.jvm.internal.l.e(r5, r1)     // Catch: java.lang.Throwable -> L82
            goto L31
        L1f:
            boolean r5 = r1 instanceof F.H     // Catch: java.lang.Throwable -> L82
            if (r5 == 0) goto L27
            r5 = r1
            F.P r5 = (F.P) r5     // Catch: java.lang.Throwable -> L82
            goto L31
        L27:
            java.lang.Object[] r5 = F.Q.f3529a     // Catch: java.lang.Throwable -> L82
            F.H r5 = new F.H     // Catch: java.lang.Throwable -> L82
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L82
            r5.g(r1)     // Catch: java.lang.Throwable -> L82
        L31:
            boolean r1 = r5.e()     // Catch: java.lang.Throwable -> L82
            if (r1 == 0) goto L9a
            r1 = r21
            F.K r1 = r2.b(r1, r5)     // Catch: java.lang.Throwable -> L82
            java.lang.Object[] r2 = r1.f3548b     // Catch: java.lang.Throwable -> L82
            java.lang.Object[] r5 = r1.f3549c     // Catch: java.lang.Throwable -> L82
            long[] r1 = r1.f3547a     // Catch: java.lang.Throwable -> L82
            int r6 = r1.length     // Catch: java.lang.Throwable -> L82
            int r6 = r6 + (-2)
            if (r6 < 0) goto L9a
            r7 = 0
            r8 = r7
        L4a:
            r9 = r1[r8]     // Catch: java.lang.Throwable -> L82
            long r11 = ~r9     // Catch: java.lang.Throwable -> L82
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L91
            int r11 = r8 - r6
            int r11 = ~r11     // Catch: java.lang.Throwable -> L82
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r7
        L64:
            if (r13 >= r11) goto L8c
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L84
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r2[r14]     // Catch: java.lang.Throwable -> L82
            r14 = r5[r14]     // Catch: java.lang.Throwable -> L82
            z0.o0 r14 = (p506z0.C6991o0) r14     // Catch: java.lang.Throwable -> L82
            z0.p0 r15 = (p506z0.C6993p0) r15     // Catch: java.lang.Throwable -> L82
            r16 = r3
            F.K<z0.p0, z0.o0> r3 = r0.f85942o     // Catch: java.lang.Throwable -> L82
            r3.m(r15, r14)     // Catch: java.lang.Throwable -> L82
            goto L86
        L82:
            r0 = move-exception
            goto L9e
        L84:
            r16 = r3
        L86:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            r3 = r16
            goto L64
        L8c:
            r16 = r3
            if (r11 != r12) goto L9a
            goto L93
        L91:
            r16 = r3
        L93:
            if (r8 == r6) goto L9a
            int r8 = r8 + 1
            r3 = r16
            goto L4a
        L9a:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L82
            monitor-exit(r4)
            return
        L9e:
            monitor-exit(r4)
            throw r0
    }

    @Override // p506z0.AbstractC7007x
    public final p506z0.C6991o0 o(p506z0.C6993p0 r2) {
            r1 = this;
            java.lang.Object r0 = r1.f85932d
            monitor-enter(r0)
            F.K<z0.p0, z0.o0> r1 = r1.f85942o     // Catch: java.lang.Throwable -> Ld
            java.lang.Object r1 = r1.k(r2)     // Catch: java.lang.Throwable -> Ld
            z0.o0 r1 = (p506z0.C6991o0) r1     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)
            return r1
        Ld:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // p506z0.AbstractC7007x
    public final F.X<p506z0.S0> p(p506z0.L r4, p506z0.InterfaceC6979i1 r5, F.X<p506z0.S0> r6) {
            r3 = this;
            H0.p<F.L<z0.S0>> r0 = r3.w
            r1 = 0
            r3.N()     // Catch: java.lang.Throwable -> L3b
            B0.e r2 = new B0.e     // Catch: java.lang.Throwable -> L3b
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L3b
            r4.h(r2)     // Catch: java.lang.Throwable -> L3b
            z0.i1 r5 = r4.q(r5)     // Catch: java.lang.Throwable -> L3b
            z0.L r6 = r3.L(r4, r1)     // Catch: java.lang.Throwable -> L22
            if (r6 == 0) goto L24
            r3.I(r4)     // Catch: java.lang.Throwable -> L22
            r6.r()     // Catch: java.lang.Throwable -> L22
            r6.f()     // Catch: java.lang.Throwable -> L22
            goto L24
        L22:
            r3 = move-exception
            goto L3d
        L24:
            java.lang.Object r3 = r0.a()     // Catch: java.lang.Throwable -> L22
            F.L r3 = (F.L) r3     // Catch: java.lang.Throwable -> L22
            if (r3 == 0) goto L2d
            goto L34
        L2d:
            F.L<java.lang.Object> r3 = F.Y.f3559a     // Catch: java.lang.Throwable -> L22
            java.lang.String r6 = "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>"
            kotlin.jvm.internal.l.e(r3, r6)     // Catch: java.lang.Throwable -> L22
        L34:
            r4.q(r5)     // Catch: java.lang.Throwable -> L3b
            r0.b(r1)
            return r3
        L3b:
            r3 = move-exception
            goto L41
        L3d:
            r4.q(r5)     // Catch: java.lang.Throwable -> L3b
            throw r3     // Catch: java.lang.Throwable -> L3b
        L41:
            r0.b(r1)
            throw r3
    }

    @Override // p506z0.AbstractC7007x
    public final void q(java.util.Set<N0.e> r1) {
            r0 = this;
            return
    }

    @Override // p506z0.AbstractC7007x
    public final void s(p506z0.S0 r2) {
            r1 = this;
            H0.p<F.L<z0.S0>> r1 = r1.w
            java.lang.Object r0 = r1.a()
            F.L r0 = (F.L) r0
            if (r0 != 0) goto L11
            F.L r0 = F.Y.a()
            r1.b(r0)
        L11:
            r0.d(r2)
            return
    }

    @Override // p506z0.AbstractC7007x
    public final void t(p506z0.A r3) {
            r2 = this;
            java.lang.Object r0 = r2.f85932d
            monitor-enter(r0)
            java.util.LinkedHashSet r1 = r2.f85945r     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet     // Catch: java.lang.Throwable -> Lf
            r1.<init>()     // Catch: java.lang.Throwable -> Lf
            r2.f85945r = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r2 = move-exception
            goto L16
        L11:
            r1.add(r3)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return
        L16:
            monitor-exit(r0)
            throw r2
    }

    @Override // p506z0.AbstractC7007x
    public final p506z0.InterfaceC6968f u(androidx.compose.ui.platform.c r2) {
            r1 = this;
            z0.w0 r1 = r1.f85931c
            r1.getClass()
            z0.w0$a r0 = new z0.w0$a
            r0.<init>()
            r0.f86204a = r2
            b9.Y r2 = r1.f86203c
            H0.c<z0.w0$a> r1 = r1.f86202b
            z0.f r1 = r1.a(r0, r2)
            return r1
    }

    @Override // p506z0.AbstractC7007x
    public final void x(p506z0.A r3) {
            r2 = this;
            java.lang.Object r0 = r2.f85932d
            monitor-enter(r0)
            java.util.ArrayList r1 = r2.f85935g     // Catch: java.lang.Throwable -> L1c
            boolean r1 = r1.remove(r3)     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto Le
            r1 = 0
            r2.f85936h = r1     // Catch: java.lang.Throwable -> L1c
        Le:
            B0.c<z0.L> r1 = r2.f85938j     // Catch: java.lang.Throwable -> L1c
            r1.s(r3)     // Catch: java.lang.Throwable -> L1c
            java.util.ArrayList r2 = r2.f85939k     // Catch: java.lang.Throwable -> L1c
            r2.remove(r3)     // Catch: java.lang.Throwable -> L1c
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r0)
            return
        L1c:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }

    public final void z() {
            r3 = this;
            java.lang.Object r0 = r3.f85932d
            monitor-enter(r0)
            Qj.y0 r1 = r3.f85949v     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L1b
            z0.U0$d r1 = (z0.U0.d) r1     // Catch: java.lang.Throwable -> L1b
            z0.U0$d r2 = z0.U0.d.Idle     // Catch: java.lang.Throwable -> L1b
            int r1 = r1.compareTo(r2)     // Catch: java.lang.Throwable -> L1b
            if (r1 < 0) goto L1d
            Qj.y0 r1 = r3.f85949v     // Catch: java.lang.Throwable -> L1b
            z0.U0$d r2 = z0.U0.d.ShuttingDown     // Catch: java.lang.Throwable -> L1b
            r1.setValue(r2)     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r3 = move-exception
            goto L27
        L1d:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r0)
            Nj.t0 r3 = r3.f85950x
            r0 = 0
            r3.a(r0)
            return
        L27:
            monitor-exit(r0)
            throw r3
    }
}
