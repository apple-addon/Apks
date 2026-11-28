package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S.T0 f78289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f78290b;

    public J(S.T0 r1, p308oi.q r2) {
            r0 = this;
            r0.<init>()
            r0.f78289a = r1
            r0.f78290b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r6, java.lang.Integer r7) {
            r5 = this;
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r0 = r7 & 3
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = 0
        L11:
            r7 = r7 & r2
            boolean r7 = r6.s(r7, r0)
            if (r7 == 0) goto L98
            O0.i$a r7 = O0.i.a.f14365a
            float r0 = p446w0.C.f78012c
            float r1 = p446w0.C.f78013d
            O0.i r7 = S.C2062f1.a(r7, r0, r1)
            S.T0 r0 = r5.f78289a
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
            if (r4 == 0) goto L93
            r6.G()
            boolean r4 = r6.g()
            if (r4 == 0) goto L58
            r6.H(r3)
            goto L5b
        L58:
            r6.r()
        L5b:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r3, r6)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r0, r6)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            boolean r2 = r6.g()
            if (r2 != 0) goto L7b
            java.lang.Object r2 = r6.A()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L7e
        L7b:
            F9.f.d(r1, r6, r1, r0)
        L7e:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r0, r6)
            S.c1 r7 = S.C2053c1.f18727a
            r0 = 6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            oi.q<S.b1, z0.n, java.lang.Integer, kotlin.Unit> r5 = r5.f78290b
            r5.invoke(r7, r6, r0)
            r6.u()
            goto L9b
        L93:
            Nj.K.g()
            r5 = 0
            throw r5
        L98:
            r6.I()
        L9b:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
