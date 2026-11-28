package N3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends androidx.media3.exoplayer.a {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final N3.b.a f12683U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final H3.f f12684V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final java.util.ArrayDeque<N3.f.a> f12685W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f12686X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f12687Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public N3.f.a f12688Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f12689a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f12690b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f12691c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f12692d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public p509z3.r f12693e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public N3.b f12694f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public H3.f f12695g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public androidx.media3.exoplayer.image.ImageOutput f12696h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public N3.d f12697i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public android.graphics.Bitmap f12698j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f12699k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public N3.f.b f12700l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public N3.f.b f12701m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f12702n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f12703o0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final N3.f.a f12704c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f12705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f12706b;

        static {
                N3.f$a r0 = new N3.f$a
                r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r0.<init>(r1, r1)
                N3.f.a.f12704c = r0
                return
        }

        public a(long r1, long r3) {
                r0 = this;
                r0.<init>()
                r0.f12705a = r1
                r0.f12706b = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f12708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.graphics.Bitmap f12709c;

        public b(int r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f12707a = r1
                r0.f12708b = r2
                return
        }
    }

    public f(N3.b.a r4) {
            r3 = this;
            r0 = 4
            r3.<init>(r0)
            r3.f12683U = r4
            androidx.media3.exoplayer.image.ImageOutput$a r4 = androidx.media3.exoplayer.image.ImageOutput.f32061a
            r3.f12696h0 = r4
            H3.f r4 = new H3.f
            r0 = 0
            r4.<init>(r0)
            r3.f12684V = r4
            N3.f$a r4 = N3.f.a.f12704c
            r3.f12688Z = r4
            java.util.ArrayDeque r4 = new java.util.ArrayDeque
            r4.<init>()
            r3.f12685W = r4
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.f12690b0 = r1
            r3.f12689a0 = r1
            r3.f12691c0 = r0
            r4 = 1
            r3.f12692d0 = r4
            return
    }

    public final boolean A(long r13) throws N3.c {
            r12 = this;
            boolean r0 = r12.f12699k0
            r1 = 0
            if (r0 == 0) goto Lb
            N3.f$b r0 = r12.f12700l0
            if (r0 == 0) goto Lb
            goto L151
        Lb:
            I3.b0 r0 = r12.f31650c
            r0.a()
            N3.b r2 = r12.f12694f0
            if (r2 == 0) goto L151
            int r3 = r12.f12691c0
            r4 = 3
            if (r3 == r4) goto L151
            boolean r3 = r12.f12686X
            if (r3 == 0) goto L1f
            goto L151
        L1f:
            H3.f r3 = r12.f12695g0
            if (r3 != 0) goto L2f
            java.lang.Object r2 = r2.dequeueInputBuffer()
            H3.f r2 = (H3.f) r2
            r12.f12695g0 = r2
            if (r2 != 0) goto L2f
            goto L151
        L2f:
            int r2 = r12.f12691c0
            r3 = 2
            r5 = 0
            r6 = 4
            if (r2 != r3) goto L4e
            H3.f r13 = r12.f12695g0
            r13.getClass()
            H3.f r13 = r12.f12695g0
            r13.f6053a = r6
            N3.b r13 = r12.f12694f0
            r13.getClass()
            H3.f r14 = r12.f12695g0
            r13.i(r14)
            r12.f12695g0 = r5
            r12.f12691c0 = r4
            return r1
        L4e:
            H3.f r2 = r12.f12695g0
            int r2 = r12.y(r0, r2, r1)
            r4 = -5
            r7 = 1
            if (r2 == r4) goto L143
            r0 = -4
            if (r2 == r0) goto L66
            r12 = -3
            if (r2 != r12) goto L60
            goto L151
        L60:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>()
            throw r12
        L66:
            H3.f r0 = r12.f12695g0
            r0.p()
            H3.f r0 = r12.f12695g0
            java.nio.ByteBuffer r0 = r0.f6068d
            if (r0 == 0) goto L77
            int r0 = r0.remaining()
            if (r0 > 0) goto L82
        L77:
            H3.f r0 = r12.f12695g0
            r0.getClass()
            boolean r0 = r0.e(r6)
            if (r0 == 0) goto L84
        L82:
            r0 = r7
            goto L85
        L84:
            r0 = r1
        L85:
            if (r0 == 0) goto L9f
            H3.f r2 = r12.f12695g0
            r2.getClass()
            z3.r r3 = r12.f12693e0
            r2.f6066b = r3
            N3.b r2 = r12.f12694f0
            r2.getClass()
            H3.f r3 = r12.f12695g0
            r3.getClass()
            r2.i(r3)
            r12.f12702n0 = r1
        L9f:
            H3.f r2 = r12.f12695g0
            r2.getClass()
            boolean r3 = r2.e(r6)
            if (r3 == 0) goto Lae
            r12.f12699k0 = r7
            goto L113
        Lae:
            N3.f$b r3 = new N3.f$b
            int r4 = r12.f12702n0
            long r8 = r2.f6070f
            r3.<init>(r4, r8)
            r12.f12701m0 = r3
            int r2 = r4 + 1
            r12.f12702n0 = r2
            boolean r2 = r12.f12699k0
            if (r2 != 0) goto L10d
            r2 = 30000(0x7530, double:1.4822E-319)
            long r10 = r8 - r2
            int r10 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r10 > 0) goto Ld0
            long r2 = r2 + r8
            int r2 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r2 > 0) goto Ld0
            r2 = r7
            goto Ld1
        Ld0:
            r2 = r1
        Ld1:
            N3.f$b r3 = r12.f12700l0
            if (r3 == 0) goto Le1
            long r10 = r3.f12708b
            int r3 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r3 > 0) goto Le1
            int r13 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r13 >= 0) goto Le1
            r13 = r7
            goto Le2
        Le1:
            r13 = r1
        Le2:
            z3.r r14 = r12.f12693e0
            r14.getClass()
            int r14 = r14.f86892N
            r3 = -1
            if (r14 == r3) goto Lfb
            z3.r r14 = r12.f12693e0
            int r8 = r14.f86893O
            if (r8 == r3) goto Lfb
            int r14 = r14.f86892N
            int r8 = r8 * r14
            int r8 = r8 - r7
            if (r4 != r8) goto Lf9
            goto Lfb
        Lf9:
            r14 = r1
            goto Lfc
        Lfb:
            r14 = r7
        Lfc:
            if (r2 != 0) goto L105
            if (r13 != 0) goto L105
            if (r14 == 0) goto L103
            goto L105
        L103:
            r14 = r1
            goto L106
        L105:
            r14 = r7
        L106:
            r12.f12699k0 = r14
            if (r13 == 0) goto L10d
            if (r2 != 0) goto L10d
            goto L113
        L10d:
            N3.f$b r13 = r12.f12701m0
            r12.f12700l0 = r13
            r12.f12701m0 = r5
        L113:
            H3.f r13 = r12.f12695g0
            r13.getClass()
            boolean r13 = r13.e(r6)
            if (r13 == 0) goto L123
            r12.f12686X = r7
            r12.f12695g0 = r5
            return r1
        L123:
            long r13 = r12.f12690b0
            H3.f r1 = r12.f12695g0
            r1.getClass()
            long r1 = r1.f6070f
            long r13 = java.lang.Math.max(r13, r1)
            r12.f12690b0 = r13
            if (r0 == 0) goto L137
            r12.f12695g0 = r5
            goto L13f
        L137:
            H3.f r13 = r12.f12695g0
            r13.getClass()
            r13.g()
        L13f:
            boolean r12 = r12.f12699k0
            r12 = r12 ^ r7
            return r12
        L143:
            java.lang.Object r13 = r0.f7018b
            z3.r r13 = (p509z3.r) r13
            r13.getClass()
            r12.f12693e0 = r13
            r12.f12703o0 = r7
            r12.f12691c0 = r3
            return r7
        L151:
            return r1
    }

    public final void B() throws I3.C1290k {
            r4 = this;
            boolean r0 = r4.f12703o0
            if (r0 != 0) goto L5
            return
        L5:
            z3.r r0 = r4.f12693e0
            r0.getClass()
            N3.b$a r1 = r4.f12683U
            int r0 = r1.a(r0)
            r2 = 4
            r3 = 0
            int r2 = androidx.media3.exoplayer.k.e(r2, r3, r3, r3)
            if (r0 == r2) goto L30
            r2 = 3
            int r2 = androidx.media3.exoplayer.k.e(r2, r3, r3, r3)
            if (r0 != r2) goto L20
            goto L30
        L20:
            N3.c r0 = new N3.c
            java.lang.String r1 = "Provided decoder factory can't create decoder for format."
            r0.<init>(r1)
            z3.r r1 = r4.f12693e0
            r2 = 4005(0xfa5, float:5.612E-42)
            I3.k r4 = r4.o(r0, r1, r3, r2)
            throw r4
        L30:
            N3.b r0 = r4.f12694f0
            if (r0 == 0) goto L37
            r0.release()
        L37:
            N3.b r0 = new N3.b
            android.content.Context r1 = r1.f12681a
            r0.<init>(r1)
            r4.f12694f0 = r0
            r4.f12703o0 = r3
            return
    }

    public final void C() {
            r3 = this;
            r0 = 0
            r3.f12695g0 = r0
            r1 = 0
            r3.f12691c0 = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.f12690b0 = r1
            N3.b r1 = r3.f12694f0
            if (r1 == 0) goto L16
            r1.release()
            r3.f12694f0 = r0
        L16:
            return
    }

    @Override // androidx.media3.exoplayer.k
    public final int a(p509z3.r r1) {
            r0 = this;
            N3.b$a r0 = r0.f12683U
            int r0 = r0.a(r1)
            return r0
    }

    @Override // androidx.media3.exoplayer.j, androidx.media3.exoplayer.k
    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = "ImageRenderer"
            return r0
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.i.b
    public final void handleMessage(int r2, java.lang.Object r3) throws I3.C1290k {
            r1 = this;
            r0 = 15
            if (r2 == r0) goto Le
            r0 = 23
            if (r2 == r0) goto L9
            return
        L9:
            N3.d r3 = (N3.d) r3
            r1.f12697i0 = r3
            return
        Le:
            boolean r2 = r3 instanceof androidx.media3.exoplayer.image.ImageOutput
            if (r2 == 0) goto L15
            androidx.media3.exoplayer.image.ImageOutput r3 = (androidx.media3.exoplayer.image.ImageOutput) r3
            goto L16
        L15:
            r3 = 0
        L16:
            if (r3 != 0) goto L1a
            androidx.media3.exoplayer.image.ImageOutput$a r3 = androidx.media3.exoplayer.image.ImageOutput.f32061a
        L1a:
            r1.f12696h0 = r3
            return
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.j
    public final boolean isEnded() {
            r0 = this;
            boolean r0 = r0.f12687Y
            return r0
    }

    @Override // androidx.media3.exoplayer.j
    public final boolean isReady() {
            r2 = this;
            int r0 = r2.f12692d0
            r1 = 3
            if (r0 == r1) goto Le
            if (r0 != 0) goto Lc
            boolean r2 = r2.f12699k0
            if (r2 == 0) goto Lc
            goto Le
        Lc:
            r2 = 0
            return r2
        Le:
            r2 = 1
            return r2
    }

    @Override // androidx.media3.exoplayer.a
    public final void p() {
            r1 = this;
            r0 = 0
            r1.f12693e0 = r0
            N3.f$a r0 = N3.f.a.f12704c
            r1.f12688Z = r0
            java.util.ArrayDeque<N3.f$a> r0 = r1.f12685W
            r0.clear()
            r1.C()
            androidx.media3.exoplayer.image.ImageOutput r1 = r1.f12696h0
            r1.getClass()
            return
    }

    @Override // androidx.media3.exoplayer.a
    public final void q(boolean r1, boolean r2) throws I3.C1290k {
            r0 = this;
            r0.f12692d0 = r2
            return
    }

    @Override // androidx.media3.exoplayer.a
    public final void r(long r1, boolean r3, boolean r4) throws I3.C1290k {
            r0 = this;
            r1 = 1
            int r2 = r0.f12692d0
            int r1 = java.lang.Math.min(r2, r1)
            r0.f12692d0 = r1
            r1 = 0
            r0.f12687Y = r1
            r0.f12686X = r1
            r2 = 0
            r0.f12698j0 = r2
            r0.f12700l0 = r2
            r0.f12701m0 = r2
            r0.f12699k0 = r1
            r0.f12695g0 = r2
            N3.b r1 = r0.f12694f0
            if (r1 == 0) goto L20
            r1.flush()
        L20:
            java.util.ArrayDeque<N3.f$a> r0 = r0.f12685W
            r0.clear()
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final void render(long r4, long r6) throws I3.C1290k {
            r3 = this;
            boolean r6 = r3.f12687Y
            if (r6 == 0) goto L5
            goto L37
        L5:
            z3.r r6 = r3.f12693e0
            if (r6 != 0) goto L38
            I3.b0 r6 = r3.f31650c
            r6.a()
            H3.f r7 = r3.f12684V
            r7.g()
            r0 = 2
            int r0 = r3.y(r6, r7, r0)
            r1 = -5
            r2 = 1
            if (r0 != r1) goto L28
            java.lang.Object r6 = r6.f7018b
            z3.r r6 = (p509z3.r) r6
            r6.getClass()
            r3.f12693e0 = r6
            r3.f12703o0 = r2
            goto L38
        L28:
            r4 = -4
            if (r0 != r4) goto L37
            r4 = 4
            boolean r4 = r7.e(r4)
            F3.m.y(r4)
            r3.f12686X = r2
            r3.f12687Y = r2
        L37:
            return
        L38:
            N3.b r6 = r3.f12694f0
            if (r6 != 0) goto L3f
            r3.B()
        L3f:
            java.lang.String r6 = "drainAndFeedDecoder"
            android.os.Trace.beginSection(r6)     // Catch: N3.c -> L56
        L44:
            boolean r6 = r3.z(r4)     // Catch: N3.c -> L56
            if (r6 == 0) goto L4b
            goto L44
        L4b:
            boolean r6 = r3.A(r4)     // Catch: N3.c -> L56
            if (r6 == 0) goto L52
            goto L4b
        L52:
            android.os.Trace.endSection()     // Catch: N3.c -> L56
            return
        L56:
            r4 = move-exception
            r5 = 0
            r6 = 4003(0xfa3, float:5.61E-42)
            r7 = 0
            I3.k r3 = r3.o(r4, r5, r7, r6)
            throw r3
    }

    @Override // androidx.media3.exoplayer.a
    public final void s() {
            r0 = this;
            r0.C()
            return
    }

    @Override // androidx.media3.exoplayer.a
    public final void t() {
            r2 = this;
            r2.C()
            r0 = 1
            int r1 = r2.f12692d0
            int r0 = java.lang.Math.min(r1, r0)
            r2.f12692d0 = r0
            return
    }

    @Override // androidx.media3.exoplayer.a
    public final void w(p509z3.r[] r5, long r6, long r8, R3.InterfaceC1871v.b r10) throws I3.C1290k {
            r4 = this;
            N3.f$a r5 = r4.f12688Z
            long r5 = r5.f12706b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 == 0) goto L31
            java.util.ArrayDeque<N3.f$a> r5 = r4.f12685W
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L26
            long r6 = r4.f12690b0
            int r10 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r10 == 0) goto L31
            long r2 = r4.f12689a0
            int r10 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r10 == 0) goto L26
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 < 0) goto L26
            goto L31
        L26:
            N3.f$a r6 = new N3.f$a
            long r0 = r4.f12690b0
            r6.<init>(r0, r8)
            r5.add(r6)
            return
        L31:
            N3.f$a r5 = new N3.f$a
            r5.<init>(r0, r8)
            r4.f12688Z = r5
            return
    }

    public final boolean z(long r13) throws N3.c, I3.C1290k {
            r12 = this;
            android.graphics.Bitmap r0 = r12.f12698j0
            r1 = 0
            if (r0 == 0) goto Lb
            N3.f$b r2 = r12.f12700l0
            if (r2 != 0) goto Lb
            goto L15d
        Lb:
            int r2 = r12.f12692d0
            r3 = 2
            if (r2 != 0) goto L16
            int r2 = r12.f31655h
            if (r2 == r3) goto L16
            goto L15d
        L16:
            java.util.ArrayDeque<N3.f$a> r2 = r12.f12685W
            r4 = 3
            r5 = 1
            if (r0 != 0) goto L5e
            N3.b r0 = r12.f12694f0
            r0.getClass()
            N3.b r0 = r12.f12694f0
            H3.g r0 = r0.h()
            N3.e r0 = (N3.e) r0
            if (r0 != 0) goto L2d
            goto L15d
        L2d:
            r6 = 4
            boolean r6 = r0.e(r6)
            if (r6 == 0) goto L50
            int r13 = r12.f12691c0
            if (r13 != r4) goto L44
            r12.C()
            z3.r r13 = r12.f12693e0
            r13.getClass()
            r12.B()
            return r1
        L44:
            r0.n()
            boolean r13 = r2.isEmpty()
            if (r13 == 0) goto L15d
            r12.f12687Y = r5
            return r1
        L50:
            android.graphics.Bitmap r6 = r0.f12682d
            java.lang.String r7 = "Non-EOS buffer came back from the decoder without bitmap."
            F3.m.u(r6, r7)
            android.graphics.Bitmap r6 = r0.f12682d
            r12.f12698j0 = r6
            r0.n()
        L5e:
            boolean r0 = r12.f12699k0
            if (r0 == 0) goto L15d
            android.graphics.Bitmap r0 = r12.f12698j0
            if (r0 == 0) goto L15d
            N3.f$b r0 = r12.f12700l0
            if (r0 == 0) goto L15d
            z3.r r0 = r12.f12693e0
            r0.getClass()
            z3.r r0 = r12.f12693e0
            int r6 = r0.f86892N
            int r0 = r0.f86893O
            if (r6 != r5) goto L79
            if (r0 == r5) goto L80
        L79:
            r7 = -1
            if (r6 == r7) goto L80
            if (r0 == r7) goto L80
            r0 = r5
            goto L81
        L80:
            r0 = r1
        L81:
            N3.f$b r6 = r12.f12700l0
            android.graphics.Bitmap r7 = r6.f12709c
            if (r7 == 0) goto L88
            goto Lc4
        L88:
            if (r0 == 0) goto Lbd
            android.graphics.Bitmap r7 = r12.f12698j0
            r7.getClass()
            android.graphics.Bitmap r7 = r12.f12698j0
            int r7 = r7.getWidth()
            z3.r r8 = r12.f12693e0
            r8.getClass()
            int r8 = r8.f86892N
            int r7 = r7 / r8
            android.graphics.Bitmap r8 = r12.f12698j0
            int r8 = r8.getHeight()
            z3.r r9 = r12.f12693e0
            r9.getClass()
            int r9 = r9.f86893O
            int r8 = r8 / r9
            z3.r r9 = r12.f12693e0
            int r9 = r9.f86892N
            int r10 = r6.f12707a
            int r11 = r10 % r9
            int r11 = r11 * r7
            int r10 = r10 / r9
            int r10 = r10 * r8
            android.graphics.Bitmap r9 = r12.f12698j0
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r9, r11, r10, r7, r8)
            goto Lc2
        Lbd:
            android.graphics.Bitmap r7 = r12.f12698j0
            r7.getClass()
        Lc2:
            r6.f12709c = r7
        Lc4:
            N3.f$b r6 = r12.f12700l0
            android.graphics.Bitmap r6 = r6.f12709c
            r6.getClass()
            N3.f$b r7 = r12.f12700l0
            long r7 = r7.f12708b
            long r13 = r7 - r13
            int r9 = r12.f31655h
            if (r9 != r3) goto Ld7
            r3 = r5
            goto Ld8
        Ld7:
            r3 = r1
        Ld8:
            int r9 = r12.f12692d0
            if (r9 == 0) goto Le9
            if (r9 == r5) goto Le8
            if (r9 != r4) goto Le2
            r3 = r1
            goto Le9
        Le2:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>()
            throw r12
        Le8:
            r3 = r5
        Le9:
            if (r3 != 0) goto Lf4
            r9 = 30000(0x7530, double:1.4822E-319)
            int r13 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r13 >= 0) goto Lf2
            goto Lf4
        Lf2:
            r13 = r1
            goto L10f
        Lf4:
            N3.d r13 = r12.f12697i0
            if (r13 == 0) goto L104
            N3.f$a r14 = r12.f12688Z
            long r9 = r14.f12706b
            z3.r r14 = r12.f12693e0
            r14.getClass()
            r13.a()
        L104:
            androidx.media3.exoplayer.image.ImageOutput r13 = r12.f12696h0
            N3.f$a r14 = r12.f12688Z
            long r9 = r14.f12706b
            long r7 = r7 - r9
            r13.onImageAvailable(r7, r6)
            r13 = r5
        L10f:
            if (r13 != 0) goto L112
            goto L15d
        L112:
            N3.f$b r13 = r12.f12700l0
            r13.getClass()
            long r13 = r13.f12708b
            r12.f12689a0 = r13
        L11b:
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L136
            java.lang.Object r1 = r2.peek()
            N3.f$a r1 = (N3.f.a) r1
            long r6 = r1.f12705a
            int r1 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r1 < 0) goto L136
            java.lang.Object r1 = r2.removeFirst()
            N3.f$a r1 = (N3.f.a) r1
            r12.f12688Z = r1
            goto L11b
        L136:
            r12.f12692d0 = r4
            r13 = 0
            if (r0 == 0) goto L154
            N3.f$b r14 = r12.f12700l0
            r14.getClass()
            z3.r r0 = r12.f12693e0
            r0.getClass()
            z3.r r1 = r12.f12693e0
            r1.getClass()
            int r1 = r1.f86892N
            int r0 = r0.f86893O
            int r0 = r0 * r1
            int r0 = r0 - r5
            int r14 = r14.f12707a
            if (r14 != r0) goto L156
        L154:
            r12.f12698j0 = r13
        L156:
            N3.f$b r14 = r12.f12701m0
            r12.f12700l0 = r14
            r12.f12701m0 = r13
            return r5
        L15d:
            return r1
    }
}
