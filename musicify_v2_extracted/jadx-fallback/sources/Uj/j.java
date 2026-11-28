package Uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends Nj.C implements Nj.P {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f22933h = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.P f22934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nj.C f22935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f22937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uj.n<java.lang.Runnable> f22938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.Object f22939g;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Runnable f22940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Uj.j f22941b;

        public a(Uj.j r1, java.lang.Runnable r2) {
                r0 = this;
                r0.<init>()
                r0.f22941b = r1
                r0.f22940a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r3 = this;
                r0 = 0
            L1:
                java.lang.Runnable r1 = r3.f22940a     // Catch: java.lang.Throwable -> L7
                r1.run()     // Catch: java.lang.Throwable -> L7
                goto Ld
            L7:
                r1 = move-exception
                ei.f r2 = p108ei.f.f57341a     // Catch: java.lang.Throwable -> L30
                Nj.E.a(r2, r1)     // Catch: java.lang.Throwable -> L30
            Ld:
                Uj.j r1 = r3.f22941b     // Catch: java.lang.Throwable -> L30
                java.lang.Runnable r1 = r1.z0()     // Catch: java.lang.Throwable -> L30
                if (r1 != 0) goto L16
                goto L2f
            L16:
                r3.f22940a = r1     // Catch: java.lang.Throwable -> L30
                int r0 = r0 + 1
                r1 = 16
                if (r0 < r1) goto L1
                Uj.j r1 = r3.f22941b     // Catch: java.lang.Throwable -> L30
                Nj.C r2 = r1.f22935c     // Catch: java.lang.Throwable -> L30
                boolean r1 = Uj.C2509h.c(r2, r1)     // Catch: java.lang.Throwable -> L30
                if (r1 == 0) goto L1
                Uj.j r0 = r3.f22941b     // Catch: java.lang.Throwable -> L30
                Nj.C r1 = r0.f22935c     // Catch: java.lang.Throwable -> L30
                Uj.C2509h.b(r1, r0, r3)     // Catch: java.lang.Throwable -> L30
            L2f:
                return
            L30:
                r0 = move-exception
                Uj.j r3 = r3.f22941b
                java.lang.Object r1 = r3.f22939g
                monitor-enter(r1)
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = Uj.j.f22933h     // Catch: java.lang.Throwable -> L3d
                r2.decrementAndGet(r3)     // Catch: java.lang.Throwable -> L3d
                monitor-exit(r1)
                throw r0
            L3d:
                r3 = move-exception
                monitor-exit(r1)
                throw r3
        }
    }

    static {
            java.lang.Class<Uj.j> r0 = Uj.j.class
            java.lang.String r1 = "runningWorkers$volatile"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            Uj.j.f22933h = r0
            return
    }

    public j(Nj.C r2, int r3, java.lang.String r4) {
            r1 = this;
            r1.<init>()
            boolean r0 = r2 instanceof Nj.P
            if (r0 == 0) goto Lb
            r0 = r2
            Nj.P r0 = (Nj.P) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 != 0) goto L10
            Nj.P r0 = Nj.M.f13573a
        L10:
            r1.f22934b = r0
            r1.f22935c = r2
            r1.f22936d = r3
            r1.f22937e = r4
            Uj.n r2 = new Uj.n
            r2.<init>()
            r1.f22938f = r2
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r1.f22939g = r2
            return
    }

    public final boolean A0() {
            r4 = this;
            java.lang.Object r0 = r4.f22939g
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = Uj.j.f22933h     // Catch: java.lang.Throwable -> L16
            int r2 = r1.get(r4)     // Catch: java.lang.Throwable -> L16
            int r3 = r4.f22936d     // Catch: java.lang.Throwable -> L16
            if (r2 < r3) goto L10
            monitor-exit(r0)
            r4 = 0
            return r4
        L10:
            r1.incrementAndGet(r4)     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            r4 = 1
            return r4
        L16:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }

    @Override // Nj.C
    public final void c0(p108ei.e r2, java.lang.Runnable r3) {
            r1 = this;
            Uj.n<java.lang.Runnable> r2 = r1.f22938f
            r2.a(r3)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = Uj.j.f22933h
            int r3 = r2.get(r1)
            int r0 = r1.f22936d
            if (r3 >= r0) goto L2c
            boolean r3 = r1.A0()
            if (r3 == 0) goto L2c
            java.lang.Runnable r3 = r1.z0()
            if (r3 != 0) goto L1c
            goto L2c
        L1c:
            Uj.j$a r0 = new Uj.j$a     // Catch: java.lang.Throwable -> L27
            r0.<init>(r1, r3)     // Catch: java.lang.Throwable -> L27
            Nj.C r3 = r1.f22935c     // Catch: java.lang.Throwable -> L27
            Uj.C2509h.b(r3, r1, r0)     // Catch: java.lang.Throwable -> L27
            return
        L27:
            r3 = move-exception
            r2.decrementAndGet(r1)
            throw r3
        L2c:
            return
    }

    @Override // Nj.P
    public final Nj.InterfaceC1688a0 h(long r1, java.lang.Runnable r3, p108ei.e r4) {
            r0 = this;
            Nj.P r0 = r0.f22934b
            Nj.a0 r0 = r0.h(r1, r3, r4)
            return r0
    }

    @Override // Nj.C
    public final void l0(p108ei.e r2, java.lang.Runnable r3) {
            r1 = this;
            Uj.n<java.lang.Runnable> r2 = r1.f22938f
            r2.a(r3)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = Uj.j.f22933h
            int r3 = r2.get(r1)
            int r0 = r1.f22936d
            if (r3 >= r0) goto L2c
            boolean r3 = r1.A0()
            if (r3 == 0) goto L2c
            java.lang.Runnable r3 = r1.z0()
            if (r3 != 0) goto L1c
            goto L2c
        L1c:
            Uj.j$a r0 = new Uj.j$a     // Catch: java.lang.Throwable -> L27
            r0.<init>(r1, r3)     // Catch: java.lang.Throwable -> L27
            Nj.C r3 = r1.f22935c     // Catch: java.lang.Throwable -> L27
            r3.l0(r1, r0)     // Catch: java.lang.Throwable -> L27
            return
        L27:
            r3 = move-exception
            r2.decrementAndGet(r1)
            throw r3
        L2c:
            return
    }

    @Override // Nj.P
    public final void n(long r1, Nj.C1709l r3) {
            r0 = this;
            Nj.P r0 = r0.f22934b
            r0.n(r1, r3)
            return
    }

    @Override // Nj.C
    public final java.lang.String toString() {
            r2 = this;
            java.lang.String r0 = r2.f22937e
            if (r0 != 0) goto L1c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            Nj.C r1 = r2.f22935c
            r0.append(r1)
            java.lang.String r1 = ".limitedParallelism("
            r0.append(r1)
            int r2 = r2.f22936d
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
        L1c:
            return r0
    }

    @Override // Nj.C
    public final Nj.C v0(int r1, java.lang.String r2) {
            r0 = this;
            G.b.f(r1)
            int r2 = r0.f22936d
            if (r1 < r2) goto L8
            return r0
        L8:
            r2 = 0
            Nj.C r0 = super.v0(r1, r2)
            return r0
    }

    public final java.lang.Runnable z0() {
            r3 = this;
        L0:
            Uj.n<java.lang.Runnable> r0 = r3.f22938f
            java.lang.Object r0 = r0.d()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            if (r0 != 0) goto L25
            java.lang.Object r0 = r3.f22939g
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = Uj.j.f22933h     // Catch: java.lang.Throwable -> L22
            r1.decrementAndGet(r3)     // Catch: java.lang.Throwable -> L22
            Uj.n<java.lang.Runnable> r2 = r3.f22938f     // Catch: java.lang.Throwable -> L22
            int r2 = r2.c()     // Catch: java.lang.Throwable -> L22
            if (r2 != 0) goto L1d
            monitor-exit(r0)
            r3 = 0
            return r3
        L1d:
            r1.incrementAndGet(r3)     // Catch: java.lang.Throwable -> L22
            monitor-exit(r0)
            goto L0
        L22:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        L25:
            return r0
    }
}
