package p245le;

/* JADX INFO: renamed from: le.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5419y implements ke.g.a, ke.g.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.LinkedList f64459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ke.a.f f64460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p245le.C5396a f64461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p245le.r f64462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.HashSet f64463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.HashMap f64464k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p245le.O f64465m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f64466n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final java.util.ArrayList f64467o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p206je.C5155b f64468p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f64469q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ p245le.C5400e f64470r;

    public C5419y(p245le.C5400e r10, p227ke.f r11) {
            r9 = this;
            r9.<init>()
            java.util.Objects.requireNonNull(r10)
            r9.f64470r = r10
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r9.f64459f = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r9.f64463j = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r9.f64464k = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r9.f64467o = r0
            r0 = 0
            r9.f64468p = r0
            r1 = 0
            r9.f64469q = r1
            Ge.f r1 = r10.f64403H
            android.os.Looper r4 = r1.getLooper()
            ne.d$a r1 = r11.a()
            ne.d r5 = new ne.d
            android.accounts.Account r2 = r1.f65975a
            F.b r3 = r1.f65976b
            java.lang.String r6 = r1.f65977c
            java.lang.String r1 = r1.f65978d
            r5.<init>(r2, r3, r6, r1)
            ke.a r1 = r11.f62870d
            ke.a$a r2 = r1.f62855a
            p283ne.C5538m.h(r2)
            ke.a$d r6 = r11.f62871e
            android.content.Context r3 = r11.f62867a
            r8 = r9
            r7 = r9
            ke.a$f r9 = r2.b(r3, r4, r5, r6, r7, r8)
            Ee.g r1 = r11.f62869c
            if (r1 == 0) goto L61
            boolean r2 = r9 instanceof p283ne.AbstractC5527b
            if (r2 != 0) goto L5b
            goto L61
        L5b:
            r2 = r9
            ne.b r2 = (p283ne.AbstractC5527b) r2
            r2.f65944W = r1
            goto L88
        L61:
            if (r1 == 0) goto L6f
            boolean r1 = r9 instanceof p245le.ServiceConnectionC5405j
            if (r1 != 0) goto L68
            goto L6f
        L68:
            r1 = r9
            le.j r1 = (p245le.ServiceConnectionC5405j) r1
            r1.getClass()
            goto L88
        L6f:
            java.lang.String r1 = r11.f62868b
            if (r1 == 0) goto L7c
            boolean r2 = r9 instanceof p283ne.AbstractC5527b
            if (r2 == 0) goto L7c
            r2 = r9
            ne.b r2 = (p283ne.AbstractC5527b) r2
            r2.f65943V = r1
        L7c:
            if (r1 == 0) goto L88
            boolean r1 = r9 instanceof p245le.ServiceConnectionC5405j
            if (r1 == 0) goto L88
            r1 = r9
            le.j r1 = (p245le.ServiceConnectionC5405j) r1
            r1.getClass()
        L88:
            r7.f64460g = r9
            le.a r1 = r11.f62872f
            r7.f64461h = r1
            le.r r1 = new le.r
            r1.<init>()
            r7.f64462i = r1
            int r1 = r11.f62874h
            r7.l = r1
            boolean r9 = r9.g()
            if (r9 == 0) goto Lbc
            android.content.Context r9 = r10.f64409e
            Ge.f r10 = r10.f64403H
            le.O r0 = new le.O
            ne.d$a r11 = r11.a()
            ne.d r1 = new ne.d
            android.accounts.Account r2 = r11.f65975a
            F.b r3 = r11.f65976b
            java.lang.String r4 = r11.f65977c
            java.lang.String r11 = r11.f65978d
            r1.<init>(r2, r3, r4, r11)
            r0.<init>(r9, r10, r1)
            r7.f64465m = r0
            return
        Lbc:
            r7.f64465m = r0
            return
    }

    @Override // p245le.InterfaceC5399d
    public final void A(int r4) {
            r3 = this;
            le.e r0 = r3.f64470r
            Ge.f r1 = r0.f64403H
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r1 = r1.getLooper()
            if (r2 != r1) goto L12
            r3.b(r4)
            return
        L12:
            le.w r1 = new le.w
            r1.<init>(r3, r4)
            Ge.f r3 = r0.f64403H
            r3.post(r1)
            return
    }

    public final void a() {
            r5 = this;
            ke.a$f r0 = r5.f64460g
            le.e r1 = r5.f64470r
            Ge.f r2 = r1.f64403H
            p283ne.C5538m.c(r2)
            r2 = 0
            r5.f64468p = r2
            je.b r2 = p206je.C5155b.f61139f
            r5.j(r2)
            boolean r2 = r5.f64466n
            if (r2 == 0) goto L28
            Ge.f r2 = r1.f64403H
            r3 = 11
            le.a r4 = r5.f64461h
            r2.removeMessages(r3, r4)
            Ge.f r1 = r1.f64403H
            r2 = 9
            r1.removeMessages(r2, r4)
            r1 = 0
            r5.f64466n = r1
        L28:
            java.util.HashMap r1 = r5.f64464k
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L32:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L66
            java.lang.Object r2 = r1.next()
            le.J r2 = (p245le.J) r2
            le.K r2 = r2.f64359a
            je.d[] r3 = r2.f64434b
            je.d r3 = r5.k(r3)
            if (r3 == 0) goto L4c
            r1.remove()
            goto L32
        L4c:
            Ve.l r3 = new Ve.l     // Catch: java.lang.Throwable -> L59 android.os.DeadObjectException -> L5d
            r3.<init>()     // Catch: java.lang.Throwable -> L59 android.os.DeadObjectException -> L5d
            le.m$a r2 = r2.f64361d     // Catch: java.lang.Throwable -> L59 android.os.DeadObjectException -> L5d
            le.n r2 = r2.f64438a     // Catch: java.lang.Throwable -> L59 android.os.DeadObjectException -> L5d
            r2.accept(r0, r3)     // Catch: java.lang.Throwable -> L59 android.os.DeadObjectException -> L5d
            goto L32
        L59:
            r1.remove()
            goto L32
        L5d:
            r1 = 3
            r5.A(r1)
            java.lang.String r1 = "DeadObjectException thrown while calling register listener method."
            r0.a(r1)
        L66:
            r5.d()
            r5.h()
            return
    }

    public final void b(int r7) {
            r6 = this;
            le.e r0 = r6.f64470r
            Ge.f r0 = r0.f64403H
            p283ne.C5538m.c(r0)
            r0 = 0
            r6.f64468p = r0
            r1 = 1
            r6.f64466n = r1
            ke.a$f r2 = r6.f64460g
            java.lang.String r2 = r2.o()
            le.r r3 = r6.f64462i
            r3.getClass()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "The connection to Google Play services was lost"
            r4.<init>(r5)
            if (r7 != r1) goto L27
            java.lang.String r7 = " due to service disconnection."
            r4.append(r7)
            goto L2f
        L27:
            r5 = 3
            if (r7 != r5) goto L2f
            java.lang.String r7 = " due to dead object exception."
            r4.append(r7)
        L2f:
            if (r2 == 0) goto L39
            java.lang.String r7 = " Last reason for disconnect: "
            r4.append(r7)
            r4.append(r2)
        L39:
            java.lang.String r7 = r4.toString()
            com.google.android.gms.common.api.Status r2 = new com.google.android.gms.common.api.Status
            r4 = 20
            r2.<init>(r4, r7, r0, r0)
            r3.a(r1, r2)
            le.e r7 = r6.f64470r
            Ge.f r0 = r7.f64403H
            le.a r1 = r6.f64461h
            r2 = 9
            android.os.Message r2 = android.os.Message.obtain(r0, r2, r1)
            r3 = 5000(0x1388, double:2.4703E-320)
            r0.sendMessageDelayed(r2, r3)
            Ge.f r0 = r7.f64403H
            r2 = 11
            android.os.Message r1 = android.os.Message.obtain(r0, r2, r1)
            r2 = 120000(0x1d4c0, double:5.9288E-319)
            r0.sendMessageDelayed(r1, r2)
            ne.A r7 = r7.f64411g
            android.util.SparseIntArray r7 = r7.f65897a
            monitor-enter(r7)
            r7.clear()     // Catch: java.lang.Throwable -> L8a
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L8a
            java.util.HashMap r6 = r6.f64464k
            java.util.Collection r6 = r6.values()
            java.util.Iterator r6 = r6.iterator()
        L79:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L89
            java.lang.Object r7 = r6.next()
            le.J r7 = (p245le.J) r7
            r7.getClass()
            goto L79
        L89:
            return
        L8a:
            r6 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L8a
            throw r6
    }

    public final boolean c(p206je.C5155b r5) {
            r4 = this;
            java.lang.Object r0 = p245le.C5400e.f64401T
            monitor-enter(r0)
            le.e r1 = r4.f64470r     // Catch: java.lang.Throwable -> L3c
            le.s r2 = r1.l     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L3e
            F.b r2 = r1.f64415x     // Catch: java.lang.Throwable -> L3c
            le.a r3 = r4.f64461h     // Catch: java.lang.Throwable -> L3c
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L3e
            le.s r1 = r1.l     // Catch: java.lang.Throwable -> L3c
            int r4 = r4.l     // Catch: java.lang.Throwable -> L3c
            r1.getClass()     // Catch: java.lang.Throwable -> L3c
            le.a0 r2 = new le.a0     // Catch: java.lang.Throwable -> L3c
            r2.<init>(r5, r4)     // Catch: java.lang.Throwable -> L3c
            java.util.concurrent.atomic.AtomicReference r4 = r1.f64396c     // Catch: java.lang.Throwable -> L3c
        L21:
            r5 = 0
            boolean r5 = r4.compareAndSet(r5, r2)     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L33
            Ge.f r4 = r1.f64397d     // Catch: java.lang.Throwable -> L3c
            le.b0 r5 = new le.b0     // Catch: java.lang.Throwable -> L3c
            r5.<init>(r1, r2)     // Catch: java.lang.Throwable -> L3c
            r4.post(r5)     // Catch: java.lang.Throwable -> L3c
            goto L39
        L33:
            java.lang.Object r5 = r4.get()     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L21
        L39:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            r4 = 1
            return r4
        L3c:
            r4 = move-exception
            goto L41
        L3e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            r4 = 0
            return r4
        L41:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            throw r4
    }

    public final void d() {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.LinkedList r1 = r6.f64459f
            r0.<init>(r1)
            int r2 = r0.size()
            r3 = 0
        Lc:
            if (r3 >= r2) goto L29
            java.lang.Object r4 = r0.get(r3)
            le.Y r4 = (p245le.Y) r4
            ke.a$f r5 = r6.f64460g
            boolean r5 = r5.k()
            if (r5 != 0) goto L1d
            goto L29
        L1d:
            boolean r5 = r6.e(r4)
            if (r5 == 0) goto L26
            r1.remove(r4)
        L26:
            int r3 = r3 + 1
            goto Lc
        L29:
            return
    }

    public final boolean e(p245le.Y r9) {
            r8 = this;
            boolean r0 = r9 instanceof p245le.H
            java.lang.String r1 = "DeadObjectException thrown while running ApiCallRunner."
            r2 = 1
            if (r0 != 0) goto L1d
            ke.a$f r0 = r8.f64460g
            boolean r3 = r0.g()
            le.r r4 = r8.f64462i
            r9.c(r4, r3)
            r9.d(r8)     // Catch: android.os.DeadObjectException -> L16
            return r2
        L16:
            r8.A(r2)
            r0.a(r1)
            goto L3f
        L1d:
            r0 = r9
            le.H r0 = (p245le.H) r0
            je.d[] r3 = r0.f(r8)
            je.d r3 = r8.k(r3)
            if (r3 != 0) goto L40
            ke.a$f r0 = r8.f64460g
            boolean r3 = r0.g()
            le.r r4 = r8.f64462i
            r9.c(r4, r3)
            r9.d(r8)     // Catch: android.os.DeadObjectException -> L39
            return r2
        L39:
            r8.A(r2)
            r0.a(r1)
        L3f:
            return r2
        L40:
            ke.a$f r9 = r8.f64460g
            java.lang.Class r9 = r9.getClass()
            java.lang.String r9 = r9.getName()
            java.lang.String r1 = r3.f61148a
            long r4 = r3.a0()
            int r9 = r9.length()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            int r9 = r9 + 53
            int r1 = r1.length()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r9 = r9 + r1
            r1 = 2
            int r9 = r9 + r1
            int r4 = r4.length()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            int r9 = r9 + r4
            int r9 = r9 + r1
            r5.<init>(r9)
            le.e r9 = r8.f64470r
            boolean r4 = r9.f64404L
            if (r4 == 0) goto L117
            boolean r4 = r0.g(r8)
            if (r4 == 0) goto L117
            le.a r0 = r8.f64461h
            le.z r2 = new le.z
            r2.<init>(r0, r3)
            java.util.ArrayList r0 = r8.f64467o
            int r4 = r0.indexOf(r2)
            r5 = 5000(0x1388, double:2.4703E-320)
            r7 = 15
            if (r4 < 0) goto La6
            java.lang.Object r8 = r0.get(r4)
            le.z r8 = (p245le.C5420z) r8
            Ge.f r0 = r9.f64403H
            r0.removeMessages(r7, r8)
            Ge.f r0 = r9.f64403H
            android.os.Message r8 = android.os.Message.obtain(r0, r7, r8)
            Ge.f r9 = r9.f64403H
            r9.sendMessageDelayed(r8, r5)
            goto L115
        La6:
            r0.add(r2)
            Ge.f r0 = r9.f64403H
            android.os.Message r0 = android.os.Message.obtain(r0, r7, r2)
            Ge.f r4 = r9.f64403H
            r4.sendMessageDelayed(r0, r5)
            Ge.f r0 = r9.f64403H
            r4 = 16
            android.os.Message r0 = android.os.Message.obtain(r0, r4, r2)
            Ge.f r2 = r9.f64403H
            r4 = 120000(0x1d4c0, double:5.9288E-319)
            r2.sendMessageDelayed(r0, r4)
            je.b r0 = new je.b
            r2 = 0
            r0.<init>(r1, r2, r2)
            boolean r1 = r8.c(r0)
            if (r1 != 0) goto Lf7
            int r8 = r8.l
            boolean r8 = r9.g(r0, r8)
            if (r8 == 0) goto L115
            java.lang.String r8 = r3.f61148a
            long r0 = r3.a0()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            int r8 = r8.length()
            java.lang.String r9 = java.lang.String.valueOf(r0)
            int r8 = r8 + 55
            int r9 = r9.length()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r8 = r8 + r9
            r0.<init>(r8)
            goto L115
        Lf7:
            java.lang.String r8 = r3.f61148a
            long r0 = r3.a0()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            int r8 = r8.length()
            java.lang.String r9 = java.lang.String.valueOf(r0)
            int r8 = r8 + 61
            int r9 = r9.length()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r8 = r8 + r9
            r0.<init>(r8)
        L115:
            r8 = 0
            return r8
        L117:
            ke.m r8 = new ke.m
            r8.<init>(r3)
            r0.b(r8)
            return r2
    }

    public final void f(com.google.android.gms.common.api.Status r4, java.lang.RuntimeException r5, boolean r6) {
            r3 = this;
            le.e r0 = r3.f64470r
            Ge.f r0 = r0.f64403H
            p283ne.C5538m.c(r0)
            r0 = 1
            r1 = 0
            if (r4 == 0) goto Ld
            r2 = r1
            goto Le
        Ld:
            r2 = r0
        Le:
            if (r5 == 0) goto L11
            r0 = r1
        L11:
            if (r2 == r0) goto L3a
            java.util.LinkedList r3 = r3.f64459f
            java.util.Iterator r3 = r3.iterator()
        L19:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L39
            java.lang.Object r0 = r3.next()
            le.Y r0 = (p245le.Y) r0
            if (r6 == 0) goto L2c
            int r1 = r0.f64381a
            r2 = 2
            if (r1 != r2) goto L19
        L2c:
            if (r4 == 0) goto L32
            r0.a(r4)
            goto L35
        L32:
            r0.b(r5)
        L35:
            r3.remove()
            goto L19
        L39:
            return
        L3a:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Status XOR exception should be null"
            r3.<init>(r4)
            throw r3
    }

    public final void g(com.google.android.gms.common.api.Status r3) {
            r2 = this;
            le.e r0 = r2.f64470r
            Ge.f r0 = r0.f64403H
            p283ne.C5538m.c(r0)
            r0 = 0
            r1 = 0
            r2.f(r3, r0, r1)
            return
    }

    public final void h() {
            r4 = this;
            le.e r0 = r4.f64470r
            Ge.f r1 = r0.f64403H
            r2 = 12
            le.a r4 = r4.f64461h
            r1.removeMessages(r2, r4)
            Ge.f r1 = r0.f64403H
            android.os.Message r4 = r1.obtainMessage(r2, r4)
            long r2 = r0.f64405a
            r1.sendMessageDelayed(r4, r2)
            return
    }

    public final boolean i(boolean r4) {
            r3 = this;
            le.e r0 = r3.f64470r
            Ge.f r0 = r0.f64403H
            p283ne.C5538m.c(r0)
            ke.a$f r0 = r3.f64460g
            boolean r1 = r0.k()
            if (r1 == 0) goto L36
            java.util.HashMap r1 = r3.f64464k
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L36
            le.r r1 = r3.f64462i
            java.util.Map r2 = r1.f64451a
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L31
            java.util.Map r1 = r1.f64452b
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L2a
            goto L31
        L2a:
            java.lang.String r3 = "Timing out service connection."
            r0.a(r3)
            r3 = 1
            return r3
        L31:
            if (r4 == 0) goto L36
            r3.h()
        L36:
            r3 = 0
            return r3
    }

    public final void j(p206je.C5155b r4) {
            r3 = this;
            java.util.HashSet r0 = r3.f64463j
            java.util.Iterator r1 = r0.iterator()
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L24
            java.lang.Object r0 = r1.next()
            le.Z r0 = (p245le.Z) r0
            je.b r1 = p206je.C5155b.f61139f
            boolean r4 = p283ne.C5537l.a(r4, r1)
            if (r4 == 0) goto L1f
            ke.a$f r3 = r3.f64460g
            r3.c()
        L1f:
            r0.getClass()
            r3 = 0
            throw r3
        L24:
            r0.clear()
            return
    }

    @Override // p245le.InterfaceC5399d
    public final void j1() {
            r3 = this;
            le.e r0 = r3.f64470r
            Ge.f r1 = r0.f64403H
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r1 = r1.getLooper()
            if (r2 != r1) goto L12
            r3.a()
            return
        L12:
            ie.p r1 = new ie.p
            r1.<init>(r3)
            Ge.f r3 = r0.f64403H
            r3.post(r1)
            return
    }

    public final p206je.C5157d k(p206je.C5157d[] r8) {
            r7 = this;
            if (r8 == 0) goto L4d
            int r0 = r8.length
            if (r0 != 0) goto L6
            goto L4d
        L6:
            ke.a$f r7 = r7.f64460g
            je.d[] r7 = r7.n()
            r0 = 0
            if (r7 != 0) goto L11
            je.d[] r7 = new p206je.C5157d[r0]
        L11:
            F.a r1 = new F.a
            int r2 = r7.length
            r1.<init>(r2)
            r2 = r0
        L18:
            int r3 = r7.length
            if (r2 >= r3) goto L2d
            r3 = r7[r2]
            java.lang.String r4 = r3.f61148a
            long r5 = r3.a0()
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            r1.put(r4, r3)
            int r2 = r2 + 1
            goto L18
        L2d:
            int r7 = r8.length
        L2e:
            if (r0 >= r7) goto L4d
            r2 = r8[r0]
            java.lang.String r3 = r2.f61148a
            java.lang.Object r3 = r1.get(r3)
            java.lang.Long r3 = (java.lang.Long) r3
            if (r3 == 0) goto L4c
            long r3 = r3.longValue()
            long r5 = r2.a0()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L49
            goto L4c
        L49:
            int r0 = r0 + 1
            goto L2e
        L4c:
            return r2
        L4d:
            r7 = 0
            return r7
    }

    public final void l(p206je.C5155b r7) {
            r6 = this;
            le.e r0 = r6.f64470r
            Ge.f r0 = r0.f64403H
            p283ne.C5538m.c(r0)
            ke.a$f r0 = r6.f64460g
            java.lang.Class r1 = r0.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = java.lang.String.valueOf(r7)
            int r3 = r1.length()
            int r4 = r2.length()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            int r3 = r3 + 25
            int r3 = r3 + r4
            r5.<init>(r3)
            java.lang.String r3 = "onSignInFailed for "
            java.lang.String r4 = " with "
            java.lang.String r1 = I3.C1283d.e(r5, r3, r1, r4, r2)
            r0.a(r1)
            r0 = 0
            r6.m(r7, r0)
            return
    }

    public final void m(p206je.C5155b r8, java.lang.RuntimeException r9) {
            r7 = this;
            le.e r0 = r7.f64470r
            Ge.f r1 = r0.f64403H
            p283ne.C5538m.c(r1)
            le.O r1 = r7.f64465m
            if (r1 == 0) goto L12
            Se.f r1 = r1.f64372k
            if (r1 == 0) goto L12
            r1.j()
        L12:
            le.e r1 = r7.f64470r
            Ge.f r1 = r1.f64403H
            p283ne.C5538m.c(r1)
            r1 = 0
            r7.f64468p = r1
            ne.A r2 = r0.f64411g
            android.util.SparseIntArray r2 = r2.f65897a
            monitor-enter(r2)
            r2.clear()     // Catch: java.lang.Throwable -> Lc3
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc3
            r7.j(r8)
            ke.a$f r2 = r7.f64460g
            boolean r2 = r2 instanceof p324pe.d
            r3 = 1
            if (r2 == 0) goto L45
            int r2 = r8.f61141b
            r4 = 24
            if (r2 == r4) goto L45
            r0.f64406b = r3
            Ge.f r2 = r0.f64403H
            r4 = 19
            android.os.Message r4 = r2.obtainMessage(r4)
            r5 = 300000(0x493e0, double:1.482197E-318)
            r2.sendMessageDelayed(r4, r5)
        L45:
            int r2 = r8.f61141b
            r4 = 4
            if (r2 != r4) goto L50
            com.google.android.gms.common.api.Status r8 = p245le.C5400e.f64400Q
            r7.g(r8)
            return
        L50:
            r4 = 25
            if (r2 != r4) goto L5e
            le.a r9 = r7.f64461h
            com.google.android.gms.common.api.Status r8 = p245le.C5400e.c(r9, r8)
            r7.g(r8)
            return
        L5e:
            java.util.LinkedList r2 = r7.f64459f
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L69
            r7.f64468p = r8
            return
        L69:
            if (r9 == 0) goto L75
            Ge.f r8 = r0.f64403H
            p283ne.C5538m.c(r8)
            r8 = 0
            r7.f(r1, r9, r8)
            return
        L75:
            boolean r9 = r0.f64404L
            if (r9 == 0) goto Lb9
            le.a r9 = r7.f64461h
            com.google.android.gms.common.api.Status r4 = p245le.C5400e.c(r9, r8)
            r7.f(r4, r1, r3)
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L89
            goto Lb8
        L89:
            boolean r1 = r7.c(r8)
            if (r1 != 0) goto Lb8
            int r1 = r7.l
            boolean r1 = r0.g(r8, r1)
            if (r1 != 0) goto Lb8
            int r1 = r8.f61141b
            r2 = 18
            if (r1 != r2) goto L9f
            r7.f64466n = r3
        L9f:
            boolean r1 = r7.f64466n
            if (r1 == 0) goto Lb1
            Ge.f r7 = r0.f64403H
            r8 = 9
            android.os.Message r8 = android.os.Message.obtain(r7, r8, r9)
            r0 = 5000(0x1388, double:2.4703E-320)
            r7.sendMessageDelayed(r8, r0)
            return
        Lb1:
            com.google.android.gms.common.api.Status r8 = p245le.C5400e.c(r9, r8)
            r7.g(r8)
        Lb8:
            return
        Lb9:
            le.a r9 = r7.f64461h
            com.google.android.gms.common.api.Status r8 = p245le.C5400e.c(r9, r8)
            r7.g(r8)
            return
        Lc3:
            r7 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc3
            throw r7
    }

    public final void n(p245le.Y r3) {
            r2 = this;
            le.e r0 = r2.f64470r
            Ge.f r0 = r0.f64403H
            p283ne.C5538m.c(r0)
            ke.a$f r0 = r2.f64460g
            boolean r0 = r0.k()
            java.util.LinkedList r1 = r2.f64459f
            if (r0 == 0) goto L1f
            boolean r0 = r2.e(r3)
            if (r0 == 0) goto L1b
            r2.h()
            return
        L1b:
            r1.add(r3)
            return
        L1f:
            r1.add(r3)
            je.b r3 = r2.f64468p
            if (r3 == 0) goto L33
            int r0 = r3.f61141b
            if (r0 == 0) goto L33
            android.app.PendingIntent r0 = r3.f61142c
            if (r0 == 0) goto L33
            r0 = 0
            r2.m(r3, r0)
            return
        L33:
            r2.p()
            return
    }

    public final void o() {
            r6 = this;
            le.e r0 = r6.f64470r
            Ge.f r0 = r0.f64403H
            p283ne.C5538m.c(r0)
            com.google.android.gms.common.api.Status r0 = p245le.C5400e.f64399M
            r6.g(r0)
            le.r r1 = r6.f64462i
            r1.getClass()
            r2 = 0
            r1.a(r2, r0)
            java.util.HashMap r0 = r6.f64464k
            java.util.Set r0 = r0.keySet()
            le.h$a[] r1 = new p245le.C5403h.a[r2]
            java.lang.Object[] r0 = r0.toArray(r1)
            le.h$a[] r0 = (p245le.C5403h.a[]) r0
            int r1 = r0.length
        L24:
            if (r2 >= r1) goto L38
            r3 = r0[r2]
            le.X r4 = new le.X
            Ve.l r5 = new Ve.l
            r5.<init>()
            r4.<init>(r3, r5)
            r6.n(r4)
            int r2 = r2 + 1
            goto L24
        L38:
            je.b r0 = new je.b
            r1 = 0
            r2 = 4
            r0.<init>(r2, r1, r1)
            r6.j(r0)
            ke.a$f r0 = r6.f64460g
            boolean r1 = r0.k()
            if (r1 == 0) goto L57
            G5.m r1 = new G5.m
            r1.<init>()
            java.util.Objects.requireNonNull(r6)
            r1.f5051a = r6
            r0.d(r1)
        L57:
            return
    }

    public final void p() {
            r12 = this;
            le.e r0 = r12.f64470r
            Ge.f r1 = r0.f64403H
            p283ne.C5538m.c(r1)
            ke.a$f r1 = r12.f64460g
            boolean r2 = r1.k()
            if (r2 != 0) goto Lb6
            boolean r2 = r1.b()
            if (r2 == 0) goto L17
            goto Lb6
        L17:
            r2 = 10
            r3 = 0
            ne.A r4 = r0.f64411g     // Catch: java.lang.IllegalStateException -> L49
            android.content.Context r5 = r0.f64409e     // Catch: java.lang.IllegalStateException -> L49
            int r4 = r4.a(r5, r1)     // Catch: java.lang.IllegalStateException -> L49
            if (r4 == 0) goto L4b
            je.b r0 = new je.b     // Catch: java.lang.IllegalStateException -> L49
            r0.<init>(r4, r3, r3)     // Catch: java.lang.IllegalStateException -> L49
            java.lang.Class r1 = r1.getClass()     // Catch: java.lang.IllegalStateException -> L49
            java.lang.String r1 = r1.getName()     // Catch: java.lang.IllegalStateException -> L49
            java.lang.String r4 = r0.toString()     // Catch: java.lang.IllegalStateException -> L49
            int r1 = r1.length()     // Catch: java.lang.IllegalStateException -> L49
            int r1 = r1 + 35
            int r4 = r4.length()     // Catch: java.lang.IllegalStateException -> L49
            int r1 = r1 + r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.IllegalStateException -> L49
            r4.<init>(r1)     // Catch: java.lang.IllegalStateException -> L49
            r12.m(r0, r3)     // Catch: java.lang.IllegalStateException -> L49
            return
        L49:
            r0 = move-exception
            goto Lae
        L4b:
            le.B r4 = new le.B
            le.a r5 = r12.f64461h
            r4.<init>(r0, r1, r5)
            boolean r0 = r1.g()
            if (r0 == 0) goto La0
            le.O r10 = r12.f64465m
            p283ne.C5538m.h(r10)
            Se.f r0 = r10.f64372k
            if (r0 == 0) goto L64
            r0.j()
        L64:
            int r0 = java.lang.System.identityHashCode(r10)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            ne.d r8 = r10.f64371j
            r8.f65974h = r0
            Ge.f r0 = r10.f64368g
            android.os.Looper r7 = r0.getLooper()
            android.content.Context r6 = r10.f64367f
            Se.a r9 = r8.f65973g
            Se.b r5 = r10.f64369h
            r11 = r10
            ke.a$f r5 = r5.b(r6, r7, r8, r9, r10, r11)
            Se.f r5 = (Se.f) r5
            r10.f64372k = r5
            r10.l = r4
            java.util.Set r5 = r10.f64370i
            if (r5 == 0) goto L98
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L92
            goto L98
        L92:
            Se.f r0 = r10.f64372k
            r0.f()
            goto La0
        L98:
            androidx.biometric.e r5 = new androidx.biometric.e
            r5.<init>(r10)
            r0.post(r5)
        La0:
            r1.l(r4)     // Catch: java.lang.SecurityException -> La4
            return
        La4:
            r0 = move-exception
            je.b r1 = new je.b
            r1.<init>(r2, r3, r3)
            r12.m(r1, r0)
            return
        Lae:
            je.b r1 = new je.b
            r1.<init>(r2, r3, r3)
            r12.m(r1, r0)
        Lb6:
            return
    }

    @Override // p245le.InterfaceC5406k
    public final void s(p206je.C5155b r2) {
            r1 = this;
            r0 = 0
            r1.m(r2, r0)
            return
    }
}
