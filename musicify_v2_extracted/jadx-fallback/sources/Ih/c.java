package Ih;

import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T, U extends java.util.Collection<? super T>> extends Ih.b<T, U> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.TimeUnit f7643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Oh.b f7644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rh.b f7645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7646h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U extends java.util.Collection<? super T>> extends Ph.d<T, U, U> implements zk.c, java.lang.Runnable, Ah.b {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public Ah.b f7647H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public zk.c f7648L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public long f7649M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public long f7650Q;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Rh.b f7651h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f7652j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final java.util.concurrent.TimeUnit f7653k;
        public final int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final zh.l.b f7654x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public U f7655y;

        public a(Yh.a r2, Rh.b r3, long r4, java.util.concurrent.TimeUnit r6, int r7, zh.l.b r8) {
                r1 = this;
                Nh.a r0 = new Nh.a
                r0.<init>()
                r1.<init>(r2, r0)
                r1.f7651h = r3
                r1.f7652j = r4
                r1.f7653k = r6
                r1.l = r7
                r1.f7654x = r8
                return
        }

        @Override // zk.b
        public final void b() {
                r2 = this;
                monitor-enter(r2)
                U extends java.util.Collection<? super T> r0 = r2.f7655y     // Catch: java.lang.Throwable -> L24
                r1 = 0
                r2.f7655y = r1     // Catch: java.lang.Throwable -> L24
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L24
                if (r0 == 0) goto L23
                Nh.a r1 = r2.f15479e
                r1.offer(r0)
                r0 = 1
                r2.f15481g = r0
                boolean r0 = r2.t()
                if (r0 == 0) goto L1e
                Nh.a r0 = r2.f15479e
                Yh.a r1 = r2.f15478d
                Qd.b.f(r0, r1, r2, r2)
            L1e:
                zh.l$b r2 = r2.f7654x
                r2.dispose()
            L23:
                return
            L24:
                r0 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L24
                throw r0
        }

        @Override // zk.b
        public final void c(T r6) {
                r5 = this;
                monitor-enter(r5)
                U extends java.util.Collection<? super T> r0 = r5.f7655y     // Catch: java.lang.Throwable -> L7
                if (r0 != 0) goto L9
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L7
                return
            L7:
                r6 = move-exception
                goto L48
            L9:
                r0.add(r6)     // Catch: java.lang.Throwable -> L7
                int r6 = r0.size()     // Catch: java.lang.Throwable -> L7
                int r1 = r5.l     // Catch: java.lang.Throwable -> L7
                if (r6 >= r1) goto L16
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L7
                return
            L16:
                r6 = 0
                r5.f7655y = r6     // Catch: java.lang.Throwable -> L7
                long r1 = r5.f7649M     // Catch: java.lang.Throwable -> L7
                r3 = 1
                long r1 = r1 + r3
                r5.f7649M = r1     // Catch: java.lang.Throwable -> L7
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L7
                r5.u(r0, r5)
                Rh.b r6 = r5.f7651h     // Catch: java.lang.Throwable -> L3b
                r6.getClass()     // Catch: java.lang.Throwable -> L3b
                java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3b
                r6.<init>()     // Catch: java.lang.Throwable -> L3b
                monitor-enter(r5)
                r5.f7655y = r6     // Catch: java.lang.Throwable -> L38
                long r0 = r5.f7650Q     // Catch: java.lang.Throwable -> L38
                long r0 = r0 + r3
                r5.f7650Q = r0     // Catch: java.lang.Throwable -> L38
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
                return
            L38:
                r6 = move-exception
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
                throw r6
            L3b:
                r6 = move-exception
                Bh.b.j(r6)
                r5.cancel()
                Yh.a r5 = r5.f15478d
                r5.onError(r6)
                return
            L48:
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L7
                throw r6
        }

        @Override // zk.c
        public final void cancel() {
                r1 = this;
                boolean r0 = r1.f15480f
                if (r0 != 0) goto La
                r0 = 1
                r1.f15480f = r0
                r1.dispose()
            La:
                return
        }

        @Override // zk.b
        public final void d(zk.c r10) {
                r9 = this;
                Yh.a r1 = r9.f15478d
                zk.c r0 = r9.f7648L
                boolean r0 = Qh.g.n(r0, r10)
                if (r0 != 0) goto Lb
                return
            Lb:
                r9.f7648L = r10
                Rh.b r0 = r9.f7651h     // Catch: java.lang.Throwable -> L33
                r0.getClass()     // Catch: java.lang.Throwable -> L33
                java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L33
                r0.<init>()     // Catch: java.lang.Throwable -> L33
                r9.f7655y = r0
                r1.d(r9)
                java.util.concurrent.TimeUnit r8 = r9.f7653k
                zh.l$b r2 = r9.f7654x
                long r4 = r9.f7652j
                r6 = r4
                r3 = r9
                Ah.b r9 = r2.d(r3, r4, r6, r8)
                r3.f7647H = r9
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r10.s(r0)
                return
            L33:
                r0 = move-exception
                r3 = r9
                r9 = r0
                Bh.b.j(r9)
                zh.l$b r0 = r3.f7654x
                r0.dispose()
                r10.cancel()
                Qh.d.a(r9, r1)
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                monitor-enter(r1)
                r0 = 0
                r1.f7655y = r0     // Catch: java.lang.Throwable -> L10
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
                zk.c r0 = r1.f7648L
                r0.cancel()
                zh.l$b r1 = r1.f7654x
                r1.dispose()
                return
            L10:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
                throw r0
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                zh.l$b r0 = r0.f7654x
                boolean r0 = r0.e()
                return r0
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                monitor-enter(r1)
                r0 = 0
                r1.f7655y = r0     // Catch: java.lang.Throwable -> L10
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
                Yh.a r0 = r1.f15478d
                r0.onError(r2)
                zh.l$b r1 = r1.f7654x
                r1.dispose()
                return
            L10:
                r2 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
                throw r2
        }

        @Override // Ph.d
        public final void r(Yh.a r1, java.lang.Object r2) {
                r0 = this;
                java.util.Collection r2 = (java.util.Collection) r2
                r1.c(r2)
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r6 = this;
                Rh.b r0 = r6.f7651h     // Catch: java.lang.Throwable -> L25
                r0.getClass()     // Catch: java.lang.Throwable -> L25
                java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L25
                r0.<init>()     // Catch: java.lang.Throwable -> L25
                monitor-enter(r6)
                U extends java.util.Collection<? super T> r1 = r6.f7655y     // Catch: java.lang.Throwable -> L1f
                if (r1 == 0) goto L21
                long r2 = r6.f7649M     // Catch: java.lang.Throwable -> L1f
                long r4 = r6.f7650Q     // Catch: java.lang.Throwable -> L1f
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 == 0) goto L18
                goto L21
            L18:
                r6.f7655y = r0     // Catch: java.lang.Throwable -> L1f
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L1f
                r6.u(r1, r6)
                return
            L1f:
                r0 = move-exception
                goto L23
            L21:
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L1f
                return
            L23:
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L1f
                throw r0
            L25:
                r0 = move-exception
                Bh.b.j(r0)
                r6.cancel()
                Yh.a r6 = r6.f15478d
                r6.onError(r0)
                return
        }

        @Override // zk.c
        public final void s(long r2) {
                r1 = this;
                boolean r0 = Qh.g.g(r2)
                if (r0 == 0) goto Lb
                java.util.concurrent.atomic.AtomicLong r1 = r1.f15477c
                com.apple.android.music.library3.librarypin.q.d(r1, r2)
            Lb:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, U extends java.util.Collection<? super T>> extends Ph.d<T, U, U> implements zk.c, java.lang.Runnable, Ah.b {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReference<Ah.b> f7656H;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Rh.b f7657h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f7658j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final java.util.concurrent.TimeUnit f7659k;
        public final Oh.b l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public zk.c f7660x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public U f7661y;

        public b(Yh.a r2, Rh.b r3, long r4, java.util.concurrent.TimeUnit r6, Oh.b r7) {
                r1 = this;
                Nh.a r0 = new Nh.a
                r0.<init>()
                r1.<init>(r2, r0)
                java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
                r2.<init>()
                r1.f7656H = r2
                r1.f7657h = r3
                r1.f7658j = r4
                r1.f7659k = r6
                r1.l = r7
                return
        }

        @Override // zk.b
        public final void b() {
                r3 = this;
                java.util.concurrent.atomic.AtomicReference<Ah.b> r0 = r3.f7656H
                Eh.b.a(r0)
                monitor-enter(r3)
                U extends java.util.Collection<? super T> r0 = r3.f7661y     // Catch: java.lang.Throwable -> Lc
                if (r0 != 0) goto Le
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc
                return
            Lc:
                r0 = move-exception
                goto L28
            Le:
                r1 = 0
                r3.f7661y = r1     // Catch: java.lang.Throwable -> Lc
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc
                Nh.a r2 = r3.f15479e
                r2.offer(r0)
                r0 = 1
                r3.f15481g = r0
                boolean r0 = r3.t()
                if (r0 == 0) goto L27
                Nh.a r0 = r3.f15479e
                Yh.a r2 = r3.f15478d
                Qd.b.f(r0, r2, r1, r3)
            L27:
                return
            L28:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc
                throw r0
        }

        @Override // zk.b
        public final void c(T r2) {
                r1 = this;
                monitor-enter(r1)
                U extends java.util.Collection<? super T> r0 = r1.f7661y     // Catch: java.lang.Throwable -> L9
                if (r0 == 0) goto Lb
                r0.add(r2)     // Catch: java.lang.Throwable -> L9
                goto Lb
            L9:
                r2 = move-exception
                goto Ld
            Lb:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
                return
            Ld:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
                throw r2
        }

        @Override // zk.c
        public final void cancel() {
                r1 = this;
                r0 = 1
                r1.f15480f = r0
                zk.c r0 = r1.f7660x
                r0.cancel()
                java.util.concurrent.atomic.AtomicReference<Ah.b> r1 = r1.f7656H
                Eh.b.a(r1)
                return
        }

        @Override // zk.b
        public final void d(zk.c r10) {
                r9 = this;
                zk.c r0 = r9.f7660x
                boolean r0 = Qh.g.n(r0, r10)
                if (r0 == 0) goto L55
                r9.f7660x = r10
                Rh.b r0 = r9.f7657h     // Catch: java.lang.Throwable -> L47
                r0.getClass()     // Catch: java.lang.Throwable -> L47
                java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L47
                r0.<init>()     // Catch: java.lang.Throwable -> L47
                r9.f7661y = r0
                Yh.a r0 = r9.f15478d
                r0.d(r9)
                boolean r0 = r9.f15480f
                if (r0 != 0) goto L55
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r10.s(r0)
                Oh.b r2 = r9.l
                long r4 = r9.f7658j
                java.util.concurrent.TimeUnit r8 = r9.f7659k
                r6 = r4
                r3 = r9
                Ah.b r9 = r2.e(r3, r4, r6, r8)
                java.util.concurrent.atomic.AtomicReference<Ah.b> r10 = r3.f7656H
            L35:
                r0 = 0
                boolean r0 = r10.compareAndSet(r0, r9)
                if (r0 == 0) goto L3d
                goto L55
            L3d:
                java.lang.Object r0 = r10.get()
                if (r0 == 0) goto L35
                r9.dispose()
                return
            L47:
                r0 = move-exception
                r3 = r9
                r9 = r0
                Bh.b.j(r9)
                r3.cancel()
                Yh.a r10 = r3.f15478d
                Qh.d.a(r9, r10)
            L55:
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r0 = this;
                r0.cancel()
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r1 = this;
                java.util.concurrent.atomic.AtomicReference<Ah.b> r1 = r1.f7656H
                java.lang.Object r1 = r1.get()
                Eh.b r0 = Eh.b.DISPOSED
                if (r1 != r0) goto Lc
                r1 = 1
                return r1
            Lc:
                r1 = 0
                return r1
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                java.util.concurrent.atomic.AtomicReference<Ah.b> r0 = r1.f7656H
                Eh.b.a(r0)
                monitor-enter(r1)
                r0 = 0
                r1.f7661y = r0     // Catch: java.lang.Throwable -> L10
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
                Yh.a r1 = r1.f15478d
                r1.onError(r2)
                return
            L10:
                r2 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
                throw r2
        }

        @Override // Ph.d
        public final void r(Yh.a r1, java.lang.Object r2) {
                r0 = this;
                java.util.Collection r2 = (java.util.Collection) r2
                Yh.a r0 = r0.f15478d
                r0.c(r2)
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r7 = this;
                Rh.b r0 = r7.f7657h     // Catch: java.lang.Throwable -> L74
                r0.getClass()     // Catch: java.lang.Throwable -> L74
                java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L74
                r0.<init>()     // Catch: java.lang.Throwable -> L74
                monitor-enter(r7)
                U extends java.util.Collection<? super T> r1 = r7.f7661y     // Catch: java.lang.Throwable -> L11
                if (r1 != 0) goto L13
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L11
                return
            L11:
                r0 = move-exception
                goto L72
            L13:
                r7.f7661y = r0     // Catch: java.lang.Throwable -> L11
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L11
                java.util.concurrent.atomic.AtomicInteger r0 = r7.f15476b
                int r2 = r0.get()
                r3 = 0
                if (r2 != 0) goto L27
                r2 = 1
                boolean r0 = r0.compareAndSet(r3, r2)
                if (r0 == 0) goto L27
                r3 = r2
            L27:
                Yh.a r0 = r7.f15478d
                Nh.a r2 = r7.f15479e
                if (r3 == 0) goto L64
                java.util.concurrent.atomic.AtomicLong r3 = r7.f15477c
                long r3 = r3.get()
                r5 = 0
                int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r5 == 0) goto L56
                r7.r(r0, r1)
                r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L4c
                java.util.concurrent.atomic.AtomicLong r1 = r7.f15477c
                r3 = -1
                r1.addAndGet(r3)
            L4c:
                java.util.concurrent.atomic.AtomicInteger r1 = r7.f15476b
                r3 = -1
                int r1 = r1.addAndGet(r3)
                if (r1 != 0) goto L6e
                goto L6d
            L56:
                r7.cancel()
                Bh.c r7 = new Bh.c
                java.lang.String r1 = "Could not emit value due to lack of requests"
                r7.<init>(r1)
                r0.onError(r7)
                return
            L64:
                r2.offer(r1)
                boolean r1 = r7.t()
                if (r1 != 0) goto L6e
            L6d:
                return
            L6e:
                Qd.b.f(r2, r0, r7, r7)
                return
            L72:
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L11
                throw r0
            L74:
                r0 = move-exception
                Bh.b.j(r0)
                r7.cancel()
                Yh.a r7 = r7.f15478d
                r7.onError(r0)
                return
        }

        @Override // zk.c
        public final void s(long r2) {
                r1 = this;
                boolean r0 = Qh.g.g(r2)
                if (r0 == 0) goto Lb
                java.util.concurrent.atomic.AtomicLong r1 = r1.f15477c
                com.apple.android.music.library3.librarypin.q.d(r1, r2)
            Lb:
                return
        }
    }

    /* JADX INFO: renamed from: Ih.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC0069c<T, U extends java.util.Collection<? super T>> extends Ph.d<T, U, U> implements zk.c, java.lang.Runnable {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public zk.c f7662H;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Rh.b f7663h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f7664j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final long f7665k;
        public final java.util.concurrent.TimeUnit l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final zh.l.b f7666x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final java.util.LinkedList f7667y;

        /* JADX INFO: renamed from: Ih.c$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public final class a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final U f7668a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Ih.c.RunnableC0069c f7669b;

            public a(Ih.c.RunnableC0069c r1, U r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f7669b = r1
                    r0.f7668a = r2
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r3 = this;
                    Ih.c$c r0 = r3.f7669b
                    monitor-enter(r0)
                    Ih.c$c r1 = r3.f7669b     // Catch: java.lang.Throwable -> L17
                    java.util.LinkedList r1 = r1.f7667y     // Catch: java.lang.Throwable -> L17
                    U extends java.util.Collection<? super T> r2 = r3.f7668a     // Catch: java.lang.Throwable -> L17
                    r1.remove(r2)     // Catch: java.lang.Throwable -> L17
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
                    Ih.c$c r0 = r3.f7669b
                    U extends java.util.Collection<? super T> r3 = r3.f7668a
                    zh.l$b r1 = r0.f7666x
                    r0.u(r3, r1)
                    return
                L17:
                    r3 = move-exception
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
                    throw r3
            }
        }

        public RunnableC0069c(Yh.a r2, Rh.b r3, long r4, long r6, java.util.concurrent.TimeUnit r8, zh.l.b r9) {
                r1 = this;
                Nh.a r0 = new Nh.a
                r0.<init>()
                r1.<init>(r2, r0)
                r1.f7663h = r3
                r1.f7664j = r4
                r1.f7665k = r6
                r1.l = r8
                r1.f7666x = r9
                java.util.LinkedList r2 = new java.util.LinkedList
                r2.<init>()
                r1.f7667y = r2
                return
        }

        @Override // zk.b
        public final void b() {
                r3 = this;
                monitor-enter(r3)
                java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L37
                java.util.LinkedList r1 = r3.f7667y     // Catch: java.lang.Throwable -> L37
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L37
                java.util.LinkedList r1 = r3.f7667y     // Catch: java.lang.Throwable -> L37
                r1.clear()     // Catch: java.lang.Throwable -> L37
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L37
                java.util.Iterator r0 = r0.iterator()
            L12:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L24
                java.lang.Object r1 = r0.next()
                java.util.Collection r1 = (java.util.Collection) r1
                Nh.a r2 = r3.f15479e
                r2.offer(r1)
                goto L12
            L24:
                r0 = 1
                r3.f15481g = r0
                boolean r0 = r3.t()
                if (r0 == 0) goto L36
                Nh.a r0 = r3.f15479e
                Yh.a r1 = r3.f15478d
                zh.l$b r2 = r3.f7666x
                Qd.b.f(r0, r1, r2, r3)
            L36:
                return
            L37:
                r0 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L37
                throw r0
        }

        @Override // zk.b
        public final void c(T r3) {
                r2 = this;
                monitor-enter(r2)
                java.util.LinkedList r0 = r2.f7667y     // Catch: java.lang.Throwable -> L17
                java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L17
            L7:
                boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L17
                if (r1 == 0) goto L19
                java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L17
                java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L17
                r1.add(r3)     // Catch: java.lang.Throwable -> L17
                goto L7
            L17:
                r3 = move-exception
                goto L1b
            L19:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
                return
            L1b:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
                throw r3
        }

        @Override // zk.c
        public final void cancel() {
                r1 = this;
                r0 = 1
                r1.f15480f = r0
                zk.c r0 = r1.f7662H
                r0.cancel()
                zh.l$b r0 = r1.f7666x
                r0.dispose()
                monitor-enter(r1)
                java.util.LinkedList r0 = r1.f7667y     // Catch: java.lang.Throwable -> L15
                r0.clear()     // Catch: java.lang.Throwable -> L15
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
                return
            L15:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
                throw r0
        }

        @Override // zk.b
        public final void d(zk.c r12) {
                r11 = this;
                zh.l$b r1 = r11.f7666x
                Yh.a r2 = r11.f15478d
                zk.c r0 = r11.f7662H
                boolean r0 = Qh.g.n(r0, r12)
                if (r0 != 0) goto Ld
                return
            Ld:
                r11.f7662H = r12
                Rh.b r0 = r11.f7663h     // Catch: java.lang.Throwable -> L41
                r0.getClass()     // Catch: java.lang.Throwable -> L41
                java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L41
                r0.<init>()     // Catch: java.lang.Throwable -> L41
                java.util.LinkedList r3 = r11.f7667y
                r3.add(r0)
                r2.d(r11)
                r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r12.s(r2)
                java.util.concurrent.TimeUnit r10 = r11.l
                zh.l$b r4 = r11.f7666x
                long r6 = r11.f7665k
                r8 = r6
                r5 = r11
                r4.d(r5, r6, r8, r10)
                Ih.c$c$a r11 = new Ih.c$c$a
                r11.<init>(r5, r0)
                long r2 = r5.f7664j
                java.util.concurrent.TimeUnit r12 = r5.l
                r1.c(r11, r2, r12)
                return
            L41:
                r0 = move-exception
                r11 = r0
                Bh.b.j(r11)
                r1.dispose()
                r12.cancel()
                Qh.d.a(r11, r2)
                return
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                r0 = 1
                r1.f15481g = r0
                zh.l$b r0 = r1.f7666x
                r0.dispose()
                monitor-enter(r1)
                java.util.LinkedList r0 = r1.f7667y     // Catch: java.lang.Throwable -> L15
                r0.clear()     // Catch: java.lang.Throwable -> L15
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
                Yh.a r1 = r1.f15478d
                r1.onError(r2)
                return
            L15:
                r2 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
                throw r2
        }

        @Override // Ph.d
        public final void r(Yh.a r1, java.lang.Object r2) {
                r0 = this;
                java.util.Collection r2 = (java.util.Collection) r2
                r1.c(r2)
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r5 = this;
                boolean r0 = r5.f15480f
                if (r0 == 0) goto L5
                return
            L5:
                Rh.b r0 = r5.f7663h     // Catch: java.lang.Throwable -> L2f
                r0.getClass()     // Catch: java.lang.Throwable -> L2f
                java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2f
                r0.<init>()     // Catch: java.lang.Throwable -> L2f
                monitor-enter(r5)
                boolean r1 = r5.f15480f     // Catch: java.lang.Throwable -> L16
                if (r1 == 0) goto L18
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L16
                return
            L16:
                r0 = move-exception
                goto L2d
            L18:
                java.util.LinkedList r1 = r5.f7667y     // Catch: java.lang.Throwable -> L16
                r1.add(r0)     // Catch: java.lang.Throwable -> L16
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L16
                zh.l$b r1 = r5.f7666x
                Ih.c$c$a r2 = new Ih.c$c$a
                r2.<init>(r5, r0)
                long r3 = r5.f7664j
                java.util.concurrent.TimeUnit r5 = r5.l
                r1.c(r2, r3, r5)
                return
            L2d:
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L16
                throw r0
            L2f:
                r0 = move-exception
                Bh.b.j(r0)
                r5.cancel()
                Yh.a r5 = r5.f15478d
                r5.onError(r0)
                return
        }

        @Override // zk.c
        public final void s(long r2) {
                r1 = this;
                boolean r0 = Qh.g.g(r2)
                if (r0 == 0) goto Lb
                java.util.concurrent.atomic.AtomicLong r1 = r1.f15477c
                com.apple.android.music.library3.librarypin.q.d(r1, r2)
            Lb:
                return
        }
    }

    public c(p522zh.c r2, long r3, long r5, Oh.b r7, Rh.b r8) {
            r1 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            r1.<init>(r2)
            r1.f7641c = r3
            r1.f7642d = r5
            r1.f7643e = r0
            r1.f7644f = r7
            r1.f7645g = r8
            r2 = 2147483647(0x7fffffff, float:NaN)
            r1.f7646h = r2
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            long r3 = r0.f7641c
            long r5 = r0.f7642d
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            zh.c<T> r7 = r0.f7640b
            if (r2 != 0) goto L2d
            int r2 = r0.f7646h
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r5) goto L2d
            Ih.c$b r2 = new Ih.c$b
            Yh.a r5 = new Yh.a
            r5.<init>(r1)
            Oh.b r6 = r0.f7644f
            r1 = r2
            Rh.b r2 = r0.f7645g
            r8 = r1
            r1 = r5
            java.util.concurrent.TimeUnit r5 = r0.f7643e
            r0 = r8
            r0.<init>(r1, r2, r3, r5, r6)
            r7.g(r0)
            return
        L2d:
            Oh.b r2 = r0.f7644f
            zh.l$b r15 = r2.b()
            long r11 = r0.f7641c
            long r13 = r0.f7642d
            int r2 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r2 != 0) goto L4f
            Ih.c$a r8 = new Ih.c$a
            Yh.a r9 = new Yh.a
            r9.<init>(r1)
            Rh.b r10 = r0.f7645g
            java.util.concurrent.TimeUnit r13 = r0.f7643e
            int r14 = r0.f7646h
            r8.<init>(r9, r10, r11, r13, r14, r15)
            r7.g(r8)
            return
        L4f:
            Ih.c$c r8 = new Ih.c$c
            Yh.a r9 = new Yh.a
            r9.<init>(r1)
            Rh.b r10 = r0.f7645g
            java.util.concurrent.TimeUnit r0 = r0.f7643e
            r16 = r15
            r15 = r0
            r8.<init>(r9, r10, r11, r13, r15, r16)
            r7.g(r8)
            return
    }
}
