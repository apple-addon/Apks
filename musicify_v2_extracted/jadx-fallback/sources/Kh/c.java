package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.TimeUnit f11029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Oh.b f11030d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements java.lang.Runnable, Ah.b {
        private static final long serialVersionUID = 6812032969491025141L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f11031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Kh.c.b<T> f11033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicBoolean f11034d;

        public a(T r2, long r3, Kh.c.b<T> r5) {
                r1 = this;
                r1.<init>()
                java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
                r0.<init>()
                r1.f11034d = r0
                r1.f11031a = r2
                r1.f11032b = r3
                r1.f11033c = r5
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r0 = this;
                Eh.b.a(r0)
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r1 = this;
                java.lang.Object r1 = r1.get()
                Eh.b r0 = Eh.b.DISPOSED
                if (r1 != r0) goto La
                r1 = 1
                return r1
            La:
                r1 = 0
                return r1
        }

        @Override // java.lang.Runnable
        public final void run() {
                r6 = this;
                java.util.concurrent.atomic.AtomicBoolean r0 = r6.f11034d
                r1 = 0
                r2 = 1
                boolean r0 = r0.compareAndSet(r1, r2)
                if (r0 == 0) goto L1e
                Kh.c$b<T> r0 = r6.f11033c
                long r1 = r6.f11032b
                T r3 = r6.f11031a
                long r4 = r0.f11041g
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 != 0) goto L1e
                Sh.c r0 = r0.f11035a
                r0.c(r3)
                Eh.b.a(r6)
            L1e:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Sh.c f11035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.concurrent.TimeUnit f11037c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final zh.l.b f11038d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Ah.b f11039e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Kh.c.a<T> f11040f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile long f11041g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f11042h;

        public b(Sh.c r1, long r2, java.util.concurrent.TimeUnit r4, zh.l.b r5) {
                r0 = this;
                r0.<init>()
                r0.f11035a = r1
                r0.f11036b = r2
                r0.f11037c = r4
                r0.f11038d = r5
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f11039e
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f11039e = r2
                Sh.c r2 = r1.f11035a
                r2.a(r1)
            Lf:
                return
        }

        @Override // p522zh.k
        public final void b() {
                r1 = this;
                boolean r0 = r1.f11042h
                if (r0 == 0) goto L5
                return
            L5:
                r0 = 1
                r1.f11042h = r0
                Kh.c$a<T> r0 = r1.f11040f
                if (r0 == 0) goto Lf
                Eh.b.a(r0)
            Lf:
                if (r0 == 0) goto L14
                r0.run()
            L14:
                Sh.c r0 = r1.f11035a
                r0.b()
                zh.l$b r1 = r1.f11038d
                r1.dispose()
                return
        }

        @Override // p522zh.k
        public final void c(T r5) {
                r4 = this;
                boolean r0 = r4.f11042h
                if (r0 == 0) goto L5
                return
            L5:
                long r0 = r4.f11041g
                r2 = 1
                long r0 = r0 + r2
                r4.f11041g = r0
                Kh.c$a<T> r2 = r4.f11040f
                if (r2 == 0) goto L13
                Eh.b.a(r2)
            L13:
                Kh.c$a r2 = new Kh.c$a
                r2.<init>(r5, r0, r4)
                r4.f11040f = r2
                zh.l$b r5 = r4.f11038d
                long r0 = r4.f11036b
                java.util.concurrent.TimeUnit r4 = r4.f11037c
                Ah.b r4 = r5.c(r2, r0, r4)
                Eh.b.n(r2, r4)
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                Ah.b r0 = r1.f11039e
                r0.dispose()
                zh.l$b r1 = r1.f11038d
                r1.dispose()
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                zh.l$b r0 = r0.f11038d
                boolean r0 = r0.e()
                return r0
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.f11042h
                if (r0 == 0) goto L8
                Vh.a.a(r2)
                return
            L8:
                Kh.c$a<T> r0 = r1.f11040f
                if (r0 == 0) goto Lf
                Eh.b.a(r0)
            Lf:
                r0 = 1
                r1.f11042h = r0
                Sh.c r0 = r1.f11035a
                r0.onError(r2)
                zh.l$b r1 = r1.f11038d
                r1.dispose()
                return
        }
    }

    public c(p522zh.i r1, long r2, java.util.concurrent.TimeUnit r4, Oh.b r5) {
            r0 = this;
            r0.<init>(r1)
            r0.f11028b = r2
            r0.f11029c = r4
            r0.f11030d = r5
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r7) {
            r6 = this;
            Kh.c$b r0 = new Kh.c$b
            Sh.c r1 = new Sh.c
            r1.<init>(r7)
            Oh.b r7 = r6.f11030d
            zh.l$b r5 = r7.b()
            long r2 = r6.f11028b
            java.util.concurrent.TimeUnit r4 = r6.f11029c
            r0.<init>(r1, r2, r4, r5)
            zh.j<T> r6 = r6.f11025a
            r6.d(r0)
            return
    }
}
