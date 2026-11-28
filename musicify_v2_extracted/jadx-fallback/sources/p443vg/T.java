package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.concurrent.ExecutorService f77793a = null;

    static {
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r1 = 1
            r0.<init>(r1)
            vg.G r10 = new vg.G
            r10.<init>(r0)
            java.util.concurrent.ThreadPoolExecutor$DiscardPolicy r11 = new java.util.concurrent.ThreadPoolExecutor$DiscardPolicy
            r11.<init>()
            java.util.concurrent.ThreadPoolExecutor r3 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.LinkedBlockingQueue r9 = new java.util.concurrent.LinkedBlockingQueue
            r9.<init>()
            r4 = 1
            r5 = 1
            r6 = 0
            r3.<init>(r4, r5, r6, r8, r9, r10, r11)
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.unconfigurableExecutorService(r3)
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
            java.lang.Thread r2 = new java.lang.Thread
            vg.H r3 = new vg.H
            r3.<init>(r0)
            java.lang.String r4 = "Crashlytics Shutdown Hook for awaitEvenIfOnMainThread task continuation executor"
            r2.<init>(r3, r4)
            r1.addShutdownHook(r2)
            p443vg.T.f77793a = r0
            return
    }

    @java.lang.Deprecated
    public static void a(Ve.k r4) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException {
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r1 = 1
            r0.<init>(r1)
            C2.g r1 = new C2.g
            r1.<init>(r0)
            java.util.concurrent.ExecutorService r2 = p443vg.T.f77793a
            r4.h(r2, r1)
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            android.os.Looper r2 = android.os.Looper.myLooper()
            if (r1 != r2) goto L22
            r1 = 3000(0xbb8, double:1.482E-320)
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            r0.await(r1, r3)
            goto L29
        L22:
            r1 = 4000(0xfa0, double:1.9763E-320)
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            r0.await(r1, r3)
        L29:
            boolean r0 = r4.o()
            if (r0 == 0) goto L33
            r4.k()
            return
        L33:
            boolean r0 = r4.m()
            if (r0 != 0) goto L4f
            boolean r0 = r4.n()
            if (r0 == 0) goto L49
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.Exception r4 = r4.j()
            r0.<init>(r4)
            throw r0
        L49:
            java.util.concurrent.TimeoutException r4 = new java.util.concurrent.TimeoutException
            r4.<init>()
            throw r4
        L4f:
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "Task is already canceled"
            r4.<init>(r0)
            throw r4
    }
}
