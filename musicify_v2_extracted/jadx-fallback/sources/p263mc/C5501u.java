package p263mc;

/* JADX INFO: renamed from: mc.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5501u implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p263mc.AbstractC5502v f65420a;

    public C5501u(p263mc.AbstractC5502v r1) {
            r0 = this;
            r0.<init>()
            r0.f65420a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r9 = r9 & 3
            r10 = 2
            if (r9 != r10) goto L1a
            boolean r9 = r5.j()
            if (r9 != 0) goto L15
            goto L1a
        L15:
            r5.I()
            goto La4
        L1a:
            O0.i$a r9 = O0.i.a.f14365a
            O0.e r10 = O0.c.a.f14339a
            r0 = 0
            m1.a0 r10 = S.C2076l.d(r10, r0)
            long r1 = r5.m()
            int r1 = java.lang.Long.hashCode(r1)
            z0.J0 r2 = r5.q()
            O0.i r9 = O0.h.c(r9, r5)
            o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
            r3.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r4 = r5.k()
            if (r4 == 0) goto La7
            r5.G()
            boolean r4 = r5.g()
            if (r4 == 0) goto L4d
            r5.H(r3)
            goto L50
        L4d:
            r5.r()
        L50:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r10, r3, r5)
            o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r10, r5)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r10, r1)
            o1.g$a$a r10 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r10)
            o1.g$a$d r10 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r10, r5)
            mc.v r8 = r8.f65420a
            r8.PageContent(r5, r0)
            Ba.C r0 = Ba.C.f988a
            r9 = 357027245(0x1547cdad, float:4.034998E-26)
            r5.P(r9)
            boolean r9 = r5.O(r8)
            java.lang.Object r10 = r5.A()
            if (r9 != 0) goto L88
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r9) goto L92
        L88:
            K.L0 r10 = new K.L0
            r9 = 8
            r10.<init>(r8, r9)
            r5.t(r10)
        L92:
            r4 = r10
            oi.a r4 = (p308oi.a) r4
            r5.J()
            r6 = 24576(0x6000, float:3.4438E-41)
            r7 = 7
            r1 = 0
            r2 = 0
            r3 = 0
            r0.a(r1, r2, r3, r4, r5, r6, r7)
            r5.u()
        La4:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        La7:
            Nj.K.g()
            r8 = 0
            throw r8
    }
}
