package Ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p408tj.c f3405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ei.D f3406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p408tj.g<p087dj.c, Ei.I> f3407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.g<Ei.H.a, Ei.InterfaceC1072e> f3408d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p087dj.b f3409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.List<java.lang.Integer> f3410b;

        public a(p087dj.b r2, java.util.List<java.lang.Integer> r3) {
                r1 = this;
                java.lang.String r0 = "classId"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f3409a = r2
                r1.f3410b = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof Ei.H.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                Ei.H$a r5 = (Ei.H.a) r5
                dj.b r1 = r5.f3409a
                dj.b r3 = r4.f3409a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.util.List<java.lang.Integer> r4 = r4.f3410b
                java.util.List<java.lang.Integer> r5 = r5.f3410b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                dj.b r0 = r1.f3409a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.util.List<java.lang.Integer> r1 = r1.f3410b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ClassRequest(classId="
                r0.<init>(r1)
                dj.b r1 = r2.f3409a
                r0.append(r1)
                java.lang.String r1 = ", typeParametersCount="
                r0.append(r1)
                java.util.List<java.lang.Integer> r2 = r2.f3410b
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Hi.AbstractC1217p {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f3411g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.util.ArrayList f3412h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final p426uj.C6318j f3413j;

        public b(p408tj.c r3, Ei.InterfaceC1074g r4, p087dj.f r5, boolean r6, int r7) {
                r2 = this;
                java.lang.String r0 = "container"
                kotlin.jvm.internal.l.g(r4, r0)
                Ei.b0$a r0 = Ei.b0.f3431a
                r2.<init>(r3, r4, r5, r0)
                r2.f3411g = r6
                r4 = 0
                ui.f r4 = p425ui.j.n(r4, r7)
                java.util.ArrayList r5 = new java.util.ArrayList
                r6 = 10
                int r6 = p042bi.p.A(r4, r6)
                r5.<init>(r6)
                java.util.Iterator r4 = r4.iterator()
            L20:
                r6 = r4
                ui.e r6 = (p425ui.e) r6
                boolean r6 = r6.f76981c
                if (r6 == 0) goto L4a
                r6 = r4
                bi.D r6 = (p042bi.D) r6
                int r6 = r6.a()
                uj.p0 r7 = p426uj.p0.INVARIANT
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "T"
                r0.<init>(r1)
                r0.append(r6)
                java.lang.String r0 = r0.toString()
                dj.f r0 = p087dj.f.o(r0)
                Hi.c0 r6 = Hi.c0.Q0(r2, r7, r0, r6, r3)
                r5.add(r6)
                goto L20
            L4a:
                r2.f3412h = r5
                uj.j r4 = new uj.j
                java.util.List r5 = Ei.k0.g(r2)
                Ei.D r6 = p232kj.d.j(r2)
                Bi.m r6 = r6.j()
                uj.H r6 = r6.e()
                java.util.Set r6 = G.b.m(r6)
                java.util.Collection r6 = (java.util.Collection) r6
                r4.<init>(r2, r5, r6, r3)
                r2.f3413j = r4
                return
        }

        @Override // Ei.InterfaceC1076i
        public final boolean A() {
                r0 = this;
                boolean r0 = r0.f3411g
                return r0
        }

        @Override // Ei.InterfaceC1072e
        public final Ei.InterfaceC1071d F() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Ei.InterfaceC1072e
        public final boolean G0() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Ei.InterfaceC1072e
        public final Ei.l0<p426uj.H> T() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Ei.A
        public final boolean X() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Ei.InterfaceC1072e
        public final boolean Z() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Ei.InterfaceC1072e
        public final boolean c0() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Ei.InterfaceC1072e
        public final java.util.Collection<Ei.InterfaceC1071d> f() {
                r0 = this;
                bi.z r0 = p042bi.z.f36260a
                return r0
        }

        @Override // Fi.a
        public final Fi.g getAnnotations() {
                r0 = this;
                Fi.g$a$a r0 = Fi.g.a.f4448a
                return r0
        }

        @Override // Ei.InterfaceC1072e
        public final Ei.EnumC1073f getKind() {
                r0 = this;
                Ei.f r0 = Ei.EnumC1073f.CLASS
                return r0
        }

        @Override // Ei.InterfaceC1072e, Ei.A, Ei.InterfaceC1082o
        public final Ei.r getVisibility() {
                r1 = this;
                Ei.q$h r1 = Ei.C1084q.f3456e
                java.lang.String r0 = "PUBLIC"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        @Override // Ei.A
        public final boolean h0() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Ei.InterfaceC1075h
        public final p426uj.Y i() {
                r0 = this;
                uj.j r0 = r0.f3413j
                return r0
        }

        @Override // Hi.AbstractC1217p, Ei.A
        public final boolean isExternal() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Ei.InterfaceC1072e
        public final boolean isInline() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Ei.InterfaceC1072e
        public final p288nj.l j0() {
                r0 = this;
                nj.l$b r0 = nj.l.b.f66134b
                return r0
        }

        @Override // Ei.InterfaceC1072e
        public final Ei.InterfaceC1072e k0() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Ei.InterfaceC1072e, Ei.InterfaceC1076i
        public final java.util.List<Ei.g0> n() {
                r0 = this;
                java.util.ArrayList r0 = r0.f3412h
                return r0
        }

        @Override // Ei.InterfaceC1072e, Ei.A
        public final Ei.B p() {
                r0 = this;
                Ei.B r0 = Ei.B.FINAL
                return r0
        }

        @Override // Ei.InterfaceC1072e
        public final boolean q() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Hi.J
        public final p288nj.l t(vj.g r1) {
                r0 = this;
                java.lang.String r0 = "kotlinTypeRefiner"
                kotlin.jvm.internal.l.g(r1, r0)
                nj.l$b r0 = nj.l.b.f66134b
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "class "
                r0.<init>(r1)
                dj.f r2 = r2.getName()
                r0.append(r2)
                java.lang.String r2 = " (not found)"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        @Override // Ei.InterfaceC1072e
        public final java.util.Collection<Ei.InterfaceC1072e> z() {
                r0 = this;
                bi.x r0 = p042bi.x.f36258a
                return r0
        }
    }

    public H(p408tj.c r2, Ei.D r3) {
            r1 = this;
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f3405a = r2
            r1.f3406b = r3
            Ei.F r3 = new Ei.F
            r0 = 0
            r3.<init>(r1, r0)
            tj.c$k r3 = r2.e(r3)
            r1.f3407c = r3
            Ei.G r3 = new Ei.G
            r3.<init>(r1, r0)
            tj.c$k r2 = r2.e(r3)
            r1.f3408d = r2
            return
    }

    public final Ei.InterfaceC1072e a(p087dj.b r2, java.util.List<java.lang.Integer> r3) {
            r1 = this;
            java.lang.String r0 = "classId"
            kotlin.jvm.internal.l.g(r2, r0)
            Ei.H$a r0 = new Ei.H$a
            r0.<init>(r2, r3)
            tj.g<Ei.H$a, Ei.e> r1 = r1.f3408d
            tj.c$k r1 = (tj.c.k) r1
            java.lang.Object r1 = r1.invoke(r0)
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            return r1
    }
}
