package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T extends Nj.C {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p020ai.t f67837x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final p1.T.b f67838y = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.view.Choreographer f67839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Handler f67840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f67841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p042bi.C3148l<java.lang.Runnable> f67842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.ArrayList f67843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.ArrayList f67844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f67845h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f67846j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p1.T.c f67847k;
    public final p312p1.U l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<p108ei.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p1.T.a f67848a = null;

        static {
                p1.T$a r0 = new p1.T$a
                r1 = 0
                r0.<init>(r1)
                p1.T.a.f67848a = r0
                return
        }

        @Override // p308oi.a
        public final p108ei.e invoke() {
                r4 = this;
                p1.T r4 = new p1.T
                android.os.Looper r0 = android.os.Looper.myLooper()
                android.os.Looper r1 = android.os.Looper.getMainLooper()
                if (r0 != r1) goto Le
                r0 = 1
                goto Lf
            Le:
                r0 = 0
            Lf:
                if (r0 == 0) goto L16
                android.view.Choreographer r0 = android.view.Choreographer.getInstance()
                goto L27
            L16:
                Xj.c r0 = Nj.Y.f13596a
                Oj.e r0 = Uj.q.f22955a
                p1.S r1 = new p1.S
                r2 = 2
                r3 = 0
                r1.<init>(r2, r3)
                java.lang.Object r0 = Nj.C1699g.d(r0, r1)
                android.view.Choreographer r0 = (android.view.Choreographer) r0
            L27:
                android.os.Looper r1 = android.os.Looper.getMainLooper()
                android.os.Handler r1 = android.os.Handler.createAsync(r1)
                r4.<init>(r0, r1)
                p1.U r0 = r4.l
                ei.e r4 = r4.plus(r0)
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends java.lang.ThreadLocal<p108ei.e> {
        @Override // java.lang.ThreadLocal
        public final p108ei.e initialValue() {
                r2 = this;
                p1.T r2 = new p1.T
                android.view.Choreographer r0 = android.view.Choreographer.getInstance()
                android.os.Looper r1 = android.os.Looper.myLooper()
                if (r1 == 0) goto L1a
                android.os.Handler r1 = android.os.Handler.createAsync(r1)
                r2.<init>(r0, r1)
                p1.U r0 = r2.l
                ei.e r2 = r2.plus(r0)
                return r2
            L1a:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r0 = "no Looper on this thread"
                r2.<init>(r0)
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements android.view.Choreographer.FrameCallback, java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p312p1.T f67849a;

        public c(p312p1.T r1) {
                r0 = this;
                r0.<init>()
                r0.f67849a = r1
                return
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long r5) {
                r4 = this;
                p1.T r0 = r4.f67849a
                android.os.Handler r0 = r0.f67840c
                r0.removeCallbacks(r4)
                p1.T r0 = r4.f67849a
                p312p1.T.z0(r0)
                p1.T r4 = r4.f67849a
                java.lang.Object r0 = r4.f67841d
                monitor-enter(r0)
                boolean r1 = r4.f67846j     // Catch: java.lang.Throwable -> L39
                if (r1 != 0) goto L17
                monitor-exit(r0)
                return
            L17:
                r1 = 0
                r4.f67846j = r1     // Catch: java.lang.Throwable -> L39
                java.util.ArrayList r2 = r4.f67843f     // Catch: java.lang.Throwable -> L39
                java.util.ArrayList r3 = r4.f67844g     // Catch: java.lang.Throwable -> L39
                r4.f67843f = r3     // Catch: java.lang.Throwable -> L39
                r4.f67844g = r2     // Catch: java.lang.Throwable -> L39
                monitor-exit(r0)
                int r4 = r2.size()
            L27:
                if (r1 >= r4) goto L35
                java.lang.Object r0 = r2.get(r1)
                android.view.Choreographer$FrameCallback r0 = (android.view.Choreographer.FrameCallback) r0
                r0.doFrame(r5)
                int r1 = r1 + 1
                goto L27
            L35:
                r2.clear()
                return
            L39:
                r4 = move-exception
                monitor-exit(r0)
                throw r4
        }

        @Override // java.lang.Runnable
        public final void run() {
                r3 = this;
                p1.T r0 = r3.f67849a
                p312p1.T.z0(r0)
                p1.T r0 = r3.f67849a
                java.lang.Object r1 = r0.f67841d
                monitor-enter(r1)
                java.util.ArrayList r2 = r0.f67843f     // Catch: java.lang.Throwable -> L1b
                boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L1b
                if (r2 == 0) goto L1d
                android.view.Choreographer r2 = r0.f67839b     // Catch: java.lang.Throwable -> L1b
                r2.removeFrameCallback(r3)     // Catch: java.lang.Throwable -> L1b
                r3 = 0
                r0.f67846j = r3     // Catch: java.lang.Throwable -> L1b
                goto L1d
            L1b:
                r3 = move-exception
                goto L21
            L1d:
                kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1b
                monitor-exit(r1)
                return
            L21:
                monitor-exit(r1)
                throw r3
        }
    }

    static {
            p1.T$a r0 = p1.T.a.f67848a
            ai.t r0 = p020ai.l.b(r0)
            p312p1.T.f67837x = r0
            p1.T$b r0 = new p1.T$b
            r0.<init>()
            p312p1.T.f67838y = r0
            return
    }

    public T(android.view.Choreographer r1, android.os.Handler r2) {
            r0 = this;
            r0.<init>()
            r0.f67839b = r1
            r0.f67840c = r2
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r0.f67841d = r2
            bi.l r2 = new bi.l
            r2.<init>()
            r0.f67842e = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f67843f = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f67844g = r2
            p1.T$c r2 = new p1.T$c
            r2.<init>(r0)
            r0.f67847k = r2
            p1.U r2 = new p1.U
            r2.<init>(r1, r0)
            r0.l = r2
            return
    }

    public static final void z0(p312p1.T r4) {
        L0:
            java.lang.Object r0 = r4.f67841d
            monitor-enter(r0)
            bi.l<java.lang.Runnable> r1 = r4.f67842e     // Catch: java.lang.Throwable -> L4a
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L4a
            r3 = 0
            if (r2 == 0) goto Le
            r1 = r3
            goto L12
        Le:
            java.lang.Object r1 = r1.removeFirst()     // Catch: java.lang.Throwable -> L4a
        L12:
            java.lang.Runnable r1 = (java.lang.Runnable) r1     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r0)
        L15:
            if (r1 == 0) goto L32
            r1.run()
            java.lang.Object r0 = r4.f67841d
            monitor-enter(r0)
            bi.l<java.lang.Runnable> r1 = r4.f67842e     // Catch: java.lang.Throwable -> L2f
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L27
            r1 = r3
            goto L2b
        L27:
            java.lang.Object r1 = r1.removeFirst()     // Catch: java.lang.Throwable -> L2f
        L2b:
            java.lang.Runnable r1 = (java.lang.Runnable) r1     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r0)
            goto L15
        L2f:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        L32:
            java.lang.Object r0 = r4.f67841d
            monitor-enter(r0)
            bi.l<java.lang.Runnable> r1 = r4.f67842e     // Catch: java.lang.Throwable -> L41
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L41
            if (r1 == 0) goto L43
            r1 = 0
            r4.f67845h = r1     // Catch: java.lang.Throwable -> L41
            goto L44
        L41:
            r4 = move-exception
            goto L48
        L43:
            r1 = 1
        L44:
            monitor-exit(r0)
            if (r1 != 0) goto L0
            return
        L48:
            monitor-exit(r0)
            throw r4
        L4a:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }

    @Override // Nj.C
    public final void c0(p108ei.e r3, java.lang.Runnable r4) {
            r2 = this;
            java.lang.Object r3 = r2.f67841d
            monitor-enter(r3)
            bi.l<java.lang.Runnable> r0 = r2.f67842e     // Catch: java.lang.Throwable -> L24
            r0.addLast(r4)     // Catch: java.lang.Throwable -> L24
            boolean r4 = r2.f67845h     // Catch: java.lang.Throwable -> L24
            if (r4 != 0) goto L26
            r4 = 1
            r2.f67845h = r4     // Catch: java.lang.Throwable -> L24
            android.os.Handler r0 = r2.f67840c     // Catch: java.lang.Throwable -> L24
            p1.T$c r1 = r2.f67847k     // Catch: java.lang.Throwable -> L24
            r0.post(r1)     // Catch: java.lang.Throwable -> L24
            boolean r0 = r2.f67846j     // Catch: java.lang.Throwable -> L24
            if (r0 != 0) goto L26
            r2.f67846j = r4     // Catch: java.lang.Throwable -> L24
            android.view.Choreographer r4 = r2.f67839b     // Catch: java.lang.Throwable -> L24
            p1.T$c r2 = r2.f67847k     // Catch: java.lang.Throwable -> L24
            r4.postFrameCallback(r2)     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r2 = move-exception
            goto L2a
        L26:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)
            return
        L2a:
            monitor-exit(r3)
            throw r2
    }
}
