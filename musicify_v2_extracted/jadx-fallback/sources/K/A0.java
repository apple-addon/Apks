package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A0 {
    public static final void a(Z0.c r18, java.lang.String r19, O0.i r20, O0.c r21, p252m1.InterfaceC5453k r22, float r23, V0.r r24, p506z0.InterfaceC6988n r25, int r26, int r27) {
            r1 = r18
            r7 = r19
            r8 = r26
            r0 = 1142754848(0x441d0e20, float:628.2207)
            r2 = r25
            z0.q r9 = r2.i(r0)
            r0 = r8 & 6
            if (r0 != 0) goto L27
            r0 = r8 & 8
            if (r0 != 0) goto L1c
            boolean r0 = r9.O(r1)
            goto L20
        L1c:
            boolean r0 = r9.C(r1)
        L20:
            if (r0 == 0) goto L24
            r0 = 4
            goto L25
        L24:
            r0 = 2
        L25:
            r0 = r0 | r8
            goto L28
        L27:
            r0 = r8
        L28:
            r2 = r8 & 48
            if (r2 != 0) goto L38
            boolean r2 = r9.O(r7)
            if (r2 == 0) goto L35
            r2 = 32
            goto L37
        L35:
            r2 = 16
        L37:
            r0 = r0 | r2
        L38:
            r2 = r27 & 4
            if (r2 == 0) goto L41
            r0 = r0 | 384(0x180, float:5.38E-43)
        L3e:
            r4 = r20
            goto L53
        L41:
            r4 = r8 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L3e
            r4 = r20
            boolean r5 = r9.O(r4)
            if (r5 == 0) goto L50
            r5 = 256(0x100, float:3.59E-43)
            goto L52
        L50:
            r5 = 128(0x80, float:1.8E-43)
        L52:
            r0 = r0 | r5
        L53:
            r5 = r27 & 8
            if (r5 == 0) goto L5c
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L59:
            r6 = r21
            goto L6e
        L5c:
            r6 = r8 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L59
            r6 = r21
            boolean r10 = r9.O(r6)
            if (r10 == 0) goto L6b
            r10 = 2048(0x800, float:2.87E-42)
            goto L6d
        L6b:
            r10 = 1024(0x400, float:1.435E-42)
        L6d:
            r0 = r0 | r10
        L6e:
            r10 = r27 & 16
            if (r10 == 0) goto L77
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
        L74:
            r11 = r22
            goto L89
        L77:
            r11 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L74
            r11 = r22
            boolean r12 = r9.O(r11)
            if (r12 == 0) goto L86
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L88
        L86:
            r12 = 8192(0x2000, float:1.148E-41)
        L88:
            r0 = r0 | r12
        L89:
            r12 = r27 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto L93
            r0 = r0 | r13
        L90:
            r13 = r23
            goto La4
        L93:
            r13 = r13 & r8
            if (r13 != 0) goto L90
            r13 = r23
            boolean r14 = r9.d(r13)
            if (r14 == 0) goto La1
            r14 = 131072(0x20000, float:1.83671E-40)
            goto La3
        La1:
            r14 = 65536(0x10000, float:9.1835E-41)
        La3:
            r0 = r0 | r14
        La4:
            r14 = r27 & 64
            r15 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lae
            r0 = r0 | r15
        Lab:
            r15 = r24
            goto Lc0
        Lae:
            r15 = r15 & r8
            if (r15 != 0) goto Lab
            r15 = r24
            boolean r16 = r9.O(r15)
            if (r16 == 0) goto Lbc
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lbe
        Lbc:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lbe:
            r0 = r0 | r16
        Lc0:
            r16 = 599187(0x92493, float:8.3964E-40)
            r3 = r0 & r16
            r16 = r0
            r0 = 599186(0x92492, float:8.39638E-40)
            r6 = 0
            if (r3 == r0) goto Lcf
            r0 = 1
            goto Ld0
        Lcf:
            r0 = r6
        Ld0:
            r3 = r16 & 1
            boolean r0 = r9.s(r3, r0)
            if (r0 == 0) goto L1a6
            O0.i$a r0 = O0.i.a.f14365a
            if (r2 == 0) goto Lde
            r2 = r0
            goto Ldf
        Lde:
            r2 = r4
        Ldf:
            if (r5 == 0) goto Le4
            O0.e r3 = O0.c.a.f14343e
            goto Le6
        Le4:
            r3 = r21
        Le6:
            if (r10 == 0) goto Lf0
            m1.k$a$e r4 = p252m1.InterfaceC5453k.a.f64980b
            r17 = r4
            r4 = r3
            r3 = r17
            goto Lf2
        Lf0:
            r4 = r3
            r3 = r11
        Lf2:
            if (r12 == 0) goto Lfc
            r5 = 1065353216(0x3f800000, float:1.0)
            r17 = r5
            r5 = r4
            r4 = r17
            goto Lfe
        Lfc:
            r5 = r4
            r4 = r13
        Lfe:
            if (r14 == 0) goto L107
            r10 = 0
            r17 = r10
            r10 = r5
            r5 = r17
            goto L109
        L107:
            r10 = r5
            r5 = r15
        L109:
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 == 0) goto L137
            r12 = 1899222916(0x7133d784, float:8.9053375E29)
            r9.P(r12)
            r12 = r16 & 112(0x70, float:1.57E-43)
            r13 = 32
            if (r12 != r13) goto L11b
            r12 = 1
            goto L11c
        L11b:
            r12 = r6
        L11c:
            java.lang.Object r13 = r9.A()
            if (r12 != 0) goto L124
            if (r13 != r11) goto L12d
        L124:
            K.w0 r13 = new K.w0
            r12 = 0
            r13.<init>(r7, r12)
            r9.t(r13)
        L12d:
            oi.l r13 = (p308oi.l) r13
            O0.i r0 = p447w1.v.b(r0, r6, r13)
            r9.Y(r6)
            goto L140
        L137:
            r12 = 1899381698(0x713643c2, float:9.02531E29)
            r9.P(r12)
            r9.Y(r6)
        L140:
            O0.i r0 = r2.d1(r0)
            O0.i r0 = Kf.f.g(r0)
            r6 = 2
            r12 = r2
            r2 = r10
            r10 = 1
            O0.i r0 = S0.r.a(r0, r1, r2, r3, r4, r5, r6)
            java.lang.Object r1 = r9.A()
            if (r1 != r11) goto L15b
            K.z0 r1 = K.C1572z0.f9855a
            r9.t(r1)
        L15b:
            m1.a0 r1 = (p252m1.InterfaceC5434a0) r1
            long r13 = r9.f86140T
            int r6 = java.lang.Long.hashCode(r13)
            O0.i r0 = O0.h.c(r0, r9)
            z0.J0 r11 = r9.T()
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r9.G()
            boolean r14 = r9.f86139S
            if (r14 == 0) goto L17d
            r9.H(r13)
            goto L180
        L17d:
            r9.r()
        L180:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r13, r9)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r1, r9)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r9)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r0, r1)
            r9.Y(r10)
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r12
            goto L1af
        L1a6:
            r9.I()
            r3 = r4
            r5 = r11
            r6 = r13
            r7 = r15
            r4 = r21
        L1af:
            z0.S0 r10 = r9.a0()
            if (r10 == 0) goto L1c2
            K.x0 r0 = new K.x0
            r1 = r18
            r2 = r19
            r9 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L1c2:
            return
    }

    public static final void b(p025b1.d r10, java.lang.String r11, O0.i r12, V0.r r13, p506z0.InterfaceC6988n r14, int r15, int r16) {
            m1.k$a$e r4 = p252m1.InterfaceC5453k.a.f64980b
            O0.e r3 = O0.c.a.f14343e
            b1.n r0 = p025b1.o.b(r10, r14)
            r10 = r15 & 112(0x70, float:1.57E-43)
            r1 = 8
            r10 = r10 | r1
            r1 = r15 & 896(0x380, float:1.256E-42)
            r10 = r10 | r1
            r1 = r15 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r1
            r1 = 57344(0xe000, float:8.0356E-41)
            r15 = r15 & r1
            r8 = r10 | r15
            r9 = 0
            r5 = 1065353216(0x3f800000, float:1.0)
            r1 = r11
            r2 = r12
            r6 = r13
            r7 = r14
            a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static final void c(V0.O r10, java.lang.String r11, O0.i r12, p252m1.InterfaceC5453k r13, p506z0.InterfaceC6988n r14, int r15, int r16) {
            O0.e r3 = O0.c.a.f14343e
            r0 = r16 & 16
            if (r0 == 0) goto L8
            m1.k$a$e r13 = p252m1.InterfaceC5453k.a.f64980b
        L8:
            r4 = r13
            boolean r13 = r14.O(r10)
            java.lang.Object r0 = r14.A()
            if (r13 != 0) goto L17
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r13) goto L1f
        L17:
            r13 = 1
            Z0.a r0 = Z0.b.a(r10, r13)
            r14.t(r0)
        L1f:
            Z0.a r0 = (Z0.a) r0
            r10 = r15 & 896(0x380, float:1.256E-42)
            r13 = 56
            r10 = r10 | r13
            r13 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r15
            r8 = r10 | r13
            r9 = 0
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            r1 = r11
            r2 = r12
            r7 = r14
            a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }
}
