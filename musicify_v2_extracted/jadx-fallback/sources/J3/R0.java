package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final J3.R0 f7944c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final J3.R0 f7945d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f7946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J3.R0.a f7947b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.media.metrics.LogSessionId f7948a;
    }

    static {
            J3.R0 r0 = new J3.R0
            java.lang.String r1 = ""
            r0.<init>(r1)
            J3.R0.f7944c = r0
            J3.R0 r0 = new J3.R0
            java.lang.String r1 = "preload"
            r0.<init>(r1)
            J3.R0.f7945d = r0
            return
    }

    public R0(java.lang.String r2) {
            r1 = this;
            r1.<init>()
            r1.f7946a = r2
            int r2 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r2 < r0) goto L17
            J3.R0$a r2 = new J3.R0$a
            r2.<init>()
            android.media.metrics.LogSessionId r0 = J3.P0.a()
            r2.f7948a = r0
            goto L18
        L17:
            r2 = 0
        L18:
            r1.f7947b = r2
            return
    }

    public final synchronized android.media.metrics.LogSessionId a() {
            r1 = this;
            monitor-enter(r1)
            J3.R0$a r0 = r1.f7947b     // Catch: java.lang.Throwable -> La
            r0.getClass()     // Catch: java.lang.Throwable -> La
            android.media.metrics.LogSessionId r0 = r0.f7948a     // Catch: java.lang.Throwable -> La
            monitor-exit(r1)
            return r0
        La:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
