package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends p503yi.E {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Class<?> f85677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f85678c;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends yi.E.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ p445vi.l<java.lang.Object>[] f85679g = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final yi.j0.a f85680c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final yi.j0.a f85681d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.Object f85682e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.Object f85683f;

        static {
                kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
                java.lang.Class<yi.U$a> r1 = yi.U.a.class
                java.lang.String r2 = "kotlinClass"
                java.lang.String r3 = "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;"
                r4 = 0
                r0.<init>(r1, r2, r3, r4)
                kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
                vi.n r0 = r2.g(r0)
                java.lang.String r3 = "scope"
                java.lang.String r5 = "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"
                vi.n r3 = H4.a.c(r1, r3, r5, r4, r2)
                java.lang.String r5 = "members"
                java.lang.String r6 = "getMembers()Ljava/util/Collection;"
                vi.n r1 = H4.a.c(r1, r5, r6, r4, r2)
                r2 = 3
                vi.l[] r2 = new p445vi.l[r2]
                r2[r4] = r0
                r0 = 1
                r2[r0] = r3
                r0 = 2
                r2[r0] = r1
                yi.U.a.f85679g = r2
                return
        }

        public a(p503yi.U r4) {
                r3 = this;
                r3.<init>(r4)
                E7.m r0 = new E7.m
                r1 = 1
                r0.<init>(r4, r1)
                r1 = 0
                yi.j0$a r0 = p503yi.j0.a(r1, r0)
                r3.f85680c = r0
                yi.P r0 = new yi.P
                r0.<init>(r3)
                yi.j0$a r0 = p503yi.j0.a(r1, r0)
                r3.f85681d = r0
                ai.m r0 = p020ai.m.PUBLICATION
                yi.Q r2 = new yi.Q
                r2.<init>(r3, r4)
                ai.k r2 = p020ai.l.a(r0, r2)
                r3.f85682e = r2
                yi.S r2 = new yi.S
                r2.<init>(r3)
                ai.k r0 = p020ai.l.a(r0, r2)
                r3.f85683f = r0
                yi.T r0 = new yi.T
                r0.<init>(r3, r4)
                p503yi.j0.a(r1, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.p<p348qj.E, Yi.m, Ei.U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final yi.U.b f85684a = null;

        static {
                yi.U$b r0 = new yi.U$b
                java.lang.String r4 = "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;"
                r5 = 0
                r1 = 2
                java.lang.Class<qj.E> r2 = p348qj.E.class
                java.lang.String r3 = "loadProperty"
                r0.<init>(r1, r2, r3, r4, r5)
                yi.U.b.f85684a = r0
                return
        }

        @Override // p308oi.p
        public final Ei.U invoke(p348qj.E r1, Yi.m r2) {
                r0 = this;
                qj.E r1 = (p348qj.E) r1
                Yi.m r2 = (Yi.m) r2
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "p1"
                kotlin.jvm.internal.l.g(r2, r0)
                sj.u r0 = r1.f(r2)
                return r0
        }
    }

    public U(java.lang.Class<?> r2) {
            r1 = this;
            java.lang.String r0 = "jClass"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f85677b = r2
            ai.m r2 = p020ai.m.PUBLICATION
            yi.O r0 = new yi.O
            r0.<init>(r1)
            ai.k r2 = p020ai.l.a(r2, r0)
            r1.f85678c = r2
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p503yi.U
            if (r0 == 0) goto L12
            yi.U r2 = (p503yi.U) r2
            java.lang.Class<?> r2 = r2.f85677b
            java.lang.Class<?> r1 = r1.f85677b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // kotlin.jvm.internal.InterfaceC5260d
    public final java.lang.Class<?> g() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f85677b
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f85677b
            int r0 = r0.hashCode()
            return r0
    }

    @Override // p503yi.E
    public final java.util.Collection<Ei.InterfaceC1077j> n() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // p503yi.E
    public final java.util.Collection<Ei.InterfaceC1088v> o(p087dj.f r3) {
            r2 = this;
            java.lang.Object r2 = r2.f85678c
            java.lang.Object r2 = r2.getValue()
            yi.U$a r2 = (yi.U.a) r2
            r2.getClass()
            vi.l<java.lang.Object>[] r0 = yi.U.a.f85679g
            r1 = 1
            r0 = r0[r1]
            yi.j0$a r2 = r2.f85681d
            java.lang.Object r2 = r2.invoke()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            nj.l r2 = (p288nj.l) r2
            Mi.c r0 = Mi.c.FROM_REFLECTION
            java.util.Collection r2 = r2.f(r3, r0)
            return r2
    }

    @Override // p503yi.E
    public final Ei.U p(int r9) {
            r8 = this;
            java.lang.Object r0 = r8.f85678c
            java.lang.Object r0 = r0.getValue()
            yi.U$a r0 = (yi.U.a) r0
            java.lang.Object r0 = r0.f85683f
            java.lang.Object r0 = r0.getValue()
            ai.u r0 = (p020ai.u) r0
            if (r0 == 0) goto L47
            A r1 = r0.f29119a
            r4 = r1
            cj.f r4 = (p065cj.f) r4
            B r1 = r0.f29120b
            Yi.k r1 = (Yi.k) r1
            C r0 = r0.f29121c
            r6 = r0
            cj.e r6 = (p065cj.e) r6
            ej.h$f<Yi.k, java.util.List<Yi.m>> r0 = p043bj.a.f36273n
            java.lang.String r2 = "packageLocalVariable"
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.Object r9 = p021aj.e.b(r1, r0, r9)
            r3 = r9
            Yi.m r3 = (Yi.m) r3
            if (r3 == 0) goto L47
            aj.g r5 = new aj.g
            Yi.s r9 = r1.f27200g
            java.lang.String r0 = "getTypeTable(...)"
            kotlin.jvm.internal.l.f(r9, r0)
            r5.<init>(r9)
            yi.U$b r7 = yi.U.b.f85684a
            java.lang.Class<?> r2 = r8.f85677b
            Ei.a r8 = p503yi.p0.f(r2, r3, r4, r5, r6, r7)
            Ei.U r8 = (Ei.U) r8
            return r8
        L47:
            r8 = 0
            return r8
    }

    @Override // p503yi.E
    public final java.lang.Class<?> s() {
            r1 = this;
            java.lang.Object r0 = r1.f85678c
            java.lang.Object r0 = r0.getValue()
            yi.U$a r0 = (yi.U.a) r0
            java.lang.Object r0 = r0.f85682e
            java.lang.Object r0 = r0.getValue()
            java.lang.Class r0 = (java.lang.Class) r0
            if (r0 != 0) goto L15
            java.lang.Class<?> r1 = r1.f85677b
            return r1
        L15:
            return r0
    }

    @Override // p503yi.E
    public final java.util.Collection<Ei.U> t(p087dj.f r3) {
            r2 = this;
            java.lang.Object r2 = r2.f85678c
            java.lang.Object r2 = r2.getValue()
            yi.U$a r2 = (yi.U.a) r2
            r2.getClass()
            vi.l<java.lang.Object>[] r0 = yi.U.a.f85679g
            r1 = 1
            r0 = r0[r1]
            yi.j0$a r2 = r2.f85681d
            java.lang.Object r2 = r2.invoke()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            nj.l r2 = (p288nj.l) r2
            Mi.c r0 = Mi.c.FROM_REFLECTION
            java.util.Collection r2 = r2.b(r3, r0)
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "file class "
            r0.<init>(r1)
            java.lang.Class<?> r2 = r2.f85677b
            dj.b r2 = Ki.C1633f.a(r2)
            dj.c r2 = r2.a()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
