package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n<T> extends Ih.b<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p522zh.l f7757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7758d;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T> extends Qh.a<T> implements p522zh.f<T>, java.lang.Runnable {
        private static final long serialVersionUID = -8241002408341274697L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final zh.l.b f7759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f7760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f7761c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicLong f7762d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public zk.c f7763e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Th.g<T> f7764f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f7765g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f7766h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public java.lang.Throwable f7767j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f7768k;
        public long l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f7769x;

        public a(zh.l.b r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f7759a = r1
                r0.f7760b = r2
                java.util.concurrent.atomic.AtomicLong r1 = new java.util.concurrent.atomic.AtomicLong
                r1.<init>()
                r0.f7762d = r1
                int r1 = r2 >> 2
                int r2 = r2 - r1
                r0.f7761c = r2
                return
        }

        @Override // zk.b
        public final void b() {
                r1 = this;
                boolean r0 = r1.f7766h
                if (r0 != 0) goto La
                r0 = 1
                r1.f7766h = r0
                r1.k()
            La:
                return
        }

        @Override // zk.b
        public final void c(T r3) {
                r2 = this;
                boolean r0 = r2.f7766h
                if (r0 == 0) goto L5
                return
            L5:
                int r0 = r2.f7768k
                r1 = 2
                if (r0 != r1) goto Le
                r2.k()
                return
            Le:
                Th.g<T> r0 = r2.f7764f
                boolean r3 = r0.offer(r3)
                if (r3 != 0) goto L25
                zk.c r3 = r2.f7763e
                r3.cancel()
                Bh.f r3 = new Bh.f
                r3.<init>()
                r2.f7767j = r3
                r3 = 1
                r2.f7766h = r3
            L25:
                r2.k()
                return
        }

        @Override // zk.c
        public final void cancel() {
                r1 = this;
                boolean r0 = r1.f7765g
                if (r0 == 0) goto L5
                goto L21
            L5:
                r0 = 1
                r1.f7765g = r0
                zk.c r0 = r1.f7763e
                r0.cancel()
                zh.l$b r0 = r1.f7759a
                r0.dispose()
                boolean r0 = r1.f7769x
                if (r0 != 0) goto L21
                int r0 = r1.getAndIncrement()
                if (r0 != 0) goto L21
                Th.g<T> r1 = r1.f7764f
                r1.clear()
            L21:
                return
        }

        @Override // Th.g
        public final void clear() {
                r0 = this;
                Th.g<T> r0 = r0.f7764f
                r0.clear()
                return
        }

        public final boolean e(boolean r3, boolean r4, zk.b<?> r5) {
                r2 = this;
                boolean r0 = r2.f7765g
                r1 = 1
                if (r0 == 0) goto L9
                r2.clear()
                return r1
            L9:
                if (r3 == 0) goto L2a
                java.lang.Throwable r3 = r2.f7767j
                if (r3 == 0) goto L1d
                r2.f7765g = r1
                r2.clear()
                r5.onError(r3)
                zh.l$b r2 = r2.f7759a
                r2.dispose()
                return r1
            L1d:
                if (r4 == 0) goto L2a
                r2.f7765g = r1
                r5.b()
                zh.l$b r2 = r2.f7759a
                r2.dispose()
                return r1
            L2a:
                r2 = 0
                return r2
        }

        @Override // Th.c
        public final int g(int r1) {
                r0 = this;
                r1 = 1
                r0.f7769x = r1
                r0 = 2
                return r0
        }

        public abstract void h();

        public abstract void i();

        @Override // Th.g
        public final boolean isEmpty() {
                r0 = this;
                Th.g<T> r0 = r0.f7764f
                boolean r0 = r0.isEmpty()
                return r0
        }

        public abstract void j();

        public final void k() {
                r1 = this;
                int r0 = r1.getAndIncrement()
                if (r0 == 0) goto L7
                return
            L7:
                zh.l$b r0 = r1.f7759a
                r0.b(r1)
                return
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.f7766h
                if (r0 == 0) goto L8
                Vh.a.a(r2)
                return
            L8:
                r1.f7767j = r2
                r2 = 1
                r1.f7766h = r2
                r1.k()
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                boolean r0 = r2.f7769x
                if (r0 == 0) goto L8
                r2.i()
                return
            L8:
                int r0 = r2.f7768k
                r1 = 1
                if (r0 != r1) goto L11
                r2.j()
                return
            L11:
                r2.h()
                return
        }

        @Override // zk.c
        public final void s(long r2) {
                r1 = this;
                boolean r0 = Qh.g.g(r2)
                if (r0 == 0) goto Le
                java.util.concurrent.atomic.AtomicLong r0 = r1.f7762d
                com.apple.android.music.library3.librarypin.q.d(r0, r2)
                r1.k()
            Le:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends Ih.n.a<T> {
        private static final long serialVersionUID = 644624475404284533L;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public long f7770H;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final Th.a<? super T> f7771y;

        public b(Th.a r1, zh.l.b r2, int r3) {
                r0 = this;
                r0.<init>(r2, r3)
                r0.f7771y = r1
                return
        }

        @Override // zk.b
        public final void d(zk.c r4) {
                r3 = this;
                zk.c r0 = r3.f7763e
                boolean r0 = Qh.g.n(r0, r4)
                if (r0 == 0) goto L4c
                r3.f7763e = r4
                boolean r0 = r4 instanceof Th.d
                if (r0 == 0) goto L38
                r0 = r4
                Th.d r0 = (Th.d) r0
                r1 = 7
                int r1 = r0.g(r1)
                r2 = 1
                if (r1 != r2) goto L25
                r3.f7768k = r2
                r3.f7764f = r0
                r3.f7766h = r2
                Th.a<? super T> r4 = r3.f7771y
                r4.d(r3)
                return
            L25:
                r2 = 2
                if (r1 != r2) goto L38
                r3.f7768k = r2
                r3.f7764f = r0
                Th.a<? super T> r0 = r3.f7771y
                r0.d(r3)
                int r3 = r3.f7760b
                long r0 = (long) r3
                r4.s(r0)
                return
            L38:
                Th.h r0 = new Th.h
                int r1 = r3.f7760b
                r0.<init>(r1)
                r3.f7764f = r0
                Th.a<? super T> r0 = r3.f7771y
                r0.d(r3)
                int r3 = r3.f7760b
                long r0 = (long) r3
                r4.s(r0)
            L4c:
                return
        }

        @Override // Ih.n.a
        public final void h() {
                r14 = this;
                Th.a<? super T> r0 = r14.f7771y
                Th.g<T> r1 = r14.f7764f
                long r2 = r14.l
                long r4 = r14.f7770H
                r6 = 1
                r7 = r6
            La:
                java.util.concurrent.atomic.AtomicLong r8 = r14.f7762d
                long r8 = r8.get()
            L10:
                int r10 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r10 == 0) goto L59
                boolean r11 = r14.f7766h
                java.lang.Object r12 = r1.poll()     // Catch: java.lang.Throwable -> L42
                if (r12 != 0) goto L1e
                r13 = r6
                goto L1f
            L1e:
                r13 = 0
            L1f:
                boolean r11 = r14.e(r11, r13, r0)
                if (r11 == 0) goto L26
                goto L73
            L26:
                if (r13 == 0) goto L29
                goto L59
            L29:
                boolean r10 = r0.f(r12)
                r11 = 1
                if (r10 == 0) goto L32
                long r2 = r2 + r11
            L32:
                long r4 = r4 + r11
                int r10 = r14.f7761c
                long r10 = (long) r10
                int r10 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
                if (r10 != 0) goto L10
                zk.c r10 = r14.f7763e
                r10.s(r4)
                r4 = 0
                goto L10
            L42:
                r2 = move-exception
                Bh.b.j(r2)
                r14.f7765g = r6
                zk.c r3 = r14.f7763e
                r3.cancel()
                r1.clear()
                r0.onError(r2)
                zh.l$b r14 = r14.f7759a
                r14.dispose()
                return
            L59:
                if (r10 != 0) goto L68
                boolean r8 = r14.f7766h
                boolean r9 = r1.isEmpty()
                boolean r8 = r14.e(r8, r9, r0)
                if (r8 == 0) goto L68
                goto L73
            L68:
                r14.l = r2
                r14.f7770H = r4
                int r7 = -r7
                int r7 = r14.addAndGet(r7)
                if (r7 != 0) goto La
            L73:
                return
        }

        @Override // Ih.n.a
        public final void i() {
                r5 = this;
                r0 = 1
                r1 = r0
            L2:
                boolean r2 = r5.f7765g
                if (r2 == 0) goto L7
                goto L2f
            L7:
                boolean r2 = r5.f7766h
                Th.a<? super T> r3 = r5.f7771y
                r4 = 0
                r3.c(r4)
                if (r2 == 0) goto L28
                r5.f7765g = r0
                java.lang.Throwable r0 = r5.f7767j
                if (r0 == 0) goto L1d
                Th.a<? super T> r1 = r5.f7771y
                r1.onError(r0)
                goto L22
            L1d:
                Th.a<? super T> r0 = r5.f7771y
                r0.b()
            L22:
                zh.l$b r5 = r5.f7759a
                r5.dispose()
                return
            L28:
                int r1 = -r1
                int r1 = r5.addAndGet(r1)
                if (r1 != 0) goto L2
            L2f:
                return
        }

        @Override // Ih.n.a
        public final void j() {
                r10 = this;
                Th.a<? super T> r0 = r10.f7771y
                Th.g<T> r1 = r10.f7764f
                long r2 = r10.l
                r4 = 1
                r5 = r4
            L8:
                java.util.concurrent.atomic.AtomicLong r6 = r10.f7762d
                long r6 = r6.get()
            Le:
                int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r8 == 0) goto L46
                java.lang.Object r8 = r1.poll()     // Catch: java.lang.Throwable -> L32
                boolean r9 = r10.f7765g
                if (r9 == 0) goto L1b
                goto L65
            L1b:
                if (r8 != 0) goto L28
                r10.f7765g = r4
                r0.b()
                zh.l$b r10 = r10.f7759a
                r10.dispose()
                return
            L28:
                boolean r8 = r0.f(r8)
                if (r8 == 0) goto Le
                r8 = 1
                long r2 = r2 + r8
                goto Le
            L32:
                r1 = move-exception
                Bh.b.j(r1)
                r10.f7765g = r4
                zk.c r2 = r10.f7763e
                r2.cancel()
                r0.onError(r1)
                zh.l$b r10 = r10.f7759a
                r10.dispose()
                return
            L46:
                boolean r6 = r10.f7765g
                if (r6 == 0) goto L4b
                goto L65
            L4b:
                boolean r6 = r1.isEmpty()
                if (r6 == 0) goto L5c
                r10.f7765g = r4
                r0.b()
                zh.l$b r10 = r10.f7759a
                r10.dispose()
                return
            L5c:
                r10.l = r2
                int r5 = -r5
                int r5 = r10.addAndGet(r5)
                if (r5 != 0) goto L8
            L65:
                return
        }

        @Override // Th.g
        public final T poll() throws java.lang.Throwable {
                r5 = this;
                Th.g<T> r0 = r5.f7764f
                java.lang.Object r0 = r0.poll()
                if (r0 == 0) goto L25
                int r1 = r5.f7768k
                r2 = 1
                if (r1 == r2) goto L25
                long r1 = r5.f7770H
                r3 = 1
                long r1 = r1 + r3
                int r3 = r5.f7761c
                long r3 = (long) r3
                int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r3 != 0) goto L23
                r3 = 0
                r5.f7770H = r3
                zk.c r5 = r5.f7763e
                r5.s(r1)
                return r0
            L23:
                r5.f7770H = r1
            L25:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends Ih.n.a<T> {
        private static final long serialVersionUID = -4547113800637756442L;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final p522zh.f f7772y;

        public c(p522zh.f r1, zh.l.b r2, int r3) {
                r0 = this;
                r0.<init>(r2, r3)
                r0.f7772y = r1
                return
        }

        @Override // zk.b
        public final void d(zk.c r4) {
                r3 = this;
                zk.c r0 = r3.f7763e
                boolean r0 = Qh.g.n(r0, r4)
                if (r0 == 0) goto L4c
                r3.f7763e = r4
                boolean r0 = r4 instanceof Th.d
                if (r0 == 0) goto L38
                r0 = r4
                Th.d r0 = (Th.d) r0
                r1 = 7
                int r1 = r0.g(r1)
                r2 = 1
                if (r1 != r2) goto L25
                r3.f7768k = r2
                r3.f7764f = r0
                r3.f7766h = r2
                zh.f r4 = r3.f7772y
                r4.d(r3)
                return
            L25:
                r2 = 2
                if (r1 != r2) goto L38
                r3.f7768k = r2
                r3.f7764f = r0
                zh.f r0 = r3.f7772y
                r0.d(r3)
                int r3 = r3.f7760b
                long r0 = (long) r3
                r4.s(r0)
                return
            L38:
                Th.h r0 = new Th.h
                int r1 = r3.f7760b
                r0.<init>(r1)
                r3.f7764f = r0
                zh.f r0 = r3.f7772y
                r0.d(r3)
                int r3 = r3.f7760b
                long r0 = (long) r3
                r4.s(r0)
            L4c:
                return
        }

        @Override // Ih.n.a
        public final void h() {
                r12 = this;
                zh.f r0 = r12.f7772y
                Th.g<T> r1 = r12.f7764f
                long r2 = r12.l
                r4 = 1
                r5 = r4
            L8:
                java.util.concurrent.atomic.AtomicLong r6 = r12.f7762d
                long r6 = r6.get()
            Le:
                int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r8 == 0) goto L63
                boolean r9 = r12.f7766h
                java.lang.Object r10 = r1.poll()     // Catch: java.lang.Throwable -> L4c
                if (r10 != 0) goto L1c
                r11 = r4
                goto L1d
            L1c:
                r11 = 0
            L1d:
                boolean r9 = r12.e(r9, r11, r0)
                if (r9 == 0) goto L24
                goto L81
            L24:
                if (r11 == 0) goto L27
                goto L63
            L27:
                r0.c(r10)
                r8 = 1
                long r2 = r2 + r8
                int r8 = r12.f7761c
                long r8 = (long) r8
                int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r8 != 0) goto Le
                r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r8 == 0) goto L44
                java.util.concurrent.atomic.AtomicLong r6 = r12.f7762d
                long r7 = -r2
                long r6 = r6.addAndGet(r7)
            L44:
                zk.c r8 = r12.f7763e
                r8.s(r2)
                r2 = 0
                goto Le
            L4c:
                r2 = move-exception
                Bh.b.j(r2)
                r12.f7765g = r4
                zk.c r3 = r12.f7763e
                r3.cancel()
                r1.clear()
                r0.onError(r2)
                zh.l$b r12 = r12.f7759a
                r12.dispose()
                return
            L63:
                if (r8 != 0) goto L72
                boolean r6 = r12.f7766h
                boolean r7 = r1.isEmpty()
                boolean r6 = r12.e(r6, r7, r0)
                if (r6 == 0) goto L72
                goto L81
            L72:
                int r6 = r12.get()
                if (r5 != r6) goto L82
                r12.l = r2
                int r5 = -r5
                int r5 = r12.addAndGet(r5)
                if (r5 != 0) goto L8
            L81:
                return
            L82:
                r5 = r6
                goto L8
        }

        @Override // Ih.n.a
        public final void i() {
                r5 = this;
                r0 = 1
                r1 = r0
            L2:
                boolean r2 = r5.f7765g
                if (r2 == 0) goto L7
                goto L2f
            L7:
                boolean r2 = r5.f7766h
                zh.f r3 = r5.f7772y
                r4 = 0
                r3.c(r4)
                if (r2 == 0) goto L28
                r5.f7765g = r0
                java.lang.Throwable r0 = r5.f7767j
                if (r0 == 0) goto L1d
                zh.f r1 = r5.f7772y
                r1.onError(r0)
                goto L22
            L1d:
                zh.f r0 = r5.f7772y
                r0.b()
            L22:
                zh.l$b r5 = r5.f7759a
                r5.dispose()
                return
            L28:
                int r1 = -r1
                int r1 = r5.addAndGet(r1)
                if (r1 != 0) goto L2
            L2f:
                return
        }

        @Override // Ih.n.a
        public final void j() {
                r10 = this;
                zh.f r0 = r10.f7772y
                Th.g<T> r1 = r10.f7764f
                long r2 = r10.l
                r4 = 1
                r5 = r4
            L8:
                java.util.concurrent.atomic.AtomicLong r6 = r10.f7762d
                long r6 = r6.get()
            Le:
                int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r8 == 0) goto L43
                java.lang.Object r8 = r1.poll()     // Catch: java.lang.Throwable -> L2f
                boolean r9 = r10.f7765g
                if (r9 == 0) goto L1b
                goto L62
            L1b:
                if (r8 != 0) goto L28
                r10.f7765g = r4
                r0.b()
                zh.l$b r10 = r10.f7759a
                r10.dispose()
                return
            L28:
                r0.c(r8)
                r8 = 1
                long r2 = r2 + r8
                goto Le
            L2f:
                r1 = move-exception
                Bh.b.j(r1)
                r10.f7765g = r4
                zk.c r2 = r10.f7763e
                r2.cancel()
                r0.onError(r1)
                zh.l$b r10 = r10.f7759a
                r10.dispose()
                return
            L43:
                boolean r6 = r10.f7765g
                if (r6 == 0) goto L48
                goto L62
            L48:
                boolean r6 = r1.isEmpty()
                if (r6 == 0) goto L59
                r10.f7765g = r4
                r0.b()
                zh.l$b r10 = r10.f7759a
                r10.dispose()
                return
            L59:
                r10.l = r2
                int r5 = -r5
                int r5 = r10.addAndGet(r5)
                if (r5 != 0) goto L8
            L62:
                return
        }

        @Override // Th.g
        public final T poll() throws java.lang.Throwable {
                r5 = this;
                Th.g<T> r0 = r5.f7764f
                java.lang.Object r0 = r0.poll()
                if (r0 == 0) goto L25
                int r1 = r5.f7768k
                r2 = 1
                if (r1 == r2) goto L25
                long r1 = r5.l
                r3 = 1
                long r1 = r1 + r3
                int r3 = r5.f7761c
                long r3 = (long) r3
                int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r3 != 0) goto L23
                r3 = 0
                r5.l = r3
                zk.c r5 = r5.f7763e
                r5.s(r1)
                return r0
            L23:
                r5.l = r1
            L25:
                return r0
        }
    }

    public n(p522zh.c r1, p522zh.l r2, int r3) {
            r0 = this;
            r0.<init>(r1)
            r0.f7757c = r2
            r0.f7758d = r3
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r4) {
            r3 = this;
            zh.l r0 = r3.f7757c
            zh.l$b r0 = r0.b()
            boolean r1 = r4 instanceof Th.a
            int r2 = r3.f7758d
            zh.c<T> r3 = r3.f7640b
            if (r1 == 0) goto L19
            Ih.n$b r1 = new Ih.n$b
            Th.a r4 = (Th.a) r4
            r1.<init>(r4, r0, r2)
            r3.g(r1)
            return
        L19:
            Ih.n$c r1 = new Ih.n$c
            r1.<init>(r4, r0, r2)
            r3.g(r1)
            return
    }
}
