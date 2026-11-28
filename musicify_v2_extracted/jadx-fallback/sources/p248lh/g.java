package p248lh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.ArrayList f64509d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f64510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p248lh.l f64511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p248lh.g f64512c;

    static {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            p248lh.g.f64509d = r0
            return
    }

    public static p248lh.g a(p248lh.l r2, java.lang.Object r3) {
            java.util.ArrayList r0 = p248lh.g.f64509d
            monitor-enter(r0)
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L1a
            if (r1 <= 0) goto L1c
            int r1 = r1 + (-1)
            java.lang.Object r1 = r0.remove(r1)     // Catch: java.lang.Throwable -> L1a
            lh.g r1 = (p248lh.g) r1     // Catch: java.lang.Throwable -> L1a
            r1.f64510a = r3     // Catch: java.lang.Throwable -> L1a
            r1.f64511b = r2     // Catch: java.lang.Throwable -> L1a
            r2 = 0
            r1.f64512c = r2     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            return r1
        L1a:
            r2 = move-exception
            goto L27
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            lh.g r0 = new lh.g
            r0.<init>()
            r0.f64510a = r3
            r0.f64511b = r2
            return r0
        L27:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            throw r2
    }
}
