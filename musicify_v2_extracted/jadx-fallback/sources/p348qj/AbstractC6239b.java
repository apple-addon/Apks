package p348qj;

/* JADX INFO: renamed from: qj.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6239b implements Ei.O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p408tj.c f74422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ji.g f74423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Hi.N f74424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p348qj.C6249l f74425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.h<p087dj.c, Ei.I> f74426e;

    public AbstractC6239b(p408tj.c r1, Ji.g r2, Hi.N r3) {
            r0 = this;
            r0.<init>()
            r0.f74422a = r1
            r0.f74423b = r2
            r0.f74424c = r3
            Vi.p r2 = new Vi.p
            r3 = 1
            r2.<init>(r0, r3)
            tj.c$j r1 = r1.f(r2)
            r0.f74426e = r1
            return
    }

    @Override // Ei.O
    public final boolean a(p087dj.c r4) {
            r3 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r4, r0)
            tj.h<dj.c, Ei.I> r0 = r3.f74426e
            r1 = r0
            tj.c$j r1 = (tj.c.j) r1
            java.util.concurrent.ConcurrentHashMap r1 = r1.f76311b
            java.lang.Object r1 = r1.get(r4)
            if (r1 == 0) goto L1d
            tj.c$l r2 = tj.c.l.COMPUTING
            if (r1 == r2) goto L1d
            java.lang.Object r3 = r0.invoke(r4)
            Ei.I r3 = (Ei.I) r3
            goto L4a
        L1d:
            Di.x r3 = (Di.x) r3
            Ji.g r0 = r3.f74423b
            dj.f r1 = Bi.s.f1487k
            boolean r1 = r4.c(r1)
            r2 = 0
            if (r1 != 0) goto L2c
            r0 = r2
            goto L3e
        L2c:
            rj.a r1 = p369rj.a.f75149m
            r1.getClass()
            java.lang.String r1 = p369rj.a.a(r4)
            rj.d r0 = r0.f9415b
            r0.getClass()
            java.io.InputStream r0 = p369rj.d.a(r1)
        L3e:
            if (r0 == 0) goto L49
            tj.c r1 = r3.f74422a
            Hi.N r3 = r3.f74424c
            rj.c r3 = rj.c.a.a(r4, r1, r3, r0)
            goto L4a
        L49:
            r3 = r2
        L4a:
            if (r3 != 0) goto L4e
            r3 = 1
            return r3
        L4e:
            r3 = 0
            return r3
    }

    @Override // Ei.J
    @p020ai.InterfaceC2824d
    public final java.util.List<Ei.I> b(p087dj.c r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            tj.h<dj.c, Ei.I> r1 = r1.f74426e
            java.lang.Object r1 = r1.invoke(r2)
            java.util.List r1 = p042bi.o.u(r1)
            return r1
    }

    @Override // Ei.O
    public final void c(p087dj.c r2, java.util.ArrayList r3) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            tj.h<dj.c, Ei.I> r1 = r1.f74426e
            java.lang.Object r1 = r1.invoke(r2)
            B3.h.e(r3, r1)
            return
    }

    @Override // Ei.J
    public final java.util.Collection<p087dj.c> s(p087dj.c r1, p308oi.l<? super p087dj.f, java.lang.Boolean> r2) {
            r0 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r1, r0)
            bi.z r0 = p042bi.z.f36260a
            return r0
    }
}
