package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.TimeUnit f11044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Oh.b f11045d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.concurrent.TimeUnit f11048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final zh.l.b f11049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Ah.b f11050e;

        /* JADX INFO: renamed from: Kh.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class RunnableC0097a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Kh.d.a f11051a;

            public RunnableC0097a(Kh.d.a r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f11051a = r1
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r1 = this;
                    Kh.d$a r1 = r1.f11051a
                    zh.k<? super T> r0 = r1.f11046a     // Catch: java.lang.Throwable -> Ld
                    r0.b()     // Catch: java.lang.Throwable -> Ld
                    zh.l$b r1 = r1.f11049d
                    r1.dispose()
                    return
                Ld:
                    r0 = move-exception
                    zh.l$b r1 = r1.f11049d
                    r1.dispose()
                    throw r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public final class b implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.Throwable f11052a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Kh.d.a f11053b;

            public b(Kh.d.a r1, java.lang.Throwable r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f11053b = r1
                    r0.f11052a = r2
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r2 = this;
                    Kh.d$a r0 = r2.f11053b
                    zh.k<? super T> r1 = r0.f11046a     // Catch: java.lang.Throwable -> Lf
                    java.lang.Throwable r2 = r2.f11052a     // Catch: java.lang.Throwable -> Lf
                    r1.onError(r2)     // Catch: java.lang.Throwable -> Lf
                    zh.l$b r2 = r0.f11049d
                    r2.dispose()
                    return
                Lf:
                    r2 = move-exception
                    zh.l$b r0 = r0.f11049d
                    r0.dispose()
                    throw r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public final class c implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final T f11054a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Kh.d.a f11055b;

            public c(Kh.d.a r1, T r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f11055b = r1
                    r0.f11054a = r2
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r1 = this;
                    Kh.d$a r0 = r1.f11055b
                    zh.k<? super T> r0 = r0.f11046a
                    T r1 = r1.f11054a
                    r0.c(r1)
                    return
            }
        }

        public a(p522zh.k r1, long r2, java.util.concurrent.TimeUnit r4, zh.l.b r5) {
                r0 = this;
                r0.<init>()
                r0.f11046a = r1
                r0.f11047b = r2
                r0.f11048c = r4
                r0.f11049d = r5
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f11050e
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f11050e = r2
                zh.k<? super T> r2 = r1.f11046a
                r2.a(r1)
            Lf:
                return
        }

        @Override // p522zh.k
        public final void b() {
                r5 = this;
                Kh.d$a$a r0 = new Kh.d$a$a
                r0.<init>(r5)
                java.util.concurrent.TimeUnit r1 = r5.f11048c
                zh.l$b r2 = r5.f11049d
                long r3 = r5.f11047b
                r2.c(r0, r3, r1)
                return
        }

        @Override // p522zh.k
        public final void c(T r5) {
                r4 = this;
                Kh.d$a$c r0 = new Kh.d$a$c
                r0.<init>(r4, r5)
                java.util.concurrent.TimeUnit r5 = r4.f11048c
                zh.l$b r1 = r4.f11049d
                long r2 = r4.f11047b
                r1.c(r0, r2, r5)
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                Ah.b r0 = r1.f11050e
                r0.dispose()
                zh.l$b r1 = r1.f11049d
                r1.dispose()
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                zh.l$b r0 = r0.f11049d
                boolean r0 = r0.e()
                return r0
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r4) {
                r3 = this;
                Kh.d$a$b r0 = new Kh.d$a$b
                r0.<init>(r3, r4)
                java.util.concurrent.TimeUnit r4 = r3.f11048c
                zh.l$b r3 = r3.f11049d
                r1 = 0
                r3.c(r0, r1, r4)
                return
        }
    }

    public d(Kh.n r4, Oh.b r5) {
            r3 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r3.<init>(r4)
            r1 = 10
            r3.f11043b = r1
            r3.f11044c = r0
            r3.f11045d = r5
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r7) {
            r6 = this;
            Sh.c r1 = new Sh.c
            r1.<init>(r7)
            Oh.b r7 = r6.f11045d
            zh.l$b r5 = r7.b()
            Kh.d$a r0 = new Kh.d$a
            java.util.concurrent.TimeUnit r4 = r6.f11044c
            long r2 = r6.f11043b
            r0.<init>(r1, r2, r4, r5)
            zh.j<T> r6 = r6.f11025a
            r6.d(r0)
            return
    }
}
