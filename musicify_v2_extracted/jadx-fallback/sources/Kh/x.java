package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.TimeUnit f11181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Oh.b f11182d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements p522zh.k<T>, Ah.b, java.lang.Runnable {
        private static final long serialVersionUID = 786994795061867455L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Sh.c f11183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.concurrent.TimeUnit f11185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final zh.l.b f11186d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Ah.b f11187e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f11188f;

        public a(Sh.c r1, long r2, java.util.concurrent.TimeUnit r4, zh.l.b r5) {
                r0 = this;
                r0.<init>()
                r0.f11183a = r1
                r0.f11184b = r2
                r0.f11185c = r4
                r0.f11186d = r5
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f11187e
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f11187e = r2
                Sh.c r2 = r1.f11183a
                r2.a(r1)
            Lf:
                return
        }

        @Override // p522zh.k
        public final void b() {
                r1 = this;
                Sh.c r0 = r1.f11183a
                r0.b()
                zh.l$b r1 = r1.f11186d
                r1.dispose()
                return
        }

        @Override // p522zh.k
        public final void c(T r4) {
                r3 = this;
                boolean r0 = r3.f11188f
                if (r0 != 0) goto L24
                r0 = 1
                r3.f11188f = r0
                Sh.c r0 = r3.f11183a
                r0.c(r4)
                java.lang.Object r4 = r3.get()
                Ah.b r4 = (Ah.b) r4
                if (r4 == 0) goto L17
                r4.dispose()
            L17:
                zh.l$b r4 = r3.f11186d
                long r0 = r3.f11184b
                java.util.concurrent.TimeUnit r2 = r3.f11185c
                Ah.b r4 = r4.c(r3, r0, r2)
                Eh.b.n(r3, r4)
            L24:
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                Ah.b r0 = r1.f11187e
                r0.dispose()
                zh.l$b r1 = r1.f11186d
                r1.dispose()
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                zh.l$b r0 = r0.f11186d
                boolean r0 = r0.e()
                return r0
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                Sh.c r0 = r1.f11183a
                r0.onError(r2)
                zh.l$b r1 = r1.f11186d
                r1.dispose()
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                r0 = 0
                r1.f11188f = r0
                return
        }
    }

    public x(p522zh.i r4, Oh.b r5) {
            r3 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r3.<init>(r4)
            r1 = 5
            r3.f11180b = r1
            r3.f11181c = r0
            r3.f11182d = r5
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r7) {
            r6 = this;
            Kh.x$a r0 = new Kh.x$a
            Sh.c r1 = new Sh.c
            r1.<init>(r7)
            Oh.b r7 = r6.f11182d
            zh.l$b r5 = r7.b()
            long r2 = r6.f11180b
            java.util.concurrent.TimeUnit r4 = r6.f11181c
            r0.<init>(r1, r2, r4, r5)
            zh.j<T> r6 = r6.f11025a
            r6.d(r0)
            return
    }
}
