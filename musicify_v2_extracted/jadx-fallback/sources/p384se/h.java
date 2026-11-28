package p384se;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public static boolean a(android.content.Context r3, int r4) {
            java.lang.String r0 = "com.google.android.gms"
            boolean r4 = b(r4, r3, r0)
            r1 = 0
            if (r4 != 0) goto La
            goto L3c
        La:
            android.content.pm.PackageManager r4 = r3.getPackageManager()
            r2 = 64
            android.content.pm.PackageInfo r4 = r4.getPackageInfo(r0, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L36
            je.j r3 = p206je.j.a(r3)
            r3.getClass()
            if (r4 != 0) goto L1e
            goto L35
        L1e:
            boolean r0 = p206je.j.c(r4, r1)
            r2 = 1
            if (r0 == 0) goto L26
            goto L34
        L26:
            boolean r4 = p206je.j.c(r4, r2)
            if (r4 == 0) goto L35
            android.content.Context r3 = r3.f61162a
            boolean r3 = p206je.i.a(r3)
            if (r3 == 0) goto L35
        L34:
            return r2
        L35:
            return r1
        L36:
            java.lang.String r3 = "UidVerifier"
            r4 = 3
            android.util.Log.isLoggable(r3, r4)
        L3c:
            return r1
    }

    public static boolean b(int r1, android.content.Context r2, java.lang.String r3) {
            ue.b r2 = p423ue.c.a(r2)
            r2.getClass()
            android.content.Context r2 = r2.f76877a     // Catch: java.lang.SecurityException -> L20
            java.lang.String r0 = "appops"
            java.lang.Object r2 = r2.getSystemService(r0)     // Catch: java.lang.SecurityException -> L20
            android.app.AppOpsManager r2 = (android.app.AppOpsManager) r2     // Catch: java.lang.SecurityException -> L20
            if (r2 == 0) goto L18
            r2.checkPackage(r1, r3)     // Catch: java.lang.SecurityException -> L20
            r1 = 1
            return r1
        L18:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch: java.lang.SecurityException -> L20
            java.lang.String r2 = "context.getSystemService(Context.APP_OPS_SERVICE) is null"
            r1.<init>(r2)     // Catch: java.lang.SecurityException -> L20
            throw r1     // Catch: java.lang.SecurityException -> L20
        L20:
            r1 = 0
            return r1
    }
}
