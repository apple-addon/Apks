package Xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m {
    public static final void a(O0.i r31, java.lang.String r32, p308oi.l r33, p507z1.X r34, int r35, java.lang.String r36, H0.h r37, boolean r38, boolean r39, boolean r40, int r41, int r42, p308oi.a r43, p308oi.p r44, p446w0.C6510u5 r45, p506z0.InterfaceC6988n r46, int r47, int r48, int r49) {
            r2 = r32
            r3 = r33
            r0 = r47
            r1 = r48
            r4 = r49
            java.lang.String r5 = "value"
            kotlin.jvm.internal.l.g(r2, r5)
            java.lang.String r5 = "onValueChange"
            kotlin.jvm.internal.l.g(r3, r5)
            r5 = -1914094141(0xffffffff8de93dc3, float:-1.4374602E-30)
            r6 = r46
            z0.q r5 = r6.i(r5)
            r6 = r0 & 6
            r10 = r31
            if (r6 != 0) goto L2e
            boolean r6 = r5.O(r10)
            if (r6 == 0) goto L2b
            r6 = 4
            goto L2c
        L2b:
            r6 = 2
        L2c:
            r6 = r6 | r0
            goto L2f
        L2e:
            r6 = r0
        L2f:
            r9 = r0 & 48
            if (r9 != 0) goto L3f
            boolean r9 = r5.O(r2)
            if (r9 == 0) goto L3c
            r9 = 32
            goto L3e
        L3c:
            r9 = 16
        L3e:
            r6 = r6 | r9
        L3f:
            r9 = r0 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L4f
            boolean r9 = r5.C(r3)
            if (r9 == 0) goto L4c
            r9 = 256(0x100, float:3.59E-43)
            goto L4e
        L4c:
            r9 = 128(0x80, float:1.8E-43)
        L4e:
            r6 = r6 | r9
        L4f:
            r9 = r0 & 3072(0xc00, float:4.305E-42)
            r16 = 1024(0x400, float:1.435E-42)
            if (r9 != 0) goto L65
            r9 = r34
            boolean r17 = r5.O(r9)
            if (r17 == 0) goto L60
            r17 = 2048(0x800, float:2.87E-42)
            goto L62
        L60:
            r17 = r16
        L62:
            r6 = r6 | r17
            goto L67
        L65:
            r9 = r34
        L67:
            r7 = r6 | 24576(0x6000, float:3.4438E-41)
            r17 = r4 & 32
            if (r17 == 0) goto L74
            r7 = 221184(0x36000, float:3.09945E-40)
            r7 = r7 | r6
        L71:
            r6 = r36
            goto L88
        L74:
            r6 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 & r0
            if (r6 != 0) goto L71
            r6 = r36
            boolean r18 = r5.O(r6)
            if (r18 == 0) goto L84
            r18 = 131072(0x20000, float:1.83671E-40)
            goto L86
        L84:
            r18 = 65536(0x10000, float:9.1835E-41)
        L86:
            r7 = r7 | r18
        L88:
            r18 = r4 & 64
            r19 = 1572864(0x180000, float:2.204052E-39)
            if (r18 == 0) goto L93
            r7 = r7 | r19
            r8 = r37
            goto La6
        L93:
            r19 = r0 & r19
            r8 = r37
            if (r19 != 0) goto La6
            boolean r20 = r5.C(r8)
            if (r20 == 0) goto La2
            r20 = 1048576(0x100000, float:1.469368E-39)
            goto La4
        La2:
            r20 = 524288(0x80000, float:7.34684E-40)
        La4:
            r7 = r7 | r20
        La6:
            r11 = r4 & 128(0x80, float:1.8E-43)
            r21 = 12582912(0xc00000, float:1.7632415E-38)
            if (r11 == 0) goto Lb1
            r7 = r7 | r21
            r12 = r38
            goto Lc4
        Lb1:
            r21 = r0 & r21
            r12 = r38
            if (r21 != 0) goto Lc4
            boolean r22 = r5.c(r12)
            if (r22 == 0) goto Lc0
            r22 = 8388608(0x800000, float:1.1754944E-38)
            goto Lc2
        Lc0:
            r22 = 4194304(0x400000, float:5.877472E-39)
        Lc2:
            r7 = r7 | r22
        Lc4:
            r13 = r4 & 256(0x100, float:3.59E-43)
            r23 = 100663296(0x6000000, float:2.4074124E-35)
            if (r13 == 0) goto Lcf
            r7 = r7 | r23
            r14 = r39
            goto Le2
        Lcf:
            r23 = r0 & r23
            r14 = r39
            if (r23 != 0) goto Le2
            boolean r24 = r5.c(r14)
            if (r24 == 0) goto Lde
            r24 = 67108864(0x4000000, float:1.5046328E-36)
            goto Le0
        Lde:
            r24 = 33554432(0x2000000, float:9.403955E-38)
        Le0:
            r7 = r7 | r24
        Le2:
            r15 = r4 & 512(0x200, float:7.17E-43)
            r25 = 805306368(0x30000000, float:4.656613E-10)
            if (r15 == 0) goto Led
            r7 = r7 | r25
            r0 = r40
            goto L100
        Led:
            r25 = r0 & r25
            r0 = r40
            if (r25 != 0) goto L100
            boolean r25 = r5.c(r0)
            if (r25 == 0) goto Lfc
            r25 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lfe
        Lfc:
            r25 = 268435456(0x10000000, float:2.524355E-29)
        Lfe:
            r7 = r7 | r25
        L100:
            r0 = r4 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L10b
            r19 = r1 | 6
            r25 = r0
            r0 = r41
            goto L127
        L10b:
            r25 = r1 & 6
            if (r25 != 0) goto L121
            r25 = r0
            r0 = r41
            boolean r26 = r5.e(r0)
            if (r26 == 0) goto L11c
            r19 = 4
            goto L11e
        L11c:
            r19 = 2
        L11e:
            r19 = r1 | r19
            goto L127
        L121:
            r25 = r0
            r0 = r41
            r19 = r1
        L127:
            r0 = r4 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L132
            r19 = r19 | 48
            r26 = r0
        L12f:
            r0 = r19
            goto L14d
        L132:
            r26 = r1 & 48
            if (r26 != 0) goto L148
            r26 = r0
            r0 = r42
            boolean r27 = r5.e(r0)
            if (r27 == 0) goto L143
            r20 = 32
            goto L145
        L143:
            r20 = 16
        L145:
            r19 = r19 | r20
            goto L12f
        L148:
            r26 = r0
            r0 = r42
            goto L12f
        L14d:
            r2 = r4 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L154
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L16f
        L154:
            r19 = r0
            r0 = r1 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L16c
            r0 = r43
            boolean r20 = r5.C(r0)
            if (r20 == 0) goto L165
            r22 = 256(0x100, float:3.59E-43)
            goto L167
        L165:
            r22 = 128(0x80, float:1.8E-43)
        L167:
            r19 = r19 | r22
        L169:
            r0 = r19
            goto L16f
        L16c:
            r0 = r43
            goto L169
        L16f:
            r19 = r2
            r2 = r4 & 8192(0x2000, float:1.148E-41)
            if (r2 == 0) goto L17c
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r16 = r0
            r0 = r44
            goto L193
        L17c:
            r20 = r0
            r0 = r1 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L18f
            r0 = r44
            boolean r21 = r5.C(r0)
            if (r21 == 0) goto L18c
            r16 = 2048(0x800, float:2.87E-42)
        L18c:
            r16 = r20 | r16
            goto L193
        L18f:
            r0 = r44
            r16 = r20
        L193:
            r0 = r1 & 24576(0x6000, float:3.4438E-41)
            if (r0 != 0) goto L1af
            r0 = r4 & 16384(0x4000, float:2.2959E-41)
            if (r0 != 0) goto L1a6
            r0 = r45
            boolean r20 = r5.O(r0)
            if (r20 == 0) goto L1a8
            r20 = 16384(0x4000, float:2.2959E-41)
            goto L1aa
        L1a6:
            r0 = r45
        L1a8:
            r20 = 8192(0x2000, float:1.148E-41)
        L1aa:
            r16 = r16 | r20
        L1ac:
            r0 = r16
            goto L1b2
        L1af:
            r0 = r45
            goto L1ac
        L1b2:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r7 = r7 & r16
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            if (r7 != r1) goto L1e1
            r0 = r0 & 9363(0x2493, float:1.312E-41)
            r1 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r1) goto L1e1
            boolean r0 = r5.j()
            if (r0 != 0) goto L1c9
            goto L1e1
        L1c9:
            r5.I()
            r10 = r40
            r11 = r41
            r13 = r43
            r15 = r45
            r28 = r5
            r7 = r8
            r8 = r12
            r9 = r14
            r5 = r35
            r12 = r42
            r14 = r44
            goto L300
        L1e1:
            r5.z0()
            r0 = r47 & 1
            r1 = 1
            r7 = 0
            if (r0 == 0) goto L209
            boolean r0 = r5.g0()
            if (r0 == 0) goto L1f1
            goto L209
        L1f1:
            r5.I()
            r17 = r35
            r18 = r40
            r2 = r42
            r19 = r43
            r16 = r44
            r0 = r45
            r13 = r6
            r11 = r12
            r6 = r14
            r14 = r8
            r8 = r1
            r1 = r41
            goto L261
        L209:
            r0 = 0
            if (r17 == 0) goto L20d
            r6 = r0
        L20d:
            if (r18 == 0) goto L211
            H0.h r8 = Xb.a.f26200a
        L211:
            if (r11 == 0) goto L214
            r12 = r1
        L214:
            if (r13 == 0) goto L217
            r14 = r7
        L217:
            if (r15 == 0) goto L21b
            r11 = r7
            goto L21d
        L21b:
            r11 = r40
        L21d:
            if (r25 == 0) goto L221
            r13 = r1
            goto L223
        L221:
            r13 = r41
        L223:
            if (r26 == 0) goto L227
            r15 = 7
            goto L229
        L227:
            r15 = r42
        L229:
            if (r19 == 0) goto L22e
            r16 = r0
            goto L230
        L22e:
            r16 = r43
        L230:
            if (r2 == 0) goto L233
            goto L235
        L233:
            r0 = r44
        L235:
            r2 = r4 & 16384(0x4000, float:2.2959E-41)
            r17 = 6
            if (r2 == 0) goto L251
            w0.u5 r2 = b(r5)
            r18 = r8
            r8 = r1
            r1 = r13
            r13 = r6
            r6 = r14
            r14 = r18
            r18 = r11
            r11 = r12
            r19 = r16
            r16 = r0
            r0 = r2
            r2 = r15
            goto L261
        L251:
            r2 = r8
            r8 = r1
            r1 = r13
            r13 = r6
            r6 = r14
            r14 = r2
            r18 = r11
            r11 = r12
            r2 = r15
            r19 = r16
            r16 = r0
            r0 = r45
        L261:
            r5.Z()
            z0.E1 r12 = p312p1.C5675o0.f67967i
            java.lang.Object r12 = r5.y(r12)
            T0.o r12 = (T0.InterfaceC2347o) r12
            r15 = 2140727115(0x7f98e74b, float:NaN)
            r5.P(r15)
            java.lang.Object r15 = r5.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r15 != r8) goto L27e
            Q.l r15 = J3.C1344j.c(r5)
        L27e:
            Q.k r15 = (Q.k) r15
            r5.Y(r7)
            r7 = 2140732212(0x7f98fb34, float:NaN)
            r5.P(r7)
            if (r19 != 0) goto L2af
            r7 = 2140732677(0x7f98fd05, float:NaN)
            r5.P(r7)
            boolean r7 = r5.C(r12)
            r36 = r1
            java.lang.Object r1 = r5.A()
            if (r7 != 0) goto L29f
            if (r1 != r8) goto L2a8
        L29f:
            O.l r1 = new O.l
            r7 = 2
            r1.<init>(r12, r7)
            r5.t(r1)
        L2a8:
            oi.a r1 = (p308oi.a) r1
            r7 = 0
            r5.Y(r7)
            goto L2b4
        L2af:
            r36 = r1
            r7 = 0
            r1 = r19
        L2b4:
            r5.Y(r7)
            if (r18 == 0) goto L2c0
            E1.D r8 = new E1.D
            r8.<init>(r7)
        L2be:
            r12 = r8
            goto L2c3
        L2c0:
            A.c r8 = E1.Z.a.f3106a
            goto L2be
        L2c3:
            z0.T r7 = p311p0.B0.f67495a
            p0.A0 r8 = r0.f79846k
            z0.P0 r7 = r7.b(r8)
            r8 = r5
            r5 = r0
            Xb.l r0 = new Xb.l
            r29 = r7
            r28 = r8
            r4 = r9
            r7 = r17
            r8 = r32
            r9 = r3
            r3 = r1
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r3 = -916266749(0xffffffffc962e103, float:-929296.2)
            r8 = r28
            r4 = 1
            H0.h r0 = H0.i.c(r3, r4, r0, r8)
            r3 = 56
            r4 = r29
            p506z0.F.a(r4, r0, r8, r3)
            r12 = r2
            r15 = r5
            r9 = r6
            r5 = r7
            r28 = r8
            r8 = r11
            r6 = r13
            r7 = r14
            r14 = r16
            r10 = r18
            r13 = r19
            r11 = r1
        L300:
            z0.S0 r0 = r28.a0()
            if (r0 == 0) goto L320
            r1 = r0
            Xb.h r0 = new Xb.h
            r2 = r32
            r3 = r33
            r4 = r34
            r16 = r47
            r17 = r48
            r18 = r49
            r30 = r1
            r1 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r1 = r30
            r1.f85921d = r0
        L320:
            return
    }

    public static final p446w0.C6510u5 b(p506z0.InterfaceC6988n r38) {
            r0 = r38
            r1 = -1875594923(0xffffffff9034b155, float:-3.5635352E-29)
            r0.P(r1)
            w0.B5 r1 = p446w0.B5.f78004a
            long r5 = V0.C2558y.f23310h
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r2 = r0.y(r1)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35667z
            java.lang.Object r4 = r0.y(r1)
            bc.a r4 = (p036bc.a) r4
            long r7 = r4.f35667z
            java.lang.Object r4 = r0.y(r1)
            bc.a r4 = (p036bc.a) r4
            long r9 = r4.f35616C
            java.lang.Object r4 = r0.y(r1)
            bc.a r4 = (p036bc.a) r4
            long r11 = r4.f35616C
            java.lang.Object r1 = r0.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r13 = r1.f35623J
            r31 = 0
            r33 = 0
            r27 = r9
            r9 = 0
            r29 = r11
            r11 = 0
            r21 = 0
            r23 = 0
            r25 = 0
            r36 = 1744815820(0x67ffc6cc, float:2.4157412E24)
            r37 = 4095(0xfff, float:5.738E-42)
            r1 = r2
            r3 = r7
            r7 = r5
            r15 = r5
            r17 = r5
            r19 = r5
            r35 = r0
            w0.u5 r0 = p446w0.B5.d(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r36, r37)
            r38.J()
            return r0
    }
}
