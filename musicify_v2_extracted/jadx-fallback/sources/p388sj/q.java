package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q extends p288nj.m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f75755f = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p348qj.C6251n f75756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final sj.q.a f75757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.i f75758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.j f75759e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        java.util.Set<p087dj.f> a();

        java.util.Collection b(p087dj.f r1, Mi.c r2);

        java.util.Set<p087dj.f> c();

        Ei.f0 d(p087dj.f r1);

        java.util.Set<p087dj.f> e();

        java.util.Collection f(p087dj.f r1, Mi.c r2);

        void g(java.util.ArrayList r1, p288nj.d r2, p308oi.l r3, Mi.c r4);
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements sj.q.a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final /* synthetic */ p445vi.l<java.lang.Object>[] f75760j = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.LinkedHashMap f75761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.LinkedHashMap f75762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.Object f75763c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p408tj.g<p087dj.f, java.util.Collection<Ei.a0>> f75764d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p408tj.g<p087dj.f, java.util.Collection<Ei.U>> f75765e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final p408tj.h<p087dj.f, Ei.f0> f75766f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final p408tj.i f75767g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final p408tj.i f75768h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ p388sj.q f75769i;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p308oi.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p109ej.b f75770a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ java.io.ByteArrayInputStream f75771b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p388sj.q f75772c;

            public a(p109ej.b r1, java.io.ByteArrayInputStream r2, p388sj.q r3) {
                    r0 = this;
                    r0.<init>()
                    r0.f75770a = r1
                    r0.f75771b = r2
                    r0.f75772c = r3
                    return
            }

            @Override // p308oi.a
            public final java.lang.Object invoke() {
                    r2 = this;
                    sj.q r0 = r2.f75772c
                    qj.n r0 = r0.f75756b
                    qj.l r0 = r0.f74461a
                    ej.f r0 = r0.f74455p
                    java.io.ByteArrayInputStream r1 = r2.f75771b
                    ej.b r2 = r2.f75770a
                    ej.p r2 = r2.c(r1, r0)
                    return r2
            }
        }

        static {
                kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
                java.lang.Class<sj.q$b> r1 = sj.q.b.class
                java.lang.String r2 = "functionNames"
                java.lang.String r3 = "getFunctionNames()Ljava/util/Set;"
                r4 = 0
                r0.<init>(r1, r2, r3, r4)
                kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
                vi.n r0 = r2.g(r0)
                java.lang.String r3 = "variableNames"
                java.lang.String r5 = "getVariableNames()Ljava/util/Set;"
                vi.n r1 = H4.a.c(r1, r3, r5, r4, r2)
                r2 = 2
                vi.l[] r2 = new p445vi.l[r2]
                r2[r4] = r0
                r0 = 1
                r2[r0] = r1
                sj.q.b.f75760j = r2
                return
        }

        public b(p388sj.q r5, java.util.List<Yi.h> r6, java.util.List<Yi.m> r7, java.util.List<Yi.q> r8) {
                r4 = this;
                r4.<init>()
                java.lang.String r0 = "functionList"
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = "propertyList"
                kotlin.jvm.internal.l.g(r7, r0)
                java.lang.String r0 = "typeAliasList"
                kotlin.jvm.internal.l.g(r8, r0)
                r4.f75769i = r5
                java.util.Collection r6 = (java.util.Collection) r6
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
                r0.<init>()
                java.util.Iterator r6 = r6.iterator()
            L21:
                boolean r1 = r6.hasNext()
                if (r1 == 0) goto L4e
                java.lang.Object r1 = r6.next()
                r2 = r1
                ej.p r2 = (p109ej.p) r2
                qj.n r3 = r5.f75756b
                aj.c r3 = r3.f74462b
                Yi.h r2 = (Yi.h) r2
                int r2 = r2.f27173f
                dj.f r2 = p348qj.F.b(r3, r2)
                java.lang.Object r3 = r0.get(r2)
                if (r3 != 0) goto L48
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                r0.put(r2, r3)
            L48:
                java.util.List r3 = (java.util.List) r3
                r3.add(r1)
                goto L21
            L4e:
                java.util.LinkedHashMap r5 = h(r0)
                r4.f75761a = r5
                java.util.Collection r7 = (java.util.Collection) r7
                java.lang.Iterable r7 = (java.lang.Iterable) r7
                sj.q r5 = r4.f75769i
                java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
                r6.<init>()
                java.util.Iterator r7 = r7.iterator()
            L63:
                boolean r0 = r7.hasNext()
                if (r0 == 0) goto L90
                java.lang.Object r0 = r7.next()
                r1 = r0
                ej.p r1 = (p109ej.p) r1
                qj.n r2 = r5.f75756b
                aj.c r2 = r2.f74462b
                Yi.m r1 = (Yi.m) r1
                int r1 = r1.f27237f
                dj.f r1 = p348qj.F.b(r2, r1)
                java.lang.Object r2 = r6.get(r1)
                if (r2 != 0) goto L8a
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r6.put(r1, r2)
            L8a:
                java.util.List r2 = (java.util.List) r2
                r2.add(r0)
                goto L63
            L90:
                java.util.LinkedHashMap r5 = h(r6)
                r4.f75762b = r5
                sj.q r5 = r4.f75769i
                qj.n r5 = r5.f75756b
                qj.l r5 = r5.f74461a
                qj.m r5 = r5.f74443c
                r5.getClass()
                java.util.Collection r8 = (java.util.Collection) r8
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                sj.q r5 = r4.f75769i
                java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
                r6.<init>()
                java.util.Iterator r7 = r8.iterator()
            Lb0:
                boolean r8 = r7.hasNext()
                if (r8 == 0) goto Ldd
                java.lang.Object r8 = r7.next()
                r0 = r8
                ej.p r0 = (p109ej.p) r0
                qj.n r1 = r5.f75756b
                aj.c r1 = r1.f74462b
                Yi.q r0 = (Yi.q) r0
                int r0 = r0.f27339e
                dj.f r0 = p348qj.F.b(r1, r0)
                java.lang.Object r1 = r6.get(r0)
                if (r1 != 0) goto Ld7
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r6.put(r0, r1)
            Ld7:
                java.util.List r1 = (java.util.List) r1
                r1.add(r8)
                goto Lb0
            Ldd:
                java.util.LinkedHashMap r5 = h(r6)
                java.lang.Object r5 = (java.lang.Object) r5
                r4.f75763c = r5
                sj.q r5 = r4.f75769i
                qj.n r5 = r5.f75756b
                qj.l r5 = r5.f74461a
                tj.c r5 = r5.f74441a
                Vi.t r6 = new Vi.t
                r7 = 1
                r6.<init>(r4, r7)
                tj.c$k r5 = r5.e(r6)
                r4.f75764d = r5
                sj.q r5 = r4.f75769i
                qj.n r5 = r5.f75756b
                qj.l r5 = r5.f74461a
                tj.c r5 = r5.f74441a
                Vi.u r6 = new Vi.u
                r7 = 2
                r6.<init>(r4, r7)
                tj.c$k r5 = r5.e(r6)
                r4.f75765e = r5
                sj.q r5 = r4.f75769i
                qj.n r5 = r5.f75756b
                qj.l r5 = r5.f74461a
                tj.c r5 = r5.f74441a
                sj.r r6 = new sj.r
                r7 = 0
                r6.<init>(r4, r7)
                tj.c$j r5 = r5.f(r6)
                r4.f75766f = r5
                sj.q r5 = r4.f75769i
                qj.n r6 = r5.f75756b
                qj.l r6 = r6.f74461a
                tj.c r6 = r6.f74441a
                Ri.o r7 = new Ri.o
                r8 = 1
                r7.<init>(r4, r5, r8)
                r6.getClass()
                tj.c$h r5 = new tj.c$h
                r5.<init>(r6, r7)
                r4.f75767g = r5
                sj.q r5 = r4.f75769i
                qj.n r6 = r5.f75756b
                qj.l r6 = r6.f74461a
                tj.c r6 = r6.f74441a
                sj.s r7 = new sj.s
                r7.<init>(r4, r5)
                r6.getClass()
                tj.c$h r5 = new tj.c$h
                r5.<init>(r6, r7)
                r4.f75768h = r5
                return
        }

        public static java.util.LinkedHashMap h(java.util.LinkedHashMap r9) {
                java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
                int r1 = r9.size()
                int r1 = p042bi.G.n(r1)
                r0.<init>(r1)
                java.util.Set r9 = r9.entrySet()
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.Iterator r9 = r9.iterator()
            L17:
                boolean r1 = r9.hasNext()
                if (r1 == 0) goto L76
                java.lang.Object r1 = r9.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r2 = r1.getKey()
                java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
                r3.<init>()
                java.lang.Object r1 = r1.getValue()
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.ArrayList r4 = new java.util.ArrayList
                r5 = 10
                int r5 = p042bi.p.A(r1, r5)
                r4.<init>(r5)
                java.util.Iterator r1 = r1.iterator()
            L41:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L6e
                java.lang.Object r5 = r1.next()
                ej.a r5 = (p109ej.a) r5
                int r6 = r5.getSerializedSize()
                int r7 = p109ej.e.f(r6)
                int r7 = r7 + r6
                r8 = 4096(0x1000, float:5.74E-42)
                if (r7 <= r8) goto L5b
                r7 = r8
            L5b:
                ej.e r7 = p109ej.e.j(r3, r7)
                r7.v(r6)
                r5.a(r7)
                r7.i()
                kotlin.Unit r5 = kotlin.Unit.f62964a
                r4.add(r5)
                goto L41
            L6e:
                byte[] r1 = r3.toByteArray()
                r0.put(r2, r1)
                goto L17
            L76:
                return r0
        }

        @Override // sj.q.a
        public final java.util.Set<p087dj.f> a() {
                r2 = this;
                vi.l<java.lang.Object>[] r0 = sj.q.b.f75760j
                r1 = 0
                r0 = r0[r1]
                tj.i r2 = r2.f75767g
                java.lang.Object r2 = D1.v.f(r2, r0)
                java.util.Set r2 = (java.util.Set) r2
                return r2
        }

        @Override // sj.q.a
        public final java.util.Collection b(p087dj.f r2, Mi.c r3) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "location"
                kotlin.jvm.internal.l.g(r3, r0)
                java.util.Set r3 = r1.c()
                boolean r3 = r3.contains(r2)
                if (r3 != 0) goto L17
                bi.x r1 = p042bi.x.f36258a
                return r1
            L17:
                tj.g<dj.f, java.util.Collection<Ei.U>> r1 = r1.f75765e
                tj.c$k r1 = (tj.c.k) r1
                java.lang.Object r1 = r1.invoke(r2)
                java.util.Collection r1 = (java.util.Collection) r1
                return r1
        }

        @Override // sj.q.a
        public final java.util.Set<p087dj.f> c() {
                r2 = this;
                vi.l<java.lang.Object>[] r0 = sj.q.b.f75760j
                r1 = 1
                r0 = r0[r1]
                tj.i r2 = r2.f75768h
                java.lang.Object r2 = D1.v.f(r2, r0)
                java.util.Set r2 = (java.util.Set) r2
                return r2
        }

        @Override // sj.q.a
        public final Ei.f0 d(p087dj.f r2) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                tj.h<dj.f, Ei.f0> r1 = r1.f75766f
                java.lang.Object r1 = r1.invoke(r2)
                Ei.f0 r1 = (Ei.f0) r1
                return r1
        }

        @Override // sj.q.a
        public final java.util.Set<p087dj.f> e() {
                r0 = this;
                java.lang.Object r0 = r0.f75763c
                java.util.Set r0 = r0.keySet()
                return r0
        }

        @Override // sj.q.a
        public final java.util.Collection f(p087dj.f r2, Mi.c r3) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "location"
                kotlin.jvm.internal.l.g(r3, r0)
                java.util.Set r3 = r1.a()
                boolean r3 = r3.contains(r2)
                if (r3 != 0) goto L17
                bi.x r1 = p042bi.x.f36258a
                return r1
            L17:
                tj.g<dj.f, java.util.Collection<Ei.a0>> r1 = r1.f75764d
                tj.c$k r1 = (tj.c.k) r1
                java.lang.Object r1 = r1.invoke(r2)
                java.util.Collection r1 = (java.util.Collection) r1
                return r1
        }

        @Override // sj.q.a
        public final void g(java.util.ArrayList r6, p288nj.d r7, p308oi.l r8, Mi.c r9) {
                r5 = this;
                java.lang.String r0 = "kindFilter"
                kotlin.jvm.internal.l.g(r7, r0)
                java.lang.String r0 = "location"
                kotlin.jvm.internal.l.g(r9, r0)
                int r0 = p288nj.d.f66107j
                boolean r0 = r7.a(r0)
                gj.k r1 = p151gj.k.f58875a
                if (r0 == 0) goto L49
                java.util.Set r0 = r5.c()
                java.util.Collection r0 = (java.util.Collection) r0
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                java.util.Iterator r0 = r0.iterator()
            L23:
                boolean r3 = r0.hasNext()
                if (r3 == 0) goto L43
                java.lang.Object r3 = r0.next()
                dj.f r3 = (p087dj.f) r3
                java.lang.Object r4 = r8.invoke(r3)
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                if (r4 == 0) goto L23
                java.util.Collection r3 = r5.b(r3, r9)
                r2.addAll(r3)
                goto L23
            L43:
                p042bi.s.P(r2, r1)
                r6.addAll(r2)
            L49:
                int r0 = p288nj.d.f66106i
                boolean r7 = r7.a(r0)
                if (r7 == 0) goto L86
                java.util.Set r7 = r5.a()
                java.util.Collection r7 = (java.util.Collection) r7
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Iterator r7 = r7.iterator()
            L60:
                boolean r2 = r7.hasNext()
                if (r2 == 0) goto L80
                java.lang.Object r2 = r7.next()
                dj.f r2 = (p087dj.f) r2
                java.lang.Object r3 = r8.invoke(r2)
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                if (r3 == 0) goto L60
                java.util.Collection r2 = r5.f(r2, r9)
                r0.addAll(r2)
                goto L60
            L80:
                p042bi.s.P(r0, r1)
                r6.addAll(r0)
            L86:
                return
        }
    }

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<sj.q> r1 = p388sj.q.class
            java.lang.String r2 = "classNames"
            java.lang.String r3 = "getClassNames$deserialization()Ljava/util/Set;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r2.g(r0)
            java.lang.String r3 = "classifierNamesLazy"
            java.lang.String r5 = "getClassifierNamesLazy()Ljava/util/Set;"
            vi.n r1 = H4.a.c(r1, r3, r5, r4, r2)
            r2 = 2
            vi.l[] r2 = new p445vi.l[r2]
            r2[r4] = r0
            r0 = 1
            r2[r0] = r1
            p388sj.q.f75755f = r2
            return
    }

    public q(p348qj.C6251n r2, java.util.List<Yi.h> r3, java.util.List<Yi.m> r4, java.util.List<Yi.q> r5, p308oi.a<? extends java.util.Collection<p087dj.f>> r6) {
            r1 = this;
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "functionList"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "propertyList"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "typeAliasList"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f75756b = r2
            qj.l r2 = r2.f74461a
            qj.m r0 = r2.f74443c
            r0.getClass()
            sj.q$b r0 = new sj.q$b
            r0.<init>(r1, r3, r4, r5)
            r1.f75757c = r0
            tj.c r2 = r2.f74441a
            com.apple.android.music.library3.p0 r3 = new com.apple.android.music.library3.p0
            r4 = 1
            r3.<init>(r6, r4)
            r2.getClass()
            tj.c$h r4 = new tj.c$h
            r4.<init>(r2, r3)
            r1.f75758d = r4
            Ri.l r3 = new Ri.l
            r4 = 2
            r3.<init>(r1, r4)
            r2.getClass()
            tj.c$f r4 = new tj.c$f
            r4.<init>(r2, r3)
            r1.f75759e = r4
            return
    }

    @Override // p288nj.m, p288nj.l
    public final java.util.Set<p087dj.f> a() {
            r0 = this;
            sj.q$a r0 = r0.f75757c
            java.util.Set r0 = r0.a()
            return r0
    }

    @Override // p288nj.m, p288nj.l
    public java.util.Collection b(p087dj.f r2, Mi.c r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            sj.q$a r1 = r1.f75757c
            java.util.Collection r1 = r1.b(r2, r3)
            return r1
    }

    @Override // p288nj.m, p288nj.l
    public final java.util.Set<p087dj.f> c() {
            r0 = this;
            sj.q$a r0 = r0.f75757c
            java.util.Set r0 = r0.c()
            return r0
    }

    @Override // p288nj.m, p288nj.l
    public final java.util.Set<p087dj.f> e() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = p388sj.q.f75755f
            r1 = 1
            r0 = r0[r1]
            java.lang.String r1 = "<this>"
            tj.j r2 = r2.f75759e
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "p"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.Object r2 = r2.invoke()
            java.util.Set r2 = (java.util.Set) r2
            return r2
    }

    @Override // p288nj.m, p288nj.l
    public java.util.Collection<Ei.a0> f(p087dj.f r2, Mi.a r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            sj.q$a r1 = r1.f75757c
            Mi.c r3 = (Mi.c) r3
            java.util.Collection r1 = r1.f(r2, r3)
            return r1
    }

    @Override // p288nj.m, p288nj.o
    public Ei.InterfaceC1075h g(p087dj.f r2, Mi.a r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r3 = r1.q(r2)
            if (r3 == 0) goto L1d
            qj.n r3 = r1.f75756b
            qj.l r3 = r3.f74461a
            dj.b r1 = r1.l(r2)
            Ei.e r1 = r3.b(r1)
            return r1
        L1d:
            sj.q$a r1 = r1.f75757c
            java.util.Set r3 = r1.e()
            boolean r3 = r3.contains(r2)
            if (r3 == 0) goto L2e
            Ei.f0 r1 = r1.d(r2)
            return r1
        L2e:
            r1 = 0
            return r1
    }

    public abstract void h(java.util.ArrayList r1, p308oi.l r2);

    public final java.util.Collection i(p288nj.d r5, p308oi.l r6, Mi.c r7) {
            r4 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r7, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 0
            r0.<init>(r1)
            int r1 = p288nj.d.f66103f
            boolean r1 = r5.a(r1)
            if (r1 == 0) goto L1b
            r4.h(r0, r6)
        L1b:
            sj.q$a r1 = r4.f75757c
            r1.g(r0, r5, r6, r7)
            int r7 = p288nj.d.l
            boolean r7 = r5.a(r7)
            if (r7 == 0) goto L58
            java.util.Set r7 = r4.m()
            java.util.Iterator r7 = r7.iterator()
        L30:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L58
            java.lang.Object r2 = r7.next()
            dj.f r2 = (p087dj.f) r2
            java.lang.Object r3 = r6.invoke(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L30
            qj.n r3 = r4.f75756b
            qj.l r3 = r3.f74461a
            dj.b r2 = r4.l(r2)
            Ei.e r2 = r3.b(r2)
            B3.h.e(r0, r2)
            goto L30
        L58:
            int r4 = p288nj.d.f66104g
            boolean r4 = r5.a(r4)
            if (r4 == 0) goto L88
            java.util.Set r4 = r1.e()
            java.util.Iterator r4 = r4.iterator()
        L68:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L88
            java.lang.Object r5 = r4.next()
            dj.f r5 = (p087dj.f) r5
            java.lang.Object r7 = r6.invoke(r5)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L68
            Ei.f0 r5 = r1.d(r5)
            B3.h.e(r0, r5)
            goto L68
        L88:
            java.util.List r4 = B3.h.h(r0)
            java.util.Collection r4 = (java.util.Collection) r4
            return r4
    }

    public void j(p087dj.f r1, java.util.ArrayList r2) {
            r0 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void k(p087dj.f r1, java.util.ArrayList r2) {
            r0 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public abstract p087dj.b l(p087dj.f r1);

    public final java.util.Set<p087dj.f> m() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = p388sj.q.f75755f
            r1 = 0
            r0 = r0[r1]
            tj.i r2 = r2.f75758d
            java.lang.Object r2 = D1.v.f(r2, r0)
            java.util.Set r2 = (java.util.Set) r2
            return r2
    }

    public abstract java.util.Set<p087dj.f> n();

    public abstract java.util.Set<p087dj.f> o();

    public abstract java.util.Set<p087dj.f> p();

    public boolean q(p087dj.f r2) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set r1 = r1.m()
            boolean r1 = r1.contains(r2)
            return r1
    }

    public boolean r(p388sj.v r1) {
            r0 = this;
            r0 = 1
            return r0
    }
}
