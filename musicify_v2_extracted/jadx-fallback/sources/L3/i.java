package L3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements R3.InterfaceC1870u, M3.j {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ int f11450c0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f11451H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f11452L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final J3.R0 f11453M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final L3.i.a f11454Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public R3.InterfaceC1870u.a f11455T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f11456U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public R3.T f11457V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public L3.m[] f11458W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public L3.m[] f11459X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f11460Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public R3.C1858h f11461Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L3.d f11462a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final long f11463a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M3.b f11464b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f11465b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L3.c f11466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F3.C f11467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.k f11468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.j.a f11469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final V3.h f11470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final R3.z.a f11471h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final V3.b f11472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.IdentityHashMap<R3.J, java.lang.Integer> f11473k;
    public final L3.p l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.apple.android.music.library3.W f11474x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f11475y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements R3.K.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ L3.i f11476a;

        public a(L3.i r1) {
                r0 = this;
                r0.<init>()
                r0.f11476a = r1
                return
        }

        public final void a() {
                r11 = this;
                L3.i r11 = r11.f11476a
                int r0 = r11.f11456U
                int r0 = r0 + (-1)
                r11.f11456U = r0
                if (r0 <= 0) goto Lb
                return
            Lb:
                L3.m[] r0 = r11.f11458W
                int r1 = r0.length
                int r1 = r0.length
                r2 = 0
                r3 = r2
                r4 = r3
            L12:
                if (r3 >= r1) goto L21
                r5 = r0[r3]
                r5.l()
                R3.T r5 = r5.f11517l0
                int r5 = r5.f16696a
                int r4 = r4 + r5
                int r3 = r3 + 1
                goto L12
            L21:
                z3.N[] r0 = new p509z3.N[r4]
                L3.m[] r1 = r11.f11458W
                int r3 = r1.length
                r4 = r2
                r5 = r4
            L28:
                if (r4 >= r3) goto L4a
                r6 = r1[r4]
                r6.l()
                R3.T r7 = r6.f11517l0
                int r7 = r7.f16696a
                r8 = r2
            L34:
                if (r8 >= r7) goto L47
                r6.l()
                R3.T r9 = r6.f11517l0
                z3.N r9 = r9.a(r8)
                int r10 = r5 + 1
                r0[r5] = r9
                int r8 = r8 + 1
                r5 = r10
                goto L34
            L47:
                int r4 = r4 + 1
                goto L28
            L4a:
                R3.T r1 = new R3.T
                r1.<init>(r0)
                r11.f11457V = r1
                R3.u$a r0 = r11.f11455T
                r0.b(r11)
                return
        }

        @Override // R3.K.a
        public final void c(R3.K r1) {
                r0 = this;
                L3.i r0 = r0.f11476a
                R3.u$a r1 = r0.f11455T
                r1.c(r0)
                return
        }
    }

    public i(L3.d r1, M3.b r2, L3.c r3, F3.C r4, androidx.media3.exoplayer.drm.k r5, androidx.media3.exoplayer.drm.j.a r6, V3.h r7, R3.z.a r8, V3.b r9, com.apple.android.music.library3.W r10, boolean r11, boolean r12, int r13, J3.R0 r14) {
            r0 = this;
            r0.<init>()
            r0.f11462a = r1
            r0.f11464b = r2
            r0.f11466c = r3
            r0.f11467d = r4
            r0.f11468e = r5
            r0.f11469f = r6
            r0.f11470g = r7
            r0.f11471h = r8
            r0.f11472j = r9
            r0.f11474x = r10
            r0.f11475y = r11
            r0.f11451H = r12
            r0.f11452L = r13
            r0.f11453M = r14
            L3.i$a r1 = new L3.i$a
            r1.<init>(r0)
            r0.f11454Q = r1
            r10.getClass()
            R3.h r1 = new R3.h
            Uf.E$b r2 = Uf.E.f22670b
            Uf.l0 r2 = Uf.l0.f22820e
            r1.<init>(r2, r2)
            r0.f11461Z = r1
            java.util.IdentityHashMap r1 = new java.util.IdentityHashMap
            r1.<init>()
            r0.f11473k = r1
            L3.p r1 = new L3.p
            r1.<init>()
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r1.f11556a = r2
            r0.l = r1
            r1 = 0
            L3.m[] r2 = new L3.m[r1]
            r0.f11458W = r2
            L3.m[] r1 = new L3.m[r1]
            r0.f11459X = r1
            r1 = -9223372036854775808
            r0.f11463a0 = r1
            return
    }

    public static p509z3.r e(p509z3.r r12, p509z3.r r13, boolean r14) {
            Uf.E$b r0 = Uf.E.f22670b
            Uf.l0 r0 = Uf.l0.f22820e
            r1 = -1
            if (r13 == 0) goto L18
            java.lang.String r0 = r13.f86912k
            z3.z r2 = r13.l
            int r3 = r13.f86885G
            int r4 = r13.f86906e
            int r5 = r13.f86907f
            java.lang.String r6 = r13.f86905d
            java.lang.String r7 = r13.f86903b
            Uf.E r13 = r13.f86904c
            goto L3b
        L18:
            java.lang.String r13 = r12.f86912k
            r2 = 1
            java.lang.String r13 = C3.d0.u(r13, r2)
            z3.z r2 = r12.l
            if (r14 == 0) goto L33
            int r3 = r12.f86885G
            int r4 = r12.f86906e
            int r5 = r12.f86907f
            java.lang.String r6 = r12.f86905d
            java.lang.String r7 = r12.f86903b
            Uf.E r0 = r12.f86904c
            r11 = r0
            r0 = r13
            r13 = r11
            goto L3b
        L33:
            r4 = 0
            r6 = 0
            r3 = r0
            r0 = r13
            r13 = r3
            r3 = r1
            r5 = r4
            r7 = r6
        L3b:
            java.lang.String r8 = p509z3.A.d(r0)
            if (r14 == 0) goto L44
            int r9 = r12.f86909h
            goto L45
        L44:
            r9 = r1
        L45:
            if (r14 == 0) goto L49
            int r1 = r12.f86910i
        L49:
            z3.r$a r14 = new z3.r$a
            r14.<init>()
            java.lang.String r10 = r12.f86902a
            r14.f86947a = r10
            r14.f86948b = r7
            Uf.E r13 = Uf.E.y(r13)
            r14.f86949c = r13
            java.lang.String r12 = r12.f86914n
            java.lang.String r12 = p509z3.A.n(r12)
            r14.f86958m = r12
            java.lang.String r12 = p509z3.A.n(r8)
            r14.f86959n = r12
            r14.f86956j = r0
            r14.f86957k = r2
            r14.f86954h = r9
            r14.f86955i = r1
            r14.f86931F = r3
            r14.f86951e = r4
            r14.f86952f = r5
            r14.f86950d = r6
            z3.r r12 = new z3.r
            r12.<init>(r14)
            return r12
    }

    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f r7) {
            r6 = this;
            R3.T r0 = r6.f11457V
            if (r0 != 0) goto L26
            L3.m[] r6 = r6.f11458W
            int r7 = r6.length
            r0 = 0
            r1 = r0
        L9:
            if (r1 >= r7) goto L25
            r2 = r6[r1]
            boolean r3 = r2.f11509g0
            if (r3 != 0) goto L22
            androidx.media3.exoplayer.f$a r3 = new androidx.media3.exoplayer.f$a
            r3.<init>()
            long r4 = r2.f11524s0
            r3.f31988a = r4
            androidx.media3.exoplayer.f r4 = new androidx.media3.exoplayer.f
            r4.<init>(r3)
            r2.a(r4)
        L22:
            int r1 = r1 + 1
            goto L9
        L25:
            return r0
        L26:
            R3.h r6 = r6.f11461Z
            boolean r6 = r6.a(r7)
            return r6
    }

    @Override // M3.j
    public final boolean b(android.net.Uri r17, V3.i.c r18, boolean r19) {
            r16 = this;
            r0 = r16
            r1 = r17
            L3.m[] r2 = r0.f11458W
            int r3 = r2.length
            r5 = 0
            r6 = 0
        L9:
            if (r5 >= r3) goto L97
            r7 = r2[r5]
            L3.f r8 = r7.f11502d
            M3.m[] r9 = r8.f11399e
            int r10 = r9.length
            r11 = 0
        L13:
            if (r11 >= r10) goto L8f
            r12 = r9[r11]
            M3.b r13 = r8.f11401g
            M3.m r14 = r13.h(r1)
            boolean r12 = r12.equals(r14)
            if (r12 == 0) goto L8a
            if (r19 != 0) goto L32
            V3.i$a r9 = r8.a(r1)
            V3.h r7 = r7.f11515k
            r12 = r18
            V3.i$b r7 = r7.b(r9, r12)
            goto L35
        L32:
            r12 = r18
            r7 = 0
        L35:
            r8.f11408o = r1
            if (r7 != 0) goto L3a
            goto L77
        L3a:
            r9 = 1
            int r10 = r7.f23413a
            long r14 = r7.f23414b
            if (r10 == r9) goto L85
            r7 = 2
            if (r10 != r7) goto L79
            r7 = 0
        L45:
            M3.m[] r10 = r8.f11399e
            int r11 = r10.length
            r4 = -1
            if (r7 >= r11) goto L5b
            r10 = r10[r7]
            M3.m r11 = r13.h(r1)
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L58
            goto L5c
        L58:
            int r7 = r7 + 1
            goto L45
        L5b:
            r7 = r4
        L5c:
            if (r7 != r4) goto L5f
            goto L77
        L5f:
            U3.q r10 = r8.f11411r
            int r7 = r10.indexOf(r7)
            if (r7 != r4) goto L68
            goto L77
        L68:
            U3.q r4 = r8.f11411r
            boolean r4 = r4.c(r7, r14)
            if (r4 == 0) goto L77
            boolean r4 = r13.d(r1, r14)
            if (r4 == 0) goto L77
            goto L92
        L77:
            r9 = 0
            goto L92
        L79:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Invalid fallback selection type: "
            java.lang.String r1 = F9.c.a(r10, r1)
            r0.<init>(r1)
            throw r0
        L85:
            boolean r9 = r13.d(r1, r14)
            goto L92
        L8a:
            r12 = r18
            int r11 = r11 + 1
            goto L13
        L8f:
            r12 = r18
            goto L77
        L92:
            r6 = r6 | r9
            int r5 = r5 + 1
            goto L9
        L97:
            R3.u$a r1 = r0.f11455T
            r1.c(r0)
            return r6
    }

    public final L3.m c(java.lang.String r20, int r21, M3.m[] r22, p509z3.r[] r23, p509z3.r r24, java.util.List<p509z3.r> r25, java.util.Map<java.lang.String, p509z3.C7053p> r26, long r27) {
            r19 = this;
            r0 = r19
            r4 = r22
            int r1 = r4.length
            r5 = r23
            int r1 = r5.length
            if (r25 == 0) goto Ld
            r25.size()
        Ld:
            L3.f r6 = new L3.f
            F3.C r7 = r0.f11467d
            L3.p r8 = r0.l
            L3.d r2 = r0.f11462a
            M3.b r3 = r0.f11464b
            r1 = r6
            L3.c r6 = r0.f11466c
            J3.R0 r10 = r0.f11453M
            r9 = r25
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            L3.m r2 = new L3.m
            L3.i$a r5 = r0.f11454Q
            androidx.media3.exoplayer.drm.j$a r14 = r0.f11469f
            R3.z$a r3 = r0.f11471h
            int r4 = r0.f11452L
            V3.b r8 = r0.f11472j
            androidx.media3.exoplayer.drm.k r13 = r0.f11468e
            V3.h r15 = r0.f11470g
            r18 = 0
            r11 = r24
            r12 = r25
            r7 = r26
            r9 = r27
            r6 = r1
            r16 = r3
            r17 = r4
            r3 = r20
            r4 = r21
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r15, r16, r17, r18)
            long r0 = r0.f11463a0
            r2.f11530x0 = r0
            boolean r3 = r2.f11507f0
            if (r3 == 0) goto L5d
            L3.m$b[] r3 = r2.f11494Y
            int r4 = r3.length
            r5 = 0
        L53:
            if (r5 >= r4) goto L5d
            r6 = r3[r5]
            r6.B(r0)
            int r5 = r5 + 1
            goto L53
        L5d:
            return r2
    }

    @Override // R3.InterfaceC1870u
    public final void d(R3.InterfaceC1870u.a r27, long r28) {
            r26 = this;
            r0 = r26
            r1 = r27
            r0.f11455T = r1
            M3.b r1 = r0.f11464b
            java.util.concurrent.CopyOnWriteArrayList<M3.j> r2 = r1.f11989e
            r2.add(r0)
            M3.f r2 = r1.f11994k
            r2.getClass()
            java.util.Map r7 = java.util.Collections.EMPTY_MAP
            java.util.List<M3.f$c> r3 = r2.f12101e
            r3.size()
            r11 = 0
            Uf.E r3 = r1.i(r11)
            r3.getClass()
            r12 = 2
            Uf.E r13 = r1.i(r12)
            r13.getClass()
            r13.size()
            r4 = 3
            Uf.E r14 = r1.i(r4)
            r14.getClass()
            r14.size()
            boolean r1 = r3.isEmpty()
            r0.f11456U = r11
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.String r16 = "application/id3"
            java.lang.String r5 = "ID3"
            L3.d r6 = r0.f11462a
            boolean r8 = r0.f11475y
            if (r1 != 0) goto L2ad
            int r1 = r3.size()
            int[] r9 = new int[r1]
            r27 = r11
            r17 = r27
            r18 = r17
        L5d:
            int r10 = r3.size()
            if (r11 >= r10) goto L9f
            java.lang.Object r10 = r3.get(r11)
            M3.m r10 = (M3.m) r10
            M3.m$a r10 = r10.f12218a
            z3.r r10 = r10.f12222a
            int r12 = r10.w
            if (r12 > 0) goto L7a
            java.lang.String r10 = r10.f86912k
            r12 = 2
            java.lang.String r21 = C3.d0.u(r10, r12)
            if (r21 == 0) goto L80
        L7a:
            r10 = r18
            r12 = 1
            r20 = 2
            goto L97
        L80:
            r12 = 1
            java.lang.String r10 = C3.d0.u(r10, r12)
            if (r10 == 0) goto L8e
            r9[r11] = r12
            r10 = r18
            int r18 = r10 + 1
            goto L9c
        L8e:
            r10 = r18
            r18 = -1
            r9[r11] = r18
        L94:
            r18 = r10
            goto L9c
        L97:
            r9[r11] = r20
            int r17 = r17 + 1
            goto L94
        L9c:
            int r11 = r11 + r12
            r12 = 2
            goto L5d
        L9f:
            r10 = r18
            if (r17 <= 0) goto La9
            r10 = r27
            r11 = r17
            r1 = 1
            goto Lb5
        La9:
            if (r10 >= r1) goto Lb1
            int r1 = r1 - r10
            r11 = r1
            r10 = 1
            r1 = r27
            goto Lb5
        Lb1:
            r10 = r27
            r11 = r1
            r1 = r10
        Lb5:
            M3.m[] r12 = new M3.m[r11]
            r17 = r4
            z3.r[] r4 = new p509z3.r[r11]
            r18 = r10
            int[] r10 = new int[r11]
            r0 = r27
            r21 = r0
            r22 = r1
        Lc5:
            int r1 = r3.size()
            if (r0 >= r1) goto L101
            if (r22 == 0) goto Ld5
            r1 = r9[r0]
            r23 = r4
            r4 = 2
            if (r1 != r4) goto Ldf
            goto Ld7
        Ld5:
            r23 = r4
        Ld7:
            if (r18 == 0) goto Le1
            r1 = r9[r0]
            r4 = 1
            if (r1 == r4) goto Ldf
            goto Le1
        Ldf:
            r4 = 1
            goto Lfd
        Le1:
            java.lang.Object r1 = r3.get(r0)
            M3.m r1 = (M3.m) r1
            M3.m$a r4 = r1.f12218a
            z3.r r4 = r4.f12222a
            java.util.Objects.toString(r4)
            r12[r21] = r1
            M3.m$a r1 = r1.f12218a
            z3.r r1 = r1.f12222a
            r23[r21] = r1
            r4 = 1
            int r1 = r21 + 1
            r10[r21] = r0
            r21 = r1
        Lfd:
            int r0 = r0 + r4
            r4 = r23
            goto Lc5
        L101:
            r23 = r4
            r4 = 1
            r0 = r23[r27]
            java.lang.String r0 = r0.f86912k
            r1 = 2
            int r3 = C3.d0.t(r1, r0)
            int r0 = C3.d0.t(r4, r0)
            if (r0 == r4) goto L11b
            if (r0 != 0) goto L124
            boolean r1 = r13.isEmpty()
            if (r1 == 0) goto L124
        L11b:
            if (r3 > r4) goto L124
            int r1 = r0 + r3
            if (r1 <= 0) goto L124
            r18 = 1
            goto L126
        L124:
            r18 = r27
        L126:
            if (r22 != 0) goto L12c
            if (r0 <= 0) goto L12c
            r1 = 1
            goto L12e
        L12c:
            r1 = r27
        L12e:
            java.lang.String r4 = "main"
            r9 = r5
            z3.r r5 = r2.f12106j
            java.util.List<z3.r> r2 = r2.f12107k
            r24 = r0
            r22 = r8
            r21 = r13
            r0 = r26
            r13 = r6
            r6 = r2
            r2 = r1
            r1 = r4
            r4 = r23
            r23 = r3
            r3 = r12
            r12 = r17
            r17 = r14
            r14 = r9
            r8 = r28
            L3.m r2 = r0.c(r1, r2, r3, r4, r5, r6, r7, r8)
            r15.add(r2)
            r12.add(r10)
            if (r22 == 0) goto L2aa
            if (r18 == 0) goto L2aa
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r23 <= 0) goto L257
            z3.r[] r3 = new p509z3.r[r11]
            r8 = r27
        L166:
            if (r8 >= r11) goto L1eb
            r9 = r4[r8]
            java.lang.String r10 = r9.f86912k
            r23 = r4
            r4 = 2
            java.lang.String r10 = C3.d0.u(r10, r4)
            java.lang.String r18 = p509z3.A.d(r10)
            z3.r$a r4 = new z3.r$a
            r4.<init>()
            r25 = r7
            java.lang.String r7 = r9.f86902a
            r4.f86947a = r7
            java.lang.String r7 = r9.f86903b
            r4.f86948b = r7
            Uf.E r7 = r9.f86904c
            Uf.E r7 = Uf.E.y(r7)
            r4.f86949c = r7
            java.lang.String r7 = r9.f86914n
            java.lang.String r7 = p509z3.A.n(r7)
            r4.f86958m = r7
            java.lang.String r7 = p509z3.A.n(r18)
            r4.f86959n = r7
            r4.f86956j = r10
            z3.z r7 = r9.l
            r4.f86957k = r7
            int r7 = r9.f86909h
            r4.f86954h = r7
            int r7 = r9.f86910i
            r4.f86955i = r7
            int r7 = r9.f86922v
            r4.f86966u = r7
            int r7 = r9.w
            r4.f86967v = r7
            float r7 = r9.f86925z
            r4.f86969y = r7
            int r7 = r9.f86906e
            r4.f86951e = r7
            int r7 = r9.f86907f
            r4.f86952f = r7
            z3.l r7 = r9.f86883E
            r4.f86929D = r7
            java.lang.String r7 = r9.f86896R
            r4.f86942Q = r7
            java.lang.String r7 = r9.f86897S
            r4.f86943R = r7
            int r7 = r9.f86898T
            r4.f86944S = r7
            java.lang.String r7 = r9.f86895Q
            r4.f86941P = r7
            java.lang.String r7 = r9.f86899U
            r4.f86945T = r7
            boolean r7 = r9.f86900V
            r4.f86946U = r7
            z3.r r7 = new z3.r
            r7.<init>(r4)
            r3[r8] = r7
            r19 = 1
            int r8 = r8 + 1
            r4 = r23
            r7 = r25
            goto L166
        L1eb:
            r23 = r4
            r25 = r7
            z3.N r4 = new z3.N
            r4.<init>(r1, r3)
            r0.add(r4)
            if (r24 <= 0) goto L222
            if (r5 != 0) goto L201
            boolean r3 = r21.isEmpty()
            if (r3 == 0) goto L222
        L201:
            r3 = r23[r27]
            r4 = r27
            z3.r r3 = e(r3, r5, r4)
            z3.r$a r3 = r3.a()
            r3.l = r1
            z3.r r4 = new z3.r
            r4.<init>(r3)
            z3.N r3 = new z3.N
            java.lang.String r5 = "main:audio"
            z3.r[] r4 = new p509z3.r[]{r4}
            r3.<init>(r5, r4)
            r0.add(r3)
        L222:
            if (r6 == 0) goto L255
            r3 = 0
        L225:
            int r4 = r6.size()
            if (r3 >= r4) goto L255
            java.lang.String r4 = "main:cc:"
            java.lang.String r4 = F9.c.a(r3, r4)
            java.lang.Object r5 = r6.get(r3)
            z3.r r5 = (p509z3.r) r5
            z3.r r5 = r13.b(r5)
            z3.r$a r5 = r5.a()
            r5.l = r1
            z3.r r7 = new z3.r
            r7.<init>(r5)
            z3.N r5 = new z3.N
            z3.r[] r7 = new p509z3.r[]{r7}
            r5.<init>(r4, r7)
            r0.add(r5)
            r4 = 1
            int r3 = r3 + r4
            goto L225
        L255:
            r4 = 1
            goto L273
        L257:
            r23 = r4
            r25 = r7
            r4 = 1
            z3.r[] r3 = new p509z3.r[r11]
            r6 = 0
        L25f:
            if (r6 >= r11) goto L26b
            r7 = r23[r6]
            z3.r r7 = e(r7, r5, r4)
            r3[r6] = r7
            int r6 = r6 + r4
            goto L25f
        L26b:
            z3.N r4 = new z3.N
            r4.<init>(r1, r3)
            r0.add(r4)
        L273:
            z3.N r3 = new z3.N
            z3.r$a r4 = new z3.r$a
            r4.<init>()
            r4.f86947a = r14
            java.lang.String r5 = p509z3.A.n(r16)
            r4.f86959n = r5
            r4.l = r1
            z3.r r1 = new z3.r
            r1.<init>(r4)
            z3.r[] r1 = new p509z3.r[]{r1}
            java.lang.String r4 = "main:id3"
            r3.<init>(r4, r1)
            r0.add(r3)
            r4 = 0
            z3.N[] r1 = new p509z3.N[r4]
            java.lang.Object[] r1 = r0.toArray(r1)
            z3.N[] r1 = (p509z3.N[]) r1
            int r0 = r0.indexOf(r3)
            int[] r0 = new int[]{r0}
            r2.w(r1, r0)
            goto L2b8
        L2aa:
            r25 = r7
            goto L2b8
        L2ad:
            r12 = r4
            r25 = r7
            r22 = r8
            r21 = r13
            r17 = r14
            r14 = r5
            r13 = r6
        L2b8:
            r21.size()
            java.util.ArrayList r10 = new java.util.ArrayList
            int r0 = r21.size()
            r10.<init>(r0)
            java.util.ArrayList r11 = new java.util.ArrayList
            int r0 = r21.size()
            r11.<init>(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r21.size()
            r0.<init>(r1)
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r2 = 0
        L2dc:
            int r3 = r21.size()
            if (r2 >= r3) goto L3e1
            r3 = r21
            java.lang.Object r4 = r3.get(r2)
            M3.m r4 = (M3.m) r4
            M3.m$a r4 = r4.f12218a
            java.lang.String r4 = r4.f12224c
            r4.getClass()
            boolean r5 = r1.add(r4)
            if (r5 != 0) goto L307
            r19 = 1
            r20 = r0
            r23 = r1
            r24 = r2
            r21 = r3
            r7 = r25
            r0 = r26
            goto L3d7
        L307:
            r10.clear()
            r11.clear()
            r0.clear()
            r5 = 0
            r18 = 1
        L313:
            int r6 = r3.size()
            if (r5 >= r6) goto L354
            java.lang.Object r6 = r3.get(r5)
            M3.m r6 = (M3.m) r6
            M3.m$a r6 = r6.f12218a
            java.lang.String r6 = r6.f12224c
            boolean r6 = r4.equals(r6)
            if (r6 == 0) goto L351
            java.lang.Object r6 = r3.get(r5)
            M3.m r6 = (M3.m) r6
            M3.m$a r7 = r6.f12218a
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            r0.add(r8)
            r10.add(r6)
            z3.r r6 = r7.f12222a
            r11.add(r6)
            java.lang.String r6 = r6.f86912k
            r7 = 1
            int r6 = C3.d0.t(r7, r6)
            if (r6 < r7) goto L34b
            r6 = r7
            goto L34c
        L34b:
            r6 = 0
        L34c:
            r6 = r18 & r6
            r18 = r6
            goto L352
        L351:
            r7 = 1
        L352:
            int r5 = r5 + r7
            goto L313
        L354:
            java.lang.String r5 = "audio:"
            java.lang.String r4 = r5.concat(r4)
            r5 = 0
            M3.m[] r6 = new M3.m[r5]
            int r7 = C3.d0.f1720a
            java.lang.Object[] r6 = r10.toArray(r6)
            M3.m[] r6 = (M3.m[]) r6
            z3.r[] r7 = new p509z3.r[r5]
            java.lang.Object[] r5 = r11.toArray(r7)
            z3.r[] r5 = (p509z3.r[]) r5
            r21 = r3
            r3 = r6
            java.util.List r6 = java.util.Collections.EMPTY_LIST
            r7 = r2
            r2 = 1
            r8 = r1
            r1 = r4
            r4 = r5
            r5 = 0
            r20 = r0
            r24 = r7
            r23 = r8
            r7 = r25
            r0 = r26
            r8 = r28
            L3.m r2 = r0.c(r1, r2, r3, r4, r5, r6, r7, r8)
            int[] r3 = Yf.b.n1(r20)
            r12.add(r3)
            r15.add(r2)
            if (r22 == 0) goto L3d5
            if (r18 == 0) goto L3d5
            z3.N r3 = new z3.N
            java.lang.String r4 = ":id3"
            java.lang.String r4 = A.c.d(r1, r4)
            z3.r$a r5 = new z3.r$a
            r5.<init>()
            r5.f86947a = r14
            java.lang.String r6 = p509z3.A.n(r16)
            r5.f86959n = r6
            r5.l = r1
            z3.r r6 = new z3.r
            r6.<init>(r5)
            z3.r[] r5 = new p509z3.r[]{r6}
            r3.<init>(r4, r5)
            r4 = 0
            z3.r[] r5 = new p509z3.r[r4]
            java.lang.Object[] r4 = r11.toArray(r5)
            z3.r[] r4 = (p509z3.r[]) r4
            z3.N r5 = new z3.N
            r5.<init>(r1, r4)
            z3.N[] r1 = new p509z3.N[]{r5, r3}
            r19 = 1
            int[] r3 = new int[]{r19}
            r2.w(r1, r3)
            goto L3d7
        L3d5:
            r19 = 1
        L3d7:
            int r2 = r24 + 1
            r25 = r7
            r0 = r20
            r1 = r23
            goto L2dc
        L3e1:
            r0 = r26
            r7 = r25
            int r1 = r15.size()
            r0.f11460Y = r1
            r17.size()
            java.util.ArrayList r10 = new java.util.ArrayList
            int r1 = r17.size()
            r10.<init>(r1)
            java.util.ArrayList r11 = new java.util.ArrayList
            int r1 = r17.size()
            r11.<init>(r1)
            java.util.ArrayList r14 = new java.util.ArrayList
            int r1 = r17.size()
            r14.<init>(r1)
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r2 = 0
        L40f:
            int r3 = r17.size()
            if (r2 >= r3) goto L4d5
            r3 = r17
            java.lang.Object r4 = r3.get(r2)
            M3.m r4 = (M3.m) r4
            M3.m$a r4 = r4.f12218a
            java.lang.String r4 = r4.f12224c
            r4.getClass()
            boolean r5 = r1.add(r4)
            if (r5 != 0) goto L435
            r16 = r1
            r18 = r2
            r17 = r3
            r4 = 0
            r19 = 1
            goto L4cf
        L435:
            r10.clear()
            r11.clear()
            r14.clear()
            r5 = 0
        L43f:
            int r6 = r3.size()
            if (r5 >= r6) goto L471
            java.lang.Object r6 = r3.get(r5)
            M3.m r6 = (M3.m) r6
            M3.m$a r6 = r6.f12218a
            java.lang.String r6 = r6.f12224c
            boolean r6 = r4.equals(r6)
            if (r6 == 0) goto L46c
            java.lang.Object r6 = r3.get(r5)
            M3.m r6 = (M3.m) r6
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            r14.add(r8)
            r10.add(r6)
            M3.m$a r6 = r6.f12218a
            z3.r r6 = r6.f12222a
            r11.add(r6)
        L46c:
            r19 = 1
            int r5 = r5 + 1
            goto L43f
        L471:
            java.lang.String r5 = "subtitle:"
            java.lang.String r4 = r5.concat(r4)
            r5 = 0
            z3.r[] r6 = new p509z3.r[r5]
            java.lang.Object[] r6 = r11.toArray(r6)
            z3.r[] r6 = (p509z3.r[]) r6
            M3.m[] r8 = new M3.m[r5]
            int r5 = C3.d0.f1720a
            java.lang.Object[] r5 = r10.toArray(r8)
            M3.m[] r5 = (M3.m[]) r5
            Uf.E$b r8 = Uf.E.f22670b
            r8 = r1
            r1 = r4
            r4 = r6
            Uf.l0 r6 = Uf.l0.f22820e
            r9 = r2
            r2 = 3
            r17 = r3
            r3 = r5
            r5 = 0
            r16 = r8
            r18 = r9
            r8 = r28
            L3.m r2 = r0.c(r1, r2, r3, r4, r5, r6, r7, r8)
            int[] r3 = Yf.b.n1(r14)
            r12.add(r3)
            r15.add(r2)
            int r3 = r4.length
            z3.r[] r5 = new p509z3.r[r3]
            r6 = 0
        L4af:
            if (r6 >= r3) goto L4be
            r8 = r4[r6]
            z3.r r8 = r13.b(r8)
            r5[r6] = r8
            r19 = 1
            int r6 = r6 + 1
            goto L4af
        L4be:
            r19 = 1
            z3.N r3 = new z3.N
            r3.<init>(r1, r5)
            z3.N[] r1 = new p509z3.N[]{r3}
            r4 = 0
            int[] r3 = new int[r4]
            r2.w(r1, r3)
        L4cf:
            int r2 = r18 + 1
            r1 = r16
            goto L40f
        L4d5:
            r4 = 0
            L3.m[] r1 = new L3.m[r4]
            java.lang.Object[] r1 = r15.toArray(r1)
            L3.m[] r1 = (L3.m[]) r1
            r0.f11458W = r1
            int[][] r1 = new int[r4][]
            java.lang.Object[] r1 = r12.toArray(r1)
            int[][] r1 = (int[][]) r1
            L3.m[] r1 = r0.f11458W
            int r1 = r1.length
            r0.f11456U = r1
            r1 = r4
        L4ee:
            int r2 = r0.f11460Y
            if (r1 >= r2) goto L4fd
            L3.m[] r2 = r0.f11458W
            r2 = r2[r1]
            L3.f r2 = r2.f11502d
            r12 = 1
            r2.l = r12
            int r1 = r1 + r12
            goto L4ee
        L4fd:
            L3.m[] r1 = r0.f11458W
            int r2 = r1.length
            r11 = r4
        L501:
            if (r11 >= r2) goto L51f
            r3 = r1[r11]
            boolean r4 = r3.f11509g0
            if (r4 != 0) goto L51a
            androidx.media3.exoplayer.f$a r4 = new androidx.media3.exoplayer.f$a
            r4.<init>()
            long r5 = r3.f11524s0
            r4.f31988a = r5
            androidx.media3.exoplayer.f r5 = new androidx.media3.exoplayer.f
            r5.<init>(r4)
            r3.a(r5)
        L51a:
            r19 = 1
            int r11 = r11 + 1
            goto L501
        L51f:
            L3.m[] r1 = r0.f11458W
            r0.f11459X = r1
            return
    }

    @Override // R3.InterfaceC1870u
    public final void discardBuffer(long r9, boolean r11) {
            r8 = this;
            L3.m[] r8 = r8.f11459X
            int r0 = r8.length
            r1 = 0
            r2 = r1
        L5:
            if (r2 >= r0) goto L2b
            r3 = r8[r2]
            boolean r4 = r3.f11507f0
            if (r4 == 0) goto L28
            boolean r4 = r3.t()
            if (r4 == 0) goto L14
            goto L28
        L14:
            L3.m$b[] r4 = r3.f11494Y
            int r4 = r4.length
            r5 = r1
        L18:
            if (r5 >= r4) goto L28
            L3.m$b[] r6 = r3.f11494Y
            r6 = r6[r5]
            boolean[] r7 = r3.f11522q0
            boolean r7 = r7[r5]
            r6.i(r9, r11, r7)
            int r5 = r5 + 1
            goto L18
        L28:
            int r2 = r2 + 1
            goto L5
        L2b:
            return
    }

    @Override // R3.InterfaceC1870u
    public final long g(U3.q[] r38, boolean[] r39, R3.J[] r40, boolean[] r41, long r42) {
            r37 = this;
            r0 = r37
            r1 = r38
            r2 = r40
            r4 = r42
            int r3 = r1.length
            int[] r12 = new int[r3]
            int r3 = r1.length
            int[] r13 = new int[r3]
            r3 = 0
        Lf:
            int r6 = r1.length
            java.util.IdentityHashMap<R3.J, java.lang.Integer> r15 = r0.f11473k
            r7 = -1
            if (r3 >= r6) goto L4d
            r6 = r2[r3]
            if (r6 != 0) goto L1b
            r6 = r7
            goto L25
        L1b:
            java.lang.Object r6 = r15.get(r6)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
        L25:
            r12[r3] = r6
            r13[r3] = r7
            r6 = r1[r3]
            if (r6 == 0) goto L4a
            z3.N r6 = r6.getTrackGroup()
            r8 = 0
        L32:
            L3.m[] r9 = r0.f11458W
            int r10 = r9.length
            if (r8 >= r10) goto L4a
            r9 = r9[r8]
            r9.l()
            R3.T r9 = r9.f11517l0
            int r9 = r9.b(r6)
            if (r9 == r7) goto L47
            r13[r3] = r8
            goto L4a
        L47:
            int r8 = r8 + 1
            goto L32
        L4a:
            int r3 = r3 + 1
            goto Lf
        L4d:
            r15.clear()
            int r3 = r1.length
            R3.J[] r6 = new R3.J[r3]
            int r8 = r1.length
            R3.J[] r9 = new R3.J[r8]
            int r10 = r1.length
            U3.q[] r11 = new U3.q[r10]
            r16 = 0
            L3.m[] r14 = r0.f11458W
            int r14 = r14.length
            L3.m[] r14 = new L3.m[r14]
            r17 = r8
            r19 = r9
            r8 = r16
            r9 = r8
            r18 = r9
        L69:
            L3.m[] r7 = r0.f11458W
            int r7 = r7.length
            if (r8 >= r7) goto L37b
            r21 = r3
            r7 = r16
        L72:
            int r3 = r1.length
            r22 = r6
            if (r7 >= r3) goto L90
            r3 = r12[r7]
            if (r3 != r8) goto L7e
            r3 = r2[r7]
            goto L7f
        L7e:
            r3 = 0
        L7f:
            r19[r7] = r3
            r3 = r13[r7]
            if (r3 != r8) goto L88
            r6 = r1[r7]
            goto L89
        L88:
            r6 = 0
        L89:
            r11[r7] = r6
            int r7 = r7 + 1
            r6 = r22
            goto L72
        L90:
            L3.m[] r3 = r0.f11458W
            r3 = r3[r8]
            r3.l()
            int r7 = r3.f11511h0
            r23 = 0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r24 = r8
            java.lang.String r8 = " selectTracks() "
            r6.<init>(r8)
            java.lang.String r8 = r3.f11496a
            r6.append(r8)
            java.lang.String r8 = ", positionUs: "
            r6.append(r8)
            r6.append(r4)
            java.lang.String r8 = ", forceReset: "
            r6.append(r8)
            r6.append(r9)
            java.lang.String r8 = ", oldEnabledTrackGroupCount: "
            r6.append(r8)
            r6.append(r7)
            java.lang.String r8 = ", enabledTrackGroupCount: "
            r6.append(r8)
            int r8 = r3.f11511h0
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            C3.C1005x.b(r6)
            r6 = r16
        Ld4:
            if (r6 >= r10) goto L13f
            r25 = r19[r6]
            r26 = 1
            r8 = r25
            L3.j r8 = (L3.j) r8
            if (r8 == 0) goto Leb
            r25 = r11[r6]
            if (r25 == 0) goto Le8
            boolean r25 = r39[r6]
            if (r25 != 0) goto Leb
        Le8:
            r25 = r6
            goto Lf3
        Leb:
            r25 = r6
            r27 = r7
            r28 = r9
            r7 = -1
            goto L138
        Lf3:
            int r6 = r3.f11511h0
            int r6 = r6 + (-1)
            r3.f11511h0 = r6
            int r6 = r8.f11479c
            r27 = r7
            r7 = -1
            if (r6 == r7) goto L134
            L3.m r6 = r8.f11478b
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r28 = r9
            java.lang.String r9 = "unbindSampleQueue() trackGroupIndex: "
            r7.<init>(r9)
            int r9 = r8.f11477a
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            C3.C1005x.b(r7)
            r6.l()
            int[] r7 = r6.f11519n0
            r7.getClass()
            int[] r7 = r6.f11519n0
            r7 = r7[r9]
            if (r7 < 0) goto L130
            boolean[] r9 = r6.f11522q0
            boolean r9 = r9[r7]
            F3.m.y(r9)
            boolean[] r6 = r6.f11522q0
            r6[r7] = r16
        L130:
            r7 = -1
            r8.f11479c = r7
            goto L136
        L134:
            r28 = r9
        L136:
            r19[r25] = r23
        L138:
            int r6 = r25 + 1
            r7 = r27
            r9 = r28
            goto Ld4
        L13f:
            r27 = r7
            r28 = r9
            r7 = -1
            r26 = 1
            if (r28 != 0) goto L159
            boolean r6 = r3.f11527v0
            if (r6 == 0) goto L14f
            if (r27 != 0) goto L156
            goto L159
        L14f:
            long r8 = r3.f11524s0
            int r6 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r6 == 0) goto L156
            goto L159
        L156:
            r6 = r16
            goto L15b
        L159:
            r6 = r26
        L15b:
            L3.f r8 = r3.f11502d
            U3.q r9 = r8.f11411r
            r25 = r11
            r27 = r12
            r7 = r16
            r11 = r9
        L166:
            M3.b r12 = r8.f11401g
            r29 = r13
            M3.m[] r13 = r8.f11399e
            if (r7 >= r10) goto L1fc
            r30 = r7
            r7 = r25[r30]
            if (r7 != 0) goto L178
            r31 = r10
            goto L1f2
        L178:
            r31 = r10
            R3.T r10 = r3.f11517l0
            r32 = r13
            z3.N r13 = r7.getTrackGroup()
            int r10 = r10.b(r13)
            int r13 = r3.f11520o0
            if (r10 != r13) goto L1b9
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r13 = "selectTracks() index: "
            r11.<init>(r13)
            int r13 = r7.getSelectedIndexInTrackGroup()
            r11.append(r13)
            java.lang.String r13 = " seekRequired: "
            r11.append(r13)
            r11.append(r6)
            java.lang.String r11 = r11.toString()
            C3.C1005x.b(r11)
            U3.q r11 = r8.f11411r
            int r11 = r11.getSelectedIndexInTrackGroup()
            r11 = r32[r11]
            android.net.Uri r11 = r11.c()
            r12.b(r11)
            r8.f11411r = r7
            r11 = r7
        L1b9:
            r7 = r19[r30]
            if (r7 != 0) goto L1f2
            int r7 = r3.f11511h0
            int r7 = r7 + 1
            r3.f11511h0 = r7
            L3.j r7 = new L3.j
            r7.<init>(r3, r10)
            r19[r30] = r7
            r41[r30] = r26
            int[] r12 = r3.f11519n0
            if (r12 == 0) goto L1f2
            r7.b()
            int[] r7 = r3.f11519n0
            r7 = r7[r10]
            if (r6 != 0) goto L1f2
            if (r7 < 0) goto L1f2
            L3.m$b[] r6 = r3.f11494Y
            r6 = r6[r7]
            int r7 = r6.p()
            if (r7 == 0) goto L1ef
            r7 = r26
            boolean r6 = r6.A(r4, r7)
            if (r6 != 0) goto L1ef
            r7 = 1
            goto L1f1
        L1ef:
            r7 = r16
        L1f1:
            r6 = r7
        L1f2:
            int r7 = r30 + 1
            r13 = r29
            r10 = r31
            r26 = 1
            goto L166
        L1fc:
            r31 = r10
            r32 = r13
            int r7 = r3.f11511h0
            java.util.ArrayList<L3.g> r10 = r3.f11486L
            if (r7 != 0) goto L254
            U3.q r7 = r8.f11411r
            int r7 = r7.getSelectedIndexInTrackGroup()
            r7 = r32[r7]
            android.net.Uri r7 = r7.c()
            r12.b(r7)
            r7 = r23
            r8.f11407n = r7
            r3.f11514j0 = r7
            r7 = 1
            r3.f11526u0 = r7
            r10.clear()
            V3.j r9 = r3.l
            boolean r10 = r9.b()
            if (r10 == 0) goto L240
            boolean r10 = r3.f11507f0
            if (r10 == 0) goto L23c
            L3.m$b[] r10 = r3.f11494Y
            int r11 = r10.length
            r12 = r16
        L232:
            if (r12 >= r11) goto L23c
            r13 = r10[r12]
            r13.j()
            int r12 = r12 + 1
            goto L232
        L23c:
            r9.a()
            goto L243
        L240:
            r3.x()
        L243:
            r13 = r14
            r14 = r3
            r3 = r17
            r17 = r13
            r13 = r8
            r33 = r21
            r34 = r22
            r36 = r24
            r20 = -1
            goto L2e8
        L254:
            r7 = 1
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L2bc
            boolean r9 = java.util.Objects.equals(r11, r9)
            if (r9 != 0) goto L2bc
            boolean r9 = r3.f11527v0
            if (r9 != 0) goto L2a9
            r9 = 0
            int r12 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r12 >= 0) goto L26c
            long r9 = -r4
        L26c:
            L3.g r12 = r3.r()
            r13 = r11
            S3.e[] r11 = r8.b(r12, r4)
            r23 = r6
            r26 = r7
            r6 = r9
            r10 = r8
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r30 = r10
            java.util.List<L3.g> r10 = r3.f11487M
            r35 = r17
            r33 = r21
            r34 = r22
            r36 = r24
            r20 = -1
            r17 = r14
            r14 = r3
            r3 = r13
            r13 = r30
            r3.b(r4, r6, r8, r10, r11)
            z3.r r6 = r12.f19107d
            z3.N r7 = r13.f11402h
            int r6 = r7.b(r6)
            int r3 = r3.getSelectedIndexInTrackGroup()
            if (r3 == r6) goto L2a7
            r7 = 1
            goto L2b7
        L2a7:
            r7 = 1
            goto L2cc
        L2a9:
            r13 = r8
            r35 = r17
            r33 = r21
            r34 = r22
            r36 = r24
            r20 = -1
            r17 = r14
            r14 = r3
        L2b7:
            r14.f11526u0 = r7
            r8 = r7
            r9 = r8
            goto L2d0
        L2bc:
            r23 = r6
            r13 = r8
            r35 = r17
            r33 = r21
            r34 = r22
            r36 = r24
            r20 = -1
            r17 = r14
            r14 = r3
        L2cc:
            r8 = r23
            r9 = r28
        L2d0:
            if (r8 == 0) goto L2e5
            r14.y(r4, r9)
            r6 = r16
            r3 = r35
        L2d9:
            if (r6 >= r3) goto L2e7
            r9 = r19[r6]
            if (r9 == 0) goto L2e1
            r41[r6] = r7
        L2e1:
            int r6 = r6 + 1
            r7 = 1
            goto L2d9
        L2e5:
            r3 = r35
        L2e7:
            r6 = r8
        L2e8:
            java.util.ArrayList<L3.j> r7 = r14.f11491V
            r7.clear()
            r8 = r16
        L2ef:
            if (r8 >= r3) goto L2fd
            r9 = r19[r8]
            if (r9 == 0) goto L2fa
            L3.j r9 = (L3.j) r9
            r7.add(r9)
        L2fa:
            int r8 = r8 + 1
            goto L2ef
        L2fd:
            r8 = 1
            r14.f11527v0 = r8
            r7 = r16
            r8 = r7
        L303:
            int r9 = r1.length
            if (r7 >= r9) goto L334
            r9 = r19[r7]
            r10 = r29[r7]
            r11 = r36
            if (r10 != r11) goto L31e
            r9.getClass()
            r10 = r34
            r10[r7] = r9
            java.lang.Integer r8 = java.lang.Integer.valueOf(r11)
            r15.put(r9, r8)
            r8 = 1
            goto L32d
        L31e:
            r10 = r34
            r12 = r27[r7]
            if (r12 != r11) goto L32d
            if (r9 != 0) goto L328
            r9 = 1
            goto L32a
        L328:
            r9 = r16
        L32a:
            F3.m.y(r9)
        L32d:
            int r7 = r7 + 1
            r34 = r10
            r36 = r11
            goto L303
        L334:
            r10 = r34
            r11 = r36
            r7 = r18
            if (r8 == 0) goto L366
            r17[r7] = r14
            int r18 = r7 + 1
            if (r7 != 0) goto L35b
            r7 = 1
            r13.l = r7
            if (r6 != 0) goto L350
            L3.m[] r6 = r0.f11459X
            int r8 = r6.length
            if (r8 == 0) goto L350
            r6 = r6[r16]
            if (r14 == r6) goto L366
        L350:
            L3.p r6 = r0.l
            java.lang.Object r6 = r6.f11556a
            android.util.SparseArray r6 = (android.util.SparseArray) r6
            r6.clear()
            r9 = r7
            goto L368
        L35b:
            r7 = 1
            int r6 = r0.f11460Y
            if (r11 >= r6) goto L362
            r8 = r7
            goto L364
        L362:
            r8 = r16
        L364:
            r13.l = r8
        L366:
            r9 = r28
        L368:
            int r8 = r11 + 1
            r6 = r10
            r14 = r17
            r11 = r25
            r12 = r27
            r13 = r29
            r10 = r31
            r17 = r3
            r3 = r33
            goto L69
        L37b:
            r8 = r3
            r10 = r6
            r17 = r14
            r6 = r16
            r7 = r18
            java.lang.System.arraycopy(r10, r6, r2, r6, r8)
            r1 = r17
            java.lang.Object[] r1 = C3.d0.P(r1, r7)
            L3.m[] r1 = (L3.m[]) r1
            r0.f11459X = r1
            Uf.l0 r1 = Uf.E.A(r1)
            I.W r2 = new I.W
            r3 = 3
            r2.<init>(r3)
            java.util.AbstractList r2 = Uf.S.a(r2, r1)
            com.apple.android.music.library3.W r3 = r0.f11474x
            r3.getClass()
            R3.h r3 = new R3.h
            r3.<init>(r1, r2)
            r0.f11461Z = r3
            return r4
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
            r2 = this;
            R3.h r2 = r2.f11461Z
            long r0 = r2.getBufferedPositionUs()
            return r0
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
            r2 = this;
            R3.h r2 = r2.f11461Z
            long r0 = r2.getNextLoadPositionUs()
            return r0
    }

    @Override // R3.InterfaceC1870u
    public final R3.T getTrackGroups() {
            r0 = this;
            R3.T r0 = r0.f11457V
            r0.getClass()
            return r0
    }

    @Override // R3.InterfaceC1870u
    public final void h() {
            r6 = this;
            boolean r0 = r6.f11451H
            if (r0 == 0) goto L35
            boolean r0 = r6.f11465b0
            if (r0 != 0) goto L35
            r0 = 1
            r6.f11465b0 = r0
            L3.m[] r6 = r6.f11458W
            int r1 = r6.length
            r2 = 0
        Lf:
            if (r2 >= r1) goto L35
            r3 = r6[r2]
            int r4 = r3.f11498b
            if (r4 != r0) goto L32
            L3.f r3 = r3.f11502d
            U3.q r4 = r3.f11411r
            int r4 = r4.getSelectedIndexInTrackGroup()
            M3.m[] r5 = r3.f11399e
            r4 = r5[r4]
            android.net.Uri r4 = r4.c()
            M3.b r3 = r3.f11401g
            boolean r5 = r3.n(r4)
            if (r5 != 0) goto L32
            r3.q(r4)
        L32:
            int r2 = r2 + 1
            goto Lf
        L35:
            return
    }

    @Override // R3.InterfaceC1870u
    public final long i(long r14, I3.A0 r16) {
            r13 = this;
            L3.m[] r13 = r13.f11459X
            int r0 = r13.length
            r1 = 0
        L4:
            if (r1 >= r0) goto L77
            r2 = r13[r1]
            int r3 = r2.f11503d0
            r4 = 2
            if (r3 != r4) goto L74
            L3.f r13 = r2.f11502d
            U3.q r0 = r13.f11411r
            int r0 = r0.getSelectedIndex()
            M3.m[] r1 = r13.f11399e
            int r2 = r1.length
            r3 = 1
            M3.b r4 = r13.f11401g
            if (r0 >= r2) goto L31
            r2 = -1
            if (r0 == r2) goto L31
            U3.q r13 = r13.f11411r
            int r13 = r13.getSelectedIndexInTrackGroup()
            r13 = r1[r13]
            android.net.Uri r13 = r13.c()
            M3.d r13 = r4.g(r13, r3)
            goto L32
        L31:
            r13 = 0
        L32:
            if (r13 == 0) goto L77
            Uf.E r0 = r13.f12028r
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L3d
            goto L77
        L3d:
            long r1 = r4.f11984U
            long r4 = r13.f12019h
            long r4 = r4 - r1
            long r7 = r14 - r4
            java.lang.Long r1 = java.lang.Long.valueOf(r7)
            int r1 = C3.d0.d(r0, r1, r3)
            java.lang.Object r2 = r0.get(r1)
            M3.d$e r2 = (M3.d.e) r2
            long r9 = r2.f12088e
            boolean r13 = r13.f12130c
            if (r13 == 0) goto L6c
            int r13 = r0.size()
            int r13 = r13 - r3
            if (r1 == r13) goto L6c
            int r1 = r1 + r3
            java.lang.Object r13 = r0.get(r1)
            M3.d$e r13 = (M3.d.e) r13
            long r0 = r13.f12088e
            r11 = r0
        L69:
            r6 = r16
            goto L6e
        L6c:
            r11 = r9
            goto L69
        L6e:
            long r0 = r6.a(r7, r9, r11)
            long r0 = r0 + r4
            return r0
        L74:
            int r1 = r1 + 1
            goto L4
        L77:
            return r14
    }

    @Override // R3.K
    public final boolean isLoading() {
            r0 = this;
            R3.h r0 = r0.f11461Z
            boolean r0 = r0.isLoading()
            return r0
    }

    @Override // R3.InterfaceC1870u
    public final void maybeThrowPrepareError() throws java.io.IOException {
            r4 = this;
            L3.m[] r4 = r4.f11458W
            int r0 = r4.length
            r1 = 0
        L4:
            if (r1 >= r0) goto L1f
            r2 = r4[r1]
            r2.v()
            boolean r3 = r2.f11528w0
            if (r3 == 0) goto L1c
            boolean r2 = r2.f11509g0
            if (r2 == 0) goto L14
            goto L1c
        L14:
            java.lang.String r4 = "Loading finished before preparation is complete."
            r0 = 0
            z3.B r4 = p509z3.B.a(r0, r4)
            throw r4
        L1c:
            int r1 = r1 + 1
            goto L4
        L1f:
            return
    }

    @Override // M3.j
    public final void onPlaylistChanged() {
            r12 = this;
            L3.m[] r0 = r12.f11458W
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L5:
            if (r3 >= r1) goto L8a
            r4 = r0[r3]
            java.util.ArrayList<L3.g> r5 = r4.f11486L
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L13
            goto L86
        L13:
            java.lang.Object r5 = Re.M.d(r5)
            L3.g r5 = (L3.g) r5
            L3.f r6 = r4.f11502d
            int r7 = r6.c(r5)
            r8 = 1
            if (r7 != r8) goto L66
            boolean r4 = r5.c()
            if (r4 != 0) goto L86
            r4 = -1
            int r7 = r5.f11439o
            if (r7 == r4) goto L2e
            goto L2f
        L2e:
            r8 = r2
        L2f:
            F3.m.y(r8)
            M3.b r4 = r6.f11401g
            android.net.Uri r6 = r5.f11437m
            M3.d r4 = r4.g(r6, r2)
            r4.getClass()
            long r8 = r5.f19115j
            long r10 = r4.f12022k
            long r8 = r8 - r10
            int r6 = (int) r8
            if (r6 >= 0) goto L48
            r6 = 0
            goto L63
        L48:
            Uf.E r8 = r4.f12028r
            int r9 = r8.size()
            if (r6 >= r9) goto L59
            java.lang.Object r4 = r8.get(r6)
            M3.d$e r4 = (M3.d.e) r4
            Uf.E r4 = r4.f12083y
            goto L5b
        L59:
            Uf.E r4 = r4.f12029s
        L5b:
            java.lang.Object r4 = r4.get(r7)
            M3.d$c r4 = (M3.d.c) r4
            long r6 = r4.f12086c
        L63:
            r5.f11434K = r6
            goto L86
        L66:
            if (r7 != 0) goto L74
            android.os.Handler r6 = r4.f11490U
            J4.E1 r7 = new J4.E1
            r8 = 2
            r7.<init>(r4, r8, r5)
            r6.post(r7)
            goto L86
        L74:
            r5 = 2
            if (r7 != r5) goto L86
            boolean r5 = r4.f11528w0
            if (r5 != 0) goto L86
            V3.j r4 = r4.l
            boolean r5 = r4.b()
            if (r5 == 0) goto L86
            r4.a()
        L86:
            int r3 = r3 + 1
            goto L5
        L8a:
            R3.u$a r0 = r12.f11455T
            r0.c(r12)
            return
    }

    @Override // R3.InterfaceC1870u
    public final long readDiscontinuity() {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
    }

    @Override // R3.K
    public final void reevaluateBuffer(long r1) {
            r0 = this;
            R3.h r0 = r0.f11461Z
            r0.reevaluateBuffer(r1)
            return
    }

    @Override // R3.InterfaceC1870u
    public final long seekToUs(long r5) {
            r4 = this;
            L3.m[] r0 = r4.f11459X
            int r1 = r0.length
            if (r1 <= 0) goto L25
            r1 = 0
            r0 = r0[r1]
            boolean r0 = r0.y(r5, r1)
            r1 = 1
        Ld:
            L3.m[] r2 = r4.f11459X
            int r3 = r2.length
            if (r1 >= r3) goto L1a
            r2 = r2[r1]
            r2.y(r5, r0)
            int r1 = r1 + 1
            goto Ld
        L1a:
            if (r0 == 0) goto L25
            L3.p r4 = r4.l
            java.lang.Object r4 = r4.f11556a
            android.util.SparseArray r4 = (android.util.SparseArray) r4
            r4.clear()
        L25:
            return r5
    }
}
