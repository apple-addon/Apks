package wk;

/* JADX INFO: renamed from: wk.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C6712b extends wk.J {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.util.concurrent.locks.ReentrantLock f82402h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.util.concurrent.locks.Condition f82403i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f82404j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f82405k = 0;
    public static wk.C6712b l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f82406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public wk.C6712b f82407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f82408g;

    /* JADX INFO: renamed from: wk.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final void a(wk.C6712b r5, long r6, boolean r8) {
                java.util.concurrent.locks.ReentrantLock r0 = wk.C6712b.f82402h
                wk.b r0 = wk.C6712b.l
                if (r0 != 0) goto L1b
                wk.b r0 = new wk.b
                r0.<init>()
                wk.C6712b.l = r0
                wk.b$b r0 = new wk.b$b
                java.lang.String r1 = "Okio Watchdog"
                r0.<init>(r1)
                r1 = 1
                r0.setDaemon(r1)
                r0.start()
            L1b:
                long r0 = java.lang.System.nanoTime()
                r2 = 0
                int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                if (r2 == 0) goto L34
                if (r8 == 0) goto L34
                long r2 = r5.c()
                long r2 = r2 - r0
                long r6 = java.lang.Math.min(r6, r2)
                long r6 = r6 + r0
                r5.f82408g = r6
                goto L42
            L34:
                if (r2 == 0) goto L3a
                long r6 = r6 + r0
                r5.f82408g = r6
                goto L42
            L3a:
                if (r8 == 0) goto L69
                long r6 = r5.c()
                r5.f82408g = r6
            L42:
                long r6 = r5.f82408g
                long r6 = r6 - r0
                wk.b r8 = wk.C6712b.l
                kotlin.jvm.internal.l.d(r8)
            L4a:
                wk.b r2 = r8.f82407f
                if (r2 == 0) goto L5b
                long r3 = r2.f82408g
                long r3 = r3 - r0
                int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r3 >= 0) goto L56
                goto L5b
            L56:
                kotlin.jvm.internal.l.d(r2)
                r8 = r2
                goto L4a
            L5b:
                r5.f82407f = r2
                r8.f82407f = r5
                wk.b r5 = wk.C6712b.l
                if (r8 != r5) goto L68
                java.util.concurrent.locks.Condition r5 = wk.C6712b.f82403i
                r5.signal()
            L68:
                return
            L69:
                java.lang.AssertionError r5 = new java.lang.AssertionError
                r5.<init>()
                throw r5
        }

        public static wk.C6712b b() throws java.lang.InterruptedException {
                wk.b r0 = wk.C6712b.l
                kotlin.jvm.internal.l.d(r0)
                wk.b r0 = r0.f82407f
                r1 = 0
                if (r0 != 0) goto L2f
                long r2 = java.lang.System.nanoTime()
                java.util.concurrent.locks.Condition r0 = wk.C6712b.f82403i
                long r4 = wk.C6712b.f82404j
                java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS
                r0.await(r4, r6)
                wk.b r0 = wk.C6712b.l
                kotlin.jvm.internal.l.d(r0)
                wk.b r0 = r0.f82407f
                if (r0 != 0) goto L2e
                long r4 = java.lang.System.nanoTime()
                long r4 = r4 - r2
                long r2 = wk.C6712b.f82405k
                int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r0 < 0) goto L2e
                wk.b r0 = wk.C6712b.l
                return r0
            L2e:
                return r1
            L2f:
                long r2 = java.lang.System.nanoTime()
                long r4 = r0.f82408g
                long r4 = r4 - r2
                r2 = 0
                int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r2 <= 0) goto L44
                java.util.concurrent.locks.Condition r0 = wk.C6712b.f82403i
                java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
                r0.await(r4, r2)
                return r1
            L44:
                wk.b r2 = wk.C6712b.l
                kotlin.jvm.internal.l.d(r2)
                wk.b r3 = r0.f82407f
                r2.f82407f = r3
                r0.f82407f = r1
                r1 = 2
                r0.f82406e = r1
                return r0
        }
    }

    /* JADX INFO: renamed from: wk.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0874b extends java.lang.Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
                r2 = this;
            L0:
                java.util.concurrent.locks.ReentrantLock r2 = wk.C6712b.f82402h     // Catch: java.lang.InterruptedException -> L0
                java.util.concurrent.locks.ReentrantLock r2 = wk.C6712b.f82402h     // Catch: java.lang.InterruptedException -> L0
                r2.lock()     // Catch: java.lang.InterruptedException -> L0
                wk.b r0 = wk.C6712b.a.b()     // Catch: java.lang.Throwable -> L21
                wk.b r1 = wk.C6712b.l     // Catch: java.lang.Throwable -> L21
                if (r0 != r1) goto L16
                r0 = 0
                wk.C6712b.l = r0     // Catch: java.lang.Throwable -> L21
                r2.unlock()     // Catch: java.lang.InterruptedException -> L0
                return
            L16:
                kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L21
                r2.unlock()     // Catch: java.lang.InterruptedException -> L0
                if (r0 == 0) goto L0
                r0.j()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L21:
                r0 = move-exception
                r2.unlock()     // Catch: java.lang.InterruptedException -> L0
                throw r0     // Catch: java.lang.InterruptedException -> L0
        }
    }

    static {
            java.util.concurrent.locks.ReentrantLock r0 = new java.util.concurrent.locks.ReentrantLock
            r0.<init>()
            wk.C6712b.f82402h = r0
            java.util.concurrent.locks.Condition r0 = r0.newCondition()
            java.lang.String r1 = "newCondition(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            wk.C6712b.f82403i = r0
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r1 = 60
            long r0 = r0.toMillis(r1)
            wk.C6712b.f82404j = r0
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r0 = r2.toNanos(r0)
            wk.C6712b.f82405k = r0
            return
    }

    public final void h() {
            r5 = this;
            long r0 = r5.f82396c
            boolean r2 = r5.f82394a
            r3 = 0
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 != 0) goto Ld
            if (r2 != 0) goto Ld
            return
        Ld:
            java.util.concurrent.locks.ReentrantLock r3 = wk.C6712b.f82402h
            r3.lock()
            int r4 = r5.f82406e     // Catch: java.lang.Throwable -> L22
            if (r4 != 0) goto L24
            r4 = 1
            r5.f82406e = r4     // Catch: java.lang.Throwable -> L22
            wk.C6712b.a.a(r5, r0, r2)     // Catch: java.lang.Throwable -> L22
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L22
            r3.unlock()
            return
        L22:
            r5 = move-exception
            goto L2c
        L24:
            java.lang.String r5 = "Unbalanced enter/exit"
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L22
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L22
            throw r0     // Catch: java.lang.Throwable -> L22
        L2c:
            r3.unlock()
            throw r5
    }

    public final boolean i() {
            r4 = this;
            java.util.concurrent.locks.ReentrantLock r0 = wk.C6712b.f82402h
            r0.lock()
            int r1 = r4.f82406e     // Catch: java.lang.Throwable -> L32
            r2 = 0
            r4.f82406e = r2     // Catch: java.lang.Throwable -> L32
            r3 = 1
            if (r1 != r3) goto L2a
            wk.b r1 = wk.C6712b.l     // Catch: java.lang.Throwable -> L32
        Lf:
            if (r1 == 0) goto L22
            wk.b r3 = r1.f82407f     // Catch: java.lang.Throwable -> L32
            if (r3 != r4) goto L20
            wk.b r3 = r4.f82407f     // Catch: java.lang.Throwable -> L32
            r1.f82407f = r3     // Catch: java.lang.Throwable -> L32
            r1 = 0
            r4.f82407f = r1     // Catch: java.lang.Throwable -> L32
            r0.unlock()
            return r2
        L20:
            r1 = r3
            goto Lf
        L22:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L32
            java.lang.String r1 = "node was not found in the queue"
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L32
            throw r4     // Catch: java.lang.Throwable -> L32
        L2a:
            r4 = 2
            if (r1 != r4) goto L2e
            r2 = r3
        L2e:
            r0.unlock()
            return r2
        L32:
            r4 = move-exception
            r0.unlock()
            throw r4
    }

    public void j() {
            r0 = this;
            return
    }
}
