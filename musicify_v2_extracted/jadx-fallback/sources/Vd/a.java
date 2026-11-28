package Vd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p206je.ServiceConnectionC5154a f24158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ce.e f24159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f24161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Vd.c f24162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.content.Context f24163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f24164g;

    /* JADX INFO: renamed from: Vd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0251a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f24165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f24166b;

        @java.lang.Deprecated
        public C0251a(java.lang.String r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f24165a = r1
                r0.f24166b = r2
                return
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.String r0 = r3.f24165a
                java.lang.String r1 = java.lang.String.valueOf(r0)
                int r1 = r1.length()
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                int r1 = r1 + 7
                r2.<init>(r1)
                java.lang.String r1 = "{"
                r2.append(r1)
                r2.append(r0)
                java.lang.String r0 = "}"
                r2.append(r0)
                boolean r3 = r3.f24166b
                r2.append(r3)
                java.lang.String r3 = r2.toString()
                return r3
        }
    }

    @com.google.android.gms.common.util.VisibleForTesting
    public a(android.content.Context r3) {
            r2 = this;
            r2.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f24161d = r0
            p283ne.C5538m.h(r3)
            android.content.Context r0 = r3.getApplicationContext()
            if (r0 == 0) goto L14
            r3 = r0
        L14:
            r2.f24163f = r3
            r3 = 0
            r2.f24160c = r3
            r0 = -1
            r2.f24164g = r0
            return
    }

    public static Vd.a.C0251a a(android.content.Context r6) throws java.io.IOException, java.lang.IllegalStateException, p206je.C5160g, A6.a {
            Vd.a r0 = new Vd.a
            r0.<init>(r6)
            r6 = 0
            long r1 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L1d
            r0.c()     // Catch: java.lang.Throwable -> L1d
            Vd.a$a r3 = r0.e()     // Catch: java.lang.Throwable -> L1d
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L1d
            long r4 = r4 - r1
            d(r3, r4, r6)     // Catch: java.lang.Throwable -> L1d
            r0.b()
            return r3
        L1d:
            r1 = move-exception
            r2 = -1
            d(r6, r2, r1)     // Catch: java.lang.Throwable -> L24
            throw r1     // Catch: java.lang.Throwable -> L24
        L24:
            r6 = move-exception
            r0.b()
            throw r6
    }

    @com.google.android.gms.common.util.VisibleForTesting
    public static void d(Vd.a.C0251a r4, long r5, java.lang.Throwable r7) {
            double r0 = java.lang.Math.random()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L58
            java.lang.String r0 = "app_context"
            java.lang.String r1 = "1"
            java.util.HashMap r0 = J3.B.b(r0, r1)
            if (r4 == 0) goto L31
            boolean r2 = r4.f24166b
            r3 = 1
            if (r3 == r2) goto L1b
            java.lang.String r1 = "0"
        L1b:
            java.lang.String r2 = "limit_ad_tracking"
            r0.put(r2, r1)
            java.lang.String r4 = r4.f24165a
            if (r4 == 0) goto L31
            int r4 = r4.length()
            java.lang.String r4 = java.lang.Integer.toString(r4)
            java.lang.String r1 = "ad_id_size"
            r0.put(r1, r4)
        L31:
            if (r7 == 0) goto L40
            java.lang.Class r4 = r7.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.String r7 = "error"
            r0.put(r7, r4)
        L40:
            java.lang.String r4 = "tag"
            java.lang.String r7 = "AdvertisingIdClient"
            r0.put(r4, r7)
            java.lang.String r4 = "time_spent"
            java.lang.String r5 = java.lang.Long.toString(r5)
            r0.put(r4, r5)
            Vd.b r4 = new Vd.b
            r4.<init>(r0)
            r4.start()
        L58:
            return
    }

    public final void b() {
            r3 = this;
            java.lang.String r0 = "Calling this from your main thread can lead to deadlock"
            p283ne.C5538m.g(r0)
            monitor-enter(r3)
            android.content.Context r0 = r3.f24163f     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto L2a
            je.a r0 = r3.f24158a     // Catch: java.lang.Throwable -> L28
            if (r0 != 0) goto Lf
            goto L2a
        Lf:
            boolean r0 = r3.f24160c     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L1e
            re.a r0 = p364re.a.b()     // Catch: java.lang.Throwable -> L1e
            android.content.Context r1 = r3.f24163f     // Catch: java.lang.Throwable -> L1e
            je.a r2 = r3.f24158a     // Catch: java.lang.Throwable -> L1e
            r0.c(r1, r2)     // Catch: java.lang.Throwable -> L1e
        L1e:
            r0 = 0
            r3.f24160c = r0     // Catch: java.lang.Throwable -> L28
            r0 = 0
            r3.f24159b = r0     // Catch: java.lang.Throwable -> L28
            r3.f24158a = r0     // Catch: java.lang.Throwable -> L28
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            return
        L28:
            r0 = move-exception
            goto L2c
        L2a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            return
        L2c:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            throw r0
    }

    @com.google.android.gms.common.util.VisibleForTesting
    public final void c() throws java.io.IOException, java.lang.IllegalStateException, p206je.C5160g, A6.a {
            r5 = this;
            java.lang.String r0 = "Calling this from your main thread can lead to deadlock"
            p283ne.C5538m.g(r0)
            monitor-enter(r5)
            boolean r0 = r5.f24160c     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L11
            r5.b()     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r0 = move-exception
            goto L96
        L11:
            android.content.Context r0 = r5.f24163f     // Catch: java.lang.Throwable -> Le
            android.content.pm.PackageManager r1 = r0.getPackageManager()     // Catch: java.lang.Throwable -> Le android.content.pm.PackageManager.NameNotFoundException -> L90
            java.lang.String r2 = "com.android.vending"
            r3 = 0
            r1.getPackageInfo(r2, r3)     // Catch: java.lang.Throwable -> Le android.content.pm.PackageManager.NameNotFoundException -> L90
            je.f r1 = p206je.C5159f.f61155b     // Catch: java.lang.Throwable -> Le
            r2 = 12451000(0xbdfcb8, float:1.7447567E-38)
            int r1 = r1.b(r0, r2)     // Catch: java.lang.Throwable -> Le
            if (r1 == 0) goto L34
            r2 = 2
            if (r1 != r2) goto L2c
            goto L34
        L2c:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> Le
            java.lang.String r1 = "Google Play services not available"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Le
            throw r0     // Catch: java.lang.Throwable -> Le
        L34:
            je.a r1 = new je.a     // Catch: java.lang.Throwable -> Le
            r1.<init>()     // Catch: java.lang.Throwable -> Le
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Throwable -> Le
            java.lang.String r3 = "com.google.android.gms.ads.identifier.service.START"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> Le
            java.lang.String r3 = "com.google.android.gms"
            r2.setPackage(r3)     // Catch: java.lang.Throwable -> Le
            re.a r3 = p364re.a.b()     // Catch: java.lang.Throwable -> L89
            r4 = 1
            boolean r0 = r3.a(r0, r2, r1, r4)     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L81
            r5.f24158a = r1     // Catch: java.lang.Throwable -> Le
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L72 java.lang.InterruptedException -> L79
            android.os.IBinder r0 = r1.a()     // Catch: java.lang.Throwable -> L72 java.lang.InterruptedException -> L79
            int r1 = Ce.d.f2133f     // Catch: java.lang.Throwable -> L72 java.lang.InterruptedException -> L79
            java.lang.String r1 = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService"
            android.os.IInterface r1 = r0.queryLocalInterface(r1)     // Catch: java.lang.Throwable -> L72 java.lang.InterruptedException -> L79
            boolean r2 = r1 instanceof Ce.e     // Catch: java.lang.Throwable -> L72 java.lang.InterruptedException -> L79
            if (r2 == 0) goto L67
            Ce.e r1 = (Ce.e) r1     // Catch: java.lang.Throwable -> L72 java.lang.InterruptedException -> L79
            goto L6c
        L67:
            Ce.c r1 = new Ce.c     // Catch: java.lang.Throwable -> L72 java.lang.InterruptedException -> L79
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L72 java.lang.InterruptedException -> L79
        L6c:
            r5.f24159b = r1     // Catch: java.lang.Throwable -> Le
            r5.f24160c = r4     // Catch: java.lang.Throwable -> Le
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Le
            return
        L72:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> Le
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Le
            throw r1     // Catch: java.lang.Throwable -> Le
        L79:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> Le
            java.lang.String r1 = "Interrupted exception"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Le
            throw r0     // Catch: java.lang.Throwable -> Le
        L81:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> Le
            java.lang.String r1 = "Connection failure"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Le
            throw r0     // Catch: java.lang.Throwable -> Le
        L89:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> Le
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Le
            throw r1     // Catch: java.lang.Throwable -> Le
        L90:
            je.g r0 = new je.g     // Catch: java.lang.Throwable -> Le
            r0.<init>()     // Catch: java.lang.Throwable -> Le
            throw r0     // Catch: java.lang.Throwable -> Le
        L96:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Le
            throw r0
    }

    public final Vd.a.C0251a e() throws java.io.IOException {
            r6 = this;
            java.lang.String r0 = "Calling this from your main thread can lead to deadlock"
            p283ne.C5538m.g(r0)
            monitor-enter(r6)
            boolean r0 = r6.f24160c     // Catch: java.lang.Throwable -> L26
            if (r0 != 0) goto L3d
            java.lang.Object r0 = r6.f24161d     // Catch: java.lang.Throwable -> L26
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L26
            Vd.c r1 = r6.f24162e     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L33
            boolean r1 = r1.f24171d     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L33
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L31
            r6.c()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
            boolean r0 = r6.f24160c     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L1e
            goto L3d
        L1e:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L26
            java.lang.String r1 = "AdvertisingIdClient cannot reconnect."
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L26
            throw r0     // Catch: java.lang.Throwable -> L26
        L26:
            r0 = move-exception
            goto L88
        L28:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L26
            java.lang.String r2 = "AdvertisingIdClient cannot reconnect."
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L26
            throw r1     // Catch: java.lang.Throwable -> L26
        L31:
            r1 = move-exception
            goto L3b
        L33:
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = "AdvertisingIdClient is not connected."
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L31
            throw r1     // Catch: java.lang.Throwable -> L31
        L3b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L31
            throw r1     // Catch: java.lang.Throwable -> L26
        L3d:
            je.a r0 = r6.f24158a     // Catch: java.lang.Throwable -> L26
            p283ne.C5538m.h(r0)     // Catch: java.lang.Throwable -> L26
            Ce.e r0 = r6.f24159b     // Catch: java.lang.Throwable -> L26
            p283ne.C5538m.h(r0)     // Catch: java.lang.Throwable -> L26
            Vd.a$a r0 = new Vd.a$a     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L80
            Ce.e r1 = r6.f24159b     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L80
            java.lang.String r1 = r1.c()     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L80
            Ce.e r2 = r6.f24159b     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L80
            boolean r2 = r2.d()     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L80
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L80
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L26
            java.lang.Object r1 = r6.f24161d
            monitor-enter(r1)
            Vd.c r2 = r6.f24162e     // Catch: java.lang.Throwable -> L6b
            if (r2 == 0) goto L6d
            java.util.concurrent.CountDownLatch r2 = r2.f24170c     // Catch: java.lang.Throwable -> L6b
            r2.countDown()     // Catch: java.lang.Throwable -> L6b
            Vd.c r2 = r6.f24162e     // Catch: java.lang.Throwable -> L6b java.lang.InterruptedException -> L6d
            r2.join()     // Catch: java.lang.Throwable -> L6b java.lang.InterruptedException -> L6d
            goto L6d
        L6b:
            r6 = move-exception
            goto L7e
        L6d:
            long r2 = r6.f24164g     // Catch: java.lang.Throwable -> L6b
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 <= 0) goto L7c
            Vd.c r4 = new Vd.c     // Catch: java.lang.Throwable -> L6b
            r4.<init>(r6, r2)     // Catch: java.lang.Throwable -> L6b
            r6.f24162e = r4     // Catch: java.lang.Throwable -> L6b
        L7c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L6b
            return r0
        L7e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L6b
            throw r6
        L80:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L26
            java.lang.String r1 = "Remote exception"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L26
            throw r0     // Catch: java.lang.Throwable -> L26
        L88:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L26
            throw r0
    }

    public final void finalize() throws java.lang.Throwable {
            r0 = this;
            r0.b()
            super.finalize()
            return
    }
}
