package K3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends O3.u implements I3.c0 {

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public final android.content.Context f10269k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public final K3.C1614q f10270l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public final K3.M f10271m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public final O3.n f10272n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public int f10273o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public boolean f10274p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public p509z3.r f10275q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public p509z3.r f10276r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public long f10277s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public boolean f10278t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public boolean f10279u1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public boolean f10280v1;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public boolean f10281w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public int f10282x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public boolean f10283y1;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public long f10284z1;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ K3.Q f10285a;

        public a(K3.Q r1) {
                r0 = this;
                r0.<init>()
                r0.f10285a = r1
                return
        }

        public final void a(java.lang.Exception r4) {
                r3 = this;
                java.lang.String r0 = "Audio sink error"
                C3.C1005x.e(r0, r4)
                K3.Q r3 = r3.f10285a
                K3.q r3 = r3.f10270l1
                android.os.Handler r0 = r3.f10418a
                if (r0 == 0) goto L16
                K3.o r1 = new K3.o
                r2 = 0
                r1.<init>(r3, r2, r4)
                r0.post(r1)
            L16:
                return
        }
    }

    public Q(android.content.Context r5, O3.o.b r6, android.os.Handler r7, androidx.media3.exoplayer.c.b r8, K3.M r9) {
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 35
            if (r0 < r1) goto Lc
            O3.n r0 = new O3.n
            r0.<init>()
            goto Ld
        Lc:
            r0 = 0
        Ld:
            android.content.Context r1 = r5.getApplicationContext()
            r2 = 1
            r3 = 1194083328(0x472c4400, float:44100.0)
            r4.<init>(r1, r2, r6, r3)
            android.content.Context r5 = r5.getApplicationContext()
            r4.f10269k1 = r5
            r4.f10271m1 = r9
            r4.f10272n1 = r0
            r5 = -1000(0xfffffffffffffc18, float:NaN)
            r4.f10282x1 = r5
            K3.q r5 = new K3.q
            r5.<init>(r7, r8)
            r4.f10270l1 = r5
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4.f10284z1 = r5
            return
    }

    public final int A0(p509z3.r r2) {
            r1 = this;
            K3.M r1 = r1.f10271m1
            boolean r0 = r1.f10213X
            if (r0 == 0) goto L9
            K3.g r1 = K3.C1604g.f10342d
            goto L28
        L9:
            K3.i r0 = r1.f10234r
            K3.i$b r1 = r1.g(r2)
            K3.i$c r1 = r0.a(r1)
            K3.g$a r2 = new K3.g$a
            r2.<init>()
            boolean r0 = r1.f10367a
            r2.f10346a = r0
            boolean r0 = r1.f10368b
            r2.f10347b = r0
            boolean r1 = r1.f10369c
            r2.f10348c = r1
            K3.g r1 = r2.a()
        L28:
            boolean r2 = r1.f10343a
            if (r2 != 0) goto L2e
            r1 = 0
            return r1
        L2e:
            boolean r2 = r1.f10344b
            if (r2 == 0) goto L35
            r2 = 1536(0x600, float:2.152E-42)
            goto L37
        L35:
            r2 = 512(0x200, float:7.17E-43)
        L37:
            boolean r1 = r1.f10345c
            if (r1 == 0) goto L3e
            r1 = r2 | 2048(0x800, float:2.87E-42)
            return r1
        L3e:
            return r2
    }

    @Override // O3.u
    public final I3.C1285f B(O3.r r10, p509z3.r r11, p509z3.r r12, boolean r13) {
            r9 = this;
            I3.f r13 = r10.b(r11, r12)
            androidx.media3.exoplayer.drm.f r0 = r9.f14552j0
            r1 = 0
            if (r0 != 0) goto L11
            boolean r0 = r9.v0(r12)
            if (r0 == 0) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = r1
        L12:
            int r2 = r13.f7060e
            if (r0 == 0) goto L1a
            r0 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 | r0
        L1a:
            java.lang.String r0 = "OMX.google.raw.decoder"
            java.lang.String r3 = r10.f14487a
            r0.equals(r3)
            int r9 = r9.f10273o1
            int r0 = r12.f86916p
            if (r0 <= r9) goto L29
            r2 = r2 | 64
        L29:
            r8 = r2
            I3.f r3 = new I3.f
            if (r8 == 0) goto L30
        L2e:
            r7 = r1
            goto L33
        L30:
            int r1 = r13.f7059d
            goto L2e
        L33:
            java.lang.String r4 = r10.f14487a
            r5 = r11
            r6 = r12
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
    }

    public final void B0() {
            r17 = this;
            r0 = r17
            r0.isEnded()
            K3.M r1 = r0.f10271m1
            boolean r2 = r1.n()
            r3 = -9223372036854775808
            if (r2 == 0) goto L108
            boolean r2 = r1.f10195F
            if (r2 == 0) goto L15
            goto L108
        L15:
            K3.h r2 = r1.f10236t
            long r5 = r2.getPositionUs()
            K3.M$d r2 = r1.f10232p
            long r7 = r1.j()
            K3.i$f r2 = r2.f10256e
            int r2 = r2.f10376b
            long r7 = C3.d0.T(r2, r7)
            long r5 = java.lang.Math.min(r5, r7)
        L2d:
            java.util.ArrayDeque<K3.M$f> r2 = r1.f10225h
            boolean r7 = r2.isEmpty()
            if (r7 != 0) goto L4a
            java.lang.Object r7 = r2.getFirst()
            K3.M$f r7 = (K3.M.f) r7
            long r7 = r7.f10263c
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 < 0) goto L4a
            java.lang.Object r2 = r2.remove()
            K3.M$f r2 = (K3.M.f) r2
            r1.w = r2
            goto L2d
        L4a:
            K3.M$f r7 = r1.w
            long r8 = r7.f10263c
            long r10 = r5 - r8
            z3.E r5 = r7.f10261a
            float r5 = r5.f86454a
            long r5 = C3.d0.y(r10, r5)
            boolean r2 = r2.isEmpty()
            K3.M$e r7 = r1.f10218b
            if (r2 == 0) goto Lb5
            A3.o r2 = r7.f10260c
            boolean r8 = r2.isActive()
            if (r8 == 0) goto Lac
            long r8 = r2.f259n
            r12 = 1024(0x400, double:5.06E-321)
            int r8 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r8 < 0) goto La6
            long r8 = r2.f258m
            A3.n r12 = r2.f256j
            r12.getClass()
            int r13 = r12.f225j
            int r14 = r12.f217b
            int r13 = r13 * r14
            A3.n$b<?> r12 = r12.f224i
            int r12 = r12.q()
            int r12 = r12 * r13
            long r12 = (long) r12
            long r12 = r8 - r12
            A3.l$a r8 = r2.f254h
            int r8 = r8.f203a
            A3.l$a r9 = r2.f253g
            int r9 = r9.f203a
            if (r8 != r9) goto L99
            long r14 = r2.f259n
            java.math.RoundingMode r16 = java.math.RoundingMode.DOWN
            long r10 = C3.d0.V(r10, r12, r14, r16)
            goto Lac
        L99:
            long r14 = (long) r8
            long r12 = r12 * r14
            long r14 = r2.f259n
            long r8 = (long) r9
            long r14 = r14 * r8
            java.math.RoundingMode r16 = java.math.RoundingMode.DOWN
            long r10 = C3.d0.V(r10, r12, r14, r16)
            goto Lac
        La6:
            float r2 = r2.f249c
            double r8 = (double) r2
            double r10 = (double) r10
            double r8 = r8 * r10
            long r10 = (long) r8
        Lac:
            K3.M$f r2 = r1.w
            long r8 = r2.f10262b
            long r8 = r8 + r10
            long r10 = r10 - r5
            r2.f10264d = r10
            goto Lbd
        Lb5:
            K3.M$f r2 = r1.w
            long r8 = r2.f10262b
            long r8 = r8 + r5
            long r5 = r2.f10264d
            long r8 = r8 + r5
        Lbd:
            K3.T r2 = r7.f10259b
            long r5 = r2.f10298q
            K3.M$d r2 = r1.f10232p
            K3.i$f r2 = r2.f10256e
            int r2 = r2.f10376b
            long r10 = C3.d0.T(r2, r5)
            long r10 = r10 + r8
            long r7 = r1.f10215Z
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 <= 0) goto L109
            K3.M$d r2 = r1.f10232p
            long r7 = r5 - r7
            K3.i$f r2 = r2.f10256e
            int r2 = r2.f10376b
            long r7 = C3.d0.T(r2, r7)
            r1.f10215Z = r5
            long r5 = r1.f10217a0
            long r5 = r5 + r7
            r1.f10217a0 = r5
            android.os.Handler r2 = r1.f10219b0
            if (r2 != 0) goto Lf4
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r5 = android.os.Looper.myLooper()
            r2.<init>(r5)
            r1.f10219b0 = r2
        Lf4:
            android.os.Handler r2 = r1.f10219b0
            r5 = 0
            r2.removeCallbacksAndMessages(r5)
            android.os.Handler r2 = r1.f10219b0
            K3.L r5 = new K3.L
            r6 = 0
            r5.<init>(r1, r6)
            r6 = 100
            r2.postDelayed(r5, r6)
            goto L109
        L108:
            r10 = r3
        L109:
            int r1 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r1 == 0) goto L11d
            boolean r1 = r0.f10278t1
            if (r1 == 0) goto L112
            goto L118
        L112:
            long r1 = r0.f10277s1
            long r10 = java.lang.Math.max(r1, r10)
        L118:
            r0.f10277s1 = r10
            r1 = 0
            r0.f10278t1 = r1
        L11d:
            return
    }

    @Override // O3.u
    public final float L(float r4, p509z3.r r5, p509z3.r[] r6) {
            r3 = this;
            int r3 = r6.length
            r5 = -1
            r0 = 0
            r1 = r5
        L4:
            if (r0 >= r3) goto L13
            r2 = r6[r0]
            int r2 = r2.f86886H
            if (r2 == r5) goto L10
            int r1 = java.lang.Math.max(r1, r2)
        L10:
            int r0 = r0 + 1
            goto L4
        L13:
            if (r1 != r5) goto L18
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            return r3
        L18:
            float r3 = (float) r1
            float r3 = r3 * r4
            return r3
    }

    @Override // O3.u
    public final java.util.ArrayList M(I.W r4, p509z3.r r5, boolean r6) throws O3.y.b {
            r3 = this;
            java.lang.String r0 = r5.f86915o
            if (r0 != 0) goto L7
            Uf.l0 r4 = Uf.l0.f22820e
            goto L2f
        L7:
            K3.M r0 = r3.f10271m1
            int r0 = r0.h(r5)
            r1 = 0
            if (r0 == 0) goto L2b
            java.lang.String r0 = "audio/raw"
            java.util.List r0 = O3.y.e(r0, r1, r1)
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L1e
            r0 = 0
            goto L24
        L1e:
            java.lang.Object r0 = r0.get(r1)
            O3.r r0 = (O3.r) r0
        L24:
            if (r0 == 0) goto L2b
            Uf.l0 r4 = Uf.E.E(r0)
            goto L2f
        L2b:
            Uf.l0 r4 = O3.y.g(r4, r5, r6, r1)
        L2f:
            java.util.HashMap<O3.y$a, java.util.List<O3.r>> r6 = O3.y.f14585a
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r4)
            O3.w r4 = new O3.w
            android.content.Context r3 = r3.f10269k1
            r4.<init>(r3, r5)
            O3.x r3 = new O3.x
            r3.<init>(r4)
            java.util.Collections.sort(r6, r3)
            return r6
    }

    @Override // O3.u
    public final long N(long r18, long r20, boolean r22) {
            r17 = this;
            r0 = r17
            K3.M r1 = r0.f10271m1
            boolean r2 = r1.l()
            r3 = 0
            r4 = 1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r2 == 0) goto L19
            long r7 = r0.f10284z1
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 == 0) goto L19
            r2 = r4
            goto L1a
        L19:
            r2 = r3
        L1a:
            boolean r7 = r0.f10283y1
            r8 = 10000(0x2710, double:4.9407E-320)
            if (r7 != 0) goto L2a
            if (r2 != 0) goto L26
            boolean r0 = r0.f14525V0
            if (r0 == 0) goto L95
        L26:
            r0 = 1000000(0xf4240, double:4.940656E-318)
            return r0
        L2a:
            boolean r7 = r1.n()
            if (r7 != 0) goto L32
            r3 = r5
            goto L6e
        L32:
            K3.M$d r7 = r1.f10232p
            boolean r7 = K3.M.d.a(r7)
            if (r7 == 0) goto L4b
            K3.M$d r3 = r1.f10232p
            K3.h r4 = r1.f10236t
            long r10 = r4.i()
            K3.i$f r3 = r3.f10256e
            int r3 = r3.f10376b
            long r3 = C3.d0.T(r3, r10)
            goto L6e
        L4b:
            K3.h r7 = r1.f10236t
            long r10 = r7.i()
            K3.M$d r7 = r1.f10232p
            K3.i$f r7 = r7.f10256e
            int r7 = r7.f10375a
            int r7 = Z3.q.b(r7)
            r12 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            if (r7 == r12) goto L61
            r3 = r4
        L61:
            F3.m.y(r3)
            long r14 = (long) r7
            java.math.RoundingMode r16 = java.math.RoundingMode.DOWN
            r12 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = C3.d0.V(r10, r12, r14, r16)
        L6e:
            boolean r7 = r0.f10281w1
            if (r7 == 0) goto L95
            if (r2 == 0) goto L95
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 != 0) goto L79
            goto L95
        L79:
            long r5 = r0.f10284z1
            long r5 = r5 - r18
            long r2 = java.lang.Math.min(r3, r5)
            float r0 = (float) r2
            z3.E r1 = r1.f10239x
            if (r1 == 0) goto L89
            float r1 = r1.f86454a
            goto L8b
        L89:
            r1 = 1065353216(0x3f800000, float:1.0)
        L8b:
            float r0 = r0 / r1
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            long r0 = (long) r0
            long r0 = java.lang.Math.max(r8, r0)
            return r0
        L95:
            return r8
    }

    @Override // O3.u
    public final O3.o.a P(O3.r r17, p509z3.r r18, android.media.MediaCrypto r19, float r20) {
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r18
            r2 = r20
            r4 = 1
            z3.r[] r5 = r0.f31657k
            r5.getClass()
            java.lang.String r6 = "OMX.google.raw.decoder"
            java.lang.String r7 = r1.f14487a
            r6.equals(r7)
            int r8 = r3.f86916p
            int r9 = r5.length
            r10 = 0
            if (r9 != r4) goto L1c
            goto L35
        L1c:
            int r9 = r5.length
            r11 = r10
        L1e:
            if (r11 >= r9) goto L35
            r12 = r5[r11]
            I3.f r13 = r1.b(r3, r12)
            int r13 = r13.f7059d
            if (r13 == 0) goto L33
            r6.equals(r7)
            int r12 = r12.f86916p
            int r8 = java.lang.Math.max(r8, r12)
        L33:
            int r11 = r11 + r4
            goto L1e
        L35:
            r0.f10273o1 = r8
            java.lang.String r5 = "OMX.google.opus.decoder"
            boolean r5 = r7.equals(r5)
            if (r5 != 0) goto L59
            java.lang.String r5 = "c2.android.opus.decoder"
            boolean r5 = r7.equals(r5)
            if (r5 != 0) goto L59
            java.lang.String r5 = "OMX.google.vorbis.decoder"
            boolean r5 = r7.equals(r5)
            if (r5 != 0) goto L59
            java.lang.String r5 = "c2.android.vorbis.decoder"
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L58
            goto L59
        L58:
            r4 = r10
        L59:
            r0.f10274p1 = r4
            int r4 = r0.f10273o1
            android.media.MediaFormat r5 = new android.media.MediaFormat
            r5.<init>()
            java.lang.String r6 = r1.f14489c
            java.lang.String r7 = "mime"
            r5.setString(r7, r6)
            java.lang.String r6 = "channel-count"
            int r7 = r3.f86885G
            r5.setInteger(r6, r7)
            java.lang.String r6 = "sample-rate"
            int r8 = r3.f86886H
            r5.setInteger(r6, r8)
            java.util.List<byte[]> r6 = r3.f86918r
            C3.A.b(r5, r6)
            java.lang.String r6 = "max-input-size"
            C3.A.a(r5, r6, r4)
            java.lang.String r4 = "priority"
            r5.setInteger(r4, r10)
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L91
            java.lang.String r4 = "operating-rate"
            r5.setFloat(r4, r2)
        L91:
            java.lang.String r2 = "audio/ac4"
            java.lang.String r4 = r3.f86915o
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto Lbb
            android.util.Pair r2 = C3.C0994l.b(r3)
            if (r2 == 0) goto Lbb
            java.lang.Object r6 = r2.first
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            java.lang.String r9 = "profile"
            C3.A.a(r5, r9, r6)
            java.lang.Object r2 = r2.second
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.lang.String r6 = "level"
            C3.A.a(r5, r6, r2)
        Lbb:
            int r2 = android.os.Build.VERSION.SDK_INT
            z3.r$a r6 = new z3.r$a
            r6.<init>()
            java.lang.String r9 = "audio/raw"
            java.lang.String r11 = p509z3.A.n(r9)
            r6.f86959n = r11
            r6.f86931F = r7
            r6.f86932G = r8
            r7 = 4
            r6.f86933H = r7
            z3.r r8 = new z3.r
            r8.<init>(r6)
            K3.M r6 = r0.f10271m1
            int r8 = r6.h(r8)
            r11 = 2
            if (r8 != r11) goto Le4
            java.lang.String r8 = "pcm-encoding"
            r5.setInteger(r8, r7)
        Le4:
            r7 = 32
            java.lang.String r8 = "max-output-channel-count"
            if (r2 < r7) goto Lef
            r7 = 99
            r5.setInteger(r8, r7)
        Lef:
            r7 = 35
            if (r2 < r7) goto Lff
            int r2 = r0.f10282x1
            int r2 = -r2
            int r2 = java.lang.Math.max(r10, r2)
            java.lang.String r7 = "importance"
            r5.setInteger(r7, r2)
        Lff:
            java.lang.String r2 = "audio/iamf"
            boolean r2 = java.util.Objects.equals(r4, r2)
            r7 = 0
            if (r2 == 0) goto L178
            K3.i r2 = r6.f10234r
            boolean r6 = r2 instanceof K3.E
            if (r6 == 0) goto L113
            K3.E r2 = (K3.E) r2
            K3.a r2 = r2.f10146h
            goto L114
        L113:
            r2 = r7
        L114:
            r6 = 12
            java.lang.String r12 = "channel-mask"
            if (r2 != 0) goto L126
            java.lang.String r2 = "AudioCapabilities from the AudioSink are null, using default stereo output layout."
            C3.C1005x.g(r2)
            r5.setInteger(r12, r6)
            r5.setInteger(r8, r11)
            goto L178
        L126:
            Uf.L<java.lang.Integer> r11 = K3.P.f10268a
            Uf.E<java.lang.Integer> r11 = r2.f10319d
            java.util.Iterator r11 = r11.iterator()
        L12e:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto L147
            java.lang.Object r13 = r11.next()
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r14 = r13.intValue()
            Uf.L<java.lang.Integer> r15 = K3.P.f10268a
            boolean r13 = r15.contains(r13)
            if (r13 == 0) goto L12e
            goto L148
        L147:
            r14 = r10
        L148:
            if (r14 == 0) goto L14c
            r6 = r14
            goto L16e
        L14c:
            Uf.E<java.lang.Integer> r2 = r2.f10318c
            java.util.Iterator r2 = r2.iterator()
        L152:
            boolean r11 = r2.hasNext()
            if (r11 == 0) goto L16b
            java.lang.Object r11 = r2.next()
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r13 = r11.intValue()
            Uf.L<java.lang.Integer> r14 = K3.P.f10268a
            boolean r11 = r14.contains(r11)
            if (r11 == 0) goto L152
            r10 = r13
        L16b:
            if (r10 == 0) goto L16e
            r6 = r10
        L16e:
            int r2 = java.lang.Integer.bitCount(r6)
            r5.setInteger(r12, r6)
            r5.setInteger(r8, r2)
        L178:
            r0.z(r5)
            java.lang.String r2 = r1.f14488b
            boolean r2 = r9.equals(r2)
            if (r2 == 0) goto L18a
            boolean r2 = r9.equals(r4)
            if (r2 != 0) goto L18a
            r7 = r3
        L18a:
            r0.f10276r1 = r7
            O3.o$a r2 = new O3.o$a
            r4 = 0
            O3.n r6 = r0.f10272n1
            r0 = r2
            r2 = r5
            r5 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // O3.u
    public final void Q(H3.f r5) {
            r4 = this;
            z3.r r0 = r5.f6066b
            if (r0 == 0) goto L54
            java.lang.String r0 = r0.f86915o
            java.lang.String r1 = "audio/opus"
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 == 0) goto L54
            boolean r0 = r4.f14511J0
            if (r0 == 0) goto L54
            java.nio.ByteBuffer r0 = r5.f6071g
            r0.getClass()
            z3.r r5 = r5.f6066b
            r5.getClass()
            int r1 = r0.remaining()
            r2 = 8
            if (r1 != r2) goto L54
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r0 = r0.order(r1)
            long r0 = r0.getLong()
            r2 = 48000(0xbb80, double:2.3715E-319)
            long r0 = r0 * r2
            r2 = 1000000000(0x3b9aca00, double:4.94065646E-315)
            long r0 = r0 / r2
            int r0 = (int) r0
            K3.M r4 = r4.f10271m1
            K3.h r1 = r4.f10236t
            if (r1 == 0) goto L54
            boolean r1 = r1.g()
            if (r1 == 0) goto L54
            K3.M$d r1 = r4.f10232p
            if (r1 == 0) goto L54
            K3.i$f r1 = r1.f10256e
            boolean r1 = r1.f10385k
            if (r1 == 0) goto L54
            K3.h r4 = r4.f10236t
            int r5 = r5.f86888J
            r4.f(r5, r0)
        L54:
            return
    }

    @Override // O3.u
    public final void W(java.lang.Exception r4) {
            r3 = this;
            java.lang.String r0 = "Audio codec error"
            C3.C1005x.e(r0, r4)
            K3.q r3 = r3.f10270l1
            android.os.Handler r0 = r3.f10418a
            if (r0 == 0) goto L14
            J4.D1 r1 = new J4.D1
            r2 = 2
            r1.<init>(r3, r2, r4)
            r0.post(r1)
        L14:
            return
    }

    @Override // O3.u
    public final void X(java.lang.String r8, long r9, long r11) {
            r7 = this;
            K3.q r1 = r7.f10270l1
            android.os.Handler r7 = r1.f10418a
            if (r7 == 0) goto L11
            K3.m r0 = new K3.m
            r2 = r8
            r3 = r9
            r5 = r11
            r0.<init>(r1, r2, r3, r5)
            r7.post(r0)
        L11:
            return
    }

    @Override // O3.u
    public final void Y(I3.C1280b r4) {
            r3 = this;
            K3.q r3 = r3.f10270l1
            android.os.Handler r0 = r3.f10418a
            if (r0 == 0) goto Lf
            J4.P1 r1 = new J4.P1
            r2 = 1
            r1.<init>(r3, r2, r4)
            r0.post(r1)
        Lf:
            return
    }

    @Override // O3.u
    public final void Z(java.lang.String r4) {
            r3 = this;
            K3.q r3 = r3.f10270l1
            android.os.Handler r0 = r3.f10418a
            if (r0 == 0) goto Lf
            C3.f0 r1 = new C3.f0
            r2 = 1
            r1.<init>(r3, r2, r4)
            r0.post(r1)
        Lf:
            return
    }

    @Override // O3.u
    public final I3.C1285f a0(I3.C1281b0 r5) throws I3.C1290k {
            r4 = this;
            java.lang.Object r0 = r5.f7018b
            z3.r r0 = (p509z3.r) r0
            r0.getClass()
            r4.f10275q1 = r0
            I3.f r5 = super.a0(r5)
            K3.q r4 = r4.f10270l1
            android.os.Handler r1 = r4.f10418a
            if (r1 == 0) goto L1c
            J4.N1 r2 = new J4.N1
            r3 = 2
            r2.<init>(r4, r0, r5, r3)
            r1.post(r2)
        L1c:
            return r5
    }

    @Override // I3.c0
    public final void b(p509z3.E r7) {
            r6 = this;
            K3.M r6 = r6.f10271m1
            boolean r0 = r6.t()
            if (r0 == 0) goto L20
            r6.f10239x = r7
            boolean r7 = r6.n()
            if (r7 == 0) goto L1f
            K3.h r7 = r6.f10236t
            z3.E r0 = r6.f10239x
            r7.b(r0)
            K3.h r7 = r6.f10236t
            z3.E r7 = r7.getPlaybackParameters()
            r6.f10239x = r7
        L1f:
            return
        L20:
            z3.E r1 = new z3.E
            float r0 = r7.f86454a
            r2 = 1036831949(0x3dcccccd, float:0.1)
            r3 = 1090519040(0x41000000, float:8.0)
            float r0 = C3.d0.i(r0, r2, r3)
            float r7 = r7.f86455b
            float r7 = C3.d0.i(r7, r2, r3)
            r1.<init>(r0, r7)
            r6.f10239x = r1
            K3.M$f r0 = new K3.M$f
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.<init>(r1, r2, r4)
            boolean r7 = r6.n()
            if (r7 == 0) goto L50
            r6.f10238v = r0
            return
        L50:
            r6.w = r0
            return
    }

    @Override // O3.u
    public final void b0(p509z3.r r14, android.media.MediaFormat r15) throws I3.C1290k {
            r13 = this;
            r0 = 8
            r1 = 7
            r2 = 4
            r3 = 6
            r4 = 5
            r5 = 3
            r6 = 1
            r7 = 2
            z3.r r8 = r13.f10276r1
            r9 = 0
            r10 = 0
            if (r8 == 0) goto L12
            r14 = r8
            goto Lbf
        L12:
            O3.o r8 = r13.f14558p0
            if (r8 != 0) goto L18
            goto Lbf
        L18:
            r15.getClass()
            java.lang.String r8 = r14.f86915o
            java.lang.String r11 = "audio/raw"
            boolean r8 = r11.equals(r8)
            if (r8 == 0) goto L28
            int r8 = r14.f86887I
            goto L49
        L28:
            java.lang.String r8 = "pcm-encoding"
            boolean r12 = r15.containsKey(r8)
            if (r12 == 0) goto L35
            int r8 = r15.getInteger(r8)
            goto L49
        L35:
            java.lang.String r8 = "v-bits-per-sample"
            boolean r12 = r15.containsKey(r8)
            if (r12 == 0) goto L48
            int r8 = r15.getInteger(r8)
            java.nio.ByteOrder r12 = java.nio.ByteOrder.LITTLE_ENDIAN
            int r8 = C3.d0.A(r8, r12)
            goto L49
        L48:
            r8 = r7
        L49:
            z3.r$a r12 = new z3.r$a
            r12.<init>()
            java.lang.String r11 = p509z3.A.n(r11)
            r12.f86959n = r11
            r12.f86933H = r8
            int r8 = r14.f86888J
            r12.f86934I = r8
            int r8 = r14.f86889K
            r12.f86935J = r8
            z3.z r8 = r14.l
            r12.f86957k = r8
            java.lang.String r8 = r14.f86902a
            r12.f86947a = r8
            java.lang.String r8 = r14.f86903b
            r12.f86948b = r8
            Uf.E r8 = r14.f86904c
            Uf.E r8 = Uf.E.y(r8)
            r12.f86949c = r8
            java.lang.String r8 = r14.f86905d
            r12.f86950d = r8
            int r8 = r14.f86906e
            r12.f86951e = r8
            int r14 = r14.f86907f
            r12.f86952f = r14
            java.lang.String r14 = "channel-count"
            int r14 = r15.getInteger(r14)
            r12.f86931F = r14
            java.lang.String r14 = "sample-rate"
            int r14 = r15.getInteger(r14)
            r12.f86932G = r14
            z3.r r14 = new z3.r
            r14.<init>(r12)
            boolean r15 = r13.f10274p1
            if (r15 == 0) goto Lbf
            int r15 = r14.f86885G
            if (r15 == r5) goto Lbb
            if (r15 == r4) goto Lb6
            if (r15 == r3) goto Lb0
            if (r15 == r1) goto Laa
            if (r15 == r0) goto La4
            goto Lbf
        La4:
            int[] r10 = new int[r0]
            r10 = {x00ea: FILL_ARRAY_DATA , data: [0, 2, 1, 7, 5, 6, 3, 4} // fill-array
            goto Lbf
        Laa:
            int[] r10 = new int[r1]
            r10 = {x00fe: FILL_ARRAY_DATA , data: [0, 2, 1, 6, 5, 3, 4} // fill-array
            goto Lbf
        Lb0:
            int[] r10 = new int[r3]
            r10 = {x0110: FILL_ARRAY_DATA , data: [0, 2, 1, 5, 3, 4} // fill-array
            goto Lbf
        Lb6:
            int[] r10 = new int[]{r9, r7, r6, r5, r2}
            goto Lbf
        Lbb:
            int[] r10 = new int[]{r9, r7, r6}
        Lbf:
            boolean r15 = r13.f14511J0     // Catch: K3.r -> Ld8
            K3.M r0 = r13.f10271m1
            if (r15 == 0) goto Lda
            I3.w0 r15 = r13.f31651d     // Catch: K3.r -> Ld8
            r15.getClass()     // Catch: K3.r -> Ld8
            int r15 = r15.f7177a     // Catch: K3.r -> Ld8
            if (r15 == 0) goto Lda
            I3.w0 r15 = r13.f31651d     // Catch: K3.r -> Ld8
            r15.getClass()     // Catch: K3.r -> Ld8
            int r15 = r15.f7177a     // Catch: K3.r -> Ld8
            r0.f10226i = r15     // Catch: K3.r -> Ld8
            goto Ldc
        Ld8:
            r14 = move-exception
            goto Le0
        Lda:
            r0.f10226i = r9     // Catch: K3.r -> Ld8
        Ldc:
            r0.c(r14, r10)     // Catch: K3.r -> Ld8
            return
        Le0:
            z3.r r15 = r14.f10420a
            r0 = 5001(0x1389, float:7.008E-42)
            I3.k r13 = r13.o(r14, r15, r9, r0)
            throw r13
    }

    @Override // O3.u
    public final void c0(long r1) {
            r0 = this;
            K3.M r0 = r0.f10271m1
            r0.getClass()
            return
    }

    @Override // O3.u
    public final void e0() {
            r1 = this;
            r0 = 1
            K3.M r1 = r1.f10271m1
            r1.f10194E = r0
            return
    }

    @Override // I3.c0
    public final boolean g() {
            r2 = this;
            boolean r0 = r2.f10280v1
            r1 = 0
            r2.f10280v1 = r1
            return r0
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.j
    public final I3.c0 getMediaClock() {
            r0 = this;
            return r0
    }

    @Override // androidx.media3.exoplayer.j, androidx.media3.exoplayer.k
    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = "MediaCodecAudioRenderer"
            return r0
    }

    @Override // I3.c0
    public final p509z3.E getPlaybackParameters() {
            r0 = this;
            K3.M r0 = r0.f10271m1
            z3.E r0 = r0.f10239x
            return r0
    }

    @Override // I3.c0
    public final long getPositionUs() {
            r2 = this;
            int r0 = r2.f31655h
            r1 = 2
            if (r0 != r1) goto L8
            r2.B0()
        L8:
            long r0 = r2.f10277s1
            return r0
    }

    @Override // O3.u
    public final boolean h0(long r1, long r3, O3.o r5, java.nio.ByteBuffer r6, int r7, int r8, int r9, long r10, boolean r12, boolean r13, p509z3.r r14) throws I3.C1290k {
            r0 = this;
            r6.getClass()
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f10284z1 = r1
            z3.r r1 = r0.f10276r1
            r2 = 1
            if (r1 == 0) goto L1a
            r1 = r8 & 2
            if (r1 == 0) goto L1a
            r5.getClass()
            r5.j(r7)
            return r2
        L1a:
            K3.M r1 = r0.f10271m1
            if (r12 == 0) goto L2d
            if (r5 == 0) goto L23
            r5.j(r7)
        L23:
            I3.e r0 = r0.f14533Z0
            int r3 = r0.f7039f
            int r3 = r3 + r9
            r0.f7039f = r3
            r1.f10194E = r2
            return r2
        L2d:
            boolean r1 = r1.k(r10, r9, r6)     // Catch: K3.C1617u -> L44 K3.C1615s -> L5e
            if (r1 == 0) goto L40
            if (r5 == 0) goto L38
            r5.j(r7)
        L38:
            I3.e r0 = r0.f14533Z0
            int r1 = r0.f7038e
            int r1 = r1 + r9
            r0.f7038e = r1
            return r2
        L40:
            r0.f10284z1 = r10
            r0 = 0
            return r0
        L44:
            r1 = move-exception
            boolean r2 = r0.f14511J0
            if (r2 == 0) goto L55
            I3.w0 r2 = r0.f31651d
            r2.getClass()
            int r2 = r2.f7177a
            if (r2 == 0) goto L55
            r2 = 5003(0x138b, float:7.01E-42)
            goto L57
        L55:
            r2 = 5002(0x138a, float:7.009E-42)
        L57:
            boolean r3 = r1.f10423b
            I3.k r0 = r0.o(r1, r14, r3, r2)
            throw r0
        L5e:
            r1 = move-exception
            z3.r r2 = r0.f10275q1
            boolean r3 = r0.f14511J0
            if (r3 == 0) goto L71
            I3.w0 r3 = r0.f31651d
            r3.getClass()
            int r3 = r3.f7177a
            if (r3 == 0) goto L71
            r3 = 5004(0x138c, float:7.012E-42)
            goto L73
        L71:
            r3 = 5001(0x1389, float:7.008E-42)
        L73:
            boolean r4 = r1.f10421a
            I3.k r0 = r0.o(r1, r2, r4, r3)
            throw r0
    }

    @Override // O3.u, androidx.media3.exoplayer.a, androidx.media3.exoplayer.i.b
    public final void handleMessage(int r9, java.lang.Object r10) throws I3.C1290k {
            r8 = this;
            r0 = 2
            K3.M r1 = r8.f10271m1
            if (r9 == r0) goto L133
            r0 = 3
            if (r9 == r0) goto L11a
            r0 = 6
            if (r9 == r0) goto L100
            r0 = 12
            if (r9 == r0) goto Lf4
            r0 = 0
            r2 = 16
            r3 = 35
            if (r9 == r2) goto Lca
            r2 = 9
            if (r9 == r2) goto L97
            r2 = 10
            if (r9 == r2) goto L6a
            r0 = 19
            if (r9 == r0) goto L4b
            r0 = 20
            if (r9 == r0) goto L2a
            super.handleMessage(r9, r10)
            return
        L2a:
            r10.getClass()
            K3.i r10 = (K3.InterfaceC1606i) r10
            K3.i r8 = r1.f10234r
            boolean r8 = r10.equals(r8)
            if (r8 == 0) goto L39
            goto L151
        L39:
            K3.i r8 = r1.f10234r
            r8.release()
            r1.f10234r = r10
            K3.K r8 = r1.f10235s
            if (r8 == 0) goto L47
            r10.b(r8)
        L47:
            r1.q()
            return
        L4b:
            r10.getClass()
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r8 = r10.intValue()
            r1.getClass()
            r9 = -1
            if (r8 == 0) goto L5d
            if (r8 == r9) goto L5d
            goto L5e
        L5d:
            r8 = r9
        L5e:
            int r9 = r1.f10210U
            if (r9 != r8) goto L64
            goto L151
        L64:
            r1.f10210U = r8
            r1.q()
            return
        L6a:
            r10.getClass()
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r9 = r10.intValue()
            boolean r10 = r1.f10207R
            if (r10 == 0) goto L7d
            int r10 = r1.f10206Q
            if (r10 != r9) goto L8b
            r1.f10207R = r0
        L7d:
            int r10 = r1.f10206Q
            if (r10 == r9) goto L8b
            r1.f10206Q = r9
            if (r9 == 0) goto L86
            r0 = 1
        L86:
            r1.f10205P = r0
            r1.q()
        L8b:
            int r10 = android.os.Build.VERSION.SDK_INT
            if (r10 < r3) goto L151
            O3.n r8 = r8.f10272n1
            if (r8 == 0) goto L151
            r8.b(r9)
            return
        L97:
            r10.getClass()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r8 = r10.booleanValue()
            r1.f10240y = r8
            boolean r8 = r1.t()
            if (r8 == 0) goto Lac
            z3.E r8 = p509z3.E.f86451d
        Laa:
            r3 = r8
            goto Laf
        Lac:
            z3.E r8 = r1.f10239x
            goto Laa
        Laf:
            K3.M$f r2 = new K3.M$f
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.<init>(r3, r4, r6)
            boolean r8 = r1.n()
            if (r8 == 0) goto Lc7
            r1.f10238v = r2
            return
        Lc7:
            r1.w = r2
            return
        Lca:
            r10.getClass()
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r9 = r10.intValue()
            r8.f10282x1 = r9
            O3.o r9 = r8.f14558p0
            if (r9 != 0) goto Ldb
            goto L151
        Ldb:
            int r10 = android.os.Build.VERSION.SDK_INT
            if (r10 < r3) goto L151
            android.os.Bundle r10 = new android.os.Bundle
            r10.<init>()
            int r8 = r8.f10282x1
            int r8 = -r8
            int r8 = java.lang.Math.max(r0, r8)
            java.lang.String r0 = "importance"
            r10.putInt(r0, r8)
            r9.b(r10)
            return
        Lf4:
            android.media.AudioDeviceInfo r10 = (android.media.AudioDeviceInfo) r10
            r1.f10209T = r10
            K3.h r8 = r1.f10236t
            if (r8 == 0) goto L151
            r8.a(r10)
            return
        L100:
            z3.g r10 = (p509z3.C7044g) r10
            r10.getClass()
            z3.g r8 = r1.f10208S
            boolean r8 = r8.equals(r10)
            if (r8 == 0) goto L10e
            goto L151
        L10e:
            K3.h r8 = r1.f10236t
            if (r8 == 0) goto L117
            z3.g r8 = r1.f10208S
            r8.getClass()
        L117:
            r1.f10208S = r10
            return
        L11a:
            z3.f r10 = (p509z3.C7043f) r10
            r10.getClass()
            z3.f r8 = r1.f10237u
            boolean r8 = r8.equals(r10)
            if (r8 == 0) goto L128
            goto L151
        L128:
            r1.f10237u = r10
            boolean r8 = r1.f10211V
            if (r8 == 0) goto L12f
            goto L151
        L12f:
            r1.q()
            return
        L133:
            r10.getClass()
            java.lang.Float r10 = (java.lang.Float) r10
            float r8 = r10.floatValue()
            float r9 = r1.f10197H
            int r9 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r9 == 0) goto L151
            r1.f10197H = r8
            boolean r8 = r1.n()
            if (r8 == 0) goto L151
            K3.h r8 = r1.f10236t
            float r9 = r1.f10197H
            r8.setVolume(r9)
        L151:
            return
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.j
    public final boolean isEnded() {
            r1 = this;
            boolean r0 = r1.f14525V0
            if (r0 == 0) goto L18
            K3.M r1 = r1.f10271m1
            boolean r0 = r1.n()
            if (r0 == 0) goto L16
            boolean r0 = r1.f10201L
            if (r0 == 0) goto L18
            boolean r1 = r1.l()
            if (r1 != 0) goto L18
        L16:
            r1 = 1
            return r1
        L18:
            r1 = 0
            return r1
    }

    @Override // androidx.media3.exoplayer.j
    public final boolean isReady() {
            r0 = this;
            K3.M r0 = r0.f10271m1
            boolean r0 = r0.l()
            return r0
    }

    @Override // O3.u
    public final void k0() throws I3.C1290k {
            r4 = this;
            K3.M r0 = r4.f10271m1     // Catch: K3.C1617u -> L3b
            boolean r1 = r0.f10201L     // Catch: K3.C1617u -> L3b
            if (r1 != 0) goto L2b
            boolean r1 = r0.n()     // Catch: K3.C1617u -> L3b
            if (r1 == 0) goto L2b
            boolean r1 = r0.e()     // Catch: K3.C1617u -> L3b
            if (r1 == 0) goto L2b
            boolean r1 = r0.f10202M     // Catch: K3.C1617u -> L3b
            r2 = 1
            if (r1 != 0) goto L29
            r0.f10202M = r2     // Catch: K3.C1617u -> L3b
            K3.h r1 = r0.f10236t     // Catch: K3.C1617u -> L3b
            boolean r1 = r1.g()     // Catch: K3.C1617u -> L3b
            if (r1 == 0) goto L24
            r1 = 0
            r0.f10203N = r1     // Catch: K3.C1617u -> L3b
        L24:
            K3.h r1 = r0.f10236t     // Catch: K3.C1617u -> L3b
            r1.stop()     // Catch: K3.C1617u -> L3b
        L29:
            r0.f10201L = r2     // Catch: K3.C1617u -> L3b
        L2b:
            O3.u$c r0 = r4.f14535a1     // Catch: K3.C1617u -> L3b
            long r0 = r0.f14580f     // Catch: K3.C1617u -> L3b
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L3d
            r4.f10284z1 = r0     // Catch: K3.C1617u -> L3b
            return
        L3b:
            r0 = move-exception
            goto L3e
        L3d:
            return
        L3e:
            boolean r1 = r4.f14511J0
            if (r1 == 0) goto L45
            r1 = 5003(0x138b, float:7.01E-42)
            goto L47
        L45:
            r1 = 5002(0x138a, float:7.009E-42)
        L47:
            z3.r r2 = r0.f10424c
            boolean r3 = r0.f10423b
            I3.k r4 = r4.o(r0, r2, r3, r1)
            throw r4
    }

    @Override // O3.u, androidx.media3.exoplayer.a
    public final void p() {
            r3 = this;
            K3.q r0 = r3.f10270l1
            r1 = 1
            r3.f10279u1 = r1
            r1 = 0
            r3.f10275q1 = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.f10284z1 = r1
            r1 = 0
            r3.f10281w1 = r1
            K3.M r1 = r3.f10271m1     // Catch: java.lang.Throwable -> L27
            r1.f()     // Catch: java.lang.Throwable -> L27
            super.p()     // Catch: java.lang.Throwable -> L20
            I3.e r3 = r3.f14533Z0
            r0.a(r3)
            return
        L20:
            r1 = move-exception
            I3.e r3 = r3.f14533Z0
            r0.a(r3)
            throw r1
        L27:
            r1 = move-exception
            super.p()     // Catch: java.lang.Throwable -> L31
            I3.e r3 = r3.f14533Z0
            r0.a(r3)
            throw r1
        L31:
            r1 = move-exception
            I3.e r3 = r3.f14533Z0
            r0.a(r3)
            throw r1
    }

    @Override // androidx.media3.exoplayer.a
    public final void q(boolean r4, boolean r5) throws I3.C1290k {
            r3 = this;
            I3.e r4 = new I3.e
            r4.<init>()
            r3.f14533Z0 = r4
            K3.q r5 = r3.f10270l1
            android.os.Handler r0 = r5.f10418a
            if (r0 == 0) goto L16
            K3.n r1 = new K3.n
            r2 = 0
            r1.<init>(r5, r2, r4)
            r0.post(r1)
        L16:
            I3.w0 r4 = r3.f31651d
            r4.getClass()
            boolean r4 = r4.f7178b
            K3.M r5 = r3.f10271m1
            if (r4 == 0) goto L31
            boolean r4 = r5.f10205P
            F3.m.y(r4)
            boolean r4 = r5.f10211V
            if (r4 != 0) goto L3b
            r4 = 1
            r5.f10211V = r4
            r5.q()
            goto L3b
        L31:
            boolean r4 = r5.f10211V
            if (r4 == 0) goto L3b
            r4 = 0
            r5.f10211V = r4
            r5.q()
        L3b:
            J3.R0 r4 = r3.f31653f
            r4.getClass()
            r5.f10229m = r4
            C3.Q r4 = r3.f31654g
            r4.getClass()
            K3.i r0 = r5.f10234r
            r0.e(r4)
            K3.Q$a r4 = new K3.Q$a
            r4.<init>(r3)
            r5.f10230n = r4
            return
    }

    @Override // O3.u, androidx.media3.exoplayer.a
    public final void r(long r1, boolean r3, boolean r4) throws I3.C1290k {
            r0 = this;
            super.r(r1, r3, r4)
            K3.M r3 = r0.f10271m1
            r3.f()
            r0.f10277s1 = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f10284z1 = r1
            r1 = 0
            r0.f10280v1 = r1
            r0.f10281w1 = r1
            r1 = 1
            r0.f10278t1 = r1
            return
    }

    @Override // androidx.media3.exoplayer.a
    public final void s() {
            r2 = this;
            K3.M r0 = r2.f10271m1
            K3.i r0 = r0.f10234r
            r0.release()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 35
            if (r0 < r1) goto L1d
            O3.n r2 = r2.f10272n1
            if (r2 == 0) goto L1d
            java.util.HashSet<android.media.MediaCodec> r0 = r2.f14475a
            r0.clear()
            android.media.LoudnessCodecController r2 = r2.f14477c
            if (r2 == 0) goto L1d
            O3.l.a(r2)
        L1d:
            return
    }

    @Override // androidx.media3.exoplayer.a
    public final void t() {
            r4 = this;
            K3.M r0 = r4.f10271m1
            r1 = 0
            r4.f10280v1 = r1
            r4.f10281w1 = r1
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4.f10284z1 = r2
            java.lang.String r2 = "onReset()"
            C3.C1005x.b(r2)     // Catch: java.lang.Throwable -> L2e
            r2 = 0
            r4.f14511J0 = r1     // Catch: java.lang.Throwable -> L29
            r4.l0()     // Catch: java.lang.Throwable -> L29
            r4.j0()     // Catch: java.lang.Throwable -> L29
            r4.q0(r2)     // Catch: java.lang.Throwable -> L2e
            boolean r2 = r4.f10279u1
            if (r2 == 0) goto L28
            r4.f10279u1 = r1
            r0.r()
        L28:
            return
        L29:
            r3 = move-exception
            r4.q0(r2)     // Catch: java.lang.Throwable -> L2e
            throw r3     // Catch: java.lang.Throwable -> L2e
        L2e:
            r2 = move-exception
            boolean r3 = r4.f10279u1
            if (r3 == 0) goto L38
            r4.f10279u1 = r1
            r0.r()
        L38:
            throw r2
    }

    @Override // androidx.media3.exoplayer.a
    public final void u() {
            r1 = this;
            K3.M r0 = r1.f10271m1
            r0.o()
            r0 = 1
            r1.f10283y1 = r0
            return
    }

    @Override // androidx.media3.exoplayer.a
    public final void v() {
            r3 = this;
            r3.B0()
            r0 = 0
            r3.f10283y1 = r0
            K3.M r1 = r3.f10271m1
            r1.f10204O = r0
            boolean r2 = r1.n()
            if (r2 == 0) goto L15
            K3.h r1 = r1.f10236t
            r1.pause()
        L15:
            r3.f10281w1 = r0
            return
    }

    @Override // O3.u
    public final boolean v0(p509z3.r r4) {
            r3 = this;
            I3.w0 r0 = r3.f31651d
            r0.getClass()
            int r0 = r0.f7177a
            if (r0 == 0) goto L29
            int r0 = r3.A0(r4)
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L29
            I3.w0 r1 = r3.f31651d
            r1.getClass()
            int r1 = r1.f7177a
            r2 = 2
            if (r1 == r2) goto L27
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 != 0) goto L27
            int r0 = r4.f86888J
            if (r0 != 0) goto L29
            int r0 = r4.f86889K
            if (r0 != 0) goto L29
        L27:
            r3 = 1
            return r3
        L29:
            K3.M r3 = r3.f10271m1
            int r3 = r3.h(r4)
            if (r3 == 0) goto L33
            r3 = 1
            goto L34
        L33:
            r3 = 0
        L34:
            return r3
    }

    @Override // O3.u
    public final int w0(I.W r17, p509z3.r r18) throws O3.y.b {
            r16 = this;
            r0 = r16
            r1 = r18
            java.lang.String r2 = r1.f86915o
            boolean r2 = p509z3.A.i(r2)
            r3 = 0
            if (r2 != 0) goto L12
            int r0 = androidx.media3.exoplayer.k.e(r3, r3, r3, r3)
            return r0
        L12:
            r2 = 1
            int r4 = r1.f86894P
            if (r4 == 0) goto L19
            r5 = r2
            goto L1a
        L19:
            r5 = r3
        L1a:
            r6 = 2
            if (r4 == 0) goto L22
            if (r4 != r6) goto L20
            goto L22
        L20:
            r4 = r3
            goto L23
        L22:
            r4 = r2
        L23:
            r7 = 32
            r8 = 0
            java.lang.String r9 = "audio/raw"
            r10 = 8
            r11 = 4
            K3.M r12 = r0.f10271m1
            if (r4 == 0) goto L54
            if (r5 == 0) goto L45
            java.util.List r5 = O3.y.e(r9, r3, r3)
            boolean r13 = r5.isEmpty()
            if (r13 == 0) goto L3d
            r5 = r8
            goto L43
        L3d:
            java.lang.Object r5 = r5.get(r3)
            O3.r r5 = (O3.r) r5
        L43:
            if (r5 == 0) goto L54
        L45:
            int r5 = r0.A0(r1)
            int r13 = r12.h(r1)
            if (r13 == 0) goto L55
            int r0 = androidx.media3.exoplayer.k.e(r11, r10, r7, r5)
            return r0
        L54:
            r5 = r3
        L55:
            java.lang.String r13 = r1.f86915o
            boolean r14 = r9.equals(r13)
            if (r14 == 0) goto L69
            int r14 = r12.h(r1)
            if (r14 == 0) goto L64
            goto L69
        L64:
            int r0 = androidx.media3.exoplayer.k.e(r2, r3, r3, r3)
            return r0
        L69:
            z3.r$a r14 = new z3.r$a
            r14.<init>()
            java.lang.String r15 = p509z3.A.n(r9)
            r14.f86959n = r15
            int r15 = r1.f86885G
            r14.f86931F = r15
            int r15 = r1.f86886H
            r14.f86932G = r15
            r14.f86933H = r6
            z3.r r15 = new z3.r
            r15.<init>(r14)
            int r14 = r12.h(r15)
            if (r14 == 0) goto L10c
            if (r13 != 0) goto L8e
            Uf.l0 r8 = Uf.l0.f22820e
            goto Lb2
        L8e:
            int r12 = r12.h(r1)
            if (r12 == 0) goto Lac
            java.util.List r9 = O3.y.e(r9, r3, r3)
            boolean r12 = r9.isEmpty()
            if (r12 == 0) goto L9f
            goto La5
        L9f:
            java.lang.Object r8 = r9.get(r3)
            O3.r r8 = (O3.r) r8
        La5:
            if (r8 == 0) goto Lac
            Uf.l0 r8 = Uf.E.E(r8)
            goto Lb2
        Lac:
            r8 = r17
            Uf.l0 r8 = O3.y.g(r8, r1, r3, r3)
        Lb2:
            boolean r9 = r8.isEmpty()
            if (r9 == 0) goto Lbd
            int r0 = androidx.media3.exoplayer.k.e(r2, r3, r3, r3)
            return r0
        Lbd:
            if (r4 != 0) goto Lc4
            int r0 = androidx.media3.exoplayer.k.e(r6, r3, r3, r3)
            return r0
        Lc4:
            java.lang.Object r4 = r8.get(r3)
            O3.r r4 = (O3.r) r4
            android.content.Context r0 = r0.f10269k1
            boolean r6 = r4.e(r0, r1)
            if (r6 != 0) goto Le9
            r9 = r2
        Ld3:
            int r12 = r8.f22822d
            if (r9 >= r12) goto Le9
            java.lang.Object r12 = r8.get(r9)
            O3.r r12 = (O3.r) r12
            boolean r13 = r12.e(r0, r1)
            if (r13 == 0) goto Le6
            r0 = r3
            r4 = r12
            goto Leb
        Le6:
            int r9 = r9 + 1
            goto Ld3
        Le9:
            r0 = r2
            r2 = r6
        Leb:
            if (r2 == 0) goto Lee
            goto Lef
        Lee:
            r11 = 3
        Lef:
            if (r2 == 0) goto Lf9
            boolean r1 = r4.f(r1)
            if (r1 == 0) goto Lf9
            r10 = 16
        Lf9:
            boolean r1 = r4.f14493g
            if (r1 == 0) goto L100
            r1 = 64
            goto L101
        L100:
            r1 = r3
        L101:
            if (r0 == 0) goto L105
            r3 = 128(0x80, float:1.8E-43)
        L105:
            r0 = r11 | r10
            r0 = r0 | r7
            r0 = r0 | r1
            r0 = r0 | r3
            r0 = r0 | r5
            return r0
        L10c:
            int r0 = androidx.media3.exoplayer.k.e(r2, r3, r3, r3)
            return r0
    }
}
