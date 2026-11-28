package p242la;

/* JADX INFO: renamed from: la.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5339g1 implements p308oi.q<S.InterfaceC2052c0, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p242la.U0 f63971a;

    public C5339g1(p242la.U0 r1) {
            r0 = this;
            r0.<init>()
            r0.f63971a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2052c0 r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r8 = this;
            r0 = 1
            S.c0 r9 = (S.InterfaceC2052c0) r9
            r5 = r10
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r11 = (java.lang.Number) r11
            int r10 = r11.intValue()
            java.lang.String r11 = "$this$FlowRow"
            kotlin.jvm.internal.l.g(r9, r11)
            r9 = r10 & 17
            r10 = 16
            if (r9 != r10) goto L23
            boolean r9 = r5.j()
            if (r9 != 0) goto L1e
            goto L23
        L1e:
            r5.I()
            goto Le7
        L23:
            la.U0 r8 = r8.f63971a
            java.util.List<java.lang.String> r8 = r8.f63758g
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L2d:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Le7
            java.lang.Object r9 = r8.next()
            java.lang.String r9 = (java.lang.String) r9
            O0.i$a r10 = O0.i.a.f14365a
            z0.E1 r11 = Rb.n.f17011f
            java.lang.Object r11 = r5.y(r11)
            bc.f r11 = (p036bc.f) r11
            a0.g r11 = r11.f35686k
            O0.i r11 = Kf.f.f(r10, r11)
            O0.e r1 = O0.c.a.f14339a
            r2 = 0
            m1.a0 r1 = S.C2076l.d(r1, r2)
            long r3 = r5.m()
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r5.q()
            O0.i r11 = O0.h.c(r11, r5)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r7 = r5.k()
            if (r7 == 0) goto Le2
            r5.G()
            boolean r7 = r5.g()
            if (r7 == 0) goto L7a
            r5.H(r6)
            goto L7d
        L7a:
            r5.r()
        L7d:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r6, r5)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r1, r5)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r1, r3)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r11, r1, r5)
            r11 = -186467233(0xfffffffff4e2bc5f, float:-1.437109E32)
            r5.P(r11)
            boolean r11 = r5.O(r9)
            java.lang.Object r1 = r5.A()
            if (r11 != 0) goto Lae
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r11) goto Lb6
        Lae:
            U5.p r1 = new U5.p
            r1.<init>(r9, r0)
            r5.t(r1)
        Lb6:
            oi.l r1 = (p308oi.l) r1
            r5.J()
            O0.i r1 = p447w1.v.b(r10, r2, r1)
            la.r0 r2 = new la.r0
            long r10 = p242la.G1.f63551a
            r2.<init>(r10)
            float r10 = p242la.F1.f63542a
            la.f1 r10 = new la.f1
            r10.<init>(r9)
            r9 = -1737696337(0xffffffff986cdbaf, float:-3.0613197E-24)
            H0.h r4 = H0.i.c(r9, r0, r10, r5)
            r3 = 0
            r6 = 1600896(0x186d80, float:2.243333E-39)
            r7 = 32
            Ub.r.a(r1, r2, r3, r4, r5, r6, r7)
            r5.u()
            goto L2d
        Le2:
            Nj.K.g()
            r8 = 0
            throw r8
        Le7:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
