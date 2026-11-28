package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y5 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f78815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f78816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f78817c;

    public Y5(float r1, long r2, H0.h r4) {
            r0 = this;
            r0.<init>()
            r0.f78815a = r1
            r0.f78816b = r2
            r0.f78817c = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r0 = r8 & 3
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L11
            r0 = r3
            goto L12
        L11:
            r0 = r2
        L12:
            r8 = r8 & r3
            boolean r8 = r7.s(r8, r0)
            if (r8 == 0) goto Laf
            O0.i$a r8 = O0.i.a.f14365a
            float r0 = p446w0.c6.f79028c
            float r1 = p446w0.c6.f79027b
            float r3 = r6.f78815a
            r4 = 8
            O0.i r8 = S.C2062f1.r(r8, r0, r1, r3, r4)
            S.T0 r0 = p446w0.c6.f79029d
            O0.i r8 = S.O0.e(r8, r0)
            O0.e r0 = O0.c.a.f14339a
            m1.a0 r0 = S.C2076l.d(r0, r2)
            int r1 = r7.K()
            z0.J0 r2 = r7.q()
            O0.i r8 = O0.h.c(r8, r7)
            o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
            r3.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r5 = r7.k()
            if (r5 == 0) goto Laa
            r7.G()
            boolean r5 = r7.g()
            if (r5 == 0) goto L59
            r7.H(r3)
            goto L5c
        L59:
            r7.r()
        L5c:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r3, r7)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r0, r7)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            boolean r2 = r7.g()
            if (r2 != 0) goto L7c
            java.lang.Object r2 = r7.A()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L7f
        L7c:
            F9.f.d(r1, r7, r1, r0)
        L7f:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r0, r7)
            y0.V r8 = p486y0.F.f84265d
            z1.X r8 = p446w0.o6.a(r8, r7)
            z0.T r0 = p446w0.C6519w0.f79895a
            V0.y r1 = new V0.y
            long r2 = r6.f78816b
            r1.<init>(r2)
            z0.P0 r0 = r0.b(r1)
            z0.T r1 = p446w0.S5.f78580a
            z0.P0 r8 = r1.b(r8)
            z0.P0[] r8 = new p506z0.P0[]{r0, r8}
            H0.h r6 = r6.f78817c
            p506z0.F.b(r8, r6, r7, r4)
            r7.u()
            goto Lb2
        Laa:
            Nj.K.g()
            r6 = 0
            throw r6
        Laf:
            r7.I()
        Lb2:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
