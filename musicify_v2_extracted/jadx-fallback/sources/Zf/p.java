package Zf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p<T> extends java.util.concurrent.atomic.AtomicReference<java.lang.Runnable> implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Zf.p.b f28429a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Zf.p.b f28430b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.util.concurrent.locks.AbstractOwnableSynchronizer implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Zf.p<?> f28431a;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public a(Zf.p r1) {
                r0 = this;
                r0.<init>()
                r0.f28431a = r1
                return
        }

        public static void a(Zf.p.a r0, java.lang.Thread r1) {
                r0.setExclusiveOwnerThread(r1)
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                Zf.p<?> r0 = r0.f28431a
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements java.lang.Runnable {
        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                return
        }
    }

    static {
            Zf.p$b r0 = new Zf.p$b
            r0.<init>()
            Zf.p.f28429a = r0
            Zf.p$b r0 = new Zf.p$b
            r0.<init>()
            Zf.p.f28430b = r0
            return
    }

    public abstract void a(java.lang.Throwable r1);

    public abstract void b(T r1);

    public abstract boolean c();

    public abstract T d() throws java.lang.Exception;

    public abstract java.lang.String e();

    public final void f(java.lang.Thread r9) {
            r8 = this;
            java.lang.Object r0 = r8.get()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r1 = 0
            r2 = 0
            r3 = r1
            r4 = r3
        La:
            boolean r5 = r0 instanceof Zf.p.a
            Zf.p$b r6 = Zf.p.f28430b
            if (r5 != 0) goto L19
            if (r0 != r6) goto L13
            goto L19
        L13:
            if (r3 == 0) goto L18
            r9.interrupt()
        L18:
            return
        L19:
            if (r5 == 0) goto L1e
            r2 = r0
            Zf.p$a r2 = (Zf.p.a) r2
        L1e:
            r5 = 1
            int r4 = r4 + r5
            r7 = 1000(0x3e8, float:1.401E-42)
            if (r4 <= r7) goto L3c
            if (r0 == r6) goto L2c
            boolean r0 = r8.compareAndSet(r0, r6)
            if (r0 == 0) goto L3f
        L2c:
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L37
            if (r3 == 0) goto L35
            goto L37
        L35:
            r3 = r1
            goto L38
        L37:
            r3 = r5
        L38:
            java.util.concurrent.locks.LockSupport.park(r2)
            goto L3f
        L3c:
            java.lang.Thread.yield()
        L3f:
            java.lang.Object r0 = r8.get()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            goto La
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r1 = 0
            boolean r2 = r4.compareAndSet(r1, r0)
            if (r2 != 0) goto Lc
            goto L37
        Lc:
            boolean r2 = r4.c()
            Zf.p$b r3 = Zf.p.f28429a
            if (r2 != 0) goto L29
            java.lang.Object r1 = r4.d()     // Catch: java.lang.Throwable -> L19
            goto L29
        L19:
            r1 = move-exception
            boolean r3 = r4.compareAndSet(r0, r3)
            if (r3 != 0) goto L23
            r4.f(r0)
        L23:
            if (r2 != 0) goto L37
            r4.a(r1)
            goto L37
        L29:
            boolean r3 = r4.compareAndSet(r0, r3)
            if (r3 != 0) goto L32
            r4.f(r0)
        L32:
            if (r2 != 0) goto L37
            r4.b(r1)
        L37:
            return
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final java.lang.String toString() {
            r3 = this;
            java.lang.Object r0 = r3.get()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            Zf.p$b r1 = Zf.p.f28429a
            if (r0 != r1) goto Ld
            java.lang.String r0 = "running=[DONE]"
            goto L3d
        Ld:
            boolean r1 = r0 instanceof Zf.p.a
            if (r1 == 0) goto L14
            java.lang.String r0 = "running=[INTERRUPTED]"
            goto L3d
        L14:
            boolean r1 = r0 instanceof java.lang.Thread
            if (r1 == 0) goto L3b
            java.lang.Thread r0 = (java.lang.Thread) r0
            java.lang.String r0 = r0.getName()
            r1 = 21
            int r1 = A.c.c(r1, r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.String r1 = "running=[RUNNING ON "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = "]"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            goto L3d
        L3b:
            java.lang.String r0 = "running=[NOT STARTED YET]"
        L3d:
            java.lang.String r3 = r3.e()
            r1 = 2
            int r1 = A.c.c(r1, r0)
            int r1 = A.c.c(r1, r3)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r0)
            java.lang.String r0 = ", "
            r2.append(r0)
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            return r3
    }
}
