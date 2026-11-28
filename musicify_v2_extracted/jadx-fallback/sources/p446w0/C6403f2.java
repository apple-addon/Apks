package p446w0;

/* JADX INFO: renamed from: w0.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6403f2 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f79130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K.p1 f79131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f79132c;

    public C6403f2(O0.i r1, K.p1 r2, H0.h r3) {
            r0 = this;
            r0.<init>()
            r0.f79130a = r1
            r0.f79131b = r2
            r0.f79132c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r6, java.lang.Integer r7) {
            r5 = this;
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r0 = r7 & 3
            r1 = 1
            r2 = 2
            r3 = 0
            if (r0 == r2) goto L11
            r0 = r1
            goto L12
        L11:
            r0 = r3
        L12:
            r7 = r7 & r1
            boolean r7 = r6.s(r7, r0)
            if (r7 == 0) goto L9c
            float r7 = p446w0.C6431j2.f79283d
            O0.i r0 = r5.f79130a
            r2 = 0
            O0.i r7 = S.O0.h(r0, r2, r7, r1)
            S.r0 r0 = S.EnumC2088r0.Max
            O0.i r7 = S.C2087q0.b(r7, r0)
            K.p1 r0 = r5.f79131b
            O0.i r7 = K.i1.c(r7, r0, r1, r1)
            S.e$l r0 = S.C2057e.f18733c
            O0.e$a r1 = O0.c.a.f14350m
            S.z r0 = S.C2099x.a(r0, r1, r6, r3)
            int r1 = r6.K()
            z0.J0 r2 = r6.q()
            O0.i r7 = O0.h.c(r7, r6)
            o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
            r3.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r4 = r6.k()
            if (r4 == 0) goto L97
            r6.G()
            boolean r4 = r6.g()
            if (r4 == 0) goto L5c
            r6.H(r3)
            goto L5f
        L5c:
            r6.r()
        L5f:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r3, r6)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r0, r6)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            boolean r2 = r6.g()
            if (r2 != 0) goto L7f
            java.lang.Object r2 = r6.A()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L82
        L7f:
            F9.f.d(r1, r6, r1, r0)
        L82:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r0, r6)
            S.B r7 = S.B.f18549a
            r0 = 6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            H0.h r5 = r5.f79132c
            r5.invoke(r7, r6, r0)
            r6.u()
            goto L9f
        L97:
            Nj.K.g()
            r5 = 0
            throw r5
        L9c:
            r6.I()
        L9f:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
