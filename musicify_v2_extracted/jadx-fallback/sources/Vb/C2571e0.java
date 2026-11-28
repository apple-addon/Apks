package Vb;

/* JADX INFO: renamed from: Vb.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2571e0 {
    public static final void a(O0.i r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.Integer r35, java.lang.String r36, V0.C2558y r37, boolean r38, int r39, boolean r40, boolean r41, p199j7.a r42, H0.h r43, p506z0.InterfaceC6988n r44, int r45, int r46, int r47) {
            r1 = r31
            r13 = r43
            r0 = r47
            r3 = 6
            r4 = 1024(0x400, float:1.435E-42)
            r5 = 16
            r6 = 547832536(0x20a742d8, float:2.8335134E-19)
            r7 = r44
            z0.q r6 = r7.i(r6)
            boolean r7 = r6.O(r1)
            if (r7 == 0) goto L1c
            r7 = 4
            goto L1d
        L1c:
            r7 = 2
        L1d:
            r7 = r45 | r7
            r10 = r32
            boolean r11 = r6.O(r10)
            if (r11 == 0) goto L2a
            r11 = 32
            goto L2b
        L2a:
            r11 = r5
        L2b:
            r7 = r7 | r11
            r11 = r33
            boolean r14 = r6.O(r11)
            if (r14 == 0) goto L37
            r14 = 256(0x100, float:3.59E-43)
            goto L39
        L37:
            r14 = 128(0x80, float:1.8E-43)
        L39:
            r7 = r7 | r14
            r14 = r0 & 8
            if (r14 == 0) goto L43
            r7 = r7 | 3072(0xc00, float:4.305E-42)
            r15 = r34
            goto L52
        L43:
            r15 = r34
            boolean r16 = r6.O(r15)
            if (r16 == 0) goto L4e
            r16 = 2048(0x800, float:2.87E-42)
            goto L50
        L4e:
            r16 = r4
        L50:
            r7 = r7 | r16
        L52:
            r16 = r0 & 16
            if (r16 == 0) goto L5d
            r7 = r7 | 24576(0x6000, float:3.4438E-41)
            r5 = r35
        L5a:
            r15 = r36
            goto L6d
        L5d:
            r5 = r35
            boolean r18 = r6.O(r5)
            if (r18 == 0) goto L68
            r18 = 16384(0x4000, float:2.2959E-41)
            goto L6a
        L68:
            r18 = 8192(0x2000, float:1.148E-41)
        L6a:
            r7 = r7 | r18
            goto L5a
        L6d:
            boolean r18 = r6.O(r15)
            if (r18 == 0) goto L76
            r18 = 131072(0x20000, float:1.83671E-40)
            goto L78
        L76:
            r18 = 65536(0x10000, float:9.1835E-41)
        L78:
            r7 = r7 | r18
            r8 = r37
            boolean r18 = r6.O(r8)
            if (r18 == 0) goto L85
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto L87
        L85:
            r18 = 524288(0x80000, float:7.34684E-40)
        L87:
            r7 = r7 | r18
            r9 = r0 & 512(0x200, float:7.17E-43)
            r19 = 805306368(0x30000000, float:4.656613E-10)
            if (r9 == 0) goto L94
            r7 = r7 | r19
            r12 = r40
            goto La7
        L94:
            r19 = r45 & r19
            r12 = r40
            if (r19 != 0) goto La7
            boolean r20 = r6.c(r12)
            if (r20 == 0) goto La3
            r20 = 536870912(0x20000000, float:1.0842022E-19)
            goto La5
        La3:
            r20 = 268435456(0x10000000, float:2.524355E-29)
        La5:
            r7 = r7 | r20
        La7:
            r4 = r4 & r0
            if (r4 == 0) goto Lb1
            r18 = 390(0x186, float:5.47E-43)
            r3 = r41
        Lae:
            r12 = r42
            goto Lc9
        Lb1:
            r20 = r46 & 6
            r3 = r41
            if (r20 != 0) goto Lc5
            boolean r20 = r6.c(r3)
            if (r20 == 0) goto Lc0
            r18 = 4
            goto Lc2
        Lc0:
            r18 = 2
        Lc2:
            r18 = r46 | r18
            goto Lae
        Lc5:
            r12 = r42
            r18 = r46
        Lc9:
            boolean r20 = r6.O(r12)
            if (r20 == 0) goto Ld2
            r17 = 32
            goto Ld4
        Ld2:
            r17 = 16
        Ld4:
            r2 = r18 | r17
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r7 & r17
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r3) goto Lfd
            r0 = r2 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r0 != r2) goto Lfd
            boolean r0 = r6.j()
            if (r0 != 0) goto Led
            goto Lfd
        Led:
            r6.I()
            r4 = r34
            r8 = r38
            r9 = r39
            r10 = r40
            r11 = r41
            r2 = r6
            goto L271
        Lfd:
            r0 = 0
            if (r14 == 0) goto L102
            r2 = r0
            goto L104
        L102:
            r2 = r34
        L104:
            if (r16 == 0) goto L107
            goto L108
        L107:
            r0 = r5
        L108:
            if (r9 == 0) goto L10c
            r3 = 0
            goto L10e
        L10c:
            r3 = r40
        L10e:
            if (r4 == 0) goto L112
            r4 = 0
            goto L114
        L112:
            r4 = r41
        L114:
            z0.E1 r5 = Rb.n.f17011f
            java.lang.Object r9 = r6.y(r5)
            bc.f r9 = (p036bc.f) r9
            a0.g r9 = r9.f35683h
            O0.i r9 = Kf.f.f(r1, r9)
            O0.e r14 = O0.c.a.f14339a
            r34 = r0
            r0 = 0
            m1.a0 r14 = S.C2076l.d(r14, r0)
            long r0 = r6.f86140T
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r6.T()
            O0.i r9 = O0.h.c(r9, r6)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            r35 = r0
            o1.E$a r0 = p291o1.InterfaceC5563g.a.f66767b
            r6.G()
            r44 = r2
            boolean r2 = r6.f86139S
            if (r2 == 0) goto L14f
            r6.H(r0)
            goto L152
        L14f:
            r6.r()
        L152:
            o1.g$a$c r0 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r14, r0, r6)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r1, r0, r6)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r35)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r0, r1)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r0, r6)
            S.q r0 = S.C2086q.f18836a
            r1 = -2067586829(0xffffffff84c320f3, float:-4.587454E-36)
            r6.P(r1)
            java.lang.Object r1 = r6.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L188
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            z0.C0 r1 = C4.f.h(r1)
            r6.t(r1)
        L188:
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r9 = 0
            r6.Y(r9)
            java.lang.String r20 = r12.a()
            z0.E1 r9 = Rb.n.f17008c
            java.lang.Object r9 = r6.y(r9)
            bc.l r9 = (p036bc.l) r9
            float r9 = r9.f35826k
            java.lang.Object r5 = r6.y(r5)
            bc.f r5 = (p036bc.f) r5
            a0.g r5 = r5.f35683h
            r14 = -2067575246(0xffffffff84c34e32, float:-4.591609E-36)
            r6.P(r14)
            java.lang.Object r14 = r6.A()
            if (r14 != r2) goto L1ba
            Vb.b0 r14 = new Vb.b0
            r2 = 0
            r14.<init>(r1, r2)
            r6.t(r14)
            goto L1bb
        L1ba:
            r2 = 0
        L1bb:
            r25 = r14
            oi.l r25 = (p308oi.l) r25
            r6.Y(r2)
            int r2 = r7 >> 12
            r2 = r2 & 112(0x70, float:1.57E-43)
            int r7 = r7 << 3
            r14 = 29360128(0x1c00000, float:7.052966E-38)
            r7 = r7 & r14
            r27 = r2 | r7
            r23 = 0
            r24 = 0
            r14 = 0
            r16 = 0
            r19 = 0
            r22 = 0
            r28 = 48
            r29 = 1829(0x725, float:2.563E-42)
            r18 = r5
            r26 = r6
            r21 = r8
            r17 = r9
            Sb.G1.a(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r2 = r26
            r5 = -2067572645(0xffffffff84c3585b, float:-4.592542E-36)
            r2.P(r5)
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L224
            O0.i$a r1 = O0.i.a.f14365a
            float r5 = Vb.C2573f0.f23910c
            O0.i r1 = S.C2062f1.n(r1, r5)
            O0.e r5 = O0.c.a.f14343e
            O0.i r16 = r0.a(r1, r5)
            r9 = r39
            r1 = 6
            Z0.c r14 = p411u1.c.a(r9, r2, r1)
            r19 = 0
            r20 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r22 = 56
            r23 = 120(0x78, float:1.68E-43)
            r21 = r2
            K.A0.a(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
        L222:
            r1 = 0
            goto L227
        L224:
            r9 = r39
            goto L222
        L227:
            r2.Y(r1)
            r1 = -2067562123(0xffffffff84c38175, float:-4.5963167E-36)
            r2.P(r1)
            if (r13 != 0) goto L234
        L232:
            r0 = 0
            goto L244
        L234:
            O0.i r0 = r0.b()
            r1 = 48
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r13.invoke(r0, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L232
        L244:
            r2.Y(r0)
            Vb.d0 r14 = new Vb.d0
            r15 = r34
            r20 = r44
            r16 = r3
            r19 = r4
            r17 = r10
            r18 = r11
            r14.<init>(r15, r16, r17, r18, r19, r20)
            r1 = 235192256(0xe04bfc0, float:1.636258E-30)
            r3 = 1
            H0.h r1 = H0.i.c(r1, r3, r14, r2)
            r4 = 54
            r8 = r38
            p036bc.e.b(r8, r1, r2, r4, r0)
            r2.Y(r3)
            r5 = r15
            r10 = r16
            r11 = r19
            r4 = r20
        L271:
            z0.S0 r0 = r2.a0()
            if (r0 == 0) goto L293
            r1 = r0
            Vb.c0 r0 = new Vb.c0
            r2 = r32
            r3 = r33
            r6 = r36
            r7 = r37
            r14 = r45
            r15 = r46
            r16 = r47
            r30 = r1
            r1 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r1 = r30
            r1.f85921d = r0
        L293:
            return
    }
}
