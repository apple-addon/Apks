package Zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public final class a extends p227ke.f<com.google.android.gms.auth.api.signin.GoogleSignInOptions> {
    public static int l = 1;

    public final synchronized int e() {
            r4 = this;
            monitor-enter(r4)
            int r0 = Zd.a.l     // Catch: java.lang.Throwable -> L17
            r1 = 1
            if (r0 != r1) goto L2f
            android.content.Context r0 = r4.f62867a     // Catch: java.lang.Throwable -> L17
            je.e r1 = p206je.C5158e.f61153d     // Catch: java.lang.Throwable -> L17
            r2 = 12451000(0xbdfcb8, float:1.7447567E-38)
            int r2 = r1.b(r0, r2)     // Catch: java.lang.Throwable -> L17
            if (r2 != 0) goto L19
            r0 = 4
            Zd.a.l = r0     // Catch: java.lang.Throwable -> L17
            goto L2f
        L17:
            r0 = move-exception
            goto L31
        L19:
            r3 = 0
            android.content.Intent r1 = r1.a(r2, r0, r3)     // Catch: java.lang.Throwable -> L17
            if (r1 != 0) goto L2c
            java.lang.String r1 = "com.google.android.gms.auth.api.fallback"
            int r0 = com.google.android.gms.dynamite.DynamiteModule.a(r0, r1)     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L2c
            r0 = 3
            Zd.a.l = r0     // Catch: java.lang.Throwable -> L17
            goto L2f
        L2c:
            r0 = 2
            Zd.a.l = r0     // Catch: java.lang.Throwable -> L17
        L2f:
            monitor-exit(r4)
            return r0
        L31:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            throw r0
    }
}
