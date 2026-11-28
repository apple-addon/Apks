package Zf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends Zf.t implements java.util.concurrent.ScheduledExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ScheduledExecutorService f28435b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<V> extends Zf.k.a<V> implements java.util.concurrent.ScheduledFuture {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.ScheduledFuture<?> f28436b;

        public a(Zf.b r1, java.util.concurrent.ScheduledFuture r2) {
                r0 = this;
                r0.<init>(r1)
                r0.f28436b = r2
                return
        }

        @Override // Zf.j, java.util.concurrent.Future
        public final boolean cancel(boolean r2) {
                r1 = this;
                boolean r0 = super.cancel(r2)
                if (r0 == 0) goto Lb
                java.util.concurrent.ScheduledFuture<?> r1 = r1.f28436b
                r1.cancel(r2)
            Lb:
                return r0
        }

        @Override // java.lang.Comparable
        public final int compareTo(java.util.concurrent.Delayed r1) {
                r0 = this;
                java.util.concurrent.Delayed r1 = (java.util.concurrent.Delayed) r1
                java.util.concurrent.ScheduledFuture<?> r0 = r0.f28436b
                int r0 = r0.compareTo(r1)
                return r0
        }

        @Override // java.util.concurrent.Delayed
        public final long getDelay(java.util.concurrent.TimeUnit r1) {
                r0 = this;
                java.util.concurrent.ScheduledFuture<?> r0 = r0.f28436b
                long r0 = r0.getDelay(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Zf.b.i<java.lang.Void> implements java.lang.Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.lang.Runnable f28437h;

        public b(java.lang.Runnable r1) {
                r0 = this;
                r0.<init>()
                r1.getClass()
                r0.f28437h = r1
                return
        }

        @Override // Zf.b
        public final java.lang.String j() {
                r2 = this;
                java.lang.Runnable r2 = r2.f28437h
                java.lang.String r2 = java.lang.String.valueOf(r2)
                int r0 = r2.length()
                int r0 = r0 + 7
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r0)
                java.lang.String r0 = "task=["
                r1.append(r0)
                r1.append(r2)
                java.lang.String r2 = "]"
                r1.append(r2)
                java.lang.String r2 = r1.toString()
                return r2
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                java.lang.Runnable r0 = r1.f28437h     // Catch: java.lang.Throwable -> L6
                r0.run()     // Catch: java.lang.Throwable -> L6
                return
            L6:
                r0 = move-exception
                r1.m(r0)
                java.lang.Object r1 = Tf.t.f21515a
                boolean r1 = r0 instanceof java.lang.RuntimeException
                if (r1 != 0) goto L1d
                boolean r1 = r0 instanceof java.lang.Error
                if (r1 != 0) goto L1a
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                r1.<init>(r0)
                throw r1
            L1a:
                java.lang.Error r0 = (java.lang.Error) r0
                throw r0
            L1d:
                java.lang.RuntimeException r0 = (java.lang.RuntimeException) r0
                throw r0
        }
    }

    public u(java.util.concurrent.ScheduledExecutorService r1) {
            r0 = this;
            r0.<init>(r1)
            r0.f28435b = r1
            return
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final java.util.concurrent.ScheduledFuture schedule(java.lang.Runnable r3, long r4, java.util.concurrent.TimeUnit r6) {
            r2 = this;
            Zf.w r0 = new Zf.w
            r1 = 0
            java.util.concurrent.Callable r3 = java.util.concurrent.Executors.callable(r3, r1)
            r0.<init>(r3)
            java.util.concurrent.ScheduledExecutorService r2 = r2.f28435b
            java.util.concurrent.ScheduledFuture r2 = r2.schedule(r0, r4, r6)
            Zf.u$a r3 = new Zf.u$a
            r3.<init>(r0, r2)
            return r3
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final java.util.concurrent.ScheduledFuture schedule(java.util.concurrent.Callable r2, long r3, java.util.concurrent.TimeUnit r5) {
            r1 = this;
            Zf.w r0 = new Zf.w
            r0.<init>(r2)
            java.util.concurrent.ScheduledExecutorService r1 = r1.f28435b
            java.util.concurrent.ScheduledFuture r1 = r1.schedule(r0, r3, r5)
            Zf.u$a r2 = new Zf.u$a
            r2.<init>(r0, r1)
            return r2
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final java.util.concurrent.ScheduledFuture scheduleAtFixedRate(java.lang.Runnable r2, long r3, long r5, java.util.concurrent.TimeUnit r7) {
            r1 = this;
            r0 = r2
            Zf.u$b r2 = new Zf.u$b
            r2.<init>(r0)
            java.util.concurrent.ScheduledExecutorService r1 = r1.f28435b
            java.util.concurrent.ScheduledFuture r1 = r1.scheduleAtFixedRate(r2, r3, r5, r7)
            Zf.u$a r3 = new Zf.u$a
            r3.<init>(r2, r1)
            return r3
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final java.util.concurrent.ScheduledFuture scheduleWithFixedDelay(java.lang.Runnable r2, long r3, long r5, java.util.concurrent.TimeUnit r7) {
            r1 = this;
            r0 = r2
            Zf.u$b r2 = new Zf.u$b
            r2.<init>(r0)
            java.util.concurrent.ScheduledExecutorService r1 = r1.f28435b
            java.util.concurrent.ScheduledFuture r1 = r1.scheduleWithFixedDelay(r2, r3, r5, r7)
            Zf.u$a r3 = new Zf.u$a
            r3.<init>(r2, r1)
            return r3
    }
}
