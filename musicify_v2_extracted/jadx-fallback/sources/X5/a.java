package X5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final X5.a f25787a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static X5.g f25788b;

    static {
            X5.a r0 = new X5.a
            r0.<init>()
            X5.a.f25787a = r0
            return
    }

    public static final X5.g a(android.content.Context r3) {
            X5.g r0 = X5.a.f25788b
            if (r0 != 0) goto L31
            X5.a r1 = X5.a.f25787a
            monitor-enter(r1)
            X5.g r0 = X5.a.f25788b     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto Ld
            monitor-exit(r1)
            return r0
        Ld:
            android.content.Context r0 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L18
            boolean r2 = r0 instanceof X5.h     // Catch: java.lang.Throwable -> L18
            if (r2 == 0) goto L1a
            X5.h r0 = (X5.h) r0     // Catch: java.lang.Throwable -> L18
            goto L1b
        L18:
            r3 = move-exception
            goto L2f
        L1a:
            r0 = 0
        L1b:
            if (r0 == 0) goto L22
            X5.n r3 = r0.a()     // Catch: java.lang.Throwable -> L18
            goto L2b
        L22:
            X5.g$a r0 = new X5.g$a     // Catch: java.lang.Throwable -> L18
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L18
            X5.n r3 = r0.a()     // Catch: java.lang.Throwable -> L18
        L2b:
            X5.a.f25788b = r3     // Catch: java.lang.Throwable -> L18
            monitor-exit(r1)
            return r3
        L2f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L18
            throw r3
        L31:
            return r0
    }
}
