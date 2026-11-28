package Sb;

/* JADX INFO: renamed from: Sb.f5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2193f5 {
    public static final void a(boolean r18, p506z0.InterfaceC6988n r19, int r20) {
            r0 = r18
            r1 = r20
            r2 = 1860451494(0x6ee43ca6, float:3.531795E28)
            r3 = r19
            z0.q r8 = r3.i(r2)
            r2 = r1 & 6
            r3 = 0
            r4 = 4
            if (r2 != 0) goto L1e
            boolean r2 = r8.c(r3)
            if (r2 == 0) goto L1b
            r2 = r4
            goto L1c
        L1b:
            r2 = 2
        L1c:
            r2 = r2 | r1
            goto L1f
        L1e:
            r2 = r1
        L1f:
            r5 = r1 & 48
            if (r5 != 0) goto L2f
            boolean r5 = r8.c(r0)
            if (r5 == 0) goto L2c
            r5 = 32
            goto L2e
        L2c:
            r5 = 16
        L2e:
            r2 = r2 | r5
        L2f:
            r5 = r1 & 384(0x180, float:5.38E-43)
            r6 = 256(0x100, float:3.59E-43)
            if (r5 != 0) goto L41
            r5 = 0
            boolean r5 = r8.C(r5)
            if (r5 == 0) goto L3e
            r5 = r6
            goto L40
        L3e:
            r5 = 128(0x80, float:1.8E-43)
        L40:
            r2 = r2 | r5
        L41:
            r5 = r2 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r5 != r7) goto L53
            boolean r5 = r8.j()
            if (r5 != 0) goto L4e
            goto L53
        L4e:
            r8.I()
            goto L141
        L53:
            if (r0 != 0) goto L69
            r5 = -1835998246(0xffffffff9290e3da, float:-9.143847E-28)
            r8.P(r5)
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r8.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r9 = r5.f35623J
            r8.Y(r3)
            goto L7c
        L69:
            r5 = -1835940555(0xffffffff9291c535, float:-9.199402E-28)
            r8.P(r5)
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r8.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r9 = r5.f35616C
            r8.Y(r3)
        L7c:
            O0.i$a r5 = O0.i.a.f14365a
            float r7 = Sb.C2290t5.f20488d
            O0.i r11 = S.C2062f1.n(r5, r7)
            r14 = r0 ^ 1
            r7 = 2018995579(0x78576d7b, float:1.7477568E34)
            r8.P(r7)
            java.lang.Object r7 = r8.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r12) goto L98
            Q.l r7 = J3.C1344j.c(r8)
        L98:
            Q.k r7 = (Q.k) r7
            r8.Y(r3)
            w1.l r15 = new w1.l
            r13 = 1
            r15.<init>(r13)
            r13 = 2018998850(0x78577a42, float:1.7481617E34)
            r8.P(r13)
            r13 = r2 & 896(0x380, float:1.256E-42)
            if (r13 != r6) goto Laf
            r6 = 1
            goto Lb0
        Laf:
            r6 = r3
        Lb0:
            r2 = r2 & 14
            if (r2 != r4) goto Lb6
            r2 = 1
            goto Lb7
        Lb6:
            r2 = r3
        Lb7:
            r2 = r2 | r6
            java.lang.Object r4 = r8.A()
            if (r2 != 0) goto Lc0
            if (r4 != r12) goto Lc9
        Lc0:
            Ck.v0 r4 = new Ck.v0
            r2 = 4
            r4.<init>(r2)
            r8.t(r4)
        Lc9:
            r16 = r4
            oi.a r16 = (p308oi.a) r16
            r8.Y(r3)
            r17 = 8
            r13 = 0
            r12 = r7
            r2 = 1
            O0.i r4 = K.U.b(r11, r12, r13, r14, r15, r16, r17)
            O0.e r6 = O0.c.a.f14343e
            m1.a0 r6 = S.C2076l.d(r6, r3)
            long r11 = r8.f86140T
            int r7 = java.lang.Long.hashCode(r11)
            z0.J0 r11 = r8.T()
            O0.i r4 = O0.h.c(r4, r8)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r13 = r8.f86139S
            if (r13 == 0) goto Lff
            r8.H(r12)
            goto L102
        Lff:
            r8.r()
        L102:
            o1.g$a$c r12 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r12, r8)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r6, r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r6, r7)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r6)
            o1.g$a$d r6 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r6, r8)
            r4 = -1404513452(0xffffffffac48d354, float:-2.853902E-12)
            r6 = 2132020095(0x7f140b7f, float:1.9678543E38)
            java.lang.String r4 = I.W.c(r8, r4, r6, r8, r3)
            float r3 = Sb.C2290t5.f20487c
            O0.i r5 = S.C2062f1.n(r5, r3)
            r3 = 2131232674(0x7f0807a2, float:1.8081464E38)
            r6 = 6
            b1.d r3 = p411u1.f.b(r3, r8, r6)
            r6 = r9
            r9 = 384(0x180, float:5.38E-43)
            r10 = 0
            p446w0.R1.c(r3, r4, r5, r6, r8, r9, r10)
            r8.Y(r2)
        L141:
            z0.S0 r2 = r8.a0()
            if (r2 == 0) goto L14e
            Sb.d5 r3 = new Sb.d5
            r3.<init>(r0, r1)
            r2.f85921d = r3
        L14e:
            return
    }

    public static final void b(float r17, p506z0.InterfaceC6988n r18, int r19) {
            r0 = r17
            r1 = r19
            r2 = 1455089063(0x56bae5a7, float:1.0274776E14)
            r3 = r18
            z0.q r11 = r3.i(r2)
            r2 = r1 & 6
            r3 = 2
            r4 = 4
            if (r2 != 0) goto L1e
            boolean r2 = r11.d(r0)
            if (r2 == 0) goto L1b
            r2 = r4
            goto L1c
        L1b:
            r2 = r3
        L1c:
            r2 = r2 | r1
            goto L1f
        L1e:
            r2 = r1
        L1f:
            r5 = r2 & 3
            if (r5 != r3) goto L30
            boolean r3 = r11.j()
            if (r3 != 0) goto L2a
            goto L30
        L2a:
            r11.I()
            r12 = r11
            goto Lfd
        L30:
            long r5 = Rb.C1872a.f(r11)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r11.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r7 = r3.f35617D
            r15 = 0
            long r7 = Rb.C1872a.h(r7, r11, r15)
            z0.E1 r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r3 = r11.y(r3)
            android.content.Context r3 = (android.content.Context) r3
            r9 = 0
            int r10 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r10 > 0) goto L5b
            r10 = 2132019916(0x7f140acc, float:1.967818E38)
            java.lang.String r3 = r3.getString(r10)
            kotlin.jvm.internal.l.d(r3)
            goto L72
        L5b:
            r10 = 100
            float r10 = (float) r10
            float r10 = r10 * r0
            int r10 = (int) r10
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            r12 = 2132019130(0x7f1407ba, float:1.9676586E38)
            java.lang.String r3 = r3.getString(r12, r10)
            kotlin.jvm.internal.l.d(r3)
        L72:
            O0.i$a r10 = O0.i.a.f14365a
            float r12 = Sb.C2290t5.f20485a
            O0.i r10 = S.C2062f1.n(r10, r12)
            r12 = -1950968850(0xffffffff8bb693ee, float:-7.032643E-32)
            r11.P(r12)
            boolean r12 = r11.O(r3)
            java.lang.Object r13 = r11.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != 0) goto L8e
            if (r13 != r14) goto L97
        L8e:
            Ck.k0 r13 = new Ck.k0
            r12 = 2
            r13.<init>(r3, r12)
            r11.t(r13)
        L97:
            oi.l r13 = (p308oi.l) r13
            r11.Y(r15)
            O0.i r3 = p447w1.v.b(r10, r15, r13)
            int r9 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r9 < 0) goto Le3
            r9 = -350420966(0xffffffffeb1d001a, float:-1.8980183E26)
            r11.P(r9)
            r8 = r7
            float r7 = Sb.C2290t5.f20489e
            float r10 = (float) r15
            r12 = -1950964953(0xffffffff8bb6a327, float:-7.0349334E-32)
            r11.P(r12)
            r2 = r2 & 14
            if (r2 != r4) goto Lba
            r2 = 1
            goto Lbb
        Lba:
            r2 = r15
        Lbb:
            java.lang.Object r4 = r11.A()
            if (r2 != 0) goto Lc3
            if (r4 != r14) goto Lcb
        Lc3:
            Sb.a5 r4 = new Sb.a5
            r4.<init>(r0)
            r11.t(r4)
        Lcb:
            oi.a r4 = (p308oi.a) r4
            r11.Y(r15)
            r14 = 0
            r12 = r11
            r11 = r10
            r10 = 1
            r13 = 1575936(0x180c00, float:2.208357E-39)
            r16 = r4
            r4 = r3
            r3 = r16
            p446w0.C6522w3.b(r3, r4, r5, r7, r8, r10, r11, r12, r13, r14)
            r12.Y(r15)
            goto Lfd
        Le3:
            r4 = r5
            r8 = r7
            r12 = r11
            r2 = -350069488(0xffffffffeb225d10, float:-1.9628546E26)
            r12.P(r2)
            float r6 = Sb.C2290t5.f20489e
            float r10 = (float) r15
            r13 = 0
            r7 = r8
            r9 = 1
            r11 = r12
            r12 = 196992(0x30180, float:2.76045E-40)
            p446w0.C6522w3.a(r3, r4, r6, r7, r9, r10, r11, r12, r13)
            r12 = r11
            r12.Y(r15)
        Lfd:
            z0.S0 r2 = r12.a0()
            if (r2 == 0) goto L10a
            Sb.b5 r3 = new Sb.b5
            r3.<init>(r0, r1)
            r2.f85921d = r3
        L10a:
            return
    }

    public static final void c(int r9, int r10, boolean r11, p506z0.InterfaceC6988n r12, int r13) {
            r0 = -1701805128(0xffffffff9a9083b8, float:-5.976981E-23)
            z0.q r6 = r12.i(r0)
            boolean r12 = r6.e(r9)
            if (r12 == 0) goto Lf
            r12 = 4
            goto L10
        Lf:
            r12 = 2
        L10:
            r12 = r12 | r13
            boolean r0 = r6.e(r10)
            if (r0 == 0) goto L1a
            r0 = 32
            goto L1c
        L1a:
            r0 = 16
        L1c:
            r12 = r12 | r0
            boolean r0 = r6.c(r11)
            if (r0 == 0) goto L26
            r0 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r0 = 128(0x80, float:1.8E-43)
        L28:
            r12 = r12 | r0
            r0 = r12 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L3a
            boolean r0 = r6.j()
            if (r0 != 0) goto L36
            goto L3a
        L36:
            r6.I()
            goto L79
        L3a:
            r0 = 0
            r1 = 1
            r2 = 0
            if (r11 == 0) goto L4f
            r4 = 1357481010(0x50e98432, float:3.134204E10)
            r6.P(r4)
            long r1 = Rb.C1872a.h(r2, r6, r1)
            r6.Y(r0)
        L4d:
            r4 = r1
            goto L5d
        L4f:
            r4 = 1357517900(0x50ea144c, float:3.141759E10)
            r6.P(r4)
            long r1 = Rb.C1872a.g(r2, r6, r1)
            r6.Y(r0)
            goto L4d
        L5d:
            O0.i$a r0 = O0.i.a.f14365a
            float r1 = Sb.C2290t5.f20486b
            O0.i r3 = S.C2062f1.n(r0, r1)
            int r12 = r12 << 3
            r12 = r12 & 112(0x70, float:1.57E-43)
            r12 = r12 | 6
            b1.d r1 = p411u1.f.b(r9, r6, r12)
            java.lang.String r2 = O1.q.s(r6, r10)
            r7 = 384(0x180, float:5.38E-43)
            r8 = 0
            p446w0.R1.c(r1, r2, r3, r4, r6, r7, r8)
        L79:
            z0.S0 r12 = r6.a0()
            if (r12 == 0) goto L86
            Sb.c5 r0 = new Sb.c5
            r0.<init>(r9, r10, r13, r11)
            r12.f85921d = r0
        L86:
            return
    }

    public static final void d(O0.i r14, int r15, float r16, int r17, Sb.C2200g5 r18, p506z0.InterfaceC6988n r19, int r20, int r21) {
            r3 = r16
            r5 = r18
            r6 = r20
            r0 = 208114876(0xc6794bc, float:1.7840351E-31)
            r1 = r19
            z0.q r0 = r1.i(r0)
            r1 = r21 & 1
            r4 = 4
            r7 = 2
            if (r1 == 0) goto L18
            r8 = r6 | 6
            goto L28
        L18:
            r8 = r6 & 6
            if (r8 != 0) goto L27
            boolean r8 = r0.O(r14)
            if (r8 == 0) goto L24
            r8 = r4
            goto L25
        L24:
            r8 = r7
        L25:
            r8 = r8 | r6
            goto L28
        L27:
            r8 = r6
        L28:
            r9 = r6 & 48
            if (r9 != 0) goto L38
            boolean r9 = r0.e(r15)
            if (r9 == 0) goto L35
            r9 = 32
            goto L37
        L35:
            r9 = 16
        L37:
            r8 = r8 | r9
        L38:
            r9 = r6 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L48
            boolean r9 = r0.d(r3)
            if (r9 == 0) goto L45
            r9 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r9 = 128(0x80, float:1.8E-43)
        L47:
            r8 = r8 | r9
        L48:
            r9 = r6 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L5b
            r9 = r17
            boolean r10 = r0.e(r9)
            if (r10 == 0) goto L57
            r10 = 2048(0x800, float:2.87E-42)
            goto L59
        L57:
            r10 = 1024(0x400, float:1.435E-42)
        L59:
            r8 = r8 | r10
            goto L5d
        L5b:
            r9 = r17
        L5d:
            r10 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L6d
            boolean r10 = r0.O(r5)
            if (r10 == 0) goto L6a
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L6c
        L6a:
            r10 = 8192(0x2000, float:1.148E-41)
        L6c:
            r8 = r8 | r10
        L6d:
            r10 = r21 & 32
            r11 = 196608(0x30000, float:2.75506E-40)
            if (r10 == 0) goto L75
            r8 = r8 | r11
            goto L86
        L75:
            r10 = r6 & r11
            if (r10 != 0) goto L86
            r10 = 0
            boolean r10 = r0.C(r10)
            if (r10 == 0) goto L83
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L85
        L83:
            r10 = 65536(0x10000, float:9.1835E-41)
        L85:
            r8 = r8 | r10
        L86:
            r10 = 74899(0x12493, float:1.04956E-40)
            r10 = r10 & r8
            r11 = 74898(0x12492, float:1.04954E-40)
            if (r10 != r11) goto L9c
            boolean r10 = r0.j()
            if (r10 != 0) goto L96
            goto L9c
        L96:
            r0.I()
            r1 = r14
            goto L1da
        L9c:
            r0.z0()
            r10 = r6 & 1
            if (r10 == 0) goto Laf
            boolean r10 = r0.g0()
            if (r10 == 0) goto Laa
            goto Laf
        Laa:
            r0.I()
        Lad:
            r1 = r14
            goto Lb4
        Laf:
            if (r1 == 0) goto Lad
            O0.i$a r14 = O0.i.a.f14365a
            goto Lad
        Lb4:
            r0.Z()
            r14 = 100
            if (r15 == r14) goto L1f7
            if (r15 != 0) goto Lbf
            goto L1f7
        Lbf:
            r14 = 0
            r10 = 9
            r11 = 2132018304(0x7f140480, float:1.967491E38)
            r12 = 2131231939(0x7f0804c3, float:1.8079973E38)
            if (r15 == r7) goto Lf9
            r13 = 3
            if (r15 == r13) goto Led
            if (r15 == r4) goto Lea
            r4 = 8
            if (r15 == r4) goto Lde
            if (r15 == r10) goto Ld8
            Sb.v5 r4 = Sb.C2304v5.f20517a
            goto L10c
        Ld8:
            Sb.x5 r4 = new Sb.x5
            r4.<init>(r12, r11)
            goto L10c
        Lde:
            Sb.x5 r4 = new Sb.x5
            r11 = 2131231940(0x7f0804c4, float:1.8079975E38)
            r12 = 2132019916(0x7f140acc, float:1.967818E38)
            r4.<init>(r11, r12)
            goto L10c
        Lea:
            Sb.w5 r4 = Sb.C2311w5.f20541a
            goto L10c
        Led:
            Sb.x5 r4 = new Sb.x5
            r11 = 2131231936(0x7f0804c0, float:1.8079967E38)
            r12 = 2132018311(0x7f140487, float:1.9674925E38)
            r4.<init>(r11, r12)
            goto L10c
        Lf9:
            int r4 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            if (r4 <= 0) goto L100
            Sb.w5 r4 = Sb.C2311w5.f20541a
            goto L10c
        L100:
            boolean r4 = r5.f20180b
            if (r4 != 0) goto L107
            Sb.y5 r4 = Sb.C2325y5.f20590a
            goto L10c
        L107:
            Sb.x5 r4 = new Sb.x5
            r4.<init>(r12, r11)
        L10c:
            Sb.v5 r11 = Sb.C2304v5.f20517a
            boolean r12 = kotlin.jvm.internal.l.c(r4, r11)
            if (r12 == 0) goto L126
            z0.S0 r14 = r0.a0()
            if (r14 == 0) goto L20f
            Sb.Y4 r0 = new Sb.Y4
            r2 = r15
            r7 = r21
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r14.f85921d = r0
            return
        L126:
            float r2 = Sb.C2290t5.f20486b
            O0.i r14 = S.C2062f1.t(r1, r2, r14, r7)
            O0.e r2 = O0.c.a.f14343e
            r6 = 0
            m1.a0 r2 = S.C2076l.d(r2, r6)
            long r12 = r0.f86140T
            int r7 = java.lang.Long.hashCode(r12)
            z0.J0 r9 = r0.T()
            O0.i r14 = O0.h.c(r14, r0)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            boolean r13 = r0.f86139S
            if (r13 == 0) goto L153
            r0.H(r12)
            goto L156
        L153:
            r0.r()
        L156:
            o1.g$a$c r12 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r12, r0)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r2, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r0, r2, r7)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r0, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r14, r2, r0)
            boolean r14 = r4 instanceof Sb.C2297u5
            boolean r2 = r5.f20179a
            if (r14 == 0) goto L18a
            r14 = -335939307(0xffffffffebf9f915, float:-6.0439757E26)
            r0.P(r14)
            int r14 = r8 >> 9
            r14 = r14 & 896(0x380, float:1.256E-42)
            a(r2, r0, r14)
            r0.Y(r6)
            goto L1d6
        L18a:
            boolean r14 = r4 instanceof Sb.C2311w5
            if (r14 == 0) goto L19f
            r14 = -335931692(0xffffffffebfa16d4, float:-6.046785E26)
            r0.P(r14)
            int r14 = r8 >> 6
            r14 = r14 & 14
            b(r3, r0, r14)
            r0.Y(r6)
            goto L1d6
        L19f:
            boolean r14 = r4 instanceof Sb.C2325y5
            if (r14 == 0) goto L1b0
            r14 = -335928988(0xffffffffebfa2164, float:-6.0477828E26)
            r0.P(r14)
            e(r0, r6)
            r0.Y(r6)
            goto L1d6
        L1b0:
            boolean r14 = r4 instanceof Sb.C2318x5
            if (r14 == 0) goto L1c7
            r14 = -335926665(0xffffffffebfa2a77, float:-6.0486398E26)
            r0.P(r14)
            Sb.x5 r4 = (Sb.C2318x5) r4
            int r14 = r4.f20561a
            int r4 = r4.f20562b
            c(r14, r4, r2, r0, r6)
            r0.Y(r6)
            goto L1d6
        L1c7:
            boolean r14 = kotlin.jvm.internal.l.c(r4, r11)
            if (r14 == 0) goto L1ef
            r14 = -1823560048(0xffffffff934eae90, float:-2.6086921E-27)
            r0.P(r14)
            r0.Y(r6)
        L1d6:
            r14 = 1
            r0.Y(r14)
        L1da:
            z0.S0 r14 = r0.a0()
            if (r14 == 0) goto L20f
            Sb.Z4 r0 = new Sb.Z4
            r2 = r15
            r4 = r17
            r6 = r20
            r7 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r14.f85921d = r0
            return
        L1ef:
            r14 = -335940903(0xffffffffebf9f2d9, float:-6.043387E26)
            ai.n r14 = J3.A.a(r14, r0, r6)
            throw r14
        L1f7:
            z0.S0 r14 = r0.a0()
            if (r14 == 0) goto L20f
            Sb.X4 r0 = new Sb.X4
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r20
            r7 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r14.f85921d = r0
        L20f:
            return
    }

    public static final void e(p506z0.InterfaceC6988n r19, int r20) {
            r0 = r20
            r1 = -1896042861(0xffffffff8efcae93, float:-6.2290905E-30)
            r2 = r19
            z0.q r10 = r2.i(r1)
            if (r0 != 0) goto L18
            boolean r1 = r10.j()
            if (r1 != 0) goto L14
            goto L18
        L14:
            r10.I()
            goto L85
        L18:
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r1 = r10.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r1 = r1.f35617D
            r3 = 0
            long r1 = Rb.C1872a.h(r1, r10, r3)
            long r5 = Rb.C1872a.f(r10)
            r4 = 2132019916(0x7f140acc, float:1.967818E38)
            java.lang.String r4 = O1.q.s(r10, r4)
            O0.i$a r7 = O0.i.a.f14365a
            float r8 = Sb.C2290t5.f20485a
            O0.i r7 = S.C2062f1.n(r7, r8)
            r8 = 1879088898(0x70009f02, float:1.5922524E29)
            r10.P(r8)
            boolean r8 = r10.O(r4)
            java.lang.Object r9 = r10.A()
            if (r8 != 0) goto L4e
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != r8) goto L57
        L4e:
            Sb.e5 r9 = new Sb.e5
            r8 = 0
            r9.<init>(r4, r8)
            r10.t(r9)
        L57:
            oi.l r9 = (p308oi.l) r9
            r10.Y(r3)
            O0.i r3 = p447w1.v.b(r7, r3, r9)
            z0.E1 r4 = p312p1.C5675o0.f67966h
            java.lang.Object r4 = r10.y(r4)
            O1.c r4 = (O1.c) r4
            float r7 = Sb.C2290t5.f20489e
            float r14 = r4.A1(r7)
            X0.j r7 = new X0.j
            r13 = 0
            r16 = 30
            r15 = 0
            r12 = 0
            r11 = r7
            r11.<init>(r12, r13, r14, r15, r16)
            r8 = 0
            r9 = 0
            r11 = 4096(0x1000, float:5.74E-42)
            r17 = r1
            r2 = r3
            r3 = r17
            Tb.c.a(r2, r3, r5, r7, r8, r9, r10, r11)
        L85:
            z0.S0 r1 = r10.a0()
            if (r1 == 0) goto L93
            S.c r2 = new S.c
            r3 = 1
            r2.<init>(r0, r3)
            r1.f85921d = r2
        L93:
            return
    }
}
