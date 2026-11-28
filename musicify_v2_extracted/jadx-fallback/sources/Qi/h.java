package Qi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Ei.O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qi.i f15905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.a<p087dj.c, Ri.z> f15906b;

    public h(Qi.c r5) {
            r4 = this;
            r4.<init>()
            Qi.i r0 = new Qi.i
            Qi.k$a r1 = Qi.k.a.f15916a
            ai.g r2 = new ai.g
            r3 = 0
            r2.<init>(r3)
            r0.<init>(r5, r1, r2)
            r4.f15905a = r0
            tj.c r5 = r5.f15874a
            tj.c$b r5 = r5.d()
            r4.f15906b = r5
            return
    }

    @Override // Ei.O
    public final boolean a(p087dj.c r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            Qi.i r1 = r1.f15905a
            Qi.c r1 = r1.f15907a
            Ji.d r1 = r1.f15875b
            r1.getClass()
            Ki.D r1 = new Ki.D
            r1.<init>(r2)
            r1 = 0
            return r1
    }

    @Override // Ei.J
    @p020ai.InterfaceC2824d
    public final java.util.List<Ri.z> b(p087dj.c r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            Ri.z r1 = r1.d(r2)
            java.util.List r1 = Bd.c.l(r1)
            return r1
    }

    @Override // Ei.O
    public final void c(p087dj.c r2, java.util.ArrayList r3) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            Ri.z r1 = r1.d(r2)
            r3.add(r1)
            return
    }

    public final Ri.z d(p087dj.c r3) {
            r2 = this;
            Qi.i r0 = r2.f15905a
            Qi.c r0 = r0.f15907a
            Ji.d r0 = r0.f15875b
            r0.getClass()
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r3, r0)
            Ki.D r0 = new Ki.D
            r0.<init>(r3)
            Qi.g r1 = new Qi.g
            r1.<init>(r2, r0)
            tj.a<dj.c, Ri.z> r2 = r2.f15906b
            tj.c$b r2 = (tj.c.b) r2
            r2.getClass()
            tj.c$e r0 = new tj.c$e
            r0.<init>(r3, r1)
            java.lang.Object r2 = r2.invoke(r0)
            if (r2 == 0) goto L2d
            Ri.z r2 = (Ri.z) r2
            return r2
        L2d:
            r2 = 3
            tj.c.b.a(r2)
            r2 = 0
            throw r2
    }

    @Override // Ei.J
    public final java.util.Collection s(p087dj.c r1, p308oi.l r2) {
            r0 = this;
            java.lang.String r2 = "fqName"
            kotlin.jvm.internal.l.g(r1, r2)
            Ri.z r0 = r0.d(r1)
            tj.i<java.util.List<dj.c>> r0 = r0.f18452x
            java.lang.Object r0 = r0.invoke()
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L15
            bi.x r0 = p042bi.x.f36258a
        L15:
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LazyJavaPackageFragmentProvider of module "
            r0.<init>(r1)
            Qi.i r2 = r2.f15905a
            Qi.c r2 = r2.f15907a
            Hi.N r2 = r2.f15887o
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
