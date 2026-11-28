package p095e5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e5.b.a f57116c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.LinkedHashMap f57117d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.locks.ReentrantLock f57118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p095e5.c f57119b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            e5.b$a r0 = new e5.b$a
            r0.<init>()
            p095e5.b.f57116c = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            p095e5.b.f57117d = r0
            return
    }

    public b(java.lang.String r4, boolean r5) {
            r3 = this;
            java.lang.String r0 = "filename"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>()
            e5.b$a r0 = p095e5.b.f57116c
            monitor-enter(r0)
            java.util.LinkedHashMap r1 = p095e5.b.f57117d     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r2 = r1.get(r4)     // Catch: java.lang.Throwable -> L1c
            if (r2 != 0) goto L1e
            java.util.concurrent.locks.ReentrantLock r2 = new java.util.concurrent.locks.ReentrantLock     // Catch: java.lang.Throwable -> L1c
            r2.<init>()     // Catch: java.lang.Throwable -> L1c
            r1.put(r4, r2)     // Catch: java.lang.Throwable -> L1c
            goto L1e
        L1c:
            r3 = move-exception
            goto L2f
        L1e:
            java.util.concurrent.locks.ReentrantLock r2 = (java.util.concurrent.locks.ReentrantLock) r2     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r0)
            r3.f57118a = r2
            if (r5 == 0) goto L2b
            e5.c r5 = new e5.c
            r5.<init>(r4)
            goto L2c
        L2b:
            r5 = 0
        L2c:
            r3.f57119b = r5
            return
        L2f:
            monitor-exit(r0)
            throw r3
    }
}
