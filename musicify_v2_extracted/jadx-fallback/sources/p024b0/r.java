package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    @p020ai.InterfaceC2824d
    public static final void a(p213k0.e r16, O0.i r17, boolean r18, p507z1.X r19, p024b0.T0 r20, Q.k r21, V0.i0 r22, p446w0.A5 r23, int r24, char r25, p506z0.InterfaceC6988n r26, int r27) {
            r0 = -817513499(0xffffffffcf45bbe5, float:-3.3174254E9)
            r1 = r26
            z0.q r12 = r1.i(r0)
            r1 = r16
            boolean r0 = r12.O(r1)
            r2 = 2
            r3 = 4
            if (r0 == 0) goto L15
            r0 = r3
            goto L16
        L15:
            r0 = r2
        L16:
            r0 = r27 | r0
            r4 = r17
            boolean r5 = r12.O(r4)
            r6 = 16
            r7 = 32
            if (r5 == 0) goto L26
            r5 = r7
            goto L27
        L26:
            r5 = r6
        L27:
            r0 = r0 | r5
            r5 = r18
            boolean r8 = r12.c(r5)
            r9 = 128(0x80, float:1.8E-43)
            r10 = 256(0x100, float:3.59E-43)
            if (r8 == 0) goto L36
            r8 = r10
            goto L37
        L36:
            r8 = r9
        L37:
            r0 = r0 | r8
            r8 = 0
            boolean r11 = r12.O(r8)
            if (r11 == 0) goto L42
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L44
        L42:
            r11 = 8192(0x2000, float:1.148E-41)
        L44:
            r0 = r0 | r11
            r11 = r19
            boolean r13 = r12.O(r11)
            if (r13 == 0) goto L50
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L52
        L50:
            r13 = 65536(0x10000, float:9.1835E-41)
        L52:
            r0 = r0 | r13
            r13 = r20
            boolean r14 = r12.O(r13)
            if (r14 == 0) goto L5e
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto L60
        L5e:
            r14 = 524288(0x80000, float:7.34684E-40)
        L60:
            r0 = r0 | r14
            boolean r14 = r12.O(r8)
            if (r14 == 0) goto L6a
            r14 = 8388608(0x800000, float:1.1754944E-38)
            goto L6c
        L6a:
            r14 = 4194304(0x400000, float:5.877472E-39)
        L6c:
            r0 = r0 | r14
            boolean r8 = r12.C(r8)
            if (r8 == 0) goto L76
            r8 = 67108864(0x4000000, float:1.5046328E-36)
            goto L78
        L76:
            r8 = 33554432(0x2000000, float:9.403955E-38)
        L78:
            r0 = r0 | r8
            r8 = r21
            boolean r14 = r12.O(r8)
            if (r14 == 0) goto L84
            r14 = 536870912(0x20000000, float:1.0842022E-19)
            goto L86
        L84:
            r14 = 268435456(0x10000000, float:2.524355E-29)
        L86:
            r0 = r0 | r14
            r14 = r22
            boolean r15 = r12.O(r14)
            if (r15 == 0) goto L90
            r2 = r3
        L90:
            r8 = r23
            boolean r3 = r12.O(r8)
            if (r3 == 0) goto L99
            r6 = r7
        L99:
            r2 = r2 | r6
            r3 = r24
            boolean r6 = r12.e(r3)
            if (r6 == 0) goto La3
            r9 = r10
        La3:
            r2 = r2 | r9
            r10 = r25
            boolean r6 = r12.R(r10)
            if (r6 == 0) goto Laf
            r6 = 2048(0x800, float:2.87E-42)
            goto Lb1
        Laf:
            r6 = 1024(0x400, float:1.435E-42)
        Lb1:
            r2 = r2 | r6
            r6 = 306782355(0x12492093, float:6.346457E-28)
            r6 = r6 & r0
            r7 = 306782354(0x12492092, float:6.3464563E-28)
            if (r6 != r7) goto Lc4
            r6 = r2 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            if (r6 == r7) goto Lc2
            goto Lc4
        Lc2:
            r6 = 0
            goto Lc5
        Lc4:
            r6 = 1
        Lc5:
            r7 = r0 & 1
            boolean r6 = r12.s(r7, r6)
            if (r6 == 0) goto L105
            K.p1 r11 = K.i1.b(r12)
            r6 = r0 & 14
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            r7 = r0 & 112(0x70, float:1.57E-43)
            r6 = r6 | r7
            r7 = r0 & 896(0x380, float:1.256E-42)
            r6 = r6 | r7
            r7 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r0
            r6 = r6 | r7
            r7 = 458752(0x70000, float:6.42848E-40)
            r7 = r7 & r0
            r6 = r6 | r7
            r7 = 3670016(0x380000, float:5.142788E-39)
            r7 = r7 & r0
            r6 = r6 | r7
            r7 = 29360128(0x1c00000, float:7.052966E-38)
            r7 = r7 & r0
            r6 = r6 | r7
            r7 = 234881024(0xe000000, float:1.5777218E-30)
            r7 = r7 & r0
            r6 = r6 | r7
            r7 = 1879048192(0x70000000, float:1.5845633E29)
            r0 = r0 & r7
            r0 = r0 | r6
            r2 = r2 & 8190(0x1ffe, float:1.1477E-41)
            r6 = r21
            r9 = r3
            r3 = r5
            r5 = r13
            r7 = r14
            r13 = r0
            r14 = r2
            r2 = r4
            r4 = r19
            b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            goto L108
        L105:
            r12.I()
        L108:
            z0.S0 r12 = r12.a0()
            if (r12 == 0) goto L12b
            b0.j r0 = new b0.j
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r25
            r11 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L12b:
            return
    }

    public static final void b(p213k0.e r26, O0.i r27, boolean r28, p507z1.X r29, p024b0.T0 r30, Q.k r31, V0.i0 r32, p446w0.A5 r33, int r34, char r35, K.p1 r36, p506z0.InterfaceC6988n r37, int r38, int r39) {
            r2 = r27
            r8 = r33
            r0 = r34
            r1 = r38
            r3 = r39
            r4 = 1568790509(0x5d81d7ed, float:1.1695259E18)
            r5 = r37
            z0.q r4 = r5.i(r4)
            r5 = r1 & 6
            if (r5 != 0) goto L24
            r5 = r26
            boolean r9 = r4.O(r5)
            if (r9 == 0) goto L21
            r9 = 4
            goto L22
        L21:
            r9 = 2
        L22:
            r9 = r9 | r1
            goto L27
        L24:
            r5 = r26
            r9 = r1
        L27:
            r10 = r1 & 48
            if (r10 != 0) goto L37
            boolean r10 = r4.O(r2)
            if (r10 == 0) goto L34
            r10 = 32
            goto L36
        L34:
            r10 = 16
        L36:
            r9 = r9 | r10
        L37:
            r10 = r1 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L4a
            r10 = r28
            boolean r15 = r4.c(r10)
            if (r15 == 0) goto L46
            r15 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r15 = 128(0x80, float:1.8E-43)
        L48:
            r9 = r9 | r15
            goto L4c
        L4a:
            r10 = r28
        L4c:
            r15 = r1 & 3072(0xc00, float:4.305E-42)
            r6 = 0
            r16 = 1024(0x400, float:1.435E-42)
            r17 = 2048(0x800, float:2.87E-42)
            if (r15 != 0) goto L61
            boolean r15 = r4.c(r6)
            if (r15 == 0) goto L5e
            r15 = r17
            goto L60
        L5e:
            r15 = r16
        L60:
            r9 = r9 | r15
        L61:
            r15 = r1 & 24576(0x6000, float:3.4438E-41)
            r11 = 0
            r19 = 8192(0x2000, float:1.148E-41)
            r20 = 16384(0x4000, float:2.2959E-41)
            if (r15 != 0) goto L76
            boolean r15 = r4.O(r11)
            if (r15 == 0) goto L73
            r15 = r20
            goto L75
        L73:
            r15 = r19
        L75:
            r9 = r9 | r15
        L76:
            r15 = 196608(0x30000, float:2.75506E-40)
            r15 = r15 & r1
            if (r15 != 0) goto L8b
            r15 = r29
            boolean r21 = r4.O(r15)
            if (r21 == 0) goto L86
            r21 = 131072(0x20000, float:1.83671E-40)
            goto L88
        L86:
            r21 = 65536(0x10000, float:9.1835E-41)
        L88:
            r9 = r9 | r21
            goto L8d
        L8b:
            r15 = r29
        L8d:
            r21 = 1572864(0x180000, float:2.204052E-39)
            r21 = r1 & r21
            r12 = r30
            if (r21 != 0) goto La2
            boolean r22 = r4.O(r12)
            if (r22 == 0) goto L9e
            r22 = 1048576(0x100000, float:1.469368E-39)
            goto La0
        L9e:
            r22 = 524288(0x80000, float:7.34684E-40)
        La0:
            r9 = r9 | r22
        La2:
            r22 = 12582912(0xc00000, float:1.7632415E-38)
            r22 = r1 & r22
            if (r22 != 0) goto Lb5
            boolean r22 = r4.O(r11)
            if (r22 == 0) goto Lb1
            r22 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb3
        Lb1:
            r22 = 4194304(0x400000, float:5.877472E-39)
        Lb3:
            r9 = r9 | r22
        Lb5:
            r22 = 100663296(0x6000000, float:2.4074124E-35)
            r22 = r1 & r22
            if (r22 != 0) goto Lc8
            boolean r22 = r4.C(r11)
            if (r22 == 0) goto Lc4
            r22 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc6
        Lc4:
            r22 = 33554432(0x2000000, float:9.403955E-38)
        Lc6:
            r9 = r9 | r22
        Lc8:
            r22 = 805306368(0x30000000, float:4.656613E-10)
            r22 = r1 & r22
            r13 = r31
            if (r22 != 0) goto Ldd
            boolean r23 = r4.O(r13)
            if (r23 == 0) goto Ld9
            r23 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ldb
        Ld9:
            r23 = 268435456(0x10000000, float:2.524355E-29)
        Ldb:
            r9 = r9 | r23
        Ldd:
            r23 = r3 & 6
            r7 = r32
            if (r23 != 0) goto Lf1
            boolean r24 = r4.O(r7)
            if (r24 == 0) goto Lec
            r24 = 4
            goto Lee
        Lec:
            r24 = 2
        Lee:
            r24 = r3 | r24
            goto Lf3
        Lf1:
            r24 = r3
        Lf3:
            r25 = r3 & 48
            if (r25 != 0) goto L10d
            r25 = r3 & 64
            if (r25 != 0) goto L100
            boolean r25 = r4.O(r8)
            goto L104
        L100:
            boolean r25 = r4.C(r8)
        L104:
            if (r25 == 0) goto L109
            r18 = 32
            goto L10b
        L109:
            r18 = 16
        L10b:
            r24 = r24 | r18
        L10d:
            r14 = r3 & 384(0x180, float:5.38E-43)
            if (r14 != 0) goto L11e
            boolean r14 = r4.e(r0)
            if (r14 == 0) goto L11a
            r22 = 256(0x100, float:3.59E-43)
            goto L11c
        L11a:
            r22 = 128(0x80, float:1.8E-43)
        L11c:
            r24 = r24 | r22
        L11e:
            r14 = r3 & 3072(0xc00, float:4.305E-42)
            if (r14 != 0) goto L12f
            r14 = r35
            boolean r18 = r4.R(r14)
            if (r18 == 0) goto L12c
            r16 = r17
        L12c:
            r24 = r24 | r16
            goto L131
        L12f:
            r14 = r35
        L131:
            r6 = r3 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L144
            r6 = r36
            boolean r17 = r4.O(r6)
            if (r17 == 0) goto L13f
            r19 = r20
        L13f:
            r24 = r24 | r19
        L141:
            r11 = r24
            goto L147
        L144:
            r6 = r36
            goto L141
        L147:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r9 & r18
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            r5 = 1
            if (r1 != r3) goto L15b
            r1 = r11 & 9363(0x2493, float:1.312E-41)
            r3 = 9362(0x2492, float:1.3119E-41)
            if (r1 == r3) goto L159
            goto L15b
        L159:
            r1 = 0
            goto L15c
        L15b:
            r1 = r5
        L15c:
            r3 = r9 & 1
            boolean r1 = r4.s(r3, r1)
            if (r1 == 0) goto L316
            r4.z0()
            r1 = r38 & 1
            if (r1 == 0) goto L175
            boolean r1 = r4.g0()
            if (r1 == 0) goto L172
            goto L175
        L172:
            r4.I()
        L175:
            r4.Z()
            java.lang.Character r1 = java.lang.Character.valueOf(r14)
            z0.t0 r1 = C4.f.j(r1, r4)
            java.lang.Object r3 = r4.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r9) goto L190
            b0.f1 r3 = new b0.f1
            r3.<init>(r1)
            r4.t(r3)
        L190:
            b0.f1 r3 = (p024b0.C3003f1) r3
            boolean r18 = r4.C(r3)
            java.lang.Object r5 = r4.A()
            if (r18 != 0) goto L19e
            if (r5 != r9) goto L1a7
        L19e:
            b0.n r5 = new b0.n
            r6 = 0
            r5.<init>(r3, r6)
            r4.t(r5)
        L1a7:
            oi.p r5 = (p308oi.p) r5
            p506z0.V.g(r3, r5, r4)
            r5 = 1
            if (r0 != r5) goto L1b1
            r5 = 1
            goto L1b2
        L1b1:
            r5 = 0
        L1b2:
            if (r5 == 0) goto L251
            r5 = 74207180(0x46c4fcc, float:2.7778308E-36)
            r4.P(r5)
            z0.E1 r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r5 = r4.y(r5)
            android.content.Context r5 = (android.content.Context) r5
            Ck.o r6 = p024b0.C3039s.f34660a
            boolean r18 = r4.O(r5)
            boolean r20 = r4.O(r6)
            r18 = r18 | r20
            java.lang.Object r7 = r4.A()
            if (r18 != 0) goto L1d6
            if (r7 != r9) goto L1e0
        L1d6:
            java.lang.Object r5 = r6.invoke(r5)
            r7 = r5
            b0.d0 r7 = (p024b0.InterfaceC2996d0) r7
            r4.t(r7)
        L1e0:
            b0.d0 r7 = (p024b0.InterfaceC2996d0) r7
            boolean r5 = r4.O(r7)
            java.lang.Object r6 = r4.A()
            if (r5 != 0) goto L1ee
            if (r6 != r9) goto L1fd
        L1ee:
            boolean r5 = r7.a()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            z0.C0 r6 = C4.f.h(r5)
            r4.t(r6)
        L1fd:
            z0.t0 r6 = (p506z0.InterfaceC7000t0) r6
            boolean r5 = r4.O(r7)
            r18 = r5
            java.lang.Object r5 = r4.A()
            if (r18 != 0) goto L20d
            if (r5 != r9) goto L21e
        L20d:
            android.os.Looper r5 = android.os.Looper.getMainLooper()
            android.os.Handler r5 = android.os.Handler.createAsync(r5)
            b0.u r8 = new b0.u
            r8.<init>(r7, r6, r5)
            r4.t(r8)
            r5 = r8
        L21e:
            b0.u r5 = (p024b0.C3045u) r5
            boolean r8 = r4.C(r7)
            boolean r18 = r4.C(r5)
            r8 = r8 | r18
            r18 = r6
            java.lang.Object r6 = r4.A()
            if (r8 != 0) goto L234
            if (r6 != r9) goto L23d
        L234:
            O.z1 r6 = new O.z1
            r8 = 4
            r6.<init>(r7, r8, r5)
            r4.t(r6)
        L23d:
            oi.l r6 = (p308oi.l) r6
            p506z0.V.a(r7, r5, r6, r4)
            java.lang.Object r5 = r18.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r6 = 0
            r4.Y(r6)
            goto L25c
        L251:
            r6 = 0
            r5 = -1994543479(0xffffffff891dae89, float:-1.8980254E-33)
            r4.P(r5)
            r4.Y(r6)
            r5 = 0
        L25c:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r5)
            boolean r7 = r4.c(r5)
            boolean r8 = r4.C(r3)
            r7 = r7 | r8
            java.lang.Object r8 = r4.A()
            if (r7 != 0) goto L274
            if (r8 != r9) goto L272
            goto L274
        L272:
            r7 = 0
            goto L27d
        L274:
            b0.o r8 = new b0.o
            r7 = 0
            r8.<init>(r5, r3, r7)
            r4.t(r8)
        L27d:
            oi.p r8 = (p308oi.p) r8
            p506z0.V.g(r6, r8, r4)
            r6 = r11 & 896(0x380, float:1.256E-42)
            r6 = r6 ^ 384(0x180, float:5.38E-43)
            r8 = 256(0x100, float:3.59E-43)
            if (r6 <= r8) goto L290
            boolean r6 = r4.e(r0)
            if (r6 != 0) goto L294
        L290:
            r6 = r11 & 384(0x180, float:5.38E-43)
            if (r6 != r8) goto L296
        L294:
            r6 = 1
            goto L297
        L296:
            r6 = 0
        L297:
            java.lang.Object r8 = r4.A()
            if (r6 != 0) goto L29f
            if (r8 != r9) goto L2a1
        L29f:
            r6 = 1
            goto L2a3
        L2a1:
            r6 = 1
            goto L2c0
        L2a3:
            if (r0 != r6) goto L2a7
            r8 = r6
            goto L2a8
        L2a7:
            r8 = 0
        L2a8:
            if (r8 == 0) goto L2ad
            b0.c1 r11 = r3.f34505c
            goto L2bc
        L2ad:
            r8 = 2
            if (r0 != r8) goto L2b2
            r8 = r6
            goto L2b3
        L2b2:
            r8 = 0
        L2b3:
            if (r8 == 0) goto L2bb
            b0.k r11 = new b0.k
            r11.<init>(r1)
            goto L2bc
        L2bb:
            r11 = r7
        L2bc:
            r4.t(r11)
            r8 = r11
        L2c0:
            l0.o r8 = (p233l0.InterfaceC5296o) r8
            java.lang.Object r1 = r4.A()
            if (r1 != r9) goto L2d1
            I.U0 r1 = new I.U0
            r7 = 2
            r1.<init>(r7)
            r4.t(r1)
        L2d1:
            oi.l r1 = (p308oi.l) r1
            r7 = 0
            O0.i r1 = p447w1.v.b(r2, r7, r1)
            java.lang.Object r7 = r4.A()
            if (r7 != r9) goto L2e3
            b0.p r7 = p024b0.C3031p.f34628a
            r4.t(r7)
        L2e3:
            oi.l r7 = (p308oi.l) r7
            O0.i r1 = p133g1.e.b(r1, r7)
            if (r5 == 0) goto L2ee
            O0.i r7 = r3.f34506d
            goto L2f0
        L2ee:
            O0.i$a r7 = O0.i.a.f14365a
        L2f0:
            O0.i r7 = r1.d1(r7)
            r1 = r4
            r4 = r5
            r5 = r3
            b0.l r3 = new b0.l
            r14 = r33
            r0 = r6
            r11 = r13
            r9 = r15
            r6 = r26
            r15 = r36
            r13 = r8
            r8 = r10
            r10 = r12
            r12 = r32
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r4 = 135148049(0x80e3211, float:4.2790423E-34)
            H0.h r0 = H0.i.c(r4, r0, r3, r1)
            r3 = 6
            c(r0, r1, r3)
            goto L31a
        L316:
            r1 = r4
            r1.I()
        L31a:
            z0.S0 r14 = r1.a0()
            if (r14 == 0) goto L33f
            b0.m r0 = new b0.m
            r1 = r26
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r31
            r7 = r32
            r8 = r33
            r9 = r34
            r10 = r35
            r11 = r36
            r12 = r38
            r13 = r39
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r14.f85921d = r0
        L33f:
            return
    }

    public static final void c(H0.h r4, p506z0.InterfaceC6988n r5, int r6) {
            r0 = 1141174275(0x4404f003, float:531.7502)
            z0.q r5 = r5.i(r0)
            r0 = r6 & 3
            r1 = 2
            if (r0 == r1) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            r1 = r6 & 1
            boolean r0 = r5.s(r1, r0)
            if (r0 == 0) goto L41
            z0.E1 r0 = p312p1.C5675o0.f67974q
            java.lang.Object r1 = r5.y(r0)
            p1.e1 r1 = (p312p1.e1) r1
            boolean r2 = r5.O(r1)
            java.lang.Object r3 = r5.A()
            if (r2 != 0) goto L2d
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r2) goto L35
        L2d:
            b0.q r3 = new b0.q
            r3.<init>(r1)
            r5.t(r3)
        L35:
            b0.q r3 = (p024b0.C3034q) r3
            z0.P0 r0 = r0.b(r3)
            r1 = 56
            p506z0.F.a(r0, r4, r5, r1)
            goto L44
        L41:
            r5.I()
        L44:
            z0.S0 r5 = r5.a0()
            if (r5 == 0) goto L52
            F7.w r0 = new F7.w
            r1 = 3
            r0.<init>(r6, r1, r4)
            r5.f85921d = r0
        L52:
            return
    }
}
