package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements android.content.ServiceConnection, p283ne.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f65979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f65980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f65981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.os.IBinder f65982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p283ne.c0 f65983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.content.ComponentName f65984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p283ne.f0 f65985g;

    public d0(p283ne.f0 r1, p283ne.c0 r2) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f65985g = r1
            r0.f65983e = r2
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f65979a = r1
            r1 = 2
            r0.f65980b = r1
            return
    }

    public final p206je.C5155b a(java.lang.String r11, java.util.concurrent.Executor r12) {
            r10 = this;
            ne.f0 r0 = r10.f65985g     // Catch: p283ne.N -> L6d
            android.content.Context r0 = r0.f66009e     // Catch: p283ne.N -> L6d
            ne.c0 r1 = r10.f65983e     // Catch: p283ne.N -> L6d
            android.content.Intent r5 = p283ne.P.a(r0, r1)     // Catch: p283ne.N -> L6d
            r0 = 3
            r10.f65980b = r0
            android.os.StrictMode$VmPolicy r1 = android.os.StrictMode.getVmPolicy()
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r0 < r2) goto L27
            android.os.StrictMode$VmPolicy$Builder r0 = new android.os.StrictMode$VmPolicy$Builder
            r0.<init>(r1)
            android.os.StrictMode$VmPolicy$Builder r0 = p384se.j.a(r0)
            android.os.StrictMode$VmPolicy r0 = r0.build()
            android.os.StrictMode.setVmPolicy(r0)
        L27:
            ne.f0 r0 = r10.f65985g     // Catch: java.lang.Throwable -> L50
            re.a r2 = r0.f66011g     // Catch: java.lang.Throwable -> L50
            android.content.Context r3 = r0.f66009e     // Catch: java.lang.Throwable -> L50
            ne.c0 r9 = r10.f65983e     // Catch: java.lang.Throwable -> L50
            r7 = 4225(0x1081, float:5.92E-42)
            r6 = r10
            r4 = r11
            r8 = r12
            boolean r10 = r2.d(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L50
            r6.f65981c = r10     // Catch: java.lang.Throwable -> L50
            if (r10 == 0) goto L53
            Ie.k r10 = r0.f66010f     // Catch: java.lang.Throwable -> L50
            r11 = 1
            android.os.Message r10 = r10.obtainMessage(r11, r9)     // Catch: java.lang.Throwable -> L50
            Ie.k r11 = r0.f66010f     // Catch: java.lang.Throwable -> L50
            long r2 = r0.f66013i     // Catch: java.lang.Throwable -> L50
            r11.sendMessageDelayed(r10, r2)     // Catch: java.lang.Throwable -> L50
            je.b r10 = p206je.C5155b.f61139f     // Catch: java.lang.Throwable -> L50
            android.os.StrictMode.setVmPolicy(r1)
            return r10
        L50:
            r0 = move-exception
            r10 = r0
            goto L69
        L53:
            r10 = 2
            r6.f65980b = r10     // Catch: java.lang.Throwable -> L50
            re.a r10 = r0.f66011g     // Catch: java.lang.Throwable -> L50 java.lang.IllegalArgumentException -> L5d
            android.content.Context r11 = r0.f66009e     // Catch: java.lang.Throwable -> L50 java.lang.IllegalArgumentException -> L5d
            r10.c(r11, r6)     // Catch: java.lang.Throwable -> L50 java.lang.IllegalArgumentException -> L5d
        L5d:
            je.b r10 = new je.b     // Catch: java.lang.Throwable -> L50
            r11 = 0
            r12 = 16
            r10.<init>(r12, r11, r11)     // Catch: java.lang.Throwable -> L50
            android.os.StrictMode.setVmPolicy(r1)
            goto L71
        L69:
            android.os.StrictMode.setVmPolicy(r1)
            throw r10
        L6d:
            r0 = move-exception
            r10 = r0
            je.b r10 = r10.f65918a
        L71:
            return r10
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(android.content.ComponentName r1) {
            r0 = this;
            r0.onServiceDisconnected(r1)
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName r5, android.os.IBinder r6) {
            r4 = this;
            ne.f0 r0 = r4.f65985g
            java.util.HashMap r1 = r0.f66008d
            monitor-enter(r1)
            Ie.k r0 = r0.f66010f     // Catch: java.lang.Throwable -> L2b
            ne.c0 r2 = r4.f65983e     // Catch: java.lang.Throwable -> L2b
            r3 = 1
            r0.removeMessages(r3, r2)     // Catch: java.lang.Throwable -> L2b
            r4.f65982d = r6     // Catch: java.lang.Throwable -> L2b
            r4.f65984f = r5     // Catch: java.lang.Throwable -> L2b
            java.util.HashMap r0 = r4.f65979a     // Catch: java.lang.Throwable -> L2b
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L2b
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L2b
        L1b:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L2b
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L2b
            android.content.ServiceConnection r2 = (android.content.ServiceConnection) r2     // Catch: java.lang.Throwable -> L2b
            r2.onServiceConnected(r5, r6)     // Catch: java.lang.Throwable -> L2b
            goto L1b
        L2b:
            r4 = move-exception
            goto L31
        L2d:
            r4.f65980b = r3     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2b
            return
        L31:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2b
            throw r4
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName r5) {
            r4 = this;
            ne.f0 r0 = r4.f65985g
            java.util.HashMap r1 = r0.f66008d
            monitor-enter(r1)
            Ie.k r0 = r0.f66010f     // Catch: java.lang.Throwable -> L2c
            ne.c0 r2 = r4.f65983e     // Catch: java.lang.Throwable -> L2c
            r3 = 1
            r0.removeMessages(r3, r2)     // Catch: java.lang.Throwable -> L2c
            r0 = 0
            r4.f65982d = r0     // Catch: java.lang.Throwable -> L2c
            r4.f65984f = r5     // Catch: java.lang.Throwable -> L2c
            java.util.HashMap r0 = r4.f65979a     // Catch: java.lang.Throwable -> L2c
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L2c
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L2c
        L1c:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L2c
            android.content.ServiceConnection r2 = (android.content.ServiceConnection) r2     // Catch: java.lang.Throwable -> L2c
            r2.onServiceDisconnected(r5)     // Catch: java.lang.Throwable -> L2c
            goto L1c
        L2c:
            r4 = move-exception
            goto L33
        L2e:
            r5 = 2
            r4.f65980b = r5     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2c
            return
        L33:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2c
            throw r4
    }
}
