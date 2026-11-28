package V3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V3.j.b f23417d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V3.j.b f23418e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final V3.j.b f23419f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W3.a f23420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V3.j.c<? extends V3.j.d> f23421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.io.IOException f23422c;

    /* JADX INFO: compiled from: MusicApp */
    public interface a<T extends V3.j.d> {
        void c(T r1, long r2, long r4, boolean r6);

        default void e(T r1, long r2, long r4, int r6) {
                r0 = this;
                return
        }

        void f(T r1, long r2, long r4);

        V3.j.b j(T r1, long r2, long r4, java.io.IOException r6, int r7);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f23424b;

        public b(int r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f23423a = r1
                r0.f23424b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"HandlerLeak"})
    public final class c<T extends V3.j.d> extends android.os.Handler implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f23426b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f23427c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public V3.j.a<T> f23428d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.io.IOException f23429e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f23430f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.lang.Thread f23431g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f23432h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile boolean f23433j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ V3.j f23434k;

        public c(V3.j r1, android.os.Looper r2, T r3, V3.j.a<T> r4, int r5, long r6) {
                r0 = this;
                r0.f23434k = r1
                r0.<init>(r2)
                r0.f23426b = r3
                r0.f23428d = r4
                r0.f23425a = r5
                r0.f23427c = r6
                return
        }

        public final void a(boolean r9) {
                r8 = this;
                r8.f23433j = r9
                r0 = 0
                r8.f23429e = r0
                r1 = 1
                boolean r2 = r8.hasMessages(r1)
                if (r2 == 0) goto L18
                r8.f23432h = r1
                r8.removeMessages(r1)
                if (r9 != 0) goto L2c
                r1 = 2
                r8.sendEmptyMessage(r1)
                goto L2c
            L18:
                monitor-enter(r8)
                r8.f23432h = r1     // Catch: java.lang.Throwable -> L28
                T extends V3.j$d r1 = r8.f23426b     // Catch: java.lang.Throwable -> L28
                r1.cancelLoad()     // Catch: java.lang.Throwable -> L28
                java.lang.Thread r1 = r8.f23431g     // Catch: java.lang.Throwable -> L28
                if (r1 == 0) goto L2b
                r1.interrupt()     // Catch: java.lang.Throwable -> L28
                goto L2b
            L28:
                r0 = move-exception
                r9 = r0
                goto L48
            L2b:
                monitor-exit(r8)     // Catch: java.lang.Throwable -> L28
            L2c:
                if (r9 == 0) goto L47
                V3.j r9 = r8.f23434k
                r9.f23421b = r0
                long r3 = android.os.SystemClock.elapsedRealtime()
                V3.j$a<T extends V3.j$d> r1 = r8.f23428d
                r1.getClass()
                T extends V3.j$d r2 = r8.f23426b
                long r5 = r8.f23427c
                long r5 = r3 - r5
                r7 = 1
                r1.c(r2, r3, r5, r7)
                r8.f23428d = r0
            L47:
                return
            L48:
                monitor-exit(r8)     // Catch: java.lang.Throwable -> L28
                throw r9
        }

        public final void b() {
                r7 = this;
                long r2 = android.os.SystemClock.elapsedRealtime()
                long r0 = r7.f23427c
                long r4 = r2 - r0
                V3.j$a<T extends V3.j$d> r0 = r7.f23428d
                r0.getClass()
                T extends V3.j$d r1 = r7.f23426b
                int r6 = r7.f23430f
                r0.e(r1, r2, r4, r6)
                r0 = 0
                r7.f23429e = r0
                V3.j r7 = r7.f23434k
                W3.a r0 = r7.f23420a
                V3.j$c<? extends V3.j$d> r7 = r7.f23421b
                r7.getClass()
                r0.execute(r7)
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r13) {
                r12 = this;
                boolean r0 = r12.f23433j
                if (r0 == 0) goto L6
                goto La6
            L6:
                int r0 = r13.what
                r1 = 1
                if (r0 != r1) goto Lf
                r12.b()
                return
            Lf:
                r2 = 4
                if (r0 == r2) goto La7
                V3.j r0 = r12.f23434k
                r2 = 0
                r0.f23421b = r2
                long r5 = android.os.SystemClock.elapsedRealtime()
                long r2 = r12.f23427c
                long r7 = r5 - r2
                V3.j$a<T extends V3.j$d> r3 = r12.f23428d
                r3.getClass()
                boolean r0 = r12.f23432h
                if (r0 == 0) goto L2f
                T extends V3.j$d r4 = r12.f23426b
                r9 = 0
                r3.c(r4, r5, r7, r9)
                return
            L2f:
                int r0 = r13.what
                r2 = 2
                if (r0 == r2) goto L90
                r11 = 3
                if (r0 == r11) goto L38
                goto La6
            L38:
                java.lang.Object r13 = r13.obj
                r9 = r13
                java.io.IOException r9 = (java.io.IOException) r9
                r12.f23429e = r9
                int r13 = r12.f23430f
                int r10 = r13 + 1
                r12.f23430f = r10
                T extends V3.j$d r4 = r12.f23426b
                V3.j$b r13 = r3.j(r4, r5, r7, r9, r10)
                int r0 = r13.f23423a
                if (r0 != r11) goto L56
                V3.j r13 = r12.f23434k
                java.io.IOException r12 = r12.f23429e
                r13.f23422c = r12
                return
            L56:
                if (r0 == r2) goto La6
                if (r0 != r1) goto L5c
                r12.f23430f = r1
            L5c:
                long r2 = r13.f23424b
                r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r13 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r13 == 0) goto L68
                goto L74
            L68:
                int r13 = r12.f23430f
                int r13 = r13 - r1
                int r13 = r13 * 1000
                r0 = 5000(0x1388, float:7.006E-42)
                int r13 = java.lang.Math.min(r13, r0)
                long r2 = (long) r13
            L74:
                V3.j r13 = r12.f23434k
                V3.j$c<? extends V3.j$d> r0 = r13.f23421b
                if (r0 != 0) goto L7c
                r0 = r1
                goto L7d
            L7c:
                r0 = 0
            L7d:
                F3.m.y(r0)
                r13.f23421b = r12
                r4 = 0
                int r13 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r13 <= 0) goto L8c
                r12.sendEmptyMessageDelayed(r1, r2)
                return
            L8c:
                r12.b()
                return
            L90:
                T extends V3.j$d r4 = r12.f23426b     // Catch: java.lang.RuntimeException -> L96
                r3.f(r4, r5, r7)     // Catch: java.lang.RuntimeException -> L96
                return
            L96:
                r0 = move-exception
                r13 = r0
                java.lang.String r0 = "Unexpected exception handling load completed"
                C3.C1005x.e(r0, r13)
                V3.j r12 = r12.f23434k
                V3.j$g r0 = new V3.j$g
                r0.<init>(r13)
                r12.f23422c = r0
            La6:
                return
            La7:
                java.lang.Object r12 = r13.obj
                java.lang.Error r12 = (java.lang.Error) r12
                throw r12
        }

        @Override // java.lang.Runnable
        public final void run() {
                r4 = this;
                java.lang.String r0 = "load:"
                r1 = 3
                monitor-enter(r4)     // Catch: java.lang.Error -> L2e java.lang.OutOfMemoryError -> L30 java.lang.Exception -> L32 java.io.IOException -> L34
                boolean r2 = r4.f23432h     // Catch: java.lang.Throwable -> L4a
                java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L4a
                r4.f23431g = r3     // Catch: java.lang.Throwable -> L4a
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L4a
                if (r2 != 0) goto L36
                T extends V3.j$d r2 = r4.f23426b     // Catch: java.lang.Error -> L2e java.lang.OutOfMemoryError -> L30 java.lang.Exception -> L32 java.io.IOException -> L34
                java.lang.Class r2 = r2.getClass()     // Catch: java.lang.Error -> L2e java.lang.OutOfMemoryError -> L30 java.lang.Exception -> L32 java.io.IOException -> L34
                java.lang.String r2 = r2.getSimpleName()     // Catch: java.lang.Error -> L2e java.lang.OutOfMemoryError -> L30 java.lang.Exception -> L32 java.io.IOException -> L34
                java.lang.String r0 = r0.concat(r2)     // Catch: java.lang.Error -> L2e java.lang.OutOfMemoryError -> L30 java.lang.Exception -> L32 java.io.IOException -> L34
                android.os.Trace.beginSection(r0)     // Catch: java.lang.Error -> L2e java.lang.OutOfMemoryError -> L30 java.lang.Exception -> L32 java.io.IOException -> L34
                T extends V3.j$d r0 = r4.f23426b     // Catch: java.lang.Throwable -> L29
                r0.load()     // Catch: java.lang.Throwable -> L29
                android.os.Trace.endSection()     // Catch: java.lang.Error -> L2e java.lang.OutOfMemoryError -> L30 java.lang.Exception -> L32 java.io.IOException -> L34
                goto L36
            L29:
                r0 = move-exception
                android.os.Trace.endSection()     // Catch: java.lang.Error -> L2e java.lang.OutOfMemoryError -> L30 java.lang.Exception -> L32 java.io.IOException -> L34
                throw r0     // Catch: java.lang.Error -> L2e java.lang.OutOfMemoryError -> L30 java.lang.Exception -> L32 java.io.IOException -> L34
            L2e:
                r0 = move-exception
                goto L4d
            L30:
                r0 = move-exception
                goto L5f
            L32:
                r0 = move-exception
                goto L75
            L34:
                r0 = move-exception
                goto L8b
            L36:
                monitor-enter(r4)     // Catch: java.lang.Error -> L2e java.lang.OutOfMemoryError -> L30 java.lang.Exception -> L32 java.io.IOException -> L34
                r0 = 0
                r4.f23431g = r0     // Catch: java.lang.Throwable -> L47
                java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L47
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L47
                boolean r0 = r4.f23433j     // Catch: java.lang.Error -> L2e java.lang.OutOfMemoryError -> L30 java.lang.Exception -> L32 java.io.IOException -> L34
                if (r0 != 0) goto L96
                r0 = 2
                r4.sendEmptyMessage(r0)     // Catch: java.lang.Error -> L2e java.lang.OutOfMemoryError -> L30 java.lang.Exception -> L32 java.io.IOException -> L34
                return
            L47:
                r0 = move-exception
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L47
                throw r0     // Catch: java.lang.Error -> L2e java.lang.OutOfMemoryError -> L30 java.lang.Exception -> L32 java.io.IOException -> L34
            L4a:
                r0 = move-exception
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L4a
                throw r0     // Catch: java.lang.Error -> L2e java.lang.OutOfMemoryError -> L30 java.lang.Exception -> L32 java.io.IOException -> L34
            L4d:
                boolean r1 = r4.f23433j
                if (r1 != 0) goto L5e
                java.lang.String r1 = "Unexpected error loading stream"
                C3.C1005x.e(r1, r0)
                r1 = 4
                android.os.Message r4 = r4.obtainMessage(r1, r0)
                r4.sendToTarget()
            L5e:
                throw r0
            L5f:
                boolean r2 = r4.f23433j
                if (r2 != 0) goto L96
                java.lang.String r2 = "OutOfMemory error loading stream"
                C3.C1005x.e(r2, r0)
                V3.j$g r2 = new V3.j$g
                r2.<init>(r0)
                android.os.Message r4 = r4.obtainMessage(r1, r2)
                r4.sendToTarget()
                goto L96
            L75:
                boolean r2 = r4.f23433j
                if (r2 != 0) goto L96
                java.lang.String r2 = "Unexpected exception loading stream"
                C3.C1005x.e(r2, r0)
                V3.j$g r2 = new V3.j$g
                r2.<init>(r0)
                android.os.Message r4 = r4.obtainMessage(r1, r2)
                r4.sendToTarget()
                goto L96
            L8b:
                boolean r2 = r4.f23433j
                if (r2 != 0) goto L96
                android.os.Message r4 = r4.obtainMessage(r1, r0)
                r4.sendToTarget()
            L96:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void cancelLoad();

        void load() throws java.io.IOException;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        void onLoaderReleased();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f23435a;

        public f(V3.j.e r1) {
                r0 = this;
                r0.<init>()
                r0.f23435a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                java.lang.Object r0 = r0.f23435a
                r0.onLoaderReleased()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends java.io.IOException {
        public g(java.lang.Throwable r4) {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Unexpected "
                r0.<init>(r1)
                java.lang.Class r1 = r4.getClass()
                java.lang.String r1 = r1.getSimpleName()
                r0.append(r1)
                java.lang.String r1 = r4.getMessage()
                if (r1 == 0) goto L2b
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = ": "
                r1.<init>(r2)
                java.lang.String r2 = r4.getMessage()
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                goto L2d
            L2b:
                java.lang.String r1 = ""
            L2d:
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r3.<init>(r0, r4)
                return
        }
    }

    static {
            V3.j$b r0 = new V3.j$b
            r1 = 0
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.<init>(r1, r2)
            V3.j.f23417d = r0
            V3.j$b r0 = new V3.j$b
            r1 = 2
            r0.<init>(r1, r2)
            V3.j.f23418e = r0
            V3.j$b r0 = new V3.j$b
            r1 = 3
            r0.<init>(r1, r2)
            V3.j.f23419f = r0
            return
    }

    public j(W3.a r1) {
            r0 = this;
            r0.<init>()
            r0.f23420a = r1
            return
    }

    public j(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "ExoPlayer:Loader:"
            java.lang.String r3 = r0.concat(r3)
            int r0 = C3.d0.f1720a
            C3.Z r0 = new C3.Z
            r0.<init>(r3)
            java.util.concurrent.ExecutorService r3 = java.util.concurrent.Executors.newSingleThreadExecutor(r0)
            Hd.b r0 = new Hd.b
            r1 = 4
            r0.<init>(r1)
            W3.a r1 = new W3.a
            r1.<init>(r3, r0)
            r2.<init>(r1)
            return
    }

    public final void a() {
            r1 = this;
            V3.j$c<? extends V3.j$d> r1 = r1.f23421b
            r1.getClass()
            r0 = 0
            r1.a(r0)
            return
    }

    public final boolean b() {
            r0 = this;
            V3.j$c<? extends V3.j$d> r0 = r0.f23421b
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final void c(V3.j.e r3) {
            r2 = this;
            V3.j$c<? extends V3.j$d> r0 = r2.f23421b
            if (r0 == 0) goto L8
            r1 = 1
            r0.a(r1)
        L8:
            W3.a r2 = r2.f23420a
            if (r3 == 0) goto L14
            V3.j$f r0 = new V3.j$f
            r0.<init>(r3)
            r2.execute(r0)
        L14:
            java.util.concurrent.ExecutorService r2 = r2.f24736a
            r2.shutdown()
            return
    }

    public final void d(V3.j.d r9, V3.j.a r10, int r11) {
            r8 = this;
            android.os.Looper r2 = android.os.Looper.myLooper()
            r2.getClass()
            r0 = 0
            r8.f23422c = r0
            long r6 = android.os.SystemClock.elapsedRealtime()
            V3.j$c r0 = new V3.j$c
            r1 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            V3.j$c<? extends V3.j$d> r8 = r1.f23421b
            if (r8 != 0) goto L1d
            r8 = 1
            goto L1e
        L1d:
            r8 = 0
        L1e:
            F3.m.y(r8)
            r1.f23421b = r0
            r0.b()
            return
    }
}
