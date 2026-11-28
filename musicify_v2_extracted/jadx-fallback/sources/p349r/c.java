package p349r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile p349r.c f74649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p349r.a f74650d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p349r.b f74651e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p349r.d f74652b;

    static {
            r.a r0 = new r.a
            r0.<init>()
            p349r.c.f74650d = r0
            r.b r0 = new r.b
            r0.<init>()
            p349r.c.f74651e = r0
            return
    }

    public c() {
            r1 = this;
            r0 = 24
            r1.<init>(r0)
            r.d r0 = new r.d
            r0.<init>()
            r1.f74652b = r0
            return
    }

    public static p349r.c h1() {
            r.c r0 = p349r.c.f74649c
            if (r0 == 0) goto L7
            r.c r0 = p349r.c.f74649c
            return r0
        L7:
            java.lang.Class<r.c> r0 = p349r.c.class
            monitor-enter(r0)
            r.c r1 = p349r.c.f74649c     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L18
            r.c r1 = new r.c     // Catch: java.lang.Throwable -> L16
            r1.<init>()     // Catch: java.lang.Throwable -> L16
            p349r.c.f74649c = r1     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r1 = move-exception
            goto L1c
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            r.c r0 = p349r.c.f74649c
            return r0
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r1
    }

    public final void i1(java.lang.Runnable r3) {
            r2 = this;
            r.d r2 = r2.f74652b
            android.os.Handler r0 = r2.f74655d
            if (r0 != 0) goto L1e
            java.lang.Object r0 = r2.f74653b
            monitor-enter(r0)
            android.os.Handler r1 = r2.f74655d     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L1a
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L18
            android.os.Handler r1 = android.os.Handler.createAsync(r1)     // Catch: java.lang.Throwable -> L18
            r2.f74655d = r1     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r2 = move-exception
            goto L1c
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            goto L1e
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            throw r2
        L1e:
            android.os.Handler r2 = r2.f74655d
            r2.post(r3)
            return
    }
}
