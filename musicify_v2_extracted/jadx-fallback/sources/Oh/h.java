package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class h extends zh.l.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ScheduledThreadPoolExecutor f15127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f15128b;

    public h(Oh.i r3) {
            r2 = this;
            r2.<init>()
            boolean r0 = Oh.n.f15138a
            java.util.concurrent.ScheduledThreadPoolExecutor r0 = new java.util.concurrent.ScheduledThreadPoolExecutor
            r1 = 1
            r0.<init>(r1, r3)
            boolean r3 = Oh.n.f15138a
            r0.setRemoveOnCancelPolicy(r3)
            r2.f15127a = r0
            return
    }

    @Override // zh.l.b
    public final Ah.b b(java.lang.Runnable r4) {
            r3 = this;
            r0 = 0
            r2 = 0
            Ah.b r3 = r3.c(r4, r0, r2)
            return r3
    }

    @Override // zh.l.b
    public final Ah.b c(java.lang.Runnable r7, long r8, java.util.concurrent.TimeUnit r10) {
            r6 = this;
            boolean r0 = r6.f15128b
            if (r0 == 0) goto L7
            Eh.c r6 = Eh.c.INSTANCE
            return r6
        L7:
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r10
            Oh.l r6 = r0.f(r1, r2, r4, r5)
            return r6
    }

    @Override // Ah.b
    public final void dispose() {
            r1 = this;
            boolean r0 = r1.f15128b
            if (r0 != 0) goto Lc
            r0 = 1
            r1.f15128b = r0
            java.util.concurrent.ScheduledThreadPoolExecutor r1 = r1.f15127a
            r1.shutdownNow()
        Lc:
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r0 = this;
            boolean r0 = r0.f15128b
            return r0
    }

    public final Oh.l f(java.lang.Runnable r4, long r5, java.util.concurrent.TimeUnit r7, Ah.c r8) {
            r3 = this;
            Oh.l r0 = new Oh.l
            r1 = 1
            r0.<init>(r4, r8, r1)
            if (r8 == 0) goto Lf
            boolean r4 = r8.c(r0)
            if (r4 != 0) goto Lf
            goto L2d
        Lf:
            r1 = 0
            int r4 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            java.util.concurrent.ScheduledThreadPoolExecutor r3 = r3.f15127a
            if (r4 > 0) goto L1c
            java.util.concurrent.Future r3 = r3.submit(r0)     // Catch: java.util.concurrent.RejectedExecutionException -> L24
            goto L20
        L1c:
            java.util.concurrent.ScheduledFuture r3 = r3.schedule(r0, r5, r7)     // Catch: java.util.concurrent.RejectedExecutionException -> L24
        L20:
            r0.a(r3)     // Catch: java.util.concurrent.RejectedExecutionException -> L24
            return r0
        L24:
            r3 = move-exception
            if (r8 == 0) goto L2a
            r8.a(r0)
        L2a:
            Vh.a.a(r3)
        L2d:
            return r0
    }
}
