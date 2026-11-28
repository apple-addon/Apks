package Ci;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Hi.AbstractC1205d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p087dj.b f2175x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final p087dj.b f2176y = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.c f2177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bi.c f2178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ci.f f2179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2180h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Ci.b.a f2181j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Ci.d f2182k;
    public final java.util.List<Ei.g0> l;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends p426uj.AbstractC6310b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Ci.b f2183c;

        public a(Ci.b r1) {
                r0 = this;
                r0.f2183c = r1
                tj.c r1 = r1.f2177e
                r0.<init>(r1)
                return
        }

        @Override // p426uj.AbstractC6310b, p426uj.Y
        public final Ei.InterfaceC1075h d() {
                r0 = this;
                Ci.b r0 = r0.f2183c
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
                r9 = this;
                Ci.b r9 = r9.f2183c
                Ci.f r0 = r9.f2179g
                Ci.f$a r1 = Ci.f.a.f2186c
                boolean r2 = kotlin.jvm.internal.l.c(r0, r1)
                if (r2 == 0) goto L13
                dj.b r0 = Ci.b.f2175x
                java.util.List r0 = Bd.c.l(r0)
                goto L5f
            L13:
                Ci.f$b r2 = Ci.f.b.f2187c
                boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
                int r3 = r9.f2180h
                if (r2 == 0) goto L33
                dj.b r0 = Ci.b.f2176y
                dj.b r2 = new dj.b
                dj.c r4 = Bi.s.l
                dj.f r1 = r1.a(r3)
                r2.<init>(r4, r1)
                dj.b[] r0 = new p087dj.b[]{r0, r2}
                java.util.List r0 = p042bi.o.t(r0)
                goto L5f
            L33:
                Ci.f$d r1 = Ci.f.d.f2189c
                boolean r2 = kotlin.jvm.internal.l.c(r0, r1)
                if (r2 == 0) goto L42
                dj.b r0 = Ci.b.f2175x
                java.util.List r0 = Bd.c.l(r0)
                goto L5f
            L42:
                Ci.f$c r2 = Ci.f.c.f2188c
                boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
                if (r0 == 0) goto Lf5
                dj.b r0 = Ci.b.f2176y
                dj.b r2 = new dj.b
                dj.c r4 = Bi.s.f1482f
                dj.f r1 = r1.a(r3)
                r2.<init>(r4, r1)
                dj.b[] r0 = new p087dj.b[]{r0, r2}
                java.util.List r0 = p042bi.o.t(r0)
            L5f:
                Bi.c r1 = r9.f2178f
                Ei.D r1 = r1.d()
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.ArrayList r2 = new java.util.ArrayList
                r3 = 10
                int r4 = p042bi.p.A(r0, r3)
                r2.<init>(r4)
                java.util.Iterator r0 = r0.iterator()
            L76:
                boolean r4 = r0.hasNext()
                if (r4 == 0) goto Lee
                java.lang.Object r4 = r0.next()
                dj.b r4 = (p087dj.b) r4
                Ei.e r5 = Ei.C1087u.a(r1, r4)
                if (r5 == 0) goto Ld1
                uj.Y r4 = r5.i()
                java.util.List r4 = r4.getParameters()
                int r4 = r4.size()
                java.util.List<Ei.g0> r6 = r9.l
                java.util.List r4 = p042bi.v.H0(r4, r6)
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                java.util.ArrayList r6 = new java.util.ArrayList
                int r7 = p042bi.p.A(r4, r3)
                r6.<init>(r7)
                java.util.Iterator r4 = r4.iterator()
            La9:
                boolean r7 = r4.hasNext()
                if (r7 == 0) goto Lc2
                java.lang.Object r7 = r4.next()
                Ei.g0 r7 = (Ei.g0) r7
                uj.f0 r8 = new uj.f0
                uj.H r7 = r7.m()
                r8.<init>(r7)
                r6.add(r8)
                goto La9
            Lc2:
                uj.W$a r4 = p426uj.W.f77019b
                r4.getClass()
                uj.W r4 = p426uj.W.f77020c
                uj.H r4 = p426uj.C.b(r4, r5, r6)
                r2.add(r4)
                goto L76
            Ld1:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Built-in class "
                r0.<init>(r1)
                r0.append(r4)
                java.lang.String r1 = " not found"
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                java.lang.String r0 = r0.toString()
                r9.<init>(r0)
                throw r9
            Lee:
                java.util.List r9 = p042bi.v.M0(r2)
                java.util.Collection r9 = (java.util.Collection) r9
                return r9
            Lf5:
                int r9 = Ej.a.f3477a
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "should not be called"
                r9.<init>(r0)
                throw r9
        }

        @Override // p426uj.Y
        public final java.util.List<Ei.g0> getParameters() {
                r0 = this;
                Ci.b r0 = r0.f2183c
                java.util.List<Ei.g0> r0 = r0.l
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
                Ci.b r0 = r0.f2183c
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                Ci.b r0 = r0.f2183c
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            dj.b r0 = new dj.b
            dj.c r1 = Bi.s.l
            java.lang.String r2 = "Function"
            dj.f r2 = p087dj.f.o(r2)
            r0.<init>(r1, r2)
            Ci.b.f2175x = r0
            dj.b r0 = new dj.b
            dj.c r1 = Bi.s.f1485i
            java.lang.String r2 = "KFunction"
            dj.f r2 = p087dj.f.o(r2)
            r0.<init>(r1, r2)
            Ci.b.f2176y = r0
            return
    }

    public b(p408tj.c r4, Bi.c r5, Ci.f r6, int r7) {
            r3 = this;
            java.lang.String r0 = "containingDeclaration"
            kotlin.jvm.internal.l.g(r5, r0)
            dj.f r0 = r6.a(r7)
            r3.<init>(r4, r0)
            r3.f2177e = r4
            r3.f2178f = r5
            r3.f2179g = r6
            r3.f2180h = r7
            Ci.b$a r5 = new Ci.b$a
            r5.<init>(r3)
            r3.f2181j = r5
            Ci.d r5 = new Ci.d
            r5.<init>(r4, r3)
            r3.f2182k = r5
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            ui.f r5 = new ui.f
            r6 = 1
            r5.<init>(r6, r7, r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            r7 = 10
            int r7 = p042bi.p.A(r5, r7)
            r6.<init>(r7)
            java.util.Iterator r5 = r5.iterator()
        L3c:
            r7 = r5
            ui.e r7 = (p425ui.e) r7
            boolean r7 = r7.f76981c
            if (r7 == 0) goto L71
            r7 = r5
            bi.D r7 = (p042bi.D) r7
            int r7 = r7.a()
            uj.p0 r0 = p426uj.p0.IN_VARIANCE
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "P"
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            dj.f r7 = p087dj.f.o(r7)
            int r1 = r4.size()
            tj.c r2 = r3.f2177e
            Hi.c0 r7 = Hi.c0.Q0(r3, r0, r7, r1, r2)
            r4.add(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            r6.add(r7)
            goto L3c
        L71:
            uj.p0 r5 = p426uj.p0.OUT_VARIANCE
            java.lang.String r6 = "R"
            dj.f r6 = p087dj.f.o(r6)
            int r7 = r4.size()
            tj.c r0 = r3.f2177e
            Hi.c0 r5 = Hi.c0.Q0(r3, r5, r6, r7, r0)
            r4.add(r5)
            java.util.List r4 = p042bi.v.M0(r4)
            r3.l = r4
            Ci.c$a r4 = Ci.c.Companion
            Ci.f r3 = r3.f2179g
            r4.getClass()
            java.lang.String r4 = "functionTypeKind"
            kotlin.jvm.internal.l.g(r3, r4)
            Ci.f$a r4 = Ci.f.a.f2186c
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto La1
            goto Lb8
        La1:
            Ci.f$d r4 = Ci.f.d.f2189c
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto Laa
            goto Lb8
        Laa:
            Ci.f$b r4 = Ci.f.b.f2187c
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto Lb3
            goto Lb8
        Lb3:
            Ci.f$c r4 = Ci.f.c.f2188c
            r3.equals(r4)
        Lb8:
            return
    }

    @Override // Ei.InterfaceC1076i
    public final boolean A() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1071d F() {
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

    @Override // Ei.InterfaceC1078k
    public final Ei.InterfaceC1078k d() {
            r0 = this;
            Bi.c r0 = r0.f2178f
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final /* bridge */ /* synthetic */ java.util.Collection f() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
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
            Ei.f r0 = Ei.EnumC1073f.INTERFACE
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

    @Override // Ei.InterfaceC1081n
    public final Ei.b0 h() {
            r0 = this;
            Ei.b0$a r0 = Ei.b0.f3431a
            return r0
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
            Ci.b$a r0 = r0.f2181j
            return r0
    }

    @Override // Ei.A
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
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1072e k0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1076i
    public final java.util.List<Ei.g0> n() {
            r0 = this;
            java.util.List<Ei.g0> r0 = r0.l
            return r0
    }

    @Override // Ei.InterfaceC1072e, Ei.A
    public final Ei.B p() {
            r0 = this;
            Ei.B r0 = Ei.B.ABSTRACT
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean q() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.J
    public final p288nj.l t(vj.g r2) {
            r1 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r2, r0)
            Ci.d r1 = r1.f2182k
            return r1
    }

    public final java.lang.String toString() {
            r1 = this;
            dj.f r1 = r1.getName()
            java.lang.String r1 = r1.e()
            java.lang.String r0 = "asString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // Ei.InterfaceC1072e
    public final /* bridge */ /* synthetic */ java.util.Collection z() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }
}
