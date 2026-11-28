package p383sc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<p383sc.k> f75600a;

    public b(java.util.List<p383sc.k> r1) {
            r0 = this;
            r0.<init>()
            r0.f75600a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r12, java.lang.Integer r13) {
            r11 = this;
            r4 = r12
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r13 = (java.lang.Number) r13
            int r12 = r13.intValue()
            r12 = r12 & 3
            r13 = 2
            if (r12 != r13) goto L1a
            boolean r12 = r4.j()
            if (r12 != 0) goto L15
            goto L1a
        L15:
            r4.I()
            goto Laa
        L1a:
            O0.i$a r5 = O0.i.a.f14365a
            float r12 = p302oc.b.f67341j
            float r13 = p302oc.b.f67343m
            float r9 = r12 - r13
            r6 = 0
            r10 = 7
            r7 = 0
            r8 = 0
            O0.i r12 = S.O0.j(r5, r6, r7, r8, r9, r10)
            S.e$l r13 = S.C2057e.f18733c
            O0.e$a r0 = O0.c.a.f14350m
            r1 = 0
            S.z r13 = S.C2099x.a(r13, r0, r4, r1)
            long r0 = r4.m()
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r4.q()
            O0.i r12 = O0.h.c(r12, r4)
            o1.g$a r2 = p291o1.InterfaceC5563g.f66765I
            r2.getClass()
            o1.E$a r2 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r3 = r4.k()
            if (r3 == 0) goto Lad
            r4.G()
            boolean r3 = r4.g()
            if (r3 == 0) goto L5d
            r4.H(r2)
            goto L60
        L5d:
            r4.r()
        L60:
            o1.g$a$c r2 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r13, r2, r4)
            o1.g$a$e r13 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r1, r13, r4)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r13, r0)
            o1.g$a$a r13 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r13)
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r12, r13, r4)
            r12 = -212057512(0xfffffffff35c4258, float:-1.7450728E31)
            r4.P(r12)
            java.util.List<sc.k> r11 = r11.f75600a
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
        L8b:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto La4
            java.lang.Object r12 = r11.next()
            r0 = r12
            sc.k r0 = (p383sc.k) r0
            float r1 = p302oc.b.f67353x
            r5 = 432(0x1b0, float:6.05E-43)
            r6 = 8
            r2 = 1
            r3 = 0
            p383sc.y.d(r0, r1, r2, r3, r4, r5, r6)
            goto L8b
        La4:
            r4.J()
            r4.u()
        Laa:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lad:
            Nj.K.g()
            r11 = 0
            throw r11
    }
}
