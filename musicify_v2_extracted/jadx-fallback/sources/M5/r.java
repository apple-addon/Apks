package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object f12281a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile M5.r.a f12282b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends M5.r {
    }

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            M5.r.f12281a = r0
            return
    }

    public static M5.r a() {
            java.lang.Object r0 = M5.r.f12281a
            monitor-enter(r0)
            M5.r$a r1 = M5.r.f12282b     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            M5.r$a r1 = new M5.r$a     // Catch: java.lang.Throwable -> Lf
            r1.<init>()     // Catch: java.lang.Throwable -> Lf
            M5.r.f12282b = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r1 = move-exception
            goto L15
        L11:
            M5.r$a r1 = M5.r.f12282b     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r1
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
    }

    public static java.lang.String b(java.lang.String r3) {
            int r0 = r3.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = 23
            r1.<init>(r2)
            java.lang.String r2 = "WM-"
            r1.append(r2)
            r2 = 20
            if (r0 < r2) goto L1d
            r0 = 0
            java.lang.String r3 = r3.substring(r0, r2)
            r1.append(r3)
            goto L20
        L1d:
            r1.append(r3)
        L20:
            java.lang.String r3 = r1.toString()
            return r3
    }
}
