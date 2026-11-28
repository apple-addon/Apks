package p282nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements com.fasterxml.jackson.core.m, java.io.Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p205jd.e f65873h = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nd.e.a f65874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p282nd.d f65875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p205jd.e f65876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f65877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f65878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p282nd.g f65879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f65880g;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends nd.e.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final nd.e.a f65881a = null;

        static {
                nd.e$a r0 = new nd.e$a
                r0.<init>()
                nd.e.a.f65881a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements java.io.Serializable {
    }

    static {
            jd.e r0 = new jd.e
            java.lang.String r1 = " "
            r0.<init>(r1)
            p282nd.e.f65873h = r0
            return
    }

    public e() {
            r1 = this;
            r1.<init>()
            nd.e$a r0 = nd.e.a.f65881a
            r1.f65874a = r0
            nd.d r0 = p282nd.d.f65869d
            r1.f65875b = r0
            r0 = 1
            r1.f65877d = r0
            jd.e r0 = p282nd.e.f65873h
            r1.f65876c = r0
            nd.g r0 = com.fasterxml.jackson.core.m.f52477u
            r1.f65879f = r0
            java.lang.String r0 = " : "
            r1.f65880g = r0
            return
    }

    public e(p282nd.e r3) {
            r2 = this;
            jd.e r0 = r3.f65876c
            r2.<init>()
            nd.e$a r1 = nd.e.a.f65881a
            r2.f65874a = r1
            nd.d r1 = p282nd.d.f65869d
            r2.f65875b = r1
            r1 = 1
            r2.f65877d = r1
            nd.e$a r1 = r3.f65874a
            r2.f65874a = r1
            nd.d r1 = r3.f65875b
            r2.f65875b = r1
            boolean r1 = r3.f65877d
            r2.f65877d = r1
            int r1 = r3.f65878e
            r2.f65878e = r1
            nd.g r1 = r3.f65879f
            r2.f65879f = r1
            java.lang.String r3 = r3.f65880g
            r2.f65880g = r3
            r2.f65876c = r0
            return
    }

    @Override // com.fasterxml.jackson.core.m
    public final void a(p226kd.b r2) throws java.io.IOException {
            r1 = this;
            nd.g r0 = r1.f65879f
            r0.getClass()
            r0 = 44
            r2.G(r0)
            nd.e$a r1 = r1.f65874a
            r1.getClass()
            r1 = 32
            r2.G(r1)
            return
    }

    @Override // com.fasterxml.jackson.core.m
    public final void b(p226kd.b r1) throws java.io.IOException {
            r0 = this;
            jd.e r0 = r0.f65876c
            if (r0 == 0) goto L7
            r1.S(r0)
        L7:
            return
    }

    @Override // com.fasterxml.jackson.core.m
    public final void c(com.fasterxml.jackson.core.f r2) throws java.io.IOException {
            r1 = this;
            nd.d r0 = r1.f65875b
            int r1 = r1.f65878e
            r0.a(r2, r1)
            return
    }

    @Override // com.fasterxml.jackson.core.m
    public final void d(p226kd.b r2) throws java.io.IOException {
            r1 = this;
            r0 = 123(0x7b, float:1.72E-43)
            r2.G(r0)
            nd.d r2 = r1.f65875b
            r2.getClass()
            int r2 = r1.f65878e
            int r2 = r2 + 1
            r1.f65878e = r2
            return
    }

    @Override // com.fasterxml.jackson.core.m
    public final void e(p226kd.b r2) throws java.io.IOException {
            r1 = this;
            nd.g r0 = r1.f65879f
            r0.getClass()
            r0 = 44
            r2.G(r0)
            nd.d r0 = r1.f65875b
            int r1 = r1.f65878e
            r0.a(r2, r1)
            return
    }

    @Override // com.fasterxml.jackson.core.m
    public final void f(p226kd.b r3, int r4) throws java.io.IOException {
            r2 = this;
            nd.d r0 = r2.f65875b
            r0.getClass()
            int r1 = r2.f65878e
            int r1 = r1 + (-1)
            r2.f65878e = r1
            if (r4 <= 0) goto L11
            r0.a(r3, r1)
            goto L16
        L11:
            r2 = 32
            r3.G(r2)
        L16:
            r2 = 125(0x7d, float:1.75E-43)
            r3.G(r2)
            return
    }

    @Override // com.fasterxml.jackson.core.m
    public final void g(p226kd.b r1) throws java.io.IOException {
            r0 = this;
            nd.e$a r0 = r0.f65874a
            r0.getClass()
            r0 = 32
            r1.G(r0)
            return
    }

    @Override // com.fasterxml.jackson.core.m
    public final void h(p226kd.b r1, int r2) throws java.io.IOException {
            r0 = this;
            nd.e$a r0 = r0.f65874a
            r0.getClass()
            r0 = 32
            if (r2 <= 0) goto Ld
            r1.G(r0)
            goto L10
        Ld:
            r1.G(r0)
        L10:
            r0 = 93
            r1.G(r0)
            return
    }

    @Override // com.fasterxml.jackson.core.m
    public final void i(p226kd.b r1) throws java.io.IOException {
            r0 = this;
            nd.e$a r0 = r0.f65874a
            r0.getClass()
            r0 = 91
            r1.G(r0)
            return
    }

    @Override // com.fasterxml.jackson.core.m
    public final void j(p226kd.b r2) throws java.io.IOException {
            r1 = this;
            boolean r0 = r1.f65877d
            if (r0 == 0) goto La
            java.lang.String r1 = r1.f65880g
            r2.L(r1)
            return
        La:
            nd.g r1 = r1.f65879f
            r1.getClass()
            r1 = 58
            r2.G(r1)
            return
    }
}
