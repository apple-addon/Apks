package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f24634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24635c;

    public /* synthetic */ w0(H0.h r1, java.lang.Object r2, int r3) {
            r0 = this;
            r0.f24633a = r3
            r0.f24634b = r1
            r0.f24635c = r2
            r0.<init>()
            return
    }

    public /* synthetic */ w0(S.R0 r2, H0.h r3) {
            r1 = this;
            r0 = 1
            r1.f24633a = r0
            r1.<init>()
            r1.f24635c = r2
            r1.f24634b = r3
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r6, java.lang.Object r7) {
            r5 = this;
            int r0 = r5.f24633a
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            switch(r0) {
                case 0: goto Lde;
                case 1: goto L46;
                default: goto Ld;
            }
        Ld:
            r0 = r7 & 3
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L16
            r0 = r2
            goto L17
        L16:
            r0 = r3
        L17:
            r7 = r7 & r2
            boolean r7 = r6.s(r7, r0)
            if (r7 == 0) goto L40
            java.lang.Object r7 = r5.f24635c
            H0.h r7 = (H0.h) r7
            H0.h r5 = r5.f24634b
            if (r5 != 0) goto L33
            r5 = 1845819398(0x6e04f806, float:1.0287966E28)
            r6.P(r5)
            p331q0.W0.d(r7, r6, r3)
            r6.J()
            goto L43
        L33:
            r0 = 1845823628(0x6e05088c, float:1.029296E28)
            r6.P(r0)
            p331q0.W0.a(r7, r5, r6, r3)
            r6.J()
            goto L43
        L40:
            r6.I()
        L43:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L46:
            r0 = r7 & 3
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L4e
            r0 = r2
            goto L4f
        L4e:
            r0 = 0
        L4f:
            r7 = r7 & r2
            boolean r7 = r6.s(r7, r0)
            if (r7 == 0) goto Ld8
            O0.i$a r7 = O0.i.a.f14365a
            float r0 = p331q0.C5767k.f69212a
            float r1 = p331q0.C5767k.f69213b
            O0.i r7 = S.C2062f1.a(r7, r0, r1)
            java.lang.Object r0 = r5.f24635c
            S.R0 r0 = (S.R0) r0
            O0.i r7 = S.O0.e(r7, r0)
            S.e$c r0 = S.C2057e.f18735e
            O0.e$b r1 = O0.c.a.f14349k
            r2 = 54
            S.a1 r0 = S.Y0.a(r0, r1, r6, r2)
            int r1 = r6.K()
            z0.J0 r2 = r6.q()
            O0.i r7 = O0.h.c(r7, r6)
            o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
            r3.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r4 = r6.k()
            if (r4 == 0) goto Ld3
            r6.G()
            boolean r4 = r6.g()
            if (r4 == 0) goto L98
            r6.H(r3)
            goto L9b
        L98:
            r6.r()
        L9b:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r3, r6)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r0, r6)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            boolean r2 = r6.g()
            if (r2 != 0) goto Lbb
            java.lang.Object r2 = r6.A()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto Lbe
        Lbb:
            F9.f.d(r1, r6, r1, r0)
        Lbe:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r0, r6)
            S.c1 r7 = S.C2053c1.f18727a
            r0 = 6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            H0.h r5 = r5.f24634b
            r5.invoke(r7, r6, r0)
            r6.u()
            goto Ldb
        Ld3:
            Nj.K.g()
            r5 = 0
            throw r5
        Ld8:
            r6.I()
        Ldb:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lde:
            r0 = r7 & 3
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r1) goto Le7
            r0 = r3
            goto Le8
        Le7:
            r0 = r2
        Le8:
            r7 = r7 & r3
            boolean r7 = r6.s(r7, r0)
            if (r7 == 0) goto Lfd
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
            H0.h r0 = r5.f24634b
            java.lang.Object r5 = r5.f24635c
            W.v0 r5 = (W.v0) r5
            r0.invoke(r5, r6, r7)
            goto L100
        Lfd:
            r6.I()
        L100:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
