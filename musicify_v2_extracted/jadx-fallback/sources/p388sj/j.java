package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends Hi.AbstractC1205d implements Ei.InterfaceC1078k {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final sj.j.b f75722H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Ei.Z<sj.j.a> f75723L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final sj.j.c f75724M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final Ei.InterfaceC1078k f75725Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p408tj.j<Ei.InterfaceC1071d> f75726T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p408tj.i<java.util.Collection<Ei.InterfaceC1071d>> f75727U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final p408tj.j<Ei.InterfaceC1072e> f75728V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final p408tj.i<java.util.Collection<Ei.InterfaceC1072e>> f75729W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final p408tj.j<Ei.l0<p426uj.H>> f75730X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final qj.H.a f75731Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final Fi.g f75732Z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Yi.b f75733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p021aj.a f75734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ei.b0 f75735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p087dj.b f75736h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Ei.B f75737j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Ei.AbstractC1083p f75738k;
    public final Ei.EnumC1073f l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p348qj.C6251n f75739x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p288nj.m f75740y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends p388sj.q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final vj.g f75741g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final p408tj.i<java.util.Collection<Ei.InterfaceC1078k>> f75742h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final p408tj.i<java.util.Collection<p426uj.AbstractC6333z>> f75743i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ p388sj.j f75744j;

        public a(p388sj.j r8, vj.g r9) {
                r7 = this;
                java.lang.String r0 = "kotlinTypeRefiner"
                kotlin.jvm.internal.l.g(r9, r0)
                r7.f75744j = r8
                qj.n r2 = r8.f75739x
                Yi.b r0 = r8.f75733e
                java.util.List<Yi.h> r3 = r0.f27041Q
                java.lang.String r1 = "getFunctionList(...)"
                kotlin.jvm.internal.l.f(r3, r1)
                java.util.List<Yi.m> r4 = r0.f27042T
                java.lang.String r1 = "getPropertyList(...)"
                kotlin.jvm.internal.l.f(r4, r1)
                java.util.List<Yi.q> r5 = r0.f27043U
                java.lang.String r1 = "getTypeAliasList(...)"
                kotlin.jvm.internal.l.f(r5, r1)
                java.util.List<java.lang.Integer> r0 = r0.l
                java.lang.String r1 = "getNestedClassNameList(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                qj.n r8 = r8.f75739x
                aj.c r8 = r8.f74462b
                java.util.ArrayList r1 = new java.util.ArrayList
                r6 = 10
                int r6 = p042bi.p.A(r0, r6)
                r1.<init>(r6)
                java.util.Iterator r0 = r0.iterator()
            L3c:
                boolean r6 = r0.hasNext()
                if (r6 == 0) goto L54
                java.lang.Object r6 = r0.next()
                java.lang.Number r6 = (java.lang.Number) r6
                int r6 = r6.intValue()
                dj.f r6 = p348qj.F.b(r8, r6)
                r1.add(r6)
                goto L3c
            L54:
                sj.g r6 = new sj.g
                r8 = 0
                r6.<init>(r1, r8)
                r1 = r7
                r1.<init>(r2, r3, r4, r5, r6)
                r1.f75741g = r9
                qj.n r7 = r1.f75756b
                qj.l r7 = r7.f74461a
                tj.c r7 = r7.f74441a
                sj.h r8 = new sj.h
                r8.<init>(r1)
                r7.getClass()
                tj.c$h r9 = new tj.c$h
                r9.<init>(r7, r8)
                r1.f75742h = r9
                qj.n r7 = r1.f75756b
                qj.l r7 = r7.f74461a
                tj.c r7 = r7.f74441a
                com.apple.android.music.library3.b0 r8 = new com.apple.android.music.library3.b0
                r9 = 1
                r8.<init>(r1, r9)
                r7.getClass()
                tj.c$h r9 = new tj.c$h
                r9.<init>(r7, r8)
                r1.f75743i = r9
                return
        }

        @Override // p388sj.q, p288nj.m, p288nj.l
        public final java.util.Collection b(p087dj.f r2, Mi.c r3) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "location"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.s(r2, r3)
                java.util.Collection r1 = super.b(r2, r3)
                return r1
        }

        @Override // p288nj.m, p288nj.o
        public final java.util.Collection<Ei.InterfaceC1078k> d(p288nj.d r1, p308oi.l<? super p087dj.f, java.lang.Boolean> r2) {
                r0 = this;
                java.lang.String r2 = "kindFilter"
                kotlin.jvm.internal.l.g(r1, r2)
                tj.i<java.util.Collection<Ei.k>> r0 = r0.f75742h
                java.lang.Object r0 = r0.invoke()
                java.util.Collection r0 = (java.util.Collection) r0
                return r0
        }

        @Override // p388sj.q, p288nj.m, p288nj.l
        public final java.util.Collection<Ei.a0> f(p087dj.f r2, Mi.a r3) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "location"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.s(r2, r3)
                java.util.Collection r1 = super.f(r2, r3)
                return r1
        }

        @Override // p388sj.q, p288nj.m, p288nj.o
        public final Ei.InterfaceC1075h g(p087dj.f r2, Mi.a r3) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "location"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.s(r2, r3)
                sj.j r0 = r1.f75744j
                sj.j$c r0 = r0.f75724M
                if (r0 == 0) goto L1e
                tj.h<dj.f, Ei.e> r0 = r0.f75748b
                java.lang.Object r0 = r0.invoke(r2)
                Ei.e r0 = (Ei.InterfaceC1072e) r0
                if (r0 == 0) goto L1e
                return r0
            L1e:
                Ei.h r1 = super.g(r2, r3)
                return r1
        }

        @Override // p388sj.q
        public final void h(java.util.ArrayList r4, p308oi.l r5) {
                r3 = this;
                sj.j r3 = r3.f75744j
                sj.j$c r3 = r3.f75724M
                if (r3 == 0) goto L36
                java.util.LinkedHashMap r5 = r3.f75747a
                java.util.Set r5 = r5.keySet()
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Iterator r5 = r5.iterator()
            L17:
                boolean r1 = r5.hasNext()
                if (r1 == 0) goto L37
                java.lang.Object r1 = r5.next()
                dj.f r1 = (p087dj.f) r1
                java.lang.String r2 = "name"
                kotlin.jvm.internal.l.g(r1, r2)
                tj.h<dj.f, Ei.e> r2 = r3.f75748b
                java.lang.Object r1 = r2.invoke(r1)
                Ei.e r1 = (Ei.InterfaceC1072e) r1
                if (r1 == 0) goto L17
                r0.add(r1)
                goto L17
            L36:
                r0 = 0
            L37:
                if (r0 != 0) goto L3b
                bi.x r0 = p042bi.x.f36258a
            L3b:
                r4.addAll(r0)
                return
        }

        @Override // p388sj.q
        public final void j(p087dj.f r8, java.util.ArrayList r9) {
                r7 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r8, r0)
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                tj.i<java.util.Collection<uj.z>> r0 = r7.f75743i
                java.lang.Object r0 = r0.invoke()
                java.util.Collection r0 = (java.util.Collection) r0
                java.util.Iterator r0 = r0.iterator()
            L16:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L30
                java.lang.Object r1 = r0.next()
                uj.z r1 = (p426uj.AbstractC6333z) r1
                nj.l r1 = r1.l()
                Mi.c r2 = Mi.c.FOR_ALREADY_TRACKED
                java.util.Collection r1 = r1.f(r8, r2)
                r3.addAll(r1)
                goto L16
            L30:
                qj.n r0 = r7.f75756b
                qj.l r1 = r0.f74461a
                Gi.a r1 = r1.f74453n
                sj.j r2 = r7.f75744j
                java.util.Collection r1 = r1.d(r8, r2)
                r9.addAll(r1)
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>(r9)
                qj.l r0 = r0.f74461a
                vj.n r0 = r0.f74456q
                gj.l r1 = r0.a()
                sj.i r6 = new sj.i
                r6.<init>(r9)
                sj.j r5 = r7.f75744j
                r2 = r8
                r1.h(r2, r3, r4, r5, r6)
                return
        }

        @Override // p388sj.q
        public final void k(p087dj.f r8, java.util.ArrayList r9) {
                r7 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r8, r0)
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                tj.i<java.util.Collection<uj.z>> r0 = r7.f75743i
                java.lang.Object r0 = r0.invoke()
                java.util.Collection r0 = (java.util.Collection) r0
                java.util.Iterator r0 = r0.iterator()
            L16:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L30
                java.lang.Object r1 = r0.next()
                uj.z r1 = (p426uj.AbstractC6333z) r1
                nj.l r1 = r1.l()
                Mi.c r2 = Mi.c.FOR_ALREADY_TRACKED
                java.util.Collection r1 = r1.b(r8, r2)
                r3.addAll(r1)
                goto L16
            L30:
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>(r9)
                qj.n r0 = r7.f75756b
                qj.l r0 = r0.f74461a
                vj.n r0 = r0.f74456q
                gj.l r1 = r0.a()
                sj.i r6 = new sj.i
                r6.<init>(r9)
                sj.j r5 = r7.f75744j
                r2 = r8
                r1.h(r2, r3, r4, r5, r6)
                return
        }

        @Override // p388sj.q
        public final p087dj.b l(p087dj.f r2) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                sj.j r1 = r1.f75744j
                dj.b r1 = r1.f75736h
                dj.b r1 = r1.d(r2)
                return r1
        }

        @Override // p388sj.q
        public final java.util.Set<p087dj.f> n() {
                r2 = this;
                sj.j r2 = r2.f75744j
                sj.j$b r2 = r2.f75722H
                java.util.List r2 = r2.l()
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
                r0.<init>()
                java.util.Iterator r2 = r2.iterator()
            L13:
                boolean r1 = r2.hasNext()
                if (r1 == 0) goto L31
                java.lang.Object r1 = r2.next()
                uj.z r1 = (p426uj.AbstractC6333z) r1
                nj.l r1 = r1.l()
                java.util.Set r1 = r1.e()
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                if (r1 != 0) goto L2d
                r2 = 0
                return r2
            L2d:
                p042bi.s.D(r1, r0)
                goto L13
            L31:
                return r0
        }

        @Override // p388sj.q
        public final java.util.Set<p087dj.f> o() {
                r4 = this;
                sj.j r0 = r4.f75744j
                sj.j$b r1 = r0.f75722H
                java.util.List r1 = r1.l()
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
                r2.<init>()
                java.util.Iterator r1 = r1.iterator()
            L13:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L2d
                java.lang.Object r3 = r1.next()
                uj.z r3 = (p426uj.AbstractC6333z) r3
                nj.l r3 = r3.l()
                java.util.Set r3 = r3.a()
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                p042bi.s.D(r3, r2)
                goto L13
            L2d:
                qj.n r4 = r4.f75756b
                qj.l r4 = r4.f74461a
                Gi.a r4 = r4.f74453n
                java.util.Collection r4 = r4.c(r0)
                r2.addAll(r4)
                return r2
        }

        @Override // p388sj.q
        public final java.util.Set<p087dj.f> p() {
                r2 = this;
                sj.j r2 = r2.f75744j
                sj.j$b r2 = r2.f75722H
                java.util.List r2 = r2.l()
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
                r0.<init>()
                java.util.Iterator r2 = r2.iterator()
            L13:
                boolean r1 = r2.hasNext()
                if (r1 == 0) goto L2d
                java.lang.Object r1 = r2.next()
                uj.z r1 = (p426uj.AbstractC6333z) r1
                nj.l r1 = r1.l()
                java.util.Set r1 = r1.c()
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                p042bi.s.D(r1, r0)
                goto L13
            L2d:
                return r0
        }

        @Override // p388sj.q
        public final boolean r(p388sj.v r2) {
                r1 = this;
                qj.n r0 = r1.f75756b
                qj.l r0 = r0.f74461a
                Gi.c r0 = r0.f74454o
                sj.j r1 = r1.f75744j
                boolean r1 = r0.a(r1, r2)
                return r1
        }

        public final void s(p087dj.f r2, Mi.a r3) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "location"
                kotlin.jvm.internal.l.g(r3, r0)
                qj.n r0 = r1.f75756b
                qj.l r0 = r0.f74461a
                Mi.b r0 = r0.f74449i
                sj.j r1 = r1.f75744j
                E1.C1059s.e(r0, r3, r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends p426uj.AbstractC6310b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p408tj.i<java.util.List<Ei.g0>> f75745c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p388sj.j f75746d;

        public b(p388sj.j r4) {
                r3 = this;
                r3.f75746d = r4
                qj.n r0 = r4.f75739x
                qj.l r0 = r0.f74461a
                tj.c r0 = r0.f74441a
                r3.<init>(r0)
                qj.n r0 = r4.f75739x
                qj.l r0 = r0.f74461a
                tj.c r0 = r0.f74441a
                Ri.d r1 = new Ri.d
                r2 = 1
                r1.<init>(r4, r2)
                r0.getClass()
                tj.c$h r4 = new tj.c$h
                r4.<init>(r0, r1)
                r3.f75745c = r4
                return
        }

        @Override // p426uj.AbstractC6310b, p426uj.Y
        public final Ei.InterfaceC1075h d() {
                r0 = this;
                sj.j r0 = r0.f75746d
                return r0
        }

        @Override // p426uj.Y
        public final boolean e() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // p426uj.AbstractC6314f
        public final java.util.Collection<p426uj.AbstractC6333z> g() {
                r8 = this;
                sj.j r8 = r8.f75746d
                Yi.b r0 = r8.f75733e
                qj.n r1 = r8.f75739x
                aj.g r2 = r1.f74464d
                java.lang.String r3 = "<this>"
                kotlin.jvm.internal.l.g(r0, r3)
                java.util.List<Yi.p> r3 = r0.f27062h
                r4 = r3
                java.util.Collection r4 = (java.util.Collection) r4
                boolean r4 = r4.isEmpty()
                r5 = 0
                if (r4 != 0) goto L1a
                goto L1b
            L1a:
                r3 = r5
            L1b:
                r4 = 10
                if (r3 != 0) goto L50
                java.util.List<java.lang.Integer> r0 = r0.f27065j
                java.lang.String r3 = "getSupertypeIdList(...)"
                kotlin.jvm.internal.l.f(r0, r3)
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.ArrayList r3 = new java.util.ArrayList
                int r6 = p042bi.p.A(r0, r4)
                r3.<init>(r6)
                java.util.Iterator r0 = r0.iterator()
            L35:
                boolean r6 = r0.hasNext()
                if (r6 == 0) goto L50
                java.lang.Object r6 = r0.next()
                java.lang.Integer r6 = (java.lang.Integer) r6
                kotlin.jvm.internal.l.d(r6)
                int r6 = r6.intValue()
                Yi.p r6 = r2.a(r6)
                r3.add(r6)
                goto L35
            L50:
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.ArrayList r0 = new java.util.ArrayList
                int r2 = p042bi.p.A(r3, r4)
                r0.<init>(r2)
                java.util.Iterator r2 = r3.iterator()
            L5f:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L75
                java.lang.Object r3 = r2.next()
                Yi.p r3 = (Yi.p) r3
                qj.N r6 = r1.f74468h
                uj.z r3 = r6.g(r3)
                r0.add(r3)
                goto L5f
            L75:
                qj.l r2 = r1.f74461a
                Gi.a r2 = r2.f74453n
                java.util.Collection r2 = r2.b(r8)
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.ArrayList r0 = p042bi.v.u0(r2, r0)
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                java.util.Iterator r3 = r0.iterator()
            L8c:
                boolean r6 = r3.hasNext()
                if (r6 == 0) goto Lae
                java.lang.Object r6 = r3.next()
                uj.z r6 = (p426uj.AbstractC6333z) r6
                uj.Y r6 = r6.n0()
                Ei.h r6 = r6.d()
                boolean r7 = r6 instanceof Ei.H.b
                if (r7 == 0) goto La7
                Ei.H$b r6 = (Ei.H.b) r6
                goto La8
            La7:
                r6 = r5
            La8:
                if (r6 == 0) goto L8c
                r2.add(r6)
                goto L8c
            Lae:
                boolean r3 = r2.isEmpty()
                if (r3 != 0) goto Lf7
                qj.l r1 = r1.f74461a
                qj.r r1 = r1.f74448h
                java.util.ArrayList r3 = new java.util.ArrayList
                int r4 = p042bi.p.A(r2, r4)
                r3.<init>(r4)
                java.util.Iterator r2 = r2.iterator()
            Lc5:
                boolean r4 = r2.hasNext()
                if (r4 == 0) goto Lf4
                java.lang.Object r4 = r2.next()
                Ei.H$b r4 = (Ei.H.b) r4
                dj.b r5 = p232kj.d.f(r4)
                if (r5 == 0) goto Le3
                dj.c r5 = r5.a()
                if (r5 == 0) goto Le3
                dj.d r5 = r5.f56897a
                java.lang.String r5 = r5.f56900a
                if (r5 != 0) goto Lf0
            Le3:
                dj.f r4 = r4.getName()
                java.lang.String r5 = r4.e()
                java.lang.String r4 = "asString(...)"
                kotlin.jvm.internal.l.f(r5, r4)
            Lf0:
                r3.add(r5)
                goto Lc5
            Lf4:
                r1.b(r8, r3)
            Lf7:
                java.util.List r8 = p042bi.v.M0(r0)
                java.util.Collection r8 = (java.util.Collection) r8
                return r8
        }

        @Override // p426uj.Y
        public final java.util.List<Ei.g0> getParameters() {
                r0 = this;
                tj.i<java.util.List<Ei.g0>> r0 = r0.f75745c
                java.lang.Object r0 = r0.invoke()
                java.util.List r0 = (java.util.List) r0
                return r0
        }

        @Override // p426uj.AbstractC6314f
        public final Ei.e0 k() {
                r0 = this;
                Ei.e0$a r0 = Ei.e0.a.f3436a
                return r0
        }

        @Override // p426uj.AbstractC6310b
        public final Ei.InterfaceC1072e p() {
                r0 = this;
                sj.j r0 = r0.f75746d
                return r0
        }

        public final java.lang.String toString() {
                r1 = this;
                sj.j r1 = r1.f75746d
                dj.f r1 = r1.getName()
                java.lang.String r1 = r1.f56905a
                java.lang.String r0 = "toString(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.LinkedHashMap f75747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p408tj.h<p087dj.f, Ei.InterfaceC1072e> f75748b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p408tj.i<java.util.Set<p087dj.f>> f75749c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p388sj.j f75750d;

        public c(p388sj.j r6) {
                r5 = this;
                r5.<init>()
                r5.f75750d = r6
                Yi.b r0 = r6.f75733e
                java.util.List<Yi.f> r0 = r0.f27044V
                java.lang.String r1 = "getEnumEntryList(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                r1 = 10
                int r1 = p042bi.p.A(r0, r1)
                int r1 = p042bi.G.n(r1)
                r2 = 16
                if (r1 >= r2) goto L1f
                r1 = r2
            L1f:
                java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                r2.<init>(r1)
                java.util.Iterator r0 = r0.iterator()
            L28:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L43
                java.lang.Object r1 = r0.next()
                r3 = r1
                Yi.f r3 = (Yi.f) r3
                qj.n r4 = r6.f75739x
                aj.c r4 = r4.f74462b
                int r3 = r3.f27135d
                dj.f r3 = p348qj.F.b(r4, r3)
                r2.put(r3, r1)
                goto L28
            L43:
                r5.f75747a = r2
                sj.j r6 = r5.f75750d
                qj.n r0 = r6.f75739x
                qj.l r0 = r0.f74461a
                tj.c r0 = r0.f74441a
                sj.k r1 = new sj.k
                r1.<init>(r5, r6)
                tj.c$j r6 = r0.f(r1)
                r5.f75748b = r6
                sj.j r6 = r5.f75750d
                qj.n r6 = r6.f75739x
                qj.l r6 = r6.f74461a
                tj.c r6 = r6.f74441a
                Ri.g r0 = new Ri.g
                r1 = 1
                r0.<init>(r5, r1)
                r6.getClass()
                tj.c$h r1 = new tj.c$h
                r1.<init>(r6, r0)
                r5.f75749c = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.l<vj.g, sj.j.a> {
        @Override // p308oi.l
        public final sj.j.a invoke(vj.g r2) {
                r1 = this;
                vj.g r2 = (vj.g) r2
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.l.g(r2, r0)
                sj.j$a r0 = new sj.j$a
                java.lang.Object r1 = r1.receiver
                sj.j r1 = (p388sj.j) r1
                r0.<init>(r1, r2)
                return r0
        }
    }

    public j(p348qj.C6251n r19, Yi.b r20, p021aj.c r21, p021aj.a r22, Ei.b0 r23) {
            r18 = this;
            r1 = r18
            r0 = r19
            r7 = r20
            r3 = r21
            r6 = r22
            r8 = r23
            java.lang.String r2 = "outerContext"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "classProto"
            kotlin.jvm.internal.l.g(r7, r2)
            java.lang.String r2 = "nameResolver"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "metadataVersion"
            kotlin.jvm.internal.l.g(r6, r2)
            java.lang.String r2 = "sourceElement"
            kotlin.jvm.internal.l.g(r8, r2)
            qj.l r2 = r0.f74461a
            tj.c r2 = r2.f74441a
            int r4 = r7.f27056e
            dj.b r4 = p348qj.F.a(r3, r4)
            dj.f r4 = r4.f()
            r1.<init>(r2, r4)
            r1.f75733e = r7
            r1.f75734f = r6
            r1.f75735g = r8
            int r2 = r7.f27056e
            dj.b r2 = p348qj.F.a(r3, r2)
            r1.f75736h = r2
            aj.b$b r2 = p021aj.b.f29154e
            int r4 = r7.f27054d
            java.lang.Object r2 = r2.c(r4)
            Yi.j r2 = (Yi.j) r2
            Ei.B r2 = p348qj.I.a(r2)
            r1.f75737j = r2
            aj.b$b r2 = p021aj.b.f29153d
            int r4 = r7.f27054d
            java.lang.Object r2 = r2.c(r4)
            Yi.w r2 = (Yi.w) r2
            Ei.p r2 = p348qj.J.a(r2)
            r1.f75738k = r2
            aj.b$b r2 = p021aj.b.f29155f
            int r4 = r7.f27054d
            java.lang.Object r2 = r2.c(r4)
            Yi.b$c r2 = (Yi.b.c) r2
            if (r2 != 0) goto L72
            r2 = -1
            goto L7a
        L72:
            int[] r4 = qj.I.a.f74402b
            int r2 = r2.ordinal()
            r2 = r4[r2]
        L7a:
            switch(r2) {
                case 1: goto L90;
                case 2: goto L8d;
                case 3: goto L8a;
                case 4: goto L87;
                case 5: goto L84;
                case 6: goto L81;
                case 7: goto L81;
                default: goto L7d;
            }
        L7d:
            Ei.f r2 = Ei.EnumC1073f.CLASS
        L7f:
            r11 = r2
            goto L93
        L81:
            Ei.f r2 = Ei.EnumC1073f.OBJECT
            goto L7f
        L84:
            Ei.f r2 = Ei.EnumC1073f.ANNOTATION_CLASS
            goto L7f
        L87:
            Ei.f r2 = Ei.EnumC1073f.ENUM_ENTRY
            goto L7f
        L8a:
            Ei.f r2 = Ei.EnumC1073f.ENUM_CLASS
            goto L7f
        L8d:
            Ei.f r2 = Ei.EnumC1073f.INTERFACE
            goto L7f
        L90:
            Ei.f r2 = Ei.EnumC1073f.CLASS
            goto L7f
        L93:
            r1.l = r11
            java.util.List<Yi.r> r2 = r7.f27060g
            java.lang.String r4 = "getTypeParameterList(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            aj.g r4 = new aj.g
            Yi.s r5 = r7.f27061g0
            java.lang.String r12 = "getTypeTable(...)"
            kotlin.jvm.internal.l.f(r5, r12)
            r4.<init>(r5)
            aj.h r5 = p021aj.h.f29181b
            Yi.v r5 = r7.f27064i0
            java.lang.String r12 = "getVersionRequirementTable(...)"
            kotlin.jvm.internal.l.f(r5, r12)
            aj.h r5 = aj.h.a.a(r5)
            qj.n r12 = r0.a(r1, r2, r3, r4, r5, r6)
            r13 = r0
            r1.f75739x = r12
            aj.b$a r0 = p021aj.b.f29161m
            int r2 = r7.f27054d
            java.lang.Boolean r0 = r0.c(r2)
            boolean r0 = r0.booleanValue()
            Ei.f r14 = Ei.EnumC1073f.ENUM_CLASS
            qj.l r15 = r12.f74461a
            if (r11 != r14) goto Lea
            if (r0 != 0) goto Le1
            qj.q r0 = r15.f74458s
            java.lang.Boolean r0 = r0.a()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto Ldf
            goto Le1
        Ldf:
            r0 = 0
            goto Le2
        Le1:
            r0 = 1
        Le2:
            nj.q r2 = new nj.q
            tj.c r3 = r15.f74441a
            r2.<init>(r3, r1, r0)
            goto Lec
        Lea:
            nj.l$b r2 = nj.l.b.f66134b
        Lec:
            r1.f75740y = r2
            sj.j$b r0 = new sj.j$b
            r0.<init>(r1)
            r1.f75722H = r0
            Ei.Z$a r16 = Ei.Z.f3425e
            tj.c r0 = r15.f74441a
            vj.n r2 = r15.f74456q
            vj.g r2 = r2.b()
            r3 = r0
            sj.j$d r0 = new sj.j$d
            java.lang.String r5 = "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V"
            r6 = 0
            r1 = 1
            r4 = r3
            java.lang.Class<sj.j$a> r3 = sj.j.a.class
            r17 = r4
            java.lang.String r4 = "<init>"
            r9 = r2
            r10 = r17
            r2 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r6 = r2
            r16.getClass()
            java.lang.String r1 = "storageManager"
            kotlin.jvm.internal.l.g(r10, r1)
            java.lang.String r1 = "kotlinTypeRefinerForOwnerModule"
            kotlin.jvm.internal.l.g(r9, r1)
            Ei.Z r1 = new Ei.Z
            r1.<init>(r6, r10, r0, r9)
            r6.f75723L = r1
            r0 = 0
            if (r11 != r14) goto L133
            sj.j$c r1 = new sj.j$c
            r1.<init>(r6)
            goto L134
        L133:
            r1 = r0
        L134:
            r6.f75724M = r1
            Ei.k r1 = r13.f74463c
            r6.f75725Q = r1
            tj.c r9 = r15.f74441a
            nj.r r2 = new nj.r
            r3 = 1
            r2.<init>(r6, r3)
            r9.getClass()
            tj.c$f r4 = new tj.c$f
            r4.<init>(r9, r2)
            r6.f75726T = r4
            Di.o r2 = new Di.o
            r2.<init>(r6, r3)
            r9.getClass()
            tj.c$h r3 = new tj.c$h
            r3.<init>(r9, r2)
            r6.f75727U = r3
            sj.d r2 = new sj.d
            r3 = 0
            r2.<init>(r6, r3)
            r9.getClass()
            tj.c$f r3 = new tj.c$f
            r3.<init>(r9, r2)
            r6.f75728V = r3
            Ni.y r2 = new Ni.y
            r3 = 1
            r2.<init>(r6, r3)
            r9.getClass()
            tj.c$h r3 = new tj.c$h
            r3.<init>(r9, r2)
            r6.f75729W = r3
            sj.e r2 = new sj.e
            r3 = 0
            r2.<init>(r6, r3)
            r9.getClass()
            tj.c$f r3 = new tj.c$f
            r3.<init>(r9, r2)
            r6.f75730X = r3
            r2 = r0
            qj.H$a r0 = new qj.H$a
            boolean r3 = r1 instanceof p388sj.j
            if (r3 == 0) goto L195
            sj.j r1 = (p388sj.j) r1
            goto L196
        L195:
            r1 = r2
        L196:
            if (r1 == 0) goto L19c
            qj.H$a r1 = r1.f75731Y
            r5 = r1
            goto L19d
        L19c:
            r5 = r2
        L19d:
            aj.g r3 = r12.f74464d
            aj.c r2 = r12.f74462b
            r1 = r7
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f75731Y = r0
            aj.b$a r0 = p021aj.b.f29152c
            int r1 = r1.f27054d
            java.lang.Boolean r0 = r0.c(r1)
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L1b9
            Fi.g$a$a r0 = Fi.g.a.f4448a
            goto L1c4
        L1b9:
            sj.y r0 = new sj.y
            sj.f r1 = new sj.f
            r3 = 0
            r1.<init>(r6, r3)
            r0.<init>(r9, r1)
        L1c4:
            r6.f75732Z = r0
            return
    }

    @Override // Ei.InterfaceC1076i
    public final boolean A() {
            r1 = this;
            aj.b$a r0 = p021aj.b.f29156g
            Yi.b r1 = r1.f75733e
            int r1 = r1.f27054d
            java.lang.Boolean r1 = r0.c(r1)
            boolean r1 = r1.booleanValue()
            return r1
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.InterfaceC1071d F() {
            r0 = this;
            tj.j<Ei.d> r0 = r0.f75726T
            java.lang.Object r0 = r0.invoke()
            Ei.d r0 = (Ei.InterfaceC1071d) r0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean G0() {
            r1 = this;
            aj.b$a r0 = p021aj.b.f29157h
            Yi.b r1 = r1.f75733e
            int r1 = r1.f27054d
            java.lang.Boolean r1 = r0.c(r1)
            boolean r1 = r1.booleanValue()
            return r1
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.l0<p426uj.H> T() {
            r0 = this;
            tj.j<Ei.l0<uj.H>> r0 = r0.f75730X
            java.lang.Object r0 = r0.invoke()
            Ei.l0 r0 = (Ei.l0) r0
            return r0
    }

    public final sj.j.a U() {
            r1 = this;
            qj.n r0 = r1.f75739x
            qj.l r0 = r0.f74461a
            vj.n r0 = r0.f74456q
            vj.g r0 = r0.b()
            Ei.Z<sj.j$a> r1 = r1.f75723L
            nj.l r1 = r1.a(r0)
            sj.j$a r1 = (sj.j.a) r1
            return r1
    }

    @Override // Ei.A
    public final boolean X() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.AbstractC1205d, Ei.InterfaceC1072e
    public final java.util.List<Ei.X> Y() {
            r8 = this;
            qj.n r0 = r8.f75739x
            aj.g r1 = r0.f74464d
            Yi.b r2 = r8.f75733e
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.l.g(r2, r3)
            java.util.List<Yi.p> r3 = r2.f27070y
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            r5 = 0
            if (r4 != 0) goto L18
            goto L19
        L18:
            r3 = r5
        L19:
            r4 = 10
            if (r3 != 0) goto L4e
            java.util.List<java.lang.Integer> r2 = r2.f27038H
            java.lang.String r3 = "getContextReceiverTypeIdList(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            int r6 = p042bi.p.A(r2, r4)
            r3.<init>(r6)
            java.util.Iterator r2 = r2.iterator()
        L33:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L4e
            java.lang.Object r6 = r2.next()
            java.lang.Integer r6 = (java.lang.Integer) r6
            kotlin.jvm.internal.l.d(r6)
            int r6 = r6.intValue()
            Yi.p r6 = r1.a(r6)
            r3.add(r6)
            goto L33
        L4e:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = p042bi.p.A(r3, r4)
            r1.<init>(r2)
            java.util.Iterator r2 = r3.iterator()
        L5d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L83
            java.lang.Object r3 = r2.next()
            Yi.p r3 = (Yi.p) r3
            qj.N r4 = r0.f74468h
            uj.z r3 = r4.g(r3)
            Hi.W r4 = new Hi.W
            Ei.X r6 = r8.H0()
            oj.a r7 = new oj.a
            r7.<init>(r8, r3, r5)
            Fi.g$a$a r3 = Fi.g.a.f4448a
            r4.<init>(r6, r7, r3)
            r1.add(r4)
            goto L5d
        L83:
            return r1
    }

    @Override // Ei.InterfaceC1072e
    public final boolean Z() {
            r1 = this;
            aj.b$b r0 = p021aj.b.f29155f
            Yi.b r1 = r1.f75733e
            int r1 = r1.f27054d
            java.lang.Object r1 = r0.c(r1)
            Yi.b$c r0 = Yi.b.c.COMPANION_OBJECT
            if (r1 != r0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // Ei.InterfaceC1072e
    public final boolean c0() {
            r1 = this;
            aj.b$a r0 = p021aj.b.l
            Yi.b r1 = r1.f75733e
            int r1 = r1.f27054d
            java.lang.Boolean r1 = r0.c(r1)
            boolean r1 = r1.booleanValue()
            return r1
    }

    @Override // Ei.InterfaceC1078k
    public final Ei.InterfaceC1078k d() {
            r0 = this;
            Ei.k r0 = r0.f75725Q
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final java.util.Collection<Ei.InterfaceC1071d> f() {
            r0 = this;
            tj.i<java.util.Collection<Ei.d>> r0 = r0.f75727U
            java.lang.Object r0 = r0.invoke()
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
            r0 = this;
            Fi.g r0 = r0.f75732Z
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.EnumC1073f getKind() {
            r0 = this;
            Ei.f r0 = r0.l
            return r0
    }

    @Override // Ei.InterfaceC1072e, Ei.A, Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
            r0 = this;
            Ei.p r0 = r0.f75738k
            return r0
    }

    @Override // Ei.InterfaceC1081n
    public final Ei.b0 h() {
            r0 = this;
            Ei.b0 r0 = r0.f75735g
            return r0
    }

    @Override // Ei.A
    public final boolean h0() {
            r1 = this;
            aj.b$a r0 = p021aj.b.f29159j
            Yi.b r1 = r1.f75733e
            int r1 = r1.f27054d
            java.lang.Boolean r1 = r0.c(r1)
            boolean r1 = r1.booleanValue()
            return r1
    }

    @Override // Ei.InterfaceC1075h
    public final p426uj.Y i() {
            r0 = this;
            sj.j$b r0 = r0.f75722H
            return r0
    }

    @Override // Ei.A
    public final boolean isExternal() {
            r1 = this;
            aj.b$a r0 = p021aj.b.f29158i
            Yi.b r1 = r1.f75733e
            int r1 = r1.f27054d
            java.lang.Boolean r1 = r0.c(r1)
            boolean r1 = r1.booleanValue()
            return r1
    }

    @Override // Ei.InterfaceC1072e
    public final boolean isInline() {
            r3 = this;
            aj.b$a r0 = p021aj.b.f29160k
            Yi.b r1 = r3.f75733e
            int r1 = r1.f27054d
            java.lang.Boolean r0 = r0.c(r1)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L29
            aj.a r3 = r3.f75734f
            int r0 = r3.f29132b
            r1 = 1
            if (r0 >= r1) goto L18
            goto L28
        L18:
            if (r0 <= r1) goto L1b
            goto L29
        L1b:
            r0 = 4
            int r2 = r3.f29133c
            if (r2 >= r0) goto L21
            goto L28
        L21:
            if (r2 <= r0) goto L24
            goto L29
        L24:
            int r3 = r3.f29134d
            if (r3 > r1) goto L29
        L28:
            return r1
        L29:
            r3 = 0
            return r3
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l j0() {
            r0 = this;
            nj.m r0 = r0.f75740y
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.InterfaceC1072e k0() {
            r0 = this;
            tj.j<Ei.e> r0 = r0.f75728V
            java.lang.Object r0 = r0.invoke()
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            return r0
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1076i
    public final java.util.List<Ei.g0> n() {
            r0 = this;
            qj.n r0 = r0.f75739x
            qj.N r0 = r0.f74468h
            java.util.List r0 = r0.b()
            return r0
    }

    public final p426uj.H n0(p087dj.f r5) {
            r4 = this;
            sj.j$a r4 = r4.U()
            Mi.c r0 = Mi.c.FROM_DESERIALIZATION
            java.util.Collection r4 = r4.b(r5, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
            r5 = 0
            r0 = 0
            r1 = r5
        L13:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r4.next()
            r3 = r2
            Ei.U r3 = (Ei.U) r3
            Ei.X r3 = r3.O()
            if (r3 != 0) goto L13
            if (r0 == 0) goto L2a
        L28:
            r1 = r5
            goto L30
        L2a:
            r0 = 1
            r1 = r2
            goto L13
        L2d:
            if (r0 != 0) goto L30
            goto L28
        L30:
            Ei.U r1 = (Ei.U) r1
            if (r1 == 0) goto L38
            uj.z r5 = r1.getType()
        L38:
            uj.H r5 = (p426uj.H) r5
            return r5
    }

    @Override // Ei.InterfaceC1072e, Ei.A
    public final Ei.B p() {
            r0 = this;
            Ei.B r0 = r0.f75737j
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean q() {
            r3 = this;
            aj.b$a r0 = p021aj.b.f29160k
            Yi.b r1 = r3.f75733e
            int r1 = r1.f27054d
            java.lang.Boolean r0 = r0.c(r1)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1c
            r0 = 4
            r1 = 2
            aj.a r3 = r3.f75734f
            r2 = 1
            boolean r3 = r3.a(r2, r0, r1)
            if (r3 == 0) goto L1c
            return r2
        L1c:
            r3 = 0
            return r3
    }

    @Override // Hi.J
    public final p288nj.l t(vj.g r2) {
            r1 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r2, r0)
            Ei.Z<sj.j$a> r1 = r1.f75723L
            nj.l r1 = r1.a(r2)
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "deserialized "
            r0.<init>(r1)
            boolean r1 = r2.h0()
            if (r1 == 0) goto L10
            java.lang.String r1 = "expect "
            goto L12
        L10:
            java.lang.String r1 = ""
        L12:
            r0.append(r1)
            java.lang.String r1 = "class "
            r0.append(r1)
            dj.f r2 = r2.getName()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // Ei.InterfaceC1072e
    public final java.util.Collection<Ei.InterfaceC1072e> z() {
            r0 = this;
            tj.i<java.util.Collection<Ei.e>> r0 = r0.f75729W
            java.lang.Object r0 = r0.invoke()
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }
}
