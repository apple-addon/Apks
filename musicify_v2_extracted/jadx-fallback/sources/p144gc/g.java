package p144gc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gc.g.a f58720a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static p144gc.g f58721b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            gc.g$a r0 = new gc.g$a
            r0.<init>()
            p144gc.g.f58720a = r0
            return
    }

    public static final synchronized void a() {
            java.lang.Class<gc.g> r0 = p144gc.g.class
            monitor-enter(r0)
            gc.g$a r1 = p144gc.g.f58720a     // Catch: java.lang.Throwable -> L24
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L24
            gc.g r2 = p144gc.g.f58721b     // Catch: java.lang.Throwable -> L12
            if (r2 != 0) goto L14
            gc.g r2 = new gc.g     // Catch: java.lang.Throwable -> L12
            r2.<init>()     // Catch: java.lang.Throwable -> L12
            p144gc.g.f58721b = r2     // Catch: java.lang.Throwable -> L12
            goto L14
        L12:
            r2 = move-exception
            goto L22
        L14:
            gc.g r2 = p144gc.g.f58721b     // Catch: java.lang.Throwable -> L12
            if (r2 == 0) goto L1b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            monitor-exit(r0)
            return
        L1b:
            java.lang.String r2 = "instance"
            kotlin.jvm.internal.l.m(r2)     // Catch: java.lang.Throwable -> L12
            r2 = 0
            throw r2     // Catch: java.lang.Throwable -> L12
        L22:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r2     // Catch: java.lang.Throwable -> L24
        L24:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            throw r1
    }
}
