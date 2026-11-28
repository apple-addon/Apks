package Sb;

/* JADX INFO: renamed from: Sb.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2181e0 {
    public static final void a(O0.i r24, O0.i r25, float r26, boolean r27, p308oi.a r28, long r29, long r31, float r33, int r34, p004a1.j r35, H0.h r36, p506z0.InterfaceC6988n r37, int r38, int r39) {
            r1 = r24
            r3 = r26
            r5 = r28
            r10 = r29
            r12 = r31
            r0 = r33
            r2 = r34
            r14 = r38
            r15 = r39
            java.lang.String r4 = "onClick"
            kotlin.jvm.internal.l.g(r5, r4)
            r4 = 2124090029(0x7e9b0aad, float:1.0304289E38)
            r6 = r37
            z0.q r4 = r6.i(r4)
            r6 = r14 & 6
            if (r6 != 0) goto L2f
            boolean r6 = r4.O(r1)
            if (r6 == 0) goto L2c
            r6 = 4
            goto L2d
        L2c:
            r6 = 2
        L2d:
            r6 = r6 | r14
            goto L30
        L2f:
            r6 = r14
        L30:
            r7 = r15 & 2
            if (r7 == 0) goto L39
            r6 = r6 | 48
        L36:
            r8 = r25
            goto L4b
        L39:
            r8 = r14 & 48
            if (r8 != 0) goto L36
            r8 = r25
            boolean r9 = r4.O(r8)
            if (r9 == 0) goto L48
            r9 = 32
            goto L4a
        L48:
            r9 = 16
        L4a:
            r6 = r6 | r9
        L4b:
            r9 = r14 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L5b
            boolean r9 = r4.d(r3)
            if (r9 == 0) goto L58
            r9 = 256(0x100, float:3.59E-43)
            goto L5a
        L58:
            r9 = 128(0x80, float:1.8E-43)
        L5a:
            r6 = r6 | r9
        L5b:
            r9 = r15 & 8
            if (r9 == 0) goto L66
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            r16 = r6
            r6 = r27
            goto L80
        L66:
            r37 = r6
            r6 = r14 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L7c
            r6 = r27
            boolean r16 = r4.c(r6)
            if (r16 == 0) goto L77
            r16 = 2048(0x800, float:2.87E-42)
            goto L79
        L77:
            r16 = 1024(0x400, float:1.435E-42)
        L79:
            r16 = r37 | r16
            goto L80
        L7c:
            r6 = r27
            r16 = r37
        L80:
            r6 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L91
            boolean r6 = r4.C(r5)
            if (r6 == 0) goto L8d
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L8f
        L8d:
            r6 = 8192(0x2000, float:1.148E-41)
        L8f:
            r16 = r16 | r6
        L91:
            r6 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 & r14
            if (r6 != 0) goto La3
            boolean r6 = r4.f(r10)
            if (r6 == 0) goto L9f
            r6 = 131072(0x20000, float:1.83671E-40)
            goto La1
        L9f:
            r6 = 65536(0x10000, float:9.1835E-41)
        La1:
            r16 = r16 | r6
        La3:
            r6 = 1572864(0x180000, float:2.204052E-39)
            r6 = r6 & r14
            if (r6 != 0) goto Lb5
            boolean r6 = r4.f(r12)
            if (r6 == 0) goto Lb1
            r6 = 1048576(0x100000, float:1.469368E-39)
            goto Lb3
        Lb1:
            r6 = 524288(0x80000, float:7.34684E-40)
        Lb3:
            r16 = r16 | r6
        Lb5:
            r6 = 12582912(0xc00000, float:1.7632415E-38)
            r6 = r6 & r14
            if (r6 != 0) goto Lc7
            boolean r6 = r4.d(r0)
            if (r6 == 0) goto Lc3
            r6 = 8388608(0x800000, float:1.1754944E-38)
            goto Lc5
        Lc3:
            r6 = 4194304(0x400000, float:5.877472E-39)
        Lc5:
            r16 = r16 | r6
        Lc7:
            r6 = 100663296(0x6000000, float:2.4074124E-35)
            r6 = r6 & r14
            if (r6 != 0) goto Ld9
            boolean r6 = r4.e(r2)
            if (r6 == 0) goto Ld5
            r6 = 67108864(0x4000000, float:1.5046328E-36)
            goto Ld7
        Ld5:
            r6 = 33554432(0x2000000, float:9.403955E-38)
        Ld7:
            r16 = r16 | r6
        Ld9:
            r6 = r15 & 512(0x200, float:7.17E-43)
            r17 = 805306368(0x30000000, float:4.656613E-10)
            if (r6 == 0) goto Le4
            r16 = r16 | r17
            r5 = r35
            goto Lf7
        Le4:
            r17 = r14 & r17
            r5 = r35
            if (r17 != 0) goto Lf7
            boolean r18 = r4.O(r5)
            if (r18 == 0) goto Lf3
            r18 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lf5
        Lf3:
            r18 = 268435456(0x10000000, float:2.524355E-29)
        Lf5:
            r16 = r16 | r18
        Lf7:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r5 = r16 & r18
            r18 = r6
            r6 = 306783378(0x12492492, float:6.3469493E-28)
            if (r5 != r6) goto L116
            boolean r5 = r4.j()
            if (r5 != 0) goto L10a
            goto L116
        L10a:
            r4.I()
            r12 = r35
            r2 = r36
            r1 = r4
            r4 = r27
            goto L25c
        L116:
            r5 = 0
            if (r7 == 0) goto L11b
            r6 = r5
            goto L11c
        L11b:
            r6 = r8
        L11c:
            if (r9 == 0) goto L120
            r8 = 1
            goto L122
        L120:
            r8 = r27
        L122:
            if (r18 == 0) goto L125
            goto L127
        L125:
            r5 = r35
        L127:
            O0.e r9 = O0.c.a.f14343e
            O0.i$a r7 = O0.i.a.f14365a
            r14 = 0
            r27 = r8
            m1.a0 r8 = S.C2076l.d(r9, r14)
            long r14 = r4.f86140T
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r4.T()
            r18 = r9
            O0.i r9 = O0.h.c(r7, r4)
            o1.g$a r19 = p291o1.InterfaceC5563g.f66765I
            r19.getClass()
            r19 = r7
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            r4.G()
            r20 = r14
            boolean r14 = r4.f86139S
            if (r14 == 0) goto L158
            r4.H(r7)
            goto L15b
        L158:
            r4.r()
        L15b:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r14, r4)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r15, r8, r4)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r20)
            r20 = r7
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r15, r7)
            o1.g$a$a r15 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r15)
            r21 = r7
            o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r7, r4)
            S.q r9 = S.C2086q.f18836a
            r22 = r7
            r7 = -1913780310(0xffffffff8dee07aa, float:-1.46697275E-30)
            r4.P(r7)
            if (r6 == 0) goto L193
            O0.i r7 = r9.b()
            O0.i r7 = r7.d1(r6)
            E1.M.c(r7, r4)
        L193:
            r7 = 0
            r4.Y(r7)
            O0.i r7 = S.C2062f1.n(r1, r3)
            r9 = -1913770865(0xffffffff8dee2c8f, float:-1.467861E-30)
            r4.P(r9)
            java.lang.Object r9 = r4.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != r1) goto L1b2
            I.X0 r9 = new I.X0
            r3 = 2
            r9.<init>(r3)
            r4.t(r9)
        L1b2:
            oi.l r9 = (p308oi.l) r9
            r3 = 0
            r4.Y(r3)
            O0.i r3 = V0.L.a(r7, r9)
            r7 = -1913764693(0xffffffff8dee44ab, float:-1.4684414E-30)
            r4.P(r7)
            r7 = 458752(0x70000, float:6.42848E-40)
            r7 = r16 & r7
            r9 = 131072(0x20000, float:1.83671E-40)
            if (r7 != r9) goto L1cc
            r7 = 1
            goto L1cd
        L1cc:
            r7 = 0
        L1cd:
            r9 = 234881024(0xe000000, float:1.5777218E-30)
            r9 = r16 & r9
            r37 = r6
            r6 = 67108864(0x4000000, float:1.5046328E-36)
            if (r9 != r6) goto L1d9
            r6 = 1
            goto L1da
        L1d9:
            r6 = 0
        L1da:
            r6 = r6 | r7
            java.lang.Object r7 = r4.A()
            if (r6 != 0) goto L1e3
            if (r7 != r1) goto L1eb
        L1e3:
            Sb.c0 r7 = new Sb.c0
            r7.<init>(r10, r2)
            r4.t(r7)
        L1eb:
            oi.l r7 = (p308oi.l) r7
            r1 = 0
            r4.Y(r1)
            O0.i r1 = S0.l.a(r3, r7)
            a0.g r3 = p003a0.h.f28635a
            O0.i r1 = K.E.a(r0, r12, r1, r3)
            if (r5 == 0) goto L203
            S0.z r7 = new S0.z
            r7.<init>(r3, r5)
            goto L205
        L203:
            r7 = r19
        L205:
            O0.i r1 = r1.d1(r7)
            r6 = 0
            r7 = 0
            r9 = 14
            r0 = r4
            r4 = r1
            r1 = r0
            r16 = r5
            r3 = r8
            r0 = r18
            r2 = r20
            r10 = r21
            r11 = r22
            r5 = r27
            r8 = r28
            O0.i r4 = K.U.c(r4, r5, r6, r7, r8, r9)
            r7 = 0
            m1.a0 r0 = S.C2076l.d(r0, r7)
            long r6 = r1.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r1.T()
            O0.i r4 = O0.h.c(r4, r1)
            r1.G()
            boolean r8 = r1.f86139S
            if (r8 == 0) goto L241
            r1.H(r2)
            goto L244
        L241:
            r1.r()
        L244:
            p506z0.H1.c(r0, r14, r1)
            p506z0.H1.c(r7, r3, r1)
            J3.C1366x.f(r6, r1, r10, r1, r15)
            p506z0.H1.c(r4, r11, r1)
            r0 = 6
            r2 = r36
            r3 = 1
            G4.C1135c.e(r0, r2, r1, r3, r3)
            r8 = r37
            r4 = r5
            r12 = r16
        L25c:
            z0.S0 r0 = r1.a0()
            if (r0 == 0) goto L282
            r1 = r0
            Sb.d0 r0 = new Sb.d0
            r3 = r26
            r5 = r28
            r6 = r29
            r10 = r33
            r11 = r34
            r14 = r38
            r15 = r39
            r23 = r1
            r13 = r2
            r2 = r8
            r1 = r24
            r8 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10, r11, r12, r13, r14, r15)
            r1 = r23
            r1.f85921d = r0
        L282:
            return
    }
}
