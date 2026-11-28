package p006a4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f28751q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f28752r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f28753s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final byte[] f28754t = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z3.C2804l f28756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f28758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f28763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Z3.InterfaceC2808p f28764j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Z3.M f28765k;
    public Z3.M l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Z3.F f28766m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f28767n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f28768o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f28769p;

    static {
            r0 = 16
            int[] r1 = new int[r0]
            r1 = {x0026: FILL_ARRAY_DATA , data: [13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1} // fill-array
            p006a4.a.f28751q = r1
            int[] r0 = new int[r0]
            r0 = {x004a: FILL_ARRAY_DATA , data: [18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1} // fill-array
            p006a4.a.f28752r = r0
            int r0 = C3.d0.f1720a
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r1 = "#!AMR\n"
            byte[] r1 = r1.getBytes(r0)
            p006a4.a.f28753s = r1
            java.lang.String r1 = "#!AMR-WB\n"
            byte[] r0 = r1.getBytes(r0)
            p006a4.a.f28754t = r0
            return
    }

    public a() {
            r1 = this;
            r1.<init>()
            r0 = 1
            byte[] r0 = new byte[r0]
            r1.f28755a = r0
            r0 = -1
            r1.f28761g = r0
            Z3.l r0 = new Z3.l
            r0.<init>()
            r1.f28756b = r0
            r1.l = r0
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r3) {
            r2 = this;
            r2.f28764j = r3
            r0 = 0
            r1 = 1
            Z3.M r0 = r3.track(r0, r1)
            r2.f28765k = r0
            r2.l = r0
            r3.endTracks()
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r1) throws java.io.IOException {
            r0 = this;
            Z3.j r1 = (Z3.C2802j) r1
            boolean r0 = r0.g(r1)
            return r0
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r25, Z3.E r26) throws java.io.IOException {
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = 0
            Z3.M r4 = r0.f28765k
            r4.getClass()
            int r4 = C3.d0.f1720a
            r4 = r1
            Z3.j r4 = (Z3.C2802j) r4
            long r4 = r4.f28092d
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 != 0) goto L28
            r4 = r1
            Z3.j r4 = (Z3.C2802j) r4
            boolean r4 = r0.g(r4)
            if (r4 == 0) goto L20
            goto L28
        L20:
            java.lang.String r0 = "Could not find AMR header."
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L28:
            boolean r4 = r0.f28769p
            r5 = 1
            if (r4 != 0) goto L6f
            r0.f28769p = r5
            boolean r4 = r0.f28757c
            java.lang.String r6 = "audio/amr-wb"
            if (r4 == 0) goto L37
            r7 = r6
            goto L39
        L37:
            java.lang.String r7 = "audio/amr"
        L39:
            if (r4 == 0) goto L3c
            goto L3e
        L3c:
            java.lang.String r6 = "audio/3gpp"
        L3e:
            if (r4 == 0) goto L43
            r8 = 16000(0x3e80, float:2.2421E-41)
            goto L45
        L43:
            r8 = 8000(0x1f40, float:1.121E-41)
        L45:
            if (r4 == 0) goto L4e
            int[] r4 = p006a4.a.f28752r
            r9 = 8
            r4 = r4[r9]
            goto L53
        L4e:
            int[] r4 = p006a4.a.f28751q
            r9 = 7
            r4 = r4[r9]
        L53:
            Z3.M r9 = r0.f28765k
            z3.r$a r10 = new z3.r$a
            r10.<init>()
            java.lang.String r7 = p509z3.A.n(r7)
            r10.f86958m = r7
            java.lang.String r6 = p509z3.A.n(r6)
            r10.f86959n = r6
            r10.f86960o = r4
            r10.f86931F = r5
            r10.f86932G = r8
            J3.C1365w.a(r10, r9)
        L6f:
            int r4 = r0.f28760f
            r6 = 20000(0x4e20, double:9.8813E-320)
            r8 = 0
            r9 = -1
            if (r4 != 0) goto Lf0
            r4 = r1
            Z3.j r4 = (Z3.C2802j) r4     // Catch: java.io.EOFException -> Lf2
            int r4 = r0.f(r4)     // Catch: java.io.EOFException -> Lf2
            r0.f28759e = r4     // Catch: java.io.EOFException -> Lf2
            r0.f28760f = r4
            int r10 = r0.f28761g
            if (r10 != r9) goto L8d
            r10 = r1
            Z3.j r10 = (Z3.C2802j) r10
            long r10 = r10.f28092d
            r0.f28761g = r4
        L8d:
            int r10 = r0.f28761g
            if (r10 != r4) goto L96
            int r10 = r0.f28762h
            int r10 = r10 + r5
            r0.f28762h = r10
        L96:
            Z3.F r10 = r0.f28766m
            boolean r11 = r10 instanceof Z3.C
            if (r11 == 0) goto Lf0
            Z3.C r10 = (Z3.C) r10
            long r11 = r0.f28763i
            long r13 = r0.f28758d
            long r11 = r11 + r13
            long r11 = r11 + r6
            r13 = r1
            Z3.j r13 = (Z3.C2802j) r13
            long r13 = r13.f28092d
            r15 = r6
            long r6 = (long) r4
            long r13 = r13 + r6
            C3.y r4 = r10.f27958b
            int r6 = r4.f1833a
            if (r6 != 0) goto Lb3
            goto Lc2
        Lb3:
            int r6 = r6 - r5
            long r6 = r4.c(r6)
            long r6 = r11 - r6
            r17 = 100000(0x186a0, double:4.94066E-319)
            int r4 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r4 >= 0) goto Lc2
            goto Lda
        Lc2:
            C3.y r4 = r10.f27958b
            int r6 = r4.f1833a
            C3.y r7 = r10.f27957a
            if (r6 != 0) goto Ld4
            int r6 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r6 <= 0) goto Ld4
            r7.a(r2)
            r4.a(r2)
        Ld4:
            r7.a(r13)
            r4.a(r11)
        Lda:
            boolean r2 = r0.f28767n
            if (r2 == 0) goto Lf4
            long r2 = r0.f28768o
            long r2 = r2 - r11
            long r2 = java.lang.Math.abs(r2)
            int r2 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            if (r2 >= 0) goto Lf4
            r0.f28767n = r8
            Z3.M r2 = r0.f28765k
            r0.l = r2
            goto Lf4
        Lf0:
            r15 = r6
            goto Lf4
        Lf2:
            r8 = r9
            goto L123
        Lf4:
            Z3.M r2 = r0.l
            int r3 = r0.f28760f
            int r1 = r2.a(r1, r3, r5)
            if (r1 != r9) goto Lff
            goto Lf2
        Lff:
            int r2 = r0.f28760f
            int r2 = r2 - r1
            r0.f28760f = r2
            if (r2 <= 0) goto L107
            goto L123
        L107:
            Z3.M r1 = r0.l
            long r2 = r0.f28763i
            long r4 = r0.f28758d
            long r18 = r2 + r4
            int r2 = r0.f28759e
            r20 = 1
            r22 = 0
            r23 = 0
            r17 = r1
            r21 = r2
            r17.e(r18, r20, r21, r22, r23)
            long r1 = r0.f28758d
            long r1 = r1 + r15
            r0.f28758d = r1
        L123:
            Z3.F r1 = r0.f28766m
            if (r1 == 0) goto L128
            goto L139
        L128:
            Z3.F$b r1 = new Z3.F$b
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.<init>(r2)
            r0.f28766m = r1
            Z3.p r2 = r0.f28764j
            r2.b(r1)
        L139:
            if (r8 != r9) goto L155
            Z3.F r1 = r0.f28766m
            boolean r2 = r1 instanceof Z3.C
            if (r2 == 0) goto L155
            long r2 = r0.f28763i
            long r4 = r0.f28758d
            long r2 = r2 + r4
            r4 = r1
            Z3.C r4 = (Z3.C) r4
            r4.f27959c = r2
            Z3.p r4 = r0.f28764j
            r4.b(r1)
            Z3.M r0 = r0.f28765k
            r0.g(r2)
        L155:
            return r8
    }

    public final int f(Z3.C2802j r4) throws java.io.IOException {
            r3 = this;
            r0 = 0
            r4.f28094f = r0
            byte[] r1 = r3.f28755a
            r2 = 1
            r4.peekFully(r1, r0, r2, r0)
            r4 = r1[r0]
            r0 = r4 & 131(0x83, float:1.84E-43)
            r1 = 0
            if (r0 > 0) goto L60
            int r4 = r4 >> 3
            r0 = 15
            r4 = r4 & r0
            if (r4 < 0) goto L3c
            if (r4 > r0) goto L3c
            boolean r0 = r3.f28757c
            if (r0 == 0) goto L26
            r2 = 10
            if (r4 < r2) goto L30
            r2 = 13
            if (r4 <= r2) goto L26
            goto L30
        L26:
            if (r0 != 0) goto L3c
            r2 = 12
            if (r4 < r2) goto L30
            r2 = 14
            if (r4 <= r2) goto L3c
        L30:
            if (r0 == 0) goto L37
            int[] r3 = p006a4.a.f28752r
            r3 = r3[r4]
            return r3
        L37:
            int[] r3 = p006a4.a.f28751q
            r3 = r3[r4]
            return r3
        L3c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal AMR "
            r0.<init>(r2)
            boolean r3 = r3.f28757c
            if (r3 == 0) goto L4a
            java.lang.String r3 = "WB"
            goto L4c
        L4a:
            java.lang.String r3 = "NB"
        L4c:
            r0.append(r3)
            java.lang.String r3 = " frame type "
            r0.append(r3)
            r0.append(r4)
            java.lang.String r3 = r0.toString()
            z3.B r3 = p509z3.B.a(r1, r3)
            throw r3
        L60:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid padding bits for frame header "
            r3.<init>(r0)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            z3.B r3 = p509z3.B.a(r1, r3)
            throw r3
    }

    public final boolean g(Z3.C2802j r6) throws java.io.IOException {
            r5 = this;
            r0 = 0
            r6.f28094f = r0
            byte[] r1 = p006a4.a.f28753s
            int r2 = r1.length
            byte[] r2 = new byte[r2]
            int r3 = r1.length
            r6.peekFully(r2, r0, r3, r0)
            boolean r2 = java.util.Arrays.equals(r2, r1)
            r3 = 1
            if (r2 == 0) goto L1a
            r5.f28757c = r0
            int r5 = r1.length
            r6.h(r5, r0)
            return r3
        L1a:
            r6.f28094f = r0
            byte[] r1 = p006a4.a.f28754t
            int r2 = r1.length
            byte[] r2 = new byte[r2]
            int r4 = r1.length
            r6.peekFully(r2, r0, r4, r0)
            boolean r2 = java.util.Arrays.equals(r2, r1)
            if (r2 == 0) goto L32
            r5.f28757c = r3
            int r5 = r1.length
            r6.h(r5, r0)
            return r3
        L32:
            return r0
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r5, long r7) {
            r4 = this;
            r0 = 0
            r4.f28758d = r0
            r2 = 0
            r4.f28759e = r2
            r4.f28760f = r2
            r4.f28768o = r7
            Z3.F r7 = r4.f28766m
            boolean r8 = r7 instanceof Z3.C
            if (r8 == 0) goto L41
            Z3.C r7 = (Z3.C) r7
            C3.y r8 = r7.f27958b
            int r0 = r8.f1833a
            if (r0 != 0) goto L1f
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L29
        L1f:
            C3.y r7 = r7.f27957a
            int r5 = C3.d0.c(r7, r5)
            long r5 = r8.c(r5)
        L29:
            r4.f28763i = r5
            long r7 = r4.f28768o
            long r7 = r7 - r5
            long r5 = java.lang.Math.abs(r7)
            r7 = 20000(0x4e20, double:9.8813E-320)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 >= 0) goto L39
            return
        L39:
            r5 = 1
            r4.f28767n = r5
            Z3.l r5 = r4.f28756b
            r4.l = r5
            return
        L41:
            int r8 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r8 == 0) goto L5d
            boolean r8 = r7 instanceof Z3.C2801i
            if (r8 == 0) goto L5d
            Z3.i r7 = (Z3.C2801i) r7
            long r2 = r7.f28082b
            long r5 = r5 - r2
            long r5 = java.lang.Math.max(r0, r5)
            r0 = 8000000(0x7a1200, double:3.952525E-317)
            long r5 = r5 * r0
            int r7 = r7.f28085e
            long r7 = (long) r7
            long r5 = r5 / r7
            r4.f28763i = r5
            return
        L5d:
            r4.f28763i = r0
            return
    }
}
