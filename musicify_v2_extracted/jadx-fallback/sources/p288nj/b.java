package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p288nj.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f66095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p288nj.l[] f66096c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static p288nj.l a(java.lang.String r3, java.lang.Iterable r4) {
                java.lang.String r0 = "debugName"
                kotlin.jvm.internal.l.g(r3, r0)
                Dj.d r0 = new Dj.d
                r0.<init>()
                java.util.Iterator r4 = r4.iterator()
            Le:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L2e
                java.lang.Object r1 = r4.next()
                nj.l r1 = (p288nj.l) r1
                nj.l$b r2 = nj.l.b.f66134b
                if (r1 == r2) goto Le
                boolean r2 = r1 instanceof p288nj.b
                if (r2 == 0) goto L2a
                nj.b r1 = (p288nj.b) r1
                nj.l[] r1 = r1.f66096c
                p042bi.s.E(r0, r1)
                goto Le
            L2a:
                r0.add(r1)
                goto Le
            L2e:
                int r4 = r0.f2978a
                if (r4 == 0) goto L4c
                r1 = 1
                r2 = 0
                if (r4 == r1) goto L44
                nj.b r4 = new nj.b
                nj.l[] r1 = new p288nj.l[r2]
                java.lang.Object[] r0 = r0.toArray(r1)
                nj.l[] r0 = (p288nj.l[]) r0
                r4.<init>(r3, r0)
                goto L4e
            L44:
                java.lang.Object r3 = r0.get(r2)
                r4 = r3
                nj.l r4 = (p288nj.l) r4
                goto L4e
            L4c:
                nj.l$b r4 = nj.l.b.f66134b
            L4e:
                return r4
        }
    }

    public b(java.lang.String r1, p288nj.l[] r2) {
            r0 = this;
            r0.<init>()
            r0.f66095b = r1
            r0.f66096c = r2
            return
    }

    @Override // p288nj.l
    public final java.util.Set<p087dj.f> a() {
            r4 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            nj.l[] r4 = r4.f66096c
            int r1 = r4.length
            r2 = 0
        L9:
            if (r2 >= r1) goto L19
            r3 = r4[r2]
            java.util.Set r3 = r3.a()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            p042bi.s.D(r3, r0)
            int r2 = r2 + 1
            goto L9
        L19:
            return r0
    }

    @Override // p288nj.l
    public final java.util.Collection b(p087dj.f r5, Mi.c r6) {
            r4 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r6, r0)
            nj.l[] r4 = r4.f66096c
            int r0 = r4.length
            if (r0 == 0) goto L31
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L2a
            int r0 = r4.length
            r1 = 0
        L15:
            if (r2 >= r0) goto L24
            r3 = r4[r2]
            java.util.Collection r3 = r3.b(r5, r6)
            java.util.Collection r1 = Cj.a.a(r1, r3)
            int r2 = r2 + 1
            goto L15
        L24:
            if (r1 != 0) goto L29
            bi.z r4 = p042bi.z.f36260a
            return r4
        L29:
            return r1
        L2a:
            r4 = r4[r2]
            java.util.Collection r4 = r4.b(r5, r6)
            return r4
        L31:
            bi.x r4 = p042bi.x.f36258a
            return r4
    }

    @Override // p288nj.l
    public final java.util.Set<p087dj.f> c() {
            r4 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            nj.l[] r4 = r4.f66096c
            int r1 = r4.length
            r2 = 0
        L9:
            if (r2 >= r1) goto L19
            r3 = r4[r2]
            java.util.Set r3 = r3.c()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            p042bi.s.D(r3, r0)
            int r2 = r2 + 1
            goto L9
        L19:
            return r0
    }

    @Override // p288nj.o
    public final java.util.Collection<Ei.InterfaceC1078k> d(p288nj.d r5, p308oi.l<? super p087dj.f, java.lang.Boolean> r6) {
            r4 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r5, r0)
            nj.l[] r4 = r4.f66096c
            int r0 = r4.length
            if (r0 == 0) goto L2c
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L25
            int r0 = r4.length
            r1 = 0
        L10:
            if (r2 >= r0) goto L1f
            r3 = r4[r2]
            java.util.Collection r3 = r3.d(r5, r6)
            java.util.Collection r1 = Cj.a.a(r1, r3)
            int r2 = r2 + 1
            goto L10
        L1f:
            if (r1 != 0) goto L24
            bi.z r4 = p042bi.z.f36260a
            return r4
        L24:
            return r1
        L25:
            r4 = r4[r2]
            java.util.Collection r4 = r4.d(r5, r6)
            return r4
        L2c:
            bi.x r4 = p042bi.x.f36258a
            return r4
    }

    @Override // p288nj.l
    public final java.util.Set<p087dj.f> e() {
            r0 = this;
            nj.l[] r0 = r0.f66096c
            java.lang.Iterable r0 = p042bi.n.K(r0)
            java.util.HashSet r0 = p288nj.n.a(r0)
            return r0
    }

    @Override // p288nj.l
    public final java.util.Collection<Ei.a0> f(p087dj.f r5, Mi.a r6) {
            r4 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r6, r0)
            nj.l[] r4 = r4.f66096c
            int r0 = r4.length
            if (r0 == 0) goto L31
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L2a
            int r0 = r4.length
            r1 = 0
        L15:
            if (r2 >= r0) goto L24
            r3 = r4[r2]
            java.util.Collection r3 = r3.f(r5, r6)
            java.util.Collection r1 = Cj.a.a(r1, r3)
            int r2 = r2 + 1
            goto L15
        L24:
            if (r1 != 0) goto L29
            bi.z r4 = p042bi.z.f36260a
            return r4
        L29:
            return r1
        L2a:
            r4 = r4[r2]
            java.util.Collection r4 = r4.f(r5, r6)
            return r4
        L31:
            bi.x r4 = p042bi.x.f36258a
            return r4
    }

    @Override // p288nj.o
    public final Ei.InterfaceC1075h g(p087dj.f r6, Mi.a r7) {
            r5 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r7, r0)
            nj.l[] r5 = r5.f66096c
            int r0 = r5.length
            r1 = 0
            r2 = 0
        Lf:
            if (r2 >= r0) goto L2e
            r3 = r5[r2]
            Ei.h r3 = r3.g(r6, r7)
            if (r3 == 0) goto L2b
            boolean r4 = r3 instanceof Ei.InterfaceC1076i
            if (r4 == 0) goto L2a
            r4 = r3
            Ei.A r4 = (Ei.A) r4
            boolean r4 = r4.h0()
            if (r4 == 0) goto L2a
            if (r1 != 0) goto L2b
            r1 = r3
            goto L2b
        L2a:
            return r3
        L2b:
            int r2 = r2 + 1
            goto Lf
        L2e:
            return r1
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f66095b
            return r0
    }
}
