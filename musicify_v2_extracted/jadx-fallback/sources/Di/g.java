package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Gi.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Di.g.a f2920d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f2921e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p087dj.c f2922f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p087dj.f f2923g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p087dj.b f2924h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Hi.N f2925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<Ei.D, Ei.InterfaceC1078k> f2926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p408tj.i f2927c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<Di.g> r1 = Di.g.class
            java.lang.String r2 = "cloneable"
            java.lang.String r3 = "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r1.g(r0)
            r1 = 1
            vi.l[] r1 = new p445vi.l[r1]
            r1[r4] = r0
            Di.g.f2921e = r1
            Di.g$a r0 = new Di.g$a
            r0.<init>()
            Di.g.f2920d = r0
            dj.c r0 = Bi.s.l
            Di.g.f2922f = r0
            dj.d r0 = Bi.s.a.f1523c
            dj.f r1 = r0.f()
            Di.g.f2923g = r1
            dj.c r0 = r0.g()
            dj.b r1 = new dj.b
            dj.c r2 = r0.b()
            dj.d r0 = r0.f56897a
            dj.f r0 = r0.f()
            r1.<init>(r2, r0)
            Di.g.f2924h = r1
            return
    }

    public g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public g(p408tj.c r2, Hi.N r3) {
            r1 = this;
            Di.f r0 = Di.f.f2919a
            r1.<init>()
            r1.f2925a = r3
            r1.f2926b = r0
            Di.e r3 = new Di.e
            r3.<init>(r1, r2)
            tj.c$h r0 = new tj.c$h
            r0.<init>(r2, r3)
            r1.f2927c = r0
            return
    }

    @Override // Gi.b
    public final boolean a(p087dj.c r1, p087dj.f r2) {
            r0 = this;
            java.lang.String r0 = "packageFqName"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            dj.f r0 = Di.g.f2923g
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1c
            dj.c r0 = Di.g.f2922f
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1c
            r0 = 1
            return r0
        L1c:
            r0 = 0
            return r0
    }

    @Override // Gi.b
    public final java.util.Collection<Ei.InterfaceC1072e> b(p087dj.c r2) {
            r1 = this;
            java.lang.String r0 = "packageFqName"
            kotlin.jvm.internal.l.g(r2, r0)
            dj.c r0 = Di.g.f2922f
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L21
            vi.l<java.lang.Object>[] r2 = Di.g.f2921e
            r0 = 0
            r2 = r2[r0]
            tj.i r1 = r1.f2927c
            java.lang.Object r1 = D1.v.f(r1, r2)
            Hi.q r1 = (Hi.C1218q) r1
            java.util.Set r1 = G.b.m(r1)
            java.util.Collection r1 = (java.util.Collection) r1
            return r1
        L21:
            bi.z r1 = p042bi.z.f36260a
            return r1
    }

    @Override // Gi.b
    public final Ei.InterfaceC1072e c(p087dj.b r2) {
            r1 = this;
            java.lang.String r0 = "classId"
            kotlin.jvm.internal.l.g(r2, r0)
            dj.b r0 = Di.g.f2924h
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L1b
            vi.l<java.lang.Object>[] r2 = Di.g.f2921e
            r0 = 0
            r2 = r2[r0]
            tj.i r1 = r1.f2927c
            java.lang.Object r1 = D1.v.f(r1, r2)
            Hi.q r1 = (Hi.C1218q) r1
            return r1
        L1b:
            r1 = 0
            return r1
    }
}
