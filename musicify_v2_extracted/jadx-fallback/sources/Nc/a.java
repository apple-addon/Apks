package Nc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements java.util.concurrent.ExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f13371b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile int f13372c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ThreadPoolExecutor f13373a;

    /* JADX INFO: renamed from: Nc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ThreadFactoryC0129a implements java.util.concurrent.ThreadFactory {

        /* JADX INFO: renamed from: Nc.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0130a extends java.lang.Thread {
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                    r1 = this;
                    r0 = 9
                    android.os.Process.setThreadPriority(r0)
                    super.run()
                    return
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public final java.lang.Thread newThread(java.lang.Runnable r1) {
                r0 = this;
                Nc.a$a$a r0 = new Nc.a$a$a
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements java.util.concurrent.ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Nc.a.ThreadFactoryC0129a f13374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f13375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Nc.a.c.C0132a f13376c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f13377d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicInteger f13378e;

        /* JADX INFO: renamed from: Nc.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class RunnableC0131a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ java.lang.Runnable f13379a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Nc.a.b f13380b;

            public RunnableC0131a(Nc.a.b r1, java.lang.Runnable r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f13380b = r1
                    r0.f13379a = r2
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r2 = this;
                    Nc.a$b r0 = r2.f13380b
                    boolean r1 = r0.f13377d
                    if (r1 == 0) goto L1a
                    android.os.StrictMode$ThreadPolicy$Builder r1 = new android.os.StrictMode$ThreadPolicy$Builder
                    r1.<init>()
                    android.os.StrictMode$ThreadPolicy$Builder r1 = r1.detectNetwork()
                    android.os.StrictMode$ThreadPolicy$Builder r1 = r1.penaltyDeath()
                    android.os.StrictMode$ThreadPolicy r1 = r1.build()
                    android.os.StrictMode.setThreadPolicy(r1)
                L1a:
                    java.lang.Runnable r2 = r2.f13379a     // Catch: java.lang.Throwable -> L20
                    r2.run()     // Catch: java.lang.Throwable -> L20
                    return
                L20:
                    Nc.a$c$a r2 = r0.f13376c
                    r2.getClass()
                    java.lang.String r2 = "GlideExecutor"
                    r0 = 6
                    android.util.Log.isLoggable(r2, r0)
                    return
            }
        }

        public b(Nc.a.ThreadFactoryC0129a r3, java.lang.String r4, boolean r5) {
                r2 = this;
                Nc.a$c$a r0 = Nc.a.c.f13381a
                r2.<init>()
                java.util.concurrent.atomic.AtomicInteger r1 = new java.util.concurrent.atomic.AtomicInteger
                r1.<init>()
                r2.f13378e = r1
                r2.f13374a = r3
                r2.f13375b = r4
                r2.f13376c = r0
                r2.f13377d = r5
                return
        }

        @Override // java.util.concurrent.ThreadFactory
        public final java.lang.Thread newThread(java.lang.Runnable r3) {
                r2 = this;
                Nc.a$b$a r0 = new Nc.a$b$a
                r0.<init>(r2, r3)
                Nc.a$a r3 = r2.f13374a
                r3.getClass()
                Nc.a$a$a r3 = new Nc.a$a$a
                r3.<init>(r0)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "glide-"
                r0.<init>(r1)
                java.lang.String r1 = r2.f13375b
                r0.append(r1)
                java.lang.String r1 = "-thread-"
                r0.append(r1)
                java.util.concurrent.atomic.AtomicInteger r2 = r2.f13378e
                int r2 = r2.getAndIncrement()
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                r3.setName(r2)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Nc.a.c.C0132a f13381a = null;

        /* JADX INFO: renamed from: Nc.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0132a implements Nc.a.c {
        }

        static {
                Nc.a$c$a r0 = new Nc.a$c$a
                r0.<init>()
                Nc.a.c.f13381a = r0
                return
        }
    }

    static {
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r1 = 10
            long r0 = r0.toMillis(r1)
            Nc.a.f13371b = r0
            return
    }

    public a(java.util.concurrent.ThreadPoolExecutor r1) {
            r0 = this;
            r0.<init>()
            r0.f13373a = r1
            return
    }

    public static Nc.a a() {
            Nc.a r0 = new Nc.a
            java.util.concurrent.ThreadPoolExecutor r1 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.SynchronousQueue r7 = new java.util.concurrent.SynchronousQueue
            r7.<init>()
            Nc.a$b r8 = new Nc.a$b
            Nc.a$a r2 = new Nc.a$a
            r2.<init>()
            r3 = 0
            java.lang.String r4 = "source-unlimited"
            r8.<init>(r2, r4, r3)
            r3 = 2147483647(0x7fffffff, float:NaN)
            long r4 = Nc.a.f13371b
            r2 = 0
            r1.<init>(r2, r3, r4, r6, r7, r8)
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long r1, java.util.concurrent.TimeUnit r3) throws java.lang.InterruptedException {
            r0 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r0.f13373a
            boolean r0 = r0.awaitTermination(r1, r3)
            return r0
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r0.f13373a
            r0.execute(r1)
            return
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> java.util.List<java.util.concurrent.Future<T>> invokeAll(java.util.Collection<? extends java.util.concurrent.Callable<T>> r1) throws java.lang.InterruptedException {
            r0 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r0.f13373a
            java.util.List r0 = r0.invokeAll(r1)
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> java.util.List<java.util.concurrent.Future<T>> invokeAll(java.util.Collection<? extends java.util.concurrent.Callable<T>> r1, long r2, java.util.concurrent.TimeUnit r4) throws java.lang.InterruptedException {
            r0 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r0.f13373a
            java.util.List r0 = r0.invokeAll(r1, r2, r4)
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(java.util.Collection<? extends java.util.concurrent.Callable<T>> r1) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
            r0 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r0.f13373a
            java.lang.Object r0 = r0.invokeAny(r1)
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(java.util.Collection<? extends java.util.concurrent.Callable<T>> r1, long r2, java.util.concurrent.TimeUnit r4) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
            r0 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r0.f13373a
            java.lang.Object r0 = r0.invokeAny(r1, r2, r4)
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
            r0 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r0.f13373a
            boolean r0 = r0.isShutdown()
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
            r0 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r0.f13373a
            boolean r0 = r0.isTerminated()
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
            r0 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r0.f13373a
            r0.shutdown()
            return
    }

    @Override // java.util.concurrent.ExecutorService
    public final java.util.List<java.lang.Runnable> shutdownNow() {
            r0 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r0.f13373a
            java.util.List r0 = r0.shutdownNow()
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final java.util.concurrent.Future<?> submit(java.lang.Runnable r1) {
            r0 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r0.f13373a
            java.util.concurrent.Future r0 = r0.submit(r1)
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> java.util.concurrent.Future<T> submit(java.lang.Runnable r1, T r2) {
            r0 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r0.f13373a
            java.util.concurrent.Future r0 = r0.submit(r1, r2)
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> java.util.concurrent.Future<T> submit(java.util.concurrent.Callable<T> r1) {
            r0 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r0.f13373a
            java.util.concurrent.Future r0 = r0.submit(r1)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r0.f13373a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
