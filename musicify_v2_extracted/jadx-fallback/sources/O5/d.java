package O5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J4.C1434n f14772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N5.X f14773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f14774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f14775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.LinkedHashMap f14776e;

    public d(J4.C1434n r4, N5.X r5) {
            r3 = this;
            java.lang.String r0 = "runnableScheduler"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MINUTES
            r1 = 90
            long r0 = r0.toMillis(r1)
            r3.<init>()
            r3.f14772a = r4
            r3.f14773b = r5
            r3.f14774c = r0
            java.lang.Object r4 = new java.lang.Object
            r4.<init>()
            r3.f14775d = r4
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            r3.f14776e = r4
            return
    }

    public final void a(N5.C1670v r3) {
            r2 = this;
            java.lang.String r0 = "token"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r0 = r2.f14775d
            monitor-enter(r0)
            java.util.LinkedHashMap r1 = r2.f14776e     // Catch: java.lang.Throwable -> L19
            java.lang.Object r3 = r1.remove(r3)     // Catch: java.lang.Throwable -> L19
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)
            if (r3 == 0) goto L18
            J4.n r2 = r2.f14772a
            r2.a(r3)
        L18:
            return
        L19:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }

    public final void b(N5.C1670v r4) {
            r3 = this;
            java.lang.String r0 = "token"
            kotlin.jvm.internal.l.g(r4, r0)
            I3.Z r0 = new I3.Z
            r1 = 2
            r0.<init>(r3, r1, r4)
            java.lang.Object r1 = r3.f14775d
            monitor-enter(r1)
            java.util.LinkedHashMap r2 = r3.f14776e     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r4 = r2.put(r4, r0)     // Catch: java.lang.Throwable -> L1f
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r1)
            J4.n r4 = r3.f14772a
            long r1 = r3.f14774c
            r4.b(r0, r1)
            return
        L1f:
            r3 = move-exception
            monitor-exit(r1)
            throw r3
    }
}
