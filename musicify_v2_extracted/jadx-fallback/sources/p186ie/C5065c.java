package p186ie;

/* JADX INFO: renamed from: ie.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5065c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f59790h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static android.app.PendingIntent f59791i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.util.regex.Pattern f59792j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.b0 f59793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f59794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p186ie.A f59795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.concurrent.ScheduledThreadPoolExecutor f59796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.os.Messenger f59797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.os.Messenger f59798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p186ie.l f59799g;

    static {
            java.lang.String r0 = "\\|ID\\|([^|]+)\\|:?+(.*)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            p186ie.C5065c.f59792j = r0
            return
    }

    public C5065c(android.content.Context r5) {
            r4 = this;
            r4.<init>()
            F.b0 r0 = new F.b0
            r0.<init>()
            r4.f59793a = r0
            r4.f59794b = r5
            ie.A r0 = new ie.A
            r0.<init>(r5)
            r4.f59795c = r0
            android.os.Messenger r5 = new android.os.Messenger
            ie.i r0 = new ie.i
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r4, r1)
            r5.<init>(r0)
            r4.f59797e = r5
            java.util.concurrent.ScheduledThreadPoolExecutor r5 = new java.util.concurrent.ScheduledThreadPoolExecutor
            r0 = 1
            r5.<init>(r0)
            r1 = 60
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS
            r5.setKeepAliveTime(r1, r3)
            r5.allowCoreThreadTimeOut(r0)
            r4.f59796d = r5
            return
    }

    public final Ve.F a(android.os.Bundle r9) {
            r8 = this;
            java.lang.Class<ie.c> r0 = p186ie.C5065c.class
            monitor-enter(r0)
            int r1 = p186ie.C5065c.f59790h     // Catch: java.lang.Throwable -> Lf6
            int r2 = r1 + 1
            p186ie.C5065c.f59790h = r2     // Catch: java.lang.Throwable -> Lf6
            java.lang.String r1 = java.lang.Integer.toString(r1)     // Catch: java.lang.Throwable -> Lf6
            monitor-exit(r0)
            Ve.l r0 = new Ve.l
            r0.<init>()
            F.b0 r2 = r8.f59793a
            monitor-enter(r2)
            F.b0 r3 = r8.f59793a     // Catch: java.lang.Throwable -> Lf3
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> Lf3
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf3
            android.content.Intent r2 = new android.content.Intent
            r2.<init>()
            java.lang.String r3 = "com.google.android.gms"
            r2.setPackage(r3)
            ie.A r3 = r8.f59795c
            int r3 = r3.b()
            r4 = 2
            if (r3 != r4) goto L35
            java.lang.String r3 = "com.google.iid.TOKEN_REQUEST"
            r2.setAction(r3)
            goto L3a
        L35:
            java.lang.String r3 = "com.google.android.c2dm.intent.REGISTER"
            r2.setAction(r3)
        L3a:
            r2.putExtras(r9)
            android.content.Context r9 = r8.f59794b
            java.lang.Class<ie.c> r3 = p186ie.C5065c.class
            monitor-enter(r3)
            android.app.PendingIntent r5 = p186ie.C5065c.f59791i     // Catch: java.lang.Throwable -> L5a
            if (r5 != 0) goto L5d
            android.content.Intent r5 = new android.content.Intent     // Catch: java.lang.Throwable -> L5a
            r5.<init>()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = "com.google.example.invalidpackage"
            r5.setPackage(r6)     // Catch: java.lang.Throwable -> L5a
            int r6 = He.a.f6309a     // Catch: java.lang.Throwable -> L5a
            r7 = 0
            android.app.PendingIntent r9 = android.app.PendingIntent.getBroadcast(r9, r7, r5, r6)     // Catch: java.lang.Throwable -> L5a
            p186ie.C5065c.f59791i = r9     // Catch: java.lang.Throwable -> L5a
            goto L5d
        L5a:
            r8 = move-exception
            goto Lf1
        L5d:
            java.lang.String r9 = "app"
            android.app.PendingIntent r5 = p186ie.C5065c.f59791i     // Catch: java.lang.Throwable -> L5a
            r2.putExtra(r9, r5)     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r3)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r3 = "|ID|"
            r9.<init>(r3)
            r9.append(r1)
            java.lang.String r3 = "|"
            r9.append(r3)
            java.lang.String r9 = r9.toString()
            java.lang.String r3 = "kid"
            r2.putExtra(r3, r9)
            java.lang.String r9 = "Rpc"
            r3 = 3
            boolean r9 = android.util.Log.isLoggable(r9, r3)
            if (r9 == 0) goto L93
            android.os.Bundle r9 = r2.getExtras()
            java.lang.String r9 = java.lang.String.valueOf(r9)
            java.lang.String r5 = "Sending "
            r5.concat(r9)
        L93:
            android.os.Messenger r9 = r8.f59797e
            java.lang.String r5 = "google.messenger"
            r2.putExtra(r5, r9)
            android.os.Messenger r9 = r8.f59798f
            if (r9 != 0) goto La2
            ie.l r9 = r8.f59799g
            if (r9 == 0) goto Lc0
        La2:
            android.os.Message r9 = android.os.Message.obtain()
            r9.obj = r2
            android.os.Messenger r5 = r8.f59798f     // Catch: android.os.RemoteException -> Lbb
            if (r5 == 0) goto Lb0
            r5.send(r9)     // Catch: android.os.RemoteException -> Lbb
            goto Ld3
        Lb0:
            ie.l r5 = r8.f59799g     // Catch: android.os.RemoteException -> Lbb
            android.os.Messenger r5 = r5.f59807a     // Catch: android.os.RemoteException -> Lbb
            r5.getClass()     // Catch: android.os.RemoteException -> Lbb
            r5.send(r9)     // Catch: android.os.RemoteException -> Lbb
            goto Ld3
        Lbb:
            java.lang.String r9 = "Rpc"
            android.util.Log.isLoggable(r9, r3)
        Lc0:
            ie.A r9 = r8.f59795c
            int r9 = r9.b()
            if (r9 != r4) goto Lce
            android.content.Context r9 = r8.f59794b
            r9.sendBroadcast(r2)
            goto Ld3
        Lce:
            android.content.Context r9 = r8.f59794b
            r9.startService(r2)
        Ld3:
            java.util.concurrent.ScheduledThreadPoolExecutor r9 = r8.f59796d
            ie.g r2 = new ie.g
            r2.<init>(r0)
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS
            r4 = 30
            java.util.concurrent.ScheduledFuture r9 = r9.schedule(r2, r4, r3)
            Ve.F r2 = r0.f24187a
            ie.C r3 = p186ie.C.f59786a
            ie.h r4 = new ie.h
            r4.<init>(r8, r1, r9)
            r2.c(r3, r4)
            Ve.F r8 = r0.f24187a
            return r8
        Lf1:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L5a
            throw r8
        Lf3:
            r8 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf3
            throw r8
        Lf6:
            r8 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf6
            throw r8
    }

    public final void b(java.lang.String r2, android.os.Bundle r3) {
            r1 = this;
            F.b0 r0 = r1.f59793a
            monitor-enter(r0)
            F.b0 r1 = r1.f59793a     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r1 = r1.remove(r2)     // Catch: java.lang.Throwable -> Lf
            Ve.l r1 = (Ve.l) r1     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r1 = move-exception
            goto L16
        L11:
            r1.b(r3)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        L16:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
    }
}
