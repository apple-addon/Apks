package p423ue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p423ue.c f76878b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p423ue.b f76879a;

    static {
            ue.c r0 = new ue.c
            r0.<init>()
            r1 = 0
            r0.f76879a = r1
            p423ue.c.f76878b = r0
            return
    }

    public static p423ue.b a(android.content.Context r2) {
            ue.c r0 = p423ue.c.f76878b
            monitor-enter(r0)
            ue.b r1 = r0.f76879a     // Catch: java.lang.Throwable -> L12
            if (r1 != 0) goto L1b
            android.content.Context r1 = r2.getApplicationContext()     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L14
            android.content.Context r2 = r2.getApplicationContext()     // Catch: java.lang.Throwable -> L12
            goto L14
        L12:
            r2 = move-exception
            goto L1f
        L14:
            ue.b r1 = new ue.b     // Catch: java.lang.Throwable -> L12
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L12
            r0.f76879a = r1     // Catch: java.lang.Throwable -> L12
        L1b:
            ue.b r2 = r0.f76879a     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)
            return r2
        L1f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r2
    }
}
