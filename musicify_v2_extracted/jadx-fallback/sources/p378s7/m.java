package p378s7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m {
    public static final void a(O0.i r55, java.lang.String r56, p308oi.l r57, p507z1.X r58, H0.h r59, int r60, p446w0.C6510u5 r61, long r62, int r64, p308oi.l r65, p506z0.InterfaceC6988n r66, int r67, int r68) {
            r2 = r56
            r3 = r57
            r4 = r65
            r15 = r67
            r0 = r68
            r5 = 128(0x80, float:1.8E-43)
            r6 = 256(0x100, float:3.59E-43)
            r7 = 6
            java.lang.String r8 = "value"
            kotlin.jvm.internal.l.g(r2, r8)
            java.lang.String r8 = "onValueChange"
            kotlin.jvm.internal.l.g(r3, r8)
            java.lang.String r8 = "onDone"
            kotlin.jvm.internal.l.g(r4, r8)
            r8 = -1020919968(0xffffffffc325ff60, float:-165.99756)
            r9 = r66
            z0.q r8 = r9.i(r8)
            r9 = r15 & 6
            if (r9 != 0) goto L38
            r9 = r55
            boolean r10 = r8.O(r9)
            if (r10 == 0) goto L35
            r10 = 4
            goto L36
        L35:
            r10 = 2
        L36:
            r10 = r10 | r15
            goto L3b
        L38:
            r9 = r55
            r10 = r15
        L3b:
            r11 = r15 & 48
            if (r11 != 0) goto L4b
            boolean r11 = r8.O(r2)
            if (r11 == 0) goto L48
            r11 = 32
            goto L4a
        L48:
            r11 = 16
        L4a:
            r10 = r10 | r11
        L4b:
            r11 = r15 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L59
            boolean r11 = r8.C(r3)
            if (r11 == 0) goto L57
            r11 = r6
            goto L58
        L57:
            r11 = r5
        L58:
            r10 = r10 | r11
        L59:
            r11 = r15 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L72
            r11 = r0 & 8
            if (r11 != 0) goto L6c
            r11 = r58
            boolean r12 = r8.O(r11)
            if (r12 == 0) goto L6e
            r12 = 2048(0x800, float:2.87E-42)
            goto L70
        L6c:
            r11 = r58
        L6e:
            r12 = 1024(0x400, float:1.435E-42)
        L70:
            r10 = r10 | r12
            goto L74
        L72:
            r11 = r58
        L74:
            r12 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L87
            r12 = r59
            boolean r13 = r8.C(r12)
            if (r13 == 0) goto L83
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L85
        L83:
            r13 = 8192(0x2000, float:1.148E-41)
        L85:
            r10 = r10 | r13
            goto L89
        L87:
            r12 = r59
        L89:
            r13 = 196608(0x30000, float:2.75506E-40)
            r13 = r13 & r15
            if (r13 != 0) goto L9d
            r13 = r60
            boolean r14 = r8.e(r13)
            if (r14 == 0) goto L99
            r14 = 131072(0x20000, float:1.83671E-40)
            goto L9b
        L99:
            r14 = 65536(0x10000, float:9.1835E-41)
        L9b:
            r10 = r10 | r14
            goto L9f
        L9d:
            r13 = r60
        L9f:
            r14 = 1572864(0x180000, float:2.204052E-39)
            r14 = r14 & r15
            if (r14 != 0) goto Lba
            r14 = r0 & 64
            if (r14 != 0) goto Lb3
            r14 = r61
            boolean r16 = r8.O(r14)
            if (r16 == 0) goto Lb5
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lb7
        Lb3:
            r14 = r61
        Lb5:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lb7:
            r10 = r10 | r16
            goto Lbc
        Lba:
            r14 = r61
        Lbc:
            r5 = r5 & r0
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            if (r5 == 0) goto Lc8
            r10 = r10 | r16
            r1 = r62
            r53 = 1
            goto Ldd
        Lc8:
            r16 = r15 & r16
            r1 = r62
            r53 = 1
            if (r16 != 0) goto Ldd
            boolean r16 = r8.f(r1)
            if (r16 == 0) goto Ld9
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Ldb
        Ld9:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Ldb:
            r10 = r10 | r16
        Ldd:
            r6 = r6 & r0
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            if (r6 == 0) goto Le7
            r10 = r10 | r16
            r7 = r64
            goto Lfa
        Le7:
            r16 = r15 & r16
            r7 = r64
            if (r16 != 0) goto Lfa
            boolean r16 = r8.e(r7)
            if (r16 == 0) goto Lf6
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lf8
        Lf6:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lf8:
            r10 = r10 | r16
        Lfa:
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r16 = r15 & r16
            if (r16 != 0) goto L10d
            boolean r16 = r8.C(r4)
            if (r16 == 0) goto L109
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto L10b
        L109:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        L10b:
            r10 = r10 | r16
        L10d:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r10 = r10 & r16
            r0 = 306783378(0x12492492, float:6.3469493E-28)
            if (r10 != r0) goto L128
            boolean r0 = r8.j()
            if (r0 != 0) goto L11e
            goto L128
        L11e:
            r8.I()
            r10 = r7
            r15 = r8
            r4 = r11
            r7 = r14
            r8 = r1
            goto L258
        L128:
            r8.z0()
            r0 = r15 & 1
            if (r0 == 0) goto L140
            boolean r0 = r8.g0()
            if (r0 == 0) goto L136
            goto L140
        L136:
            r8.I()
            r5 = r11
            r6 = r14
            r13 = r1
            r1 = r8
            r8 = r7
            goto L1be
        L140:
            r0 = r68 & 8
            if (r0 == 0) goto L14d
            z0.T r0 = p446w0.S5.f78580a
            java.lang.Object r0 = r8.y(r0)
            z1.X r0 = (p507z1.X) r0
            r11 = r0
        L14d:
            r0 = r68 & 64
            if (r0 == 0) goto L1a8
            r0 = 137846211(0x8375dc3, float:5.5179776E-34)
            r8.P(r0)
            w0.B5 r0 = p446w0.B5.f78004a
            r58 = r11
            long r10 = V0.C2558y.f23307e
            r0 = 1045220557(0x3e4ccccd, float:0.2)
            long r22 = V0.C2558y.b(r10, r0)
            long r0 = V0.C2558y.f23310h
            r2 = 1053609165(0x3ecccccd, float:0.4)
            long r20 = V0.C2558y.b(r0, r2)
            r2 = 1061997773(0x3f4ccccd, float:0.8)
            long r16 = V0.C2558y.b(r10, r2)
            r2 = 1058642330(0x3f19999a, float:0.6)
            long r18 = V0.C2558y.b(r10, r2)
            r51 = 2147469260(0x7fffc7cc, float:NaN)
            r52 = 4095(0xfff, float:5.738E-42)
            r24 = 0
            r26 = 0
            r28 = 0
            r36 = 0
            r38 = 0
            r40 = 0
            r42 = 0
            r44 = 0
            r46 = 0
            r48 = 0
            r32 = r0
            r34 = r0
            r30 = r0
            r50 = r8
            w0.u5 r0 = p446w0.B5.d(r16, r18, r20, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r44, r46, r48, r50, r51, r52)
            r1 = r50
            r2 = 0
            r1.Y(r2)
            r14 = r0
            goto L1ab
        L1a8:
            r1 = r8
            r58 = r11
        L1ab:
            if (r5 == 0) goto L1b0
            long r10 = V0.C2558y.f23307e
            goto L1b2
        L1b0:
            r10 = r62
        L1b2:
            r5 = r58
            if (r6 == 0) goto L1bb
            r6 = r14
            r8 = r53
        L1b9:
            r13 = r10
            goto L1be
        L1bb:
            r8 = r7
            r6 = r14
            goto L1b9
        L1be:
            r1.Z()
            r0 = 1239738867(0x49e4e9f3, float:1875262.4)
            r1.P(r0)
            java.lang.Object r0 = r1.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r2) goto L20d
            r0 = 0
            java.lang.Float r7 = java.lang.Float.valueOf(r0)
            long r10 = V0.C2558y.f23307e
            r0 = 1028443341(0x3d4ccccd, float:0.05)
            long r10 = V0.C2558y.b(r10, r0)
            V0.y r0 = new V0.y
            r0.<init>(r10)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r7, r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            long r3 = V0.C2558y.f23304b
            r7 = 1028443341(0x3d4ccccd, float:0.05)
            long r3 = V0.C2558y.b(r3, r7)
            V0.y r7 = new V0.y
            r7.<init>(r3)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r0, r7)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r10, r3}
            r3 = 0
            r4 = 6
            V0.S r0 = V0.AbstractC2555v.a.h(r0, r3, r3, r4)
            r1.t(r0)
        L20d:
            V0.v r0 = (V0.AbstractC2555v) r0
            r3 = 1239746035(0x49e505f3, float:1876158.4)
            r4 = 0
            java.lang.Object r3 = J3.C.d(r3, r1, r4)
            if (r3 != r2) goto L21d
            Q.l r3 = J3.C1344j.c(r1)
        L21d:
            r10 = r3
            Q.k r10 = (Q.k) r10
            r1.Y(r4)
            r2 = r53
            if (r8 != r2) goto L228
            r4 = r2
        L228:
            z0.T r3 = p311p0.B0.f67495a
            p0.A0 r7 = r6.f79846k
            z0.P0 r3 = r3.b(r7)
            r9 = r0
            s7.l r0 = new s7.l
            r7 = r57
            r15 = r1
            r54 = r3
            r2 = r4
            r11 = r12
            r1 = r55
            r3 = r56
            r12 = r60
            r4 = r65
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r1 = 1908761248(0x71c562a0, float:1.9548089E30)
            r2 = 1
            H0.h r0 = H0.i.c(r1, r2, r0, r15)
            r1 = 56
            r2 = r54
            p506z0.F.a(r2, r0, r15, r1)
            r4 = r5
            r7 = r6
            r10 = r8
            r8 = r13
        L258:
            z0.S0 r14 = r15.a0()
            if (r14 == 0) goto L275
            s7.g r0 = new s7.g
            r1 = r55
            r2 = r56
            r3 = r57
            r5 = r59
            r6 = r60
            r11 = r65
            r12 = r67
            r13 = r68
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r10, r11, r12, r13)
            r14.f85921d = r0
        L275:
            return
    }
}
