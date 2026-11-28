package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class L1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f19611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f19612b;

    public L1(float r1, H0.h r2) {
            r0 = this;
            r0.<init>()
            r0.f19611a = r1
            r0.f19612b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            r10 = r10 & 3
            r0 = 2
            if (r10 != r0) goto L19
            boolean r10 = r9.j()
            if (r10 != 0) goto L14
            goto L19
        L14:
            r9.I()
            goto Lf9
        L19:
            r10 = 1056591781(0x3efa4fa5, float:0.4888889)
            float r0 = r8.f19611a
            float r10 = r10 * r0
            g8.a r1 = new g8.a
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            long r2 = O1.q.p(r2, r10)
            r4 = 2131296299(0x7f09002b, float:1.821051E38)
            r5 = 24
            r6 = 0
            r1.<init>(r2, r4, r5, r6)
            z1.X r10 = r1.d(r9)
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r2 = r9.y(r1)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35628O
            V0.y r4 = new V0.y
            r4.<init>(r2)
            java.lang.Object r1 = r9.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r1 = r1.f35627N
            V0.y r3 = new V0.y
            r3.<init>(r1)
            V0.y[] r1 = new V0.C2558y[]{r4, r3}
            java.util.List r1 = p042bi.o.t(r1)
            O0.i$a r2 = O0.i.a.f14365a
            O0.i r0 = S.C2062f1.n(r2, r0)
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            O0.i r0 = S.J0.a(r0, r2, r3)
            a0.g r2 = p003a0.h.f28635a
            O0.i r0 = Kf.f.f(r0, r2)
            long r4 = V0.C2558y.f23310h
            V0.a0$a r2 = V0.a0.f23213a
            O0.i r0 = K.C1565w.b(r0, r4, r2)
            r2 = 1400802194(0x537e8b92, float:1.0932633E12)
            r9.P(r2)
            boolean r2 = r9.O(r1)
            java.lang.Object r4 = r9.A()
            if (r2 != 0) goto L8b
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r2) goto L94
        L8b:
            Sb.J1 r4 = new Sb.J1
            r2 = 0
            r4.<init>(r1, r2)
            r9.t(r4)
        L94:
            oi.l r4 = (p308oi.l) r4
            r9.J()
            O0.i r0 = S0.l.b(r0, r4)
            O0.e r1 = O0.c.a.f14343e
            m1.a0 r1 = S.C2076l.d(r1, r3)
            long r4 = r9.m()
            int r2 = java.lang.Long.hashCode(r4)
            z0.J0 r4 = r9.q()
            O0.i r0 = O0.h.c(r0, r9)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r6 = r9.k()
            if (r6 == 0) goto Lfc
            r9.G()
            boolean r6 = r9.g()
            if (r6 == 0) goto Lcd
            r9.H(r5)
            goto Ld0
        Lcd:
            r9.r()
        Ld0:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r5, r9)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r1, r9)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r9)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            H0.h r8 = r8.f19612b
            r8.invoke(r10, r9, r0)
            r9.u()
        Lf9:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lfc:
            Nj.K.g()
            r8 = 0
            throw r8
    }
}
