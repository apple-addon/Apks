package p025b1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final void a(V0.X r43, double r44, double r46, double r48, double r50, double r52, double r54, double r56, boolean r58, boolean r59) {
            r1 = r44
            r5 = r48
            r3 = r52
            r0 = 180(0xb4, float:2.52E-43)
            double r7 = (double) r0
            double r7 = r56 / r7
            r9 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r7 = r7 * r9
            double r11 = java.lang.Math.cos(r7)
            double r13 = java.lang.Math.sin(r7)
            double r15 = r1 * r11
            double r17 = r46 * r13
            double r17 = r17 + r15
            double r17 = r17 / r3
            r15 = r9
            double r9 = -r1
            double r9 = r9 * r13
            double r19 = r46 * r11
            double r19 = r19 + r9
            double r19 = r19 / r54
            double r9 = r5 * r11
            double r21 = r50 * r13
            double r21 = r21 + r9
            double r21 = r21 / r3
            double r9 = -r5
            double r9 = r9 * r13
            double r23 = r50 * r11
            double r23 = r23 + r9
            double r23 = r23 / r54
            double r9 = r17 - r21
            double r25 = r19 - r23
            double r27 = r17 + r21
            r0 = 2
            double r0 = (double) r0
            double r27 = r27 / r0
            double r29 = r19 + r23
            double r29 = r29 / r0
            double r31 = r9 * r9
            double r33 = r25 * r25
            double r33 = r33 + r31
            r31 = 0
            int r2 = (r33 > r31 ? 1 : (r33 == r31 ? 0 : -1))
            if (r2 != 0) goto L55
            return
        L55:
            r35 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r35 = r35 / r33
            r37 = 4598175219545276416(0x3fd0000000000000, double:0.25)
            double r35 = r35 - r37
            int r2 = (r35 > r31 ? 1 : (r35 == r31 ? 0 : -1))
            if (r2 >= 0) goto L83
            double r0 = java.lang.Math.sqrt(r33)
            r7 = 4611685973391391630(0x3ffffff583a53b8e, double:1.99999)
            double r0 = r0 / r7
            float r0 = (float) r0
            double r0 = (double) r0
            double r9 = r3 * r0
            double r11 = r54 * r0
            r0 = r43
            r1 = r44
            r3 = r46
            r7 = r50
            r13 = r56
            r15 = r58
            r16 = r59
            a(r0, r1, r3, r5, r7, r9, r11, r13, r15, r16)
            return
        L83:
            r2 = r59
            double r5 = java.lang.Math.sqrt(r35)
            double r9 = r9 * r5
            double r5 = r5 * r25
            r25 = r15
            r15 = r58
            if (r15 != r2) goto L97
            double r27 = r27 - r5
            double r29 = r29 + r9
            goto L9b
        L97:
            double r27 = r27 + r5
            double r29 = r29 - r9
        L9b:
            double r5 = r19 - r29
            double r9 = r17 - r27
            double r5 = java.lang.Math.atan2(r5, r9)
            double r9 = r23 - r29
            r15 = r0
            double r0 = r21 - r27
            double r0 = java.lang.Math.atan2(r9, r0)
            double r0 = r0 - r5
            int r9 = (r0 > r31 ? 1 : (r0 == r31 ? 0 : -1))
            if (r9 < 0) goto Lb3
            r10 = 1
            goto Lb4
        Lb3:
            r10 = 0
        Lb4:
            if (r2 == r10) goto Lc2
            r17 = 4618760256179416344(0x401921fb54442d18, double:6.283185307179586)
            if (r9 <= 0) goto Lc0
            double r0 = r0 - r17
            goto Lc2
        Lc0:
            double r0 = r0 + r17
        Lc2:
            double r27 = r27 * r3
            double r29 = r29 * r54
            double r9 = r27 * r11
            double r17 = r29 * r13
            double r9 = r9 - r17
            double r27 = r27 * r13
            double r29 = r29 * r11
            double r29 = r29 + r27
            r2 = 4
            double r11 = (double) r2
            double r13 = r0 * r11
            double r13 = r13 / r25
            double r13 = java.lang.Math.abs(r13)
            double r13 = java.lang.Math.ceil(r13)
            int r2 = (int) r13
            double r13 = java.lang.Math.cos(r7)
            double r7 = java.lang.Math.sin(r7)
            double r17 = java.lang.Math.cos(r5)
            double r19 = java.lang.Math.sin(r5)
            r49 = r0
            double r0 = -r3
            double r21 = r0 * r13
            double r23 = r21 * r19
            double r25 = r54 * r7
            double r27 = r25 * r17
            double r23 = r23 - r27
            double r0 = r0 * r7
            double r19 = r19 * r0
            double r27 = r54 * r13
            double r17 = r17 * r27
            double r17 = r17 + r19
            r56 = r0
            double r0 = (double) r2
            double r0 = r49 / r0
            r54 = r0
            r19 = r5
            r31 = r23
            r0 = 0
            r5 = r44
            r23 = r17
            r17 = r46
        L119:
            if (r0 >= r2) goto L1b7
            double r33 = r19 + r54
            double r35 = java.lang.Math.sin(r33)
            double r37 = java.lang.Math.cos(r33)
            double r39 = r3 * r13
            double r39 = r39 * r37
            double r39 = r39 + r9
            double r41 = r25 * r35
            r58 = r0
            double r0 = r39 - r41
            double r39 = r3 * r7
            double r39 = r39 * r37
            double r39 = r39 + r29
            double r41 = r27 * r35
            r4 = r2
            double r2 = r41 + r39
            double r39 = r21 * r35
            double r41 = r25 * r37
            double r39 = r39 - r41
            double r35 = r35 * r56
            double r37 = r37 * r27
            double r35 = r37 + r35
            double r19 = r33 - r19
            double r37 = r19 / r15
            double r37 = java.lang.Math.tan(r37)
            double r19 = java.lang.Math.sin(r19)
            r41 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r41 = r41 * r37
            double r41 = r41 * r37
            double r41 = r41 + r11
            double r37 = java.lang.Math.sqrt(r41)
            r59 = r4
            r44 = r5
            r4 = 1
            double r5 = (double) r4
            double r37 = r37 - r5
            double r37 = r37 * r19
            r5 = 3
            double r5 = (double) r5
            double r37 = r37 / r5
            double r31 = r31 * r37
            double r5 = r31 + r44
            double r23 = r23 * r37
            r44 = r5
            double r4 = r23 + r17
            double r17 = r37 * r39
            r19 = r7
            double r6 = r0 - r17
            double r37 = r37 * r35
            r17 = r9
            double r8 = r2 - r37
            r23 = r11
            r10 = r44
            float r10 = (float) r10
            float r4 = (float) r4
            float r5 = (float) r6
            float r6 = (float) r8
            float r7 = (float) r0
            float r8 = (float) r2
            r44 = r43
            r46 = r4
            r47 = r5
            r48 = r6
            r49 = r7
            r50 = r8
            r45 = r10
            r44.K(r45, r46, r47, r48, r49, r50)
            int r4 = r58 + 1
            r5 = r0
            r0 = r4
            r9 = r17
            r7 = r19
            r11 = r23
            r19 = r33
            r23 = r35
            r31 = r39
            r17 = r2
            r3 = r52
            r2 = r59
            goto L119
        L1b7:
            return
    }

    public static final void b(java.util.List r29, V0.X r30) {
            r0 = r29
            r1 = r30
            int r2 = r1.I()
            r1.t()
            r1.y(r2)
            boolean r2 = r0.isEmpty()
            r3 = 0
            if (r2 == 0) goto L18
            b1.g$b r2 = b1.g.b.f34882c
            goto L1e
        L18:
            java.lang.Object r2 = r0.get(r3)
            b1.g r2 = (p025b1.g) r2
        L1e:
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            int r8 = r4.size()
            r9 = 0
            r10 = r3
            r3 = r9
            r4 = r3
            r11 = r4
            r12 = r11
            r18 = r12
            r19 = r18
        L2f:
            if (r10 >= r8) goto L2da
            java.lang.Object r5 = r0.get(r10)
            r13 = r5
            b1.g r13 = (p025b1.g) r13
            boolean r5 = r13 instanceof b1.g.b
            if (r5 == 0) goto L4f
            r1.close()
            r22 = r8
            r20 = r9
            r21 = r10
            r23 = r13
            r3 = r18
            r11 = r3
            r4 = r19
        L4c:
            r12 = r4
            goto L2c6
        L4f:
            boolean r5 = r13 instanceof b1.g.n
            if (r5 == 0) goto L6d
            r2 = r13
            b1.g$n r2 = (b1.g.n) r2
            float r5 = r2.f34920c
            float r11 = r11 + r5
            float r2 = r2.f34921d
            float r12 = r12 + r2
            r1.u(r5, r2)
            r22 = r8
            r20 = r9
            r21 = r10
            r18 = r11
            r19 = r12
        L69:
            r23 = r13
            goto L2c6
        L6d:
            boolean r5 = r13 instanceof b1.g.f
            if (r5 == 0) goto L88
            r2 = r13
            b1.g$f r2 = (b1.g.f) r2
            float r5 = r2.f34892c
            float r2 = r2.f34893d
            r1.J(r5, r2)
            r12 = r2
            r19 = r12
            r11 = r5
            r18 = r11
        L81:
            r22 = r8
            r20 = r9
            r21 = r10
            goto L69
        L88:
            boolean r5 = r13 instanceof b1.g.m
            if (r5 == 0) goto L9b
            r2 = r13
            b1.g$m r2 = (b1.g.m) r2
            float r5 = r2.f34918c
            float r6 = r2.f34919d
            r1.L(r5, r6)
            float r2 = r2.f34918c
            float r11 = r11 + r2
            float r12 = r12 + r6
            goto L81
        L9b:
            boolean r5 = r13 instanceof b1.g.e
            if (r5 == 0) goto Lae
            r2 = r13
            b1.g$e r2 = (b1.g.e) r2
            float r5 = r2.f34890c
            float r6 = r2.f34891d
            r1.M(r5, r6)
            float r2 = r2.f34890c
            r11 = r2
        Lac:
            r12 = r6
            goto L81
        Lae:
            boolean r5 = r13 instanceof b1.g.l
            if (r5 == 0) goto Lbe
            r2 = r13
            b1.g$l r2 = (b1.g.l) r2
            float r5 = r2.f34917c
            r1.L(r5, r9)
            float r2 = r2.f34917c
            float r11 = r11 + r2
            goto L81
        Lbe:
            boolean r5 = r13 instanceof b1.g.d
            if (r5 == 0) goto Lce
            r2 = r13
            b1.g$d r2 = (b1.g.d) r2
            float r5 = r2.f34889c
            r1.M(r5, r12)
            float r2 = r2.f34889c
            r11 = r2
            goto L81
        Lce:
            boolean r5 = r13 instanceof b1.g.r
            if (r5 == 0) goto Lde
            r2 = r13
            b1.g$r r2 = (b1.g.r) r2
            float r5 = r2.f34932c
            r1.L(r9, r5)
            float r2 = r2.f34932c
            float r12 = r12 + r2
            goto L81
        Lde:
            boolean r5 = r13 instanceof b1.g.s
            if (r5 == 0) goto Lee
            r2 = r13
            b1.g$s r2 = (b1.g.s) r2
            float r5 = r2.f34933c
            r1.M(r11, r5)
            float r2 = r2.f34933c
            r12 = r2
            goto L81
        Lee:
            boolean r5 = r13 instanceof b1.g.k
            if (r5 == 0) goto L114
            r14 = r13
            b1.g$k r14 = (b1.g.k) r14
            float r2 = r14.f34911c
            float r3 = r14.f34912d
            float r4 = r14.f34913e
            float r5 = r14.f34914f
            float r6 = r14.f34915g
            float r7 = r14.f34916h
            r1.v(r2, r3, r4, r5, r6, r7)
            float r1 = r14.f34913e
            float r1 = r1 + r11
            float r2 = r14.f34914f
            float r2 = r2 + r12
            float r3 = r14.f34915g
            float r11 = r11 + r3
            float r3 = r14.f34916h
        L10f:
            float r12 = r12 + r3
            r3 = r1
            r4 = r2
            goto L81
        L114:
            boolean r1 = r13 instanceof b1.g.c
            if (r1 == 0) goto L142
            r11 = r13
            b1.g$c r11 = (b1.g.c) r11
            float r2 = r11.f34883c
            float r3 = r11.f34884d
            float r4 = r11.f34885e
            float r5 = r11.f34886f
            float r6 = r11.f34887g
            float r7 = r11.f34888h
            r1 = r30
            r1.K(r2, r3, r4, r5, r6, r7)
            float r1 = r11.f34885e
            float r2 = r11.f34886f
            float r3 = r11.f34887g
            float r4 = r11.f34888h
            r11 = r3
            r12 = r4
            r22 = r8
            r20 = r9
            r21 = r10
            r23 = r13
            r3 = r1
            r4 = r2
            goto L2c6
        L142:
            boolean r1 = r13 instanceof b1.g.p
            if (r1 == 0) goto L16f
            boolean r1 = r2.f34873a
            if (r1 == 0) goto L151
            float r1 = r11 - r3
            float r2 = r12 - r4
            r3 = r2
            r2 = r1
            goto L153
        L151:
            r2 = r9
            r3 = r2
        L153:
            r14 = r13
            b1.g$p r14 = (b1.g.p) r14
            float r4 = r14.f34926c
            float r5 = r14.f34927d
            float r6 = r14.f34928e
            float r7 = r14.f34929f
            r1 = r30
            r1.v(r2, r3, r4, r5, r6, r7)
            float r1 = r14.f34926c
            float r1 = r1 + r11
            float r2 = r14.f34927d
            float r2 = r2 + r12
            float r3 = r14.f34928e
            float r11 = r11 + r3
            float r3 = r14.f34929f
            goto L10f
        L16f:
            boolean r1 = r13 instanceof b1.g.h
            r5 = 2
            if (r1 == 0) goto L1a6
            boolean r1 = r2.f34873a
            if (r1 == 0) goto L17e
            float r1 = (float) r5
            float r11 = r11 * r1
            float r11 = r11 - r3
            float r1 = r1 * r12
            float r12 = r1 - r4
        L17e:
            r2 = r11
            r3 = r12
            r11 = r13
            b1.g$h r11 = (b1.g.h) r11
            float r4 = r11.f34898c
            float r5 = r11.f34899d
            float r6 = r11.f34900e
            float r7 = r11.f34901f
            r1 = r30
            r1.K(r2, r3, r4, r5, r6, r7)
            float r2 = r11.f34898c
            float r3 = r11.f34899d
            float r4 = r11.f34900e
            float r5 = r11.f34901f
            r11 = r4
            r12 = r5
            r22 = r8
            r20 = r9
            r21 = r10
            r23 = r13
            r4 = r3
        L1a3:
            r3 = r2
            goto L2c6
        L1a6:
            r1 = r30
            boolean r6 = r13 instanceof b1.g.o
            if (r6 == 0) goto L1c3
            r2 = r13
            b1.g$o r2 = (b1.g.o) r2
            float r3 = r2.f34922c
            float r4 = r2.f34923d
            float r5 = r2.f34924e
            float r6 = r2.f34925f
            r1.D(r3, r4, r5, r6)
            float r2 = r2.f34922c
            float r2 = r2 + r11
            float r4 = r4 + r12
            float r11 = r11 + r5
            float r12 = r12 + r6
            r3 = r2
            goto L81
        L1c3:
            boolean r6 = r13 instanceof p025b1.g.C0416g
            if (r6 == 0) goto L1db
            r2 = r13
            b1.g$g r2 = (p025b1.g.C0416g) r2
            float r3 = r2.f34894c
            float r4 = r2.f34895d
            float r5 = r2.f34896e
            float r6 = r2.f34897f
            r1.z(r3, r4, r5, r6)
            float r2 = r2.f34894c
            r3 = r2
            r11 = r5
            goto Lac
        L1db:
            boolean r6 = r13 instanceof b1.g.q
            if (r6 == 0) goto L204
            boolean r2 = r2.f34874b
            if (r2 == 0) goto L1e8
            float r2 = r11 - r3
            float r3 = r12 - r4
            goto L1ea
        L1e8:
            r2 = r9
            r3 = r2
        L1ea:
            r4 = r13
            b1.g$q r4 = (b1.g.q) r4
            float r5 = r4.f34930c
            float r6 = r4.f34931d
            r1.D(r2, r3, r5, r6)
            float r2 = r2 + r11
            float r3 = r3 + r12
            float r4 = r4.f34930c
            float r11 = r11 + r4
            float r12 = r12 + r6
            r4 = r3
            r22 = r8
            r20 = r9
            r21 = r10
            r23 = r13
            goto L1a3
        L204:
            boolean r6 = r13 instanceof b1.g.i
            if (r6 == 0) goto L22d
            boolean r2 = r2.f34874b
            if (r2 == 0) goto L212
            float r2 = (float) r5
            float r11 = r11 * r2
            float r11 = r11 - r3
            float r2 = r2 * r12
            float r12 = r2 - r4
        L212:
            r2 = r13
            b1.g$i r2 = (b1.g.i) r2
            float r3 = r2.f34902c
            float r4 = r2.f34903d
            r1.z(r11, r12, r3, r4)
            float r2 = r2.f34902c
            r3 = r12
            r12 = r4
            r4 = r3
            r22 = r8
            r20 = r9
            r21 = r10
            r3 = r11
            r23 = r13
            r11 = r2
            goto L2c6
        L22d:
            boolean r2 = r13 instanceof b1.g.j
            if (r2 == 0) goto L280
            r2 = r13
            b1.g$j r2 = (b1.g.j) r2
            float r3 = r2.f34909h
            float r3 = r3 + r11
            float r4 = r2.f34910i
            float r4 = r4 + r12
            double r5 = (double) r11
            double r11 = (double) r12
            r14 = r5
            double r6 = (double) r3
            r5 = r8
            r16 = r9
            double r8 = (double) r4
            float r0 = r2.f34904c
            double r0 = (double) r0
            r20 = r0
            float r0 = r2.f34905d
            double r0 = (double) r0
            r22 = r0
            float r0 = r2.f34906e
            double r0 = (double) r0
            r24 = r0
            boolean r0 = r2.f34907f
            boolean r1 = r2.f34908g
            r17 = r1
            r1 = r30
            r26 = r16
            r16 = r0
            r0 = r13
            r27 = r22
            r23 = r3
            r22 = r5
            r2 = r14
            r14 = r24
            r24 = r4
            r4 = r11
            r12 = r27
            r27 = r20
            r21 = r10
            r20 = r26
            r10 = r27
            a(r1, r2, r4, r6, r8, r10, r12, r14, r16, r17)
            r3 = r23
            r11 = r3
            r4 = r24
            r12 = r4
            r23 = r0
            goto L2c6
        L280:
            r22 = r8
            r20 = r9
            r21 = r10
            r0 = r13
            boolean r1 = r0 instanceof b1.g.a
            if (r1 == 0) goto L2d4
            double r2 = (double) r11
            double r4 = (double) r12
            r1 = r0
            b1.g$a r1 = (b1.g.a) r1
            float r6 = r1.f34880h
            double r6 = (double) r6
            float r8 = r1.f34881i
            r10 = r8
            double r8 = (double) r10
            float r11 = r1.f34875c
            double r11 = (double) r11
            float r13 = r1.f34876d
            double r13 = (double) r13
            float r15 = r1.f34877e
            r16 = r2
            double r2 = (double) r15
            boolean r15 = r1.f34878f
            r23 = r0
            boolean r0 = r1.f34879g
            r24 = r10
            r10 = r11
            r12 = r13
            r26 = r1
            r1 = r30
            r27 = r16
            r17 = r0
            r0 = r26
            r16 = r15
            r14 = r2
            r2 = r27
            a(r1, r2, r4, r6, r8, r10, r12, r14, r16, r17)
            float r0 = r0.f34880h
            r3 = r0
            r11 = r3
            r4 = r24
            goto L4c
        L2c6:
            int r10 = r21 + 1
            r0 = r29
            r1 = r30
            r9 = r20
            r8 = r22
            r2 = r23
            goto L2f
        L2d4:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L2da:
            return
    }
}
