package p011a9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f28897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f28898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p011a9.i f28899c;

    public l(java.lang.String r1, H0.h r2, p011a9.i r3) {
            r0 = this;
            r0.<init>()
            r0.f28897a = r1
            r0.f28898b = r2
            r0.f28899c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r7 = this;
            U.d r8 = (U.InterfaceC2404d) r8
            r3 = r9
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            java.lang.String r10 = "$this$item"
            kotlin.jvm.internal.l.g(r8, r10)
            r8 = r9 & 17
            r9 = 16
            if (r8 != r9) goto L22
            boolean r8 = r3.j()
            if (r8 != 0) goto L1d
            goto L22
        L1d:
            r3.I()
            goto Lb0
        L22:
            Ba.C r0 = Ba.C.f988a
            r4 = 384(0x180, float:5.38E-43)
            r5 = 2
            java.lang.String r1 = r7.f28897a
            r2 = 0
            r0.d(r1, r2, r3, r4, r5)
            O0.i$a r8 = O0.i.a.f14365a
            S.e$l r9 = S.C2057e.f18733c
            O0.e$a r10 = O0.c.a.f14350m
            r0 = 0
            S.z r9 = S.C2099x.a(r9, r10, r3, r0)
            long r0 = r3.m()
            int r10 = java.lang.Long.hashCode(r0)
            z0.J0 r0 = r3.q()
            O0.i r8 = O0.h.c(r8, r3)
            o1.g$a r1 = p291o1.InterfaceC5563g.f66765I
            r1.getClass()
            o1.E$a r1 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r2 = r3.k()
            if (r2 == 0) goto Lb3
            r3.G()
            boolean r2 = r3.g()
            if (r2 == 0) goto L62
            r3.H(r1)
            goto L65
        L62:
            r3.r()
        L65:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r1, r3)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r0, r9, r3)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r3, r9, r10)
            o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r3, r9)
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r9, r3)
            S.B r8 = S.B.f18549a
            r9 = 6
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            H0.h r10 = r7.f28898b
            r10.invoke(r8, r3, r9)
            r3.u()
            r8 = 60002829(0x393920d, float:8.673415E-37)
            r3.P(r8)
            a9.i r7 = r7.f28899c
            if (r7 != 0) goto L9c
            goto Lad
        L9c:
            r5 = 0
            r6 = 4
            java.lang.String r0 = r7.f28884a
            boolean r1 = r7.f28885b
            r2 = 0
            oi.a<kotlin.Unit> r7 = r7.f28886c
            r4 = r3
            r3 = r7
            p011a9.o.a(r0, r1, r2, r3, r4, r5, r6)
            r3 = r4
            kotlin.Unit r7 = kotlin.Unit.f62964a
        Lad:
            r3.J()
        Lb0:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Lb3:
            Nj.K.g()
            r7 = 0
            throw r7
    }
}
