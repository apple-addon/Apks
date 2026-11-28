package U;

/* JADX INFO: renamed from: U.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2403c {
    public static final void a(O0.i r27, U.L r28, S.T0 r29, S.C2057e.m r30, O0.e.a r31, O.C r32, boolean r33, K.X0 r34, p308oi.l r35, p506z0.InterfaceC6988n r36, int r37, int r38) {
            r10 = r37
            r0 = 53695811(0x3335543, float:5.270125E-37)
            r1 = r36
            z0.q r0 = r1.i(r0)
            r1 = r38 & 1
            if (r1 == 0) goto L15
            r2 = r10 | 6
            r3 = r2
            r2 = r27
            goto L29
        L15:
            r2 = r10 & 6
            if (r2 != 0) goto L26
            r2 = r27
            boolean r3 = r0.O(r2)
            if (r3 == 0) goto L23
            r3 = 4
            goto L24
        L23:
            r3 = 2
        L24:
            r3 = r3 | r10
            goto L29
        L26:
            r2 = r27
            r3 = r10
        L29:
            r4 = r10 & 48
            if (r4 != 0) goto L42
            r4 = r38 & 2
            if (r4 != 0) goto L3c
            r4 = r28
            boolean r5 = r0.O(r4)
            if (r5 == 0) goto L3e
            r5 = 32
            goto L40
        L3c:
            r4 = r28
        L3e:
            r5 = 16
        L40:
            r3 = r3 | r5
            goto L44
        L42:
            r4 = r28
        L44:
            r5 = r38 & 4
            if (r5 == 0) goto L4d
            r3 = r3 | 384(0x180, float:5.38E-43)
        L4a:
            r6 = r29
            goto L5f
        L4d:
            r6 = r10 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L4a
            r6 = r29
            boolean r7 = r0.O(r6)
            if (r7 == 0) goto L5c
            r7 = 256(0x100, float:3.59E-43)
            goto L5e
        L5c:
            r7 = 128(0x80, float:1.8E-43)
        L5e:
            r3 = r3 | r7
        L5f:
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            r7 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L7a
            r7 = r38 & 16
            if (r7 != 0) goto L74
            r7 = r30
            boolean r8 = r0.O(r7)
            if (r8 == 0) goto L76
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L78
        L74:
            r7 = r30
        L76:
            r8 = 8192(0x2000, float:1.148E-41)
        L78:
            r3 = r3 | r8
            goto L7c
        L7a:
            r7 = r30
        L7c:
            r8 = r38 & 32
            r9 = 196608(0x30000, float:2.75506E-40)
            if (r8 == 0) goto L86
            r3 = r3 | r9
        L83:
            r9 = r31
            goto L97
        L86:
            r9 = r9 & r10
            if (r9 != 0) goto L83
            r9 = r31
            boolean r11 = r0.O(r9)
            if (r11 == 0) goto L94
            r11 = 131072(0x20000, float:1.83671E-40)
            goto L96
        L94:
            r11 = 65536(0x10000, float:9.1835E-41)
        L96:
            r3 = r3 | r11
        L97:
            r11 = 1572864(0x180000, float:2.204052E-39)
            r11 = r11 & r10
            if (r11 != 0) goto L9f
            r11 = 524288(0x80000, float:7.34684E-40)
            r3 = r3 | r11
        L9f:
            r11 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = r11 | r3
            r12 = 100663296(0x6000000, float:2.4074124E-35)
            r12 = r12 & r10
            if (r12 != 0) goto Laa
            r11 = 46137344(0x2c00000, float:2.8211864E-37)
            r11 = r11 | r3
        Laa:
            r3 = 805306368(0x30000000, float:4.656613E-10)
            r3 = r3 & r10
            if (r3 != 0) goto Lbe
            r3 = r35
            boolean r12 = r0.C(r3)
            if (r12 == 0) goto Lba
            r12 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lbc
        Lba:
            r12 = 268435456(0x10000000, float:2.524355E-29)
        Lbc:
            r11 = r11 | r12
            goto Lc0
        Lbe:
            r3 = r35
        Lc0:
            r12 = 306783379(0x12492493, float:6.34695E-28)
            r12 = r12 & r11
            r13 = 1
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            r15 = 0
            if (r12 == r14) goto Lcd
            r12 = r13
            goto Lce
        Lcd:
            r12 = r15
        Lce:
            r14 = r11 & 1
            boolean r12 = r0.s(r14, r12)
            if (r12 == 0) goto L1a1
            r0.z0()
            r12 = r10 & 1
            r14 = -238551041(0xfffffffff1c7ffff, float:-1.9807039E30)
            r16 = -57345(0xffffffffffff1fff, float:NaN)
            if (r12 == 0) goto L109
            boolean r12 = r0.g0()
            if (r12 == 0) goto Lea
            goto L109
        Lea:
            r0.I()
            r1 = r38 & 2
            if (r1 == 0) goto Lf3
            r11 = r11 & (-113(0xffffffffffffff8f, float:NaN))
        Lf3:
            r1 = r38 & 16
            if (r1 == 0) goto Lf9
            r11 = r11 & r16
        Lf9:
            r1 = r11 & r14
            r15 = r32
            r16 = r33
            r17 = r34
            r11 = r2
            r13 = r6
        L103:
            r12 = r4
            r19 = r7
            r18 = r9
            goto L15f
        L109:
            if (r1 == 0) goto L10e
            O0.i$a r1 = O0.i.a.f14365a
            goto L10f
        L10e:
            r1 = r2
        L10f:
            r2 = r38 & 2
            if (r2 == 0) goto L11b
            r2 = 3
            U.L r2 = U.O.a(r15, r0, r2)
            r11 = r11 & (-113(0xffffffffffffff8f, float:NaN))
            r4 = r2
        L11b:
            if (r5 == 0) goto L124
            float r2 = (float) r15
            S.T0 r5 = new S.T0
            r5.<init>(r2, r2, r2, r2)
            goto L125
        L124:
            r5 = r6
        L125:
            r2 = r38 & 16
            if (r2 == 0) goto L12e
            S.e$l r2 = S.C2057e.f18733c
            r11 = r11 & r16
            r7 = r2
        L12e:
            if (r8 == 0) goto L133
            O0.e$a r2 = O0.c.a.f14350m
            r9 = r2
        L133:
            I.y r2 = H.e1.a(r0)
            boolean r6 = r0.O(r2)
            java.lang.Object r8 = r0.A()
            if (r6 != 0) goto L145
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r6) goto L14d
        L145:
            O.C r8 = new O.C
            r8.<init>(r2)
            r0.t(r8)
        L14d:
            r2 = r8
            O.C r2 = (O.C) r2
            K.X0 r6 = K.a1.a(r0)
            r8 = r11 & r14
            r11 = r1
            r15 = r2
            r17 = r6
            r1 = r8
            r16 = r13
            r13 = r5
            goto L103
        L15f:
            r0.Z()
            r2 = r1 & 14
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
            r4 = r1 & 112(0x70, float:1.57E-43)
            r2 = r2 | r4
            r4 = r1 & 896(0x380, float:1.256E-42)
            r2 = r2 | r4
            r4 = r1 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 | r4
            int r4 = r1 >> 3
            r5 = 3670016(0x380000, float:5.142788E-39)
            r4 = r4 & r5
            r2 = r2 | r4
            int r4 = r1 << 12
            r5 = 1879048192(0x70000000, float:1.5845633E29)
            r4 = r4 & r5
            r24 = r2 | r4
            int r2 = r1 >> 12
            r2 = r2 & 14
            int r1 = r1 >> 18
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r25 = r2 | r1
            r20 = 0
            r21 = 0
            r14 = 1
            r26 = 6400(0x1900, float:8.968E-42)
            r23 = r0
            r22 = r3
            U.v.a(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r1 = r11
            r2 = r12
            r3 = r13
            r6 = r15
            r7 = r16
            r8 = r17
            r5 = r18
            r4 = r19
            goto L1b1
        L1a1:
            r23 = r0
            r23.I()
            r8 = r34
            r1 = r2
            r2 = r4
            r3 = r6
            r4 = r7
            r5 = r9
            r6 = r32
            r7 = r33
        L1b1:
            z0.S0 r12 = r23.a0()
            if (r12 == 0) goto L1c2
            U.b r0 = new U.b
            r9 = r35
            r11 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L1c2:
            return
    }

    public static final void b(O0.i.a r27, U.L r28, S.T0 r29, S.C2057e.InterfaceC0196e r30, O0.e.b r31, O.C r32, boolean r33, K.X0 r34, p308oi.l r35, p506z0.InterfaceC6988n r36, int r37, int r38) {
            r10 = r37
            r0 = -1884325601(0xffffffff8faf791f, float:-1.7302986E-29)
            r1 = r36
            z0.q r0 = r1.i(r0)
            r1 = r10 | 6
            r2 = r38 & 2
            if (r2 != 0) goto L1c
            r2 = r28
            boolean r3 = r0.O(r2)
            if (r3 == 0) goto L1e
            r3 = 32
            goto L20
        L1c:
            r2 = r28
        L1e:
            r3 = 16
        L20:
            r1 = r1 | r3
            r3 = r10 & 384(0x180, float:5.38E-43)
            r13 = r29
            if (r3 != 0) goto L33
            boolean r3 = r0.O(r13)
            if (r3 == 0) goto L30
            r3 = 256(0x100, float:3.59E-43)
            goto L32
        L30:
            r3 = 128(0x80, float:1.8E-43)
        L32:
            r1 = r1 | r3
        L33:
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            r3 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto L4e
            r3 = r38 & 16
            if (r3 != 0) goto L48
            r3 = r30
            boolean r4 = r0.O(r3)
            if (r4 == 0) goto L4a
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L4c
        L48:
            r3 = r30
        L4a:
            r4 = 8192(0x2000, float:1.148E-41)
        L4c:
            r1 = r1 | r4
            goto L50
        L4e:
            r3 = r30
        L50:
            r4 = 46858240(0x2cb0000, float:2.982817E-37)
            r1 = r1 | r4
            r9 = r35
            boolean r4 = r0.C(r9)
            if (r4 == 0) goto L5e
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            goto L60
        L5e:
            r4 = 268435456(0x10000000, float:2.524355E-29)
        L60:
            r1 = r1 | r4
            r4 = 306783379(0x12492493, float:6.34695E-28)
            r4 = r4 & r1
            r5 = 1
            r6 = 306783378(0x12492492, float:6.3469493E-28)
            r7 = 0
            if (r4 == r6) goto L6e
            r4 = r5
            goto L6f
        L6e:
            r4 = r7
        L6f:
            r6 = r1 & 1
            boolean r4 = r0.s(r6, r4)
            if (r4 == 0) goto L120
            r0.z0()
            r4 = r10 & 1
            r6 = -238551041(0xfffffffff1c7ffff, float:-1.9807039E30)
            r8 = -57345(0xffffffffffff1fff, float:NaN)
            if (r4 == 0) goto La8
            boolean r4 = r0.g0()
            if (r4 == 0) goto L8b
            goto La8
        L8b:
            r0.I()
            r4 = r38 & 2
            if (r4 == 0) goto L94
            r1 = r1 & (-113(0xffffffffffffff8f, float:NaN))
        L94:
            r4 = r38 & 16
            if (r4 == 0) goto L99
            r1 = r1 & r8
        L99:
            r1 = r1 & r6
            r11 = r27
            r20 = r31
            r15 = r32
            r16 = r33
            r17 = r34
        La4:
            r12 = r2
            r21 = r3
            goto Le9
        La8:
            O0.i$a r4 = O0.i.a.f14365a
            r11 = r38 & 2
            if (r11 == 0) goto Lb5
            r2 = 3
            U.L r2 = U.O.a(r7, r0, r2)
            r1 = r1 & (-113(0xffffffffffffff8f, float:NaN))
        Lb5:
            r7 = r38 & 16
            if (r7 == 0) goto Lbc
            S.e$k r3 = S.C2057e.f18731a
            r1 = r1 & r8
        Lbc:
            O0.e$b r7 = O0.c.a.f14348j
            I.y r8 = H.e1.a(r0)
            boolean r11 = r0.O(r8)
            java.lang.Object r12 = r0.A()
            if (r11 != 0) goto Ld0
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != r11) goto Ld8
        Ld0:
            O.C r12 = new O.C
            r12.<init>(r8)
            r0.t(r12)
        Ld8:
            r8 = r12
            O.C r8 = (O.C) r8
            K.X0 r11 = K.a1.a(r0)
            r1 = r1 & r6
            r16 = r5
            r20 = r7
            r15 = r8
            r17 = r11
            r11 = r4
            goto La4
        Le9:
            r0.Z()
            r2 = r1 & 112(0x70, float:1.57E-43)
            r3 = 24582(0x6006, float:3.4447E-41)
            r2 = r2 | r3
            r3 = r1 & 896(0x380, float:1.256E-42)
            r2 = r2 | r3
            r3 = 1575936(0x180c00, float:2.208357E-39)
            r24 = r2 | r3
            int r2 = r1 >> 6
            r2 = r2 & 896(0x380, float:1.256E-42)
            r3 = 48
            r2 = r2 | r3
            int r1 = r1 >> 18
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r25 = r2 | r1
            r18 = 0
            r19 = 0
            r14 = 0
            r26 = 1792(0x700, float:2.511E-42)
            r23 = r0
            r22 = r9
            U.v.a(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r1 = r11
            r2 = r12
            r6 = r15
            r7 = r16
            r8 = r17
            r5 = r20
            r4 = r21
            goto L130
        L120:
            r23 = r0
            r23.I()
            r1 = r27
            r5 = r31
            r6 = r32
            r7 = r33
            r8 = r34
            r4 = r3
        L130:
            z0.S0 r12 = r23.a0()
            if (r12 == 0) goto L143
            Sb.a3 r0 = new Sb.a3
            r3 = r29
            r9 = r35
            r11 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L143:
            return
    }
}
