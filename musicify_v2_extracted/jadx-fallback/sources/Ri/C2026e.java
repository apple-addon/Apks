package Ri;

/* JADX INFO: renamed from: Ri.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2026e implements p288nj.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f18376f = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qi.i f18377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ri.z f18378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ri.C f18379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.i f18380e;

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<Ri.e> r1 = Ri.C2026e.class
            java.lang.String r2 = "kotlinScopes"
            java.lang.String r3 = "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r1.g(r0)
            r1 = 1
            vi.l[] r1 = new p445vi.l[r1]
            r1[r4] = r0
            Ri.C2026e.f18376f = r1
            return
    }

    public C2026e(Qi.i r2, Ui.t r3, Ri.z r4) {
            r1 = this;
            java.lang.String r0 = "packageFragment"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f18377b = r2
            r1.f18378c = r4
            Ri.C r0 = new Ri.C
            r0.<init>(r2, r3, r4)
            r1.f18379d = r0
            Qi.c r2 = r2.f15907a
            tj.c r2 = r2.f15874a
            Ri.d r3 = new Ri.d
            r4 = 0
            r3.<init>(r1, r4)
            r2.getClass()
            tj.c$h r4 = new tj.c$h
            r4.<init>(r2, r3)
            r1.f18380e = r4
            return
    }

    @Override // p288nj.l
    public final java.util.Set<p087dj.f> a() {
            r5 = this;
            nj.l[] r0 = r5.h()
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            int r2 = r0.length
            r3 = 0
        Lb:
            if (r3 >= r2) goto L1b
            r4 = r0[r3]
            java.util.Set r4 = r4.a()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            p042bi.s.D(r4, r1)
            int r3 = r3 + 1
            goto Lb
        L1b:
            Ri.C r5 = r5.f18379d
            java.util.Set r5 = r5.a()
            java.util.Collection r5 = (java.util.Collection) r5
            r1.addAll(r5)
            return r1
    }

    @Override // p288nj.l
    public final java.util.Collection b(p087dj.f r5, Mi.c r6) {
            r4 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r6, r0)
            r4.i(r5, r6)
            nj.l[] r0 = r4.h()
            Ri.C r4 = r4.f18379d
            r4.b(r5, r6)
            bi.x r4 = p042bi.x.f36258a
            int r1 = r0.length
            r2 = 0
        L1a:
            if (r2 >= r1) goto L29
            r3 = r0[r2]
            java.util.Collection r3 = r3.b(r5, r6)
            java.util.Collection r4 = Cj.a.a(r4, r3)
            int r2 = r2 + 1
            goto L1a
        L29:
            if (r4 != 0) goto L2d
            bi.z r4 = p042bi.z.f36260a
        L2d:
            return r4
    }

    @Override // p288nj.l
    public final java.util.Set<p087dj.f> c() {
            r5 = this;
            nj.l[] r0 = r5.h()
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            int r2 = r0.length
            r3 = 0
        Lb:
            if (r3 >= r2) goto L1b
            r4 = r0[r3]
            java.util.Set r4 = r4.c()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            p042bi.s.D(r4, r1)
            int r3 = r3 + 1
            goto Lb
        L1b:
            Ri.C r5 = r5.f18379d
            java.util.Set r5 = r5.c()
            java.util.Collection r5 = (java.util.Collection) r5
            r1.addAll(r5)
            return r1
    }

    @Override // p288nj.o
    public final java.util.Collection<Ei.InterfaceC1078k> d(p288nj.d r5, p308oi.l<? super p087dj.f, java.lang.Boolean> r6) {
            r4 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r5, r0)
            nj.l[] r0 = r4.h()
            Ri.C r4 = r4.f18379d
            java.util.Collection r4 = r4.d(r5, r6)
            int r1 = r0.length
            r2 = 0
        L11:
            if (r2 >= r1) goto L20
            r3 = r0[r2]
            java.util.Collection r3 = r3.d(r5, r6)
            java.util.Collection r4 = Cj.a.a(r4, r3)
            int r2 = r2 + 1
            goto L11
        L20:
            if (r4 != 0) goto L24
            bi.z r4 = p042bi.z.f36260a
        L24:
            return r4
    }

    @Override // p288nj.l
    public final java.util.Set<p087dj.f> e() {
            r1 = this;
            nj.l[] r0 = r1.h()
            java.lang.Iterable r0 = p042bi.n.K(r0)
            java.util.HashSet r0 = p288nj.n.a(r0)
            if (r0 == 0) goto L1a
            Ri.C r1 = r1.f18379d
            java.util.Set r1 = r1.e()
            java.util.Collection r1 = (java.util.Collection) r1
            r0.addAll(r1)
            return r0
        L1a:
            r1 = 0
            return r1
    }

    @Override // p288nj.l
    public final java.util.Collection<Ei.a0> f(p087dj.f r5, Mi.a r6) {
            r4 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r6, r0)
            r4.i(r5, r6)
            nj.l[] r0 = r4.h()
            Ri.C r4 = r4.f18379d
            java.util.Collection r4 = r4.f(r5, r6)
            int r1 = r0.length
            r2 = 0
        L19:
            if (r2 >= r1) goto L28
            r3 = r0[r2]
            java.util.Collection r3 = r3.f(r5, r6)
            java.util.Collection r4 = Cj.a.a(r4, r3)
            int r2 = r2 + 1
            goto L19
        L28:
            if (r4 != 0) goto L2c
            bi.z r4 = p042bi.z.f36260a
        L2c:
            return r4
    }

    @Override // p288nj.o
    public final Ei.InterfaceC1075h g(p087dj.f r6, Mi.a r7) {
            r5 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r7, r0)
            r5.i(r6, r7)
            Ri.C r0 = r5.f18379d
            r0.getClass()
            r1 = 0
            Ei.e r0 = r0.v(r6, r1)
            if (r0 == 0) goto L1a
            return r0
        L1a:
            nj.l[] r5 = r5.h()
            int r0 = r5.length
            r2 = 0
        L20:
            if (r2 >= r0) goto L3f
            r3 = r5[r2]
            Ei.h r3 = r3.g(r6, r7)
            if (r3 == 0) goto L3c
            boolean r4 = r3 instanceof Ei.InterfaceC1076i
            if (r4 == 0) goto L3b
            r4 = r3
            Ei.A r4 = (Ei.A) r4
            boolean r4 = r4.h0()
            if (r4 == 0) goto L3b
            if (r1 != 0) goto L3c
            r1 = r3
            goto L3c
        L3b:
            return r3
        L3c:
            int r2 = r2 + 1
            goto L20
        L3f:
            return r1
    }

    public final p288nj.l[] h() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = Ri.C2026e.f18376f
            r1 = 0
            r0 = r0[r1]
            tj.i r2 = r2.f18380e
            java.lang.Object r2 = D1.v.f(r2, r0)
            nj.l[] r2 = (p288nj.l[]) r2
            return r2
    }

    public final void i(p087dj.f r2, Mi.a r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            Qi.i r0 = r1.f18377b
            Qi.c r0 = r0.f15907a
            Ri.z r1 = r1.f18378c
            Mi.b r0 = r0.f15886n
            E1.C1059s.f(r0, r3, r1, r2)
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "scope for "
            r0.<init>(r1)
            Ri.z r2 = r2.f18378c
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
