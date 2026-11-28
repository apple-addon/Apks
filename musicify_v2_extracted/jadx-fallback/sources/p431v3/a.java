package p431v3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<D> extends p431v3.b<D> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.concurrent.Executor f77213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile p431v3.a<D>.RunnableC0848a f77214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile p431v3.a<D>.RunnableC0848a f77215i;

    /* JADX INFO: renamed from: v3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class RunnableC0848a extends p431v3.c<D> implements java.lang.Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p431v3.a f77216f;

        public RunnableC0848a(p431v3.a r1) {
                r0 = this;
                r0.f77216f = r1
                r0.<init>()
                return
        }

        @Override // p431v3.c
        public final void a() {
                r4 = this;
                v3.a r4 = r4.f77216f
                ae.f r4 = (p016ae.f) r4
                java.util.Set r0 = r4.f29064k
                java.util.Iterator r0 = r0.iterator()
                boolean r1 = r0.hasNext()
                if (r1 != 0) goto L23
                java.util.concurrent.Semaphore r4 = r4.f29063j     // Catch: java.lang.InterruptedException -> L1b
                java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.InterruptedException -> L1b
                r1 = 0
                r2 = 5
                r4.tryAcquire(r1, r2, r0)     // Catch: java.lang.InterruptedException -> L1b
                goto L22
            L1b:
                java.lang.Thread r4 = java.lang.Thread.currentThread()
                r4.interrupt()
            L22:
                return
            L23:
                java.lang.Object r4 = r0.next()
                ke.g r4 = (p227ke.g) r4
                r4.getClass()
                java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
                r4.<init>()
                throw r4
        }

        @Override // p431v3.c
        public final void b(D r2) {
                r1 = this;
                v3.a r2 = r1.f77216f
                v3.a<D>$a r0 = r2.f77215i
                if (r0 != r1) goto Lf
                android.os.SystemClock.uptimeMillis()
                r1 = 0
                r2.f77215i = r1
                r2.b()
            Lf:
                return
        }

        @Override // p431v3.c
        public final void c(D r4) {
                r3 = this;
                v3.a r0 = r3.f77216f
                v3.a<D>$a r1 = r0.f77214h
                r2 = 0
                if (r1 == r3) goto L14
                v3.a<D>$a r4 = r0.f77215i
                if (r4 != r3) goto L25
                android.os.SystemClock.uptimeMillis()
                r0.f77215i = r2
                r0.b()
                return
            L14:
                boolean r3 = r0.f77220d
                if (r3 == 0) goto L19
                goto L25
            L19:
                android.os.SystemClock.uptimeMillis()
                r0.f77214h = r2
                androidx.loader.app.LoaderManagerImpl$LoaderInfo r3 = r0.f77218b
                if (r3 == 0) goto L25
                r3.onLoadComplete(r0, r4)
            L25:
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                v3.a r0 = r0.f77216f
                r0.b()
                return
        }
    }

    public final void b() {
            r3 = this;
            v3.a<D>$a r0 = r3.f77215i
            if (r0 != 0) goto L50
            v3.a<D>$a r0 = r3.f77214h
            if (r0 == 0) goto L50
            v3.a<D>$a r0 = r3.f77214h
            r0.getClass()
            java.util.concurrent.Executor r0 = r3.f77213g
            if (r0 != 0) goto L15
            java.util.concurrent.Executor r0 = android.os.AsyncTask.THREAD_POOL_EXECUTOR
            r3.f77213g = r0
        L15:
            v3.a<D>$a r0 = r3.f77214h
            java.util.concurrent.Executor r3 = r3.f77213g
            v3.c$e r1 = r0.f77225b
            v3.c$e r2 = v3.c.e.PENDING
            if (r1 == r2) goto L47
            int[] r3 = v3.c.d.f77232a
            v3.c$e r0 = r0.f77225b
            int r0 = r0.ordinal()
            r3 = r3[r0]
            r0 = 1
            if (r3 == r0) goto L3f
            r0 = 2
            if (r3 == r0) goto L37
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "We should never reach this state"
            r3.<init>(r0)
            throw r3
        L37:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot execute task: the task has already been executed (a task can be executed only once)"
            r3.<init>(r0)
            throw r3
        L3f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot execute task: the task is already running."
            r3.<init>(r0)
            throw r3
        L47:
            v3.c$e r1 = v3.c.e.RUNNING
            r0.f77225b = r1
            v3.c$b r0 = r0.f77224a
            r3.execute(r0)
        L50:
            return
    }
}
