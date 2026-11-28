package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends Hi.AbstractC1219s implements Ei.D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p408tj.c f6404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bi.m f6405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.Map<Ei.C, java.lang.Object> f6406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Hi.Q f6407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Hi.K f6408g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Ei.J f6409h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f6410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p408tj.g<p087dj.c, Ei.P> f6411k;
    public final p020ai.t l;

    public N() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public N(p087dj.f r2, p408tj.c r3, Bi.m r4, int r5) {
            r1 = this;
            bi.y r5 = p042bi.y.f36259a
            java.lang.String r0 = "moduleName"
            kotlin.jvm.internal.l.g(r2, r0)
            Fi.g$a$a r0 = Fi.g.a.f4448a
            r1.<init>(r0, r2)
            r1.f6404c = r3
            r1.f6405d = r4
            boolean r4 = r2.f56906b
            if (r4 == 0) goto L44
            r1.f6406e = r5
            Hi.Q$a r2 = Hi.Q.f6420a
            r2.getClass()
            Ei.C r2 = Hi.Q.a.f6422b
            java.lang.Object r2 = r1.i0(r2)
            Hi.Q r2 = (Hi.Q) r2
            if (r2 != 0) goto L27
            Hi.Q$b r2 = Hi.Q.b.f6423b
        L27:
            r1.f6407f = r2
            r2 = 1
            r1.f6410j = r2
            Hi.L r2 = new Hi.L
            r4 = 0
            r2.<init>(r1, r4)
            tj.c$k r2 = r3.e(r2)
            r1.f6411k = r2
            Hi.M r2 = new Hi.M
            r2.<init>(r1)
            ai.t r2 = p020ai.l.b(r2)
            r1.l = r2
            return
        L44:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Module name must be special: "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r1.<init>(r2)
            throw r1
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(Ei.InterfaceC1080m<R, D> r1, D r2) {
            r0 = this;
            java.lang.Object r0 = r1.c(r0, r2)
            return r0
    }

    public final void L0() {
            r3 = this;
            boolean r0 = r3.f6410j
            if (r0 != 0) goto L2b
            Ei.C r0 = Ei.C1091y.f3476a
            java.lang.Object r0 = r3.i0(r0)
            Ei.z r0 = (Ei.InterfaceC1092z) r0
            if (r0 == 0) goto L12
            r0.a()
            return
        L12:
            Ei.x r0 = new Ei.x
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Accessing invalid module descriptor "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r1 = "message"
            kotlin.jvm.internal.l.g(r3, r1)
            r0.<init>(r3)
            throw r0
        L2b:
            return
    }

    @Override // Ei.InterfaceC1078k
    public final Ei.InterfaceC1078k d() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.D
    public final <T> T i0(Ei.C r2) {
            r1 = this;
            java.lang.String r0 = "capability"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<Ei.C, java.lang.Object> r1 = r1.f6406e
            java.lang.Object r1 = r1.get(r2)
            if (r1 != 0) goto Le
            r1 = 0
        Le:
            return r1
    }

    @Override // Ei.D
    public final Bi.m j() {
            r0 = this;
            Bi.m r0 = r0.f6405d
            return r0
    }

    @Override // Ei.D
    public final Ei.P o0(p087dj.c r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.L0()
            tj.g<dj.c, Ei.P> r1 = r1.f6411k
            tj.c$k r1 = (tj.c.k) r1
            java.lang.Object r1 = r1.invoke(r2)
            Ei.P r1 = (Ei.P) r1
            return r1
    }

    @Override // Ei.D
    public final java.util.Collection<p087dj.c> s(p087dj.c r2, p308oi.l<? super p087dj.f, java.lang.Boolean> r3) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.L0()
            r1.L0()
            ai.t r1 = r1.l
            java.lang.Object r1 = r1.getValue()
            Hi.r r1 = (Hi.r) r1
            java.util.Collection r1 = r1.s(r2, r3)
            return r1
    }

    @Override // Hi.AbstractC1219s
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = Hi.AbstractC1219s.K0(r2)
            r0.append(r1)
            boolean r1 = r2.f6410j
            if (r1 != 0) goto L15
            java.lang.String r1 = " !isValid"
            r0.append(r1)
        L15:
            java.lang.String r1 = " packageFragmentProvider: "
            r0.append(r1)
            Ei.J r2 = r2.f6409h
            if (r2 == 0) goto L27
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getSimpleName()
            goto L28
        L27:
            r2 = 0
        L28:
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // Ei.D
    public final boolean w(Ei.D r2) {
            r1 = this;
            java.lang.String r0 = "targetModule"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.equals(r2)
            if (r0 == 0) goto Lc
            goto L2f
        Lc:
            Hi.K r0 = r1.f6408g
            kotlin.jvm.internal.l.d(r0)
            bi.z r0 = p042bi.z.f36260a
            boolean r0 = p042bi.v.T(r0, r2)
            if (r0 == 0) goto L1a
            goto L2f
        L1a:
            r1.y0()
            boolean r0 = r2 instanceof java.lang.Void
            if (r0 != 0) goto L22
            goto L25
        L22:
            r0 = r2
            java.lang.Void r0 = (java.lang.Void) r0
        L25:
            java.util.List r2 = r2.y0()
            boolean r1 = r2.contains(r1)
            if (r1 == 0) goto L31
        L2f:
            r1 = 1
            return r1
        L31:
            r1 = 0
            return r1
    }

    @Override // Ei.D
    public final java.util.List<Ei.D> y0() {
            r2 = this;
            Hi.K r0 = r2.f6408g
            if (r0 == 0) goto L7
            bi.x r2 = p042bi.x.f36258a
            return r2
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Dependencies of module "
            r0.<init>(r1)
            dj.f r2 = r2.getName()
            java.lang.String r2 = r2.f56905a
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.append(r2)
            java.lang.String r2 = " were not set"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>(r2)
            throw r0
    }
}
