package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M4 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f19639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Boolean, kotlin.Unit> f19640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f19641c;

    public M4(p308oi.l r1, boolean r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f19639a = r2
            r0.f19640b = r1
            r0.f19641c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
            r13 = this;
            r5 = r14
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r15 = (java.lang.Number) r15
            int r14 = r15.intValue()
            r14 = r14 & 3
            r15 = 2
            if (r14 != r15) goto L1a
            boolean r14 = r5.j()
            if (r14 != 0) goto L15
            goto L1a
        L15:
            r5.I()
            goto L111
        L1a:
            O0.i$a r6 = O0.i.a.f14365a
            r14 = 2131166477(0x7f07050d, float:1.79472E38)
            float r7 = E1.M.f(r5, r14)
            r8 = 0
            r11 = 14
            r9 = 0
            r10 = 0
            O0.i r14 = S.O0.j(r6, r7, r8, r9, r10, r11)
            r15 = 53369662(0x32e5b3e, float:5.1238745E-37)
            r5.P(r15)
            java.lang.Object r15 = r5.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r15 != r12) goto L43
            O.d r15 = new O.d
            r0 = 3
            r15.<init>(r0)
            r5.t(r15)
        L43:
            oi.l r15 = (p308oi.l) r15
            r5.J()
            r0 = 0
            O0.i r14 = p447w1.v.b(r14, r0, r15)
            O0.e r15 = O0.c.a.f14339a
            m1.a0 r15 = S.C2076l.d(r15, r0)
            long r1 = r5.m()
            int r1 = java.lang.Long.hashCode(r1)
            z0.J0 r2 = r5.q()
            O0.i r14 = O0.h.c(r14, r5)
            o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
            r3.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r4 = r5.k()
            if (r4 == 0) goto L114
            r5.G()
            boolean r4 = r5.g()
            if (r4 == 0) goto L7d
            r5.H(r3)
            goto L80
        L7d:
            r5.r()
        L80:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r15, r3, r5)
            o1.g$a$e r15 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r15, r5)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r1)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r15, r1)
            o1.g$a$a r15 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r15)
            o1.g$a$d r15 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r14, r15, r5)
            java.lang.String r14 = "preference_switch"
            O0.i r14 = com.apple.android.music.utils.ExtensionsKt.b(r6, r14, r5)
            r15 = 961475643(0x394ef43b, float:1.9736674E-4)
            r5.P(r15)
            java.lang.Object r15 = r5.A()
            if (r15 != r12) goto Lb8
            K.D r15 = new K.D
            r1 = 2
            r15.<init>(r1)
            r5.t(r15)
        Lb8:
            oi.l r15 = (p308oi.l) r15
            r5.J()
            O0.i r14 = p447w1.v.b(r14, r0, r15)
            long r0 = V0.C2558y.f23307e
            z0.E1 r15 = Rb.n.f17009d
            java.lang.Object r2 = r5.y(r15)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35623J
            java.lang.Object r15 = r5.y(r15)
            bc.a r15 = (p036bc.a) r15
            long r6 = r15.w
            long r8 = V0.C2558y.f23310h
            r11 = 65420(0xff8c, float:9.1673E-41)
            r10 = r5
            r4 = r0
            w0.p5 r4 = p446w0.C6483q5.a(r0, r2, r4, r6, r8, r10, r11)
            r15 = 961480109(0x394f05ad, float:1.9743173E-4)
            r10.P(r15)
            oi.l<java.lang.Boolean, kotlin.Unit> r15 = r13.f19640b
            boolean r0 = r10.O(r15)
            java.lang.Object r1 = r10.A()
            if (r0 != 0) goto Lf4
            if (r1 != r12) goto Lfd
        Lf4:
            K.F r1 = new K.F
            r0 = 1
            r1.<init>(r15, r0)
            r10.t(r1)
        Lfd:
            oi.l r1 = (p308oi.l) r1
            r10.J()
            r6 = 0
            r7 = 72
            boolean r0 = r13.f19639a
            boolean r3 = r13.f19641c
            r2 = r14
            r5 = r10
            p446w0.C6503t5.a(r0, r1, r2, r3, r4, r5, r6, r7)
            r10.u()
        L111:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L114:
            Nj.K.g()
            r13 = 0
            throw r13
    }
}
