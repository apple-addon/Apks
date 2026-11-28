package androidx.media3.exoplayer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z3.M.b f31991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z3.M.d f31992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J3.InterfaceC1326a f31993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3.InterfaceC1001t f31994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I3.W f31995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f31996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f31997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f31998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.media3.exoplayer.ExoPlayer.c f31999i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public I3.d0 f32000j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public I3.d0 f32001k;
    public I3.d0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public I3.d0 f32002m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public I3.d0 f32003n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f32004o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public java.lang.Object f32005p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f32006q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public java.util.ArrayList f32007r;

    public g(J3.InterfaceC1326a r2, C3.InterfaceC1001t r3, I3.W r4) {
            r1 = this;
            androidx.media3.exoplayer.ExoPlayer$c r0 = androidx.media3.exoplayer.ExoPlayer.c.f31642a
            r1.<init>()
            r1.f31993c = r2
            r1.f31994d = r3
            r1.f31995e = r4
            r1.f31999i = r0
            z3.M$b r2 = new z3.M$b
            r2.<init>()
            r1.f31991a = r2
            z3.M$d r2 = new z3.M$d
            r2.<init>()
            r1.f31992b = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f32007r = r2
            return
    }

    public static R3.InterfaceC1871v.b q(p509z3.M r14, java.lang.Object r15, long r16, long r18, z3.M.d r20, z3.M.b r21) {
            r0 = r16
            r2 = r20
            r4 = r21
            r14.g(r15, r4)
            int r5 = r4.f86506c
            r14.n(r5, r2)
            int r5 = r14.b(r15)
            r7 = r15
        L13:
            z3.a r3 = r4.f86510g
            int r3 = r3.f86701a
            r6 = -1
            if (r3 == 0) goto L6d
            r8 = 1
            r9 = 0
            if (r3 != r8) goto L24
            boolean r10 = r4.g(r9)
            if (r10 != 0) goto L6d
        L24:
            z3.a r10 = r4.f86510g
            int r10 = r10.f86704d
            boolean r10 = r4.h(r10)
            if (r10 == 0) goto L6d
            r10 = 0
            int r12 = r4.c(r10)
            if (r12 == r6) goto L37
            goto L6d
        L37:
            long r12 = r4.f86507d
            int r12 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r12 != 0) goto L3e
            goto L5e
        L3e:
            int r12 = r3 + (-1)
            boolean r12 = r4.g(r12)
            if (r12 == 0) goto L48
            r12 = 2
            goto L49
        L48:
            r12 = r8
        L49:
            int r3 = r3 - r12
        L4a:
            if (r9 > r3) goto L58
            z3.a r12 = r4.f86510g
            z3.a$a r12 = r12.a(r9)
            long r12 = r12.f86727j
            long r10 = r10 + r12
            int r9 = r9 + 1
            goto L4a
        L58:
            long r12 = r4.f86507d
            int r3 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r3 > 0) goto L6d
        L5e:
            int r3 = r2.f86546p
            if (r5 > r3) goto L6d
            r14.f(r5, r4, r8)
            java.lang.Object r7 = r4.f86505b
            r7.getClass()
            int r5 = r5 + 1
            goto L13
        L6d:
            r14.g(r7, r4)
            int r8 = r4.c(r0)
            if (r8 != r6) goto L82
            int r14 = r4.b(r0)
            R3.v$b r0 = new R3.v$b
            r10 = r18
            r0.<init>(r7, r10, r14)
            return r0
        L82:
            r10 = r18
            int r9 = r4.f(r8)
            R3.v$b r6 = new R3.v$b
            r12 = -1
            r6.<init>(r7, r8, r9, r10, r12)
            return r6
    }

    public final I3.d0 a() {
            r3 = this;
            I3.d0 r0 = r3.f32000j
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            I3.d0 r2 = r3.f32001k
            if (r0 != r2) goto Le
            I3.d0 r2 = r0.f7030m
            r3.f32001k = r2
        Le:
            I3.d0 r2 = r3.l
            if (r0 != r2) goto L16
            I3.d0 r2 = r0.f7030m
            r3.l = r2
        L16:
            r0.i()
            int r0 = r3.f32004o
            int r0 = r0 + (-1)
            r3.f32004o = r0
            if (r0 != 0) goto L31
            r3.f32002m = r1
            I3.d0 r0 = r3.f32000j
            java.lang.Object r1 = r0.f7020b
            r3.f32005p = r1
            I3.e0 r0 = r0.f7025g
            R3.v$b r0 = r0.f7045a
            long r0 = r0.f16828d
            r3.f32006q = r0
        L31:
            I3.d0 r0 = r3.f32000j
            I3.d0 r0 = r0.f7030m
            r3.f32000j = r0
            r3.m()
            I3.d0 r3 = r3.f32000j
            return r3
    }

    public final void b() {
            r3 = this;
            int r0 = r3.f32004o
            if (r0 != 0) goto L5
            return
        L5:
            I3.d0 r0 = r3.f32000j
            r0.getClass()
            java.lang.Object r1 = r0.f7020b
            r3.f32005p = r1
            I3.e0 r1 = r0.f7025g
            R3.v$b r1 = r1.f7045a
            long r1 = r1.f16828d
            r3.f32006q = r1
        L16:
            if (r0 == 0) goto L1e
            r0.i()
            I3.d0 r0 = r0.f7030m
            goto L16
        L1e:
            r0 = 0
            r3.f32000j = r0
            r3.f32002m = r0
            r3.f32001k = r0
            r3.l = r0
            r0 = 0
            r3.f32004o = r0
            r3.m()
            return
    }

    public final I3.e0 c(p509z3.M r21, I3.d0 r22, long r23) {
            r20 = this;
            r0 = r20
            r1 = r21
            r9 = r22
            I3.e0 r10 = r9.f7025g
            R3.v$b r11 = r10.f7045a
            java.lang.Object r2 = r11.f16825a
            int r2 = r1.b(r2)
            int r5 = r0.f31997g
            boolean r6 = r0.f31998h
            z3.M$b r3 = r0.f31991a
            z3.M$d r4 = r0.f31992b
            int r2 = r1.d(r2, r3, r4, r5, r6)
            r3 = -1
            if (r2 != r3) goto L20
            goto L6e
        L20:
            z3.M$b r12 = r0.f31991a
            r13 = 1
            z3.M$b r3 = r1.f(r2, r12, r13)
            int r4 = r3.f86506c
            java.lang.Object r3 = r12.f86505b
            r3.getClass()
            long r5 = r11.f16828d
            z3.M$d r7 = r0.f31992b
            r14 = 0
            z3.M$d r8 = r1.m(r4, r7, r14)
            int r8 = r8.f86545o
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r8 != r2) goto La5
            int r2 = r12.f86506c
            long r5 = r12.f86507d
            int r3 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r3 == 0) goto L4a
            goto L5d
        L4a:
            r1.n(r2, r7)
            boolean r2 = r7.f86541j
            if (r2 == 0) goto L5d
            boolean r2 = r7.l
            if (r2 != 0) goto L5d
            r2 = r23
            long r2 = java.lang.Math.max(r14, r2)
            r7 = r2
            goto L5f
        L5d:
            r7 = r16
        L5f:
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            z3.M$d r2 = r0.f31992b
            z3.M$b r3 = r0.f31991a
            android.util.Pair r2 = r1.j(r2, r3, r4, r5, r7)
            if (r2 != 0) goto L70
        L6e:
            r0 = 0
            return r0
        L70:
            java.lang.Object r3 = r2.first
            java.lang.Object r1 = r2.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r14 = r1.longValue()
            I3.d0 r1 = r9.f7030m
            if (r1 == 0) goto L92
            java.lang.Object r2 = r1.f7020b
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L92
            I3.e0 r1 = r1.f7025g
            R3.v$b r1 = r1.f7045a
            long r5 = r1.f16828d
        L8c:
            r2 = r3
            r3 = r14
            r18 = r16
            r14 = r7
            goto Lab
        L92:
            long r1 = r0.s(r3)
            r4 = -1
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 != 0) goto La3
            long r1 = r0.f31996f
            r4 = 1
            long r4 = r4 + r1
            r0.f31996f = r4
        La3:
            r5 = r1
            goto L8c
        La5:
            r2 = r3
            r3 = r14
            r18 = r3
            r14 = r16
        Lab:
            z3.M$d r7 = r0.f31992b
            z3.M$b r8 = r0.f31991a
            r1 = r21
            R3.v$b r2 = q(r1, r2, r3, r5, r7, r8)
            int r5 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r5 == 0) goto Lf6
            long r5 = r10.f7048d
            int r7 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r7 == 0) goto Lf6
            java.lang.Object r7 = r11.f16825a
            z3.M$b r7 = r1.g(r7, r12)
            z3.a r7 = r7.f86510g
            int r7 = r7.f86701a
            z3.a r8 = r12.f86510g
            int r8 = r8.f86704d
            if (r7 <= 0) goto Le2
            boolean r9 = r12.h(r8)
            if (r9 == 0) goto Le2
            if (r7 > r13) goto Le3
            long r7 = r12.d(r8)
            r9 = -9223372036854775808
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto Le2
            goto Le3
        Le2:
            r13 = 0
        Le3:
            boolean r7 = r2.b()
            if (r7 == 0) goto Lf0
            if (r13 == 0) goto Lf0
            r7 = r5
            r5 = r3
            r3 = r7
            r7 = r14
            goto Lf8
        Lf0:
            if (r13 == 0) goto Lf6
        Lf2:
            r7 = r14
            r3 = r18
            goto Lf8
        Lf6:
            r5 = r3
            goto Lf2
        Lf8:
            I3.e0 r0 = r0.e(r1, r2, r3, r5, r7)
            return r0
    }

    public final I3.e0 d(p509z3.M r19, I3.d0 r20, long r21) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            I3.e0 r8 = r2.f7025g
            long r3 = r2.f7033p
            long r5 = r8.f7050f
            long r3 = r3 + r5
            long r3 = r3 - r21
            boolean r5 = r8.f7053i
            if (r5 == 0) goto L18
            I3.e0 r0 = r0.c(r1, r2, r3)
            return r0
        L18:
            R3.v$b r9 = r8.f7045a
            java.lang.Object r5 = r9.f16825a
            r6 = r2
            z3.M$b r2 = r0.f31991a
            r1.g(r5, r2)
            boolean r5 = r9.b()
            r10 = -9223372036854775808
            r7 = -1
            java.lang.Object r12 = r9.f16825a
            boolean r13 = r8.f7052h
            if (r5 == 0) goto Lcc
            z3.a r5 = r2.f86510g
            r14 = r3
            int r3 = r9.f16826b
            z3.a$a r4 = r5.a(r3)
            int r4 = r4.f86719b
            if (r4 != r7) goto L3d
            goto L95
        L3d:
            z3.a r5 = r2.f86510g
            z3.a$a r5 = r5.a(r3)
            int r6 = r9.f16827c
            int r5 = r5.a(r6)
            if (r5 >= r4) goto L58
            java.lang.Object r2 = r9.f16825a
            r4 = r5
            long r5 = r8.f7048d
            long r7 = r9.f16828d
            r9 = r13
            I3.e0 r0 = r0.f(r1, r2, r3, r4, r5, r7, r9)
            return r0
        L58:
            r16 = r10
            r11 = r13
            r13 = r0
            long r3 = r8.f7048d
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto La1
            int r0 = r2.f86506c
            long r3 = r2.f86507d
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L70
            goto L83
        L70:
            z3.M$d r3 = r13.f31992b
            r1.n(r0, r3)
            boolean r0 = r3.f86541j
            if (r0 == 0) goto L83
            boolean r0 = r3.l
            if (r0 != 0) goto L83
            r3 = 0
            long r5 = java.lang.Math.max(r3, r14)
        L83:
            r6 = r5
            int r3 = r2.f86506c
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            z3.M$d r1 = r13.f31992b
            r0 = r19
            android.util.Pair r1 = r0.j(r1, r2, r3, r4, r6)
            if (r1 != 0) goto L97
        L95:
            r0 = 0
            return r0
        L97:
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r3 = r1.longValue()
            r5 = r6
            goto La2
        La1:
            r0 = r1
        La2:
            r0.g(r12, r2)
            int r1 = r9.f16826b
            long r14 = r2.d(r1)
            int r7 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r7 != 0) goto Lb2
            long r1 = r2.f86507d
            goto Lbb
        Lb2:
            z3.a r2 = r2.f86510g
            z3.a$a r1 = r2.a(r1)
            long r1 = r1.f86727j
            long r1 = r1 + r14
        Lbb:
            long r3 = java.lang.Math.max(r1, r3)
            java.lang.Object r2 = r9.f16825a
            long r7 = r8.f7048d
            long r9 = r9.f16828d
            r1 = r0
            r0 = r13
            I3.e0 r0 = r0.g(r1, r2, r3, r5, r7, r9, r11)
            return r0
        Lcc:
            r14 = r3
            r16 = r10
            r11 = r13
            int r3 = r9.f16829e
            if (r3 == r7) goto Ldf
            boolean r4 = r2.g(r3)
            if (r4 == 0) goto Ldf
            I3.e0 r0 = r0.c(r1, r6, r14)
            return r0
        Ldf:
            int r4 = r2.f(r3)
            boolean r5 = r2.h(r3)
            if (r5 == 0) goto Lf2
            int r5 = r2.e(r3, r4)
            r6 = 3
            if (r5 != r6) goto Lf2
            r5 = 1
            goto Lf3
        Lf2:
            r5 = 0
        Lf3:
            z3.a r6 = r2.f86510g
            z3.a$a r6 = r6.a(r3)
            int r6 = r6.f86719b
            if (r4 == r6) goto L10e
            if (r5 == 0) goto L100
            goto L10e
        L100:
            long r5 = r8.f7050f
            long r7 = r9.f16828d
            java.lang.Object r2 = r9.f16825a
            int r3 = r9.f16829e
            r9 = r11
            I3.e0 r0 = r0.f(r1, r2, r3, r4, r5, r7, r9)
            return r0
        L10e:
            r1.g(r12, r2)
            long r4 = r2.d(r3)
            int r0 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r0 != 0) goto L11d
            long r2 = r2.f86507d
        L11b:
            r3 = r2
            goto L127
        L11d:
            z3.a r0 = r2.f86510g
            z3.a$a r0 = r0.a(r3)
            long r2 = r0.f86727j
            long r2 = r2 + r4
            goto L11b
        L127:
            long r5 = r9.f16828d
            r11 = 0
            java.lang.Object r2 = r9.f16825a
            r9 = r5
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r7 = r8.f7050f
            r0 = r18
            I3.e0 r0 = r0.g(r1, r2, r3, r5, r7, r9, r11)
            return r0
    }

    public final I3.e0 e(p509z3.M r13, R3.InterfaceC1871v.b r14, long r15, long r17, long r19) {
            r12 = this;
            java.lang.Object r1 = r14.f16825a
            z3.M$b r2 = r12.f31991a
            r13.g(r1, r2)
            boolean r1 = r14.b()
            if (r1 == 0) goto L1e
            long r9 = r14.f16828d
            r11 = 0
            java.lang.Object r4 = r14.f16825a
            int r5 = r14.f16826b
            int r6 = r14.f16827c
            r2 = r12
            r3 = r13
            r7 = r15
            I3.e0 r12 = r2.f(r3, r4, r5, r6, r7, r9, r11)
            return r12
        L1e:
            long r9 = r14.f16828d
            r11 = 0
            java.lang.Object r2 = r14.f16825a
            r0 = r12
            r1 = r13
            r7 = r15
            r3 = r17
            r5 = r19
            I3.e0 r12 = r0.g(r1, r2, r3, r5, r7, r9, r11)
            return r12
    }

    public final I3.e0 f(p509z3.M r18, java.lang.Object r19, int r20, int r21, long r22, long r24, boolean r26) {
            r17 = this;
            R3.v$b r0 = new R3.v$b
            r6 = -1
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r24
            r0.<init>(r1, r2, r3, r4, r6)
            r1 = r17
            z3.M$b r1 = r1.f31991a
            r4 = r18
            r5 = r19
            z3.M$b r4 = r4.g(r5, r1)
            long r10 = r4.a(r2, r3)
            int r4 = r1.f(r2)
            r5 = 0
            if (r3 != r4) goto L2b
            z3.a r3 = r1.f86510g
            long r3 = r3.f86702b
            goto L2c
        L2b:
            r3 = r5
        L2c:
            boolean r13 = r1.h(r2)
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r1 == 0) goto L45
            int r1 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r1 < 0) goto L45
            r1 = 1
            long r1 = r10 - r1
            long r3 = java.lang.Math.max(r5, r1)
        L45:
            r1 = r0
            r2 = r3
            I3.e0 r0 = new I3.e0
            r15 = 0
            r16 = 0
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r14 = 0
            r6 = r22
            r12 = r26
            r0.<init>(r1, r2, r4, r6, r8, r10, r12, r13, r14, r15, r16)
            return r0
    }

    public final I3.e0 g(p509z3.M r29, java.lang.Object r30, long r31, long r33, long r35, long r37, boolean r39) {
            r28 = this;
            r0 = r28
            r1 = r29
            r2 = r30
            r3 = r31
            z3.M$b r5 = r0.f31991a
            r1.g(r2, r5)
            int r6 = r5.b(r3)
            r7 = 1
            r8 = 0
            r9 = -1
            if (r6 != r9) goto L26
            z3.a r10 = r5.f86510g
            int r11 = r10.f86701a
            if (r11 <= 0) goto L53
            int r10 = r10.f86704d
            boolean r10 = r5.h(r10)
            if (r10 == 0) goto L53
            r10 = r7
            goto L54
        L26:
            boolean r10 = r5.h(r6)
            if (r10 == 0) goto L53
            long r10 = r5.d(r6)
            long r12 = r5.f86507d
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 != 0) goto L53
            z3.a r10 = r5.f86510g
            z3.a$a r10 = r10.a(r6)
            int r11 = r10.f86719b
            if (r11 != r9) goto L41
            goto L53
        L41:
            r12 = r8
        L42:
            if (r12 >= r11) goto L50
            int[] r13 = r10.f86723f
            r13 = r13[r12]
            if (r13 == 0) goto L53
            if (r13 != r7) goto L4d
            goto L53
        L4d:
            int r12 = r12 + 1
            goto L42
        L50:
            r10 = r7
            r6 = r9
            goto L54
        L53:
            r10 = r8
        L54:
            R3.v$b r12 = new R3.v$b
            r13 = r37
            r12.<init>(r2, r13, r6)
            boolean r2 = r12.b()
            if (r2 != 0) goto L65
            if (r6 != r9) goto L65
            r2 = r7
            goto L66
        L65:
            r2 = r8
        L66:
            boolean r26 = r0.k(r1, r12)
            boolean r27 = r0.j(r1, r12, r2)
            if (r6 == r9) goto L7f
            boolean r0 = r5.h(r6)
            if (r0 == 0) goto L7f
            boolean r0 = r5.g(r6)
            if (r0 != 0) goto L7f
            r24 = r7
            goto L81
        L7f:
            r24 = r8
        L81:
            if (r6 == r9) goto L91
            boolean r0 = r5.g(r6)
            if (r0 == 0) goto L91
            boolean r0 = r5.h(r6)
            if (r0 == 0) goto L91
            r0 = r7
            goto L92
        L91:
            r0 = r8
        L92:
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r6 == r9) goto La2
            if (r0 != 0) goto La2
            long r0 = r5.d(r6)
        L9f:
            r19 = r0
            goto La9
        La2:
            if (r10 == 0) goto La7
            long r0 = r5.f86507d
            goto L9f
        La7:
            r19 = r13
        La9:
            int r0 = (r19 > r13 ? 1 : (r19 == r13 ? 0 : -1))
            if (r0 == 0) goto Lb7
            r0 = -9223372036854775808
            int r0 = (r19 > r0 ? 1 : (r19 == r0 ? 0 : -1))
            if (r0 != 0) goto Lb4
            goto Lb7
        Lb4:
            r21 = r19
            goto Lbb
        Lb7:
            long r0 = r5.f86507d
            r21 = r0
        Lbb:
            int r0 = (r21 > r13 ? 1 : (r21 == r13 ? 0 : -1))
            if (r0 == 0) goto Ld4
            int r0 = (r3 > r21 ? 1 : (r3 == r21 ? 0 : -1))
            if (r0 < 0) goto Ld4
            if (r27 != 0) goto Lc9
            if (r10 != 0) goto Lc8
            goto Lc9
        Lc8:
            r7 = r8
        Lc9:
            long r0 = (long) r7
            long r0 = r21 - r0
            r3 = 0
            long r0 = java.lang.Math.max(r3, r0)
            r13 = r0
            goto Ld5
        Ld4:
            r13 = r3
        Ld5:
            I3.e0 r11 = new I3.e0
            r15 = r33
            r17 = r35
            r23 = r39
            r25 = r2
            r11.<init>(r12, r13, r15, r17, r19, r21, r23, r24, r25, r26, r27)
            return r11
    }

    public final I3.d0 h() {
            r0 = this;
            I3.d0 r0 = r0.l
            return r0
    }

    public final I3.e0 i(p509z3.M r22, I3.e0 r23) {
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            R3.v$b r3 = r2.f7045a
            boolean r4 = r3.b()
            r5 = 0
            r6 = 1
            r7 = -1
            int r8 = r3.f16829e
            if (r4 != 0) goto L17
            if (r8 != r7) goto L17
            r14 = r6
            goto L18
        L17:
            r14 = r5
        L18:
            boolean r15 = r0.k(r1, r3)
            boolean r16 = r0.j(r1, r3, r14)
            java.lang.Object r4 = r3.f16825a
            z3.M$b r0 = r0.f31991a
            r1.g(r4, r0)
            boolean r1 = r3.b()
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 != 0) goto L3a
            if (r8 != r7) goto L35
            goto L3a
        L35:
            long r11 = r0.d(r8)
            goto L3b
        L3a:
            r11 = r9
        L3b:
            boolean r1 = r3.b()
            int r4 = r3.f16826b
            if (r1 == 0) goto L4a
            int r1 = r3.f16827c
            long r9 = r0.a(r4, r1)
            goto L59
        L4a:
            int r1 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r1 == 0) goto L57
            r9 = -9223372036854775808
            int r1 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r1 != 0) goto L55
            goto L57
        L55:
            r9 = r11
            goto L59
        L57:
            long r9 = r0.f86507d
        L59:
            boolean r1 = r3.b()
            if (r1 == 0) goto L65
            boolean r5 = r0.h(r4)
        L63:
            r13 = r5
            goto L6e
        L65:
            if (r8 == r7) goto L63
            boolean r0 = r0.h(r8)
            if (r0 == 0) goto L63
            r13 = r6
        L6e:
            I3.e0 r0 = new I3.e0
            long r4 = r2.f7046b
            r6 = r4
            long r4 = r2.f7047c
            r17 = r6
            long r6 = r2.f7048d
            boolean r1 = r2.f7051g
            r19 = r11
            r10 = r9
            r8 = r19
            r12 = r1
            r1 = r3
            r2 = r17
            r0.<init>(r1, r2, r4, r6, r8, r10, r12, r13, r14, r15, r16)
            return r0
    }

    public final boolean j(p509z3.M r8, R3.InterfaceC1871v.b r9, boolean r10) {
            r7 = this;
            java.lang.Object r9 = r9.f16825a
            int r1 = r8.b(r9)
            z3.M$b r9 = r7.f31991a
            r6 = 0
            z3.M$b r9 = r8.f(r1, r9, r6)
            int r9 = r9.f86506c
            r2 = 0
            z3.M$d r0 = r7.f31992b
            z3.M$d r9 = r8.m(r9, r0, r2)
            boolean r9 = r9.f86541j
            if (r9 != 0) goto L2f
            int r4 = r7.f31997g
            boolean r5 = r7.f31998h
            z3.M$b r2 = r7.f31991a
            z3.M$d r3 = r7.f31992b
            r0 = r8
            int r7 = r0.d(r1, r2, r3, r4, r5)
            r8 = -1
            if (r7 != r8) goto L2f
            if (r10 == 0) goto L2f
            r7 = 1
            return r7
        L2f:
            return r6
    }

    public final boolean k(p509z3.M r6, R3.InterfaceC1871v.b r7) {
            r5 = this;
            boolean r0 = r7.b()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto Lf
            int r0 = r7.f16829e
            r3 = -1
            if (r0 != r3) goto Lf
            r0 = r2
            goto L10
        Lf:
            r0 = r1
        L10:
            if (r0 != 0) goto L13
            goto L2e
        L13:
            java.lang.Object r7 = r7.f16825a
            z3.M$b r0 = r5.f31991a
            z3.M$b r0 = r6.g(r7, r0)
            int r0 = r0.f86506c
            int r7 = r6.b(r7)
            r3 = 0
            z3.M$d r5 = r5.f31992b
            z3.M$d r5 = r6.m(r0, r5, r3)
            int r5 = r5.f86546p
            if (r5 != r7) goto L2e
            return r2
        L2e:
            return r1
    }

    public final void l() {
            r3 = this;
            I3.d0 r0 = r3.f32003n
            if (r0 == 0) goto Lb
            boolean r0 = r0.h()
            if (r0 != 0) goto Lb
            goto L2b
        Lb:
            r0 = 0
            r3.f32003n = r0
            r0 = 0
        Lf:
            java.util.ArrayList r1 = r3.f32007r
            int r1 = r1.size()
            if (r0 >= r1) goto L2b
            java.util.ArrayList r1 = r3.f32007r
            java.lang.Object r1 = r1.get(r0)
            I3.d0 r1 = (I3.d0) r1
            boolean r2 = r1.h()
            if (r2 != 0) goto L28
            r3.f32003n = r1
            return
        L28:
            int r0 = r0 + 1
            goto Lf
        L2b:
            return
    }

    public final void m() {
            r3 = this;
            Uf.E$b r0 = Uf.E.f22670b
            Uf.E$a r0 = new Uf.E$a
            r0.<init>()
            I3.d0 r1 = r3.f32000j
        L9:
            if (r1 == 0) goto L15
            I3.e0 r2 = r1.f7025g
            R3.v$b r2 = r2.f7045a
            r0.c(r2)
            I3.d0 r1 = r1.f7030m
            goto L9
        L15:
            I3.d0 r1 = r3.f32001k
            if (r1 != 0) goto L1b
            r1 = 0
            goto L1f
        L1b:
            I3.e0 r1 = r1.f7025g
            R3.v$b r1 = r1.f7045a
        L1f:
            I3.f0 r2 = new I3.f0
            r2.<init>(r3, r0, r1)
            C3.t r3 = r3.f31994d
            r3.post(r2)
            return
    }

    public final void n(long r4) {
            r3 = this;
            I3.d0 r3 = r3.f32002m
            if (r3 == 0) goto L1a
            I3.d0 r0 = r3.f7030m
            if (r0 != 0) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            F3.m.y(r0)
            boolean r0 = r3.f7023e
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r3.f7019a
            long r1 = r3.f7033p
            long r4 = r4 - r1
            r0.reevaluateBuffer(r4)
        L1a:
            return
    }

    public final void o(java.util.ArrayList r3) {
            r2 = this;
            r0 = 0
        L1:
            java.util.ArrayList r1 = r2.f32007r
            int r1 = r1.size()
            if (r0 >= r1) goto L17
            java.util.ArrayList r1 = r2.f32007r
            java.lang.Object r1 = r1.get(r0)
            I3.d0 r1 = (I3.d0) r1
            r1.i()
            int r0 = r0 + 1
            goto L1
        L17:
            r2.f32007r = r3
            r3 = 0
            r2.f32003n = r3
            r2.l()
            return
    }

    public final int p(I3.d0 r3) {
            r2 = this;
            r3.getClass()
            I3.d0 r0 = r2.f32002m
            boolean r0 = r3.equals(r0)
            r1 = 0
            if (r0 == 0) goto Ld
            return r1
        Ld:
            r2.f32002m = r3
        Lf:
            I3.d0 r3 = r3.f7030m
            if (r3 == 0) goto L33
            I3.d0 r0 = r2.f32001k
            if (r3 != r0) goto L1e
            I3.d0 r0 = r2.f32000j
            r2.f32001k = r0
            r2.l = r0
            r1 = 3
        L1e:
            I3.d0 r0 = r2.l
            if (r3 != r0) goto L29
            I3.d0 r0 = r2.f32001k
            r2.l = r0
            r0 = r1 | 2
            r1 = r0
        L29:
            r3.i()
            int r0 = r2.f32004o
            int r0 = r0 + (-1)
            r2.f32004o = r0
            goto Lf
        L33:
            I3.d0 r3 = r2.f32002m
            r3.getClass()
            I3.d0 r0 = r3.f7030m
            if (r0 != 0) goto L3d
            goto L46
        L3d:
            r3.b()
            r0 = 0
            r3.f7030m = r0
            r3.c()
        L46:
            r2.m()
            return r1
    }

    public final R3.InterfaceC1871v.b r(p509z3.M r15, java.lang.Object r16, long r17) {
            r14 = this;
            r1 = r16
            z3.M$b r2 = r14.f31991a
            z3.M$b r3 = r15.g(r1, r2)
            int r3 = r3.f86506c
            java.lang.Object r4 = r14.f32005p
            r5 = -1
            r6 = 0
            if (r4 == 0) goto L21
            int r4 = r15.b(r4)
            if (r4 == r5) goto L21
            z3.M$b r4 = r15.f(r4, r2, r6)
            int r4 = r4.f86506c
            if (r4 != r3) goto L21
            long r3 = r14.f32006q
            goto L6f
        L21:
            I3.d0 r4 = r14.f32000j
        L23:
            if (r4 == 0) goto L37
            java.lang.Object r7 = r4.f7020b
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L34
            I3.e0 r3 = r4.f7025g
            R3.v$b r3 = r3.f7045a
            long r3 = r3.f16828d
            goto L6f
        L34:
            I3.d0 r4 = r4.f7030m
            goto L23
        L37:
            I3.d0 r4 = r14.f32000j
        L39:
            if (r4 == 0) goto L55
            java.lang.Object r7 = r4.f7020b
            int r7 = r15.b(r7)
            if (r7 == r5) goto L52
            z3.M$b r7 = r15.f(r7, r2, r6)
            int r7 = r7.f86506c
            if (r7 != r3) goto L52
            I3.e0 r3 = r4.f7025g
            R3.v$b r3 = r3.f7045a
            long r3 = r3.f16828d
            goto L6f
        L52:
            I3.d0 r4 = r4.f7030m
            goto L39
        L55:
            long r3 = r14.s(r1)
            r7 = -1
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 == 0) goto L60
            goto L6f
        L60:
            long r3 = r14.f31996f
            r7 = 1
            long r7 = r7 + r3
            r14.f31996f = r7
            I3.d0 r7 = r14.f32000j
            if (r7 != 0) goto L6f
            r14.f32005p = r1
            r14.f32006q = r3
        L6f:
            r15.g(r1, r2)
            int r7 = r2.f86506c
            z3.M$d r8 = r14.f31992b
            r15.n(r7, r8)
            int r7 = r15.b(r16)
            r9 = r6
        L7e:
            int r10 = r8.f86545o
            if (r7 < r10) goto Lac
            r10 = 1
            r15.f(r7, r2, r10)
            z3.a r11 = r2.f86510g
            int r11 = r11.f86701a
            if (r11 <= 0) goto L8d
            goto L8e
        L8d:
            r10 = r6
        L8e:
            r9 = r9 | r10
            long r11 = r2.f86507d
            int r11 = r2.c(r11)
            if (r11 == r5) goto L9c
            java.lang.Object r1 = r2.f86505b
            r1.getClass()
        L9c:
            if (r9 == 0) goto La9
            if (r10 == 0) goto Lac
            long r10 = r2.f86507d
            r12 = 0
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto La9
            goto Lac
        La9:
            int r7 = r7 + (-1)
            goto L7e
        Lac:
            z3.M$d r6 = r14.f31992b
            z3.M$b r7 = r14.f31991a
            r0 = r15
            r4 = r3
            r2 = r17
            R3.v$b r14 = q(r0, r1, r2, r4, r6, r7)
            return r14
    }

    public final long s(java.lang.Object r4) {
            r3 = this;
            r0 = 0
        L1:
            java.util.ArrayList r1 = r3.f32007r
            int r1 = r1.size()
            if (r0 >= r1) goto L23
            java.util.ArrayList r1 = r3.f32007r
            java.lang.Object r1 = r1.get(r0)
            I3.d0 r1 = (I3.d0) r1
            java.lang.Object r2 = r1.f7020b
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L20
            I3.e0 r3 = r1.f7025g
            R3.v$b r3 = r3.f7045a
            long r3 = r3.f16828d
            return r3
        L20:
            int r0 = r0 + 1
            goto L1
        L23:
            r3 = -1
            return r3
    }

    public final int t(p509z3.M r8) {
            r7 = this;
            I3.d0 r0 = r7.f32000j
            if (r0 != 0) goto L6
            r7 = 0
            return r7
        L6:
            java.lang.Object r1 = r0.f7020b
            int r1 = r8.b(r1)
            r2 = r1
        Ld:
            int r5 = r7.f31997g
            boolean r6 = r7.f31998h
            z3.M$b r3 = r7.f31991a
            z3.M$d r4 = r7.f31992b
            r1 = r8
            int r2 = r1.d(r2, r3, r4, r5, r6)
        L1a:
            r0.getClass()
            I3.d0 r8 = r0.f7030m
            if (r8 == 0) goto L29
            I3.e0 r3 = r0.f7025g
            boolean r3 = r3.f7053i
            if (r3 != 0) goto L29
            r0 = r8
            goto L1a
        L29:
            r3 = -1
            if (r2 == r3) goto L3b
            if (r8 != 0) goto L2f
            goto L3b
        L2f:
            java.lang.Object r3 = r8.f7020b
            int r3 = r1.b(r3)
            if (r3 == r2) goto L38
            goto L3b
        L38:
            r0 = r8
            r8 = r1
            goto Ld
        L3b:
            int r8 = r7.p(r0)
            I3.e0 r2 = r0.f7025g
            I3.e0 r7 = r7.i(r1, r2)
            r0.f7025g = r7
            return r8
    }

    public final int u(p509z3.M r24, long r25, long r27, long r29) {
            r23 = this;
            r0 = r23
            r1 = r24
            I3.d0 r2 = r0.f32000j
            r3 = 0
        L7:
            if (r2 == 0) goto Lf5
            I3.e0 r5 = r2.f7025g
            if (r3 != 0) goto L1c
            I3.e0 r3 = r0.i(r1, r5)
            r8 = r25
            r4 = r5
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r18 = 0
            goto L6f
        L1c:
            r8 = r25
            I3.e0 r10 = r0.d(r1, r3, r8)
            if (r10 == 0) goto Lf0
            R3.v$b r11 = r5.f7045a
            R3.v$b r12 = r10.f7045a
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L30
            goto Lf0
        L30:
            long r11 = r5.f7046b
            long r13 = r10.f7046b
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r6 = r5.f7047c
            if (r15 != 0) goto L44
            r19 = r5
            r18 = 0
            goto L64
        L44:
            int r18 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r18 == 0) goto Lf0
            r19 = r5
            r18 = 0
            long r4 = r10.f7047c
            int r20 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r20 != 0) goto L54
            goto Lf0
        L54:
            long r20 = r11 - r6
            long r13 = r13 - r4
            long r13 = r13 - r20
            long r4 = java.lang.Math.abs(r13)
            r13 = 5000000(0x4c4b40, double:2.470328E-317)
            int r4 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r4 >= 0) goto Lf0
        L64:
            if (r15 == 0) goto L6d
            I3.e0 r3 = r10.b(r11, r6)
        L6a:
            r4 = r19
            goto L6f
        L6d:
            r3 = r10
            goto L6a
        L6f:
            long r5 = r4.f7048d
            I3.e0 r5 = r3.a(r5)
            r2.f7025g = r5
            long r5 = r4.f7050f
            long r10 = r3.f7050f
            int r7 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r7 == 0) goto Le7
            r2.k()
            int r1 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r1 != 0) goto L8c
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L8f
        L8c:
            long r7 = r2.f7033p
            long r7 = r7 + r10
        L8f:
            I3.d0 r1 = r0.f32001k
            r9 = 1
            r10 = -9223372036854775808
            if (r2 != r1) goto La6
            I3.e0 r1 = r2.f7025g
            boolean r1 = r1.f7052h
            if (r1 != 0) goto La6
            int r1 = (r27 > r10 ? 1 : (r27 == r10 ? 0 : -1))
            if (r1 == 0) goto La4
            int r1 = (r27 > r7 ? 1 : (r27 == r7 ? 0 : -1))
            if (r1 < 0) goto La6
        La4:
            r1 = r9
            goto La8
        La6:
            r1 = r18
        La8:
            I3.d0 r12 = r0.l
            if (r2 != r12) goto Lb6
            int r12 = (r29 > r10 ? 1 : (r29 == r10 ? 0 : -1))
            if (r12 == 0) goto Lb4
            int r7 = (r29 > r7 ? 1 : (r29 == r7 ? 0 : -1))
            if (r7 < 0) goto Lb6
        Lb4:
            r7 = r9
            goto Lb8
        Lb6:
            r7 = r18
        Lb8:
            int r0 = r0.p(r2)
            if (r0 == 0) goto Lbf
            return r0
        Lbf:
            int r0 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r0 != 0) goto Ld5
            long r4 = r4.f7049e
            int r2 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r2 != 0) goto Ld5
            long r2 = r3.f7049e
            int r4 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r4 == 0) goto Ld5
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r2 == 0) goto Ld5
            r2 = r9
            goto Ld7
        Ld5:
            r2 = r18
        Ld7:
            if (r1 == 0) goto Ldf
            if (r0 != 0) goto Ldd
            if (r2 == 0) goto Ldf
        Ldd:
            r4 = r9
            goto Le1
        Ldf:
            r4 = r18
        Le1:
            if (r7 == 0) goto Le6
            r0 = r4 | 2
            return r0
        Le6:
            return r4
        Le7:
            I3.d0 r3 = r2.f7030m
            r22 = r3
            r3 = r2
            r2 = r22
            goto L7
        Lf0:
            int r0 = r0.p(r3)
            return r0
        Lf5:
            r18 = 0
            return r18
    }
}
