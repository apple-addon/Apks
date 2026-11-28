package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a6 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<p252m1.A> f78910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f78911b;

    public a6(p506z0.InterfaceC7000t0 r1, H0.h r2) {
            r0 = this;
            r0.<init>()
            r0.f78910a = r1
            r0.f78911b = r2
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
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L11
            r0 = r2
            goto L12
        L11:
            r0 = r3
        L12:
            r8 = r8 & r2
            boolean r8 = r7.s(r8, r0)
            if (r8 == 0) goto L9d
            O0.i$a r8 = O0.i.a.f14365a
            java.lang.Object r0 = r7.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L2e
            k8.K1 r0 = new k8.K1
            z0.t0<m1.A> r1 = r6.f78910a
            r2 = 1
            r0.<init>(r1, r2)
            r7.t(r0)
        L2e:
            oi.l r0 = (p308oi.l) r0
            O0.i r8 = p252m1.C5460n0.a(r8, r0)
            O0.e r0 = O0.c.a.f14339a
            m1.a0 r0 = S.C2076l.d(r0, r3)
            int r1 = r7.K()
            z0.J0 r2 = r7.q()
            O0.i r8 = O0.h.c(r8, r7)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r5 = r7.k()
            if (r5 == 0) goto L98
            r7.G()
            boolean r5 = r7.g()
            if (r5 == 0) goto L60
            r7.H(r4)
            goto L63
        L60:
            r7.r()
        L63:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r4, r7)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r0, r7)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            boolean r2 = r7.g()
            if (r2 != 0) goto L83
            java.lang.Object r2 = r7.A()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 != 0) goto L86
        L83:
            F9.f.d(r1, r7, r1, r0)
        L86:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r0, r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            H0.h r6 = r6.f78911b
            r6.invoke(r7, r8)
            r7.u()
            goto La0
        L98:
            Nj.K.g()
            r6 = 0
            throw r6
        L9d:
            r7.I()
        La0:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
