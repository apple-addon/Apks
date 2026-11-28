package p186ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static p186ie.z f59835e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f59836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ScheduledExecutorService f59837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p186ie.t f59838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59839d;

    public z(android.content.Context r2, java.util.concurrent.ScheduledExecutorService r3) {
            r1 = this;
            r1.<init>()
            ie.t r0 = new ie.t
            r0.<init>(r1)
            r1.f59838c = r0
            r0 = 1
            r1.f59839d = r0
            r1.f59837b = r3
            android.content.Context r2 = r2.getApplicationContext()
            r1.f59836a = r2
            return
    }

    public static synchronized p186ie.z a(android.content.Context r4) {
            java.lang.Class<ie.z> r0 = p186ie.z.class
            monitor-enter(r0)
            ie.z r1 = p186ie.z.f59835e     // Catch: java.lang.Throwable -> L1f
            if (r1 != 0) goto L21
            ie.z r1 = new ie.z     // Catch: java.lang.Throwable -> L1f
            te.b r2 = new te.b     // Catch: java.lang.Throwable -> L1f
            java.lang.String r3 = "MessengerIpcClient"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L1f
            r3 = 1
            java.util.concurrent.ScheduledExecutorService r2 = java.util.concurrent.Executors.newScheduledThreadPool(r3, r2)     // Catch: java.lang.Throwable -> L1f
            java.util.concurrent.ScheduledExecutorService r2 = java.util.concurrent.Executors.unconfigurableScheduledExecutorService(r2)     // Catch: java.lang.Throwable -> L1f
            r1.<init>(r4, r2)     // Catch: java.lang.Throwable -> L1f
            p186ie.z.f59835e = r1     // Catch: java.lang.Throwable -> L1f
            goto L21
        L1f:
            r4 = move-exception
            goto L25
        L21:
            ie.z r4 = p186ie.z.f59835e     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)
            return r4
        L25:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            throw r4
    }

    public final synchronized Ve.F b(p186ie.w r3) {
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = "MessengerIpcClient"
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto L16
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L14
            java.lang.String r1 = "Queueing "
            r1.concat(r0)     // Catch: java.lang.Throwable -> L14
            goto L16
        L14:
            r3 = move-exception
            goto L2e
        L16:
            ie.t r0 = r2.f59838c     // Catch: java.lang.Throwable -> L14
            boolean r0 = r0.d(r3)     // Catch: java.lang.Throwable -> L14
            if (r0 != 0) goto L28
            ie.t r0 = new ie.t     // Catch: java.lang.Throwable -> L14
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L14
            r2.f59838c = r0     // Catch: java.lang.Throwable -> L14
            r0.d(r3)     // Catch: java.lang.Throwable -> L14
        L28:
            Ve.l r3 = r3.f59832b     // Catch: java.lang.Throwable -> L14
            Ve.F r3 = r3.f24187a     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)
            return r3
        L2e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r3
    }
}
