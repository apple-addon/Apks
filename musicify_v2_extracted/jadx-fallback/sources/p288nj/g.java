package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends p288nj.m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f66124d = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Hi.AbstractC1205d f66125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p408tj.i f66126c;

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<nj.g> r1 = p288nj.g.class
            java.lang.String r2 = "allDescriptors"
            java.lang.String r3 = "getAllDescriptors()Ljava/util/List;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r1.g(r0)
            r1 = 1
            vi.l[] r1 = new p445vi.l[r1]
            r1[r4] = r0
            p288nj.g.f66124d = r1
            return
    }

    public g(p408tj.c r2, Hi.AbstractC1205d r3) {
            r1 = this;
            java.lang.String r0 = "storageManager"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f66125b = r3
            nj.e r3 = new nj.e
            r0 = 0
            r3.<init>(r1, r0)
            tj.c$h r0 = new tj.c$h
            r0.<init>(r2, r3)
            r1.f66126c = r0
            return
    }

    @Override // p288nj.m, p288nj.l
    public final java.util.Collection b(p087dj.f r3, Mi.c r4) {
            r2 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r4, r0)
            vi.l<java.lang.Object>[] r4 = p288nj.g.f66124d
            r0 = 0
            r4 = r4[r0]
            tj.i r2 = r2.f66126c
            java.lang.Object r2 = D1.v.f(r2, r4)
            java.util.List r2 = (java.util.List) r2
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L22
            bi.x r2 = p042bi.x.f36258a
            goto L4d
        L22:
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            Dj.d r4 = new Dj.d
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L2d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r2.next()
            boolean r1 = r0 instanceof Ei.U
            if (r1 == 0) goto L2d
            r1 = r0
            Ei.U r1 = (Ei.U) r1
            dj.f r1 = r1.getName()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L2d
            r4.add(r0)
            goto L2d
        L4c:
            r2 = r4
        L4d:
            java.util.Collection r2 = (java.util.Collection) r2
            return r2
    }

    @Override // p288nj.m, p288nj.o
    public final java.util.Collection<Ei.InterfaceC1078k> d(p288nj.d r1, p308oi.l<? super p087dj.f, java.lang.Boolean> r2) {
            r0 = this;
            java.lang.String r2 = "kindFilter"
            kotlin.jvm.internal.l.g(r1, r2)
            nj.d r2 = p288nj.d.f66110n
            int r2 = r2.f66117b
            boolean r1 = r1.a(r2)
            if (r1 != 0) goto L12
            bi.x r0 = p042bi.x.f36258a
            return r0
        L12:
            vi.l<java.lang.Object>[] r1 = p288nj.g.f66124d
            r2 = 0
            r1 = r1[r2]
            tj.i r0 = r0.f66126c
            java.lang.Object r0 = D1.v.f(r0, r1)
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }

    @Override // p288nj.m, p288nj.l
    public final java.util.Collection<Ei.a0> f(p087dj.f r3, Mi.a r4) {
            r2 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r4, r0)
            vi.l<java.lang.Object>[] r4 = p288nj.g.f66124d
            r0 = 0
            r4 = r4[r0]
            tj.i r2 = r2.f66126c
            java.lang.Object r2 = D1.v.f(r2, r4)
            java.util.List r2 = (java.util.List) r2
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L22
            bi.x r2 = p042bi.x.f36258a
            goto L4d
        L22:
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            Dj.d r4 = new Dj.d
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L2d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r2.next()
            boolean r1 = r0 instanceof Ei.a0
            if (r1 == 0) goto L2d
            r1 = r0
            Ei.a0 r1 = (Ei.a0) r1
            dj.f r1 = r1.getName()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L2d
            r4.add(r0)
            goto L2d
        L4c:
            r2 = r4
        L4d:
            java.util.Collection r2 = (java.util.Collection) r2
            return r2
    }

    public abstract java.util.List<Ei.InterfaceC1088v> h();
}
