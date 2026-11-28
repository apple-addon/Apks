package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.i0.a f1761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.InterfaceC1001t f1762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.InterfaceC1001t f1763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1765e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f1766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.os.PowerManager.WakeLock f1767b;

        public a(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.f1766a = r1
                return
        }

        public static void a(C3.i0.a r4, boolean r5, boolean r6) {
                monitor-enter(r4)
                r0 = 0
                r1 = 1
                if (r5 == 0) goto L3a
                android.os.PowerManager$WakeLock r2 = r4.f1767b     // Catch: java.lang.Throwable -> L1a
                if (r2 != 0) goto L3a
                android.content.Context r2 = r4.f1766a     // Catch: java.lang.Throwable -> L1a
                java.lang.String r3 = "android.permission.WAKE_LOCK"
                int r2 = r2.checkSelfPermission(r3)     // Catch: java.lang.Throwable -> L1a
                if (r2 == 0) goto L1c
                java.lang.String r5 = "WAKE_LOCK permission not granted, can't acquire wake lock for playback"
                C3.C1005x.g(r5)     // Catch: java.lang.Throwable -> L1a
                monitor-exit(r4)
                return
            L1a:
                r5 = move-exception
                goto L50
            L1c:
                android.content.Context r2 = r4.f1766a     // Catch: java.lang.Throwable -> L1a
                java.lang.String r3 = "power"
                java.lang.Object r2 = r2.getSystemService(r3)     // Catch: java.lang.Throwable -> L1a
                android.os.PowerManager r2 = (android.os.PowerManager) r2     // Catch: java.lang.Throwable -> L1a
                if (r2 != 0) goto L2f
                java.lang.String r5 = "PowerManager is null, therefore not creating the WakeLock."
                C3.C1005x.g(r5)     // Catch: java.lang.Throwable -> L1a
                monitor-exit(r4)
                return
            L2f:
                java.lang.String r3 = "ExoPlayer:WakeLockManager"
                android.os.PowerManager$WakeLock r2 = r2.newWakeLock(r1, r3)     // Catch: java.lang.Throwable -> L1a
                r4.f1767b = r2     // Catch: java.lang.Throwable -> L1a
                r2.setReferenceCounted(r0)     // Catch: java.lang.Throwable -> L1a
            L3a:
                android.os.PowerManager$WakeLock r2 = r4.f1767b     // Catch: java.lang.Throwable -> L1a
                if (r2 != 0) goto L40
                monitor-exit(r4)
                return
            L40:
                if (r5 == 0) goto L45
                if (r6 == 0) goto L45
                r0 = r1
            L45:
                if (r0 == 0) goto L4b
                r2.acquire()     // Catch: java.lang.Throwable -> L1a
                goto L4e
            L4b:
                r2.release()     // Catch: java.lang.Throwable -> L1a
            L4e:
                monitor-exit(r4)
                return
            L50:
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L1a
                throw r5
        }
    }

    public i0(android.content.Context r2, android.os.Looper r3, C3.Q r4) {
            r1 = this;
            r1.<init>()
            C3.i0$a r0 = new C3.i0$a
            android.content.Context r2 = r2.getApplicationContext()
            r0.<init>(r2)
            r1.f1761a = r0
            r2 = 0
            C3.S r3 = r4.createHandler(r3, r2)
            r1.f1762b = r3
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            C3.S r2 = r4.createHandler(r3, r2)
            r1.f1763c = r2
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
            C3.t r2 = r4.f1762b
            if (r1 == 0) goto L15
            C3.e0 r0 = new C3.e0
            r0.<init>(r4, r5, r6)
            r2.post(r0)
            return
        L15:
            java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
            r1.<init>(r0)
            C3.f0 r0 = new C3.f0
            r3 = 0
            r0.<init>(r4, r3, r1)
            C3.t r3 = r4.f1763c
            r3.e(r0)
            C3.g0 r0 = new C3.g0
            r0.<init>(r4, r1, r5, r6)
            r2.post(r0)
            return
    }

    public final void b(boolean r2) {
            r1 = this;
            boolean r0 = r1.f1765e
            if (r0 != r2) goto L5
            goto Lf
        L5:
            r1.f1765e = r2
            boolean r0 = r1.f1764d
            if (r0 == 0) goto Lf
            r0 = 1
            r1.a(r0, r2)
        Lf:
            return
    }
}
