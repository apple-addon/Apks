package Sb;

/* JADX INFO: renamed from: Sb.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2153a0 {
    public static final void a(O0.i r19, java.lang.String r20, boolean r21, boolean r22, boolean r23, java.lang.String r24, H0.h r25, H0.h r26, p308oi.l r27, p506z0.InterfaceC6988n r28, int r29) {
            r8 = r20
            r5 = r23
            r10 = r29
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = 546391400(0x20914568, float:2.4609885E-19)
            r1 = r28
            z0.q r11 = r1.i(r0)
            r0 = r10 & 6
            r1 = r19
            if (r0 != 0) goto L25
            boolean r0 = r11.O(r1)
            if (r0 == 0) goto L22
            r0 = 4
            goto L23
        L22:
            r0 = 2
        L23:
            r0 = r0 | r10
            goto L26
        L25:
            r0 = r10
        L26:
            r2 = r10 & 48
            if (r2 != 0) goto L36
            boolean r2 = r11.O(r8)
            if (r2 == 0) goto L33
            r2 = 32
            goto L35
        L33:
            r2 = 16
        L35:
            r0 = r0 | r2
        L36:
            r2 = r10 & 384(0x180, float:5.38E-43)
            r3 = r21
            if (r2 != 0) goto L48
            boolean r2 = r11.c(r3)
            if (r2 == 0) goto L45
            r2 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r2 = 128(0x80, float:1.8E-43)
        L47:
            r0 = r0 | r2
        L48:
            r2 = r10 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L5b
            r2 = r22
            boolean r4 = r11.c(r2)
            if (r4 == 0) goto L57
            r4 = 2048(0x800, float:2.87E-42)
            goto L59
        L57:
            r4 = 1024(0x400, float:1.435E-42)
        L59:
            r0 = r0 | r4
            goto L5d
        L5b:
            r2 = r22
        L5d:
            r4 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L6d
            boolean r4 = r11.c(r5)
            if (r4 == 0) goto L6a
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L6c
        L6a:
            r4 = 8192(0x2000, float:1.148E-41)
        L6c:
            r0 = r0 | r4
        L6d:
            r4 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 & r10
            r6 = r24
            if (r4 != 0) goto L80
            boolean r4 = r11.O(r6)
            if (r4 == 0) goto L7d
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L7f
        L7d:
            r4 = 65536(0x10000, float:9.1835E-41)
        L7f:
            r0 = r0 | r4
        L80:
            r4 = 1572864(0x180000, float:2.204052E-39)
            r4 = r4 & r10
            r7 = r25
            if (r4 != 0) goto L93
            boolean r4 = r11.C(r7)
            if (r4 == 0) goto L90
            r4 = 1048576(0x100000, float:1.469368E-39)
            goto L92
        L90:
            r4 = 524288(0x80000, float:7.34684E-40)
        L92:
            r0 = r0 | r4
        L93:
            r4 = 12582912(0xc00000, float:1.7632415E-38)
            r4 = r4 & r10
            if (r4 != 0) goto La7
            r4 = r26
            boolean r9 = r11.C(r4)
            if (r9 == 0) goto La3
            r9 = 8388608(0x800000, float:1.1754944E-38)
            goto La5
        La3:
            r9 = 4194304(0x400000, float:5.877472E-39)
        La5:
            r0 = r0 | r9
            goto La9
        La7:
            r4 = r26
        La9:
            r9 = 100663296(0x6000000, float:2.4074124E-35)
            r9 = r9 & r10
            if (r9 != 0) goto Lbd
            r9 = r27
            boolean r12 = r11.C(r9)
            if (r12 == 0) goto Lb9
            r12 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lbb
        Lb9:
            r12 = 33554432(0x2000000, float:9.403955E-38)
        Lbb:
            r0 = r0 | r12
            goto Lbf
        Lbd:
            r9 = r27
        Lbf:
            r12 = 38347923(0x2492493, float:1.4777644E-37)
            r0 = r0 & r12
            r12 = 38347922(0x2492492, float:1.4777643E-37)
            if (r0 != r12) goto Ld4
            boolean r0 = r11.j()
            if (r0 != 0) goto Lcf
            goto Ld4
        Lcf:
            r11.I()
            goto L165
        Ld4:
            z0.T r0 = p331q0.C5790w.f69320a
            r12 = 0
            if (r5 == 0) goto L116
            r13 = -1434630012(0xffffffffaa7d4884, float:-2.2496073E-13)
            r11.P(r13)
            z0.T r13 = p331q0.C5792x.f69329a
            java.lang.Object r13 = r11.y(r13)
            V0.y r13 = (V0.C2558y) r13
            long r13 = r13.f23313a
            z0.E1 r15 = p331q0.C5777p.f69253a
            java.lang.Object r15 = r11.y(r15)
            q0.o r15 = (p331q0.C5775o) r15
            boolean r15 = r15.d()
            r16 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            if (r15 == 0) goto L103
            float r13 = F3.m.D(r13)
            double r13 = (double) r13
            int r13 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r13 <= 0) goto L10f
            goto L10c
        L103:
            float r13 = F3.m.D(r13)
            double r13 = (double) r13
            int r13 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r13 >= 0) goto L10f
        L10c:
            r13 = 1065353216(0x3f800000, float:1.0)
            goto L112
        L10f:
            r13 = 1063172178(0x3f5eb852, float:0.87)
        L112:
            r11.Y(r12)
            goto L141
        L116:
            r13 = -1434629272(0xffffffffaa7d4b68, float:-2.2497076E-13)
            r11.P(r13)
            z0.T r13 = p331q0.C5792x.f69329a
            java.lang.Object r13 = r11.y(r13)
            V0.y r13 = (V0.C2558y) r13
            long r13 = r13.f23313a
            z0.E1 r15 = p331q0.C5777p.f69253a
            java.lang.Object r15 = r11.y(r15)
            q0.o r15 = (p331q0.C5775o) r15
            boolean r15 = r15.d()
            if (r15 == 0) goto L138
            F3.m.D(r13)
            goto L13b
        L138:
            F3.m.D(r13)
        L13b:
            r11.Y(r12)
            r13 = 1052938076(0x3ec28f5c, float:0.38)
        L141:
            java.lang.Float r12 = java.lang.Float.valueOf(r13)
            z0.P0 r12 = r0.b(r12)
            Sb.Z r0 = new Sb.Z
            r18 = r4
            r4 = r1
            r1 = r3
            r3 = r5
            r5 = r9
            r9 = r6
            r6 = r7
            r7 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r1 = -1483315032(0xffffffffa79668a8, float:-4.174683E-15)
            r2 = 1
            H0.h r0 = H0.i.c(r1, r2, r0, r11)
            r1 = 56
            p506z0.F.a(r12, r0, r11, r1)
        L165:
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto L184
            Sb.W r0 = new Sb.W
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L184:
            return
    }
}
