package Ue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f22646n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile java.util.concurrent.ScheduledExecutorService f22647o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final java.lang.Object f22648p = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f22649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.PowerManager.WakeLock f22650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.concurrent.ScheduledFuture f22652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f22653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.HashSet f22654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Ne.a f22656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p384se.a f22657i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.String f22658j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.HashMap f22659k;
    public final java.util.concurrent.atomic.AtomicInteger l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final java.util.concurrent.ScheduledExecutorService f22660m;

    static {
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.DAYS
            r1 = 366(0x16e, double:1.81E-321)
            long r0 = r0.toMillis(r1)
            Ue.a.f22646n = r0
            r0 = 0
            Ue.a.f22647o = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Ue.a.f22648p = r0
            return
    }

    public a(android.content.Context r8) {
            r7 = this;
            java.lang.String r0 = "wake:com.google.firebase.iid.WakeLockHolder"
            java.lang.String r1 = r8.getPackageName()
            r7.<init>()
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r7.f22649a = r2
            r2 = 0
            r7.f22651c = r2
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            r7.f22654f = r3
            r3 = 1
            r7.f22655g = r3
            se.a r4 = p384se.a.f75675a
            r7.f22657i = r4
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r7.f22659k = r4
            java.util.concurrent.atomic.AtomicInteger r4 = new java.util.concurrent.atomic.AtomicInteger
            r4.<init>(r2)
            r7.l = r4
            java.lang.String r4 = "WakeLock: wakeLockName must not be empty"
            p283ne.C5538m.f(r0, r4)
            r8.getApplicationContext()
            r4 = 0
            r7.f22656h = r4
            java.lang.String r5 = "com.google.android.gms"
            java.lang.String r6 = r8.getPackageName()
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L5c
            java.lang.String r5 = "*gcore*:"
            int r6 = r0.length()
            if (r6 == 0) goto L53
            java.lang.String r5 = r5.concat(r0)
            goto L59
        L53:
            java.lang.String r6 = new java.lang.String
            r6.<init>(r5)
            r5 = r6
        L59:
            r7.f22658j = r5
            goto L5e
        L5c:
            r7.f22658j = r0
        L5e:
            java.lang.String r5 = "power"
            java.lang.Object r5 = r8.getSystemService(r5)
            android.os.PowerManager r5 = (android.os.PowerManager) r5
            if (r5 == 0) goto L11d
            android.os.PowerManager$WakeLock r0 = r5.newWakeLock(r3, r0)
            r7.f22650b = r0
            java.lang.reflect.Method r0 = p384se.i.f75685a
            java.lang.Class<se.i> r0 = p384se.i.class
            monitor-enter(r0)
            java.lang.Boolean r5 = p384se.i.f75687c     // Catch: java.lang.Throwable -> L7d
            if (r5 == 0) goto L80
            boolean r5 = r5.booleanValue()     // Catch: java.lang.Throwable -> L7d
            monitor-exit(r0)
            goto L92
        L7d:
            r7 = move-exception
            goto L11b
        L80:
            java.lang.String r5 = "android.permission.UPDATE_DEVICE_STATS"
            int r5 = p235l2.a.a(r8, r5)     // Catch: java.lang.Throwable -> L7d
            if (r5 != 0) goto L8a
            r5 = r3
            goto L8b
        L8a:
            r5 = r2
        L8b:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Throwable -> L7d
            p384se.i.f75687c = r6     // Catch: java.lang.Throwable -> L7d
            monitor-exit(r0)
        L92:
            if (r5 == 0) goto Lfc
            int r0 = p384se.g.f75684a
            if (r1 == 0) goto La5
            java.lang.String r0 = r1.trim()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto La3
            goto La5
        La3:
            r0 = r2
            goto La6
        La5:
            r0 = r3
        La6:
            if (r0 == 0) goto Lac
            java.lang.String r1 = r8.getPackageName()
        Lac:
            android.content.pm.PackageManager r0 = r8.getPackageManager()
            if (r0 == 0) goto Lf0
            if (r1 == 0) goto Lf0
            ue.b r8 = p423ue.c.a(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Leb
            android.content.pm.ApplicationInfo r8 = r8.a(r2, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Leb
            if (r8 != 0) goto Lc4
            java.lang.String r8 = "Could not get applicationInfo from package: "
            r8.concat(r1)
            goto Lf0
        Lc4:
            int r8 = r8.uid
            android.os.WorkSource r4 = new android.os.WorkSource
            r4.<init>()
            java.lang.reflect.Method r0 = p384se.i.f75686b
            if (r0 == 0) goto Ldb
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Exception -> Lf0
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r1}     // Catch: java.lang.Exception -> Lf0
            r0.invoke(r4, r8)     // Catch: java.lang.Exception -> Lf0
            goto Lf0
        Ldb:
            java.lang.reflect.Method r0 = p384se.i.f75685a
            if (r0 == 0) goto Lf0
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Exception -> Lf0
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: java.lang.Exception -> Lf0
            r0.invoke(r4, r8)     // Catch: java.lang.Exception -> Lf0
            goto Lf0
        Leb:
            java.lang.String r8 = "Could not find package: "
            r8.concat(r1)
        Lf0:
            if (r4 == 0) goto Lfc
            android.os.PowerManager$WakeLock r8 = r7.f22650b
            r8.setWorkSource(r4)     // Catch: java.lang.Throwable -> Lf8
            goto Lfc
        Lf8:
            r8 = move-exception
            r8.toString()
        Lfc:
            java.util.concurrent.ScheduledExecutorService r8 = Ue.a.f22647o
            if (r8 != 0) goto L118
            java.lang.Object r0 = Ue.a.f22648p
            monitor-enter(r0)
            java.util.concurrent.ScheduledExecutorService r8 = Ue.a.f22647o     // Catch: java.lang.Throwable -> L112
            if (r8 != 0) goto L114
            java.util.concurrent.ScheduledExecutorService r8 = java.util.concurrent.Executors.newScheduledThreadPool(r3)     // Catch: java.lang.Throwable -> L112
            java.util.concurrent.ScheduledExecutorService r8 = java.util.concurrent.Executors.unconfigurableScheduledExecutorService(r8)     // Catch: java.lang.Throwable -> L112
            Ue.a.f22647o = r8     // Catch: java.lang.Throwable -> L112
            goto L114
        L112:
            r7 = move-exception
            goto L116
        L114:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L112
            goto L118
        L116:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L112
            throw r7
        L118:
            r7.f22660m = r8
            return
        L11b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7d
            throw r7
        L11d:
            Ne.b r7 = new Ne.b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r0 = 29
            r8.<init>(r0)
            java.lang.String r1 = "expected a non-null reference"
            r8.append(r1, r2, r0)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
    }

    public final void a(long r9) {
            r8 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r8.l
            r0.incrementAndGet()
            long r0 = Ue.a.f22646n
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r0 = java.lang.Math.min(r2, r0)
            r4 = 1
            long r0 = java.lang.Math.max(r0, r4)
            r4 = 0
            int r4 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r4 <= 0) goto L20
            long r0 = java.lang.Math.min(r9, r0)
        L20:
            java.lang.Object r9 = r8.f22649a
            monitor-enter(r9)
            boolean r10 = r8.b()     // Catch: java.lang.Throwable -> L3b
            if (r10 != 0) goto L3d
            Ne.a r10 = Ne.a.f13433a     // Catch: java.lang.Throwable -> L3b
            r8.f22656h = r10     // Catch: java.lang.Throwable -> L3b
            android.os.PowerManager$WakeLock r10 = r8.f22650b     // Catch: java.lang.Throwable -> L3b
            r10.acquire()     // Catch: java.lang.Throwable -> L3b
            se.a r10 = r8.f22657i     // Catch: java.lang.Throwable -> L3b
            r10.getClass()     // Catch: java.lang.Throwable -> L3b
            android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L3b
            goto L3d
        L3b:
            r8 = move-exception
            goto L97
        L3d:
            int r10 = r8.f22651c     // Catch: java.lang.Throwable -> L3b
            int r10 = r10 + 1
            r8.f22651c = r10     // Catch: java.lang.Throwable -> L3b
            boolean r10 = r8.f22655g     // Catch: java.lang.Throwable -> L3b
            r4 = 0
            if (r10 == 0) goto L4b
            android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L3b
        L4b:
            java.util.HashMap r10 = r8.f22659k     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r10 = r10.get(r4)     // Catch: java.lang.Throwable -> L3b
            Ue.c r10 = (Ue.c) r10     // Catch: java.lang.Throwable -> L3b
            if (r10 != 0) goto L5f
            Ue.c r10 = new Ue.c     // Catch: java.lang.Throwable -> L3b
            r10.<init>()     // Catch: java.lang.Throwable -> L3b
            java.util.HashMap r5 = r8.f22659k     // Catch: java.lang.Throwable -> L3b
            r5.put(r4, r10)     // Catch: java.lang.Throwable -> L3b
        L5f:
            int r4 = r10.f22662a     // Catch: java.lang.Throwable -> L3b
            int r4 = r4 + 1
            r10.f22662a = r4     // Catch: java.lang.Throwable -> L3b
            se.a r10 = r8.f22657i     // Catch: java.lang.Throwable -> L3b
            r10.getClass()     // Catch: java.lang.Throwable -> L3b
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L3b
            long r6 = r2 - r4
            int r10 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r10 <= 0) goto L76
            long r2 = r4 + r0
        L76:
            long r4 = r8.f22653e     // Catch: java.lang.Throwable -> L3b
            int r10 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r10 <= 0) goto L95
            r8.f22653e = r2     // Catch: java.lang.Throwable -> L3b
            java.util.concurrent.ScheduledFuture r10 = r8.f22652d     // Catch: java.lang.Throwable -> L3b
            if (r10 == 0) goto L86
            r2 = 0
            r10.cancel(r2)     // Catch: java.lang.Throwable -> L3b
        L86:
            java.util.concurrent.ScheduledExecutorService r10 = r8.f22660m     // Catch: java.lang.Throwable -> L3b
            Ue.b r2 = new Ue.b     // Catch: java.lang.Throwable -> L3b
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L3b
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L3b
            java.util.concurrent.ScheduledFuture r10 = r10.schedule(r2, r0, r3)     // Catch: java.lang.Throwable -> L3b
            r8.f22652d = r10     // Catch: java.lang.Throwable -> L3b
        L95:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L3b
            return
        L97:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L3b
            throw r8
    }

    public final boolean b() {
            r1 = this;
            java.lang.Object r0 = r1.f22649a
            monitor-enter(r0)
            int r1 = r1.f22651c     // Catch: java.lang.Throwable -> Lc
            if (r1 <= 0) goto L9
            r1 = 1
            goto La
        L9:
            r1 = 0
        La:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            throw r1
    }

    public final void c() {
            r4 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r4.l
            int r0 = r0.decrementAndGet()
            if (r0 >= 0) goto L13
            java.lang.String r0 = r4.f22658j
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = " release without a matched acquire!"
            r0.concat(r1)
        L13:
            java.lang.Object r0 = r4.f22649a
            monitor-enter(r0)
            boolean r1 = r4.f22655g     // Catch: java.lang.Throwable -> L3e
            r2 = 0
            if (r1 == 0) goto L1e
            android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L3e
        L1e:
            java.util.HashMap r1 = r4.f22659k     // Catch: java.lang.Throwable -> L3e
            boolean r1 = r1.containsKey(r2)     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L40
            java.util.HashMap r1 = r4.f22659k     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L3e
            Ue.c r1 = (Ue.c) r1     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L4b
            int r3 = r1.f22662a     // Catch: java.lang.Throwable -> L3e
            int r3 = r3 + (-1)
            r1.f22662a = r3     // Catch: java.lang.Throwable -> L3e
            if (r3 != 0) goto L4b
            java.util.HashMap r1 = r4.f22659k     // Catch: java.lang.Throwable -> L3e
            r1.remove(r2)     // Catch: java.lang.Throwable -> L3e
            goto L4b
        L3e:
            r4 = move-exception
            goto L50
        L40:
            java.lang.String r1 = r4.f22658j     // Catch: java.lang.Throwable -> L3e
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r2 = " counter does not exist"
            r1.concat(r2)     // Catch: java.lang.Throwable -> L3e
        L4b:
            r4.e()     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            return
        L50:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            throw r4
    }

    public final void d() {
            r1 = this;
            java.util.HashSet r1 = r1.f22654f
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L9
            goto L17
        L9:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r1)
            r1.clear()
            int r1 = r0.size()
            if (r1 > 0) goto L18
        L17:
            return
        L18:
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            Ue.d r1 = (Ue.d) r1
            r1 = 0
            throw r1
    }

    public final void e() {
            r5 = this;
            java.lang.Object r0 = r5.f22649a
            monitor-enter(r0)
            boolean r1 = r5.b()     // Catch: java.lang.Throwable -> Lb
            if (r1 != 0) goto Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return
        Lb:
            r5 = move-exception
            goto L99
        Le:
            boolean r1 = r5.f22655g     // Catch: java.lang.Throwable -> Lb
            r2 = 0
            if (r1 == 0) goto L1e
            int r1 = r5.f22651c     // Catch: java.lang.Throwable -> Lb
            int r1 = r1 + (-1)
            r5.f22651c = r1     // Catch: java.lang.Throwable -> Lb
            if (r1 > 0) goto L1c
            goto L20
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return
        L1e:
            r5.f22651c = r2     // Catch: java.lang.Throwable -> Lb
        L20:
            r5.d()     // Catch: java.lang.Throwable -> Lb
            java.util.HashMap r1 = r5.f22659k     // Catch: java.lang.Throwable -> Lb
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> Lb
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lb
        L2d:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> Lb
            if (r3 == 0) goto L3c
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> Lb
            Ue.c r3 = (Ue.c) r3     // Catch: java.lang.Throwable -> Lb
            r3.f22662a = r2     // Catch: java.lang.Throwable -> Lb
            goto L2d
        L3c:
            java.util.HashMap r1 = r5.f22659k     // Catch: java.lang.Throwable -> Lb
            r1.clear()     // Catch: java.lang.Throwable -> Lb
            java.util.concurrent.ScheduledFuture r1 = r5.f22652d     // Catch: java.lang.Throwable -> Lb
            r3 = 0
            if (r1 == 0) goto L4f
            r1.cancel(r2)     // Catch: java.lang.Throwable -> Lb
            r5.f22652d = r3     // Catch: java.lang.Throwable -> Lb
            r1 = 0
            r5.f22653e = r1     // Catch: java.lang.Throwable -> Lb
        L4f:
            android.os.PowerManager$WakeLock r1 = r5.f22650b     // Catch: java.lang.Throwable -> Lb
            boolean r1 = r1.isHeld()     // Catch: java.lang.Throwable -> Lb
            if (r1 == 0) goto L8c
            android.os.PowerManager$WakeLock r1 = r5.f22650b     // Catch: java.lang.Throwable -> L63 java.lang.RuntimeException -> L65
            r1.release()     // Catch: java.lang.Throwable -> L63 java.lang.RuntimeException -> L65
            Ne.a r1 = r5.f22656h     // Catch: java.lang.Throwable -> Lb
            if (r1 == 0) goto L97
            r5.f22656h = r3     // Catch: java.lang.Throwable -> Lb
            goto L97
        L63:
            r1 = move-exception
            goto L85
        L65:
            r1 = move-exception
            java.lang.Class r2 = r1.getClass()     // Catch: java.lang.Throwable -> L63
            java.lang.Class<java.lang.RuntimeException> r4 = java.lang.RuntimeException.class
            boolean r2 = r2.equals(r4)     // Catch: java.lang.Throwable -> L63
            if (r2 == 0) goto L84
            java.lang.String r1 = r5.f22658j     // Catch: java.lang.Throwable -> L63
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = " failed to release!"
            r1.concat(r2)     // Catch: java.lang.Throwable -> L63
            Ne.a r1 = r5.f22656h     // Catch: java.lang.Throwable -> Lb
            if (r1 == 0) goto L97
            r5.f22656h = r3     // Catch: java.lang.Throwable -> Lb
            goto L97
        L84:
            throw r1     // Catch: java.lang.Throwable -> L63
        L85:
            Ne.a r2 = r5.f22656h     // Catch: java.lang.Throwable -> Lb
            if (r2 == 0) goto L8b
            r5.f22656h = r3     // Catch: java.lang.Throwable -> Lb
        L8b:
            throw r1     // Catch: java.lang.Throwable -> Lb
        L8c:
            java.lang.String r5 = r5.f22658j     // Catch: java.lang.Throwable -> Lb
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> Lb
            java.lang.String r1 = " should be held!"
            r5.concat(r1)     // Catch: java.lang.Throwable -> Lb
        L97:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return
        L99:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r5
    }
}
