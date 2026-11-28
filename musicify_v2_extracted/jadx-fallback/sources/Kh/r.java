package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.TimeUnit f11134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Oh.b f11135d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Kh.r.b<T> {
        private static final long serialVersionUID = -7139995637533111443L;

        @Override // Kh.r.b
        public final void d() {
                r0 = this;
                Sh.c r0 = r0.f11136a
                r0.b()
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                r0 = 0
                java.lang.Object r0 = r1.getAndSet(r0)
                if (r0 == 0) goto Lc
                Sh.c r1 = r1.f11136a
                r1.c(r0)
            Lc:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<T> extends java.util.concurrent.atomic.AtomicReference<T> implements p522zh.k<T>, Ah.b, java.lang.Runnable {
        private static final long serialVersionUID = -3517602651313910099L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Sh.c f11136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.concurrent.TimeUnit f11138c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Oh.b f11139d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReference<Ah.b> f11140e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Ah.b f11141f;

        public b(Sh.c r2, long r3, java.util.concurrent.TimeUnit r5, Oh.b r6) {
                r1 = this;
                r1.<init>()
                java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
                r0.<init>()
                r1.f11140e = r0
                r1.f11136a = r2
                r1.f11137b = r3
                r1.f11138c = r5
                r1.f11139d = r6
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r8) {
                r7 = this;
                Ah.b r0 = r7.f11141f
                boolean r0 = Eh.b.p(r0, r8)
                if (r0 == 0) goto L20
                r7.f11141f = r8
                Sh.c r8 = r7.f11136a
                r8.a(r7)
                java.util.concurrent.TimeUnit r6 = r7.f11138c
                Oh.b r0 = r7.f11139d
                long r2 = r7.f11137b
                r4 = r2
                r1 = r7
                Ah.b r7 = r0.e(r1, r2, r4, r6)
                java.util.concurrent.atomic.AtomicReference<Ah.b> r8 = r1.f11140e
                Eh.b.n(r8, r7)
            L20:
                return
        }

        @Override // p522zh.k
        public final void b() {
                r1 = this;
                java.util.concurrent.atomic.AtomicReference<Ah.b> r0 = r1.f11140e
                Eh.b.a(r0)
                r1.d()
                return
        }

        @Override // p522zh.k
        public final void c(T r1) {
                r0 = this;
                r0.getAndSet(r1)
                return
        }

        public abstract void d();

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                java.util.concurrent.atomic.AtomicReference<Ah.b> r0 = r1.f11140e
                Eh.b.a(r0)
                Ah.b r1 = r1.f11141f
                r1.dispose()
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                Ah.b r0 = r0.f11141f
                boolean r0 = r0.e()
                return r0
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                java.util.concurrent.atomic.AtomicReference<Ah.b> r0 = r1.f11140e
                Eh.b.a(r0)
                Sh.c r1 = r1.f11136a
                r1.onError(r2)
                return
        }
    }

    public r(p522zh.i r4, Oh.b r5) {
            r3 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            r3.<init>(r4)
            r1 = 250(0xfa, double:1.235E-321)
            r3.f11133b = r1
            r3.f11134c = r0
            r3.f11135d = r5
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r7) {
            r6 = this;
            Sh.c r1 = new Sh.c
            r1.<init>(r7)
            Kh.r$a r0 = new Kh.r$a
            java.util.concurrent.TimeUnit r4 = r6.f11134c
            Oh.b r5 = r6.f11135d
            long r2 = r6.f11133b
            r0.<init>(r1, r2, r4, r5)
            zh.j<T> r6 = r6.f11025a
            r6.d(r0)
            return
    }
}
