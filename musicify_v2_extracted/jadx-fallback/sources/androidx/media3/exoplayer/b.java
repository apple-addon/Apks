package androidx.media3.exoplayer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements androidx.media3.exoplayer.e {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Uf.l0 f31660r = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z3.M.d f31661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z3.M.b f31662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V3.e f31663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f31664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f31665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f31666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f31667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f31668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f31669i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f31670j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f31671k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f31672m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f31673n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Uf.G<java.lang.String, java.lang.Integer> f31674o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap<J3.R0, androidx.media3.exoplayer.b.C0371b> f31675p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f31676q;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements V3.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.HashMap<V3.a, J3.R0> f31677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final J3.R0 f31678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.media3.exoplayer.b f31679c;

        public a(androidx.media3.exoplayer.b r1, J3.R0 r2) {
                r0 = this;
                r0.<init>()
                r0.f31679c = r1
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                r0.f31677a = r1
                r0.f31678b = r2
                return
        }

        @Override // V3.b
        public final synchronized void a(V3.a r2) {
                r1 = this;
                monitor-enter(r1)
                androidx.media3.exoplayer.b r0 = r1.f31679c     // Catch: java.lang.Throwable -> Ld
                V3.e r0 = r0.f31663c     // Catch: java.lang.Throwable -> Ld
                r0.a(r2)     // Catch: java.lang.Throwable -> Ld
                r1.c(r2)     // Catch: java.lang.Throwable -> Ld
                monitor-exit(r1)
                return
            Ld:
                r2 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
                throw r2
        }

        @Override // V3.b
        public final synchronized V3.a allocate() {
                r3 = this;
                monitor-enter(r3)
                androidx.media3.exoplayer.b r0 = r3.f31679c     // Catch: java.lang.Throwable -> L2c
                V3.e r0 = r0.f31663c     // Catch: java.lang.Throwable -> L2c
                V3.a r0 = r0.allocate()     // Catch: java.lang.Throwable -> L2c
                java.util.HashMap<V3.a, J3.R0> r1 = r3.f31677a     // Catch: java.lang.Throwable -> L2c
                J3.R0 r2 = r3.f31678b     // Catch: java.lang.Throwable -> L2c
                r1.put(r0, r2)     // Catch: java.lang.Throwable -> L2c
                androidx.media3.exoplayer.b r1 = r3.f31679c     // Catch: java.lang.Throwable -> L2c
                java.util.concurrent.ConcurrentHashMap<J3.R0, androidx.media3.exoplayer.b$b> r1 = r1.f31675p     // Catch: java.lang.Throwable -> L2c
                J3.R0 r2 = r3.f31678b     // Catch: java.lang.Throwable -> L2c
                java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L2c
                androidx.media3.exoplayer.b$b r1 = (androidx.media3.exoplayer.b.C0371b) r1     // Catch: java.lang.Throwable -> L2c
                if (r1 == 0) goto L2a
                monitor-enter(r1)     // Catch: java.lang.Throwable -> L2c
                int r2 = r1.f31683d     // Catch: java.lang.Throwable -> L27
                int r2 = r2 + 1
                r1.f31683d = r2     // Catch: java.lang.Throwable -> L27
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L2c
                goto L2a
            L27:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L27
                throw r0     // Catch: java.lang.Throwable -> L2c
            L2a:
                monitor-exit(r3)
                return r0
            L2c:
                r0 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
                throw r0
        }

        @Override // V3.b
        public final synchronized void b(R3.H.a r2) {
                r1 = this;
                monitor-enter(r1)
                androidx.media3.exoplayer.b r0 = r1.f31679c     // Catch: java.lang.Throwable -> L1c
                V3.e r0 = r0.f31663c     // Catch: java.lang.Throwable -> L1c
                r0.b(r2)     // Catch: java.lang.Throwable -> L1c
            L8:
                if (r2 == 0) goto L1e
                V3.a r0 = r2.f16600c     // Catch: java.lang.Throwable -> L1c
                r0.getClass()     // Catch: java.lang.Throwable -> L1c
                r1.c(r0)     // Catch: java.lang.Throwable -> L1c
                R3.H$a r2 = r2.f16601d     // Catch: java.lang.Throwable -> L1c
                if (r2 == 0) goto L1a
                V3.a r0 = r2.f16600c     // Catch: java.lang.Throwable -> L1c
                if (r0 != 0) goto L8
            L1a:
                r2 = 0
                goto L8
            L1c:
                r2 = move-exception
                goto L20
            L1e:
                monitor-exit(r1)
                return
            L20:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
                throw r2
        }

        public final void c(V3.a r2) {
                r1 = this;
                java.util.HashMap<V3.a, J3.R0> r0 = r1.f31677a
                java.lang.Object r2 = r0.remove(r2)
                J3.R0 r2 = (J3.R0) r2
                r2.getClass()
                androidx.media3.exoplayer.b r1 = r1.f31679c
                java.util.concurrent.ConcurrentHashMap<J3.R0, androidx.media3.exoplayer.b$b> r1 = r1.f31675p
                java.lang.Object r1 = r1.get(r2)
                androidx.media3.exoplayer.b$b r1 = (androidx.media3.exoplayer.b.C0371b) r1
                if (r1 == 0) goto L23
                monitor-enter(r1)
                int r2 = r1.f31683d     // Catch: java.lang.Throwable -> L20
                int r2 = r2 + (-1)
                r1.f31683d = r2     // Catch: java.lang.Throwable -> L20
                monitor-exit(r1)
                return
            L20:
                r2 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
                throw r2
            L23:
                return
        }

        @Override // V3.b
        public final synchronized int getIndividualAllocationLength() {
                r1 = this;
                monitor-enter(r1)
                androidx.media3.exoplayer.b r0 = r1.f31679c     // Catch: java.lang.Throwable -> L9
                V3.e r0 = r0.f31663c     // Catch: java.lang.Throwable -> L9
                int r0 = r0.f23381b     // Catch: java.lang.Throwable -> L9
                monitor-exit(r1)
                return r0
            L9:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
                throw r0
        }

        @Override // V3.b
        public final synchronized void trim() {
                r1 = this;
                monitor-enter(r1)
                androidx.media3.exoplayer.b r0 = r1.f31679c     // Catch: java.lang.Throwable -> La
                V3.e r0 = r0.f31663c     // Catch: java.lang.Throwable -> La
                r0.trim()     // Catch: java.lang.Throwable -> La
                monitor-exit(r1)
                return
            La:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> La
                throw r0
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0371b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f31681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f31683d;

        public C0371b() {
                r1 = this;
                r1.<init>()
                r0 = 1
                r1.f31680a = r0
                return
        }
    }

    static {
            Uf.E$b r0 = Uf.E.f22670b
            java.lang.String r5 = "rawresource"
            java.lang.String r6 = "asset"
            java.lang.String r1 = "file"
            java.lang.String r2 = "content"
            java.lang.String r3 = "data"
            java.lang.String r4 = "android.resource"
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6}
            r1 = 6
            com.apple.android.music.library3.librarypin.q.g(r1, r0)
            Uf.l0 r0 = Uf.E.s(r1, r0)
            androidx.media3.exoplayer.b.f31660r = r0
            return
    }

    public b() {
            r12 = this;
            V3.e r0 = new V3.e
            r0.<init>()
            Uf.m0 r1 = Uf.m0.f22823g
            r12.<init>()
            r2 = 1000(0x3e8, float:1.401E-42)
            r3 = 0
            java.lang.String r4 = "bufferForPlaybackMs"
            java.lang.String r5 = "0"
            i(r2, r3, r4, r5)
            java.lang.String r6 = "bufferForPlaybackForLocalPlaybackMs"
            i(r2, r3, r6, r5)
            r7 = 2000(0x7d0, float:2.803E-42)
            java.lang.String r8 = "bufferForPlaybackAfterRebufferMs"
            i(r7, r3, r8, r5)
            java.lang.String r9 = "bufferForPlaybackAfterRebufferForLocalPlaybackMs"
            i(r2, r3, r9, r5)
            r10 = 50000(0xc350, float:7.0065E-41)
            java.lang.String r11 = "minBufferMs"
            i(r10, r2, r11, r4)
            java.lang.String r4 = "minBufferForLocalPlaybackMs"
            i(r2, r2, r4, r6)
            i(r10, r7, r11, r8)
            i(r2, r2, r4, r9)
            java.lang.String r6 = "maxBufferMs"
            i(r10, r10, r6, r11)
            java.lang.String r6 = "maxBufferForLocalPlaybackMs"
            i(r10, r2, r6, r4)
            java.lang.String r4 = "backBufferDurationMs"
            i(r3, r3, r4, r5)
            z3.M$d r4 = new z3.M$d
            r4.<init>()
            r12.f31661a = r4
            z3.M$b r4 = new z3.M$b
            r4.<init>()
            r12.f31662b = r4
            r12.f31663c = r0
            long r4 = (long) r10
            long r8 = C3.d0.N(r4)
            r12.f31664d = r8
            long r8 = (long) r2
            long r10 = C3.d0.N(r8)
            r12.f31665e = r10
            long r10 = C3.d0.N(r4)
            r12.f31666f = r10
            long r4 = C3.d0.N(r4)
            r12.f31667g = r4
            long r4 = C3.d0.N(r8)
            r12.f31668h = r4
            long r4 = C3.d0.N(r8)
            r12.f31669i = r4
            long r4 = (long) r7
            long r4 = C3.d0.N(r4)
            r12.f31670j = r4
            long r4 = C3.d0.N(r8)
            r12.f31671k = r4
            r0 = -1
            r12.l = r0
            r0 = 1
            r12.f31672m = r0
            long r2 = (long) r3
            long r2 = C3.d0.N(r2)
            r12.f31673n = r2
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r12.f31675p = r0
            Uf.G r0 = Uf.G.b(r1)
            r12.f31674o = r0
            r0 = -1
            r12.f31676q = r0
            return
    }

    public static void i(int r0, int r1, java.lang.String r2, java.lang.String r3) {
            if (r0 < r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            java.lang.String r1 = "%s cannot be less than %s"
            F3.m.r(r0, r1, r2, r3)
            return
    }

    @Override // androidx.media3.exoplayer.e
    public final boolean a(androidx.media3.exoplayer.e.a r10) {
            r9 = this;
            boolean r0 = r9.j(r10)
            long r1 = r10.f31981d
            float r3 = r10.f31982e
            long r1 = C3.d0.B(r1, r3)
            boolean r3 = r10.f31983f
            if (r3 == 0) goto L18
            if (r0 == 0) goto L15
            long r3 = r9.f31671k
            goto L1f
        L15:
            long r3 = r9.f31670j
            goto L1f
        L18:
            if (r0 == 0) goto L1d
            long r3 = r9.f31669i
            goto L1f
        L1d:
            long r3 = r9.f31668h
        L1f:
            long r5 = r10.f31984g
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 == 0) goto L31
            r7 = 2
            long r5 = r5 / r7
            long r3 = java.lang.Math.min(r5, r3)
        L31:
            r5 = 0
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 <= 0) goto L6e
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L6e
            r1 = 0
            if (r0 == 0) goto L41
            boolean r0 = r9.f31672m
            goto L42
        L41:
            r0 = r1
        L42:
            if (r0 != 0) goto L6d
            J3.R0 r10 = r10.f31978a
            java.util.concurrent.ConcurrentHashMap<J3.R0, androidx.media3.exoplayer.b$b> r0 = r9.f31675p
            java.lang.Object r0 = r0.get(r10)
            androidx.media3.exoplayer.b$b r0 = (androidx.media3.exoplayer.b.C0371b) r0
            r0.getClass()
            monitor-enter(r0)
            int r2 = r0.f31683d     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r0)
            V3.e r0 = r9.f31663c
            int r0 = r0.f23381b
            int r2 = r2 * r0
            java.util.concurrent.ConcurrentHashMap<J3.R0, androidx.media3.exoplayer.b$b> r9 = r9.f31675p
            java.lang.Object r9 = r9.get(r10)
            androidx.media3.exoplayer.b$b r9 = (androidx.media3.exoplayer.b.C0371b) r9
            r9.getClass()
            int r9 = r9.f31682c
            if (r2 < r9) goto L6d
            goto L6e
        L6a:
            r9 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6a
            throw r9
        L6d:
            return r1
        L6e:
            r9 = 1
            return r9
    }

    @Override // androidx.media3.exoplayer.e
    public final void b(J3.R0 r8) {
            r7 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            long r0 = r0.getId()
            long r2 = r7.f31676q
            r4 = -1
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L19
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L17
            goto L19
        L17:
            r2 = r6
            goto L1a
        L19:
            r2 = r5
        L1a:
            java.lang.String r3 = "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper)."
            F3.m.x(r3, r2)
            r7.f31676q = r0
            java.util.concurrent.ConcurrentHashMap<J3.R0, androidx.media3.exoplayer.b$b> r0 = r7.f31675p
            java.lang.Object r1 = r0.get(r8)
            androidx.media3.exoplayer.b$b r1 = (androidx.media3.exoplayer.b.C0371b) r1
            if (r1 != 0) goto L34
            androidx.media3.exoplayer.b$b r1 = new androidx.media3.exoplayer.b$b
            r1.<init>()
            r0.put(r8, r1)
            goto L39
        L34:
            int r2 = r1.f31680a
            int r2 = r2 + r5
            r1.f31680a = r2
        L39:
            java.lang.Object r0 = r0.get(r8)
            androidx.media3.exoplayer.b$b r0 = (androidx.media3.exoplayer.b.C0371b) r0
            r0.getClass()
            Uf.G<java.lang.String, java.lang.Integer> r1 = r7.f31674o
            java.lang.String r8 = r8.f7946a
            java.lang.Object r8 = r1.get(r8)
            java.lang.Integer r8 = (java.lang.Integer) r8
            r1 = -1
            if (r8 == 0) goto L5a
            int r2 = r8.intValue()
            if (r2 == r1) goto L5a
            int r7 = r8.intValue()
            goto L5c
        L5a:
            int r7 = r7.l
        L5c:
            if (r7 == r1) goto L5f
            goto L61
        L5f:
            r7 = 13107200(0xc80000, float:1.8367099E-38)
        L61:
            r0.f31682c = r7
            r0.f31681b = r6
            return
    }

    @Override // androidx.media3.exoplayer.e
    public final void c(J3.R0 r4) {
            r3 = this;
            java.util.concurrent.ConcurrentHashMap<J3.R0, androidx.media3.exoplayer.b$b> r0 = r3.f31675p
            java.lang.Object r1 = r0.get(r4)
            androidx.media3.exoplayer.b$b r1 = (androidx.media3.exoplayer.b.C0371b) r1
            if (r1 == 0) goto L18
            int r2 = r1.f31680a
            int r2 = r2 + (-1)
            r1.f31680a = r2
            if (r2 != 0) goto L18
            r0.remove(r4)
            r3.k()
        L18:
            return
    }

    @Override // androidx.media3.exoplayer.e
    public final void d(J3.R0 r4) {
            r3 = this;
            java.util.concurrent.ConcurrentHashMap<J3.R0, androidx.media3.exoplayer.b$b> r0 = r3.f31675p
            java.lang.Object r1 = r0.get(r4)
            androidx.media3.exoplayer.b$b r1 = (androidx.media3.exoplayer.b.C0371b) r1
            if (r1 == 0) goto L18
            int r2 = r1.f31680a
            int r2 = r2 + (-1)
            r1.f31680a = r2
            if (r2 != 0) goto L18
            r0.remove(r4)
            r3.k()
        L18:
            boolean r4 = r0.isEmpty()
            if (r4 == 0) goto L22
            r0 = -1
            r3.f31676q = r0
        L22:
            return
    }

    @Override // androidx.media3.exoplayer.e
    public final boolean e(androidx.media3.exoplayer.e.a r15) {
            r14 = this;
            J3.R0 r0 = r15.f31978a
            java.util.concurrent.ConcurrentHashMap<J3.R0, androidx.media3.exoplayer.b$b> r1 = r14.f31675p
            java.lang.Object r1 = r1.get(r0)
            androidx.media3.exoplayer.b$b r1 = (androidx.media3.exoplayer.b.C0371b) r1
            r1.getClass()
            java.util.concurrent.ConcurrentHashMap<J3.R0, androidx.media3.exoplayer.b$b> r2 = r14.f31675p
            java.lang.Object r2 = r2.get(r0)
            androidx.media3.exoplayer.b$b r2 = (androidx.media3.exoplayer.b.C0371b) r2
            r2.getClass()
            monitor-enter(r2)
            int r3 = r2.f31683d     // Catch: java.lang.Throwable -> L93
            monitor-exit(r2)
            V3.e r2 = r14.f31663c
            int r2 = r2.f23381b
            int r3 = r3 * r2
            java.util.concurrent.ConcurrentHashMap<J3.R0, androidx.media3.exoplayer.b$b> r2 = r14.f31675p
            java.lang.Object r2 = r2.get(r0)
            androidx.media3.exoplayer.b$b r2 = (androidx.media3.exoplayer.b.C0371b) r2
            r2.getClass()
            int r2 = r2.f31682c
            r4 = 0
            r5 = 1
            if (r3 < r2) goto L34
            r2 = r5
            goto L35
        L34:
            r2 = r4
        L35:
            J3.R0 r3 = J3.R0.f7945d
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L40
            r14 = r2 ^ 1
            return r14
        L40:
            boolean r0 = r14.j(r15)
            if (r0 == 0) goto L49
            long r6 = r14.f31665e
            goto L4b
        L49:
            long r6 = r14.f31664d
        L4b:
            if (r0 == 0) goto L50
            long r8 = r14.f31667g
            goto L52
        L50:
            long r8 = r14.f31666f
        L52:
            float r3 = r15.f31982e
            r10 = 1065353216(0x3f800000, float:1.0)
            int r10 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r10 <= 0) goto L62
            long r6 = C3.d0.y(r6, r3)
            long r6 = java.lang.Math.min(r6, r8)
        L62:
            r10 = 500000(0x7a120, double:2.47033E-318)
            long r6 = java.lang.Math.max(r6, r10)
            long r12 = r15.f31981d
            int r15 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r15 >= 0) goto L88
            if (r0 == 0) goto L74
            boolean r14 = r14.f31672m
            goto L75
        L74:
            r14 = r4
        L75:
            if (r14 != 0) goto L79
            if (r2 != 0) goto L7a
        L79:
            r4 = r5
        L7a:
            r1.f31681b = r4
            if (r4 != 0) goto L90
            int r14 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r14 >= 0) goto L90
            java.lang.String r14 = "Target buffer size reached with less than 500ms of buffered media data."
            C3.C1005x.g(r14)
            goto L90
        L88:
            int r14 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r14 >= 0) goto L8e
            if (r2 == 0) goto L90
        L8e:
            r1.f31681b = r4
        L90:
            boolean r14 = r1.f31681b
            return r14
        L93:
            r14 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L93
            throw r14
    }

    @Override // androidx.media3.exoplayer.e
    public final androidx.media3.exoplayer.b.a f(J3.R0 r2) {
            r1 = this;
            androidx.media3.exoplayer.b$a r0 = new androidx.media3.exoplayer.b$a
            r0.<init>(r1, r2)
            return r0
    }

    @Override // androidx.media3.exoplayer.e
    public final boolean g() {
            r1 = this;
            java.util.concurrent.ConcurrentHashMap<J3.R0, androidx.media3.exoplayer.b$b> r1 = r1.f31675p
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        La:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r1.next()
            androidx.media3.exoplayer.b$b r0 = (androidx.media3.exoplayer.b.C0371b) r0
            boolean r0 = r0.f31681b
            if (r0 == 0) goto La
            r1 = 0
            return r1
        L1c:
            r1 = 1
            return r1
    }

    @Override // androidx.media3.exoplayer.e
    public final long getBackBufferDurationUs() {
            r2 = this;
            long r0 = r2.f31673n
            return r0
    }

    @Override // androidx.media3.exoplayer.e
    public final void h(androidx.media3.exoplayer.e.a r9, U3.q[] r10) {
            r8 = this;
            J3.R0 r0 = r9.f31978a
            Uf.G<java.lang.String, java.lang.Integer> r1 = r8.f31674o
            java.lang.String r2 = r0.f7946a
            java.lang.Object r1 = r1.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            r2 = -1
            if (r1 == 0) goto L1a
            int r3 = r1.intValue()
            if (r3 == r2) goto L1a
            int r1 = r1.intValue()
            goto L1c
        L1a:
            int r1 = r8.l
        L1c:
            java.util.concurrent.ConcurrentHashMap<J3.R0, androidx.media3.exoplayer.b$b> r3 = r8.f31675p
            java.lang.Object r0 = r3.get(r0)
            androidx.media3.exoplayer.b$b r0 = (androidx.media3.exoplayer.b.C0371b) r0
            r0.getClass()
            if (r1 != r2) goto L65
            boolean r9 = r8.j(r9)
            int r1 = r10.length
            r2 = 0
            r3 = r2
            r4 = r3
        L31:
            r5 = 13107200(0xc80000, float:1.8367099E-38)
            if (r3 >= r1) goto L5f
            r6 = r10[r3]
            if (r6 == 0) goto L5c
            z3.N r6 = r6.getTrackGroup()
            int r6 = r6.f86552c
            r7 = 131072(0x20000, float:1.83671E-40)
            switch(r6) {
                case -2: goto L5a;
                case -1: goto L5b;
                case 0: goto L57;
                case 1: goto L5b;
                case 2: goto L4f;
                case 3: goto L4a;
                case 4: goto L4c;
                case 5: goto L4a;
                case 6: goto L4a;
                default: goto L44;
            }
        L44:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>()
            throw r8
        L4a:
            r5 = r7
            goto L5b
        L4c:
            r5 = 26214400(0x1900000, float:5.2897246E-38)
            goto L5b
        L4f:
            if (r9 == 0) goto L54
            r5 = 19660800(0x12c0000, float:3.159141E-38)
            goto L5b
        L54:
            r5 = 131072000(0x7d00000, float:3.1296362E-34)
            goto L5b
        L57:
            r5 = 144310272(0x89a0000, float:9.268538E-34)
            goto L5b
        L5a:
            r5 = r2
        L5b:
            int r4 = r4 + r5
        L5c:
            int r3 = r3 + 1
            goto L31
        L5f:
            r9 = 210239488(0xc880000, float:2.0954118E-31)
            int r1 = C3.d0.j(r4, r5, r9)
        L65:
            r0.f31682c = r1
            r8.k()
            return
    }

    public final boolean j(androidx.media3.exoplayer.e.a r4) {
            r3 = this;
            R3.v$b r0 = r4.f31980c
            java.lang.Object r0 = r0.f16825a
            z3.M$b r1 = r3.f31662b
            z3.M r4 = r4.f31979b
            z3.M$b r0 = r4.g(r0, r1)
            int r0 = r0.f86506c
            r1 = 0
            z3.M$d r3 = r3.f31661a
            z3.M$d r3 = r4.m(r0, r3, r1)
            z3.w r3 = r3.f86534c
            z3.w$g r3 = r3.f86990b
            if (r3 != 0) goto L1d
            goto L32
        L1d:
            android.net.Uri r3 = r3.f87082a
            java.lang.String r3 = r3.getScheme()
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L34
            Uf.l0 r4 = androidx.media3.exoplayer.b.f31660r
            boolean r3 = r4.contains(r3)
            if (r3 == 0) goto L32
            goto L34
        L32:
            r3 = 0
            return r3
        L34:
            r3 = 1
            return r3
    }

    public final void k() {
            r3 = this;
            java.util.concurrent.ConcurrentHashMap<J3.R0, androidx.media3.exoplayer.b$b> r0 = r3.f31675p
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 == 0) goto L1a
            V3.e r0 = r3.f31663c
            monitor-enter(r0)
            boolean r3 = r0.f23380a     // Catch: java.lang.Throwable -> L14
            if (r3 == 0) goto L16
            r0.c(r1)     // Catch: java.lang.Throwable -> L14
            goto L16
        L14:
            r3 = move-exception
            goto L18
        L16:
            monitor-exit(r0)
            return
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r3
        L1a:
            V3.e r0 = r3.f31663c
            java.util.concurrent.ConcurrentHashMap<J3.R0, androidx.media3.exoplayer.b$b> r3 = r3.f31675p
            java.util.Collection r3 = r3.values()
            java.util.Iterator r3 = r3.iterator()
        L26:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L36
            java.lang.Object r2 = r3.next()
            androidx.media3.exoplayer.b$b r2 = (androidx.media3.exoplayer.b.C0371b) r2
            int r2 = r2.f31682c
            int r1 = r1 + r2
            goto L26
        L36:
            r0.c(r1)
            return
    }

    @Override // androidx.media3.exoplayer.e
    public final boolean retainBackBufferFromKeyframe() {
            r0 = this;
            r0 = 0
            return r0
    }
}
