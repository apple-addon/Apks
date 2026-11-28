package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends p522zh.c<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p522zh.e<T> f7685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p522zh.a f7686c;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7687a = null;

        static {
                zh.a[] r0 = p522zh.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Ih.e.a.f7687a = r0
                zh.a r1 = p522zh.a.MISSING     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = Ih.e.a.f7687a     // Catch: java.lang.NoSuchFieldError -> L1d
                zh.a r1 = p522zh.a.ERROR     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = Ih.e.a.f7687a     // Catch: java.lang.NoSuchFieldError -> L28
                zh.a r1 = p522zh.a.DROP     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = Ih.e.a.f7687a     // Catch: java.lang.NoSuchFieldError -> L33
                zh.a r1 = p522zh.a.LATEST     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<T> extends java.util.concurrent.atomic.AtomicLong implements p522zh.d<T>, zk.c {
        private static final long serialVersionUID = 7326289992464377023L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.f f7688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Eh.e f7689b;

        public b(p522zh.f r1) {
                r0 = this;
                r0.<init>()
                r0.f7688a = r1
                Eh.e r1 = new Eh.e
                r1.<init>()
                r0.f7689b = r1
                return
        }

        public final void a() {
                r2 = this;
                Eh.e r0 = r2.f7689b
                boolean r1 = r0.e()
                if (r1 == 0) goto L9
                return
            L9:
                zh.f r2 = r2.f7688a     // Catch: java.lang.Throwable -> L12
                r2.b()     // Catch: java.lang.Throwable -> L12
                Eh.b.a(r0)
                return
            L12:
                r2 = move-exception
                Eh.b.a(r0)
                throw r2
        }

        @Override // p522zh.b
        public void b() {
                r0 = this;
                r0.a()
                return
        }

        @Override // zk.c
        public final void cancel() {
                r1 = this;
                Eh.e r0 = r1.f7689b
                r0.getClass()
                Eh.b.a(r0)
                r1.g()
                return
        }

        public final boolean d(java.lang.Throwable r3) {
                r2 = this;
                Eh.e r0 = r2.f7689b
                boolean r1 = r0.e()
                if (r1 == 0) goto La
                r2 = 0
                return r2
            La:
                zh.f r2 = r2.f7688a     // Catch: java.lang.Throwable -> L14
                r2.onError(r3)     // Catch: java.lang.Throwable -> L14
                Eh.b.a(r0)
                r2 = 1
                return r2
            L14:
                r2 = move-exception
                Eh.b.a(r0)
                throw r2
        }

        public final void e(java.lang.Throwable r1) {
                r0 = this;
                boolean r0 = r0.h(r1)
                if (r0 != 0) goto L9
                Vh.a.a(r1)
            L9:
                return
        }

        public void f() {
                r0 = this;
                return
        }

        public void g() {
                r0 = this;
                return
        }

        public boolean h(java.lang.Throwable r1) {
                r0 = this;
                boolean r0 = r0.d(r1)
                return r0
        }

        @Override // zk.c
        public final void s(long r2) {
                r1 = this;
                boolean r0 = Qh.g.g(r2)
                if (r0 == 0) goto Lc
                com.apple.android.music.library3.librarypin.q.d(r1, r2)
                r1.f()
            Lc:
                return
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public final java.lang.String toString() {
                r3 = this;
                java.lang.Class r0 = r3.getClass()
                java.lang.String r0 = r0.getSimpleName()
                java.lang.String r3 = super.toString()
                java.lang.String r1 = "{"
                java.lang.String r2 = "}"
                java.lang.String r3 = I3.C1283d.d(r0, r1, r3, r2)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends Ih.e.b<T> {
        private static final long serialVersionUID = 2427151001689639875L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Th.i<T> f7690c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.Throwable f7691d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f7692e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicInteger f7693f;

        public c(p522zh.f r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                Th.i r1 = new Th.i
                r1.<init>(r2)
                r0.f7690c = r1
                java.util.concurrent.atomic.AtomicInteger r1 = new java.util.concurrent.atomic.AtomicInteger
                r1.<init>()
                r0.f7693f = r1
                return
        }

        @Override // Ih.e.b, p522zh.b
        public final void b() {
                r1 = this;
                r0 = 1
                r1.f7692e = r0
                r1.i()
                return
        }

        @Override // p522zh.b
        public final void c(T r2) {
                r1 = this;
                boolean r0 = r1.f7692e
                if (r0 != 0) goto L21
                Eh.e r0 = r1.f7689b
                boolean r0 = r0.e()
                if (r0 == 0) goto Ld
                goto L21
            Ld:
                if (r2 != 0) goto L19
                java.lang.String r2 = "onNext called with a null value."
                java.lang.NullPointerException r2 = Rh.f.a(r2)
                r1.e(r2)
                return
            L19:
                Th.i<T> r0 = r1.f7690c
                r0.offer(r2)
                r1.i()
            L21:
                return
        }

        @Override // Ih.e.b
        public final void f() {
                r0 = this;
                r0.i()
                return
        }

        @Override // Ih.e.b
        public final void g() {
                r1 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r1.f7693f
                int r0 = r0.getAndIncrement()
                if (r0 != 0) goto Ld
                Th.i<T> r1 = r1.f7690c
                r1.clear()
            Ld:
                return
        }

        @Override // Ih.e.b
        public final boolean h(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.f7692e
                if (r0 != 0) goto L16
                Eh.e r0 = r1.f7689b
                boolean r0 = r0.e()
                if (r0 == 0) goto Ld
                goto L16
            Ld:
                r1.f7691d = r2
                r2 = 1
                r1.f7692e = r2
                r1.i()
                return r2
            L16:
                r1 = 0
                return r1
        }

        public final void i() {
                r14 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r14.f7693f
                int r0 = r0.getAndIncrement()
                if (r0 == 0) goto La
                goto L80
            La:
                zh.f r0 = r14.f7688a
                Th.i<T> r1 = r14.f7690c
                r2 = 1
                r3 = r2
            L10:
                long r4 = r14.get()
                r6 = 0
                r8 = r6
            L17:
                int r10 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r10 == 0) goto L4c
                Eh.e r11 = r14.f7689b
                boolean r11 = r11.e()
                if (r11 == 0) goto L27
                r1.clear()
                return
            L27:
                boolean r11 = r14.f7692e
                java.lang.Object r12 = r1.poll()
                if (r12 != 0) goto L31
                r13 = r2
                goto L32
            L31:
                r13 = 0
            L32:
                if (r11 == 0) goto L42
                if (r13 == 0) goto L42
                java.lang.Throwable r0 = r14.f7691d
                if (r0 == 0) goto L3e
                r14.d(r0)
                return
            L3e:
                r14.a()
                return
            L42:
                if (r13 == 0) goto L45
                goto L4c
            L45:
                r0.c(r12)
                r10 = 1
                long r8 = r8 + r10
                goto L17
            L4c:
                if (r10 != 0) goto L70
                Eh.e r4 = r14.f7689b
                boolean r4 = r4.e()
                if (r4 == 0) goto L5a
                r1.clear()
                return
            L5a:
                boolean r4 = r14.f7692e
                boolean r5 = r1.isEmpty()
                if (r4 == 0) goto L70
                if (r5 == 0) goto L70
                java.lang.Throwable r0 = r14.f7691d
                if (r0 == 0) goto L6c
                r14.d(r0)
                return
            L6c:
                r14.a()
                return
            L70:
                int r4 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r4 == 0) goto L77
                com.apple.android.music.library3.librarypin.q.m(r14, r8)
            L77:
                java.util.concurrent.atomic.AtomicInteger r4 = r14.f7693f
                int r3 = -r3
                int r3 = r4.addAndGet(r3)
                if (r3 != 0) goto L10
            L80:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends Ih.e.h<T> {
        private static final long serialVersionUID = 8360058422307496563L;

        @Override // Ih.e.h
        public final void i() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: renamed from: Ih.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0070e<T> extends Ih.e.h<T> {
        private static final long serialVersionUID = 338953216916120960L;

        @Override // Ih.e.h
        public final void i() {
                r2 = this;
                Bh.c r0 = new Bh.c
                java.lang.String r1 = "create: Could not emit value due to lack of requests"
                r0.<init>(r1)
                r2.e(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<T> extends Ih.e.b<T> {
        private static final long serialVersionUID = 4023437720691792495L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReference<T> f7694c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.Throwable f7695d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f7696e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicInteger f7697f;

        public f(p522zh.f r1) {
                r0 = this;
                r0.<init>(r1)
                java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
                r1.<init>()
                r0.f7694c = r1
                java.util.concurrent.atomic.AtomicInteger r1 = new java.util.concurrent.atomic.AtomicInteger
                r1.<init>()
                r0.f7697f = r1
                return
        }

        @Override // Ih.e.b, p522zh.b
        public final void b() {
                r1 = this;
                r0 = 1
                r1.f7696e = r0
                r1.i()
                return
        }

        @Override // p522zh.b
        public final void c(T r2) {
                r1 = this;
                boolean r0 = r1.f7696e
                if (r0 != 0) goto L21
                Eh.e r0 = r1.f7689b
                boolean r0 = r0.e()
                if (r0 == 0) goto Ld
                goto L21
            Ld:
                if (r2 != 0) goto L19
                java.lang.String r2 = "onNext called with a null value."
                java.lang.NullPointerException r2 = Rh.f.a(r2)
                r1.e(r2)
                return
            L19:
                java.util.concurrent.atomic.AtomicReference<T> r0 = r1.f7694c
                r0.set(r2)
                r1.i()
            L21:
                return
        }

        @Override // Ih.e.b
        public final void f() {
                r0 = this;
                r0.i()
                return
        }

        @Override // Ih.e.b
        public final void g() {
                r1 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r1.f7697f
                int r0 = r0.getAndIncrement()
                if (r0 != 0) goto Le
                java.util.concurrent.atomic.AtomicReference<T> r1 = r1.f7694c
                r0 = 0
                r1.lazySet(r0)
            Le:
                return
        }

        @Override // Ih.e.b
        public final boolean h(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.f7696e
                if (r0 != 0) goto L16
                Eh.e r0 = r1.f7689b
                boolean r0 = r0.e()
                if (r0 == 0) goto Ld
                goto L16
            Ld:
                r1.f7695d = r2
                r2 = 1
                r1.f7696e = r2
                r1.i()
                return r2
            L16:
                r1 = 0
                return r1
        }

        public final void i() {
                r17 = this;
                r0 = r17
                java.util.concurrent.atomic.AtomicInteger r1 = r0.f7697f
                int r1 = r1.getAndIncrement()
                if (r1 == 0) goto Lc
                goto L89
            Lc:
                zh.f r1 = r0.f7688a
                java.util.concurrent.atomic.AtomicReference<T> r2 = r0.f7694c
                r3 = 1
                r4 = r3
            L12:
                long r5 = r0.get()
                r7 = 0
                r9 = r7
            L19:
                int r11 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
                r12 = 0
                r13 = 0
                if (r11 == 0) goto L52
                Eh.e r14 = r0.f7689b
                boolean r14 = r14.e()
                if (r14 == 0) goto L2b
                r2.lazySet(r13)
                return
            L2b:
                boolean r14 = r0.f7696e
                java.lang.Object r15 = r2.getAndSet(r13)
                if (r15 != 0) goto L36
                r16 = r3
                goto L38
            L36:
                r16 = r12
            L38:
                if (r14 == 0) goto L48
                if (r16 == 0) goto L48
                java.lang.Throwable r1 = r0.f7695d
                if (r1 == 0) goto L44
                r0.d(r1)
                return
            L44:
                r0.a()
                return
            L48:
                if (r16 == 0) goto L4b
                goto L52
            L4b:
                r1.c(r15)
                r11 = 1
                long r9 = r9 + r11
                goto L19
            L52:
                if (r11 != 0) goto L79
                Eh.e r5 = r0.f7689b
                boolean r5 = r5.e()
                if (r5 == 0) goto L60
                r2.lazySet(r13)
                return
            L60:
                boolean r5 = r0.f7696e
                java.lang.Object r6 = r2.get()
                if (r6 != 0) goto L69
                r12 = r3
            L69:
                if (r5 == 0) goto L79
                if (r12 == 0) goto L79
                java.lang.Throwable r1 = r0.f7695d
                if (r1 == 0) goto L75
                r0.d(r1)
                return
            L75:
                r0.a()
                return
            L79:
                int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
                if (r5 == 0) goto L80
                com.apple.android.music.library3.librarypin.q.m(r0, r9)
            L80:
                java.util.concurrent.atomic.AtomicInteger r5 = r0.f7697f
                int r4 = -r4
                int r4 = r5.addAndGet(r4)
                if (r4 != 0) goto L12
            L89:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T> extends Ih.e.b<T> {
        private static final long serialVersionUID = 3776720187248809713L;

        @Override // p522zh.b
        public final void c(T r5) {
                r4 = this;
                Eh.e r0 = r4.f7689b
                boolean r0 = r0.e()
                if (r0 == 0) goto L9
                goto L24
            L9:
                if (r5 == 0) goto L25
                zh.f r0 = r4.f7688a
                r0.c(r5)
            L10:
                long r0 = r4.get()
                r2 = 0
                int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r5 == 0) goto L24
                r2 = 1
                long r2 = r0 - r2
                boolean r5 = r4.compareAndSet(r0, r2)
                if (r5 == 0) goto L10
            L24:
                return
            L25:
                java.lang.String r5 = "onNext called with a null value."
                java.lang.NullPointerException r5 = Rh.f.a(r5)
                r4.e(r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class h<T> extends Ih.e.b<T> {
        private static final long serialVersionUID = 4127754106204442833L;

        @Override // p522zh.b
        public final void c(T r5) {
                r4 = this;
                Eh.e r0 = r4.f7689b
                boolean r0 = r0.e()
                if (r0 == 0) goto L9
                return
            L9:
                if (r5 != 0) goto L15
                java.lang.String r5 = "onNext called with a null value."
                java.lang.NullPointerException r5 = Rh.f.a(r5)
                r4.e(r5)
                return
            L15:
                long r0 = r4.get()
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L2a
                zh.f r0 = r4.f7688a
                r0.c(r5)
                r0 = 1
                com.apple.android.music.library3.librarypin.q.m(r4, r0)
                return
            L2a:
                r4.i()
                return
        }

        public abstract void i();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i<T> extends java.util.concurrent.atomic.AtomicInteger implements p522zh.d<T> {
        private static final long serialVersionUID = 4883307006032401862L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ih.e.b<T> f7698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rh.c f7699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Th.i f7700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f7701d;

        public i(Ih.e.b<T> r2) {
                r1 = this;
                r1.<init>()
                r1.f7698a = r2
                Rh.c r2 = new Rh.c
                r2.<init>()
                r1.f7699b = r2
                Th.i r2 = new Th.i
                r0 = 16
                r2.<init>(r0)
                r1.f7700c = r2
                return
        }

        public final void a() {
                r8 = this;
                Ih.e$b<T> r0 = r8.f7698a
                Th.i r1 = r8.f7700c
                Rh.c r2 = r8.f7699b
                r3 = 1
                r4 = r3
            L8:
                Eh.e r5 = r0.f7689b
                boolean r5 = r5.e()
                if (r5 == 0) goto L14
                r1.clear()
                return
            L14:
                java.lang.Object r5 = r2.get()
                if (r5 == 0) goto L2f
                r1.clear()
                java.lang.Throwable r8 = r2.a()
                if (r8 != 0) goto L27
                r0.b()
                return
            L27:
                Rh.f$a r1 = Rh.f.f18301a
                if (r8 == r1) goto L4b
                r0.e(r8)
                return
            L2f:
                boolean r5 = r8.f7701d
                java.lang.Object r6 = r1.poll()
                if (r6 != 0) goto L39
                r7 = r3
                goto L3a
            L39:
                r7 = 0
            L3a:
                if (r5 == 0) goto L42
                if (r7 == 0) goto L42
                r0.b()
                return
            L42:
                if (r7 == 0) goto L4c
                int r4 = -r4
                int r4 = r8.addAndGet(r4)
                if (r4 != 0) goto L8
            L4b:
                return
            L4c:
                r0.c(r6)
                goto L8
        }

        @Override // p522zh.b
        public final void b() {
                r1 = this;
                Ih.e$b<T> r0 = r1.f7698a
                Eh.e r0 = r0.f7689b
                boolean r0 = r0.e()
                if (r0 != 0) goto L1b
                boolean r0 = r1.f7701d
                if (r0 == 0) goto Lf
                goto L1b
            Lf:
                r0 = 1
                r1.f7701d = r0
                int r0 = r1.getAndIncrement()
                if (r0 != 0) goto L1b
                r1.a()
            L1b:
                return
        }

        @Override // p522zh.b
        public final void c(T r3) {
                r2 = this;
                Ih.e$b<T> r0 = r2.f7698a
                Eh.e r0 = r0.f7689b
                boolean r0 = r0.e()
                if (r0 != 0) goto L3e
                boolean r0 = r2.f7701d
                if (r0 == 0) goto Lf
                goto L3e
            Lf:
                int r0 = r2.get()
                if (r0 != 0) goto L29
                r0 = 0
                r1 = 1
                boolean r0 = r2.compareAndSet(r0, r1)
                if (r0 == 0) goto L29
                Ih.e$b<T> r0 = r2.f7698a
                r0.c(r3)
                int r3 = r2.decrementAndGet()
                if (r3 != 0) goto L37
                goto L3e
            L29:
                Th.i r0 = r2.f7700c
                monitor-enter(r0)
                r0.offer(r3)     // Catch: java.lang.Throwable -> L3b
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L3b
                int r3 = r2.getAndIncrement()
                if (r3 == 0) goto L37
                goto L3e
            L37:
                r2.a()
                return
            L3b:
                r2 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L3b
                throw r2
            L3e:
                return
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public final java.lang.String toString() {
                r0 = this;
                Ih.e$b<T> r0 = r0.f7698a
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    public e(p522zh.e<T> r1, p522zh.a r2) {
            r0 = this;
            r0.<init>()
            r0.f7685b = r1
            r0.f7686c = r2
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r3) {
            r2 = this;
            int[] r0 = Ih.e.a.f7687a
            zh.a r1 = r2.f7686c
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L30
            r1 = 2
            if (r0 == r1) goto L2a
            r1 = 3
            if (r0 == r1) goto L24
            r1 = 4
            if (r0 == r1) goto L1e
            Ih.e$c r0 = new Ih.e$c
            int r1 = p522zh.c.f87519a
            r0.<init>(r3, r1)
            goto L35
        L1e:
            Ih.e$f r0 = new Ih.e$f
            r0.<init>(r3)
            goto L35
        L24:
            Ih.e$d r0 = new Ih.e$d
            r0.<init>(r3)
            goto L35
        L2a:
            Ih.e$e r0 = new Ih.e$e
            r0.<init>(r3)
            goto L35
        L30:
            Ih.e$g r0 = new Ih.e$g
            r0.<init>(r3)
        L35:
            r3.d(r0)
            zh.e<T> r2 = r2.f7685b     // Catch: java.lang.Throwable -> L3e
            r2.d(r0)     // Catch: java.lang.Throwable -> L3e
            return
        L3e:
            r2 = move-exception
            Bh.b.j(r2)
            r0.e(r2)
            return
    }
}
