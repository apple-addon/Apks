package C3;

/* JADX INFO: renamed from: C3.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1005x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object f1832a = null;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            C3.C1005x.f1832a = r0
            return
    }

    public static void a(java.lang.String r2, java.lang.Throwable r3) {
            if (r3 != 0) goto L4
            r2 = 0
            goto L2c
        L4:
            java.lang.Object r2 = C3.C1005x.f1832a
            monitor-enter(r2)
            r0 = r3
        L8:
            if (r0 == 0) goto L1a
            boolean r1 = r0 instanceof java.net.UnknownHostException     // Catch: java.lang.Throwable -> L13
            if (r1 == 0) goto L15
            java.lang.String r3 = "UnknownHostException (no network)"
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
        L11:
            r2 = r3
            goto L2c
        L13:
            r3 = move-exception
            goto L3a
        L15:
            java.lang.Throwable r0 = r0.getCause()     // Catch: java.lang.Throwable -> L13
            goto L8
        L1a:
            java.lang.String r3 = android.util.Log.getStackTraceString(r3)     // Catch: java.lang.Throwable -> L13
            java.lang.String r3 = r3.trim()     // Catch: java.lang.Throwable -> L13
            java.lang.String r0 = "\t"
            java.lang.String r1 = "    "
            java.lang.String r3 = r3.replace(r0, r1)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            goto L11
        L2c:
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L39
            java.lang.String r3 = "\n"
            java.lang.String r0 = "\n  "
            r2.replace(r3, r0)
        L39:
            return
        L3a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            throw r3
    }

    public static void b(java.lang.String r2) {
            java.lang.Object r0 = C3.C1005x.f1832a
            monitor-enter(r0)
            r1 = 0
            a(r2, r1)     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return
        L9:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            throw r2
    }

    public static void c(java.lang.String r1, java.lang.Exception r2) {
            java.lang.Object r0 = C3.C1005x.f1832a
            monitor-enter(r0)
            a(r1, r2)     // Catch: java.lang.Throwable -> L8
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            return
        L8:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            throw r1
    }

    public static void d(java.lang.String r2) {
            java.lang.Object r0 = C3.C1005x.f1832a
            monitor-enter(r0)
            r1 = 0
            a(r2, r1)     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return
        L9:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            throw r2
    }

    public static void e(java.lang.String r1, java.lang.Throwable r2) {
            java.lang.Object r0 = C3.C1005x.f1832a
            monitor-enter(r0)
            a(r1, r2)     // Catch: java.lang.Throwable -> L8
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            return
        L8:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            throw r1
    }

    public static void f(java.lang.String r2) {
            java.lang.Object r0 = C3.C1005x.f1832a
            monitor-enter(r0)
            r1 = 0
            a(r2, r1)     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return
        L9:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            throw r2
    }

    public static void g(java.lang.String r2) {
            java.lang.Object r0 = C3.C1005x.f1832a
            monitor-enter(r0)
            r1 = 0
            a(r2, r1)     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return
        L9:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            throw r2
    }

    public static void h(java.lang.String r1, java.lang.Throwable r2) {
            java.lang.Object r0 = C3.C1005x.f1832a
            monitor-enter(r0)
            a(r1, r2)     // Catch: java.lang.Throwable -> L8
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            return
        L8:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            throw r1
    }
}
