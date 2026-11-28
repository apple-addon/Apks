package p011a9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f28882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f28883b;

    public g(java.lang.String r1, H0.h r2) {
            r0 = this;
            r0.<init>()
            r0.f28882a = r1
            r0.f28883b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r6 = this;
            U.d r7 = (U.InterfaceC2404d) r7
            r3 = r8
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            java.lang.String r9 = "$this$item"
            kotlin.jvm.internal.l.g(r7, r9)
            r7 = r8 & 17
            r8 = 16
            if (r7 != r8) goto L21
            boolean r7 = r3.j()
            if (r7 != 0) goto L1d
            goto L21
        L1d:
            r3.I()
            goto L90
        L21:
            Ba.C r0 = Ba.C.f988a
            r4 = 384(0x180, float:5.38E-43)
            r5 = 2
            java.lang.String r1 = r6.f28882a
            r2 = 0
            r0.d(r1, r2, r3, r4, r5)
            O0.i$a r7 = O0.i.a.f14365a
            S.e$l r8 = S.C2057e.f18733c
            O0.e$a r9 = O0.c.a.f14350m
            r0 = 0
            S.z r8 = S.C2099x.a(r8, r9, r3, r0)
            long r0 = r3.m()
            int r9 = java.lang.Long.hashCode(r0)
            z0.J0 r0 = r3.q()
            O0.i r7 = O0.h.c(r7, r3)
            o1.g$a r1 = p291o1.InterfaceC5563g.f66765I
            r1.getClass()
            o1.E$a r1 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r2 = r3.k()
            if (r2 == 0) goto L93
            r3.G()
            boolean r2 = r3.g()
            if (r2 == 0) goto L61
            r3.H(r1)
            goto L64
        L61:
            r3.r()
        L64:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r1, r3)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r0, r8, r3)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r3, r8, r9)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r3, r8)
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r8, r3)
            S.B r7 = S.B.f18549a
            r8 = 6
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            H0.h r6 = r6.f28883b
            r6.invoke(r7, r3, r8)
            r3.u()
        L90:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L93:
            Nj.K.g()
            r6 = 0
            throw r6
    }
}
