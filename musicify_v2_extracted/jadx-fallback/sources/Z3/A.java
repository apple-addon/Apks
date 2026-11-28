package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<byte[]> f27942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f27946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f27948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f27949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f27950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f27951j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f27952k;
    public final float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f27953m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final java.lang.String f27954n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final D3.g.k f27955o;

    public A(java.util.List r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, float r12, int r13, java.lang.String r14, D3.g.k r15) {
            r0 = this;
            r0.<init>()
            r0.f27942a = r1
            r0.f27943b = r2
            r0.f27944c = r3
            r0.f27945d = r4
            r0.f27946e = r5
            r0.f27947f = r6
            r0.f27948g = r7
            r0.f27949h = r8
            r0.f27950i = r9
            r0.f27951j = r10
            r0.f27952k = r11
            r0.l = r12
            r0.f27953m = r13
            r0.f27954n = r14
            r0.f27955o = r15
            return
    }

    public static Z3.A a(C3.K r35, boolean r36, D3.g.k r37) throws p509z3.B {
            r0 = r35
            r1 = 4
            if (r36 == 0) goto Lc
            r0.O(r1)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            goto L11
        L9:
            r0 = move-exception
            goto L148
        Lc:
            r2 = 21
            r0.O(r2)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
        L11:
            int r2 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r2 = r2 & 3
            int r3 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r4 = r0.f1639b     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r5 = 0
            r6 = r5
            r7 = r6
        L20:
            r8 = 1
            if (r6 >= r3) goto L3d
            r0.O(r8)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r8 = r0.H()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r9 = r5
        L2b:
            if (r9 >= r8) goto L3a
            int r10 = r0.H()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r11 = r10 + 4
            int r7 = r7 + r11
            r0.O(r10)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r9 = r9 + 1
            goto L2b
        L3a:
            int r6 = r6 + 1
            goto L20
        L3d:
            r0.N(r4)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            byte[] r4 = new byte[r7]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r6 = -1
            r9 = 1065353216(0x3f800000, float:1.0)
            r10 = 0
            r26 = r37
            r14 = r6
            r15 = r14
            r16 = r15
            r17 = r16
            r18 = r17
            r19 = r18
            r20 = r19
            r21 = r20
            r22 = r21
            r24 = r22
            r23 = r9
            r25 = r10
            r6 = r5
            r9 = r6
        L60:
            if (r6 >= r3) goto L131
            int r10 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r10 = r10 & 63
            int r11 = r0.H()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r13 = r5
            r12 = r26
        L6f:
            if (r13 >= r11) goto L126
            r27 = r8
            int r8 = r0.H()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r28 = r2
            byte[] r2 = D3.g.f2557a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            java.lang.System.arraycopy(r2, r5, r4, r9, r1)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r9 = r9 + 4
            byte[] r2 = r0.f1638a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r1 = r0.f1639b     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            java.lang.System.arraycopy(r2, r1, r4, r9, r8)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r1 = 32
            if (r10 != r1) goto L95
            if (r13 != 0) goto L95
            int r1 = r9 + r8
            D3.g$k r12 = D3.g.j(r4, r9, r1)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            goto L119
        L95:
            r1 = 33
            if (r10 != r1) goto Lf4
            if (r13 != 0) goto Lf4
            int r1 = r9 + r8
            D3.g$h r1 = D3.g.i(r4, r9, r1, r12)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r2 = r1.f2582a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r14 = r2 + 1
            int r15 = r1.f2588g     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r2 = r1.f2589h     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r5 = r1.f2584c     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r17 = r5 + 8
            int r5 = r1.f2585d     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r18 = r5 + 8
            int r5 = r1.f2592k     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r16 = r2
            int r2 = r1.l     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r19 = r2
            int r2 = r1.f2593m     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r20 = r2
            float r2 = r1.f2590i     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r21 = r2
            int r2 = r1.f2591j     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            D3.g$c r1 = r1.f2583b     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            if (r1 == 0) goto Le6
            r23 = r2
            int r2 = r1.f2566a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r29 = r2
            boolean r2 = r1.f2567b     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r30 = r2
            int r2 = r1.f2568c     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r31 = r2
            int r2 = r1.f2569d     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r32 = r2
            int[] r2 = r1.f2570e     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r1 = r1.f2571f     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r34 = r1
            r33 = r2
            java.lang.String r25 = C3.C0994l.a(r29, r30, r31, r32, r33, r34)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            goto Le8
        Le6:
            r23 = r2
        Le8:
            r24 = r23
            r23 = r21
            r21 = r20
            r20 = r19
            r19 = r5
        Lf2:
            r5 = 0
            goto L119
        Lf4:
            r1 = 39
            if (r10 != r1) goto Lf2
            if (r13 != 0) goto Lf2
            int r1 = r9 + r8
            D3.g$g r1 = D3.g.h(r4, r9, r1)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            if (r1 == 0) goto Lf2
            if (r12 == 0) goto Lf2
            int r1 = r1.f2581a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            Uf.E<D3.g$a> r2 = r12.f2599a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            r5 = 0
            java.lang.Object r2 = r2.get(r5)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            D3.g$a r2 = (D3.g.a) r2     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r2 = r2.f2562b     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            if (r1 != r2) goto L116
            r22 = 4
            goto L119
        L116:
            r1 = 5
            r22 = r1
        L119:
            int r9 = r9 + r8
            r0.O(r8)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r13 = r13 + 1
            r8 = r27
            r2 = r28
            r1 = 4
            goto L6f
        L126:
            r28 = r2
            r27 = r8
            int r6 = r6 + 1
            r26 = r12
            r1 = 4
            goto L60
        L131:
            r28 = r2
            r27 = r8
            if (r7 != 0) goto L13b
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
        L139:
            r12 = r0
            goto L140
        L13b:
            java.util.List r0 = java.util.Collections.singletonList(r4)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            goto L139
        L140:
            Z3.A r11 = new Z3.A     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            int r13 = r28 + 1
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L9
            return r11
        L148:
            if (r36 == 0) goto L14d
            java.lang.String r1 = "L-HEVC config"
            goto L14f
        L14d:
            java.lang.String r1 = "HEVC config"
        L14f:
            java.lang.String r2 = "Error parsing"
            java.lang.String r1 = r2.concat(r1)
            z3.B r0 = p509z3.B.a(r0, r1)
            throw r0
    }
}
