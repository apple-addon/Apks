package Ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C extends Ri.U {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Ui.t f18312n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Ri.z f18313o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p408tj.j<java.util.Set<java.lang.String>> f18314p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p408tj.h<Ri.C.a, Ei.InterfaceC1072e> f18315q;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p087dj.f f18316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ui.g f18317b;

        public a(p087dj.f r2, Ui.g r3) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f18316a = r2
                r1.f18317b = r3
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof Ri.C.a
                if (r0 == 0) goto L12
                Ri.C$a r2 = (Ri.C.a) r2
                dj.f r2 = r2.f18316a
                dj.f r1 = r1.f18316a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 == 0) goto L12
                r1 = 1
                return r1
            L12:
                r1 = 0
                return r1
        }

        public final int hashCode() {
                r0 = this;
                dj.f r0 = r0.f18316a
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends Ri.C.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Ei.InterfaceC1072e f18318a;

            public a(Ei.InterfaceC1072e r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f18318a = r1
                    return
            }
        }

        /* JADX INFO: renamed from: Ri.C$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0188b extends Ri.C.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final Ri.C.b.C0188b f18319a = null;

            static {
                    Ri.C$b$b r0 = new Ri.C$b$b
                    r0.<init>()
                    Ri.C.b.C0188b.f18319a = r0
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends Ri.C.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final Ri.C.b.c f18320a = null;

            static {
                    Ri.C$b$c r0 = new Ri.C$b$c
                    r0.<init>()
                    Ri.C.b.c.f18320a = r0
                    return
            }
        }

        public b() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public C(Qi.i r2, Ui.t r3, Ri.z r4) {
            r1 = this;
            java.lang.String r0 = "ownerDescriptor"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r1.<init>(r2, r0)
            r1.f18312n = r3
            r1.f18313o = r4
            Qi.c r3 = r2.f15907a
            tj.c r3 = r3.f15874a
            Ri.A r4 = new Ri.A
            r4.<init>(r2, r1)
            r3.getClass()
            tj.c$f r0 = new tj.c$f
            r0.<init>(r3, r4)
            r1.f18314p = r0
            Ri.B r4 = new Ri.B
            r0 = 0
            r4.<init>(r1, r0, r2)
            tj.c$j r2 = r3.f(r4)
            r1.f18315q = r2
            return
    }

    @Override // Ri.L, p288nj.m, p288nj.l
    public final java.util.Collection b(p087dj.f r1, Mi.c r2) {
            r0 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r2, r0)
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // Ri.L, p288nj.m, p288nj.o
    public final java.util.Collection<Ei.InterfaceC1078k> d(p288nj.d r4, p308oi.l<? super p087dj.f, java.lang.Boolean> r5) {
            r3 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = p288nj.d.l
            int r1 = p288nj.d.f66102e
            r0 = r0 | r1
            boolean r4 = r4.a(r0)
            if (r4 != 0) goto L13
            bi.x r3 = p042bi.x.f36258a
            return r3
        L13:
            tj.i<java.util.Collection<Ei.k>> r3 = r3.f18339d
            java.lang.Object r3 = r3.invoke()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        L24:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.next()
            r1 = r0
            Ei.k r1 = (Ei.InterfaceC1078k) r1
            boolean r2 = r1 instanceof Ei.InterfaceC1072e
            if (r2 == 0) goto L24
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            dj.f r1 = r1.getName()
            java.lang.String r2 = "getName(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Object r1 = r5.invoke(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L24
            r4.add(r0)
            goto L24
        L50:
            return r4
    }

    @Override // p288nj.m, p288nj.o
    public final Ei.InterfaceC1075h g(p087dj.f r2, Mi.a r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            r3 = 0
            Ei.e r1 = r1.v(r2, r3)
            return r1
    }

    @Override // Ri.L
    public final java.util.Set h(p288nj.d r2, p288nj.k r3) {
            r1 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = p288nj.d.f66102e
            boolean r2 = r2.a(r0)
            if (r2 != 0) goto L10
            bi.z r1 = p042bi.z.f36260a
            return r1
        L10:
            tj.j<java.util.Set<java.lang.String>> r2 = r1.f18314p
            java.lang.Object r2 = r2.invoke()
            java.util.Set r2 = (java.util.Set) r2
            if (r2 == 0) goto L3a
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.Iterator r2 = r2.iterator()
        L25:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L39
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            dj.f r3 = p087dj.f.o(r3)
            r1.add(r3)
            goto L25
        L39:
            return r1
        L3a:
            if (r3 != 0) goto L3e
            Dj.b r3 = Dj.b.f2976a
        L3e:
            Ui.t r1 = r1.f18312n
            r1.B(r3)
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            bi.w r2 = p042bi.w.f36257a
        L4a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L69
            java.lang.Object r3 = r2.next()
            Ui.g r3 = (Ui.g) r3
            r3.getClass()
            Ui.B r0 = Ui.B.SOURCE
            if (r0 != 0) goto L5f
            r3 = 0
            goto L63
        L5f:
            dj.f r3 = r3.getName()
        L63:
            if (r3 == 0) goto L4a
            r1.add(r3)
            goto L4a
        L69:
            return r1
    }

    @Override // Ri.L
    public final java.util.Set i(p288nj.d r1, p288nj.k r2) {
            r0 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r1, r0)
            bi.z r0 = p042bi.z.f36260a
            return r0
    }

    @Override // Ri.L
    public final Ri.InterfaceC2024c k() {
            r0 = this;
            Ri.c$a r0 = Ri.InterfaceC2024c.a.f18373a
            return r0
    }

    @Override // Ri.L
    public final void m(java.util.LinkedHashSet r1, p087dj.f r2) {
            r0 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    @Override // Ri.L
    public final java.util.Set o(p288nj.d r1) {
            r0 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r1, r0)
            bi.z r0 = p042bi.z.f36260a
            return r0
    }

    @Override // Ri.L
    public final Ei.InterfaceC1078k q() {
            r0 = this;
            Ri.z r0 = r0.f18313o
            return r0
    }

    public final Ei.InterfaceC1072e v(p087dj.f r3, Ui.g r4) {
            r2 = this;
            dj.f r0 = p087dj.h.f56909a
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = r3.e()
            java.lang.String r1 = "asString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            int r0 = r0.length()
            if (r0 <= 0) goto L3f
            boolean r0 = r3.f56906b
            if (r0 != 0) goto L3f
            tj.j<java.util.Set<java.lang.String>> r0 = r2.f18314p
            java.lang.Object r0 = r0.invoke()
            java.util.Set r0 = (java.util.Set) r0
            if (r4 != 0) goto L31
            if (r0 == 0) goto L31
            java.lang.String r1 = r3.e()
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L31
            goto L3f
        L31:
            Ri.C$a r0 = new Ri.C$a
            r0.<init>(r3, r4)
            tj.h<Ri.C$a, Ei.e> r2 = r2.f18315q
            java.lang.Object r2 = r2.invoke(r0)
            Ei.e r2 = (Ei.InterfaceC1072e) r2
            return r2
        L3f:
            r2 = 0
            return r2
    }

    public final p065cj.e w() {
            r0 = this;
            Qi.i r0 = r0.f18337b
            Qi.c r0 = r0.f15907a
            Wi.m r0 = r0.f15877d
            qj.l r0 = r0.c()
            qj.m r0 = r0.f74443c
            cj.e r0 = Bf.d.d(r0)
            return r0
    }
}
