package p080dc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static p262mb.a f56731a;

    public d() {
            r0 = this;
            r0.<init>()
            return
    }

    public static synchronized p262mb.a a() {
            java.lang.Class<dc.d> r0 = p080dc.d.class
            monitor-enter(r0)
            mb.a r1 = p080dc.d.f56731a     // Catch: java.lang.Throwable -> Le
            if (r1 != 0) goto L10
            mb.a r1 = p262mb.a.f()     // Catch: java.lang.Throwable -> Le
            p080dc.d.f56731a = r1     // Catch: java.lang.Throwable -> Le
            goto L10
        Le:
            r1 = move-exception
            goto L14
        L10:
            mb.a r1 = p080dc.d.f56731a     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)
            return r1
        L14:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r1
    }
}
