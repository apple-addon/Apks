package p232kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f62951a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.l<Ei.n0, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final kj.d.a f62952a = null;

        static {
                kj.d$a r0 = new kj.d$a
                java.lang.String r4 = "declaresDefaultValue()Z"
                r5 = 0
                r1 = 1
                java.lang.Class<Ei.n0> r2 = Ei.n0.class
                java.lang.String r3 = "declaresDefaultValue"
                r0.<init>(r1, r2, r3, r4, r5)
                kj.d.a.f62952a = r0
                return
        }

        @Override // p308oi.l
        public final java.lang.Boolean invoke(Ei.n0 r1) {
                r0 = this;
                Ei.n0 r1 = (Ei.n0) r1
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.l.g(r1, r0)
                boolean r0 = r1.z0()
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    static {
            java.lang.String r0 = "value"
            p087dj.f.o(r0)
            return
    }

    public static final boolean a(Ei.n0 r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.List r2 = Bd.c.l(r2)
            java.util.Collection r2 = (java.util.Collection) r2
            kj.a r0 = p232kj.a.f62949a
            kj.d$a r1 = kj.d.a.f62952a
            java.lang.Boolean r2 = Dj.a.d(r2, r0, r1)
            java.lang.String r0 = "ifAny(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            boolean r2 = r2.booleanValue()
            return r2
    }

    public static Ei.InterfaceC1069b b(Ei.InterfaceC1069b r3, p308oi.l r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            java.util.List r3 = Bd.c.l(r3)
            java.util.Collection r3 = (java.util.Collection) r3
            C4.f r1 = new C4.f
            r2 = 7
            r1.<init>(r2)
            kj.e r2 = new kj.e
            r2.<init>(r0, r4)
            java.lang.Object r3 = Dj.a.b(r3, r1, r2)
            Ei.b r3 = (Ei.InterfaceC1069b) r3
            return r3
    }

    public static final p087dj.c c(Ei.InterfaceC1079l r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            dj.d r2 = h(r2)
            boolean r0 = r2.d()
            r1 = 0
            if (r0 == 0) goto L11
            goto L12
        L11:
            r2 = r1
        L12:
            if (r2 == 0) goto L19
            dj.c r2 = r2.g()
            return r2
        L19:
            return r1
    }

    public static final Ei.InterfaceC1072e d(Fi.b r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            uj.z r1 = r1.getType()
            uj.Y r1 = r1.n0()
            Ei.h r1 = r1.d()
            boolean r0 = r1 instanceof Ei.InterfaceC1072e
            if (r0 == 0) goto L18
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            return r1
        L18:
            r1 = 0
            return r1
    }

    public static final Bi.m e(Ei.InterfaceC1078k r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            Ei.D r1 = j(r1)
            Bi.m r1 = r1.j()
            return r1
    }

    public static final p087dj.b f(Ei.InterfaceC1075h r3) {
            if (r3 == 0) goto L39
            Ei.k r0 = r3.d()
            if (r0 == 0) goto L39
            boolean r1 = r0 instanceof Ei.I
            java.lang.String r2 = "getName(...)"
            if (r1 == 0) goto L21
            dj.b r1 = new dj.b
            Ei.I r0 = (Ei.I) r0
            dj.c r0 = r0.c()
            dj.f r3 = r3.getName()
            kotlin.jvm.internal.l.f(r3, r2)
            r1.<init>(r0, r3)
            return r1
        L21:
            boolean r1 = r0 instanceof Ei.InterfaceC1076i
            if (r1 == 0) goto L39
            Ei.h r0 = (Ei.InterfaceC1075h) r0
            dj.b r0 = f(r0)
            if (r0 == 0) goto L39
            dj.f r3 = r3.getName()
            kotlin.jvm.internal.l.f(r3, r2)
            dj.b r3 = r0.d(r3)
            return r3
        L39:
            r3 = 0
            return r3
    }

    public static final p087dj.c g(Ei.InterfaceC1078k r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            dj.c r0 = p151gj.h.h(r1)
            if (r0 == 0) goto Lc
            return r0
        Lc:
            Ei.k r0 = r1.d()
            dj.d r0 = p151gj.h.g(r0)
            dj.f r1 = r1.getName()
            dj.d r1 = r0.a(r1)
            dj.c r1 = r1.g()
            return r1
    }

    public static final p087dj.d h(Ei.InterfaceC1078k r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            dj.d r1 = p151gj.h.g(r1)
            java.lang.String r0 = "getFqName(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public static final vj.g.a i(Ei.D r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            Ei.C r0 = vj.h.f77906a
            java.lang.Object r1 = r1.i0(r0)
            vj.q r1 = (vj.q) r1
            vj.g$a r1 = vj.g.a.f77905a
            return r1
    }

    public static final Ei.D j(Ei.InterfaceC1078k r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            Ei.D r1 = p151gj.h.d(r1)
            java.lang.String r0 = "getContainingModule(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public static final Ei.InterfaceC1069b k(Ei.InterfaceC1069b r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof Ei.T
            if (r0 == 0) goto L14
            Ei.T r1 = (Ei.T) r1
            Ei.U r1 = r1.V()
            java.lang.String r0 = "getCorrespondingProperty(...)"
            kotlin.jvm.internal.l.f(r1, r0)
        L14:
            return r1
    }

    public static final Fj.f l(Ei.InterfaceC1069b r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 1
            Ei.b[] r0 = new Ei.InterfaceC1069b[r0]
            r1 = 0
            r0[r1] = r4
            Fj.i r0 = p042bi.n.L(r0)
            java.util.Collection r4 = r4.k()
            java.lang.String r1 = "getOverriddenDescriptors(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            bi.u r4 = p042bi.v.Q(r4)
            kj.c r1 = new kj.c
            r1.<init>()
            Fj.f r2 = new Fj.f
            Fj.s r3 = Fj.s.f4504a
            r2.<init>(r4, r1, r3)
            Fj.f r4 = Fj.t.J(r0, r2)
            return r4
    }
}
