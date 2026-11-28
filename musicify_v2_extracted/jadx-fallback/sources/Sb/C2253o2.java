package Sb;

/* JADX INFO: renamed from: Sb.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2253o2 {
    public static final void a(java.util.List r24, p202ja.E0 r25, O0.i r26, O2.e r27, java.lang.String r28, float r29, java.util.List r30, H0.h r31, H0.h r32, p506z0.InterfaceC6988n r33, int r34, int r35) {
            r1 = r24
            r7 = r25
            r5 = r28
            r11 = r35
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "preferencesManager"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = -237233999(0xfffffffff1dc18b1, float:-2.1797297E30)
            r2 = r33
            z0.q r9 = r2.i(r0)
            boolean r0 = r9.C(r1)
            if (r0 == 0) goto L23
            r0 = 4
            goto L24
        L23:
            r0 = 2
        L24:
            r0 = r34 | r0
            boolean r3 = r9.C(r7)
            if (r3 == 0) goto L2f
            r3 = 32
            goto L31
        L2f:
            r3 = 16
        L31:
            r0 = r0 | r3
            r3 = r0 | 384(0x180, float:5.38E-43)
            r4 = r11 & 8
            if (r4 == 0) goto L3e
            r0 = r0 | 3456(0xd80, float:4.843E-42)
            r3 = r0
            r0 = r27
            goto L4c
        L3e:
            r0 = r27
            boolean r6 = r9.C(r0)
            if (r6 == 0) goto L49
            r6 = 2048(0x800, float:2.87E-42)
            goto L4b
        L49:
            r6 = 1024(0x400, float:1.435E-42)
        L4b:
            r3 = r3 | r6
        L4c:
            boolean r6 = r9.O(r5)
            if (r6 == 0) goto L55
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L57
        L55:
            r6 = 8192(0x2000, float:1.148E-41)
        L57:
            r3 = r3 | r6
            r6 = 65536(0x10000, float:9.1835E-41)
            r6 = r6 | r3
            r10 = r11 & 64
            if (r10 == 0) goto L66
            r6 = 1638400(0x190000, float:2.295887E-39)
            r3 = r3 | r6
            r6 = r3
            r3 = r30
            goto L74
        L66:
            r3 = r30
            boolean r12 = r9.C(r3)
            if (r12 == 0) goto L71
            r12 = 1048576(0x100000, float:1.469368E-39)
            goto L73
        L71:
            r12 = 524288(0x80000, float:7.34684E-40)
        L73:
            r6 = r6 | r12
        L74:
            r12 = r11 & 128(0x80, float:1.8E-43)
            r14 = 12582912(0xc00000, float:1.7632415E-38)
            if (r12 == 0) goto L7e
            r6 = r6 | r14
        L7b:
            r14 = r31
            goto L90
        L7e:
            r14 = r34 & r14
            if (r14 != 0) goto L7b
            r14 = r31
            boolean r15 = r9.C(r14)
            if (r15 == 0) goto L8d
            r15 = 8388608(0x800000, float:1.1754944E-38)
            goto L8f
        L8d:
            r15 = 4194304(0x400000, float:5.877472E-39)
        L8f:
            r6 = r6 | r15
        L90:
            r15 = r11 & 256(0x100, float:3.59E-43)
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            if (r15 == 0) goto L9b
            r6 = r6 | r16
            r13 = r32
            goto Lae
        L9b:
            r16 = r34 & r16
            r13 = r32
            if (r16 != 0) goto Lae
            boolean r17 = r9.C(r13)
            if (r17 == 0) goto Laa
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lac
        Laa:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        Lac:
            r6 = r6 | r17
        Lae:
            r17 = 38347923(0x2492493, float:1.4777644E-37)
            r8 = r6 & r17
            r2 = 38347922(0x2492492, float:1.4777643E-37)
            if (r8 != r2) goto Lcd
            boolean r2 = r9.j()
            if (r2 != 0) goto Lbf
            goto Lcd
        Lbf:
            r9.I()
            r10 = r26
            r6 = r29
            r4 = r0
            r7 = r3
            r3 = r9
            r9 = r13
            r8 = r14
            goto L1de
        Lcd:
            r9.z0()
            r2 = r34 & 1
            r8 = -458753(0xfffffffffff8ffff, float:NaN)
            if (r2 == 0) goto Led
            boolean r2 = r9.g0()
            if (r2 == 0) goto Lde
            goto Led
        Lde:
            r9.I()
            r2 = r6 & r8
            r10 = r26
            r8 = r29
            r6 = r0
            r0 = r2
            r5 = r3
        Lea:
            r4 = r13
            r2 = r14
            goto L110
        Led:
            O0.i$a r2 = O0.i.a.f14365a
            r19 = 0
            if (r4 == 0) goto Lf5
            r0 = r19
        Lf5:
            r4 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r4 = E1.M.f(r9, r4)
            r6 = r6 & r8
            if (r10 == 0) goto L101
            r3 = r19
        L101:
            if (r12 == 0) goto L105
            r14 = r19
        L105:
            r5 = r6
            r6 = r0
            r0 = r5
            r10 = r2
            r5 = r3
            r8 = r4
            if (r15 == 0) goto Lea
            r2 = r14
            r4 = r19
        L110:
            r9.Z()
            r3 = 3
            r12 = 0
            U.L r13 = U.O.a(r12, r9, r3)
            mh.w r14 = Gj.f.m(r9)
            r3 = 6
            r15 = 0
            O0.i r19 = Gj.f.k(r10, r14, r15, r3)
            Sb.v r3 = Sb.C2298v.f20504a
            if (r28 != 0) goto L129
            r12 = 1
            goto L12a
        L129:
            r12 = 0
        L12a:
            r3.getClass()
            r3 = 384(0x180, float:5.38E-43)
            r29 = r0
            r0 = 2
            S.T0 r3 = Sb.C2298v.e(r12, r15, r9, r3, r0)
            z0.E1 r12 = Rb.n.f17008c
            java.lang.Object r12 = r9.y(r12)
            bc.l r12 = (p036bc.l) r12
            float r12 = r12.f35817b
            S.T0 r0 = S.O0.a(r12, r0)
            S.T0 r12 = O2.j.j(r3, r0, r9)
            r0 = 1835976159(0x6d6ec5df, float:4.6185402E27)
            r9.P(r0)
            r0 = 57344(0xe000, float:8.0356E-41)
            r0 = r29 & r0
            r3 = 16384(0x4000, float:2.2959E-41)
            if (r0 != r3) goto L159
            r0 = 1
            goto L15a
        L159:
            r0 = 0
        L15a:
            boolean r3 = r9.C(r5)
            r0 = r0 | r3
            r3 = 29360128(0x1c00000, float:7.052966E-38)
            r3 = r29 & r3
            r15 = 8388608(0x800000, float:1.1754944E-38)
            if (r3 != r15) goto L169
            r3 = 1
            goto L16a
        L169:
            r3 = 0
        L16a:
            r0 = r0 | r3
            boolean r3 = r9.C(r1)
            r0 = r0 | r3
            boolean r3 = r9.C(r6)
            r0 = r0 | r3
            boolean r3 = r9.C(r7)
            r0 = r0 | r3
            boolean r3 = r9.d(r8)
            r0 = r0 | r3
            r3 = 234881024(0xe000000, float:1.5777218E-30)
            r3 = r29 & r3
            r15 = 67108864(0x4000000, float:1.5046328E-36)
            if (r3 != r15) goto L189
            r3 = 1
            goto L18a
        L189:
            r3 = 0
        L18a:
            r0 = r0 | r3
            java.lang.Object r3 = r9.A()
            if (r0 != 0) goto L195
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r0) goto L1a1
        L195:
            Sb.c2 r0 = new Sb.c2
            r3 = r1
            r1 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.t(r0)
            r3 = r0
        L1a1:
            r20 = r3
            oi.l r20 = (p308oi.l) r20
            r0 = 0
            r9.Y(r0)
            r18 = 0
            r0 = r14
            r14 = r12
            r12 = r19
            r19 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r22 = 0
            r23 = 504(0x1f8, float:7.06E-43)
            r21 = r9
            r1 = 1
            U.C2403c.a(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r3 = r21
            z0.E1 r7 = Rb.n.f17007b
            z0.P0 r0 = r7.b(r0)
            Sb.n2 r7 = new Sb.n2
            r7.<init>(r5)
            r9 = -223576719(0xfffffffff2ac7d71, float:-6.833033E30)
            H0.h r1 = H0.i.c(r9, r1, r7, r3)
            r7 = 56
            p506z0.F.a(r0, r1, r3, r7)
            r9 = r4
            r7 = r5
            r4 = r6
            r6 = r8
            r8 = r2
        L1de:
            z0.S0 r12 = r3.a0()
            if (r12 == 0) goto L1f4
            Sb.d2 r0 = new Sb.d2
            r1 = r24
            r2 = r25
            r5 = r28
            r3 = r10
            r10 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L1f4:
            return
    }
}
