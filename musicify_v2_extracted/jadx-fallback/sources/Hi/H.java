package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends Hi.AbstractC1219s implements Ei.P {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f6387h = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Hi.N f6388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p087dj.c f6389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.i f6390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p408tj.i f6391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p288nj.j f6392g;

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<Hi.H> r1 = Hi.H.class
            java.lang.String r2 = "fragments"
            java.lang.String r3 = "getFragments()Ljava/util/List;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r2.g(r0)
            java.lang.String r3 = "empty"
            java.lang.String r5 = "getEmpty()Z"
            vi.n r1 = H4.a.c(r1, r3, r5, r4, r2)
            r2 = 2
            vi.l[] r2 = new p445vi.l[r2]
            r2[r4] = r0
            r0 = 1
            r2[r0] = r1
            Hi.H.f6387h = r2
            return
    }

    public H(Hi.N r4, p087dj.c r5, p408tj.c r6) {
            r3 = this;
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "storageManager"
            kotlin.jvm.internal.l.g(r6, r0)
            Fi.g$a$a r0 = Fi.g.a.f4448a
            dj.d r1 = r5.f56897a
            boolean r2 = r1.c()
            if (r2 == 0) goto L1c
            dj.f r1 = p087dj.d.f56899e
            goto L20
        L1c:
            dj.f r1 = r1.f()
        L20:
            r3.<init>(r0, r1)
            r3.f6388c = r4
            r3.f6389d = r5
            Ei.Y r4 = new Ei.Y
            r5 = 1
            r4.<init>(r3, r5)
            tj.c$h r5 = new tj.c$h
            r5.<init>(r6, r4)
            r3.f6390e = r5
            Hi.F r4 = new Hi.F
            r4.<init>(r3)
            tj.c$h r5 = new tj.c$h
            r5.<init>(r6, r4)
            r3.f6391f = r5
            nj.j r4 = new nj.j
            Hi.G r5 = new Hi.G
            r0 = 0
            r5.<init>(r3, r0)
            r4.<init>(r6, r5)
            r3.f6392g = r4
            return
    }

    @Override // Ei.P
    public final Hi.N A0() {
            r0 = this;
            Hi.N r0 = r0.f6388c
            return r0
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(Ei.InterfaceC1080m<R, D> r1, D r2) {
            r0 = this;
            java.lang.Object r0 = r1.f(r0, r2)
            return r0
    }

    @Override // Ei.P
    public final p087dj.c c() {
            r0 = this;
            dj.c r0 = r0.f6389d
            return r0
    }

    @Override // Ei.InterfaceC1078k
    public final Ei.InterfaceC1078k d() {
            r2 = this;
            dj.c r0 = r2.f6389d
            dj.d r1 = r0.f56897a
            boolean r1 = r1.c()
            if (r1 == 0) goto Lc
            r2 = 0
            return r2
        Lc:
            dj.c r0 = r0.b()
            Hi.N r2 = r2.f6388c
            Ei.P r2 = r2.o0(r0)
            return r2
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof Ei.P
            if (r0 == 0) goto L7
            Ei.P r3 = (Ei.P) r3
            goto L8
        L7:
            r3 = 0
        L8:
            if (r3 != 0) goto Lb
            goto L25
        Lb:
            dj.c r0 = r3.c()
            dj.c r1 = r2.f6389d
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L25
            Hi.N r3 = r3.A0()
            Hi.N r2 = r2.f6388c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L25
            r2 = 1
            return r2
        L25:
            r2 = 0
            return r2
    }

    @Override // Ei.P
    public final java.util.List<Ei.I> f0() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = Hi.H.f6387h
            r1 = 0
            r0 = r0[r1]
            tj.i r2 = r2.f6390e
            java.lang.Object r2 = D1.v.f(r2, r0)
            java.util.List r2 = (java.util.List) r2
            return r2
    }

    public final int hashCode() {
            r1 = this;
            Hi.N r0 = r1.f6388c
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            dj.c r1 = r1.f6389d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    @Override // Ei.P
    public final boolean isEmpty() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = Hi.H.f6387h
            r1 = 1
            r0 = r0[r1]
            tj.i r2 = r2.f6391f
            java.lang.Object r2 = D1.v.f(r2, r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
    }

    @Override // Ei.P
    public final p288nj.l l() {
            r0 = this;
            nj.j r0 = r0.f6392g
            return r0
    }
}
