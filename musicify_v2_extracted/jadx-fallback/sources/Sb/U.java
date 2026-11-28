package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class U {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O0.i f19836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Sb.V.a f19837b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f19838c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ V0.e0 f19839d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f19840e;

        public a(O0.i r1, Sb.V.a r2, java.lang.String r3, V0.e0 r4, java.lang.String r5) {
                r0 = this;
                r0.<init>()
                r0.f19836a = r1
                r0.f19837b = r2
                r0.f19838c = r3
                r0.f19839d = r4
                r0.f19840e = r5
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r9 = this;
                r4 = r10
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                r11 = 3
                r10 = r10 & r11
                r0 = 2
                if (r10 != r0) goto L19
                boolean r10 = r4.j()
                if (r10 != 0) goto L15
                goto L19
            L15:
                r4.I()
                goto L73
            L19:
                Sb.V$a r10 = r9.f19837b
                float r0 = r10.f19863a
                O0.i r1 = r9.f19836a
                O0.i r0 = S.C2062f1.a(r1, r0, r0)
                r1 = 0
                O0.i r11 = S.C2062f1.w(r0, r1, r11)
                float r0 = r10.f19866d
                a0.g r7 = p003a0.h.a(r0)
                r0 = 2131165319(0x7f070087, float:1.7944852E38)
                float r0 = E1.M.f(r4, r0)
                z0.E1 r1 = Rb.n.f17009d
                java.lang.Object r2 = r4.y(r1)
                bc.a r2 = (p036bc.a) r2
                long r2 = r2.f35643b0
                K.M r8 = Bd.c.b(r2, r0)
                java.lang.Object r0 = r4.y(r1)
                bc.a r0 = (p036bc.a) r0
                long r0 = r0.f35659q
                r5 = 0
                r6 = 14
                r2 = 0
                w0.N r2 = p446w0.O.a(r0, r2, r4, r5, r6)
                Sb.T r0 = new Sb.T
                V0.e0 r1 = r9.f19839d
                java.lang.String r3 = r9.f19838c
                java.lang.String r9 = r9.f19840e
                r0.<init>(r10, r3, r1, r9)
                r9 = 450121130(0x1ad44daa, float:8.780662E-23)
                r10 = 1
                H0.h r5 = H0.i.c(r9, r10, r0, r4)
                r3 = 0
                r1 = r7
                r7 = 196608(0x30000, float:2.75506E-40)
                r6 = r4
                r4 = r8
                r8 = 8
                r0 = r11
                p446w0.T.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            L73:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    public static final void a(O0.i r20, java.time.LocalDateTime r21, Sb.V.a r22, boolean r23, p506z0.InterfaceC6988n r24, int r25, int r26) {
            r5 = r25
            r0 = 1547786314(0x5c41584a, float:2.1768698E17)
            r1 = r24
            z0.q r0 = r1.i(r0)
            r1 = r26 & 1
            if (r1 == 0) goto L15
            r2 = r5 | 6
            r3 = r2
            r2 = r20
            goto L29
        L15:
            r2 = r5 & 6
            if (r2 != 0) goto L26
            r2 = r20
            boolean r3 = r0.O(r2)
            if (r3 == 0) goto L23
            r3 = 4
            goto L24
        L23:
            r3 = 2
        L24:
            r3 = r3 | r5
            goto L29
        L26:
            r2 = r20
            r3 = r5
        L29:
            r4 = r5 & 48
            if (r4 != 0) goto L3c
            r4 = r21
            boolean r7 = r0.C(r4)
            if (r7 == 0) goto L38
            r7 = 32
            goto L3a
        L38:
            r7 = 16
        L3a:
            r3 = r3 | r7
            goto L3e
        L3c:
            r4 = r21
        L3e:
            r7 = r5 & 384(0x180, float:5.38E-43)
            r10 = r22
            if (r7 != 0) goto L50
            boolean r7 = r0.C(r10)
            if (r7 == 0) goto L4d
            r7 = 256(0x100, float:3.59E-43)
            goto L4f
        L4d:
            r7 = 128(0x80, float:1.8E-43)
        L4f:
            r3 = r3 | r7
        L50:
            r7 = r5 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L69
            r7 = r26 & 8
            if (r7 != 0) goto L63
            r7 = r23
            boolean r8 = r0.c(r7)
            if (r8 == 0) goto L65
            r8 = 2048(0x800, float:2.87E-42)
            goto L67
        L63:
            r7 = r23
        L65:
            r8 = 1024(0x400, float:1.435E-42)
        L67:
            r3 = r3 | r8
            goto L6b
        L69:
            r7 = r23
        L6b:
            r8 = r3 & 1171(0x493, float:1.641E-42)
            r9 = 1170(0x492, float:1.64E-42)
            if (r8 != r9) goto L7f
            boolean r8 = r0.j()
            if (r8 != 0) goto L78
            goto L7f
        L78:
            r0.I()
            r1 = r2
        L7c:
            r4 = r7
            goto L11a
        L7f:
            r0.z0()
            r8 = r5 & 1
            if (r8 == 0) goto L98
            boolean r8 = r0.g0()
            if (r8 == 0) goto L8d
            goto L98
        L8d:
            r0.I()
            r1 = r26 & 8
            if (r1 == 0) goto L96
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L96:
            r9 = r2
            goto Lac
        L98:
            if (r1 == 0) goto L9d
            O0.i$a r1 = O0.i.a.f14365a
            goto L9e
        L9d:
            r1 = r2
        L9e:
            r2 = r26 & 8
            if (r2 == 0) goto Lab
            boolean r2 = B3.h.m(r0)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            r9 = r1
            r7 = r2
            goto Lac
        Lab:
            r9 = r1
        Lac:
            r0.Z()
            java.time.Month r1 = r4.getMonth()
            java.time.format.TextStyle r2 = java.time.format.TextStyle.SHORT_STANDALONE
            java.util.Locale r8 = java.util.Locale.getDefault()
            java.lang.String r11 = r1.getDisplayName(r2, r8)
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.text.NumberFormat r1 = java.text.NumberFormat.getInstance(r1)
            int r2 = r4.getDayOfMonth()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r13 = r1.format(r2)
            V0.e0 r12 = new V0.e0
            long r1 = V0.C2558y.f23304b
            r8 = 1036831949(0x3dcccccd, float:0.1)
            long r15 = V0.C2558y.b(r1, r8)
            r1 = 0
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r1 = (long) r1
            r8 = 1065353216(0x3f800000, float:1.0)
            int r8 = java.lang.Float.floatToRawIntBits(r8)
            r20 = r7
            r24 = 32
            long r6 = (long) r8
            long r1 = r1 << r24
            r17 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r17
            long r17 = r1 | r6
            r19 = 1082130432(0x40800000, float:4.0)
            r14 = r12
            r14.<init>(r15, r17, r19)
            Sb.U$a r8 = new Sb.U$a
            r8.<init>(r9, r10, r11, r12, r13)
            r1 = -1864433956(0xffffffff90defedc, float:-8.7956234E-29)
            r2 = 1
            H0.h r1 = H0.i.c(r1, r2, r8, r0)
            int r2 = r3 >> 9
            r2 = r2 & 14
            r2 = r2 | 48
            r3 = 0
            r7 = r20
            p036bc.e.b(r7, r1, r0, r2, r3)
            r1 = r9
            goto L7c
        L11a:
            z0.S0 r7 = r0.a0()
            if (r7 == 0) goto L12d
            Sb.S r0 = new Sb.S
            r2 = r21
            r3 = r22
            r6 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L12d:
            return
    }

    public static final void b(O0.i r12, Sb.V.a r13, java.time.LocalDateTime r14, p506z0.InterfaceC6988n r15, int r16) {
            r0 = 661966532(0x2774cec4, float:3.397389E-15)
            r2 = r15
            z0.q r6 = r15.i(r0)
            boolean r0 = r6.O(r12)
            if (r0 == 0) goto L10
            r0 = 4
            goto L11
        L10:
            r0 = 2
        L11:
            r0 = r16 | r0
            boolean r3 = r6.C(r13)
            if (r3 == 0) goto L1c
            r3 = 32
            goto L1e
        L1c:
            r3 = 16
        L1e:
            r0 = r0 | r3
            boolean r4 = r6.C(r14)
            if (r4 == 0) goto L28
            r4 = 256(0x100, float:3.59E-43)
            goto L2a
        L28:
            r4 = 128(0x80, float:1.8E-43)
        L2a:
            r0 = r0 | r4
            r4 = r0 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r4 != r5) goto L3c
            boolean r4 = r6.j()
            if (r4 != 0) goto L38
            goto L3c
        L38:
            r6.I()
            goto La2
        L3c:
            O0.e r4 = O0.c.a.f14339a
            r5 = 0
            m1.a0 r5 = S.C2076l.d(r4, r5)
            long r7 = r6.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r6.T()
            O0.i r9 = O0.h.c(r12, r6)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r6.G()
            boolean r11 = r6.f86139S
            if (r11 == 0) goto L63
            r6.H(r10)
            goto L66
        L63:
            r6.r()
        L66:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r10, r6)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r5, r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r5, r7)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r5, r6)
            S.q r5 = S.C2086q.f18836a
            O0.i$a r7 = O0.i.a.f14365a
            O0.i r4 = r5.a(r7, r4)
            int r5 = r0 >> 3
            r5 = r5 & 112(0x70, float:1.57E-43)
            int r0 = r0 << 3
            r0 = r0 & 896(0x380, float:1.256E-42)
            r7 = r5 | r0
            r8 = 8
            r5 = 0
            r3 = r14
            r2 = r4
            r4 = r13
            a(r2, r3, r4, r5, r6, r7, r8)
            r0 = 1
            r6.Y(r0)
        La2:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto Lb5
            Ba.p r0 = new Ba.p
            r5 = 1
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r16
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        Lb5:
            return
    }
}
