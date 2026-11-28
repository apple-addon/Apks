package p431v3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<Result> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static android.os.Handler f77223e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v3.c.b f77224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile v3.c.e f77225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f77226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f77227d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.concurrent.Callable<Result> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p431v3.c f77228a;

        public a(p431v3.c r1) {
                r0 = this;
                r0.<init>()
                r0.f77228a = r1
                return
        }

        @Override // java.util.concurrent.Callable
        public final Result call() {
                r4 = this;
                v3.c r4 = r4.f77228a
                java.util.concurrent.atomic.AtomicBoolean r0 = r4.f77227d
                r1 = 1
                r0.set(r1)
                r0 = 10
                r2 = 0
                android.os.Process.setThreadPriority(r0)     // Catch: java.lang.Throwable -> L18
                r4.a()     // Catch: java.lang.Throwable -> L18
                android.os.Binder.flushPendingCommands()     // Catch: java.lang.Throwable -> L18
                r4.d(r2)
                return r2
            L18:
                r0 = move-exception
                java.util.concurrent.atomic.AtomicBoolean r3 = r4.f77226c     // Catch: java.lang.Throwable -> L1f
                r3.set(r1)     // Catch: java.lang.Throwable -> L1f
                throw r0     // Catch: java.lang.Throwable -> L1f
            L1f:
                r0 = move-exception
                r4.d(r2)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends java.util.concurrent.FutureTask<Result> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p431v3.c f77229a;

        public b(p431v3.c r1, v3.c.a r2) {
                r0 = this;
                r0.f77229a = r1
                r0.<init>(r2)
                return
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
                r4 = this;
                java.lang.String r0 = "An error occurred while executing doInBackground()"
                v3.c r1 = r4.f77229a
                java.util.concurrent.atomic.AtomicBoolean r2 = r1.f77227d
                java.lang.Object r4 = r4.get()     // Catch: java.lang.Throwable -> L14 java.util.concurrent.CancellationException -> L1b java.util.concurrent.ExecutionException -> L26 java.lang.InterruptedException -> L31
                boolean r3 = r2.get()     // Catch: java.lang.Throwable -> L14 java.util.concurrent.CancellationException -> L1b java.util.concurrent.ExecutionException -> L26 java.lang.InterruptedException -> L31
                if (r3 != 0) goto L31
                r1.d(r4)     // Catch: java.lang.Throwable -> L14 java.util.concurrent.CancellationException -> L1b java.util.concurrent.ExecutionException -> L26 java.lang.InterruptedException -> L31
                return
            L14:
                r4 = move-exception
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                r1.<init>(r0, r4)
                throw r1
            L1b:
                boolean r4 = r2.get()
                if (r4 != 0) goto L31
                r4 = 0
                r1.d(r4)
                goto L31
            L26:
                r4 = move-exception
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                java.lang.Throwable r4 = r4.getCause()
                r1.<init>(r0, r4)
                throw r1
            L31:
                return
        }
    }

    /* JADX INFO: renamed from: v3.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC0849c implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f77230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p431v3.c f77231b;

        public RunnableC0849c(p431v3.c r1, java.lang.Object r2) {
                r0 = this;
                r0.<init>()
                r0.f77231b = r1
                r0.f77230a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                v3.c r0 = r2.f77231b
                java.lang.Object r2 = r2.f77230a
                java.util.concurrent.atomic.AtomicBoolean r1 = r0.f77226c
                boolean r1 = r1.get()
                if (r1 == 0) goto L10
                r0.b(r2)
                goto L13
            L10:
                r0.c(r2)
            L13:
                v3.c$e r2 = v3.c.e.FINISHED
                r0.f77225b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77232a = null;

        static {
                v3.c$e[] r0 = v3.c.e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                v3.c.d.f77232a = r0
                v3.c$e r1 = v3.c.e.RUNNING     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = v3.c.d.f77232a     // Catch: java.lang.NoSuchFieldError -> L1d
                v3.c$e r1 = v3.c.e.FINISHED     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum e extends java.lang.Enum<v3.c.e> {
        private static final /* synthetic */ v3.c.e[] $VALUES = null;
        public static final v3.c.e FINISHED = null;
        public static final v3.c.e PENDING = null;
        public static final v3.c.e RUNNING = null;

        static {
                v3.c$e r0 = new v3.c$e
                java.lang.String r1 = "PENDING"
                r2 = 0
                r0.<init>(r1, r2)
                v3.c.e.PENDING = r0
                v3.c$e r1 = new v3.c$e
                java.lang.String r2 = "RUNNING"
                r3 = 1
                r1.<init>(r2, r3)
                v3.c.e.RUNNING = r1
                v3.c$e r2 = new v3.c$e
                java.lang.String r3 = "FINISHED"
                r4 = 2
                r2.<init>(r3, r4)
                v3.c.e.FINISHED = r2
                v3.c$e[] r0 = new v3.c.e[]{r0, r1, r2}
                v3.c.e.$VALUES = r0
                return
        }

        public e() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static v3.c.e valueOf(java.lang.String r1) {
                java.lang.Class<v3.c$e> r0 = v3.c.e.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                v3.c$e r1 = (v3.c.e) r1
                return r1
        }

        public static v3.c.e[] values() {
                v3.c$e[] r0 = v3.c.e.$VALUES
                java.lang.Object r0 = r0.clone()
                v3.c$e[] r0 = (v3.c.e[]) r0
                return r0
        }
    }

    public c() {
            r2 = this;
            r2.<init>()
            v3.c$e r0 = v3.c.e.PENDING
            r2.f77225b = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>()
            r2.f77226c = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>()
            r2.f77227d = r0
            v3.c$a r0 = new v3.c$a
            r0.<init>(r2)
            v3.c$b r1 = new v3.c$b
            r1.<init>(r2, r0)
            r2.f77224a = r1
            return
    }

    public abstract void a();

    public void b(Result r1) {
            r0 = this;
            return
    }

    public void c(Result r1) {
            r0 = this;
            return
    }

    public final void d(Result r4) {
            r3 = this;
            java.lang.Class<v3.c> r0 = p431v3.c.class
            monitor-enter(r0)
            android.os.Handler r1 = p431v3.c.f77223e     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L15
            android.os.Handler r1 = new android.os.Handler     // Catch: java.lang.Throwable -> L13
            android.os.Looper r2 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L13
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L13
            p431v3.c.f77223e = r1     // Catch: java.lang.Throwable -> L13
            goto L15
        L13:
            r3 = move-exception
            goto L21
        L15:
            android.os.Handler r1 = p431v3.c.f77223e     // Catch: java.lang.Throwable -> L13
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            v3.c$c r0 = new v3.c$c
            r0.<init>(r3, r4)
            r1.post(r0)
            return
        L21:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r3
    }
}
