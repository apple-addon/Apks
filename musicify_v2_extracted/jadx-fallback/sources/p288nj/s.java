package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements p288nj.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p288nj.l f66144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p426uj.k0 f66145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.HashMap f66146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p020ai.t f66147e;

    public s(p288nj.l r2, p426uj.k0 r3) {
            r1 = this;
            java.lang.String r0 = "workerScope"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "givenSubstitutor"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f66144b = r2
            Di.m r2 = new Di.m
            r0 = 1
            r2.<init>(r3, r0)
            p020ai.l.b(r2)
            uj.g0 r2 = r3.g()
            java.lang.String r3 = "getSubstitution(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            uj.g0 r2 = Ij.b.j(r2)
            uj.k0 r2 = p426uj.k0.e(r2)
            r1.f66145c = r2
            nj.r r2 = new nj.r
            r3 = 0
            r2.<init>(r1, r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.f66147e = r2
            return
    }

    @Override // p288nj.l
    public final java.util.Set<p087dj.f> a() {
            r0 = this;
            nj.l r0 = r0.f66144b
            java.util.Set r0 = r0.a()
            return r0
    }

    @Override // p288nj.l
    public final java.util.Collection b(p087dj.f r2, Mi.c r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            nj.l r0 = r1.f66144b
            java.util.Collection r2 = r0.b(r2, r3)
            java.util.Collection r1 = r1.i(r2)
            return r1
    }

    @Override // p288nj.l
    public final java.util.Set<p087dj.f> c() {
            r0 = this;
            nj.l r0 = r0.f66144b
            java.util.Set r0 = r0.c()
            return r0
    }

    @Override // p288nj.o
    public final java.util.Collection<Ei.InterfaceC1078k> d(p288nj.d r1, p308oi.l<? super p087dj.f, java.lang.Boolean> r2) {
            r0 = this;
            java.lang.String r2 = "kindFilter"
            kotlin.jvm.internal.l.g(r1, r2)
            ai.t r0 = r0.f66147e
            java.lang.Object r0 = r0.getValue()
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }

    @Override // p288nj.l
    public final java.util.Set<p087dj.f> e() {
            r0 = this;
            nj.l r0 = r0.f66144b
            java.util.Set r0 = r0.e()
            return r0
    }

    @Override // p288nj.l
    public final java.util.Collection<? extends Ei.a0> f(p087dj.f r2, Mi.a r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            nj.l r0 = r1.f66144b
            java.util.Collection r2 = r0.f(r2, r3)
            java.util.Collection r1 = r1.i(r2)
            return r1
    }

    @Override // p288nj.o
    public final Ei.InterfaceC1075h g(p087dj.f r2, Mi.a r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            nj.l r0 = r1.f66144b
            Ei.h r2 = r0.g(r2, r3)
            if (r2 == 0) goto L19
            Ei.k r1 = r1.h(r2)
            Ei.h r1 = (Ei.InterfaceC1075h) r1
            return r1
        L19:
            r1 = 0
            return r1
    }

    public final <D extends Ei.InterfaceC1078k> D h(D r3) {
            r2 = this;
            uj.k0 r0 = r2.f66145c
            uj.g0 r1 = r0.f77062a
            boolean r1 = r1.e()
            if (r1 == 0) goto Lb
            return r3
        Lb:
            java.util.HashMap r1 = r2.f66146d
            if (r1 != 0) goto L16
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2.f66146d = r1
        L16:
            java.util.HashMap r2 = r2.f66146d
            kotlin.jvm.internal.l.d(r2)
            java.lang.Object r1 = r2.get(r3)
            if (r1 != 0) goto L63
            boolean r1 = r3 instanceof Ei.d0
            if (r1 == 0) goto L4b
            r1 = r3
            Ei.d0 r1 = (Ei.d0) r1
            Ei.l r1 = r1.b(r0)
            if (r1 == 0) goto L32
            r2.put(r3, r1)
            goto L63
        L32:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but "
            r2.<init>(r0)
            r2.append(r3)
            java.lang.String r3 = " substitution fails"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.AssertionError r3 = new java.lang.AssertionError
            r3.<init>(r2)
            throw r3
        L4b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown descriptor in scope: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L63:
            Ei.k r1 = (Ei.InterfaceC1078k) r1
            return r1
    }

    public final <D extends Ei.InterfaceC1078k> java.util.Collection<D> i(java.util.Collection<? extends D> r4) {
            r3 = this;
            uj.k0 r0 = r3.f66145c
            uj.g0 r0 = r0.f77062a
            boolean r0 = r0.e()
            if (r0 == 0) goto Lb
            return r4
        Lb:
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L12
            return r4
        L12:
            int r0 = r4.size()
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r2 = 3
            if (r0 >= r2) goto L1c
            goto L21
        L1c:
            int r2 = r0 / 3
            int r2 = r2 + r0
            int r2 = r2 + 1
        L21:
            r1.<init>(r2)
            java.util.Iterator r4 = r4.iterator()
        L28:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r4.next()
            Ei.k r0 = (Ei.InterfaceC1078k) r0
            Ei.k r0 = r3.h(r0)
            r1.add(r0)
            goto L28
        L3c:
            return r1
    }
}
