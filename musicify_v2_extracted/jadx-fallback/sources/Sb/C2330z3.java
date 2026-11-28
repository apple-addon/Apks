package Sb;

/* JADX INFO: renamed from: Sb.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2330z3 {

    /* JADX INFO: renamed from: Sb.z3$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20607a = null;

        static {
                Sb.A3[] r0 = Sb.A3.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Sb.A3 r1 = Sb.A3.PopularityIcon     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Sb.A3 r1 = Sb.A3.FavoriteIcon     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Sb.A3 r1 = Sb.A3.None     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Sb.C2330z3.a.f20607a = r0
                return
        }
    }

    public static final void a(O0.i r9, long r10, p506z0.InterfaceC6988n r12, int r13) {
            r0 = 1470572494(0x57a727ce, float:3.675788E14)
            z0.q r6 = r12.i(r0)
            r12 = r13 & 6
            if (r12 != 0) goto L16
            boolean r12 = r6.O(r9)
            if (r12 == 0) goto L13
            r12 = 4
            goto L14
        L13:
            r12 = 2
        L14:
            r12 = r12 | r13
            goto L17
        L16:
            r12 = r13
        L17:
            r0 = r13 & 48
            if (r0 != 0) goto L27
            boolean r0 = r6.f(r10)
            if (r0 == 0) goto L24
            r0 = 32
            goto L26
        L24:
            r0 = 16
        L26:
            r12 = r12 | r0
        L27:
            r0 = r12 & 19
            r1 = 18
            if (r0 != r1) goto L3a
            boolean r0 = r6.j()
            if (r0 != 0) goto L34
            goto L3a
        L34:
            r6.I()
            r3 = r9
            r4 = r10
            goto L54
        L3a:
            r0 = 2131232384(0x7f080680, float:1.8080876E38)
            r1 = 54
            b1.d r1 = p411u1.f.b(r0, r6, r1)
            int r12 = r12 << 6
            r0 = r12 & 896(0x380, float:1.256E-42)
            r0 = r0 | 48
            r12 = r12 & 7168(0x1c00, float:1.0045E-41)
            r7 = r0 | r12
            r8 = 0
            r2 = 0
            r3 = r9
            r4 = r10
            p446w0.R1.c(r1, r2, r3, r4, r6, r7, r8)
        L54:
            z0.S0 r9 = r6.a0()
            if (r9 == 0) goto L61
            Sb.y3 r10 = new Sb.y3
            r10.<init>(r3, r4, r13)
            r9.f85921d = r10
        L61:
            return
    }

    public static final void b(O0.i r9, long r10, p506z0.InterfaceC6988n r12, int r13) {
            r0 = -646469785(0xffffffffd977a767, float:-4.3567738E15)
            z0.q r6 = r12.i(r0)
            r12 = r13 & 6
            if (r12 != 0) goto L16
            boolean r12 = r6.O(r9)
            if (r12 == 0) goto L13
            r12 = 4
            goto L14
        L13:
            r12 = 2
        L14:
            r12 = r12 | r13
            goto L17
        L16:
            r12 = r13
        L17:
            r0 = r13 & 48
            if (r0 != 0) goto L27
            boolean r0 = r6.f(r10)
            if (r0 == 0) goto L24
            r0 = 32
            goto L26
        L24:
            r0 = 16
        L26:
            r12 = r12 | r0
        L27:
            r0 = r12 & 19
            r1 = 18
            if (r0 != r1) goto L3a
            boolean r0 = r6.j()
            if (r0 != 0) goto L34
            goto L3a
        L34:
            r6.I()
            r3 = r9
            r4 = r10
            goto L54
        L3a:
            r0 = 2131232322(0x7f080642, float:1.808075E38)
            r1 = 54
            b1.d r1 = p411u1.f.b(r0, r6, r1)
            int r12 = r12 << 6
            r0 = r12 & 896(0x380, float:1.256E-42)
            r0 = r0 | 48
            r12 = r12 & 7168(0x1c00, float:1.0045E-41)
            r7 = r0 | r12
            r8 = 0
            r2 = 0
            r3 = r9
            r4 = r10
            p446w0.R1.c(r1, r2, r3, r4, r6, r7, r8)
        L54:
            z0.S0 r9 = r6.a0()
            if (r9 == 0) goto L61
            Sb.x3 r10 = new Sb.x3
            r10.<init>(r3, r4, r13)
            r9.f85921d = r10
        L61:
            return
    }

    public static final void c(O0.i r16, O0.i r17, Sb.A3 r18, long r19, long r21, p506z0.InterfaceC6988n r23, int r24, int r25) {
            r3 = r18
            java.lang.String r0 = "spacerIcon"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = -783972353(0xffffffffd14587ff, float:-5.3024387E10)
            r1 = r23
            z0.q r0 = r1.i(r0)
            r1 = r25 & 1
            r2 = 2
            if (r1 == 0) goto L1b
            r4 = r24 | 6
            r5 = r4
            r4 = r16
            goto L28
        L1b:
            r4 = r16
            boolean r5 = r0.O(r4)
            if (r5 == 0) goto L25
            r5 = 4
            goto L26
        L25:
            r5 = r2
        L26:
            r5 = r24 | r5
        L28:
            r5 = r5 | 48
            boolean r6 = r0.O(r3)
            if (r6 == 0) goto L33
            r6 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r6 = 128(0x80, float:1.8E-43)
        L35:
            r5 = r5 | r6
            r6 = r25 & 8
            if (r6 != 0) goto L45
            r6 = r19
            boolean r8 = r0.f(r6)
            if (r8 == 0) goto L47
            r8 = 2048(0x800, float:2.87E-42)
            goto L49
        L45:
            r6 = r19
        L47:
            r8 = 1024(0x400, float:1.435E-42)
        L49:
            r5 = r5 | r8
            r8 = r25 & 16
            if (r8 != 0) goto L59
            r8 = r21
            boolean r10 = r0.f(r8)
            if (r10 == 0) goto L5b
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L5d
        L59:
            r8 = r21
        L5b:
            r10 = 8192(0x2000, float:1.148E-41)
        L5d:
            r5 = r5 | r10
            r10 = r5 & 9363(0x2493, float:1.312E-41)
            r11 = 9362(0x2492, float:1.3119E-41)
            if (r10 != r11) goto L75
            boolean r10 = r0.j()
            if (r10 != 0) goto L6b
            goto L75
        L6b:
            r0.I()
            r2 = r17
        L70:
            r1 = r4
            r4 = r6
            r6 = r8
            goto L154
        L75:
            r0.z0()
            r10 = r24 & 1
            r11 = -57345(0xffffffffffff1fff, float:NaN)
            if (r10 == 0) goto L97
            boolean r10 = r0.g0()
            if (r10 == 0) goto L86
            goto L97
        L86:
            r0.I()
            r1 = r25 & 8
            if (r1 == 0) goto L8f
            r5 = r5 & (-7169(0xffffffffffffe3ff, float:NaN))
        L8f:
            r1 = r25 & 16
            if (r1 == 0) goto L94
            r5 = r5 & r11
        L94:
            r1 = r17
            goto Lbb
        L97:
            O0.i$a r10 = O0.i.a.f14365a
            if (r1 == 0) goto L9c
            r4 = r10
        L9c:
            float r1 = Sb.C2302v3.f20511a
            O0.i r1 = S.C2062f1.n(r10, r1)
            r10 = r25 & 8
            if (r10 == 0) goto Lac
            long r6 = Rb.C1872a.e(r0)
            r5 = r5 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lac:
            r10 = r25 & 16
            if (r10 == 0) goto Lbb
            z0.E1 r8 = Rb.n.f17009d
            java.lang.Object r8 = r0.y(r8)
            bc.a r8 = (p036bc.a) r8
            long r8 = r8.f35623J
            r5 = r5 & r11
        Lbb:
            r0.Z()
            O0.e r10 = O0.c.a.f14343e
            r11 = 0
            m1.a0 r10 = S.C2076l.d(r10, r11)
            long r12 = r0.f86140T
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r0.T()
            O0.i r14 = O0.h.c(r4, r0)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            boolean r11 = r0.f86139S
            if (r11 == 0) goto Le5
            r0.H(r15)
            goto Le8
        Le5:
            r0.r()
        Le8:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r10, r11, r0)
            o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r13, r10, r0)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r12)
            o1.g$a$b r11 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r0, r10, r11)
            o1.g$a$a r10 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r0, r10)
            o1.g$a$d r10 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r14, r10, r0)
            int[] r10 = Sb.C2330z3.a.f20607a
            int r11 = r3.ordinal()
            r10 = r10[r11]
            r11 = 6
            r12 = 1
            if (r10 == r12) goto L13c
            if (r10 == r2) goto L12a
            r2 = 3
            if (r10 != r2) goto L121
            r2 = 1876917782(0x6fdf7e16, float:1.3833517E29)
            r0.P(r2)
            r2 = 0
            r0.Y(r2)
            goto L14e
        L121:
            r2 = 0
            r1 = 1307457629(0x4dee385d, float:4.995839E8)
            ai.n r0 = J3.A.a(r1, r0, r2)
            throw r0
        L12a:
            r2 = 0
            r10 = 1876730852(0x6fdca3e4, float:1.3656967E29)
            r0.P(r10)
            int r5 = r5 >> r11
            r5 = r5 & 112(0x70, float:1.57E-43)
            r5 = r5 | r11
            a(r1, r6, r0, r5)
            r0.Y(r2)
            goto L14e
        L13c:
            r2 = 0
            r10 = 1876531584(0x6fd99980, float:1.3468763E29)
            r0.P(r10)
            int r5 = r5 >> 9
            r5 = r5 & 112(0x70, float:1.57E-43)
            r5 = r5 | r11
            b(r1, r8, r0, r5)
            r0.Y(r2)
        L14e:
            r0.Y(r12)
            r2 = r1
            goto L70
        L154:
            z0.S0 r10 = r0.a0()
            if (r10 == 0) goto L165
            Sb.w3 r0 = new Sb.w3
            r8 = r24
            r9 = r25
            r0.<init>(r1, r2, r3, r4, r6, r8, r9)
            r10.f85921d = r0
        L165:
            return
    }

    public static final Sb.A3 d(boolean r0, boolean r1) {
            if (r0 != 0) goto L7
            if (r1 != 0) goto L7
            Sb.A3 r0 = Sb.A3.None
            return r0
        L7:
            if (r1 == 0) goto Lc
            Sb.A3 r0 = Sb.A3.FavoriteIcon
            return r0
        Lc:
            Sb.A3 r0 = Sb.A3.PopularityIcon
            return r0
    }
}
