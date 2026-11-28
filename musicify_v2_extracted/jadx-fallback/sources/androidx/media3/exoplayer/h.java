package androidx.media3.exoplayer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J3.R0 f32008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f32009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.IdentityHashMap<R3.InterfaceC1870u, androidx.media3.exoplayer.h.c> f32010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap f32011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.media3.exoplayer.d f32012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.HashMap<androidx.media3.exoplayer.h.c, androidx.media3.exoplayer.h.b> f32013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.HashSet f32014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J3.InterfaceC1326a f32015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3.InterfaceC1001t f32016i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public R3.L f32017j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f32018k;
    public F3.C l;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements R3.z, androidx.media3.exoplayer.drm.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.exoplayer.h.c f32019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.media3.exoplayer.h f32020b;

        public a(androidx.media3.exoplayer.h r1, androidx.media3.exoplayer.h.c r2) {
                r0 = this;
                r0.<init>()
                r0.f32020b = r1
                r0.f32019a = r2
                return
        }

        public final android.util.Pair<java.lang.Integer, R3.InterfaceC1871v.b> D(int r7, R3.InterfaceC1871v.b r8) {
                r6 = this;
                androidx.media3.exoplayer.h$c r6 = r6.f32019a
                r0 = 0
                if (r8 == 0) goto L35
                r1 = 0
            L6:
                java.util.ArrayList r2 = r6.f32026c
                int r2 = r2.size()
                if (r1 >= r2) goto L30
                java.util.ArrayList r2 = r6.f32026c
                java.lang.Object r2 = r2.get(r1)
                R3.v$b r2 = (R3.InterfaceC1871v.b) r2
                long r2 = r2.f16828d
                long r4 = r8.f16828d
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L2d
                java.lang.Object r1 = r6.f32025b
                int r2 = I3.AbstractC1278a.f7012g
                java.lang.Object r2 = r8.f16825a
                android.util.Pair r1 = android.util.Pair.create(r1, r2)
                R3.v$b r8 = r8.a(r1)
                goto L31
            L2d:
                int r1 = r1 + 1
                goto L6
            L30:
                r8 = r0
            L31:
                if (r8 != 0) goto L34
                return r0
            L34:
                r0 = r8
            L35:
                int r6 = r6.f32027d
                int r7 = r7 + r6
                java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
                android.util.Pair r6 = android.util.Pair.create(r6, r0)
                return r6
        }

        @Override // R3.z
        public final void i(int r2, R3.InterfaceC1871v.b r3, R3.C1867q r4, R3.C1869t r5) {
                r1 = this;
                android.util.Pair r2 = r1.D(r2, r3)
                if (r2 == 0) goto L12
                androidx.media3.exoplayer.h r3 = r1.f32020b
                C3.t r3 = r3.f32016i
                I3.k0 r0 = new I3.k0
                r0.<init>(r1, r2, r4, r5)
                r3.post(r0)
            L12:
                return
        }

        @Override // R3.z
        public final void j(int r2, R3.InterfaceC1871v.b r3, R3.C1869t r4) {
                r1 = this;
                android.util.Pair r2 = r1.D(r2, r3)
                if (r2 == 0) goto L12
                androidx.media3.exoplayer.h r3 = r1.f32020b
                C3.t r3 = r3.f32016i
                I3.i0 r0 = new I3.i0
                r0.<init>(r1, r2, r4)
                r3.post(r0)
            L12:
                return
        }

        @Override // R3.z
        public final void l(int r2, R3.InterfaceC1871v.b r3, R3.C1869t r4) {
                r1 = this;
                android.util.Pair r2 = r1.D(r2, r3)
                if (r2 == 0) goto L12
                androidx.media3.exoplayer.h r3 = r1.f32020b
                C3.t r3 = r3.f32016i
                I3.m0 r0 = new I3.m0
                r0.<init>(r1, r2, r4)
                r3.post(r0)
            L12:
                return
        }

        @Override // R3.z
        public final void m(int r2, R3.InterfaceC1871v.b r3, R3.C1867q r4, R3.C1869t r5) {
                r1 = this;
                android.util.Pair r2 = r1.D(r2, r3)
                if (r2 == 0) goto L12
                androidx.media3.exoplayer.h r3 = r1.f32020b
                C3.t r3 = r3.f32016i
                I3.o0 r0 = new I3.o0
                r0.<init>(r1, r2, r4, r5)
                r3.post(r0)
            L12:
                return
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmKeysLoaded(int r2, R3.InterfaceC1871v.b r3, androidx.media3.exoplayer.drm.v r4) {
                r1 = this;
                android.util.Pair r2 = r1.D(r2, r3)
                if (r2 == 0) goto L12
                androidx.media3.exoplayer.h r3 = r1.f32020b
                C3.t r3 = r3.f32016i
                I3.j0 r0 = new I3.j0
                r0.<init>(r1, r2, r4)
                r3.post(r0)
            L12:
                return
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmKeysRestored(int r3, R3.InterfaceC1871v.b r4) {
                r2 = this;
                android.util.Pair r3 = r2.D(r3, r4)
                if (r3 == 0) goto L13
                androidx.media3.exoplayer.h r4 = r2.f32020b
                C3.t r4 = r4.f32016i
                I3.n0 r0 = new I3.n0
                r1 = 0
                r0.<init>(r2, r1, r3)
                r4.post(r0)
            L13:
                return
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmSessionAcquired(int r2, R3.InterfaceC1871v.b r3, int r4) {
                r1 = this;
                android.util.Pair r2 = r1.D(r2, r3)
                if (r2 == 0) goto L12
                androidx.media3.exoplayer.h r3 = r1.f32020b
                C3.t r3 = r3.f32016i
                I3.p0 r0 = new I3.p0
                r0.<init>(r1, r2, r4)
                r3.post(r0)
            L12:
                return
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmSessionManagerError(int r2, R3.InterfaceC1871v.b r3, java.lang.Exception r4) {
                r1 = this;
                android.util.Pair r2 = r1.D(r2, r3)
                if (r2 == 0) goto L12
                androidx.media3.exoplayer.h r3 = r1.f32020b
                C3.t r3 = r3.f32016i
                I3.l0 r0 = new I3.l0
                r0.<init>(r1, r2, r4)
                r3.post(r0)
            L12:
                return
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmSessionReleased(int r3, R3.InterfaceC1871v.b r4) {
                r2 = this;
                android.util.Pair r3 = r2.D(r3, r4)
                if (r3 == 0) goto L13
                androidx.media3.exoplayer.h r4 = r2.f32020b
                C3.t r4 = r4.f32016i
                C3.H r0 = new C3.H
                r1 = 1
                r0.<init>(r2, r1, r3)
                r4.post(r0)
            L13:
                return
        }

        @Override // R3.z
        public final void u(int r9, R3.InterfaceC1871v.b r10, R3.C1867q r11, R3.C1869t r12, java.io.IOException r13, boolean r14) {
                r8 = this;
                android.util.Pair r2 = r8.D(r9, r10)
                if (r2 == 0) goto L18
                androidx.media3.exoplayer.h r9 = r8.f32020b
                C3.t r9 = r9.f32016i
                I3.r0 r0 = new I3.r0
                r7 = 0
                r1 = r8
                r3 = r11
                r4 = r12
                r5 = r13
                r6 = r14
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                r9.post(r0)
            L18:
                return
        }

        @Override // R3.z
        public final void y(int r2, R3.InterfaceC1871v.b r3, R3.C1867q r4, R3.C1869t r5, int r6) {
                r1 = this;
                android.util.Pair r3 = r1.D(r2, r3)
                if (r3 == 0) goto L13
                androidx.media3.exoplayer.h r2 = r1.f32020b
                C3.t r0 = r2.f32016i
                r2 = r1
                I3.q0 r1 = new I3.q0
                r1.<init>(r2, r3, r4, r5, r6)
                r0.post(r1)
            L13:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final R3.InterfaceC1871v f32021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final I3.h0 f32022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.media3.exoplayer.h.a f32023c;

        public b(R3.InterfaceC1871v r1, I3.h0 r2, androidx.media3.exoplayer.h.a r3) {
                r0 = this;
                r0.<init>()
                r0.f32021a = r1
                r0.f32022b = r2
                r0.f32023c = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements I3.g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final R3.C1868s f32024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Object f32025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f32026c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32027d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f32028e;

        public c(R3.InterfaceC1871v r2, boolean r3) {
                r1 = this;
                r1.<init>()
                R3.s r0 = new R3.s
                r0.<init>(r2, r3)
                r1.f32024a = r0
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r1.f32026c = r2
                java.lang.Object r2 = new java.lang.Object
                r2.<init>()
                r1.f32025b = r2
                return
        }

        @Override // I3.g0
        public final p509z3.M a() {
                r0 = this;
                R3.s r0 = r0.f32024a
                R3.s$a r0 = r0.f16809o
                return r0
        }

        @Override // I3.g0
        public final java.lang.Object getUid() {
                r0 = this;
                java.lang.Object r0 = r0.f32025b
                return r0
        }
    }

    public h(androidx.media3.exoplayer.d r1, J3.InterfaceC1326a r2, C3.InterfaceC1001t r3, J3.R0 r4) {
            r0 = this;
            r0.<init>()
            r0.f32008a = r4
            r0.f32012e = r1
            R3.L$a r1 = new R3.L$a
            r1.<init>()
            r0.f32017j = r1
            java.util.IdentityHashMap r1 = new java.util.IdentityHashMap
            r1.<init>()
            r0.f32010c = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f32011d = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f32009b = r1
            r0.f32015h = r2
            r0.f32016i = r3
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f32013f = r1
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r0.f32014g = r1
            return
    }

    public final p509z3.M a(int r7, java.util.ArrayList r8, R3.L r9) {
            r6 = this;
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L98
            r6.f32017j = r9
            r9 = r7
        L9:
            int r0 = r8.size()
            int r0 = r0 + r7
            if (r9 >= r0) goto L98
            int r0 = r9 - r7
            java.lang.Object r0 = r8.get(r0)
            androidx.media3.exoplayer.h$c r0 = (androidx.media3.exoplayer.h.c) r0
            java.util.ArrayList r1 = r6.f32009b
            r2 = 0
            if (r9 <= 0) goto L3c
            int r3 = r9 + (-1)
            java.lang.Object r3 = r1.get(r3)
            androidx.media3.exoplayer.h$c r3 = (androidx.media3.exoplayer.h.c) r3
            R3.s r4 = r3.f32024a
            R3.s$a r4 = r4.f16809o
            int r3 = r3.f32027d
            z3.M r4 = r4.f16786e
            int r4 = r4.o()
            int r4 = r4 + r3
            r0.f32027d = r4
            r0.f32028e = r2
            java.util.ArrayList r2 = r0.f32026c
            r2.clear()
            goto L45
        L3c:
            r0.f32027d = r2
            r0.f32028e = r2
            java.util.ArrayList r2 = r0.f32026c
            r2.clear()
        L45:
            R3.s r2 = r0.f32024a
            R3.s$a r2 = r2.f16809o
            z3.M r2 = r2.f16786e
            int r2 = r2.o()
            r3 = r9
        L50:
            int r4 = r1.size()
            if (r3 >= r4) goto L64
            java.lang.Object r4 = r1.get(r3)
            androidx.media3.exoplayer.h$c r4 = (androidx.media3.exoplayer.h.c) r4
            int r5 = r4.f32027d
            int r5 = r5 + r2
            r4.f32027d = r5
            int r3 = r3 + 1
            goto L50
        L64:
            r1.add(r9, r0)
            java.util.HashMap r1 = r6.f32011d
            java.lang.Object r2 = r0.f32025b
            r1.put(r2, r0)
            boolean r1 = r6.f32018k
            if (r1 == 0) goto L94
            r6.e(r0)
            java.util.IdentityHashMap<R3.u, androidx.media3.exoplayer.h$c> r1 = r6.f32010c
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L83
            java.util.HashSet r1 = r6.f32014g
            r1.add(r0)
            goto L94
        L83:
            java.util.HashMap<androidx.media3.exoplayer.h$c, androidx.media3.exoplayer.h$b> r1 = r6.f32013f
            java.lang.Object r0 = r1.get(r0)
            androidx.media3.exoplayer.h$b r0 = (androidx.media3.exoplayer.h.b) r0
            if (r0 == 0) goto L94
            I3.h0 r1 = r0.f32022b
            R3.v r0 = r0.f32021a
            r0.m(r1)
        L94:
            int r9 = r9 + 1
            goto L9
        L98:
            z3.M r6 = r6.b()
            return r6
    }

    public final p509z3.M b() {
            r4 = this;
            java.util.ArrayList r0 = r4.f32009b
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lb
            z3.M$a r4 = p509z3.M.f86495a
            return r4
        Lb:
            r1 = 0
            r2 = r1
        Ld:
            int r3 = r0.size()
            if (r1 >= r3) goto L29
            java.lang.Object r3 = r0.get(r1)
            androidx.media3.exoplayer.h$c r3 = (androidx.media3.exoplayer.h.c) r3
            r3.f32027d = r2
            R3.s r3 = r3.f32024a
            R3.s$a r3 = r3.f16809o
            z3.M r3 = r3.f16786e
            int r3 = r3.o()
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Ld
        L29:
            I3.v0 r1 = new I3.v0
            R3.L r4 = r4.f32017j
            r1.<init>(r0, r4)
            return r1
    }

    public final void c() {
            r3 = this;
            java.util.HashSet r0 = r3.f32014g
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r0.next()
            androidx.media3.exoplayer.h$c r1 = (androidx.media3.exoplayer.h.c) r1
            java.util.ArrayList r2 = r1.f32026c
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L6
            java.util.HashMap<androidx.media3.exoplayer.h$c, androidx.media3.exoplayer.h$b> r2 = r3.f32013f
            java.lang.Object r1 = r2.get(r1)
            androidx.media3.exoplayer.h$b r1 = (androidx.media3.exoplayer.h.b) r1
            if (r1 == 0) goto L2b
            I3.h0 r2 = r1.f32022b
            R3.v r1 = r1.f32021a
            r1.m(r2)
        L2b:
            r0.remove()
            goto L6
        L2f:
            return
    }

    public final void d(androidx.media3.exoplayer.h.c r4) {
            r3 = this;
            boolean r0 = r4.f32028e
            if (r0 == 0) goto L2b
            java.util.ArrayList r0 = r4.f32026c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2b
            java.util.HashMap<androidx.media3.exoplayer.h$c, androidx.media3.exoplayer.h$b> r0 = r3.f32013f
            java.lang.Object r0 = r0.remove(r4)
            androidx.media3.exoplayer.h$b r0 = (androidx.media3.exoplayer.h.b) r0
            r0.getClass()
            I3.h0 r1 = r0.f32022b
            R3.v r2 = r0.f32021a
            r2.d(r1)
            androidx.media3.exoplayer.h$a r0 = r0.f32023c
            r2.n(r0)
            r2.f(r0)
            java.util.HashSet r3 = r3.f32014g
            r3.remove(r4)
        L2b:
            return
    }

    public final void e(androidx.media3.exoplayer.h.c r6) {
            r5 = this;
            R3.s r0 = r6.f32024a
            I3.h0 r1 = new I3.h0
            r1.<init>(r5)
            androidx.media3.exoplayer.h$a r2 = new androidx.media3.exoplayer.h$a
            r2.<init>(r5, r6)
            java.util.HashMap<androidx.media3.exoplayer.h$c, androidx.media3.exoplayer.h$b> r3 = r5.f32013f
            androidx.media3.exoplayer.h$b r4 = new androidx.media3.exoplayer.h$b
            r4.<init>(r0, r1, r2)
            r3.put(r6, r4)
            int r6 = C3.d0.f1720a
            android.os.Looper r6 = android.os.Looper.myLooper()
            if (r6 == 0) goto L1f
            goto L23
        L1f:
            android.os.Looper r6 = android.os.Looper.getMainLooper()
        L23:
            android.os.Handler r3 = new android.os.Handler
            r4 = 0
            r3.<init>(r6, r4)
            r0.o(r3, r2)
            android.os.Looper r6 = android.os.Looper.myLooper()
            if (r6 == 0) goto L33
            goto L37
        L33:
            android.os.Looper r6 = android.os.Looper.getMainLooper()
        L37:
            android.os.Handler r3 = new android.os.Handler
            r3.<init>(r6, r4)
            r0.e(r3, r2)
            F3.C r6 = r5.l
            J3.R0 r5 = r5.f32008a
            r0.c(r1, r6, r5)
            return
    }

    public final void f(R3.InterfaceC1870u r4) {
            r3 = this;
            java.util.IdentityHashMap<R3.u, androidx.media3.exoplayer.h$c> r0 = r3.f32010c
            java.lang.Object r1 = r0.remove(r4)
            androidx.media3.exoplayer.h$c r1 = (androidx.media3.exoplayer.h.c) r1
            r1.getClass()
            R3.s r2 = r1.f32024a
            r2.j(r4)
            java.util.ArrayList r2 = r1.f32026c
            R3.r r4 = (R3.r) r4
            R3.v$b r4 = r4.f16799a
            r2.remove(r4)
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L22
            r3.c()
        L22:
            r3.d(r1)
            return
    }

    public final void g(int r8, int r9) {
            r7 = this;
            r0 = 1
            int r9 = r9 - r0
        L2:
            if (r9 < r8) goto L3f
            java.util.ArrayList r1 = r7.f32009b
            java.lang.Object r2 = r1.remove(r9)
            androidx.media3.exoplayer.h$c r2 = (androidx.media3.exoplayer.h.c) r2
            java.util.HashMap r3 = r7.f32011d
            java.lang.Object r4 = r2.f32025b
            r3.remove(r4)
            R3.s r3 = r2.f32024a
            R3.s$a r3 = r3.f16809o
            z3.M r3 = r3.f16786e
            int r3 = r3.o()
            int r3 = -r3
            r4 = r9
        L1f:
            int r5 = r1.size()
            if (r4 >= r5) goto L33
            java.lang.Object r5 = r1.get(r4)
            androidx.media3.exoplayer.h$c r5 = (androidx.media3.exoplayer.h.c) r5
            int r6 = r5.f32027d
            int r6 = r6 + r3
            r5.f32027d = r6
            int r4 = r4 + 1
            goto L1f
        L33:
            r2.f32028e = r0
            boolean r1 = r7.f32018k
            if (r1 == 0) goto L3c
            r7.d(r2)
        L3c:
            int r9 = r9 + (-1)
            goto L2
        L3f:
            return
    }
}
