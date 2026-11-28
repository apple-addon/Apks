package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.n0.a f1791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.InterfaceC1001t f1792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.InterfaceC1001t f1793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1795e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f1796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.net.wifi.WifiManager.WifiLock f1797b;

        public a(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.f1796a = r1
                return
        }

        public final void a(boolean r4, boolean r5) {
                r3 = this;
                if (r4 == 0) goto L37
                android.net.wifi.WifiManager$WifiLock r0 = r3.f1797b
                if (r0 != 0) goto L37
                android.content.Context r0 = r3.f1796a
                java.lang.String r1 = "android.permission.WAKE_LOCK"
                int r1 = r0.checkSelfPermission(r1)
                if (r1 == 0) goto L16
                java.lang.String r3 = "WAKE_LOCK permission not granted, can't acquire wake lock for playback"
                C3.C1005x.g(r3)
                return
            L16:
                android.content.Context r0 = r0.getApplicationContext()
                java.lang.String r1 = "wifi"
                java.lang.Object r0 = r0.getSystemService(r1)
                android.net.wifi.WifiManager r0 = (android.net.wifi.WifiManager) r0
                if (r0 != 0) goto L2a
                java.lang.String r3 = "WifiManager is null, therefore not creating the WifiLock."
                C3.C1005x.g(r3)
                return
            L2a:
                r1 = 3
                java.lang.String r2 = "ExoPlayer:WifiLockManager"
                android.net.wifi.WifiManager$WifiLock r0 = r0.createWifiLock(r1, r2)
                r3.f1797b = r0
                r1 = 0
                r0.setReferenceCounted(r1)
            L37:
                android.net.wifi.WifiManager$WifiLock r3 = r3.f1797b
                if (r3 != 0) goto L3c
                return
            L3c:
                if (r4 == 0) goto L44
                if (r5 == 0) goto L44
                r3.acquire()
                return
            L44:
                r3.release()
                return
        }
    }

    public n0(android.content.Context r2, android.os.Looper r3, C3.Q r4) {
            r1 = this;
            r1.<init>()
            C3.n0$a r0 = new C3.n0$a
            android.content.Context r2 = r2.getApplicationContext()
            r0.<init>(r2)
            r1.f1791a = r0
            r2 = 0
            C3.S r3 = r4.createHandler(r3, r2)
            r1.f1792b = r3
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            C3.S r2 = r4.createHandler(r3, r2)
            r1.f1793c = r2
            return
    }

    public final void a(boolean r5, boolean r6) {
            r4 = this;
            r0 = 1
            if (r5 == 0) goto L7
            if (r6 == 0) goto L7
            r1 = r0
            goto L8
        L7:
            r1 = 0
        L8:
            C3.t r2 = r4.f1792b
            if (r1 == 0) goto L15
            C3.j0 r0 = new C3.j0
            r0.<init>(r4, r5, r6)
            r2.post(r0)
            return
        L15:
            java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
            r1.<init>(r0)
            C3.k0 r0 = new C3.k0
            r3 = 0
            r0.<init>(r4, r3, r1)
            C3.t r3 = r4.f1793c
            r3.e(r0)
            C3.l0 r0 = new C3.l0
            r0.<init>(r4, r1, r5, r6)
            r2.post(r0)
            return
    }

    public final void b(boolean r2) {
            r1 = this;
            boolean r0 = r1.f1795e
            if (r0 != r2) goto L5
            goto Lf
        L5:
            r1.f1795e = r2
            boolean r0 = r1.f1794d
            if (r0 == 0) goto Lf
            r0 = 1
            r1.a(r0, r2)
        Lf:
            return
    }
}
