package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0.d f82476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f82477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f82478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f82479d;

    public C0(I.C0.d r1, long r2, p507z1.X r4, p308oi.p r5) {
            r0 = this;
            r0.<init>()
            r0.f82476a = r1
            r0.f82477b = r2
            r0.f82478c = r4
            r0.f82479d = r5
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            r4 = r7
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r8 = (java.lang.Number) r8
            int r7 = r8.intValue()
            r8 = r7 & 3
            r0 = 2
            r1 = 0
            r2 = 1
            if (r8 == r0) goto L12
            r8 = r2
            goto L13
        L12:
            r8 = r1
        L13:
            r7 = r7 & r2
            boolean r7 = r4.s(r7, r8)
            if (r7 == 0) goto La6
            O0.i$a r7 = O0.i.a.f14365a
            I.C0$d r8 = r6.f82476a
            boolean r0 = r4.O(r8)
            java.lang.Object r2 = r4.A()
            if (r0 != 0) goto L2c
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r0) goto L36
        L2c:
            O.g1 r2 = new O.g1
            r0 = 9
            r2.<init>(r8, r0)
            r4.t(r2)
        L36:
            oi.l r2 = (p308oi.l) r2
            O0.i r7 = V0.L.a(r7, r2)
            O0.e r8 = O0.c.a.f14339a
            m1.a0 r8 = S.C2076l.d(r8, r1)
            int r0 = r4.K()
            z0.J0 r1 = r4.q()
            O0.i r7 = O0.h.c(r7, r4)
            o1.g$a r2 = p291o1.InterfaceC5563g.f66765I
            r2.getClass()
            o1.E$a r2 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r3 = r4.k()
            if (r3 == 0) goto La1
            r4.G()
            boolean r3 = r4.g()
            if (r3 == 0) goto L68
            r4.H(r2)
            goto L6b
        L68:
            r4.r()
        L6b:
            o1.g$a$c r2 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r2, r4)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r1, r8, r4)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            boolean r1 = r4.g()
            if (r1 != 0) goto L8b
            java.lang.Object r1 = r4.A()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L8e
        L8b:
            F9.f.d(r0, r4, r0, r8)
        L8e:
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r8, r4)
            z1.X r2 = r6.f82478c
            long r0 = r6.f82477b
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r3 = r6.f82479d
            r5 = 0
            p466x0.G0.b(r0, r2, r3, r4, r5)
            r4.u()
            goto La9
        La1:
            Nj.K.g()
            r6 = 0
            throw r6
        La6:
            r4.I()
        La9:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
