package androidx.media3.exoplayer.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements androidx.media3.exoplayer.drm.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.UUID f31881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F9.g f31882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.x f31883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, java.lang.String> f31884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f31885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f31886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f31887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.b.e f31888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final V3.i f31889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.b.f f31890k;
    public final long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final java.util.ArrayList f31891m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final java.util.Set<androidx.media3.exoplayer.drm.b.d> f31892n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final java.util.Set<androidx.media3.exoplayer.drm.a> f31893o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f31894p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public androidx.media3.exoplayer.drm.p f31895q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.media3.exoplayer.drm.a f31896r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public androidx.media3.exoplayer.drm.a f31897s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public android.os.Looper f31898t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public android.os.Handler f31899u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte[] f31900v;
    public J3.R0 w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile androidx.media3.exoplayer.drm.b.HandlerC0375b f31901x;

    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.media3.exoplayer.drm.b f31902a;

        public a(androidx.media3.exoplayer.drm.b r1) {
                r0 = this;
                r0.<init>()
                r0.f31902a = r1
                return
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"HandlerLeak"})
    public class HandlerC0375b extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.media3.exoplayer.drm.b f31903a;

        public HandlerC0375b(androidx.media3.exoplayer.drm.b r1, android.os.Looper r2) {
                r0 = this;
                r0.f31903a = r1
                r0.<init>(r2)
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r5) {
                r4 = this;
                java.lang.Object r0 = r5.obj
                byte[] r0 = (byte[]) r0
                if (r0 != 0) goto L7
                goto L70
            L7:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "handleMessage() sessionId: "
                r1.<init>(r2)
                r2 = 2
                java.lang.String r3 = android.util.Base64.encodeToString(r0, r2)
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                C3.C1005x.b(r1)
                androidx.media3.exoplayer.drm.b r4 = r4.f31903a
                java.util.ArrayList r4 = r4.f31891m
                java.util.Iterator r4 = r4.iterator()
            L25:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L70
                java.lang.Object r1 = r4.next()
                androidx.media3.exoplayer.drm.a r1 = (androidx.media3.exoplayer.drm.a) r1
                r1.l()
                byte[] r3 = r1.w
                boolean r3 = java.util.Arrays.equals(r3, r0)
                if (r3 == 0) goto L25
                int r4 = r5.what
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r0 = "onMediaDrmEvent() what: "
                r5.<init>(r0)
                r5.append(r4)
                java.lang.String r5 = r5.toString()
                C3.C1005x.b(r5)
                if (r4 == r2) goto L52
                goto L70
            L52:
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r5 = "onKeysRequired() mode: 0 state: "
                r4.<init>(r5)
                int r5 = r1.f31864q
                r4.append(r5)
                java.lang.String r4 = r4.toString()
                C3.C1005x.b(r4)
                int r4 = r1.f31864q
                r5 = 4
                if (r4 != r5) goto L70
                int r4 = C3.d0.f1720a
                r4 = 0
                r1.f(r4)
            L70:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends java.lang.Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements androidx.media3.exoplayer.drm.k.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.exoplayer.drm.j.a f31904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.media3.exoplayer.drm.f f31905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f31906c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.media3.exoplayer.drm.b f31907d;

        public d(androidx.media3.exoplayer.drm.b r1, androidx.media3.exoplayer.drm.j.a r2) {
                r0 = this;
                r0.<init>()
                r0.f31907d = r1
                r0.f31904a = r2
                return
        }

        @Override // androidx.media3.exoplayer.drm.k.b
        public final void release() {
                r3 = this;
                java.lang.String r0 = "release()"
                C3.C1005x.b(r0)
                androidx.media3.exoplayer.drm.b r0 = r3.f31907d
                android.os.Handler r0 = r0.f31899u
                r0.getClass()
                R3.D r1 = new R3.D
                r2 = 1
                r1.<init>(r3, r2)
                C3.d0.S(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements androidx.media3.exoplayer.drm.a.InterfaceC0374a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.HashSet f31908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.media3.exoplayer.drm.a f31909b;

        public e() {
                r1 = this;
                r1.<init>()
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                r1.f31908a = r0
                return
        }

        public final void a(java.lang.Exception r4, boolean r5) {
                r3 = this;
                r0 = 0
                r3.f31909b = r0
                java.util.HashSet r3 = r3.f31908a
                Uf.E r0 = Uf.E.y(r3)
                r3.clear()
                r3 = 0
                Uf.E$b r3 = r0.B(r3)
            L11:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L46
                java.lang.Object r0 = r3.next()
                androidx.media3.exoplayer.drm.a r0 = (androidx.media3.exoplayer.drm.a) r0
                r0.getClass()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "onProvisionError() error: "
                r1.<init>(r2)
                java.lang.String r2 = r4.getMessage()
                r1.append(r2)
                java.lang.String r2 = " thrownByExoMediaDrm: "
                r1.append(r2)
                r1.append(r5)
                java.lang.String r1 = r1.toString()
                C3.C1005x.b(r1)
                if (r5 == 0) goto L41
                r1 = 1
                goto L42
            L41:
                r1 = 3
            L42:
                r0.h(r1, r4)
                goto L11
            L46:
                return
        }

        public final void b(androidx.media3.exoplayer.drm.a r2) {
                r1 = this;
                java.util.HashSet r0 = r1.f31908a
                r0.add(r2)
                androidx.media3.exoplayer.drm.a r0 = r1.f31909b
                if (r0 == 0) goto La
                return
            La:
                r1.f31909b = r2
                r2.getClass()
                java.lang.String r1 = "provision()"
                C3.C1005x.b(r1)
                androidx.media3.exoplayer.drm.p r1 = r2.f31851c
                androidx.media3.exoplayer.drm.p$b r1 = r1.getProvisionRequest()
                r2.f31848A = r1
                androidx.media3.exoplayer.drm.a$c r2 = r2.f31867t
                int r0 = C3.d0.f1720a
                r1.getClass()
                r0 = 1
                r2.a(r0, r1, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements androidx.media3.exoplayer.drm.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.media3.exoplayer.drm.b f31910a;

        public f(androidx.media3.exoplayer.drm.b r1) {
                r0 = this;
                r0.<init>()
                r0.f31910a = r1
                return
        }
    }

    public b(java.util.UUID r4, androidx.media3.exoplayer.drm.x r5, java.util.HashMap r6, boolean r7, int[] r8, boolean r9, V3.i r10) {
            r3 = this;
            F9.g r0 = androidx.media3.exoplayer.drm.t.f31961d
            r3.<init>()
            r4.getClass()
            java.util.UUID r1 = p509z3.C7048k.f86766c
            boolean r1 = r1.equals(r4)
            r1 = r1 ^ 1
            java.lang.String r2 = "Use C.CLEARKEY_UUID instead"
            F3.m.m(r2, r1)
            r3.f31881b = r4
            r3.f31882c = r0
            r3.f31883d = r5
            r3.f31884e = r6
            r3.f31885f = r7
            r3.f31886g = r8
            r3.f31887h = r9
            r3.f31889j = r10
            androidx.media3.exoplayer.drm.b$e r4 = new androidx.media3.exoplayer.drm.b$e
            r4.<init>()
            r3.f31888i = r4
            androidx.media3.exoplayer.drm.b$f r4 = new androidx.media3.exoplayer.drm.b$f
            r4.<init>(r3)
            r3.f31890k = r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r3.f31891m = r4
            java.util.IdentityHashMap r4 = new java.util.IdentityHashMap
            r4.<init>()
            java.util.Set r4 = java.util.Collections.newSetFromMap(r4)
            r3.f31892n = r4
            java.util.IdentityHashMap r4 = new java.util.IdentityHashMap
            r4.<init>()
            java.util.Set r4 = java.util.Collections.newSetFromMap(r4)
            r3.f31893o = r4
            r4 = 300000(0x493e0, double:1.482197E-318)
            r3.l = r4
            return
    }

    public static boolean f(androidx.media3.exoplayer.drm.a r2) {
            r2.l()
            int r0 = r2.f31864q
            r1 = 1
            if (r0 == r1) goto L9
            goto L1f
        L9:
            androidx.media3.exoplayer.drm.f$a r2 = r2.getError()
            r2.getClass()
            java.lang.Throwable r2 = r2.getCause()
            boolean r0 = r2 instanceof android.media.ResourceBusyException
            if (r0 != 0) goto L21
            boolean r2 = androidx.media3.exoplayer.drm.m.b(r2)
            if (r2 == 0) goto L1f
            goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            return r1
    }

    public static java.util.ArrayList j(p509z3.C7053p r5, java.util.UUID r6, boolean r7) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.f86823d
            r0.<init>(r1)
            r1 = 0
        L8:
            int r2 = r5.f86823d
            if (r1 >= r2) goto L3f
            z3.p$b[] r2 = r5.f86820a
            r2 = r2[r1]
            boolean r3 = r2.a(r6)
            if (r3 != 0) goto L26
            java.util.UUID r3 = p509z3.C7048k.f86767d
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L2f
            java.util.UUID r3 = p509z3.C7048k.f86766c
            boolean r3 = r2.a(r3)
            if (r3 == 0) goto L2f
        L26:
            byte[] r3 = r2.f86828e
            if (r3 != 0) goto L2c
            if (r7 == 0) goto L2f
        L2c:
            r0.add(r2)
        L2f:
            java.util.UUID r3 = p509z3.C7048k.f86770g
            java.util.UUID r4 = r2.f86825b
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L3c
            r0.add(r2)
        L3c:
            int r1 = r1 + 1
            goto L8
        L3f:
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.k
    public final int a(p509z3.r r7) {
            r6 = this;
            r0 = 0
            r6.m(r0)
            androidx.media3.exoplayer.drm.p r1 = r6.f31895q
            r1.getClass()
            int r1 = r1.f()
            z3.p r2 = r7.f86919s
            if (r2 != 0) goto L2b
            java.lang.String r7 = r7.f86915o
            int r7 = p509z3.A.h(r7)
            r2 = r0
        L18:
            int[] r3 = r6.f31886g
            int r4 = r3.length
            r5 = -1
            if (r2 >= r4) goto L26
            r3 = r3[r2]
            if (r3 != r7) goto L23
            goto L27
        L23:
            int r2 = r2 + 1
            goto L18
        L26:
            r2 = r5
        L27:
            if (r2 == r5) goto L2a
            goto L85
        L2a:
            return r0
        L2b:
            byte[] r7 = r6.f31900v
            if (r7 == 0) goto L30
            goto L85
        L30:
            java.util.UUID r6 = r6.f31881b
            r7 = 1
            java.util.ArrayList r3 = j(r2, r6, r7)
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L5e
            int r3 = r2.f86823d
            if (r3 != r7) goto L84
            z3.p$b[] r3 = r2.f86820a
            r0 = r3[r0]
            java.util.UUID r3 = p509z3.C7048k.f86766c
            boolean r0 = r0.a(r3)
            if (r0 == 0) goto L84
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "DrmInitData only contains common PSSH SchemeData. Assuming support for: "
            r0.<init>(r3)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            C3.C1005x.g(r6)
        L5e:
            java.lang.String r6 = r2.f86822c
            if (r6 == 0) goto L85
            java.lang.String r0 = "cenc"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L6b
            goto L85
        L6b:
            java.lang.String r0 = "cbcs"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L74
            goto L85
        L74:
            java.lang.String r0 = "cbc1"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L84
            java.lang.String r0 = "cens"
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L85
        L84:
            return r7
        L85:
            return r1
    }

    @Override // androidx.media3.exoplayer.drm.k
    public final androidx.media3.exoplayer.drm.f b(androidx.media3.exoplayer.drm.j.a r7, p509z3.r r8) {
            r6 = this;
            byte[] r5 = r6.f31900v
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "acquireSession() prepareCallsCount: "
            r0.<init>(r1)
            int r1 = r6.f31894p
            r0.append(r1)
            java.lang.String r1 = " format: "
            r0.append(r1)
            r0.append(r8)
            java.lang.String r1 = " nonce: null"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.b(r0)
            r0 = 0
            r6.m(r0)
            int r1 = r6.f31894p
            if (r1 <= 0) goto L2b
            r0 = 1
        L2b:
            F3.m.y(r0)
            android.os.Looper r0 = r6.f31898t
            r0.getClass()
            android.os.Looper r1 = r6.f31898t
            r4 = 1
            r0 = r6
            r2 = r7
            r3 = r8
            androidx.media3.exoplayer.drm.f r6 = r0.e(r1, r2, r3, r4, r5)
            return r6
    }

    @Override // androidx.media3.exoplayer.drm.k
    public final androidx.media3.exoplayer.drm.k.b c(androidx.media3.exoplayer.drm.j.a r4, p509z3.r r5) {
            r3 = this;
            byte[] r0 = r3.f31900v
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "preacquireSession() prepareCallsCount: "
            r1.<init>(r2)
            int r2 = r3.f31894p
            r1.append(r2)
            java.lang.String r2 = " format: "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            C3.C1005x.b(r1)
            int r1 = r3.f31894p
            if (r1 <= 0) goto L23
            r1 = 1
            goto L24
        L23:
            r1 = 0
        L24:
            F3.m.y(r1)
            android.os.Looper r1 = r3.f31898t
            r1.getClass()
            androidx.media3.exoplayer.drm.b$d r1 = new androidx.media3.exoplayer.drm.b$d
            r1.<init>(r3, r4)
            android.os.Handler r3 = r3.f31899u
            r3.getClass()
            androidx.media3.exoplayer.drm.c r4 = new androidx.media3.exoplayer.drm.c
            r4.<init>(r1, r5, r0)
            r3.post(r4)
            return r1
    }

    @Override // androidx.media3.exoplayer.drm.k
    public final void d(android.os.Looper r2, J3.R0 r3) {
            r1 = this;
            monitor-enter(r1)
            android.os.Looper r0 = r1.f31898t     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L11
            r1.f31898t = r2     // Catch: java.lang.Throwable -> Lf
            android.os.Handler r0 = new android.os.Handler     // Catch: java.lang.Throwable -> Lf
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf
            r1.f31899u = r0     // Catch: java.lang.Throwable -> Lf
            goto L1e
        Lf:
            r2 = move-exception
            goto L22
        L11:
            if (r0 != r2) goto L15
            r2 = 1
            goto L16
        L15:
            r2 = 0
        L16:
            F3.m.y(r2)     // Catch: java.lang.Throwable -> Lf
            android.os.Handler r2 = r1.f31899u     // Catch: java.lang.Throwable -> Lf
            r2.getClass()     // Catch: java.lang.Throwable -> Lf
        L1e:
            monitor-exit(r1)
            r1.w = r3
            return
        L22:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }

    public final androidx.media3.exoplayer.drm.f e(android.os.Looper r7, androidx.media3.exoplayer.drm.j.a r8, p509z3.r r9, boolean r10, byte[] r11) {
            r6 = this;
            r0 = 1
            androidx.media3.exoplayer.drm.b$b r1 = r6.f31901x
            if (r1 != 0) goto Lc
            androidx.media3.exoplayer.drm.b$b r1 = new androidx.media3.exoplayer.drm.b$b
            r1.<init>(r6, r7)
            r6.f31901x = r1
        Lc:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r1 = "acquireSession() IN format: "
            r7.<init>(r1)
            r7.append(r9)
            java.lang.String r1 = " offlineLicenseKeySetId: "
            r7.append(r1)
            r1 = 2
            if (r11 == 0) goto L23
            java.lang.String r2 = android.util.Base64.encodeToString(r11, r1)
            goto L25
        L23:
            java.lang.String r2 = "null"
        L25:
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            C3.C1005x.b(r7)
            z3.p r7 = r9.f86919s
            r2 = 0
            if (r7 != 0) goto L88
            java.lang.String r7 = r9.f86915o
            int r7 = p509z3.A.h(r7)
            androidx.media3.exoplayer.drm.p r8 = r6.f31895q
            r8.getClass()
            int r9 = r8.f()
            if (r9 != r1) goto L4a
            boolean r9 = androidx.media3.exoplayer.drm.q.f31956c
            if (r9 == 0) goto L4a
            goto L82
        L4a:
            int[] r9 = r6.f31886g
            r11 = 0
        L4d:
            int r1 = r9.length
            r3 = -1
            if (r11 >= r1) goto L58
            r1 = r9[r11]
            if (r1 != r7) goto L56
            goto L59
        L56:
            int r11 = r11 + r0
            goto L4d
        L58:
            r11 = r3
        L59:
            if (r11 == r3) goto L82
            int r7 = r8.f()
            if (r7 != r0) goto L62
            goto L82
        L62:
            androidx.media3.exoplayer.drm.a r7 = r6.f31896r
            if (r7 != 0) goto L7c
            Uf.E$b r7 = Uf.E.f22670b
            Uf.l0 r1 = Uf.l0.f22820e
            byte[] r5 = r6.f31900v
            r2 = 1
            r3 = 0
            r0 = r6
            r4 = r10
            androidx.media3.exoplayer.drm.a r6 = r0.h(r1, r2, r3, r4, r5)
            java.util.ArrayList r7 = r0.f31891m
            r7.add(r6)
            r0.f31896r = r6
            goto L80
        L7c:
            r0 = r6
            r7.c(r2)
        L80:
            androidx.media3.exoplayer.drm.a r2 = r0.f31896r
        L82:
            java.lang.String r6 = "acquireSession() OUT Content is not encrypted"
            C3.C1005x.b(r6)
            return r2
        L88:
            r0 = r6
            r4 = r10
            r6 = 6003(0x1773, float:8.412E-42)
            if (r11 != 0) goto La5
            java.util.ArrayList r7 = r0.i(r9)     // Catch: androidx.media3.exoplayer.drm.b.c -> L93
            goto La6
        L93:
            r0 = move-exception
            r7 = r0
            if (r8 == 0) goto L9a
            r8.d(r7)
        L9a:
            androidx.media3.exoplayer.drm.o r8 = new androidx.media3.exoplayer.drm.o
            androidx.media3.exoplayer.drm.f$a r9 = new androidx.media3.exoplayer.drm.f$a
            r9.<init>(r6, r7)
            r8.<init>(r9)
            return r8
        La5:
            r7 = r2
        La6:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r3 = "acquireSession() multiSession: "
            r10.<init>(r3)
            boolean r3 = r0.f31885f
            r10.append(r3)
            java.lang.String r10 = r10.toString()
            C3.C1005x.b(r10)
            boolean r10 = r0.f31885f
            if (r10 != 0) goto Lc0
            androidx.media3.exoplayer.drm.a r2 = r0.f31897s
            goto L10a
        Lc0:
            java.lang.String r10 = "acquireSession() Only use an existing session if it has matching init data"
            C3.C1005x.b(r10)
            java.util.ArrayList r10 = r0.f31891m
            java.util.Iterator r10 = r10.iterator()
        Lcb:
            boolean r3 = r10.hasNext()
            if (r3 == 0) goto L10a
            java.lang.Object r3 = r10.next()
            androidx.media3.exoplayer.drm.a r3 = (androidx.media3.exoplayer.drm.a) r3
            java.util.List<z3.p$b> r5 = r3.f31849a
            boolean r5 = java.util.Objects.equals(r5, r7)
            if (r5 == 0) goto Lcb
            r3.l()
            byte[] r5 = r3.f31870x
            if (r5 == 0) goto L104
            if (r11 == 0) goto L104
            boolean r5 = java.util.Arrays.equals(r11, r5)
            if (r5 == 0) goto Lcb
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r2 = "acquireSession() FOUND with same offlineLicenseKeySetId: "
            r10.<init>(r2)
            java.lang.String r1 = android.util.Base64.encodeToString(r11, r1)
            r10.append(r1)
            java.lang.String r10 = r10.toString()
            C3.C1005x.b(r10)
            goto L109
        L104:
            java.lang.String r10 = "acquireSession() found session!"
            C3.C1005x.b(r10)
        L109:
            r2 = r3
        L10a:
            if (r2 != 0) goto L13e
            if (r11 == 0) goto L112
            java.util.ArrayList r7 = r0.i(r9)     // Catch: androidx.media3.exoplayer.drm.b.c -> L114
        L112:
            r1 = r7
            goto L126
        L114:
            r0 = move-exception
            r7 = r0
            if (r8 == 0) goto L11b
            r8.d(r7)
        L11b:
            androidx.media3.exoplayer.drm.o r8 = new androidx.media3.exoplayer.drm.o
            androidx.media3.exoplayer.drm.f$a r9 = new androidx.media3.exoplayer.drm.f$a
            r9.<init>(r6, r7)
            r8.<init>(r9)
            return r8
        L126:
            java.lang.String r6 = "acquireSession() create a new session"
            C3.C1005x.b(r6)
            r2 = 0
            r3 = r8
            r5 = r11
            androidx.media3.exoplayer.drm.a r6 = r0.h(r1, r2, r3, r4, r5)
            boolean r7 = r0.f31885f
            if (r7 != 0) goto L138
            r0.f31897s = r6
        L138:
            java.util.ArrayList r7 = r0.f31891m
            r7.add(r6)
            return r6
        L13e:
            r3 = r8
            r2.c(r3)
            return r2
    }

    public final androidx.media3.exoplayer.drm.a g(java.util.List r17, boolean r18, androidx.media3.exoplayer.drm.j.a r19, byte[] r20) {
            r16 = this;
            r0 = r16
            r7 = r18
            androidx.media3.exoplayer.drm.p r1 = r0.f31895q
            r1.getClass()
            boolean r1 = r0.f31887h
            r6 = r1 | r7
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "createAndAcquireSession() IN isPlaceholderSession: "
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r2 = "sessionKeepaliveMs: "
            r1.append(r2)
            long r14 = r0.l
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            C3.C1005x.b(r1)
            androidx.media3.exoplayer.drm.a r1 = new androidx.media3.exoplayer.drm.a
            androidx.media3.exoplayer.drm.p r2 = r0.f31895q
            android.os.Looper r11 = r0.f31898t
            r11.getClass()
            J3.R0 r13 = r0.w
            r13.getClass()
            java.util.HashMap<java.lang.String, java.lang.String> r9 = r0.f31884e
            androidx.media3.exoplayer.drm.x r10 = r0.f31883d
            V3.i r12 = r0.f31889j
            r3 = r1
            java.util.UUID r1 = r0.f31881b
            r4 = r3
            androidx.media3.exoplayer.drm.b$e r3 = r0.f31888i
            androidx.media3.exoplayer.drm.b$f r0 = r0.f31890k
            r5 = r4
            r4 = r0
            r0 = r5
            r5 = r17
            r8 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r1 = "createAndAcquireSession() acquire the session..."
            C3.C1005x.b(r1)
            r1 = r19
            r0.c(r1)
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r1 == 0) goto L6a
            java.lang.String r1 = "createAndAcquireSession() aquire the session more than once to keep it alive"
            C3.C1005x.b(r1)
            r1 = 0
            r0.c(r1)
        L6a:
            java.lang.String r1 = "createAndAcquireSession() OUT"
            C3.C1005x.b(r1)
            return r0
    }

    public final androidx.media3.exoplayer.drm.a h(java.util.List r10, boolean r11, androidx.media3.exoplayer.drm.j.a r12, boolean r13, byte[] r14) {
            r9 = this;
            java.lang.String r0 = "createAndAcquireSessionWithRetry() IN"
            C3.C1005x.b(r0)
            androidx.media3.exoplayer.drm.a r0 = r9.g(r10, r11, r12, r14)
            boolean r1 = f(r0)
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r4 = r9.l
            r6 = 0
            java.util.Set<androidx.media3.exoplayer.drm.a> r7 = r9.f31893o
            if (r1 == 0) goto L45
            boolean r1 = r7.isEmpty()
            if (r1 != 0) goto L45
            Uf.L r1 = Uf.L.y(r7)
            Uf.z0 r1 = r1.r()
        L27:
            boolean r8 = r1.hasNext()
            if (r8 == 0) goto L37
            java.lang.Object r8 = r1.next()
            androidx.media3.exoplayer.drm.f r8 = (androidx.media3.exoplayer.drm.f) r8
            r8.d(r6)
            goto L27
        L37:
            r0.d(r12)
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L41
            r0.d(r6)
        L41:
            androidx.media3.exoplayer.drm.a r0 = r9.g(r10, r11, r12, r14)
        L45:
            boolean r1 = f(r0)
            if (r1 == 0) goto L84
            if (r13 == 0) goto L84
            java.util.Set<androidx.media3.exoplayer.drm.b$d> r13 = r9.f31892n
            boolean r13 = r13.isEmpty()
            if (r13 != 0) goto L84
            r9.l()
            boolean r13 = r7.isEmpty()
            if (r13 != 0) goto L76
            Uf.L r13 = Uf.L.y(r7)
            Uf.z0 r13 = r13.r()
        L66:
            boolean r1 = r13.hasNext()
            if (r1 == 0) goto L76
            java.lang.Object r1 = r13.next()
            androidx.media3.exoplayer.drm.f r1 = (androidx.media3.exoplayer.drm.f) r1
            r1.d(r6)
            goto L66
        L76:
            r0.d(r12)
            int r13 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r13 == 0) goto L80
            r0.d(r6)
        L80:
            androidx.media3.exoplayer.drm.a r0 = r9.g(r10, r11, r12, r14)
        L84:
            java.lang.String r9 = "createAndAcquireSessionWithRetry() OUT"
            C3.C1005x.b(r9)
            return r0
    }

    public final java.util.ArrayList i(p509z3.r r3) throws androidx.media3.exoplayer.drm.b.c {
            r2 = this;
            z3.p r3 = r3.f86919s
            r3.getClass()
            java.util.UUID r2 = r2.f31881b
            r0 = 0
            java.util.ArrayList r3 = j(r3, r2, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "acquireSession() numOfSchemeDatas: "
            r0.<init>(r1)
            int r1 = r3.size()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.b(r0)
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L28
            return r3
        L28:
            java.lang.String r3 = "acquireSession() OUT MissingSchemeDataException"
            C3.C1005x.b(r3)
            androidx.media3.exoplayer.drm.b$c r3 = new androidx.media3.exoplayer.drm.b$c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Media does not support uuid: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r3.<init>(r2)
            throw r3
    }

    public final void k() {
            r1 = this;
            java.lang.String r0 = "maybeReleaseMediaDrm()"
            C3.C1005x.b(r0)
            androidx.media3.exoplayer.drm.p r0 = r1.f31895q
            if (r0 == 0) goto L28
            int r0 = r1.f31894p
            if (r0 != 0) goto L28
            java.util.ArrayList r0 = r1.f31891m
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L28
            java.util.Set<androidx.media3.exoplayer.drm.b$d> r0 = r1.f31892n
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L28
            androidx.media3.exoplayer.drm.p r0 = r1.f31895q
            r0.getClass()
            r0.release()
            r0 = 0
            r1.f31895q = r0
        L28:
            return
    }

    public final void l() {
            r1 = this;
            java.lang.String r0 = "releaseAllPreacquiredSessions()"
            C3.C1005x.b(r0)
            java.util.Set<androidx.media3.exoplayer.drm.b$d> r1 = r1.f31892n
            Uf.L r1 = Uf.L.y(r1)
            Uf.z0 r1 = r1.r()
        Lf:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r1.next()
            androidx.media3.exoplayer.drm.b$d r0 = (androidx.media3.exoplayer.drm.b.d) r0
            r0.release()
            goto Lf
        L1f:
            return
    }

    public final void m(boolean r2) {
            r1 = this;
            if (r2 == 0) goto L11
            android.os.Looper r2 = r1.f31898t
            if (r2 != 0) goto L11
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            java.lang.String r2 = "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread."
            C3.C1005x.h(r2, r1)
            return
        L11:
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            android.os.Looper r0 = r1.f31898t
            r0.getClass()
            java.lang.Thread r0 = r0.getThread()
            if (r2 == r0) goto L50
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: "
            r2.<init>(r0)
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.String r0 = r0.getName()
            r2.append(r0)
            java.lang.String r0 = "\nExpected thread: "
            r2.append(r0)
            android.os.Looper r1 = r1.f31898t
            java.lang.Thread r1 = r1.getThread()
            java.lang.String r1 = r1.getName()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>()
            C3.C1005x.h(r1, r2)
        L50:
            return
    }

    @Override // androidx.media3.exoplayer.drm.k
    public final void prepare() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "prepare() prepareCallsCount: "
            r0.<init>(r1)
            int r1 = r5.f31894p
            r0.append(r1)
            java.lang.String r1 = " sessionKeepaliveMs: "
            r0.append(r1)
            long r1 = r5.l
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.b(r0)
            r0 = 1
            r5.m(r0)
            int r0 = r5.f31894p
            int r3 = r0 + 1
            r5.f31894p = r3
            if (r0 == 0) goto L2b
            goto La7
        L2b:
            androidx.media3.exoplayer.drm.p r0 = r5.f31895q
            if (r0 != 0) goto L83
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "prepare() aquireExoMediaDrm uuid: "
            r0.<init>(r1)
            java.util.UUID r1 = r5.f31881b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.b(r0)
            F9.g r0 = r5.f31882c
            r0.getClass()
            androidx.media3.exoplayer.drm.t r0 = new androidx.media3.exoplayer.drm.t     // Catch: java.lang.Exception -> L4d android.media.UnsupportedSchemeException -> L4f
            r0.<init>(r1)     // Catch: java.lang.Exception -> L4d android.media.UnsupportedSchemeException -> L4f
            goto L78
        L4d:
            r0 = move-exception
            goto L51
        L4f:
            r0 = move-exception
            goto L57
        L51:
            androidx.media3.exoplayer.drm.z r2 = new androidx.media3.exoplayer.drm.z     // Catch: androidx.media3.exoplayer.drm.z -> L5d
            r2.<init>(r0)     // Catch: androidx.media3.exoplayer.drm.z -> L5d
            throw r2     // Catch: androidx.media3.exoplayer.drm.z -> L5d
        L57:
            androidx.media3.exoplayer.drm.z r2 = new androidx.media3.exoplayer.drm.z     // Catch: androidx.media3.exoplayer.drm.z -> L5d
            r2.<init>(r0)     // Catch: androidx.media3.exoplayer.drm.z -> L5d
            throw r2     // Catch: androidx.media3.exoplayer.drm.z -> L5d
        L5d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to instantiate a FrameworkMediaDrm for uuid: "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = "."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.d(r0)
            androidx.media3.exoplayer.drm.n r0 = new androidx.media3.exoplayer.drm.n
            r0.<init>()
        L78:
            r5.f31895q = r0
            androidx.media3.exoplayer.drm.b$a r1 = new androidx.media3.exoplayer.drm.b$a
            r1.<init>(r5)
            r0.e(r1)
            return
        L83:
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto La7
            java.lang.String r0 = "prepare() reacquire the keepalive for any active session"
            C3.C1005x.b(r0)
            r0 = 0
        L92:
            java.util.ArrayList r1 = r5.f31891m
            int r2 = r1.size()
            if (r0 >= r2) goto La7
            java.lang.Object r1 = r1.get(r0)
            androidx.media3.exoplayer.drm.a r1 = (androidx.media3.exoplayer.drm.a) r1
            r2 = 0
            r1.c(r2)
            int r0 = r0 + 1
            goto L92
        La7:
            return
    }

    @Override // androidx.media3.exoplayer.drm.k
    public final void release() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "release() prepareCallsCount: "
            r0.<init>(r1)
            int r1 = r5.f31894p
            r0.append(r1)
            java.lang.String r1 = " sessionKeepaliveMs: "
            r0.append(r1)
            long r1 = r5.l
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.b(r0)
            r0 = 1
            r5.m(r0)
            int r3 = r5.f31894p
            int r3 = r3 - r0
            r5.f31894p = r3
            if (r3 == 0) goto L29
            return
        L29:
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L4d
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.ArrayList r1 = r5.f31891m
            r0.<init>(r1)
            r1 = 0
        L3a:
            int r2 = r0.size()
            if (r1 >= r2) goto L4d
            java.lang.Object r2 = r0.get(r1)
            androidx.media3.exoplayer.drm.a r2 = (androidx.media3.exoplayer.drm.a) r2
            r3 = 0
            r2.d(r3)
            int r1 = r1 + 1
            goto L3a
        L4d:
            r5.l()
            r5.k()
            return
    }
}
