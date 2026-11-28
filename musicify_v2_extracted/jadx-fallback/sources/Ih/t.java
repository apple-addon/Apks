package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t<T> extends p522zh.c<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ih.r f7806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ih.t.a f7808d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements java.lang.Runnable, Dh.e<Ah.b> {
        private static final long serialVersionUID = -4552101107598366241L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ih.t<?> f7809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f7810b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f7811c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f7812d;

        public a(Ih.t<?> r1) {
                r0 = this;
                r0.<init>()
                r0.f7809a = r1
                return
        }

        @Override // Dh.e
        public final void accept(Ah.b r2) throws java.lang.Throwable {
                r1 = this;
                Ah.b r2 = (Ah.b) r2
                Eh.b.n(r1, r2)
                Ih.t<?> r2 = r1.f7809a
                monitor-enter(r2)
                boolean r0 = r1.f7812d     // Catch: java.lang.Throwable -> L14
                if (r0 == 0) goto L16
                Ih.t<?> r1 = r1.f7809a     // Catch: java.lang.Throwable -> L14
                Ih.r r1 = r1.f7806b     // Catch: java.lang.Throwable -> L14
                r1.j()     // Catch: java.lang.Throwable -> L14
                goto L16
            L14:
                r1 = move-exception
                goto L18
            L16:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
                return
            L18:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
                throw r1
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                Ih.t<?> r0 = r1.f7809a
                r0.j(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends java.util.concurrent.atomic.AtomicBoolean implements p522zh.f<T>, zk.c {
        private static final long serialVersionUID = -7419642935409022375L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.f f7813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ih.t<T> f7814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ih.t.a f7815c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public zk.c f7816d;

        public b(p522zh.f r1, Ih.t r2, Ih.t.a r3) {
                r0 = this;
                r0.<init>()
                r0.f7813a = r1
                r0.f7814b = r2
                r0.f7815c = r3
                return
        }

        @Override // zk.b
        public final void b() {
                r2 = this;
                r0 = 0
                r1 = 1
                boolean r0 = r2.compareAndSet(r0, r1)
                if (r0 == 0) goto L14
                Ih.t<T> r0 = r2.f7814b
                Ih.t$a r1 = r2.f7815c
                r0.i(r1)
                zh.f r2 = r2.f7813a
                r2.b()
            L14:
                return
        }

        @Override // zk.b
        public final void c(T r1) {
                r0 = this;
                zh.f r0 = r0.f7813a
                r0.c(r1)
                return
        }

        @Override // zk.c
        public final void cancel() {
                r5 = this;
                zk.c r0 = r5.f7816d
                r0.cancel()
                r0 = 0
                r1 = 1
                boolean r0 = r5.compareAndSet(r0, r1)
                if (r0 == 0) goto L38
                Ih.t<T> r0 = r5.f7814b
                Ih.t$a r5 = r5.f7815c
                monitor-enter(r0)
                Ih.t$a r1 = r0.f7808d     // Catch: java.lang.Throwable -> L30
                if (r1 == 0) goto L34
                if (r1 == r5) goto L19
                goto L34
            L19:
                long r1 = r5.f7810b     // Catch: java.lang.Throwable -> L30
                r3 = 1
                long r1 = r1 - r3
                r5.f7810b = r1     // Catch: java.lang.Throwable -> L30
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 != 0) goto L32
                boolean r1 = r5.f7811c     // Catch: java.lang.Throwable -> L30
                if (r1 != 0) goto L2b
                goto L32
            L2b:
                r0.j(r5)     // Catch: java.lang.Throwable -> L30
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                return
            L30:
                r5 = move-exception
                goto L36
            L32:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                return
            L34:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                return
            L36:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                throw r5
            L38:
                return
        }

        @Override // zk.b
        public final void d(zk.c r2) {
                r1 = this;
                zk.c r0 = r1.f7816d
                boolean r0 = Qh.g.n(r0, r2)
                if (r0 == 0) goto Lf
                r1.f7816d = r2
                zh.f r2 = r1.f7813a
                r2.d(r1)
            Lf:
                return
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r3) {
                r2 = this;
                r0 = 0
                r1 = 1
                boolean r0 = r2.compareAndSet(r0, r1)
                if (r0 == 0) goto L15
                Ih.t<T> r0 = r2.f7814b
                Ih.t$a r1 = r2.f7815c
                r0.i(r1)
                zh.f r2 = r2.f7813a
                r2.onError(r3)
                return
            L15:
                Vh.a.a(r3)
                return
        }

        @Override // zk.c
        public final void s(long r1) {
                r0 = this;
                zk.c r0 = r0.f7816d
                r0.s(r1)
                return
        }
    }

    public t(Ih.r r2) {
            r1 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.NANOSECONDS
            r1.<init>()
            r1.f7806b = r2
            r2 = 1
            r1.f7807c = r2
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r6) {
            r5 = this;
            monitor-enter(r5)
            Ih.t$a r0 = r5.f7808d     // Catch: java.lang.Throwable -> Ld
            if (r0 != 0) goto Lf
            Ih.t$a r0 = new Ih.t$a     // Catch: java.lang.Throwable -> Ld
            r0.<init>(r5)     // Catch: java.lang.Throwable -> Ld
            r5.f7808d = r0     // Catch: java.lang.Throwable -> Ld
            goto Lf
        Ld:
            r6 = move-exception
            goto L39
        Lf:
            long r1 = r0.f7810b     // Catch: java.lang.Throwable -> Ld
            r3 = 1
            long r1 = r1 + r3
            r0.f7810b = r1     // Catch: java.lang.Throwable -> Ld
            boolean r3 = r0.f7811c     // Catch: java.lang.Throwable -> Ld
            if (r3 != 0) goto L25
            int r3 = r5.f7807c     // Catch: java.lang.Throwable -> Ld
            long r3 = (long) r3     // Catch: java.lang.Throwable -> Ld
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L25
            r1 = 1
            r0.f7811c = r1     // Catch: java.lang.Throwable -> Ld
            goto L26
        L25:
            r1 = 0
        L26:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Ld
            Ih.r r2 = r5.f7806b
            Ih.t$b r3 = new Ih.t$b
            r3.<init>(r6, r5, r0)
            r2.g(r3)
            if (r1 == 0) goto L38
            Ih.r r5 = r5.f7806b
            r5.i(r0)
        L38:
            return
        L39:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Ld
            throw r6
    }

    public final void i(Ih.t.a r5) {
            r4 = this;
            monitor-enter(r4)
            Ih.t$a r0 = r4.f7808d     // Catch: java.lang.Throwable -> L1e
            if (r0 != r5) goto L20
            r5.getClass()     // Catch: java.lang.Throwable -> L1e
            long r0 = r5.f7810b     // Catch: java.lang.Throwable -> L1e
            r2 = 1
            long r0 = r0 - r2
            r5.f7810b = r0     // Catch: java.lang.Throwable -> L1e
            r2 = 0
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L20
            r5 = 0
            r4.f7808d = r5     // Catch: java.lang.Throwable -> L1e
            Ih.r r5 = r4.f7806b     // Catch: java.lang.Throwable -> L1e
            r5.j()     // Catch: java.lang.Throwable -> L1e
            goto L20
        L1e:
            r5 = move-exception
            goto L22
        L20:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1e
            return
        L22:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1e
            throw r5
    }

    public final void j(Ih.t.a r5) {
            r4 = this;
            monitor-enter(r4)
            long r0 = r5.f7810b     // Catch: java.lang.Throwable -> L1f
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L26
            Ih.t$a r0 = r4.f7808d     // Catch: java.lang.Throwable -> L1f
            if (r5 != r0) goto L26
            r0 = 0
            r4.f7808d = r0     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r0 = r5.get()     // Catch: java.lang.Throwable -> L1f
            Ah.b r0 = (Ah.b) r0     // Catch: java.lang.Throwable -> L1f
            Eh.b.a(r5)     // Catch: java.lang.Throwable -> L1f
            if (r0 != 0) goto L21
            r0 = 1
            r5.f7812d = r0     // Catch: java.lang.Throwable -> L1f
            goto L26
        L1f:
            r5 = move-exception
            goto L28
        L21:
            Ih.r r5 = r4.f7806b     // Catch: java.lang.Throwable -> L1f
            r5.j()     // Catch: java.lang.Throwable -> L1f
        L26:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1f
            return
        L28:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1f
            throw r5
    }
}
