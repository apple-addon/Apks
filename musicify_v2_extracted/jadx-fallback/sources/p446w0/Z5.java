package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z5 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0<java.lang.Boolean> f78861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f78862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p446w0.f6 f78863c;

    public Z5(I.C0 r1, H0.h r2, p446w0.f6 r3) {
            r0 = this;
            r0.<init>()
            r0.f78861a = r1
            r0.f78862b = r2
            r0.f78863c = r3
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
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L11
            r0 = r3
            goto L12
        L11:
            r0 = r2
        L12:
            r7 = r7 & r3
            boolean r7 = r6.s(r7, r0)
            if (r7 == 0) goto L94
            O0.i$a r7 = O0.i.a.f14365a
            p1.G0$a r0 = p312p1.G0.f67799a
            w0.b6 r1 = new w0.b6
            I.C0<java.lang.Boolean> r3 = r5.f78861a
            r1.<init>(r3)
            O0.i r7 = O0.h.a(r7, r0, r1)
            O0.e r0 = O0.c.a.f14339a
            m1.a0 r0 = S.C2076l.d(r0, r2)
            int r1 = r6.K()
            z0.J0 r2 = r6.q()
            O0.i r7 = O0.h.c(r7, r6)
            o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
            r3.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r4 = r6.k()
            if (r4 == 0) goto L8f
            r6.G()
            boolean r4 = r6.g()
            if (r4 == 0) goto L54
            r6.H(r3)
            goto L57
        L54:
            r6.r()
        L57:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r3, r6)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r0, r6)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            boolean r2 = r6.g()
            if (r2 != 0) goto L77
            java.lang.Object r2 = r6.A()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L7a
        L77:
            F9.f.d(r1, r6, r1, r0)
        L7a:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r0, r6)
            r7 = 6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            H0.h r0 = r5.f78862b
            w0.f6 r5 = r5.f78863c
            r0.invoke(r5, r6, r7)
            r6.u()
            goto L97
        L8f:
            Nj.K.g()
            r5 = 0
            throw r5
        L94:
            r6.I()
        L97:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
