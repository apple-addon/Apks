package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S1.L f19090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f19091b;

    public x(S1.L r1, p506z0.InterfaceC7000t0 r2) {
            r0 = this;
            r0.f19090a = r1
            r0.f19091b = r2
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r0 = r8 & 3
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == r2) goto L11
            r0 = r3
            goto L12
        L11:
            r0 = r1
        L12:
            r8 = r8 & r3
            boolean r8 = r7.s(r8, r0)
            if (r8 == 0) goto Lc9
            O0.i$a r8 = O0.i.a.f14365a
            java.lang.Object r0 = r7.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r2) goto L28
            S1.v r0 = S1.C2126v.f19088a
            r7.t(r0)
        L28:
            oi.l r0 = (p308oi.l) r0
            O0.i r8 = p447w1.v.b(r8, r1, r0)
            S1.L r0 = r6.f19090a
            boolean r3 = r7.C(r0)
            java.lang.Object r4 = r7.A()
            if (r3 != 0) goto L3c
            if (r4 != r2) goto L44
        L3c:
            S1.w r4 = new S1.w
            r4.<init>(r0)
            r7.t(r4)
        L44:
            oi.l r4 = (p308oi.l) r4
            O0.i r8 = p252m1.C5467r0.a(r8, r4)
            boolean r0 = r0.getCanCalculatePosition()
            if (r0 == 0) goto L53
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L54
        L53:
            r0 = 0
        L54:
            O0.i r8 = R6.b.d(r8, r0)
            z0.T r0 = S1.C2116k.f19054a
            z0.t0 r6 = r6.f19091b
            java.lang.Object r6 = r6.getValue()
            oi.p r6 = (p308oi.p) r6
            java.lang.Object r0 = r7.A()
            if (r0 != r2) goto L6d
            S1.z r0 = S1.z.f19094a
            r7.t(r0)
        L6d:
            m1.a0 r0 = (p252m1.InterfaceC5434a0) r0
            long r2 = r7.m()
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r7.q()
            O0.i r8 = O0.h.c(r8, r7)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r5 = r7.k()
            if (r5 == 0) goto Lc4
            r7.G()
            boolean r5 = r7.g()
            if (r5 == 0) goto L99
            r7.H(r4)
            goto L9c
        L99:
            r7.r()
        L9c:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r4, r7)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r0, r7)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r0, r2)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r0, r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            r6.invoke(r7, r8)
            r7.u()
            goto Lcc
        Lc4:
            Nj.K.g()
            r6 = 0
            throw r6
        Lc9:
            r7.I()
        Lcc:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
