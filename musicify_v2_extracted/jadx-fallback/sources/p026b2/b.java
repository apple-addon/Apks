package p026b2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p048c2.m {

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public p048c2.f f34980I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public p048c2.e[] f34981J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public boolean f34982K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public int f34983L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public int f34984M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public int f34985N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public int f34986O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public float f34987P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public float f34988Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public java.lang.String f34989R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public java.lang.String f34990S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public java.lang.String f34991T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public java.lang.String f34992U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public int f34993V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public int f34994W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public boolean[][] f34995X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public final java.util.HashSet f34996Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public int[][] f34997Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public int f34998a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public int[][] f34999b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public int f35000c1;

    public b() {
            r6 = this;
            r6.<init>()
            r0 = 0
            r6.f34982K0 = r0
            r6.f34994W0 = r0
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r6.f34996Y0 = r1
            r6.f35000c1 = r0
            r6.m0()
            int[][] r1 = r6.f34997Z0
            r2 = 1
            if (r1 == 0) goto L30
            int r1 = r1.length
            int r3 = r6.f36544w0
            if (r1 != r3) goto L30
            boolean[][] r1 = r6.f34995X0
            if (r1 == 0) goto L30
            int r3 = r1.length
            int r4 = r6.f34983L0
            if (r3 != r4) goto L30
            r1 = r1[r0]
            int r1 = r1.length
            int r3 = r6.f34985N0
            if (r1 != r3) goto L30
            r1 = r2
            goto L31
        L30:
            r1 = r0
        L31:
            if (r1 != 0) goto L36
            r6.i0()
        L36:
            if (r1 == 0) goto L69
            r1 = r0
        L39:
            boolean[][] r3 = r6.f34995X0
            int r3 = r3.length
            if (r1 >= r3) goto L50
            r3 = r0
        L3f:
            boolean[][] r4 = r6.f34995X0
            r5 = r4[r0]
            int r5 = r5.length
            if (r3 >= r5) goto L4d
            r4 = r4[r1]
            r4[r3] = r2
            int r3 = r3 + 1
            goto L3f
        L4d:
            int r1 = r1 + 1
            goto L39
        L50:
            r1 = r0
        L51:
            int[][] r3 = r6.f34997Z0
            int r3 = r3.length
            if (r1 >= r3) goto L69
            r3 = r0
        L57:
            int[][] r4 = r6.f34997Z0
            r5 = r4[r0]
            int r5 = r5.length
            if (r3 >= r5) goto L66
            r4 = r4[r1]
            r5 = -1
            r4[r3] = r5
            int r3 = r3 + 1
            goto L57
        L66:
            int r1 = r1 + 1
            goto L51
        L69:
            r6.f34994W0 = r0
            java.lang.String r1 = r6.f34992U0
            if (r1 == 0) goto L84
            java.lang.String r1 = r1.trim()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L84
            java.lang.String r1 = r6.f34992U0
            int[][] r0 = r6.k0(r1, r0)
            if (r0 == 0) goto L84
            r6.g0(r0)
        L84:
            java.lang.String r0 = r6.f34991T0
            if (r0 == 0) goto L9d
            java.lang.String r0 = r0.trim()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L9d
            java.lang.String r0 = r6.f34991T0
            int[][] r0 = r6.k0(r0, r2)
            if (r0 == 0) goto L9d
            r6.h0(r0)
        L9d:
            return
    }

    public static void c0(p048c2.e r3) {
            float[] r0 = r3.f36455o0
            r1 = 1
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0[r1] = r2
            c2.d r0 = r3.f36412L
            r0.j()
            c2.d r0 = r3.f36414N
            r0.j()
            c2.d r3 = r3.f36415O
            r3.j()
            return
    }

    public static float[] l0(int r7, java.lang.String r8) {
            if (r8 == 0) goto L51
            java.lang.String r0 = r8.trim()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ld
            goto L51
        Ld:
            java.lang.String r0 = ","
            java.lang.String[] r8 = r8.split(r0)
            float[] r0 = new float[r7]
            r1 = 0
        L16:
            if (r1 >= r7) goto L50
            int r2 = r8.length
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r1 >= r2) goto L4b
            r2 = r8[r1]     // Catch: java.lang.Exception -> L26
            float r2 = java.lang.Float.parseFloat(r2)     // Catch: java.lang.Exception -> L26
            r0[r1] = r2     // Catch: java.lang.Exception -> L26
            goto L4d
        L26:
            r2 = move-exception
            java.io.PrintStream r4 = java.lang.System.err
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Error parsing `"
            r5.<init>(r6)
            r6 = r8[r1]
            r5.append(r6)
            java.lang.String r6 = "`: "
            r5.append(r6)
            java.lang.String r2 = r2.getMessage()
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            r4.println(r2)
            r0[r1] = r3
            goto L4d
        L4b:
            r0[r1] = r3
        L4d:
            int r1 = r1 + 1
            goto L16
        L50:
            return r0
        L51:
            r7 = 0
            return r7
    }

    @Override // p048c2.m
    public final void a0(int r5, int r6, int r7, int r8) {
            r4 = this;
            c2.e r5 = r4.f36423W
            c2.f r5 = (p048c2.f) r5
            r4.f34980I0 = r5
            int r5 = r4.f34983L0
            r6 = 0
            r7 = 1
            if (r5 < r7) goto Lc0
            int r5 = r4.f34985N0
            if (r5 >= r7) goto L12
            goto Lc0
        L12:
            r4.f34994W0 = r6
            java.lang.String r5 = r4.f34992U0
            if (r5 == 0) goto L2d
            java.lang.String r5 = r5.trim()
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L2d
            java.lang.String r5 = r4.f34992U0
            int[][] r5 = r4.k0(r5, r6)
            if (r5 == 0) goto L2d
            r4.g0(r5)
        L2d:
            java.lang.String r5 = r4.f34991T0
            if (r5 == 0) goto L43
            java.lang.String r5 = r5.trim()
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L43
            java.lang.String r5 = r4.f34991T0
            int[][] r5 = r4.k0(r5, r7)
            r4.f34999b1 = r5
        L43:
            int r5 = r4.f34983L0
            int r8 = r4.f34985N0
            int r5 = java.lang.Math.max(r5, r8)
            c2.e[] r8 = r4.f34981J0
            if (r8 != 0) goto L75
            c2.e[] r5 = new p048c2.e[r5]
            r4.f34981J0 = r5
            r5 = r6
        L54:
            c2.e[] r8 = r4.f34981J0
            int r0 = r8.length
            if (r5 >= r0) goto Lb9
            c2.e r0 = new c2.e
            r0.<init>()
            c2.e$b[] r1 = r0.f36422V
            c2.e$b r2 = c2.e.b.MATCH_CONSTRAINT
            r1[r6] = r2
            r1[r7] = r2
            int r1 = r0.hashCode()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.f36447k = r1
            r8[r5] = r0
            int r5 = r5 + 1
            goto L54
        L75:
            int r8 = r8.length
            if (r5 == r8) goto Lb9
            c2.e[] r8 = new p048c2.e[r5]
            r0 = r6
        L7b:
            if (r0 >= r5) goto La3
            c2.e[] r1 = r4.f34981J0
            int r2 = r1.length
            if (r0 >= r2) goto L87
            r1 = r1[r0]
            r8[r0] = r1
            goto La0
        L87:
            c2.e r1 = new c2.e
            r1.<init>()
            c2.e$b[] r2 = r1.f36422V
            c2.e$b r3 = c2.e.b.MATCH_CONSTRAINT
            r2[r6] = r3
            r2[r7] = r3
            int r2 = r1.hashCode()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.f36447k = r2
            r8[r0] = r1
        La0:
            int r0 = r0 + 1
            goto L7b
        La3:
            c2.e[] r7 = r4.f34981J0
            int r0 = r7.length
            if (r5 >= r0) goto Lb7
            r7 = r7[r5]
            c2.f r0 = r4.f34980I0
            java.util.ArrayList<c2.e> r0 = r0.f36557v0
            r0.remove(r7)
            r7.H()
            int r5 = r5 + 1
            goto La3
        Lb7:
            r4.f34981J0 = r8
        Lb9:
            int[][] r5 = r4.f34999b1
            if (r5 == 0) goto Lc0
            r4.h0(r5)
        Lc0:
            c2.f r5 = r4.f34980I0
            c2.e[] r4 = r4.f34981J0
            r5.getClass()
            int r7 = r4.length
        Lc8:
            if (r6 >= r7) goto Ld2
            r8 = r4[r6]
            r5.a(r8)
            int r6 = r6 + 1
            goto Lc8
        Ld2:
            return
    }

    public final void d0(p048c2.e r4, int r5, int r6, int r7, int r8) {
            r3 = this;
            c2.d r0 = r4.f36411K
            c2.e[] r1 = r3.f34981J0
            r1 = r1[r6]
            c2.d r1 = r1.f36411K
            r2 = 0
            r0.a(r1, r2)
            c2.e[] r0 = r3.f34981J0
            r0 = r0[r5]
            c2.d r0 = r0.f36412L
            c2.d r1 = r4.f36412L
            r1.a(r0, r2)
            c2.e[] r0 = r3.f34981J0
            int r6 = r6 + r8
            int r6 = r6 + (-1)
            r6 = r0[r6]
            c2.d r6 = r6.f36413M
            c2.d r8 = r4.f36413M
            r8.a(r6, r2)
            c2.e[] r3 = r3.f34981J0
            int r5 = r5 + r7
            int r5 = r5 + (-1)
            r3 = r3[r5]
            c2.d r3 = r3.f36414N
            c2.d r4 = r4.f36414N
            r4.a(r3, r2)
            return
    }

    public final int e0(int r3) {
            r2 = this;
            int r0 = r2.f34993V0
            r1 = 1
            if (r0 != r1) goto L9
            int r2 = r2.f34983L0
            int r3 = r3 / r2
            return r3
        L9:
            int r2 = r2.f34985N0
            int r3 = r3 % r2
            return r3
    }

    @Override // p048c2.e
    public final void f(V1.d r13, boolean r14) {
            r12 = this;
            super.f(r13, r14)
            int r13 = r12.f34983L0
            int r14 = r12.f34985N0
            int r13 = java.lang.Math.max(r13, r14)
            c2.e[] r14 = r12.f34981J0
            r0 = 0
            r14 = r14[r0]
            int r1 = r12.f34983L0
            java.lang.String r2 = r12.f34989R0
            float[] r1 = l0(r1, r2)
            int r2 = r12.f34983L0
            c2.d r3 = r12.f36414N
            c2.d r4 = r12.f36412L
            r5 = 1
            if (r2 != r5) goto L2f
            c0(r14)
            c2.d r13 = r14.f36412L
            r13.a(r4, r0)
            c2.d r13 = r14.f36414N
            r13.a(r3, r0)
            goto L8c
        L2f:
            r14 = r0
        L30:
            int r2 = r12.f34983L0
            if (r14 >= r2) goto L76
            c2.e[] r2 = r12.f34981J0
            r2 = r2[r14]
            c0(r2)
            if (r1 == 0) goto L43
            r6 = r1[r14]
            float[] r7 = r2.f36455o0
            r7[r5] = r6
        L43:
            c2.d r6 = r2.f36412L
            if (r14 <= 0) goto L53
            c2.e[] r7 = r12.f34981J0
            int r8 = r14 + (-1)
            r7 = r7[r8]
            c2.d r7 = r7.f36414N
            r6.a(r7, r0)
            goto L56
        L53:
            r6.a(r4, r0)
        L56:
            int r7 = r12.f34983L0
            int r7 = r7 - r5
            c2.d r2 = r2.f36414N
            if (r14 >= r7) goto L69
            c2.e[] r7 = r12.f34981J0
            int r8 = r14 + 1
            r7 = r7[r8]
            c2.d r7 = r7.f36412L
            r2.a(r7, r0)
            goto L6c
        L69:
            r2.a(r3, r0)
        L6c:
            if (r14 <= 0) goto L73
            float r2 = r12.f34988Q0
            int r2 = (int) r2
            r6.f36398g = r2
        L73:
            int r14 = r14 + 1
            goto L30
        L76:
            if (r2 >= r13) goto L8c
            c2.e[] r14 = r12.f34981J0
            r14 = r14[r2]
            c0(r14)
            c2.d r1 = r14.f36412L
            r1.a(r4, r0)
            c2.d r14 = r14.f36414N
            r14.a(r3, r0)
            int r2 = r2 + 1
            goto L76
        L8c:
            int r13 = r12.f34983L0
            int r14 = r12.f34985N0
            int r13 = java.lang.Math.max(r13, r14)
            c2.e[] r14 = r12.f34981J0
            r14 = r14[r0]
            int r1 = r12.f34985N0
            java.lang.String r2 = r12.f34990S0
            float[] r1 = l0(r1, r2)
            int r2 = r12.f34985N0
            c2.d r3 = r12.f36413M
            c2.d r4 = r12.f36411K
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r2 != r5) goto Lc4
            float[] r13 = r14.f36455o0
            r13[r0] = r6
            c2.d r13 = r14.f36411K
            r13.j()
            c2.d r13 = r14.f36413M
            r13.j()
            c2.d r13 = r14.f36411K
            r13.a(r4, r0)
            c2.d r13 = r14.f36413M
            r13.a(r3, r0)
            goto L137
        Lc4:
            r14 = r0
        Lc5:
            int r2 = r12.f34985N0
            if (r14 >= r2) goto L116
            c2.e[] r2 = r12.f34981J0
            r2 = r2[r14]
            float[] r7 = r2.f36455o0
            r7[r0] = r6
            c2.d r7 = r2.f36411K
            r7.j()
            c2.d r7 = r2.f36413M
            r7.j()
            if (r1 == 0) goto Le3
            r7 = r1[r14]
            float[] r8 = r2.f36455o0
            r8[r0] = r7
        Le3:
            c2.d r7 = r2.f36411K
            if (r14 <= 0) goto Lf3
            c2.e[] r8 = r12.f34981J0
            int r9 = r14 + (-1)
            r8 = r8[r9]
            c2.d r8 = r8.f36413M
            r7.a(r8, r0)
            goto Lf6
        Lf3:
            r7.a(r4, r0)
        Lf6:
            int r8 = r12.f34985N0
            int r8 = r8 - r5
            c2.d r2 = r2.f36413M
            if (r14 >= r8) goto L109
            c2.e[] r8 = r12.f34981J0
            int r9 = r14 + 1
            r8 = r8[r9]
            c2.d r8 = r8.f36411K
            r2.a(r8, r0)
            goto L10c
        L109:
            r2.a(r3, r0)
        L10c:
            if (r14 <= 0) goto L113
            float r2 = r12.f34987P0
            int r2 = (int) r2
            r7.f36398g = r2
        L113:
            int r14 = r14 + 1
            goto Lc5
        L116:
            if (r2 >= r13) goto L137
            c2.e[] r14 = r12.f34981J0
            r14 = r14[r2]
            float[] r1 = r14.f36455o0
            r1[r0] = r6
            c2.d r1 = r14.f36411K
            r1.j()
            c2.d r1 = r14.f36413M
            r1.j()
            c2.d r1 = r14.f36411K
            r1.a(r4, r0)
            c2.d r14 = r14.f36413M
            r14.a(r3, r0)
            int r2 = r2 + 1
            goto L116
        L137:
            r13 = r0
        L138:
            int r14 = r12.f36544w0
            if (r13 >= r14) goto L1d0
            java.util.HashSet r14 = r12.f34996Y0
            c2.e[] r1 = r12.f36543v0
            r1 = r1[r13]
            java.lang.String r1 = r1.f36447k
            boolean r14 = r14.contains(r1)
            if (r14 == 0) goto L14d
        L14a:
            r6 = r12
            goto L1cb
        L14d:
            r14 = r0
            r1 = r14
        L14f:
            r2 = -1
            if (r14 != 0) goto L178
            int r1 = r12.f34994W0
            int r3 = r12.f34983L0
            int r4 = r12.f34985N0
            int r3 = r3 * r4
            if (r1 < r3) goto L15d
            r1 = r2
            goto L178
        L15d:
            int r2 = r12.f0(r1)
            int r3 = r12.f34994W0
            int r3 = r12.e0(r3)
            boolean[][] r4 = r12.f34995X0
            r2 = r4[r2]
            boolean r4 = r2[r3]
            if (r4 == 0) goto L172
            r2[r3] = r0
            r14 = r5
        L172:
            int r2 = r12.f34994W0
            int r2 = r2 + r5
            r12.f34994W0 = r2
            goto L14f
        L178:
            int r8 = r12.f0(r1)
            int r9 = r12.e0(r1)
            if (r1 != r2) goto L183
            goto L1d0
        L183:
            int r14 = r12.f34998a1
            r2 = 2
            r14 = r14 & r2
            if (r14 <= 0) goto L1c1
            int[][] r14 = r12.f34999b1
            if (r14 == 0) goto L1c1
            int r3 = r12.f35000c1
            int r4 = r14.length
            if (r3 >= r4) goto L1c1
            r14 = r14[r3]
            r3 = r14[r0]
            if (r3 != r1) goto L1c1
            boolean[][] r1 = r12.f34995X0
            r1 = r1[r8]
            r1[r9] = r5
            r1 = r14[r5]
            r14 = r14[r2]
            boolean r14 = r12.j0(r8, r9, r1, r14)
            if (r14 != 0) goto L1a9
            goto L14a
        L1a9:
            c2.e[] r14 = r12.f36543v0
            r7 = r14[r13]
            int[][] r14 = r12.f34999b1
            int r1 = r12.f35000c1
            r14 = r14[r1]
            r10 = r14[r5]
            r11 = r14[r2]
            r6 = r12
            r6.d0(r7, r8, r9, r10, r11)
            int r12 = r6.f35000c1
            int r12 = r12 + r5
            r6.f35000c1 = r12
            goto L1cb
        L1c1:
            r6 = r12
            c2.e[] r12 = r6.f36543v0
            r7 = r12[r13]
            r10 = 1
            r11 = 1
            r6.d0(r7, r8, r9, r10, r11)
        L1cb:
            int r13 = r13 + 1
            r12 = r6
            goto L138
        L1d0:
            return
    }

    public final int f0(int r3) {
            r2 = this;
            int r0 = r2.f34993V0
            r1 = 1
            if (r0 != r1) goto L9
            int r2 = r2.f34983L0
            int r3 = r3 % r2
            return r3
        L9:
            int r2 = r2.f34985N0
            int r3 = r3 / r2
            return r3
    }

    public final void g0(int[][] r9) {
            r8 = this;
            int r0 = r9.length
            r1 = 0
            r2 = r1
        L3:
            if (r2 >= r0) goto L23
            r3 = r9[r2]
            r4 = r3[r1]
            int r4 = r8.f0(r4)
            r5 = r3[r1]
            int r5 = r8.e0(r5)
            r6 = 1
            r6 = r3[r6]
            r7 = 2
            r3 = r3[r7]
            boolean r3 = r8.j0(r4, r5, r6, r3)
            if (r3 != 0) goto L20
            goto L23
        L20:
            int r2 = r2 + 1
            goto L3
        L23:
            return
    }

    public final void h0(int[][] r11) {
            r10 = this;
            int r0 = r10.f34998a1
            r1 = 2
            r0 = r0 & r1
            if (r0 <= 0) goto L7
            return
        L7:
            r0 = 0
            r2 = r0
        L9:
            int r3 = r11.length
            if (r2 >= r3) goto L47
            r3 = r11[r2]
            r3 = r3[r0]
            int r6 = r10.f0(r3)
            r3 = r11[r2]
            r3 = r3[r0]
            int r7 = r10.e0(r3)
            r3 = r11[r2]
            r4 = 1
            r5 = r3[r4]
            r3 = r3[r1]
            boolean r3 = r10.j0(r6, r7, r5, r3)
            if (r3 != 0) goto L2a
            goto L47
        L2a:
            c2.e[] r3 = r10.f36543v0
            r5 = r3[r2]
            r3 = r11[r2]
            r8 = r3[r4]
            r9 = r3[r1]
            r4 = r10
            r4.d0(r5, r6, r7, r8, r9)
            c2.e[] r10 = r4.f36543v0
            r10 = r10[r2]
            java.lang.String r10 = r10.f36447k
            java.util.HashSet r3 = r4.f34996Y0
            r3.add(r10)
            int r2 = r2 + 1
            r10 = r4
            goto L9
        L47:
            return
    }

    public final void i0() {
            r7 = this;
            int r0 = r7.f34983L0
            int r1 = r7.f34985N0
            r2 = 2
            int[] r3 = new int[r2]
            r4 = 1
            r3[r4] = r1
            r1 = 0
            r3[r1] = r0
            java.lang.Class r0 = java.lang.Boolean.TYPE
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r0, r3)
            boolean[][] r0 = (boolean[][]) r0
            r7.f34995X0 = r0
            int r3 = r0.length
            r5 = r1
        L19:
            if (r5 >= r3) goto L23
            r6 = r0[r5]
            java.util.Arrays.fill(r6, r4)
            int r5 = r5 + 1
            goto L19
        L23:
            int r0 = r7.f36544w0
            if (r0 <= 0) goto L44
            int[] r2 = new int[r2]
            r3 = 4
            r2[r4] = r3
            r2[r1] = r0
            java.lang.Class r0 = java.lang.Integer.TYPE
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r0, r2)
            int[][] r0 = (int[][]) r0
            r7.f34997Z0 = r0
            int r7 = r0.length
        L39:
            if (r1 >= r7) goto L44
            r2 = r0[r1]
            r3 = -1
            java.util.Arrays.fill(r2, r3)
            int r1 = r1 + 1
            goto L39
        L44:
            return
    }

    public final boolean j0(int r6, int r7, int r8, int r9) {
            r5 = this;
            r0 = r6
        L1:
            int r1 = r6 + r8
            if (r0 >= r1) goto L25
            r1 = r7
        L6:
            int r2 = r7 + r9
            if (r1 >= r2) goto L22
            boolean[][] r2 = r5.f34995X0
            int r3 = r2.length
            r4 = 0
            if (r0 >= r3) goto L21
            r3 = r2[r4]
            int r3 = r3.length
            if (r1 >= r3) goto L21
            r2 = r2[r0]
            boolean r3 = r2[r1]
            if (r3 != 0) goto L1c
            goto L21
        L1c:
            r2[r1] = r4
            int r1 = r1 + 1
            goto L6
        L21:
            return r4
        L22:
            int r0 = r0 + 1
            goto L1
        L25:
            r5 = 1
            return r5
    }

    public final int[][] k0(java.lang.String r12, boolean r13) {
            r11 = this;
            java.lang.String r0 = ","
            java.lang.String[] r12 = r12.split(r0)     // Catch: java.lang.Exception -> L104
            b2.a r0 = new b2.a     // Catch: java.lang.Exception -> L104
            r0.<init>()     // Catch: java.lang.Exception -> L104
            java.util.Arrays.sort(r12, r0)     // Catch: java.lang.Exception -> L104
            int r0 = r12.length     // Catch: java.lang.Exception -> L104
            r1 = 2
            int[] r2 = new int[r1]     // Catch: java.lang.Exception -> L104
            r3 = 3
            r4 = 1
            r2[r4] = r3     // Catch: java.lang.Exception -> L104
            r3 = 0
            r2[r3] = r0     // Catch: java.lang.Exception -> L104
            java.lang.Class r0 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L104
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r0, r2)     // Catch: java.lang.Exception -> L104
            int[][] r0 = (int[][]) r0     // Catch: java.lang.Exception -> L104
            int r2 = r11.f34983L0     // Catch: java.lang.Exception -> L104
            java.lang.String r5 = ":"
            if (r2 == r4) goto L7e
            int r2 = r11.f34985N0     // Catch: java.lang.Exception -> L104
            if (r2 != r4) goto L2c
            goto L7e
        L2c:
            r13 = r3
        L2d:
            int r2 = r12.length     // Catch: java.lang.Exception -> L104
            if (r13 >= r2) goto L7d
            r2 = r12[r13]     // Catch: java.lang.Exception -> L104
            java.lang.String r2 = r2.trim()     // Catch: java.lang.Exception -> L104
            java.lang.String[] r2 = r2.split(r5)     // Catch: java.lang.Exception -> L104
            r6 = r2[r4]     // Catch: java.lang.Exception -> L104
            java.lang.String r7 = "x"
            java.lang.String[] r6 = r6.split(r7)     // Catch: java.lang.Exception -> L104
            r7 = r0[r13]     // Catch: java.lang.Exception -> L104
            r2 = r2[r3]     // Catch: java.lang.Exception -> L104
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Exception -> L104
            r7[r3] = r2     // Catch: java.lang.Exception -> L104
            int r2 = r11.f34998a1     // Catch: java.lang.Exception -> L104
            r2 = r2 & r4
            if (r2 <= 0) goto L66
            r2 = r0[r13]     // Catch: java.lang.Exception -> L104
            r7 = r6[r4]     // Catch: java.lang.Exception -> L104
            int r7 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.Exception -> L104
            r2[r4] = r7     // Catch: java.lang.Exception -> L104
            r2 = r0[r13]     // Catch: java.lang.Exception -> L104
            r6 = r6[r3]     // Catch: java.lang.Exception -> L104
            int r6 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.Exception -> L104
            r2[r1] = r6     // Catch: java.lang.Exception -> L104
            goto L7a
        L66:
            r2 = r0[r13]     // Catch: java.lang.Exception -> L104
            r7 = r6[r3]     // Catch: java.lang.Exception -> L104
            int r7 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.Exception -> L104
            r2[r4] = r7     // Catch: java.lang.Exception -> L104
            r2 = r0[r13]     // Catch: java.lang.Exception -> L104
            r6 = r6[r4]     // Catch: java.lang.Exception -> L104
            int r6 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.Exception -> L104
            r2[r1] = r6     // Catch: java.lang.Exception -> L104
        L7a:
            int r13 = r13 + 1
            goto L2d
        L7d:
            return r0
        L7e:
            r2 = r3
            r6 = r2
            r7 = r6
        L81:
            int r8 = r12.length     // Catch: java.lang.Exception -> L104
            if (r2 >= r8) goto Lcd
            r8 = r12[r2]     // Catch: java.lang.Exception -> L104
            java.lang.String r8 = r8.trim()     // Catch: java.lang.Exception -> L104
            java.lang.String[] r8 = r8.split(r5)     // Catch: java.lang.Exception -> L104
            r9 = r0[r2]     // Catch: java.lang.Exception -> L104
            r10 = r8[r3]     // Catch: java.lang.Exception -> L104
            int r10 = java.lang.Integer.parseInt(r10)     // Catch: java.lang.Exception -> L104
            r9[r3] = r10     // Catch: java.lang.Exception -> L104
            r9 = r0[r2]     // Catch: java.lang.Exception -> L104
            r9[r4] = r4     // Catch: java.lang.Exception -> L104
            r9[r1] = r4     // Catch: java.lang.Exception -> L104
            int r10 = r11.f34985N0     // Catch: java.lang.Exception -> L104
            if (r10 != r4) goto Lb3
            r10 = r8[r4]     // Catch: java.lang.Exception -> L104
            int r10 = java.lang.Integer.parseInt(r10)     // Catch: java.lang.Exception -> L104
            r9[r4] = r10     // Catch: java.lang.Exception -> L104
            r9 = r0[r2]     // Catch: java.lang.Exception -> L104
            r9 = r9[r4]     // Catch: java.lang.Exception -> L104
            int r6 = r6 + r9
            if (r13 == 0) goto Lb3
            int r6 = r6 + (-1)
        Lb3:
            int r9 = r11.f34983L0     // Catch: java.lang.Exception -> L104
            if (r9 != r4) goto Lca
            r9 = r0[r2]     // Catch: java.lang.Exception -> L104
            r8 = r8[r4]     // Catch: java.lang.Exception -> L104
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.Exception -> L104
            r9[r1] = r8     // Catch: java.lang.Exception -> L104
            r8 = r0[r2]     // Catch: java.lang.Exception -> L104
            r8 = r8[r1]     // Catch: java.lang.Exception -> L104
            int r7 = r7 + r8
            if (r13 == 0) goto Lca
            int r7 = r7 + (-1)
        Lca:
            int r2 = r2 + 1
            goto L81
        Lcd:
            r12 = 50
            if (r6 == 0) goto Le8
            boolean r13 = r11.f34982K0     // Catch: java.lang.Exception -> L104
            if (r13 != 0) goto Le8
            int r13 = r11.f34983L0     // Catch: java.lang.Exception -> L104
            int r13 = r13 + r6
            if (r13 <= r12) goto Ldb
            goto Le8
        Ldb:
            int r1 = r11.f34984M0     // Catch: java.lang.Exception -> L104
            if (r1 != r13) goto Le0
            goto Le8
        Le0:
            r11.f34984M0 = r13     // Catch: java.lang.Exception -> L104
            r11.m0()     // Catch: java.lang.Exception -> L104
            r11.i0()     // Catch: java.lang.Exception -> L104
        Le8:
            if (r7 == 0) goto L101
            boolean r13 = r11.f34982K0     // Catch: java.lang.Exception -> L104
            if (r13 != 0) goto L101
            int r13 = r11.f34985N0     // Catch: java.lang.Exception -> L104
            int r13 = r13 + r7
            if (r13 <= r12) goto Lf4
            goto L101
        Lf4:
            int r12 = r11.f34986O0     // Catch: java.lang.Exception -> L104
            if (r12 != r13) goto Lf9
            goto L101
        Lf9:
            r11.f34986O0 = r13     // Catch: java.lang.Exception -> L104
            r11.m0()     // Catch: java.lang.Exception -> L104
            r11.i0()     // Catch: java.lang.Exception -> L104
        L101:
            r11.f34982K0 = r4     // Catch: java.lang.Exception -> L104
            return r0
        L104:
            r11 = 0
            return r11
    }

    public final void m0() {
            r4 = this;
            int r0 = r4.f34984M0
            if (r0 == 0) goto Le
            int r1 = r4.f34986O0
            if (r1 != 0) goto L9
            goto Le
        L9:
            r4.f34983L0 = r0
            r4.f34985N0 = r1
            return
        Le:
            int r1 = r4.f34986O0
            if (r1 <= 0) goto L1d
            r4.f34985N0 = r1
            int r0 = r4.f36544w0
            int r0 = r0 + r1
            int r0 = r0 + (-1)
            int r0 = r0 / r1
            r4.f34983L0 = r0
            return
        L1d:
            if (r0 <= 0) goto L2a
            r4.f34983L0 = r0
            int r1 = r4.f36544w0
            int r1 = r1 + r0
            int r1 = r1 + (-1)
            int r1 = r1 / r0
            r4.f34985N0 = r1
            return
        L2a:
            int r0 = r4.f36544w0
            double r0 = (double) r0
            double r0 = java.lang.Math.sqrt(r0)
            r2 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            double r0 = r0 + r2
            int r0 = (int) r0
            r4.f34983L0 = r0
            int r1 = r4.f36544w0
            int r1 = r1 + r0
            int r1 = r1 + (-1)
            int r1 = r1 / r0
            r4.f34985N0 = r1
            return
    }
}
