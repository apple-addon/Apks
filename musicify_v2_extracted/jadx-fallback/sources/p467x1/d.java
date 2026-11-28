package p467x1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p467x1.a f82750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p467x1.f f82751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.H<p308oi.a<kotlin.Unit>> f82752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f82753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f82754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f82755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Gf.o f82756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f82757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p467x1.c f82758i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final U0.b f82759j;

    public d() {
            r3 = this;
            r3.<init>()
            x1.a r0 = new x1.a
            r0.<init>()
            r1 = 192(0xc0, float:2.69E-43)
            long[] r2 = new long[r1]
            r0.f82743a = r2
            long[] r1 = new long[r1]
            r0.f82744b = r1
            r3.f82750a = r0
            x1.f r0 = new x1.f
            r0.<init>()
            r3.f82751b = r0
            F.H r0 = new F.H
            r1 = 0
            r0.<init>(r1)
            r3.f82752c = r0
            r0 = -1
            r3.f82757h = r0
            x1.c r0 = new x1.c
            r0.<init>(r3)
            r3.f82758i = r0
            U0.b r0 = new U0.b
            r0.<init>()
            r3.f82759j = r0
            return
    }

    public static long f(p291o1.E r5) {
            o1.b0 r5 = r5.f66494i0
            o1.d0 r0 = r5.f66678d
            o1.v r5 = r5.f66677c
            r1 = 0
        L8:
            if (r5 == 0) goto L29
            if (r5 == r0) goto L29
            o1.p0 r3 = r5.f66733q0
            if (r3 == 0) goto L20
            float[] r3 = r3.mo570getUnderlyingMatrixsQKQjiQ()
            boolean r3 = com.apple.android.music.library3.librarypin.p.k(r3)
            if (r3 != 0) goto L20
            r0 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            return r0
        L20:
            long r3 = r5.f66721e0
            long r1 = O1.j.d(r1, r3)
            o1.d0 r5 = r5.f66712V
            goto L8
        L29:
            return r1
    }

    public static void h(p291o1.E r5) {
            boolean r0 = r5.f66482c
            if (r0 == 0) goto L47
            o1.b0 r0 = r5.f66494i0
            o1.d0 r0 = r0.f66678d
            o1.p0 r0 = r0.f66733q0
            if (r0 == 0) goto L17
            float[] r0 = r0.mo570getUnderlyingMatrixsQKQjiQ()
            boolean r0 = com.apple.android.music.library3.librarypin.p.k(r0)
            if (r0 != 0) goto L17
            return
        L17:
            r0 = 0
            r5.f66482c = r0
            boolean r1 = r5.f66490g
            if (r1 == 0) goto L26
            long r1 = f(r5)
            r5.f66488f = r1
            r5.f66490g = r0
        L26:
            long r1 = r5.f66488f
            r3 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            boolean r1 = O1.j.b(r1, r3)
            if (r1 != 0) goto L47
            B0.c r5 = r5.K()
            T[] r1 = r5.f755a
            int r5 = r5.f757c
        L3b:
            if (r0 >= r5) goto L47
            r2 = r1[r0]
            o1.E r2 = (p291o1.E) r2
            h(r2)
            int r0 = r0 + 1
            goto L3b
        L47:
            return
    }

    public final void a() {
            r35 = this;
            r0 = r35
            r1 = 1
            Gf.o r2 = r0.f82756g
            if (r2 == 0) goto Lf
            android.os.Handler r3 = O0.b.f14338a
            r3.removeCallbacks(r2)
            r2 = 0
            r0.f82756g = r2
        Lf:
            android.os.Handler r2 = O0.b.f14338a
            long r10 = java.lang.System.currentTimeMillis()
            boolean r2 = r0.f82753d
            r12 = 0
            if (r2 != 0) goto L21
            boolean r3 = r0.f82754e
            if (r3 == 0) goto L1f
            goto L21
        L1f:
            r13 = r12
            goto L22
        L21:
            r13 = r1
        L22:
            x1.a r14 = r0.f82750a
            r15 = 0
            r3 = -1
            r4 = r3
            x1.f r3 = r0.f82751b
            if (r2 == 0) goto Lef
            r0.f82753d = r12
            F.H<oi.a<kotlin.Unit>> r2 = r0.f82752c
            java.lang.Object[] r6 = r2.f3526a
            int r2 = r2.f3527b
            r7 = r12
        L36:
            if (r7 >= r2) goto L41
            r8 = r6[r7]
            oi.a r8 = (p308oi.a) r8
            r8.invoke()
            int r7 = r7 + r1
            goto L36
        L41:
            long[] r2 = r14.f82743a
            int r6 = r14.f82745c
            r7 = r12
        L46:
            int r8 = r2.length
            int r8 = r8 + (-2)
            if (r7 >= r8) goto Lce
            if (r7 >= r6) goto Lce
            int r8 = r7 + 2
            r8 = r2[r8]
            r17 = 60
            r18 = r1
            r19 = r2
            long r1 = r8 >> r17
            int r1 = (int) r1
            r1 = r1 & 1
            if (r1 == 0) goto Lbb
            r1 = r19[r7]
            int r17 = r7 + 1
            r4 = r19[r17]
            int r8 = (int) r8
            r9 = 33554431(0x1ffffff, float:9.403954E-38)
            r8 = r8 & r9
            F.B<x1.f$a> r9 = r3.f82767a
            java.lang.Object r8 = r9.b(r8)
            x1.f$a r8 = (x1.f.a) r8
        L71:
            if (r8 == 0) goto Lbb
            x1.f$a r9 = r8.f82777d
            r30 = r13
            long r12 = r8.f82780g
            long r20 = r10 - r12
            int r20 = (r20 > r15 ? 1 : (r20 == r15 ? 0 : -1))
            if (r20 >= 0) goto L88
            r20 = -9223372036854775808
            int r12 = (r12 > r20 ? 1 : (r12 == r20 ? 0 : -1))
            if (r12 != 0) goto L86
            goto L88
        L86:
            r12 = 0
            goto L8a
        L88:
            r12 = r18
        L8a:
            r8.f82778e = r1
            r8.f82779f = r4
            if (r12 == 0) goto Laa
            r8.f82780g = r10
            long r12 = r3.f82770d
            r21 = r1
            long r1 = r3.f82771e
            r31 = r15
            float[] r15 = r3.f82773g
            r27 = r1
            r23 = r4
            r20 = r8
            r25 = r12
            r29 = r15
            r20.a(r21, r23, r25, r27, r29)
            goto Lb0
        Laa:
            r21 = r1
            r23 = r4
            r31 = r15
        Lb0:
            r8 = r9
            r1 = r21
            r4 = r23
            r13 = r30
            r15 = r31
            r12 = 0
            goto L71
        Lbb:
            r30 = r13
            r31 = r15
            int r7 = r7 + 3
            r1 = r18
            r2 = r19
            r13 = r30
            r15 = r31
            r4 = -1
            r12 = 0
            goto L46
        Lce:
            r18 = r1
            r30 = r13
            r31 = r15
            long[] r1 = r14.f82743a
            int r2 = r14.f82745c
            r4 = 0
        Ld9:
            int r5 = r1.length
            int r5 = r5 + (-2)
            if (r4 >= r5) goto Lf5
            if (r4 >= r2) goto Lf5
            int r5 = r4 + 2
            r6 = r1[r5]
            r8 = -1152921504606846977(0xefffffffffffffff, double:-3.1050361846014175E231)
            long r6 = r6 & r8
            r1[r5] = r6
            int r4 = r4 + 3
            goto Ld9
        Lef:
            r18 = r1
            r30 = r13
            r31 = r15
        Lf5:
            boolean r1 = r0.f82754e
            r15 = 255(0xff, double:1.26E-321)
            r19 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r21 = 7
            if (r1 == 0) goto L1c2
            r1 = 0
            r0.f82754e = r1
            long r5 = r3.f82770d
            long r7 = r3.f82771e
            float[] r9 = r3.f82773g
            F.B<x1.f$a> r1 = r3.f82767a
            java.lang.Object[] r4 = r1.f3641c
            long[] r1 = r1.f3639a
            r22 = 128(0x80, double:6.3E-322)
            int r12 = r1.length
            int r12 = r12 + (-2)
            if (r12 < 0) goto L1bd
            r13 = 0
            r24 = r3
            r25 = 8
        L11d:
            r2 = r1[r13]
            r26 = r5
            r6 = r4
            long r4 = ~r2
            long r4 = r4 << r21
            long r4 = r4 & r2
            long r4 = r4 & r19
            int r4 = (r4 > r19 ? 1 : (r4 == r19 ? 0 : -1))
            if (r4 == 0) goto L1a1
            int r4 = r13 - r12
            int r4 = ~r4
            int r4 = r4 >>> 31
            int r4 = 8 - r4
            r28 = r2
            r2 = 0
        L136:
            if (r2 >= r4) goto L18f
            long r33 = r28 & r15
            int r3 = (r33 > r22 ? 1 : (r33 == r22 ? 0 : -1))
            if (r3 >= 0) goto L16f
            int r3 = r13 << 3
            int r3 = r3 + r2
            r3 = r6[r3]
            x1.f$a r3 = (x1.f.a) r3
        L145:
            if (r3 == 0) goto L16f
            r33 = r4
            r4 = r3
            r3 = r24
            r24 = r6
            r5 = r26
            r26 = r15
            r15 = r33
            r33 = r1
            r34 = r2
            r1 = -1
            r3.a(r4, r5, r7, r9, r10)
            x1.f$a r4 = r4.f82777d
            r1 = r24
            r24 = r3
            r3 = r4
            r4 = r15
            r15 = r26
            r26 = r5
            r6 = r1
            r1 = r33
            r2 = r34
            goto L145
        L16f:
            r33 = r1
            r34 = r2
            r3 = r24
            r1 = -1
            r24 = r6
            r5 = r26
            r26 = r15
            r15 = r4
            long r28 = r28 >> r25
            int r4 = r34 + 1
            r2 = r4
            r4 = r15
            r15 = r26
            r1 = r33
            r26 = r5
            r6 = r24
            r24 = r3
            goto L136
        L18f:
            r33 = r1
            r3 = r24
            r1 = -1
            r24 = r6
            r5 = r26
            r26 = r15
            r15 = r4
            r4 = r25
            if (r15 != r4) goto L1c8
            goto L1ad
        L1a1:
            r33 = r1
            r3 = r24
            r1 = -1
            r24 = r6
            r5 = r26
            r26 = r15
        L1ad:
            if (r13 == r12) goto L1c8
            int r13 = r13 + 1
            r4 = r24
            r15 = r26
            r1 = r33
            r25 = 8
            r24 = r3
            goto L11d
        L1bd:
            r26 = r15
            r1 = -1
            goto L1c8
        L1c2:
            r26 = r15
            r1 = -1
            r22 = 128(0x80, double:6.3E-322)
        L1c8:
            if (r30 == 0) goto L21a
            long r5 = r3.f82770d
            long r7 = r3.f82771e
            float[] r9 = r3.f82773g
            x1.f$a r4 = r3.f82768b
            if (r4 == 0) goto L21a
        L1d4:
            if (r4 == 0) goto L21a
            W.c$a r12 = r4.f82775b
            o1.E r12 = p291o1.C5571k.g(r12)
            o1.q0 r13 = p291o1.I.a(r12)
            x1.d r13 = r13.getRectManager()
            long r1 = r13.b(r12)
            long r12 = r12.f66486e
            r4.f82778e = r1
            r15 = 32
            r28 = r1
            long r1 = r28 >> r15
            int r1 = (int) r1
            r16 = r1
            long r1 = r12 >> r15
            int r1 = (int) r1
            int r1 = r16 + r1
            r33 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r24 = r3
            long r2 = r28 & r33
            int r2 = (int) r2
            long r12 = r12 & r33
            int r3 = (int) r12
            int r2 = r2 + r3
            long r12 = (long) r1
            long r12 = r12 << r15
            long r1 = (long) r2
            long r1 = r1 & r33
            long r1 = r1 | r12
            r4.f82779f = r1
            r3 = r24
            r3.a(r4, r5, r7, r9, r10)
            x1.f$a r4 = r4.f82777d
            r1 = -1
            goto L1d4
        L21a:
            boolean r1 = r0.f82755f
            if (r1 == 0) goto L25d
            r1 = 0
            r0.f82755f = r1
            long[] r2 = r14.f82743a
            int r4 = r14.f82745c
            long[] r5 = r14.f82744b
            r6 = r1
            r7 = r6
        L229:
            int r8 = r2.length
            int r8 = r8 + (-2)
            if (r6 >= r8) goto L256
            int r8 = r5.length
            int r8 = r8 + (-2)
            if (r7 >= r8) goto L256
            if (r6 >= r4) goto L256
            int r8 = r6 + 2
            r12 = r2[r8]
            long r15 = p467x1.b.f82748c
            int r9 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r9 == 0) goto L253
            r12 = r2[r6]
            r5[r7] = r12
            int r9 = r7 + 1
            int r12 = r6 + 1
            r12 = r2[r12]
            r5[r9] = r12
            int r9 = r7 + 2
            r12 = r2[r8]
            r5[r9] = r12
            int r7 = r7 + 3
        L253:
            int r6 = r6 + 3
            goto L229
        L256:
            r14.f82745c = r7
            r14.f82743a = r5
            r14.f82744b = r2
            goto L25e
        L25d:
            r1 = 0
        L25e:
            long r4 = r3.f82769c
            int r2 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r2 <= 0) goto L265
            goto L2bb
        L265:
            F.B<x1.f$a> r2 = r3.f82767a
            java.lang.Object[] r4 = r2.f3641c
            long[] r2 = r2.f3639a
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L2ae
            r6 = r1
        L271:
            r7 = r2[r6]
            long r9 = ~r7
            long r9 = r9 << r21
            long r9 = r9 & r7
            long r9 = r9 & r19
            int r9 = (r9 > r19 ? 1 : (r9 == r19 ? 0 : -1))
            if (r9 == 0) goto L2a7
            int r9 = r6 - r5
            int r9 = ~r9
            int r9 = r9 >>> 31
            r25 = 8
            int r9 = 8 - r9
            r10 = r7
            r7 = r1
        L288:
            if (r7 >= r9) goto L2a2
            long r12 = r10 & r26
            int r8 = (r12 > r22 ? 1 : (r12 == r22 ? 0 : -1))
            if (r8 >= 0) goto L29c
            int r8 = r6 << 3
            int r8 = r8 + r7
            r8 = r4[r8]
            x1.f$a r8 = (x1.f.a) r8
        L297:
            if (r8 == 0) goto L29c
            x1.f$a r8 = r8.f82777d
            goto L297
        L29c:
            r8 = 8
            long r10 = r10 >> r8
            int r7 = r7 + 1
            goto L288
        L2a2:
            r8 = 8
            if (r9 != r8) goto L2ae
            goto L2a9
        L2a7:
            r8 = 8
        L2a9:
            if (r6 == r5) goto L2ae
            int r6 = r6 + 1
            goto L271
        L2ae:
            x1.f$a r1 = r3.f82768b
            if (r1 == 0) goto L2b7
        L2b2:
            if (r1 == 0) goto L2b7
            x1.f$a r1 = r1.f82777d
            goto L2b2
        L2b7:
            r1 = -1
            r3.f82769c = r1
        L2bb:
            long r1 = r3.f82769c
            int r1 = (r1 > r31 ? 1 : (r1 == r31 ? 0 : -1))
            if (r1 <= 0) goto L2c4
            r0.i()
        L2c4:
            return
    }

    public final long b(p291o1.E r9) {
            r8 = this;
            int r9 = r9.f66480b
            r0 = 33554431(0x1ffffff, float:9.403954E-38)
            r9 = r9 & r0
            x1.a r8 = r8.f82750a
            long[] r1 = r8.f82743a
            int r8 = r8.f82745c
            r2 = 0
        Ld:
            int r3 = r1.length
            int r3 = r3 + (-2)
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r2 >= r3) goto L27
            if (r2 >= r8) goto L27
            int r3 = r2 + 2
            r6 = r1[r3]
            int r3 = (int) r6
            r3 = r3 & r0
            if (r3 != r9) goto L24
            r8 = r1[r2]
            goto L28
        L24:
            int r2 = r2 + 3
            goto Ld
        L27:
            r8 = r4
        L28:
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 != 0) goto L32
            r8 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            return r8
        L32:
            r0 = 32
            long r1 = r8 >> r0
            int r1 = (int) r1
            int r8 = (int) r8
            long r1 = (long) r1
            long r0 = r1 << r0
            long r8 = (long) r8
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r2
            long r8 = r8 | r0
            return r8
    }

    public final void c(p291o1.E r25) {
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = 1
            r1.f66482c = r2
            r3 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            r1.f66484d = r3
            o1.b0 r5 = r1.f66494i0
            o1.d0 r6 = r5.f66678d
            o1.J r7 = r1.f66496j0
            o1.T r7 = r7.f66543p
            int r8 = r7.T()
            int r7 = r7.Q()
            float r8 = (float) r8
            float r7 = (float) r7
            U0.b r9 = r0.f82759j
            r10 = 0
            r9.f21739a = r10
            r9.f21740b = r10
            r9.f21741c = r8
            r9.f21742d = r7
        L2b:
            r7 = 32
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r6 == 0) goto L95
            o1.E r8 = r6.f66708M
            o1.b0 r12 = r8.f66494i0
            o1.d0 r12 = r12.f66678d
            if (r6 != r12) goto L62
            boolean r12 = r8.f66482c
            if (r12 != 0) goto L62
            long r12 = r0.b(r8)
            boolean r8 = O1.j.b(r12, r3)
            if (r8 != 0) goto L62
            long r3 = r12 >> r7
            int r3 = (int) r3
            float r3 = (float) r3
            long r12 = r12 & r10
            int r4 = (int) r12
            float r4 = (float) r4
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            long r12 = (long) r3
            int r3 = java.lang.Float.floatToRawIntBits(r4)
            long r3 = (long) r3
            long r12 = r12 << r7
            long r3 = r3 & r10
            long r3 = r3 | r12
            r9.c(r3)
            goto L95
        L62:
            o1.p0 r8 = r6.f66733q0
            if (r8 == 0) goto L73
            float[] r8 = r8.mo570getUnderlyingMatrixsQKQjiQ()
            boolean r12 = com.apple.android.music.library3.librarypin.p.k(r8)
            if (r12 != 0) goto L73
            V0.T.c(r8, r9)
        L73:
            long r12 = r6.f66721e0
            long r14 = r12 >> r7
            int r8 = (int) r14
            float r8 = (float) r8
            long r12 = r12 & r10
            int r12 = (int) r12
            float r12 = (float) r12
            int r8 = java.lang.Float.floatToRawIntBits(r8)
            long r13 = (long) r8
            int r8 = java.lang.Float.floatToRawIntBits(r12)
            long r3 = (long) r8
            long r7 = r13 << r7
            long r3 = r3 & r10
            long r3 = r3 | r7
            r9.c(r3)
            o1.d0 r6 = r6.f66712V
            r3 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            goto L2b
        L95:
            float r3 = r9.f21739a
            int r14 = (int) r3
            float r3 = r9.f21740b
            int r15 = (int) r3
            float r3 = r9.f21741c
            int r3 = (int) r3
            float r4 = r9.f21742d
            int r4 = (int) r4
            int r13 = r1.f66480b
            boolean r6 = r1.f66492h
            r1.f66492h = r2
            x1.a r12 = r0.f82750a
            if (r6 == 0) goto Lfe
            r6 = 33554431(0x1ffffff, float:9.403954E-38)
            r9 = r13 & r6
            r16 = r6
            long[] r6 = r12.f82743a
            r17 = r7
            int r7 = r12.f82745c
            r18 = r10
            r8 = 0
        Lbb:
            int r10 = r6.length
            int r10 = r10 + (-2)
            if (r8 >= r10) goto Lfe
            if (r8 >= r7) goto Lfe
            int r10 = r8 + 2
            r11 = r2
            r20 = r3
            r2 = r6[r10]
            r23 = r11
            int r11 = (int) r2
            r11 = r11 & r16
            if (r11 != r9) goto Lf6
            long r11 = (long) r14
            long r11 = r11 << r17
            long r13 = (long) r15
            long r13 = r13 & r18
            long r11 = r11 | r13
            r6[r8] = r11
            int r8 = r8 + 1
            r11 = r20
            long r11 = (long) r11
            long r11 = r11 << r17
            long r4 = (long) r4
            long r4 = r4 & r18
            long r4 = r4 | r11
            r6[r8] = r4
            r4 = 63
            long r4 = r2 >> r4
            r7 = 1
            long r4 = r4 & r7
            r7 = 60
            long r4 = r4 << r7
            long r2 = r2 | r4
            r6[r10] = r2
        Lf3:
            r11 = r23
            goto L12c
        Lf6:
            r11 = r20
            int r8 = r8 + 3
            r3 = r11
            r2 = r23
            goto Lbb
        Lfe:
            r23 = r2
            r11 = r3
            o1.E r2 = r1.H()
            if (r2 == 0) goto L10c
            int r2 = r2.f66480b
        L109:
            r18 = r2
            goto L10e
        L10c:
            r2 = -1
            goto L109
        L10e:
            r2 = 1024(0x400, float:1.435E-42)
            boolean r19 = r5.d(r2)
            r2 = 16
            boolean r20 = r5.d(r2)
            x1.f r2 = r0.f82751b
            F.B<x1.f$a> r2 = r2.f82767a
            boolean r21 = r2.a(r13)
            r22 = 512(0x200, float:7.17E-43)
            r17 = r4
            r16 = r11
            p467x1.a.b(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            goto Lf3
        L12c:
            r0.f82753d = r11
            B0.c r1 = r1.K()
            T[] r2 = r1.f755a
            int r1 = r1.f757c
            r8 = 0
        L137:
            if (r8 >= r1) goto L149
            r3 = r2[r8]
            o1.E r3 = (p291o1.E) r3
            boolean r4 = r3.h()
            if (r4 == 0) goto L146
            r0.c(r3)
        L146:
            int r8 = r8 + 1
            goto L137
        L149:
            return
    }

    public final void d(p291o1.E r10) {
            r9 = this;
            boolean r0 = r10.f66492h
            if (r0 == 0) goto L34
            r0 = 1
            r9.f82753d = r0
            int r10 = r10.f66480b
            r0 = 33554431(0x1ffffff, float:9.403954E-38)
            r10 = r10 & r0
            x1.a r1 = r9.f82750a
            long[] r2 = r1.f82743a
            int r1 = r1.f82745c
            r3 = 0
        L14:
            int r4 = r2.length
            int r4 = r4 + (-2)
            if (r3 >= r4) goto L34
            if (r3 >= r1) goto L34
            int r4 = r3 + 2
            r5 = r2[r4]
            int r7 = (int) r5
            r7 = r7 & r0
            if (r7 != r10) goto L31
            r10 = 63
            long r0 = r5 >> r10
            r7 = 1
            long r0 = r0 & r7
            r10 = 60
            long r0 = r0 << r10
            long r0 = r0 | r5
            r2[r4] = r0
            goto L34
        L31:
            int r3 = r3 + 3
            goto L14
        L34:
            r9.i()
            return
    }

    public final void e(p291o1.E r35, boolean r36) {
            r34 = this;
            r0 = r34
            r1 = r35
            boolean r2 = r1.h()
            if (r2 != 0) goto Lb
            return
        Lb:
            o1.E r2 = r1.H()
            r3 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            r5 = 0
            if (r2 == 0) goto L2a
            boolean r6 = r2.f66482c
            if (r6 != 0) goto L2a
            boolean r6 = r2.f66490g
            if (r6 == 0) goto L27
            r2.f66490g = r5
            long r6 = f(r2)
            r2.f66488f = r6
        L27:
            long r6 = r2.f66488f
            goto L30
        L2a:
            if (r2 != 0) goto L2f
            r6 = 0
            goto L30
        L2f:
            r6 = r3
        L30:
            o1.b0 r8 = r1.f66494i0
            o1.d0 r9 = r8.f66678d
            boolean r3 = O1.j.b(r6, r3)
            if (r3 != 0) goto L279
            o1.p0 r3 = r9.f66733q0
            if (r3 == 0) goto L4a
            float[] r3 = r3.mo570getUnderlyingMatrixsQKQjiQ()
            boolean r3 = com.apple.android.music.library3.librarypin.p.k(r3)
            if (r3 != 0) goto L4a
            goto L279
        L4a:
            boolean r3 = r1.f66482c
            if (r3 != 0) goto L272
            long r3 = r9.f66721e0
            long r3 = O1.j.d(r6, r3)
            o1.J r6 = r1.f66496j0
            o1.T r6 = r6.f66543p
            int r7 = r6.T()
            int r6 = r6.Q()
            long r9 = (long) r7
            r11 = 32
            long r9 = r9 << r11
            long r12 = (long) r6
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r12 & r14
            long r9 = r9 | r12
            int r12 = r1.f66480b
            boolean r13 = r1.f66492h
            x1.a r5 = r0.f82750a
            r17 = r11
            r18 = 33554431(0x1ffffff, float:9.403954E-38)
            if (r13 == 0) goto L1d9
            r19 = r14
            if (r36 != 0) goto L92
            long r14 = r1.f66484d
            boolean r8 = O1.j.b(r3, r14)
            if (r8 == 0) goto L92
            long r13 = r1.f66486e
            boolean r8 = O1.l.b(r9, r13)
            if (r8 != 0) goto L8e
            goto L92
        L8e:
            r30 = r3
            goto L26b
        L92:
            r21 = 63
            if (r2 == 0) goto L152
            int r2 = r2.f66480b
            r36 = 60
            r22 = 1
            long r13 = r3 >> r17
            int r13 = (int) r13
            long r14 = r3 & r19
            int r14 = (int) r14
            r12 = r12 & r18
            long[] r15 = r5.f82743a
            r24 = 25
            int r8 = r5.f82745c
            r25 = r6
            r11 = 0
        Lad:
            int r6 = r15.length
            int r6 = r6 + (-2)
            if (r11 >= r6) goto L14d
            if (r11 >= r8) goto L14d
            int r6 = r11 + 2
            r26 = r7
            r6 = r15[r6]
            int r6 = (int) r6
            r6 = r6 & r18
            if (r6 != r2) goto L137
            r6 = r15[r11]
            r27 = r13
            r28 = r14
            long r13 = r6 >> r17
            int r13 = (int) r13
            int r6 = (int) r6
            int r13 = r13 + r27
            int r6 = r6 + r28
            int r7 = r13 + r26
            int r14 = r6 + r25
            int r11 = r11 + 3
            r29 = r2
        Ld5:
            int r2 = r15.length
            int r2 = r2 + (-2)
            if (r11 >= r2) goto L132
            if (r11 >= r8) goto L132
            int r2 = r11 + 2
            r30 = r3
            r4 = r2
            r2 = r15[r4]
            r16 = r4
            int r4 = (int) r2
            r4 = r4 & r18
            if (r4 != r12) goto L12c
            r32 = r2
            r2 = r15[r11]
            r4 = r11
            long r11 = r2 >> r17
            int r8 = (int) r11
            int r2 = (int) r2
            int r3 = r13 - r8
            int r2 = r6 - r2
            long r11 = (long) r13
            long r11 = r11 << r17
            r25 = r11
            long r11 = (long) r6
            long r11 = r11 & r19
            long r11 = r25 | r11
            r15[r4] = r11
            int r11 = r4 + 1
            long r6 = (long) r7
            long r6 = r6 << r17
            long r12 = (long) r14
            long r12 = r12 & r19
            long r6 = r6 | r12
            r15[r11] = r6
            long r6 = r32 >> r21
            long r6 = r6 & r22
            long r6 = r6 << r36
            long r6 = r32 | r6
            r15[r16] = r6
            if (r3 != 0) goto L11c
            if (r2 == 0) goto L14f
        L11c:
            int r11 = r4 + 3
            long r6 = p467x1.b.f82747b
            long r6 = r32 & r6
            r4 = r11 & r18
            long r11 = (long) r4
            long r11 = r11 << r24
            long r6 = r6 | r11
            r5.d(r3, r2, r6)
            goto L14f
        L12c:
            r4 = r11
            int r11 = r4 + 3
            r3 = r30
            goto Ld5
        L132:
            r30 = r3
            r4 = r11
            r11 = r4
            goto L13f
        L137:
            r29 = r2
            r30 = r3
            r27 = r13
            r28 = r14
        L13f:
            int r11 = r11 + 3
            r7 = r26
            r13 = r27
            r14 = r28
            r2 = r29
            r3 = r30
            goto Lad
        L14d:
            r30 = r3
        L14f:
            r3 = 1
            goto L1d5
        L152:
            r30 = r3
            r25 = r6
            r26 = r7
            r36 = 60
            r22 = 1
            r24 = 25
            long r2 = r30 >> r17
            int r2 = (int) r2
            long r3 = r30 & r19
            int r3 = (int) r3
            int r7 = r2 + r26
            int r6 = r3 + r25
            r4 = r12 & r18
            long[] r8 = r5.f82743a
            int r11 = r5.f82745c
            r12 = 0
        L16f:
            int r13 = r8.length
            int r13 = r13 + (-2)
            if (r12 >= r13) goto L14f
            if (r12 >= r11) goto L14f
            int r13 = r12 + 2
            r14 = r8[r13]
            r25 = r8
            int r8 = (int) r14
            r8 = r8 & r18
            if (r8 != r4) goto L1cf
            r8 = r12
            r11 = r25[r8]
            r26 = r13
            r27 = r14
            long r13 = (long) r2
            long r13 = r13 << r17
            r32 = r13
            long r13 = (long) r3
            long r13 = r13 & r19
            long r13 = r32 | r13
            r25[r8] = r13
            int r4 = r8 + 1
            long r13 = (long) r7
            long r13 = r13 << r17
            long r6 = (long) r6
            long r6 = r6 & r19
            long r6 = r6 | r13
            r25[r4] = r6
            long r6 = r27 >> r21
            long r6 = r6 & r22
            long r6 = r6 << r36
            long r6 = r27 | r6
            r25[r26] = r6
            long r6 = r11 >> r17
            int r4 = (int) r6
            int r2 = r2 - r4
            int r4 = (int) r11
            int r3 = r3 - r4
            if (r2 == 0) goto L1b3
            r4 = 1
            goto L1b4
        L1b3:
            r4 = 0
        L1b4:
            if (r3 == 0) goto L1b9
            r16 = 1
            goto L1bb
        L1b9:
            r16 = 0
        L1bb:
            r4 = r4 | r16
            if (r4 == 0) goto L14f
            int r12 = r8 + 3
            long r6 = p467x1.b.f82747b
            long r6 = r27 & r6
            r4 = r12 & r18
            long r11 = (long) r4
            long r11 = r11 << r24
            long r6 = r6 | r11
            r5.d(r2, r3, r6)
            goto L14f
        L1cf:
            r8 = r12
            int r12 = r8 + 3
            r8 = r25
            goto L16f
        L1d5:
            r0.f82753d = r3
            goto L26b
        L1d9:
            r30 = r3
            r25 = r6
            r26 = r7
            r19 = r14
            r3 = 1
            r1.f66492h = r3
            r3 = 1024(0x400, float:1.435E-42)
            boolean r23 = r8.d(r3)
            r3 = 16
            boolean r24 = r8.d(r3)
            x1.f r3 = r0.f82751b
            F.B<x1.f$a> r3 = r3.f82767a
            boolean r3 = r3.a(r12)
            if (r2 == 0) goto L249
            int r2 = r2.f66480b
            long r6 = r30 >> r17
            int r4 = (int) r6
            long r6 = r30 & r19
            int r6 = (int) r6
            r7 = r17
            r17 = r12 & r18
            long[] r8 = r5.f82743a
            int r11 = r5.f82745c
            r12 = 0
        L20b:
            int r13 = r8.length
            int r13 = r13 + (-2)
            if (r12 >= r13) goto L247
            if (r12 >= r11) goto L247
            int r13 = r12 + 2
            r13 = r8[r13]
            int r13 = (int) r13
            r13 = r13 & r18
            if (r13 != r2) goto L235
            r13 = r8[r12]
            long r7 = r13 >> r7
            int r7 = (int) r7
            int r8 = (int) r13
            int r18 = r7 + r4
            int r19 = r8 + r6
            int r20 = r18 + r26
            int r21 = r19 + r25
            r22 = r2
            r25 = r3
            r16 = r5
            r26 = r12
            r16.a(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            goto L247
        L235:
            r22 = r2
            r16 = r5
            r2 = r25
            r25 = r3
            r3 = r12
            int r12 = r3 + 3
            r3 = r25
            r25 = r2
            r2 = r22
            goto L20b
        L247:
            r3 = 1
            goto L269
        L249:
            r16 = r5
            r7 = r17
            r2 = r25
            r25 = r3
            long r3 = r30 >> r7
            int r3 = (int) r3
            long r4 = r30 & r19
            int r4 = (int) r4
            int r20 = r3 + r26
            int r21 = r4 + r2
            r22 = 0
            r26 = 544(0x220, float:7.62E-43)
            r18 = r3
            r19 = r4
            r17 = r12
            p467x1.a.b(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            goto L247
        L269:
            r0.f82753d = r3
        L26b:
            r1.f66486e = r9
            r2 = r30
            r1.f66484d = r2
            return
        L272:
            r34.c(r35)
            h(r1)
            return
        L279:
            r34.c(r35)
            return
    }

    public final void g(p291o1.E r11) {
            r10 = this;
            boolean r0 = r11.f66492h
            if (r0 == 0) goto L37
            int r0 = r11.f66480b
            r1 = 33554431(0x1ffffff, float:9.403954E-38)
            r0 = r0 & r1
            x1.a r2 = r10.f82750a
            long[] r3 = r2.f82743a
            int r2 = r2.f82745c
            r4 = 0
            r5 = r4
        L12:
            int r6 = r3.length
            int r6 = r6 + (-2)
            r7 = 1
            if (r5 >= r6) goto L31
            if (r5 >= r2) goto L31
            int r6 = r5 + 2
            r8 = r3[r6]
            int r8 = (int) r8
            r8 = r8 & r1
            if (r8 != r0) goto L2e
            r0 = -1
            r3[r5] = r0
            int r5 = r5 + r7
            r3[r5] = r0
            long r0 = p467x1.b.f82748c
            r3[r6] = r0
            goto L31
        L2e:
            int r5 = r5 + 3
            goto L12
        L31:
            r11.f66492h = r4
            r10.f82753d = r7
            r10.f82755f = r7
        L37:
            return
    }

    public final void i() {
            r7 = this;
            r0 = 1
            Gf.o r1 = r7.f82756g
            if (r1 == 0) goto L7
            r2 = r0
            goto L8
        L7:
            r2 = 0
        L8:
            x1.f r3 = r7.f82751b
            long r3 = r3.f82769c
            r5 = 0
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 >= 0) goto L15
            if (r2 == 0) goto L15
            goto L1d
        L15:
            long r5 = r7.f82757h
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 != 0) goto L1e
            if (r2 == 0) goto L1e
        L1d:
            return
        L1e:
            if (r1 == 0) goto L27
            android.os.Handler r2 = O0.b.f14338a
            android.os.Handler r2 = O0.b.f14338a
            r2.removeCallbacks(r1)
        L27:
            android.os.Handler r1 = O0.b.f14338a
            long r1 = java.lang.System.currentTimeMillis()
            r5 = 16
            long r5 = (long) r5
            long r5 = r5 + r1
            long r3 = java.lang.Math.max(r3, r5)
            r7.f82757h = r3
            long r3 = r3 - r1
            Gf.o r1 = new Gf.o
            x1.c r2 = r7.f82758i
            r1.<init>(r2, r0)
            android.os.Handler r0 = O0.b.f14338a
            r0.postDelayed(r1, r3)
            r7.f82756g = r1
            return
    }
}
