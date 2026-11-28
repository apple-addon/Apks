package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends p288nj.m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f66137f = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p388sj.j f66138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f66139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.i f66140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.i f66141e;

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<nj.q> r1 = p288nj.q.class
            java.lang.String r2 = "functions"
            java.lang.String r3 = "getFunctions()Ljava/util/List;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r2.g(r0)
            java.lang.String r3 = "properties"
            java.lang.String r5 = "getProperties()Ljava/util/List;"
            vi.n r1 = H4.a.c(r1, r3, r5, r4, r2)
            r2 = 2
            vi.l[] r2 = new p445vi.l[r2]
            r2[r4] = r0
            r0 = 1
            r2[r0] = r1
            p288nj.q.f66137f = r2
            return
    }

    public q(p408tj.c r2, p388sj.j r3, boolean r4) {
            r1 = this;
            java.lang.String r0 = "storageManager"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f66138b = r3
            r1.f66139c = r4
            Ei.f r3 = Ei.EnumC1073f.CLASS
            Di.j r3 = new Di.j
            r4 = 1
            r3.<init>(r1, r4)
            tj.c$h r4 = new tj.c$h
            r4.<init>(r2, r3)
            r1.f66140d = r4
            nj.p r3 = new nj.p
            r4 = 0
            r3.<init>(r1, r4)
            tj.c$h r4 = new tj.c$h
            r4.<init>(r2, r3)
            r1.f66141e = r4
            return
    }

    @Override // p288nj.m, p288nj.l
    public final java.util.Collection b(p087dj.f r3, Mi.c r4) {
            r2 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r4, r0)
            vi.l<java.lang.Object>[] r4 = p288nj.q.f66137f
            r0 = 1
            r4 = r4[r0]
            tj.i r2 = r2.f66141e
            java.lang.Object r2 = D1.v.f(r2, r4)
            java.util.List r2 = (java.util.List) r2
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            Dj.d r4 = new Dj.d
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L22:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r2.next()
            r1 = r0
            Ei.U r1 = (Ei.U) r1
            dj.f r1 = r1.getName()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L22
            r4.add(r0)
            goto L22
        L3d:
            return r4
    }

    @Override // p288nj.m, p288nj.o
    public final java.util.Collection d(p288nj.d r2, p308oi.l r3) {
            r1 = this;
            java.lang.String r3 = "kindFilter"
            kotlin.jvm.internal.l.g(r2, r3)
            r2 = 0
            vi.l<java.lang.Object>[] r3 = p288nj.q.f66137f
            r2 = r3[r2]
            tj.i r0 = r1.f66140d
            java.lang.Object r2 = D1.v.f(r0, r2)
            java.util.List r2 = (java.util.List) r2
            java.util.Collection r2 = (java.util.Collection) r2
            r0 = 1
            r3 = r3[r0]
            tj.i r1 = r1.f66141e
            java.lang.Object r1 = D1.v.f(r1, r3)
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r1 = p042bi.v.u0(r1, r2)
            return r1
    }

    @Override // p288nj.m, p288nj.l
    public final java.util.Collection f(p087dj.f r3, Mi.a r4) {
            r2 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r4, r0)
            vi.l<java.lang.Object>[] r4 = p288nj.q.f66137f
            r0 = 0
            r4 = r4[r0]
            tj.i r2 = r2.f66140d
            java.lang.Object r2 = D1.v.f(r2, r4)
            java.util.List r2 = (java.util.List) r2
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            Dj.d r4 = new Dj.d
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L22:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r2.next()
            r1 = r0
            Ei.a0 r1 = (Ei.a0) r1
            dj.f r1 = r1.getName()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L22
            r4.add(r0)
            goto L22
        L3d:
            return r4
    }

    @Override // p288nj.m, p288nj.o
    public final Ei.InterfaceC1075h g(p087dj.f r1, Mi.a r2) {
            r0 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            return r0
    }
}
