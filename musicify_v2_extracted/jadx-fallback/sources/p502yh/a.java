package p502yh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p522zh.l f85635a = null;

    /* JADX INFO: renamed from: yh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0909a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p502yh.b f85636a = null;

        static {
                android.os.Looper r0 = android.os.Looper.getMainLooper()
                zh.l r1 = p502yh.a.f85635a
                yh.b r1 = new yh.b
                android.os.Handler r2 = new android.os.Handler
                r2.<init>(r0)
                r1.<init>(r2)
                p502yh.a.C0909a.f85636a = r1
                return
        }
    }

    static {
            yh.b r0 = p502yh.a.C0909a.f85636a     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L7
            p502yh.a.f85635a = r0
            return
        L7:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> Lf
            java.lang.String r1 = "Scheduler Callable returned null"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lf
            throw r0     // Catch: java.lang.Throwable -> Lf
        Lf:
            r0 = move-exception
            java.lang.RuntimeException r0 = Rh.f.c(r0)
            throw r0
    }

    public static p522zh.l a() {
            zh.l r0 = p502yh.a.f85635a
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "scheduler == null"
            r0.<init>(r1)
            throw r0
    }
}
