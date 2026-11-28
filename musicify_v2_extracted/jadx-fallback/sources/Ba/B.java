package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<Ba.C.d> f985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f987c;

    public B(java.util.List r1, p308oi.a r2, p506z0.InterfaceC7000t0 r3) {
            r0 = this;
            r0.<init>()
            r0.f985a = r1
            r0.f986b = r2
            r0.f987c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2050b1 r20, p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
            r19 = this;
            r0 = r19
            r1 = 0
            r2 = r20
            S.b1 r2 = (S.InterfaceC2050b1) r2
            r7 = r21
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            r3 = r22
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "$this$remember"
            kotlin.jvm.internal.l.g(r2, r4)
            r2 = r3 & 17
            r3 = 16
            if (r2 != r3) goto L2a
            boolean r2 = r7.j()
            if (r2 != 0) goto L25
            goto L2a
        L25:
            r7.I()
            goto L16b
        L2a:
            O0.i$a r2 = O0.i.a.f14365a
            S.e$l r3 = S.C2057e.f18733c
            O0.e$a r4 = O0.c.a.f14350m
            S.z r3 = S.C2099x.a(r3, r4, r7, r1)
            long r4 = r7.m()
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r7.q()
            O0.i r6 = O0.h.c(r2, r7)
            o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
            r8.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r9 = r7.k()
            if (r9 == 0) goto L16e
            r7.G()
            boolean r9 = r7.g()
            if (r9 == 0) goto L5e
            r7.H(r8)
            goto L61
        L5e:
            r7.r()
        L61:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r8, r7)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r7)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r3, r7)
            r3 = 1902951421(0x716cbbfd, float:1.1722516E30)
            r7.P(r3)
            java.lang.Object r3 = r7.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r9) goto L95
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            z0.C0 r3 = C4.f.h(r3)
            r7.t(r3)
        L95:
            r10 = r3
            z0.t0 r10 = (p506z0.InterfaceC7000t0) r10
            r7.J()
            Ba.C r3 = Ba.C.f988a
            Ba.j0 r4 = Ba.j0.f1143a
            z0.E1 r4 = Rb.n.f17008c
            java.lang.Object r5 = r7.y(r4)
            bc.l r5 = (p036bc.l) r5
            float r5 = r5.f35834t
            O0.i r2 = S.C2062f1.n(r2, r5)
            z0.t0 r11 = r0.f987c
            java.lang.Object r5 = r11.getValue()
            Ba.l0 r5 = (Ba.l0) r5
            O0.i r2 = Ba.j0.d(r2, r5)
            java.lang.Object r4 = r7.y(r4)
            bc.l r4 = (p036bc.l) r4
            float r4 = r4.f35835u
            S.T0 r5 = new S.T0
            r5.<init>(r4, r4, r4, r4)
            r4 = 1902967107(0x716cf943, float:1.1734368E30)
            r7.P(r4)
            java.lang.Object r4 = r7.A()
            if (r4 != r9) goto Lda
            Ba.z r4 = new Ba.z
            r4.<init>(r10, r1)
            r7.t(r4)
        Lda:
            r6 = r4
            oi.a r6 = (p308oi.a) r6
            r7.J()
            r8 = 3456(0xd80, float:4.843E-42)
            r4 = r2
            r3.g(r4, r5, r6, r7, r8)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r2 = 1902974551(0x716d1657, float:1.1739993E30)
            r7.P(r2)
            java.util.List<Ba.C$d> r2 = r0.f985a
            if (r2 != 0) goto Lf6
            goto L130
        Lf6:
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        Lfc:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L130
            java.lang.Object r3 = r2.next()
            Ba.C$d r3 = (Ba.C.d) r3
            r4 = 621123993(0x25059999, float:1.1587952E-16)
            r7.P(r4)
            boolean r4 = r7.O(r3)
            java.lang.Object r5 = r7.A()
            if (r4 != 0) goto L11a
            if (r5 != r9) goto L122
        L11a:
            Ba.A r5 = new Ba.A
            r5.<init>(r3, r1)
            r7.t(r5)
        L122:
            oi.a r5 = (p308oi.a) r5
            r7.J()
            z0.S r4 = p506z0.V.f85954a
            r7.D(r5)
            r6.add(r3)
            goto Lfc
        L130:
            r7.J()
            r1 = 1902984662(0x716d3dd6, float:1.17476324E30)
            r7.P(r1)
            oi.a<kotlin.Unit> r0 = r0.f986b
            if (r0 == 0) goto L156
            Ba.C$d r12 = new Ba.C$d
            r1 = 2132018938(0x7f1406fa, float:1.9676197E38)
            java.lang.String r13 = O1.q.s(r7, r1)
            r14 = 2131232235(0x7f0805eb, float:1.8080574E38)
            r18 = 12
            r15 = 0
            r16 = 0
            r17 = r0
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r6.add(r12)
        L156:
            r7.J()
            Ba.C r3 = Ba.C.f988a
            java.lang.Object r0 = r11.getValue()
            r5 = r0
            Ba.l0 r5 = (Ba.l0) r5
            r8 = 3078(0xc06, float:4.313E-42)
            r4 = r10
            r3.h(r4, r5, r6, r7, r8)
            r7.u()
        L16b:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L16e:
            Nj.K.g()
            r0 = 0
            throw r0
    }
}
