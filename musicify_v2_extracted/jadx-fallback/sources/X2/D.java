package X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p175i3.b, X2.s.b, p175i3.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final X2.D.a f25503a = null;

        static {
                X2.D$a r0 = new X2.D$a
                r0.<init>()
                X2.D.a.f25503a = r0
                return
        }

        @Override // p308oi.p
        public final p175i3.b invoke(p175i3.b r1, X2.s.b r2) {
                r0 = this;
                X2.s$b r2 = (X2.s.b) r2
                boolean r0 = r2 instanceof p175i3.b
                if (r0 == 0) goto L7
                return r2
            L7:
                return r1
        }
    }

    public static final void a(X2.E r8, java.lang.String r9, X2.s r10, int r11, X2.C2704f r12, p506z0.InterfaceC6988n r13, int r14, int r15) {
            r0 = 491792371(0x1d5027f3, float:2.7549224E-21)
            z0.q r6 = r13.i(r0)
            boolean r13 = r6.O(r8)
            if (r13 == 0) goto Lf
            r13 = 4
            goto L10
        Lf:
            r13 = 2
        L10:
            r13 = r13 | r14
            boolean r0 = r6.O(r9)
            if (r0 == 0) goto L1a
            r0 = 32
            goto L1c
        L1a:
            r0 = 16
        L1c:
            r13 = r13 | r0
            boolean r0 = r6.O(r10)
            if (r0 == 0) goto L26
            r0 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r0 = 128(0x80, float:1.8E-43)
        L28:
            r13 = r13 | r0
            r0 = r15 & 8
            if (r0 == 0) goto L30
            r13 = r13 | 3072(0xc00, float:4.305E-42)
            goto L3c
        L30:
            boolean r1 = r6.e(r11)
            if (r1 == 0) goto L39
            r1 = 2048(0x800, float:2.87E-42)
            goto L3b
        L39:
            r1 = 1024(0x400, float:1.435E-42)
        L3b:
            r13 = r13 | r1
        L3c:
            r1 = r15 & 16
            if (r1 == 0) goto L43
            r13 = r13 | 24576(0x6000, float:3.4438E-41)
            goto L5a
        L43:
            r2 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 & r14
            if (r2 != 0) goto L4e
            boolean r2 = r6.O(r12)
            goto L52
        L4e:
            boolean r2 = r6.C(r12)
        L52:
            if (r2 == 0) goto L57
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L59
        L57:
            r2 = 8192(0x2000, float:1.148E-41)
        L59:
            r13 = r13 | r2
        L5a:
            r2 = r13 & 9363(0x2493, float:1.312E-41)
            r3 = 9362(0x2492, float:1.3119E-41)
            if (r2 != r3) goto L70
            boolean r2 = r6.j()
            if (r2 != 0) goto L67
            goto L70
        L67:
            r6.I()
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r8
            goto L97
        L70:
            if (r0 == 0) goto L73
            r11 = 1
        L73:
            r4 = r11
            if (r1 == 0) goto L77
            r12 = 0
        L77:
            r5 = r12
            r11 = r13 & 14
            r12 = 196608(0x30000, float:2.75506E-40)
            r11 = r11 | r12
            r12 = r13 & 112(0x70, float:1.57E-43)
            r11 = r11 | r12
            r12 = r13 & 896(0x380, float:1.256E-42)
            r11 = r11 | r12
            r12 = r13 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r13
            r7 = r11 | r12
            r1 = r8
            r2 = r9
            r3 = r10
            b(r1, r2, r3, r4, r5, r6, r7)
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
        L97:
            z0.S0 r0 = r6.a0()
            if (r0 == 0) goto La4
            X2.w r8 = new X2.w
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r0.f85921d = r8
        La4:
            return
    }

    public static final void b(X2.E r7, java.lang.String r8, X2.s r9, int r10, X2.C2704f r11, p506z0.InterfaceC6988n r12, int r13) {
            r0 = 2075067909(0x7baf0605, float:1.8175481E36)
            z0.q r12 = r12.i(r0)
            r0 = r13 & 6
            if (r0 != 0) goto L1f
            r0 = r13 & 8
            if (r0 != 0) goto L14
            boolean r0 = r12.O(r7)
            goto L18
        L14:
            boolean r0 = r12.C(r7)
        L18:
            if (r0 == 0) goto L1c
            r0 = 4
            goto L1d
        L1c:
            r0 = 2
        L1d:
            r0 = r0 | r13
            goto L20
        L1f:
            r0 = r13
        L20:
            r1 = r13 & 48
            r2 = 32
            if (r1 != 0) goto L31
            boolean r1 = r12.O(r8)
            if (r1 == 0) goto L2e
            r1 = r2
            goto L30
        L2e:
            r1 = 16
        L30:
            r0 = r0 | r1
        L31:
            r1 = r13 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L41
            boolean r1 = r12.O(r9)
            if (r1 == 0) goto L3e
            r1 = 256(0x100, float:3.59E-43)
            goto L40
        L3e:
            r1 = 128(0x80, float:1.8E-43)
        L40:
            r0 = r0 | r1
        L41:
            r1 = r13 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L51
            boolean r1 = r12.e(r10)
            if (r1 == 0) goto L4e
            r1 = 2048(0x800, float:2.87E-42)
            goto L50
        L4e:
            r1 = 1024(0x400, float:1.435E-42)
        L50:
            r0 = r0 | r1
        L51:
            r1 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r1 != 0) goto L6c
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r13
            if (r1 != 0) goto L60
            boolean r1 = r12.O(r11)
            goto L64
        L60:
            boolean r1 = r12.C(r11)
        L64:
            if (r1 == 0) goto L69
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r1 = 8192(0x2000, float:1.148E-41)
        L6b:
            r0 = r0 | r1
        L6c:
            r1 = 196608(0x30000, float:2.75506E-40)
            r1 = r1 & r13
            r3 = 0
            if (r1 != 0) goto L7e
            boolean r1 = r12.O(r3)
            if (r1 == 0) goto L7b
            r1 = 131072(0x20000, float:1.83671E-40)
            goto L7d
        L7b:
            r1 = 65536(0x10000, float:9.1835E-41)
        L7d:
            r0 = r0 | r1
        L7e:
            r1 = 74899(0x12493, float:1.04956E-40)
            r1 = r1 & r0
            r4 = 74898(0x12492, float:1.04954E-40)
            if (r1 != r4) goto L93
            boolean r1 = r12.j()
            if (r1 != 0) goto L8e
            goto L93
        L8e:
            r12.I()
            goto L159
        L93:
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            r4 = 1
            r5 = 0
            if (r8 == 0) goto Ld7
            r6 = 884096034(0x34b23c22, float:3.3198836E-7)
            r12.z(r6)
            r6 = 5004770(0x4c5de2, float:7.013177E-39)
            r12.z(r6)
            r0 = r0 & 112(0x70, float:1.57E-43)
            if (r0 != r2) goto Lab
            r0 = r4
            goto Lac
        Lab:
            r0 = r5
        Lac:
            java.lang.Object r2 = r12.A()
            if (r0 != 0) goto Lb4
            if (r2 != r1) goto Lbd
        Lb4:
            U5.c r2 = new U5.c
            r0 = 1
            r2.<init>(r8, r0)
            r12.t(r2)
        Lbd:
            oi.l r2 = (p308oi.l) r2
            r12.Y(r5)
            i3.a r0 = new i3.a
            r0.<init>()
            r2.invoke(r0)
            i3.b r2 = new i3.b
            r2.<init>(r0)
            X2.s r0 = r9.d(r2)
            r12.Y(r5)
            goto Le1
        Ld7:
            r0 = 884190429(0x34b3acdd, float:3.3467123E-7)
            r12.z(r0)
            r12.Y(r5)
            r0 = r9
        Le1:
            r2 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r12.z(r2)
            java.lang.Object r2 = r12.A()
            if (r2 != r1) goto Lf2
            X2.C r2 = X2.C.f25502a
            r12.t(r2)
        Lf2:
            vi.g r2 = (p445vi.g) r2
            r12.Y(r5)
            oi.a r2 = (p308oi.a) r2
            r1 = -1115894518(0xffffffffbd7ccd0a, float:-0.061718978)
            r12.z(r1)
            r1 = 1886828752(0x7076b8d0, float:3.0542695E29)
            r12.z(r1)
            p.b r1 = r12.f86142a
            boolean r1 = r1 instanceof X2.C2700b
            if (r1 == 0) goto L16d
            r12.l()
            boolean r1 = r12.f86139S
            if (r1 == 0) goto L11b
            X2.t r1 = new X2.t
            r1.<init>(r2)
            r12.H(r1)
            goto L11e
        L11b:
            r12.r()
        L11e:
            X2.x r1 = new X2.x
            r2 = 0
            r6 = 0
            r1.<init>(r2, r6)
            p506z0.H1.c(r7, r1, r12)
            X2.y r1 = new X2.y
            r2 = 0
            r1.<init>(r2)
            p506z0.H1.c(r0, r1, r12)
            g3.m r0 = new g3.m
            r0.<init>(r10)
            Sb.d3 r1 = new Sb.d3
            r2 = 1
            r1.<init>(r2)
            p506z0.H1.c(r0, r1, r12)
            X2.z r0 = new X2.z
            r0.<init>()
            p506z0.H1.c(r11, r0, r12)
            X2.A r0 = new X2.A
            r1 = 0
            r0.<init>(r1)
            p506z0.H1.c(r3, r0, r12)
            r12.Y(r4)
            r12.Y(r5)
            r12.Y(r5)
        L159:
            z0.S0 r12 = r12.a0()
            if (r12 == 0) goto L16c
            X2.B r0 = new X2.B
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r12.f85921d = r0
        L16c:
            return
        L16d:
            Nj.K.g()
            throw r3
    }

    public static final boolean c(X2.n r3) {
            X2.s r3 = r3.f25523a
            X2.D$a r0 = X2.D.a.f25503a
            r1 = 0
            java.lang.Object r3 = r3.b(r1, r0)
            i3.b r3 = (p175i3.b) r3
            if (r3 == 0) goto L10
            i3.a r3 = r3.f59558a
            goto L11
        L10:
            r3 = r1
        L11:
            r0 = 0
            if (r3 == 0) goto L2a
            D1.b r2 = p175i3.c.f59559a
            java.util.LinkedHashMap r3 = r3.f59557a
            java.lang.Object r3 = r3.get(r2)
            if (r3 != 0) goto L1f
            r3 = r1
        L1f:
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L2a
            java.lang.Object r3 = r3.get(r0)
            r1 = r3
            java.lang.String r1 = (java.lang.String) r1
        L2a:
            if (r1 == 0) goto L34
            int r3 = r1.length()
            if (r3 != 0) goto L33
            goto L34
        L33:
            return r0
        L34:
            r3 = 1
            return r3
    }
}
