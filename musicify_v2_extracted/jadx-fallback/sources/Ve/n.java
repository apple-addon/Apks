package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {
    public static <TResult> TResult a(Ve.k<TResult> r2) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
            java.lang.String r0 = "Must not be called on the main application thread"
            p283ne.C5538m.g(r0)
            android.os.Looper r0 = android.os.Looper.myLooper()
            if (r0 == 0) goto L24
            java.lang.Thread r0 = r0.getThread()
            java.lang.String r0 = r0.getName()
            java.lang.String r1 = "GoogleApiHandler"
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 != 0) goto L1c
            goto L24
        L1c:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Must not be called on GoogleApiHandler thread."
            r2.<init>(r0)
            throw r2
        L24:
            java.lang.String r0 = "Task must not be null"
            p283ne.C5538m.i(r2, r0)
            boolean r0 = r2.n()
            if (r0 == 0) goto L34
            java.lang.Object r2 = g(r2)
            return r2
        L34:
            O6.a r0 = new O6.a
            r0.<init>()
            Ve.D r1 = Ve.m.f24189b
            r2.g(r1, r0)
            r2.e(r1, r0)
            r2.a(r1, r0)
            java.lang.Object r0 = r0.f14777a
            java.util.concurrent.CountDownLatch r0 = (java.util.concurrent.CountDownLatch) r0
            r0.await()
            java.lang.Object r2 = g(r2)
            return r2
    }

    public static <TResult> TResult b(Ve.k<TResult> r2, long r3, java.util.concurrent.TimeUnit r5) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
            java.lang.String r0 = "Must not be called on the main application thread"
            p283ne.C5538m.g(r0)
            android.os.Looper r0 = android.os.Looper.myLooper()
            if (r0 == 0) goto L24
            java.lang.Thread r0 = r0.getThread()
            java.lang.String r0 = r0.getName()
            java.lang.String r1 = "GoogleApiHandler"
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 != 0) goto L1c
            goto L24
        L1c:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Must not be called on GoogleApiHandler thread."
            r2.<init>(r3)
            throw r2
        L24:
            java.lang.String r0 = "Task must not be null"
            p283ne.C5538m.i(r2, r0)
            java.lang.String r0 = "TimeUnit must not be null"
            p283ne.C5538m.i(r5, r0)
            boolean r0 = r2.n()
            if (r0 == 0) goto L39
            java.lang.Object r2 = g(r2)
            return r2
        L39:
            O6.a r0 = new O6.a
            r0.<init>()
            Ve.D r1 = Ve.m.f24189b
            r2.g(r1, r0)
            r2.e(r1, r0)
            r2.a(r1, r0)
            java.lang.Object r0 = r0.f14777a
            java.util.concurrent.CountDownLatch r0 = (java.util.concurrent.CountDownLatch) r0
            boolean r3 = r0.await(r3, r5)
            if (r3 == 0) goto L58
            java.lang.Object r2 = g(r2)
            return r2
        L58:
            java.util.concurrent.TimeoutException r2 = new java.util.concurrent.TimeoutException
            java.lang.String r3 = "Timed out waiting for Task"
            r2.<init>(r3)
            throw r2
    }

    @java.lang.Deprecated
    public static Ve.F c(java.util.concurrent.Executor r3, java.util.concurrent.Callable r4) {
            java.lang.String r0 = "Executor must not be null"
            p283ne.C5538m.i(r3, r0)
            Ve.F r0 = new Ve.F
            r0.<init>()
            Re.U2 r1 = new Re.U2
            r2 = 1
            r1.<init>(r0, r2, r4)
            r3.execute(r1)
            return r0
    }

    public static Ve.F d(java.lang.Exception r1) {
            Ve.F r0 = new Ve.F
            r0.<init>()
            r0.t(r1)
            return r0
    }

    public static Ve.F e(java.lang.Object r1) {
            Ve.F r0 = new Ve.F
            r0.<init>()
            r0.r(r1)
            return r0
    }

    public static Ve.F f(java.util.List r4) {
            if (r4 == 0) goto L4f
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L9
            goto L4f
        L9:
            java.util.Iterator r0 = r4.iterator()
        Ld:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L24
            java.lang.Object r1 = r0.next()
            Ve.k r1 = (Ve.k) r1
            if (r1 == 0) goto L1c
            goto Ld
        L1c:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r0 = "null tasks are not accepted"
            r4.<init>(r0)
            throw r4
        L24:
            Ve.F r0 = new Ve.F
            r0.<init>()
            Ve.o r1 = new Ve.o
            int r2 = r4.size()
            r1.<init>(r2, r0)
            java.util.Iterator r4 = r4.iterator()
        L36:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L4e
            java.lang.Object r2 = r4.next()
            Ve.k r2 = (Ve.k) r2
            Ve.D r3 = Ve.m.f24189b
            r2.g(r3, r1)
            r2.e(r3, r1)
            r2.a(r3, r1)
            goto L36
        L4e:
            return r0
        L4f:
            r4 = 0
            Ve.F r4 = e(r4)
            return r4
    }

    public static java.lang.Object g(Ve.k r1) throws java.util.concurrent.ExecutionException {
            boolean r0 = r1.o()
            if (r0 == 0) goto Lb
            java.lang.Object r1 = r1.k()
            return r1
        Lb:
            boolean r0 = r1.m()
            if (r0 == 0) goto L19
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "Task is already canceled"
            r1.<init>(r0)
            throw r1
        L19:
            java.util.concurrent.ExecutionException r0 = new java.util.concurrent.ExecutionException
            java.lang.Exception r1 = r1.j()
            r0.<init>(r1)
            throw r0
    }
}
