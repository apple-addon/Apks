package p396t6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f76103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Context f76104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Td.a f76105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p396t6.a.ServiceConnectionC0828a f76106e;

    /* JADX INFO: renamed from: t6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class ServiceConnectionC0828a implements android.content.ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p396t6.b f76107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p396t6.a f76108b;

        public ServiceConnectionC0828a(p396t6.a r1, p396t6.b r2) {
                r0 = this;
                r0.<init>()
                r0.f76108b = r1
                r0.f76107a = r2
                return
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(android.content.ComponentName r3, android.os.IBinder r4) {
                r2 = this;
                java.lang.String r3 = "InstallReferrerClient"
                r0 = 2
                android.util.Log.isLoggable(r3, r0)
                int r3 = Td.a.AbstractBinderC0222a.f21454f
                if (r4 != 0) goto Lc
                r3 = 0
                goto L1e
            Lc:
                java.lang.String r3 = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService"
                android.os.IInterface r3 = r4.queryLocalInterface(r3)
                boolean r1 = r3 instanceof Td.a
                if (r1 == 0) goto L19
                Td.a r3 = (Td.a) r3
                goto L1e
            L19:
                Td.a$a$a r3 = new Td.a$a$a
                r3.<init>(r4)
            L1e:
                t6.a r4 = r2.f76108b
                r4.f76105d = r3
                r4.f76103b = r0
                t6.b r2 = r2.f76107a
                r3 = 0
                r2.u(r3)
                return
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(android.content.ComponentName r2) {
                r1 = this;
                r2 = 5
                java.lang.String r0 = "InstallReferrerClient"
                android.util.Log.isLoggable(r0, r2)
                t6.a r2 = r1.f76108b
                r0 = 0
                r2.f76105d = r0
                r0 = 0
                r2.f76103b = r0
                t6.b r1 = r1.f76107a
                r1.A()
                return
        }
    }

    public a(android.content.Context r2) {
            r1 = this;
            r0 = 26
            r1.<init>(r0)
            r0 = 0
            r1.f76103b = r0
            android.content.Context r2 = r2.getApplicationContext()
            r1.f76104c = r2
            return
    }

    public final Mf.c h1() throws android.os.RemoteException {
            r3 = this;
            int r0 = r3.f76103b
            r1 = 2
            if (r0 != r1) goto L34
            Td.a r0 = r3.f76105d
            if (r0 == 0) goto L34
            t6.a$a r0 = r3.f76106e
            if (r0 == 0) goto L34
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            android.content.Context r1 = r3.f76104c
            java.lang.String r1 = r1.getPackageName()
            java.lang.String r2 = "package_name"
            r0.putString(r2, r1)
            Mf.c r1 = new Mf.c     // Catch: android.os.RemoteException -> L29
            Td.a r2 = r3.f76105d     // Catch: android.os.RemoteException -> L29
            android.os.Bundle r0 = r2.k(r0)     // Catch: android.os.RemoteException -> L29
            r1.<init>(r0)     // Catch: android.os.RemoteException -> L29
            return r1
        L29:
            r0 = move-exception
            r1 = 5
            java.lang.String r2 = "InstallReferrerClient"
            android.util.Log.isLoggable(r2, r1)
            r1 = 0
            r3.f76103b = r1
            throw r0
        L34:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Service not connected. Please start a connection before using the service."
            r3.<init>(r0)
            throw r3
    }

    public final void i1(p396t6.b r11) {
            r10 = this;
            int r0 = r10.f76103b
            r1 = 0
            r2 = 1
            r3 = 2
            if (r0 != r3) goto L11
            Td.a r4 = r10.f76105d
            if (r4 == 0) goto L11
            t6.a$a r4 = r10.f76106e
            if (r4 == 0) goto L11
            r4 = r2
            goto L12
        L11:
            r4 = r1
        L12:
            java.lang.String r5 = "InstallReferrerClient"
            if (r4 == 0) goto L1d
            android.util.Log.isLoggable(r5, r3)
            r11.u(r1)
            return
        L1d:
            r4 = 3
            r6 = 5
            if (r0 != r2) goto L28
            android.util.Log.isLoggable(r5, r6)
            r11.u(r4)
            return
        L28:
            if (r0 != r4) goto L31
            android.util.Log.isLoggable(r5, r6)
            r11.u(r4)
            return
        L31:
            android.util.Log.isLoggable(r5, r3)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r4 = "com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE"
            r0.<init>(r4)
            android.content.ComponentName r4 = new android.content.ComponentName
            java.lang.String r7 = "com.android.vending"
            java.lang.String r8 = "com.google.android.finsky.externalreferrer.GetInstallReferrerService"
            r4.<init>(r7, r8)
            r0.setComponent(r4)
            android.content.Context r4 = r10.f76104c
            android.content.pm.PackageManager r8 = r4.getPackageManager()
            java.util.List r8 = r8.queryIntentServices(r0, r1)
            if (r8 == 0) goto Lb2
            boolean r9 = r8.isEmpty()
            if (r9 != 0) goto Lb2
            java.lang.Object r8 = r8.get(r1)
            android.content.pm.ResolveInfo r8 = (android.content.pm.ResolveInfo) r8
            android.content.pm.ServiceInfo r8 = r8.serviceInfo
            if (r8 == 0) goto Lb2
            java.lang.String r9 = r8.packageName
            java.lang.String r8 = r8.name
            boolean r9 = r7.equals(r9)
            if (r9 == 0) goto La9
            if (r8 == 0) goto La9
            android.content.pm.PackageManager r8 = r4.getPackageManager()
            r9 = 128(0x80, float:1.8E-43)
            android.content.pm.PackageInfo r7 = r8.getPackageInfo(r7, r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            int r7 = r7.versionCode     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La9
            r8 = 80837300(0x4d17ab4, float:4.924835E-36)
            if (r7 < r8) goto La9
            android.content.Intent r7 = new android.content.Intent
            r7.<init>(r0)
            t6.a$a r0 = new t6.a$a
            r0.<init>(r10, r11)
            r10.f76106e = r0
            boolean r0 = r4.bindService(r7, r0, r2)     // Catch: java.lang.SecurityException -> L9f
            if (r0 == 0) goto L96
            android.util.Log.isLoggable(r5, r3)
            return
        L96:
            android.util.Log.isLoggable(r5, r6)
            r10.f76103b = r1
            r11.u(r2)
            return
        L9f:
            android.util.Log.isLoggable(r5, r6)
            r10.f76103b = r1
            r10 = 4
            r11.u(r10)
            return
        La9:
            android.util.Log.isLoggable(r5, r6)
            r10.f76103b = r1
            r11.u(r3)
            return
        Lb2:
            r10.f76103b = r1
            android.util.Log.isLoggable(r5, r3)
            r11.u(r3)
            return
    }
}
