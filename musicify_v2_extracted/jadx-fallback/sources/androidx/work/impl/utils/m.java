package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements V5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayDeque<androidx.work.impl.utils.m.a> f34103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f34104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Runnable f34105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f34106d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.work.impl.utils.m f34107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Runnable f34108b;

        public a(androidx.work.impl.utils.m r1, java.lang.Runnable r2) {
                r0 = this;
                r0.<init>()
                r0.f34107a = r1
                r0.f34108b = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                java.lang.Runnable r0 = r2.f34108b     // Catch: java.lang.Throwable -> L14
                r0.run()     // Catch: java.lang.Throwable -> L14
                androidx.work.impl.utils.m r0 = r2.f34107a
                java.lang.Object r0 = r0.f34106d
                monitor-enter(r0)
                androidx.work.impl.utils.m r2 = r2.f34107a     // Catch: java.lang.Throwable -> L11
                r2.a()     // Catch: java.lang.Throwable -> L11
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
                return
            L11:
                r2 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
                throw r2
            L14:
                r0 = move-exception
                androidx.work.impl.utils.m r1 = r2.f34107a
                java.lang.Object r1 = r1.f34106d
                monitor-enter(r1)
                androidx.work.impl.utils.m r2 = r2.f34107a     // Catch: java.lang.Throwable -> L21
                r2.a()     // Catch: java.lang.Throwable -> L21
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
                throw r0
            L21:
                r2 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
                throw r2
        }
    }

    public m(java.util.concurrent.ExecutorService r1) {
            r0 = this;
            r0.<init>()
            r0.f34104b = r1
            java.util.ArrayDeque r1 = new java.util.ArrayDeque
            r1.<init>()
            r0.f34103a = r1
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f34106d = r1
            return
    }

    public final void a() {
            r1 = this;
            java.util.ArrayDeque<androidx.work.impl.utils.m$a> r0 = r1.f34103a
            java.lang.Object r0 = r0.poll()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r1.f34105c = r0
            if (r0 == 0) goto L11
            java.util.concurrent.ExecutorService r1 = r1.f34104b
            r1.execute(r0)
        L11:
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r4) {
            r3 = this;
            java.lang.Object r0 = r3.f34106d
            monitor-enter(r0)
            java.util.ArrayDeque<androidx.work.impl.utils.m$a> r1 = r3.f34103a     // Catch: java.lang.Throwable -> L15
            androidx.work.impl.utils.m$a r2 = new androidx.work.impl.utils.m$a     // Catch: java.lang.Throwable -> L15
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L15
            r1.add(r2)     // Catch: java.lang.Throwable -> L15
            java.lang.Runnable r4 = r3.f34105c     // Catch: java.lang.Throwable -> L15
            if (r4 != 0) goto L17
            r3.a()     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r3 = move-exception
            goto L19
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            return
        L19:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            throw r3
    }
}
