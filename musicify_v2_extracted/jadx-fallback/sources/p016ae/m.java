package p016ae;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p343qe.a f29068a = null;

    static {
            qe.a r0 = new qe.a
            r1 = 0
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.String r2 = "GoogleSignInCommon"
            r0.<init>(r2, r1)
            p016ae.m.f29068a = r0
            return
    }

    public static void a(android.content.Context r2) {
            ae.n r2 = p016ae.n.a(r2)
            r2.b()
            java.util.Set r2 = p227ke.g.f62881a
            monitor-enter(r2)
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L42
            java.util.Iterator r2 = r2.iterator()
            boolean r0 = r2.hasNext()
            if (r0 != 0) goto L33
            java.lang.Object r0 = p245le.C5400e.f64401T
            monitor-enter(r0)
            le.e r2 = p245le.C5400e.f64402U     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto L2f
            java.util.concurrent.atomic.AtomicInteger r1 = r2.f64413j     // Catch: java.lang.Throwable -> L2d
            r1.incrementAndGet()     // Catch: java.lang.Throwable -> L2d
            Ge.f r2 = r2.f64403H     // Catch: java.lang.Throwable -> L2d
            r1 = 10
            android.os.Message r1 = r2.obtainMessage(r1)     // Catch: java.lang.Throwable -> L2d
            r2.sendMessageAtFrontOfQueue(r1)     // Catch: java.lang.Throwable -> L2d
            goto L2f
        L2d:
            r2 = move-exception
            goto L31
        L2f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
            return
        L31:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
            throw r2
        L33:
            java.lang.Object r2 = r2.next()
            ke.g r2 = (p227ke.g) r2
            r2.getClass()
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            r2.<init>()
            throw r2
        L42:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L42
            throw r0
    }
}
