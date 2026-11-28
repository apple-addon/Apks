package p186ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f59782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59784c;

    public A(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f59784c = r0
            r1.f59782a = r2
            return
    }

    public final synchronized int a() {
            r3 = this;
            monitor-enter(r3)
            int r0 = r3.f59783b     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L26
            java.lang.String r0 = "com.google.android.gms"
            android.content.Context r1 = r3.f59782a     // Catch: java.lang.Throwable -> L13 android.content.pm.PackageManager.NameNotFoundException -> L15
            ue.b r1 = p423ue.c.a(r1)     // Catch: java.lang.Throwable -> L13 android.content.pm.PackageManager.NameNotFoundException -> L15
            r2 = 0
            android.content.pm.PackageInfo r0 = r1.b(r2, r0)     // Catch: java.lang.Throwable -> L13 android.content.pm.PackageManager.NameNotFoundException -> L15
            goto L20
        L13:
            r0 = move-exception
            goto L2a
        L15:
            r0 = move-exception
            java.lang.String r1 = "Failed to find package "
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L13
            r1.concat(r0)     // Catch: java.lang.Throwable -> L13
            r0 = 0
        L20:
            if (r0 == 0) goto L26
            int r0 = r0.versionCode     // Catch: java.lang.Throwable -> L13
            r3.f59783b = r0     // Catch: java.lang.Throwable -> L13
        L26:
            int r0 = r3.f59783b     // Catch: java.lang.Throwable -> L13
            monitor-exit(r3)
            return r0
        L2a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L13
            throw r0
    }

    public final synchronized int b() {
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.f59784c     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L7
            monitor-exit(r4)
            return r0
        L7:
            android.content.Context r0 = r4.f59782a     // Catch: java.lang.Throwable -> L42
            android.content.pm.PackageManager r1 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L42
            ue.b r0 = p423ue.c.a(r0)     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = "com.google.android.c2dm.permission.SEND"
            java.lang.String r3 = "com.google.android.gms"
            android.content.Context r0 = r0.f76877a     // Catch: java.lang.Throwable -> L42
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L42
            int r0 = r0.checkPermission(r2, r3)     // Catch: java.lang.Throwable -> L42
            r2 = -1
            r3 = 0
            if (r0 != r2) goto L25
            monitor-exit(r4)
            return r3
        L25:
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = "com.google.iid.TOKEN_REQUEST"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = "com.google.android.gms"
            r0.setPackage(r2)     // Catch: java.lang.Throwable -> L42
            java.util.List r0 = r1.queryBroadcastReceivers(r0, r3)     // Catch: java.lang.Throwable -> L42
            r1 = 2
            if (r0 == 0) goto L44
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L42
            if (r0 != 0) goto L44
            r4.f59784c = r1     // Catch: java.lang.Throwable -> L42
            monitor-exit(r4)
            return r1
        L42:
            r0 = move-exception
            goto L48
        L44:
            r4.f59784c = r1     // Catch: java.lang.Throwable -> L42
            monitor-exit(r4)
            return r1
        L48:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L42
            throw r0
    }
}
