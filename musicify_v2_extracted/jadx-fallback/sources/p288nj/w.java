package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends p288nj.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p288nj.l f66151b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static p288nj.l a(java.lang.String r3, java.util.Collection r4) {
                java.lang.String r0 = "message"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "types"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                java.util.ArrayList r0 = new java.util.ArrayList
                r1 = 10
                int r1 = p042bi.p.A(r4, r1)
                r0.<init>(r1)
                java.util.Iterator r4 = r4.iterator()
            L1b:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L2f
                java.lang.Object r1 = r4.next()
                uj.z r1 = (p426uj.AbstractC6333z) r1
                nj.l r1 = r1.l()
                r0.add(r1)
                goto L1b
            L2f:
                Dj.d r4 = Cj.a.b(r0)
                int r0 = r4.f2978a
                r1 = 1
                if (r0 == 0) goto L51
                r2 = 0
                if (r0 == r1) goto L49
                nj.b r0 = new nj.b
                nj.l[] r2 = new p288nj.l[r2]
                java.lang.Object[] r2 = r4.toArray(r2)
                nj.l[] r2 = (p288nj.l[]) r2
                r0.<init>(r3, r2)
                goto L53
            L49:
                java.lang.Object r3 = r4.get(r2)
                r0 = r3
                nj.l r0 = (p288nj.l) r0
                goto L53
            L51:
                nj.l$b r0 = nj.l.b.f66134b
            L53:
                int r3 = r4.f2978a
                if (r3 > r1) goto L58
                return r0
            L58:
                nj.w r3 = new nj.w
                r3.<init>(r0)
                return r3
        }
    }

    public w(p288nj.l r1) {
            r0 = this;
            r0.<init>()
            r0.f66151b = r1
            return
    }

    @Override // p288nj.a, p288nj.l
    public final java.util.Collection b(p087dj.f r2, Mi.c r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Collection r1 = super.b(r2, r3)
            nj.u r2 = p288nj.u.f66149a
            java.util.Collection r1 = p151gj.p.a(r1, r2)
            return r1
    }

    @Override // p288nj.a, p288nj.o
    public final java.util.Collection<Ei.InterfaceC1078k> d(p288nj.d r3, p308oi.l<? super p087dj.f, java.lang.Boolean> r4) {
            r2 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Collection r2 = super.d(r3, r4)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L19:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r2.next()
            r1 = r0
            Ei.k r1 = (Ei.InterfaceC1078k) r1
            boolean r1 = r1 instanceof Ei.InterfaceC1068a
            if (r1 == 0) goto L2e
            r3.add(r0)
            goto L19
        L2e:
            r4.add(r0)
            goto L19
        L32:
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r3, r4)
            java.lang.Object r3 = r2.component1()
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r2 = r2.component2()
            java.util.List r2 = (java.util.List) r2
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>"
            kotlin.jvm.internal.l.e(r3, r4)
            java.util.Collection r3 = (java.util.Collection) r3
            nj.v r4 = p288nj.v.f66150a
            java.util.Collection r3 = p151gj.p.a(r3, r4)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r2 = p042bi.v.u0(r2, r3)
            return r2
    }

    @Override // p288nj.a, p288nj.l
    public final java.util.Collection<Ei.a0> f(p087dj.f r2, Mi.a r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Collection r1 = super.f(r2, r3)
            nj.t r2 = p288nj.t.f66148a
            java.util.Collection r1 = p151gj.p.a(r1, r2)
            return r1
    }

    @Override // p288nj.a
    public final p288nj.l i() {
            r0 = this;
            nj.l r0 = r0.f66151b
            return r0
    }
}
