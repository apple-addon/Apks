package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {
    public static final void a(p446w0.d6 r17, H0.h r18, p446w0.i6 r19, H0.h r20, p506z0.InterfaceC6988n r21, int r22) {
            r1 = r19
            r8 = r20
            r9 = r22
            r10 = 1
            O0.i$a r0 = O0.i.a.f14365a
            r2 = -1221877520(0xffffffffb72ba0f0, float:-1.0229865E-5)
            r3 = r21
            z0.q r6 = r3.i(r2)
            r2 = r9 & 6
            if (r2 != 0) goto L23
            r2 = r17
            boolean r3 = r6.O(r2)
            if (r3 == 0) goto L20
            r3 = 4
            goto L21
        L20:
            r3 = 2
        L21:
            r3 = r3 | r9
            goto L26
        L23:
            r2 = r17
            r3 = r9
        L26:
            r4 = r9 & 48
            r5 = r18
            if (r4 != 0) goto L38
            boolean r4 = r6.C(r5)
            if (r4 == 0) goto L35
            r4 = 32
            goto L37
        L35:
            r4 = 16
        L37:
            r3 = r3 | r4
        L38:
            r4 = r9 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L51
            r4 = r9 & 512(0x200, float:7.17E-43)
            if (r4 != 0) goto L45
            boolean r4 = r6.O(r1)
            goto L49
        L45:
            boolean r4 = r6.C(r1)
        L49:
            if (r4 == 0) goto L4e
            r4 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r4 = 128(0x80, float:1.8E-43)
        L50:
            r3 = r3 | r4
        L51:
            r4 = r9 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L61
            boolean r4 = r6.O(r0)
            if (r4 == 0) goto L5e
            r4 = 2048(0x800, float:2.87E-42)
            goto L60
        L5e:
            r4 = 1024(0x400, float:1.435E-42)
        L60:
            r3 = r3 | r4
        L61:
            r4 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L72
            r4 = 0
            boolean r4 = r6.C(r4)
            if (r4 == 0) goto L6f
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L71
        L6f:
            r4 = 8192(0x2000, float:1.148E-41)
        L71:
            r3 = r3 | r4
        L72:
            r4 = 196608(0x30000, float:2.75506E-40)
            r7 = r9 & r4
            r12 = 0
            if (r7 != 0) goto L85
            boolean r7 = r6.c(r12)
            if (r7 == 0) goto L82
            r7 = 131072(0x20000, float:1.83671E-40)
            goto L84
        L82:
            r7 = 65536(0x10000, float:9.1835E-41)
        L84:
            r3 = r3 | r7
        L85:
            r7 = 1572864(0x180000, float:2.204052E-39)
            r7 = r7 & r9
            if (r7 != 0) goto L96
            boolean r7 = r6.c(r10)
            if (r7 == 0) goto L93
            r7 = 1048576(0x100000, float:1.469368E-39)
            goto L95
        L93:
            r7 = 524288(0x80000, float:7.34684E-40)
        L95:
            r3 = r3 | r7
        L96:
            r7 = 12582912(0xc00000, float:1.7632415E-38)
            r7 = r7 & r9
            if (r7 != 0) goto La7
            boolean r7 = r6.c(r12)
            if (r7 == 0) goto La4
            r7 = 8388608(0x800000, float:1.1754944E-38)
            goto La6
        La4:
            r7 = 4194304(0x400000, float:5.877472E-39)
        La6:
            r3 = r3 | r7
        La7:
            r7 = 100663296(0x6000000, float:2.4074124E-35)
            r7 = r7 & r9
            if (r7 != 0) goto Lb8
            boolean r7 = r6.C(r8)
            if (r7 == 0) goto Lb5
            r7 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lb7
        Lb5:
            r7 = 33554432(0x2000000, float:9.403955E-38)
        Lb7:
            r3 = r3 | r7
        Lb8:
            r13 = r3
            r3 = 38347923(0x2492493, float:1.4777644E-37)
            r3 = r3 & r13
            r7 = 38347922(0x2492492, float:1.4777643E-37)
            if (r3 == r7) goto Lc4
            r3 = r10
            goto Lc5
        Lc4:
            r3 = r12
        Lc5:
            r7 = r13 & 1
            boolean r3 = r6.s(r7, r3)
            if (r3 == 0) goto L1ca
            java.lang.Object r3 = r6.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r14) goto Ldf
            z0.S r3 = p506z0.V.f85954a
            ei.e r3 = r6.p()
            z0.e1 r3 = I.B0.f(r3, r6)
        Ldf:
            Nj.G r3 = (Nj.G) r3
            java.lang.Object r7 = r6.A()
            if (r7 != r14) goto Lf0
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            z0.C0 r7 = C4.f.h(r7)
            r6.t(r7)
        Lf0:
            z0.t0 r7 = (p506z0.InterfaceC7000t0) r7
            O0.e r15 = O0.c.a.f14339a
            m1.a0 r15 = S.C2076l.d(r15, r12)
            r21 = r4
            int r4 = r6.K()
            z0.J0 r11 = r6.T()
            O0.i r0 = O0.h.c(r0, r6)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r6.G()
            boolean r12 = r6.f86139S
            if (r12 == 0) goto L118
            r6.H(r10)
            goto L11b
        L118:
            r6.r()
        L11b:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r15, r10, r6)
            o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r10, r6)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            boolean r11 = r6.f86139S
            if (r11 != 0) goto L139
            java.lang.Object r11 = r6.A()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r4)
            boolean r11 = kotlin.jvm.internal.l.c(r11, r12)
            if (r11 != 0) goto L13c
        L139:
            F9.b.b(r4, r6, r4, r10)
        L13c:
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r4, r6)
            boolean r0 = r1.b()
            if (r0 == 0) goto L16f
            r0 = -1891243071(0xffffffff8f45ebc1, float:-9.7582544E-30)
            r6.P(r0)
            r0 = r13 & 14
            r0 = r0 | r21
            int r4 = r13 >> 3
            r4 = r4 & 112(0x70, float:1.57E-43)
            r0 = r0 | r4
            int r4 = r13 >> 6
            r4 = r4 & 896(0x380, float:1.256E-42)
            r0 = r0 | r4
            int r4 = r13 << 15
            r10 = 3670016(0x380000, float:5.142788E-39)
            r4 = r4 & r10
            r0 = r0 | r4
            r2 = r3
            r3 = 0
            r4 = r7
            r7 = r0
            r0 = r17
            b(r0, r1, r2, r3, r4, r5, r6, r7)
            r0 = 0
            r6.Y(r0)
            goto L17a
        L16f:
            r4 = r7
            r0 = 0
            r2 = -1890863476(0xffffffff8f4bb68c, float:-1.004383E-29)
            r6.P(r2)
            r6.Y(r0)
        L17a:
            int r2 = r13 >> 18
            r2 = r2 & 14
            r2 = r2 | 384(0x180, float:5.38E-43)
            int r3 = r13 >> 3
            r3 = r3 & 112(0x70, float:1.57E-43)
            r2 = r2 | r3
            int r3 = r13 >> 12
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 | r3
            r3 = 57344(0xe000, float:8.0356E-41)
            int r5 = r13 << 3
            r3 = r3 & r5
            r2 = r2 | r3
            int r3 = r13 >> 9
            r5 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r5
            r2 = r2 | r3
            c(r1, r4, r8, r6, r2)
            r2 = 1
            r6.Y(r2)
            r3 = r13 & 896(0x380, float:1.256E-42)
            r4 = 256(0x100, float:3.59E-43)
            if (r3 == r4) goto L1b1
            r3 = r13 & 512(0x200, float:7.17E-43)
            if (r3 == 0) goto L1af
            boolean r3 = r6.C(r1)
            if (r3 == 0) goto L1af
            goto L1b1
        L1af:
            r10 = r0
            goto L1b2
        L1b1:
            r10 = r2
        L1b2:
            java.lang.Object r0 = r6.A()
            if (r10 != 0) goto L1ba
            if (r0 != r14) goto L1c4
        L1ba:
            Ck.W r0 = new Ck.W
            r2 = 8
            r0.<init>(r1, r2)
            r6.t(r0)
        L1c4:
            oi.l r0 = (p308oi.l) r0
            p506z0.V.c(r1, r0, r6)
            goto L1cd
        L1ca:
            r6.I()
        L1cd:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L1e1
            x0.A r0 = new x0.A
            r2 = r18
            r3 = r1
            r4 = r8
            r5 = r9
            r1 = r17
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L1e1:
            return
    }

    public static final void b(p446w0.d6 r8, p446w0.i6 r9, Nj.G r10, boolean r11, p506z0.InterfaceC7000t0 r12, H0.h r13, p506z0.InterfaceC6988n r14, int r15) {
            r0 = -1413720282(0xffffffffabbc5726, float:-1.3382392E-12)
            z0.q r5 = r14.i(r0)
            r14 = r15 & 6
            if (r14 != 0) goto L16
            boolean r14 = r5.O(r8)
            if (r14 == 0) goto L13
            r14 = 4
            goto L14
        L13:
            r14 = 2
        L14:
            r14 = r14 | r15
            goto L17
        L16:
            r14 = r15
        L17:
            r0 = r15 & 48
            r1 = 32
            if (r0 != 0) goto L31
            r0 = r15 & 64
            if (r0 != 0) goto L26
            boolean r0 = r5.O(r9)
            goto L2a
        L26:
            boolean r0 = r5.C(r9)
        L2a:
            if (r0 == 0) goto L2e
            r0 = r1
            goto L30
        L2e:
            r0 = 16
        L30:
            r14 = r14 | r0
        L31:
            r0 = r15 & 384(0x180, float:5.38E-43)
            r2 = 256(0x100, float:3.59E-43)
            if (r0 != 0) goto L43
            r0 = 0
            boolean r0 = r5.C(r0)
            if (r0 == 0) goto L40
            r0 = r2
            goto L42
        L40:
            r0 = 128(0x80, float:1.8E-43)
        L42:
            r14 = r14 | r0
        L43:
            r0 = r15 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L53
            boolean r0 = r5.C(r10)
            if (r0 == 0) goto L50
            r0 = 2048(0x800, float:2.87E-42)
            goto L52
        L50:
            r0 = 1024(0x400, float:1.435E-42)
        L52:
            r14 = r14 | r0
        L53:
            r0 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r0 != 0) goto L63
            boolean r0 = r5.c(r11)
            if (r0 == 0) goto L60
            r0 = 16384(0x4000, float:2.2959E-41)
            goto L62
        L60:
            r0 = 8192(0x2000, float:1.148E-41)
        L62:
            r14 = r14 | r0
        L63:
            r0 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 & r15
            r3 = 131072(0x20000, float:1.83671E-40)
            if (r0 != 0) goto L75
            boolean r0 = r5.O(r12)
            if (r0 == 0) goto L72
            r0 = r3
            goto L74
        L72:
            r0 = 65536(0x10000, float:9.1835E-41)
        L74:
            r14 = r14 | r0
        L75:
            r0 = 1572864(0x180000, float:2.204052E-39)
            r0 = r0 & r15
            if (r0 != 0) goto L86
            boolean r0 = r5.C(r13)
            if (r0 == 0) goto L83
            r0 = 1048576(0x100000, float:1.469368E-39)
            goto L85
        L83:
            r0 = 524288(0x80000, float:7.34684E-40)
        L85:
            r14 = r14 | r0
        L86:
            r0 = 599187(0x92493, float:8.3964E-40)
            r0 = r0 & r14
            r4 = 1
            r6 = 599186(0x92492, float:8.39638E-40)
            r7 = 0
            if (r0 == r6) goto L93
            r0 = r4
            goto L94
        L93:
            r0 = r7
        L94:
            r6 = r14 & 1
            boolean r0 = r5.s(r6, r0)
            if (r0 == 0) goto Lfa
            r0 = 2132020019(0x7f140b33, float:1.967839E38)
            java.lang.String r0 = O1.q.s(r5, r0)
            r6 = r14 & 896(0x380, float:1.256E-42)
            if (r6 != r2) goto La9
            r2 = r4
            goto Laa
        La9:
            r2 = r7
        Laa:
            r6 = r14 & 112(0x70, float:1.57E-43)
            if (r6 == r1) goto Lbb
            r1 = r14 & 64
            if (r1 == 0) goto Lb9
            boolean r1 = r5.C(r9)
            if (r1 == 0) goto Lb9
            goto Lbb
        Lb9:
            r1 = r7
            goto Lbc
        Lbb:
            r1 = r4
        Lbc:
            r1 = r1 | r2
            boolean r2 = r5.C(r10)
            r1 = r1 | r2
            r2 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r14
            if (r2 != r3) goto Lc8
            r7 = r4
        Lc8:
            r1 = r1 | r7
            java.lang.Object r2 = r5.A()
            if (r1 != 0) goto Ld3
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto Ldc
        Ld3:
            com.apple.android.music.player.K0 r2 = new com.apple.android.music.player.K0
            r1 = 2
            r2.<init>(r9, r10, r12, r1)
            r5.t(r2)
        Ldc:
            oi.a r2 = (p308oi.a) r2
            S1.T r3 = new S1.T
            r1 = 14
            r3.<init>(r11, r1)
            x0.E r6 = new x0.E
            r6.<init>(r0, r13)
            r0 = -1287705660(0xffffffffb33f2bc4, float:-4.4510458E-8)
            H0.h r4 = H0.i.c(r0, r4, r6, r5)
            r14 = r14 & r1
            r6 = r14 | 3072(0xc00, float:4.305E-42)
            r7 = 0
            r1 = r8
            S1.C2116k.a(r1, r2, r3, r4, r5, r6, r7)
            goto Lfe
        Lfa:
            r1 = r8
            r5.I()
        Lfe:
            z0.S0 r0 = r5.a0()
            if (r0 == 0) goto L111
            x0.B r8 = new x0.B
            r14 = r13
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r1
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r0.f85921d = r8
        L111:
            return
    }

    public static final void c(p446w0.i6 r8, p506z0.InterfaceC7000t0 r9, H0.h r10, p506z0.InterfaceC6988n r11, int r12) {
            r0 = 1
            r1 = 6
            O0.i$a r2 = O0.i.a.f14365a
            r3 = 1873232064(0x6fa740c0, float:1.0352455E29)
            z0.q r11 = r11.i(r3)
            r3 = r12 & 6
            if (r3 != 0) goto L1a
            boolean r3 = r11.c(r0)
            if (r3 == 0) goto L17
            r3 = 4
            goto L18
        L17:
            r3 = 2
        L18:
            r3 = r3 | r12
            goto L1b
        L1a:
            r3 = r12
        L1b:
            r4 = r12 & 48
            if (r4 != 0) goto L34
            r4 = r12 & 64
            if (r4 != 0) goto L28
            boolean r4 = r11.O(r8)
            goto L2c
        L28:
            boolean r4 = r11.C(r8)
        L2c:
            if (r4 == 0) goto L31
            r4 = 32
            goto L33
        L31:
            r4 = 16
        L33:
            r3 = r3 | r4
        L34:
            r4 = r12 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L44
            boolean r4 = r11.O(r9)
            if (r4 == 0) goto L41
            r4 = 256(0x100, float:3.59E-43)
            goto L43
        L41:
            r4 = 128(0x80, float:1.8E-43)
        L43:
            r3 = r3 | r4
        L44:
            r4 = r12 & 3072(0xc00, float:4.305E-42)
            r5 = 0
            if (r4 != 0) goto L55
            boolean r4 = r11.c(r5)
            if (r4 == 0) goto L52
            r4 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r4 = 1024(0x400, float:1.435E-42)
        L54:
            r3 = r3 | r4
        L55:
            r4 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L65
            boolean r4 = r11.O(r2)
            if (r4 == 0) goto L62
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L64
        L62:
            r4 = 8192(0x2000, float:1.148E-41)
        L64:
            r3 = r3 | r4
        L65:
            r4 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 & r12
            if (r4 != 0) goto L76
            boolean r4 = r11.C(r10)
            if (r4 == 0) goto L73
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L75
        L73:
            r4 = 65536(0x10000, float:9.1835E-41)
        L75:
            r3 = r3 | r4
        L76:
            r4 = 74899(0x12493, float:1.04956E-40)
            r4 = r4 & r3
            r6 = 74898(0x12492, float:1.04954E-40)
            if (r4 == r6) goto L81
            r4 = r0
            goto L82
        L81:
            r4 = r5
        L82:
            r6 = r3 & 1
            boolean r4 = r11.s(r6, r4)
            if (r4 == 0) goto L12c
            java.lang.Object r4 = r11.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r6) goto L9c
            z0.S r4 = p506z0.V.f85954a
            ei.e r4 = r11.p()
            z0.e1 r4 = I.B0.f(r4, r11)
        L9c:
            Nj.G r4 = (Nj.G) r4
            r6 = 2132020022(0x7f140b36, float:1.9678395E38)
            java.lang.String r6 = O1.q.s(r11, r6)
            x0.G r7 = new x0.G
            r7.<init>(r8)
            O0.i r2 = p173i1.M.b(r2, r8, r7)
            x0.H r7 = new x0.H
            r7.<init>(r8)
            O0.i r2 = p173i1.M.b(r2, r8, r7)
            x0.z r7 = new x0.z
            r7.<init>(r6, r4, r8)
            x0.k0 r6 = new x0.k0
            r6.<init>(r7)
            O0.i r2 = r2.d1(r6)
            Ba.d0 r6 = new Ba.d0
            r6.<init>(r4, r1, r8)
            O0.i r1 = T0.C2337e.a(r2, r6)
            x0.J r2 = new x0.J
            r2.<init>(r8, r9)
            O0.i r1 = p133g1.e.b(r1, r2)
            O0.e r2 = O0.c.a.f14339a
            m1.a0 r2 = S.C2076l.d(r2, r5)
            int r4 = r11.K()
            z0.J0 r5 = r11.T()
            O0.i r1 = O0.h.c(r1, r11)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r7 = r11.f86139S
            if (r7 == 0) goto Lfb
            r11.H(r6)
            goto Lfe
        Lfb:
            r11.r()
        Lfe:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r6, r11)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r2, r11)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            boolean r5 = r11.f86139S
            if (r5 != 0) goto L11c
            java.lang.Object r5 = r11.A()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 != 0) goto L11f
        L11c:
            F9.b.b(r4, r11, r4, r2)
        L11f:
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r11)
            int r1 = r3 >> 15
            r1 = r1 & 14
            I.B0.g(r1, r10, r11, r0)
            goto L12f
        L12c:
            r11.I()
        L12f:
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto L13c
            com.apple.mediaservices.amsuikit.pageview.sheets.h r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.h
            r0.<init>(r8, r9, r10, r12)
            r11.f85921d = r0
        L13c:
            return
    }
}
