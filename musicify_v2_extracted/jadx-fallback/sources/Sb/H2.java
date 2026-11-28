package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class H2 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.InterfaceC2052c0, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List<A7.b> f19537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<A7.b, kotlin.Unit> f19538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f19539c;

        public a(java.util.List<A7.b> r1, p308oi.l<? super A7.b, kotlin.Unit> r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.f19537a = r1
                r0.f19538b = r2
                r0.f19539c = r3
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.InterfaceC2052c0 r29, p506z0.InterfaceC6988n r30, java.lang.Integer r31) {
                r28 = this;
                r0 = r28
                r1 = 1
                r2 = r29
                S.c0 r2 = (S.InterfaceC2052c0) r2
                r8 = r30
                z0.n r8 = (p506z0.InterfaceC6988n) r8
                r3 = r31
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                java.lang.String r4 = "$this$FlowRow"
                kotlin.jvm.internal.l.g(r2, r4)
                r2 = r3 & 17
                r3 = 16
                if (r2 != r3) goto L2a
                boolean r2 = r8.j()
                if (r2 != 0) goto L25
                goto L2a
            L25:
                r8.I()
                goto L154
            L2a:
                java.util.List<A7.b> r2 = r0.f19537a
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
            L32:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L154
                java.lang.Object r3 = r2.next()
                A7.b r3 = (A7.b) r3
                java.lang.String r4 = r3.f353a
                r5 = -1598075873(0xffffffffa0bf4c1f, float:-3.2407031E-19)
                r8.F(r5, r4)
                O0.i$a r4 = O0.i.a.f14365a
                r5 = -1598072430(0xffffffffa0bf5992, float:-3.241593E-19)
                r8.P(r5)
                java.lang.Object r5 = r8.A()
                z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
                if (r5 != r6) goto L5e
                K.D r5 = new K.D
                r5.<init>(r1)
                r8.t(r5)
            L5e:
                oi.l r5 = (p308oi.l) r5
                r8.J()
                O0.i r9 = p447w1.v.b(r4, r1, r5)
                r4 = -1598071185(0xffffffffa0bf5e6f, float:-3.241915E-19)
                r8.P(r4)
                oi.l<A7.b, kotlin.Unit> r4 = r0.f19538b
                boolean r5 = r8.O(r4)
                boolean r7 = r8.O(r3)
                r5 = r5 | r7
                java.lang.Object r7 = r8.A()
                if (r5 != 0) goto L80
                if (r7 != r6) goto L89
            L80:
                Sb.G2 r7 = new Sb.G2
                r5 = 0
                r7.<init>(r4, r5, r3)
                r8.t(r7)
            L89:
                r13 = r7
                oi.a r13 = (p308oi.a) r13
                r8.J()
                r11 = 0
                r14 = 15
                r10 = 0
                r12 = 0
                O0.i r15 = K.U.c(r9, r10, r11, r12, r13, r14)
                float r18 = Sb.D2.f19402b
                r16 = 0
                r20 = 11
                r17 = 0
                r19 = 0
                O0.i r4 = S.O0.j(r15, r16, r17, r18, r19, r20)
                O0.e$b r5 = O0.c.a.f14349k
                S.e$k r6 = S.C2057e.f18731a
                float r6 = Sb.D2.f19403c
                S.e$j r6 = S.C2057e.g(r6)
                r7 = 54
                S.a1 r5 = S.Y0.a(r6, r5, r8, r7)
                long r6 = r8.m()
                int r6 = java.lang.Long.hashCode(r6)
                z0.J0 r7 = r8.q()
                O0.i r4 = O0.h.c(r4, r8)
                o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
                r9.getClass()
                o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r10 = r8.k()
                if (r10 == 0) goto L14f
                r8.G()
                boolean r10 = r8.g()
                if (r10 == 0) goto Le0
                r8.H(r9)
                goto Le3
            Le0:
                r8.r()
            Le3:
                o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r5, r9, r8)
                o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r7, r5, r8)
                java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
                o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r8, r5, r6)
                o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r8, r5)
                o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r4, r5, r8)
                z0.E1 r4 = Rb.n.f17010e
                java.lang.Object r4 = r8.y(r4)
                bc.g r4 = (p036bc.g) r4
                g8.a r4 = r4.f35716t
                z1.X r23 = r4.d(r8)
                java.lang.String r3 = r3.f354b
                r26 = 0
                r27 = 131066(0x1fffa, float:1.83663E-40)
                r4 = 0
                long r5 = r0.f19539c
                r24 = r8
                r7 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r14 = 0
                r15 = 0
                r16 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r22 = 0
                r25 = 0
                p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
                r8 = r24
                r3 = 2131231968(0x7f0804e0, float:1.8080032E38)
                r4 = 6
                Z0.c r3 = p411u1.c.a(r3, r8, r4)
                r9 = 56
                r10 = 4
                r4 = 0
                r6 = r5
                r5 = 0
                p446w0.R1.b(r3, r4, r5, r6, r8, r9, r10)
                r24.u()
                r24.M()
                goto L32
            L14f:
                Nj.K.g()
                r0 = 0
                throw r0
            L154:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final void a(java.util.List<A7.b> r25, long r26, p308oi.l<? super A7.b, kotlin.Unit> r28, p506z0.InterfaceC6988n r29, int r30) {
            r1 = r25
            r2 = r26
            r4 = r28
            java.lang.String r0 = "onRecordLabelClicked"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 1378763498(0x522e42ea, float:1.8711174E11)
            r5 = r29
            z0.q r8 = r5.i(r0)
            boolean r0 = r8.C(r1)
            if (r0 == 0) goto L1c
            r0 = 4
            goto L1d
        L1c:
            r0 = 2
        L1d:
            r0 = r30 | r0
            boolean r5 = r8.f(r2)
            if (r5 == 0) goto L28
            r5 = 32
            goto L2a
        L28:
            r5 = 16
        L2a:
            r0 = r0 | r5
            boolean r5 = r8.C(r4)
            if (r5 == 0) goto L34
            r5 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r5 = 128(0x80, float:1.8E-43)
        L36:
            r0 = r0 | r5
            r5 = r0 & 147(0x93, float:2.06E-43)
            r6 = 146(0x92, float:2.05E-43)
            if (r5 != r6) goto L4e
            boolean r5 = r8.j()
            if (r5 != 0) goto L44
            goto L4e
        L44:
            r8.I()
            r13 = r1
            r11 = r2
            r14 = r4
            r21 = r8
            goto Ldb
        L4e:
            boolean r5 = r1.isEmpty()
            if (r5 == 0) goto L64
            z0.S0 r6 = r8.a0()
            if (r6 == 0) goto Led
            Sb.E2 r0 = new Sb.E2
            r5 = r30
            r0.<init>(r1, r2, r4, r5)
            r6.f85921d = r0
            return
        L64:
            O0.i$a r1 = O0.i.a.f14365a
            float r5 = Sb.D2.f19401a
            r3 = 0
            r4 = 0
            r2 = 0
            r6 = 7
            O0.i r1 = S.O0.j(r1, r2, r3, r4, r5, r6)
            int r2 = r25.size()
            z0.J r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r3 = r8.y(r3)
            android.content.res.Resources r3 = (android.content.res.Resources) r3
            r4 = 2131886116(0x7f120024, float:1.9406802E38)
            java.lang.String r2 = r3.getQuantityString(r4, r2)
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r8.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35690C
            z1.X r20 = r3.d(r8)
            int r0 = r0 << 3
            r0 = r0 & 896(0x380, float:1.256E-42)
            r22 = r0 | 48
            r18 = 0
            r19 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r21 = r8
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r23 = 0
            r24 = 131064(0x1fff8, float:1.8366E-40)
            r0 = r2
            r2 = r26
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r11 = r2
            r8 = r21
            S.e$k r2 = S.C2057e.f18731a
            Sb.H2$a r0 = new Sb.H2$a
            r13 = r25
            r14 = r28
            r0.<init>(r13, r14, r11)
            r1 = -188196251(0xfffffffff4c85a65, float:-1.2698887E32)
            r3 = 1
            H0.h r7 = H0.i.c(r1, r3, r0, r8)
            r5 = 0
            r6 = 0
            r1 = 0
            r3 = 0
            r4 = 0
            r9 = 1572912(0x180030, float:2.204119E-39)
            r10 = 61
            S.S.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        Ldb:
            z0.S0 r6 = r21.a0()
            if (r6 == 0) goto Led
            Sb.F2 r0 = new Sb.F2
            r5 = r30
            r2 = r11
            r1 = r13
            r4 = r14
            r0.<init>(r1, r2, r4, r5)
            r6.f85921d = r0
        Led:
            return
    }
}
