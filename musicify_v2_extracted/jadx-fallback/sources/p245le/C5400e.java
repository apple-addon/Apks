package p245le;

/* JADX INFO: renamed from: le.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5400e implements android.os.Handler.Callback {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Status f64399M = null;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Status f64400Q = null;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final java.lang.Object f64401T = null;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static p245le.C5400e f64402U;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Ge.f f64403H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public volatile boolean f64404L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f64405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f64406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p283ne.C5541p f64407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p324pe.c f64408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.content.Context f64409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p206je.C5158e f64410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p283ne.A f64411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicInteger f64412h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicInteger f64413j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f64414k;
    public p245le.C5413s l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final F.C1094b f64415x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final F.C1094b f64416y;

    static {
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = 4
            java.lang.String r2 = "Sign-out occurred while this API call was in progress."
            r3 = 0
            r0.<init>(r1, r2, r3, r3)
            p245le.C5400e.f64399M = r0
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            java.lang.String r2 = "The user must be signed in to make this API call."
            r0.<init>(r1, r2, r3, r3)
            p245le.C5400e.f64400Q = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p245le.C5400e.f64401T = r0
            return
    }

    public C5400e(android.content.Context r6, android.os.Looper r7, p206je.C5158e r8) {
            r5 = this;
            r5.<init>()
            r0 = 10000(0x2710, double:4.9407E-320)
            r5.f64405a = r0
            r0 = 0
            r5.f64406b = r0
            java.util.concurrent.atomic.AtomicInteger r1 = new java.util.concurrent.atomic.AtomicInteger
            r2 = 1
            r1.<init>(r2)
            r5.f64412h = r1
            java.util.concurrent.atomic.AtomicInteger r1 = new java.util.concurrent.atomic.AtomicInteger
            r1.<init>(r0)
            r5.f64413j = r1
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap
            r3 = 5
            r4 = 1061158912(0x3f400000, float:0.75)
            r1.<init>(r3, r4, r2)
            r5.f64414k = r1
            r1 = 0
            r5.l = r1
            F.b r3 = new F.b
            r3.<init>(r1)
            r5.f64415x = r3
            F.b r3 = new F.b
            r3.<init>(r1)
            r5.f64416y = r3
            r5.f64404L = r2
            r5.f64409e = r6
            Ge.f r1 = new Ge.f
            r1.<init>(r7, r5)
            android.os.Looper.getMainLooper()
            r5.f64403H = r1
            r5.f64410f = r8
            ne.A r7 = new ne.A
            r7.<init>(r8)
            r5.f64411g = r7
            android.content.pm.PackageManager r6 = r6.getPackageManager()
            java.lang.Boolean r7 = p384se.b.f75679d
            if (r7 != 0) goto L5f
            java.lang.String r7 = "android.hardware.type.automotive"
            boolean r6 = r6.hasSystemFeature(r7)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            p384se.b.f75679d = r6
        L5f:
            java.lang.Boolean r6 = p384se.b.f75679d
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L69
            r5.f64404L = r0
        L69:
            r5 = 6
            android.os.Message r5 = r1.obtainMessage(r5)
            r1.sendMessage(r5)
            return
    }

    public static com.google.android.gms.common.api.Status c(p245le.C5396a r5, p206je.C5155b r6) {
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            ke.a r5 = r5.f64383b
            java.lang.String r5 = r5.f62856b
            java.lang.String r1 = java.lang.String.valueOf(r6)
            java.lang.String r2 = java.lang.String.valueOf(r5)
            int r2 = r2.length()
            int r3 = r1.length()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r2 = r2 + 63
            int r2 = r2 + r3
            r4.<init>(r2)
            java.lang.String r2 = "API: "
            java.lang.String r3 = " is not available on this device. Connection failed with: "
            java.lang.String r5 = I3.C1283d.e(r4, r2, r5, r3, r1)
            android.app.PendingIntent r1 = r6.f61142c
            r2 = 17
            r0.<init>(r2, r5, r1, r6)
            return r0
    }

    public static p245le.C5400e d(android.content.Context r5) {
            java.lang.Object r0 = p245le.C5400e.f64401T
            monitor-enter(r0)
            le.e r1 = p245le.C5400e.f64402U     // Catch: java.lang.Throwable -> L35
            if (r1 != 0) goto L39
            java.lang.Object r1 = p283ne.AbstractC5533h.f66017a     // Catch: java.lang.Throwable -> L35
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L35
            android.os.HandlerThread r2 = p283ne.AbstractC5533h.f66019c     // Catch: java.lang.Throwable -> L10
            if (r2 == 0) goto L12
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            goto L23
        L10:
            r5 = move-exception
            goto L37
        L12:
            android.os.HandlerThread r2 = new android.os.HandlerThread     // Catch: java.lang.Throwable -> L10
            java.lang.String r3 = "GoogleApiHandler"
            r4 = 9
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L10
            p283ne.AbstractC5533h.f66019c = r2     // Catch: java.lang.Throwable -> L10
            r2.start()     // Catch: java.lang.Throwable -> L10
            android.os.HandlerThread r2 = p283ne.AbstractC5533h.f66019c     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
        L23:
            android.os.Looper r1 = r2.getLooper()     // Catch: java.lang.Throwable -> L35
            le.e r2 = new le.e     // Catch: java.lang.Throwable -> L35
            android.content.Context r5 = r5.getApplicationContext()     // Catch: java.lang.Throwable -> L35
            je.e r3 = p206je.C5158e.f61153d     // Catch: java.lang.Throwable -> L35
            r2.<init>(r5, r1, r3)     // Catch: java.lang.Throwable -> L35
            p245le.C5400e.f64402U = r2     // Catch: java.lang.Throwable -> L35
            goto L39
        L35:
            r5 = move-exception
            goto L3d
        L37:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r5     // Catch: java.lang.Throwable -> L35
        L39:
            le.e r5 = p245le.C5400e.f64402U     // Catch: java.lang.Throwable -> L35
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            return r5
        L3d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            throw r5
    }

    public final p245le.C5419y a(p227ke.f r4) {
            r3 = this;
            java.util.concurrent.ConcurrentHashMap r0 = r3.f64414k
            le.a r1 = r4.f62872f
            java.lang.Object r2 = r0.get(r1)
            le.y r2 = (p245le.C5419y) r2
            if (r2 != 0) goto L14
            le.y r2 = new le.y
            r2.<init>(r3, r4)
            r0.put(r1, r2)
        L14:
            ke.a$f r4 = r2.f64460g
            boolean r4 = r4.g()
            if (r4 == 0) goto L21
            F.b r3 = r3.f64416y
            r3.add(r1)
        L21:
            r2.p()
            return r2
    }

    public final void b(Ve.l r9, int r10, p227ke.f r11) {
            r8 = this;
            if (r10 == 0) goto L73
            le.a r3 = r11.f62872f
            boolean r11 = r8.f()
            if (r11 != 0) goto Lb
            goto L45
        Lb:
            ne.n r11 = p283ne.C5539n.a()
            ne.o r11 = r11.f66036a
            r0 = 1
            if (r11 == 0) goto L48
            boolean r1 = r11.f66038b
            if (r1 == 0) goto L45
            java.util.concurrent.ConcurrentHashMap r1 = r8.f64414k
            java.lang.Object r1 = r1.get(r3)
            le.y r1 = (p245le.C5419y) r1
            if (r1 == 0) goto L42
            ke.a$f r2 = r1.f64460g
            boolean r4 = r2 instanceof p283ne.AbstractC5527b
            if (r4 == 0) goto L45
            ne.b r2 = (p283ne.AbstractC5527b) r2
            ne.Y r4 = r2.f65947Z
            if (r4 == 0) goto L42
            boolean r4 = r2.b()
            if (r4 != 0) goto L42
            ne.e r11 = p245le.F.a(r1, r2, r10)
            if (r11 == 0) goto L45
            int r2 = r1.f64469q
            int r2 = r2 + r0
            r1.f64469q = r2
            boolean r0 = r11.f65988c
            goto L48
        L42:
            boolean r0 = r11.f66039c
            goto L48
        L45:
            r10 = 0
            r1 = r8
            goto L62
        L48:
            le.F r11 = new le.F
            r1 = 0
            if (r0 == 0) goto L53
            long r4 = java.lang.System.currentTimeMillis()
            goto L54
        L53:
            r4 = r1
        L54:
            if (r0 == 0) goto L5a
            long r1 = android.os.SystemClock.elapsedRealtime()
        L5a:
            r0 = r11
            r6 = r1
            r1 = r8
            r2 = r10
            r0.<init>(r1, r2, r3, r4, r6)
            r10 = r0
        L62:
            if (r10 == 0) goto L73
            Ve.F r8 = r9.f24187a
            Ge.f r9 = r1.f64403H
            java.util.Objects.requireNonNull(r9)
            le.C r11 = new le.C
            r11.<init>(r9)
            r8.c(r11, r10)
        L73:
            return
    }

    public final void e(p245le.C5413s r3) {
            r2 = this;
            java.lang.Object r0 = p245le.C5400e.f64401T
            monitor-enter(r0)
            le.s r1 = r2.l     // Catch: java.lang.Throwable -> Lf
            if (r1 == r3) goto L11
            r2.l = r3     // Catch: java.lang.Throwable -> Lf
            F.b r1 = r2.f64415x     // Catch: java.lang.Throwable -> Lf
            r1.clear()     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r2 = move-exception
            goto L1a
        L11:
            F.b r2 = r2.f64415x     // Catch: java.lang.Throwable -> Lf
            F.b r3 = r3.f64453f     // Catch: java.lang.Throwable -> Lf
            r2.addAll(r3)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }

    public final boolean f() {
            r2 = this;
            boolean r0 = r2.f64406b
            if (r0 == 0) goto L5
            goto L24
        L5:
            ne.n r0 = p283ne.C5539n.a()
            ne.o r0 = r0.f66036a
            if (r0 == 0) goto L11
            boolean r0 = r0.f66038b
            if (r0 == 0) goto L24
        L11:
            ne.A r2 = r2.f64411g
            android.util.SparseIntArray r2 = r2.f65897a
            monitor-enter(r2)
            r0 = -1
            r1 = 203400000(0xc1fa340, float:1.2298041E-31)
            int r1 = r2.get(r1, r0)     // Catch: java.lang.Throwable -> L28
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L28
            if (r1 == r0) goto L26
            if (r1 != 0) goto L24
            goto L26
        L24:
            r2 = 0
            return r2
        L26:
            r2 = 1
            return r2
        L28:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L28
            throw r0
    }

    public final boolean g(p206je.C5155b r7, int r8) {
            r6 = this;
            je.e r0 = r6.f64410f
            r0.getClass()
            android.content.Context r6 = r6.f64409e
            boolean r1 = p423ue.a.i(r6)
            r2 = 0
            if (r1 == 0) goto Lf
            goto L53
        Lf:
            int r1 = r7.f61141b
            r3 = 1
            android.app.PendingIntent r7 = r7.f61142c
            if (r1 == 0) goto L1a
            if (r7 == 0) goto L1a
            r4 = r3
            goto L1b
        L1a:
            r4 = r2
        L1b:
            if (r4 == 0) goto L1e
            goto L2c
        L1e:
            r7 = 0
            android.content.Intent r4 = r0.a(r1, r6, r7)
            if (r4 != 0) goto L26
            goto L2c
        L26:
            r7 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r7 = android.app.PendingIntent.getActivity(r6, r2, r4, r7)
        L2c:
            if (r7 == 0) goto L53
            int r4 = com.google.android.gms.common.api.GoogleApiActivity.f52818b
            android.content.Intent r4 = new android.content.Intent
            java.lang.Class<com.google.android.gms.common.api.GoogleApiActivity> r5 = com.google.android.gms.common.api.GoogleApiActivity.class
            r4.<init>(r6, r5)
            java.lang.String r5 = "pending_intent"
            r4.putExtra(r5, r7)
            java.lang.String r7 = "failing_client_id"
            r4.putExtra(r7, r8)
            java.lang.String r7 = "notify_manager"
            r4.putExtra(r7, r3)
            int r7 = Ge.e.f5401a
            r8 = 134217728(0x8000000, float:3.85186E-34)
            r7 = r7 | r8
            android.app.PendingIntent r7 = android.app.PendingIntent.getActivity(r6, r2, r4, r7)
            r0.f(r6, r1, r7)
            return r3
        L53:
            return r2
    }

    public final void h(p206je.C5155b r3, int r4) {
            r2 = this;
            boolean r0 = r2.g(r3, r4)
            if (r0 != 0) goto L11
            Ge.f r2 = r2.f64403H
            r0 = 5
            r1 = 0
            android.os.Message r3 = r2.obtainMessage(r0, r4, r1, r3)
            r2.sendMessage(r3)
        L11:
            return
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r1.what
            Ge.f r3 = r0.f64403H
            java.util.concurrent.ConcurrentHashMap r4 = r0.f64414k
            r5 = 300000(0x493e0, double:1.482197E-318)
            r7 = 17
            r8 = 0
            r9 = 1
            r10 = 0
            switch(r2) {
                case 1: goto L3c8;
                case 2: goto L3c0;
                case 3: goto L39f;
                case 4: goto L36a;
                case 5: goto L2eb;
                case 6: goto L283;
                case 7: goto L27b;
                case 8: goto L36a;
                case 9: goto L25c;
                case 10: goto L236;
                case 11: goto L1d9;
                case 12: goto L1c5;
                case 13: goto L36a;
                case 14: goto L1ad;
                case 15: goto L17b;
                case 16: goto Lf8;
                case 17: goto Lce;
                case 18: goto L28;
                case 19: goto L25;
                default: goto L15;
            }
        L15:
            java.lang.String r0 = java.lang.String.valueOf(r2)
            int r0 = r0.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 20
            r1.<init>(r0)
            return r8
        L25:
            r0.f64406b = r8
            return r9
        L28:
            java.lang.Object r1 = r1.obj
            le.G r1 = (p245le.G) r1
            long r4 = r1.f64354c
            r11 = 0
            int r2 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            ne.k r6 = r1.f64352a
            int r8 = r1.f64353b
            if (r2 != 0) goto L5f
            ne.p r1 = new ne.p
            ne.k[] r2 = new p283ne.C5536k[]{r6}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.<init>(r8, r2)
            pe.c r2 = r0.f64408d
            if (r2 != 0) goto L59
            ne.q r7 = p283ne.C5542q.f66044b
            pe.c r3 = new pe.c
            ke.f$a r8 = ke.f.a.f62878c
            ke.a r6 = p324pe.c.l
            android.content.Context r4 = r0.f64409e
            r5 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            r0.f64408d = r3
        L59:
            pe.c r0 = r0.f64408d
            r0.e(r1)
            return r9
        L5f:
            ne.p r2 = r0.f64407c
            if (r2 == 0) goto Lb3
            java.util.List r11 = r2.f66043b
            int r2 = r2.f66042a
            if (r2 != r8) goto L87
            if (r11 == 0) goto L74
            int r2 = r11.size()
            int r1 = r1.f64355d
            if (r2 < r1) goto L74
            goto L87
        L74:
            ne.p r1 = r0.f64407c
            java.util.List r2 = r1.f66043b
            if (r2 != 0) goto L81
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f66043b = r2
        L81:
            java.util.List r1 = r1.f66043b
            r1.add(r6)
            goto Lb3
        L87:
            r3.removeMessages(r7)
            ne.p r1 = r0.f64407c
            if (r1 == 0) goto Lb3
            int r2 = r1.f66042a
            if (r2 > 0) goto L98
            boolean r2 = r0.f()
            if (r2 == 0) goto Lb1
        L98:
            pe.c r2 = r0.f64408d
            if (r2 != 0) goto Lac
            ne.q r15 = p283ne.C5542q.f66044b
            pe.c r11 = new pe.c
            ke.f$a r16 = ke.f.a.f62878c
            ke.a r14 = p324pe.c.l
            android.content.Context r12 = r0.f64409e
            r13 = 0
            r11.<init>(r12, r13, r14, r15, r16)
            r0.f64408d = r11
        Lac:
            pe.c r2 = r0.f64408d
            r2.e(r1)
        Lb1:
            r0.f64407c = r10
        Lb3:
            ne.p r1 = r0.f64407c
            if (r1 != 0) goto L3fa
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.add(r6)
            ne.p r2 = new ne.p
            r2.<init>(r8, r1)
            r0.f64407c = r2
            android.os.Message r0 = r3.obtainMessage(r7)
            r3.sendMessageDelayed(r0, r4)
            return r9
        Lce:
            ne.p r1 = r0.f64407c
            if (r1 == 0) goto L3fa
            int r2 = r1.f66042a
            if (r2 > 0) goto Ldc
            boolean r2 = r0.f()
            if (r2 == 0) goto Lf5
        Ldc:
            pe.c r2 = r0.f64408d
            if (r2 != 0) goto Lf0
            ne.q r7 = p283ne.C5542q.f66044b
            pe.c r3 = new pe.c
            ke.f$a r8 = ke.f.a.f62878c
            ke.a r6 = p324pe.c.l
            android.content.Context r4 = r0.f64409e
            r5 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            r0.f64408d = r3
        Lf0:
            pe.c r2 = r0.f64408d
            r2.e(r1)
        Lf5:
            r0.f64407c = r10
            return r9
        Lf8:
            java.lang.Object r0 = r1.obj
            le.z r0 = (p245le.C5420z) r0
            le.a r1 = r0.f64471a
            boolean r1 = r4.containsKey(r1)
            if (r1 == 0) goto L3fa
            le.a r1 = r0.f64471a
            java.lang.Object r1 = r4.get(r1)
            le.y r1 = (p245le.C5419y) r1
            java.util.ArrayList r2 = r1.f64467o
            boolean r2 = r2.remove(r0)
            if (r2 == 0) goto L3fa
            le.e r2 = r1.f64470r
            Ge.f r3 = r2.f64403H
            r4 = 15
            r3.removeMessages(r4, r0)
            Ge.f r2 = r2.f64403H
            r3 = 16
            r2.removeMessages(r3, r0)
            java.util.LinkedList r2 = r1.f64459f
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r2.size()
            r3.<init>(r4)
            java.util.Iterator r4 = r2.iterator()
        L133:
            boolean r5 = r4.hasNext()
            je.d r6 = r0.f64472b
            if (r5 == 0) goto L162
            java.lang.Object r5 = r4.next()
            le.Y r5 = (p245le.Y) r5
            boolean r7 = r5 instanceof p245le.H
            if (r7 == 0) goto L133
            r7 = r5
            le.H r7 = (p245le.H) r7
            je.d[] r7 = r7.f(r1)
            if (r7 == 0) goto L133
            int r10 = r7.length
            r11 = r8
        L150:
            if (r11 >= r10) goto L133
            r12 = r7[r11]
            boolean r12 = p283ne.C5537l.a(r12, r6)
            if (r12 == 0) goto L160
            if (r11 < 0) goto L133
            r3.add(r5)
            goto L133
        L160:
            int r11 = r11 + r9
            goto L150
        L162:
            int r0 = r3.size()
        L166:
            if (r8 >= r0) goto L3fa
            java.lang.Object r1 = r3.get(r8)
            le.Y r1 = (p245le.Y) r1
            r2.remove(r1)
            ke.m r4 = new ke.m
            r4.<init>(r6)
            r1.b(r4)
            int r8 = r8 + r9
            goto L166
        L17b:
            java.lang.Object r0 = r1.obj
            le.z r0 = (p245le.C5420z) r0
            le.a r1 = r0.f64471a
            boolean r1 = r4.containsKey(r1)
            if (r1 == 0) goto L3fa
            le.a r1 = r0.f64471a
            java.lang.Object r1 = r4.get(r1)
            le.y r1 = (p245le.C5419y) r1
            java.util.ArrayList r2 = r1.f64467o
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L199
            goto L3fa
        L199:
            boolean r0 = r1.f64466n
            if (r0 != 0) goto L3fa
            ke.a$f r0 = r1.f64460g
            boolean r0 = r0.k()
            if (r0 != 0) goto L1a9
            r1.p()
            return r9
        L1a9:
            r1.d()
            return r9
        L1ad:
            java.lang.Object r0 = r1.obj
            le.t r0 = (p245le.C5414t) r0
            r0.getClass()
            boolean r0 = r4.containsKey(r10)
            if (r0 != 0) goto L1bb
            throw r10
        L1bb:
            java.lang.Object r0 = r4.get(r10)
            le.y r0 = (p245le.C5419y) r0
            r0.i(r8)
            throw r10
        L1c5:
            java.lang.Object r0 = r1.obj
            boolean r0 = r4.containsKey(r0)
            if (r0 == 0) goto L3fa
            java.lang.Object r0 = r1.obj
            java.lang.Object r0 = r4.get(r0)
            le.y r0 = (p245le.C5419y) r0
            r0.i(r9)
            return r9
        L1d9:
            java.lang.Object r0 = r1.obj
            boolean r0 = r4.containsKey(r0)
            if (r0 == 0) goto L3fa
            java.lang.Object r0 = r1.obj
            java.lang.Object r0 = r4.get(r0)
            le.y r0 = (p245le.C5419y) r0
            le.e r1 = r0.f64470r
            Ge.f r2 = r1.f64403H
            p283ne.C5538m.c(r2)
            boolean r2 = r0.f64466n
            if (r2 == 0) goto L3fa
            if (r2 == 0) goto L20a
            le.e r2 = r0.f64470r
            Ge.f r3 = r2.f64403H
            le.a r4 = r0.f64461h
            r5 = 11
            r3.removeMessages(r5, r4)
            Ge.f r2 = r2.f64403H
            r3 = 9
            r2.removeMessages(r3, r4)
            r0.f64466n = r8
        L20a:
            int r2 = p206je.C5159f.f61154a
            je.e r3 = r1.f64410f
            android.content.Context r1 = r1.f64409e
            int r1 = r3.b(r1, r2)
            r2 = 18
            if (r1 != r2) goto L222
            com.google.android.gms.common.api.Status r1 = new com.google.android.gms.common.api.Status
            r2 = 21
            java.lang.String r3 = "Connection timed out waiting for Google Play services update to complete."
            r1.<init>(r2, r3, r10, r10)
            goto L22b
        L222:
            com.google.android.gms.common.api.Status r1 = new com.google.android.gms.common.api.Status
            r2 = 22
            java.lang.String r3 = "API failed to connect while resuming due to an unknown error."
            r1.<init>(r2, r3, r10, r10)
        L22b:
            r0.g(r1)
            ke.a$f r0 = r0.f64460g
            java.lang.String r1 = "Timing out connection while resuming."
            r0.a(r1)
            return r9
        L236:
            F.b r0 = r0.f64416y
            r0.getClass()
            F.b$a r1 = new F.b$a
            r1.<init>(r0)
        L240:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L258
            java.lang.Object r2 = r1.next()
            le.a r2 = (p245le.C5396a) r2
            java.lang.Object r2 = r4.remove(r2)
            le.y r2 = (p245le.C5419y) r2
            if (r2 == 0) goto L240
            r2.o()
            goto L240
        L258:
            r0.clear()
            return r9
        L25c:
            java.lang.Object r0 = r1.obj
            boolean r0 = r4.containsKey(r0)
            if (r0 == 0) goto L3fa
            java.lang.Object r0 = r1.obj
            java.lang.Object r0 = r4.get(r0)
            le.y r0 = (p245le.C5419y) r0
            le.e r1 = r0.f64470r
            Ge.f r1 = r1.f64403H
            p283ne.C5538m.c(r1)
            boolean r1 = r0.f64466n
            if (r1 == 0) goto L3fa
            r0.p()
            return r9
        L27b:
            java.lang.Object r1 = r1.obj
            ke.f r1 = (p227ke.f) r1
            r0.a(r1)
            return r9
        L283:
            android.content.Context r1 = r0.f64409e
            android.content.Context r2 = r1.getApplicationContext()
            boolean r2 = r2 instanceof android.app.Application
            if (r2 == 0) goto L3fa
            android.content.Context r1 = r1.getApplicationContext()
            android.app.Application r1 = (android.app.Application) r1
            p245le.ComponentCallbacks2C5397b.a(r1)
            le.b r1 = p245le.ComponentCallbacks2C5397b.f64388e
            le.v r2 = new le.v
            r2.<init>(r0)
            r1.getClass()
            monitor-enter(r1)
            java.util.ArrayList r3 = r1.f64391c     // Catch: java.lang.Throwable -> L2e8
            r3.add(r2)     // Catch: java.lang.Throwable -> L2e8
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2e8
            java.util.concurrent.atomic.AtomicBoolean r2 = r1.f64390b
            boolean r3 = r2.get()
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.f64389a
            if (r3 != 0) goto L2df
            java.lang.Boolean r3 = p384se.f.f75683b
            if (r3 != 0) goto L2bf
            boolean r3 = android.os.Process.isIsolated()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            p384se.f.f75683b = r3
        L2bf:
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L2dd
            android.app.ActivityManager$RunningAppProcessInfo r3 = new android.app.ActivityManager$RunningAppProcessInfo
            r3.<init>()
            android.app.ActivityManager.getMyMemoryState(r3)
            boolean r2 = r2.getAndSet(r9)
            if (r2 != 0) goto L2df
            int r2 = r3.importance
            r3 = 100
            if (r2 <= r3) goto L2df
            r1.set(r9)
            goto L2df
        L2dd:
            r1 = r9
            goto L2e3
        L2df:
            boolean r1 = r1.get()
        L2e3:
            if (r1 != 0) goto L3fa
            r0.f64405a = r5
            return r9
        L2e8:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2e8
            throw r0
        L2eb:
            int r2 = r1.arg1
            java.lang.Object r1 = r1.obj
            je.b r1 = (p206je.C5155b) r1
            java.util.Collection r3 = r4.values()
            java.util.Iterator r3 = r3.iterator()
        L2f9:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L30a
            java.lang.Object r4 = r3.next()
            le.y r4 = (p245le.C5419y) r4
            int r5 = r4.l
            if (r5 != r2) goto L2f9
            goto L30b
        L30a:
            r4 = r10
        L30b:
            if (r4 == 0) goto L355
            int r2 = r1.f61141b
            r3 = 13
            if (r2 != r3) goto L34b
            com.google.android.gms.common.api.Status r2 = new com.google.android.gms.common.api.Status
            je.e r0 = r0.f64410f
            r0.getClass()
            java.util.concurrent.atomic.AtomicBoolean r0 = p206je.i.f61157a
            int r0 = r1.f61141b
            java.lang.String r0 = p206je.C5155b.b0(r0)
            java.lang.String r3 = java.lang.String.valueOf(r0)
            int r3 = r3.length()
            java.lang.String r1 = r1.f61143d
            java.lang.String r5 = java.lang.String.valueOf(r1)
            int r3 = r3 + 69
            int r5 = r5.length()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            int r3 = r3 + r5
            r6.<init>(r3)
            java.lang.String r3 = "Error resolution was canceled by the user, original error message: "
            java.lang.String r5 = ": "
            java.lang.String r0 = I3.C1283d.e(r6, r3, r0, r5, r1)
            r2.<init>(r7, r0, r10, r10)
            r4.g(r2)
            return r9
        L34b:
            le.a r0 = r4.f64461h
            com.google.android.gms.common.api.Status r0 = c(r0, r1)
            r4.g(r0)
            return r9
        L355:
            java.lang.String r0 = java.lang.String.valueOf(r2)
            int r0 = r0.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 65
            r1.<init>(r0)
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>()
            return r9
        L36a:
            java.lang.Object r1 = r1.obj
            le.I r1 = (p245le.I) r1
            ke.f r2 = r1.f64358c
            le.a r3 = r2.f62872f
            java.lang.Object r3 = r4.get(r3)
            le.y r3 = (p245le.C5419y) r3
            if (r3 != 0) goto L37e
            le.y r3 = r0.a(r2)
        L37e:
            ke.a$f r2 = r3.f64460g
            boolean r2 = r2.g()
            le.Y r4 = r1.f64356a
            if (r2 == 0) goto L39b
            java.util.concurrent.atomic.AtomicInteger r0 = r0.f64413j
            int r0 = r0.get()
            int r1 = r1.f64357b
            if (r0 == r1) goto L39b
            com.google.android.gms.common.api.Status r0 = p245le.C5400e.f64399M
            r4.a(r0)
            r3.o()
            return r9
        L39b:
            r3.n(r4)
            return r9
        L39f:
            java.util.Collection r0 = r4.values()
            java.util.Iterator r0 = r0.iterator()
        L3a7:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3fa
            java.lang.Object r1 = r0.next()
            le.y r1 = (p245le.C5419y) r1
            le.e r2 = r1.f64470r
            Ge.f r2 = r2.f64403H
            p283ne.C5538m.c(r2)
            r1.f64468p = r10
            r1.p()
            goto L3a7
        L3c0:
            java.lang.Object r0 = r1.obj
            le.Z r0 = (p245le.Z) r0
            r0.getClass()
            throw r10
        L3c8:
            java.lang.Object r1 = r1.obj
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r9 == r1) goto L3d3
            goto L3d5
        L3d3:
            r5 = 10000(0x2710, double:4.9407E-320)
        L3d5:
            r0.f64405a = r5
            r1 = 12
            r3.removeMessages(r1)
            java.util.Set r2 = r4.keySet()
            java.util.Iterator r2 = r2.iterator()
        L3e4:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L3fa
            java.lang.Object r4 = r2.next()
            le.a r4 = (p245le.C5396a) r4
            android.os.Message r4 = r3.obtainMessage(r1, r4)
            long r5 = r0.f64405a
            r3.sendMessageDelayed(r4, r5)
            goto L3e4
        L3fa:
            return r9
    }
}
