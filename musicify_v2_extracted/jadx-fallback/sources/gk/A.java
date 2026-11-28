package gk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements p044bk.c<gk.y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gk.A f58892a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gk.A.a f58893b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p088dk.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final gk.A.a f58894b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final java.lang.String f58895c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ fk.K f58896a;

        static {
                gk.A$a r0 = new gk.A$a
                r0.<init>()
                gk.A.a.f58894b = r0
                java.lang.String r0 = "kotlinx.serialization.json.JsonObject"
                gk.A.a.f58895c = r0
                return
        }

        public a() {
                r1 = this;
                r1.<init>()
                fk.o0 r0 = fk.o0.f58340a
                gk.n r0 = gk.n.f58932a
                fk.L r0 = p066ck.a.a(r0)
                fk.K r0 = r0.f58274c
                r1.f58896a = r0
                return
        }

        @Override // p088dk.e
        public final boolean b() {
                r0 = this;
                fk.K r0 = r0.f58896a
                r0.getClass()
                r0 = 0
                return r0
        }

        @Override // p088dk.e
        public final int c(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                fk.K r1 = r1.f58896a
                int r1 = r1.c(r2)
                return r1
        }

        @Override // p088dk.e
        public final int d() {
                r0 = this;
                fk.K r0 = r0.f58896a
                r0.getClass()
                r0 = 2
                return r0
        }

        @Override // p088dk.e
        public final java.lang.String e(int r1) {
                r0 = this;
                fk.K r0 = r0.f58896a
                r0.getClass()
                java.lang.String r0 = java.lang.String.valueOf(r1)
                return r0
        }

        @Override // p088dk.e
        public final java.util.List<java.lang.annotation.Annotation> f(int r1) {
                r0 = this;
                fk.K r0 = r0.f58896a
                r0.f(r1)
                bi.x r0 = p042bi.x.f36258a
                return r0
        }

        @Override // p088dk.e
        public final p088dk.e g(int r1) {
                r0 = this;
                fk.K r0 = r0.f58896a
                dk.e r0 = r0.g(r1)
                return r0
        }

        @Override // p088dk.e
        public final java.util.List<java.lang.annotation.Annotation> getAnnotations() {
                r0 = this;
                fk.K r0 = r0.f58896a
                r0.getClass()
                bi.x r0 = p042bi.x.f36258a
                return r0
        }

        @Override // p088dk.e
        public final p088dk.i getKind() {
                r0 = this;
                fk.K r0 = r0.f58896a
                r0.getClass()
                dk.j$c r0 = dk.j.c.f56978a
                return r0
        }

        @Override // p088dk.e
        public final java.lang.String h() {
                r0 = this;
                java.lang.String r0 = gk.A.a.f58895c
                return r0
        }

        @Override // p088dk.e
        public final boolean i(int r1) {
                r0 = this;
                fk.K r0 = r0.f58896a
                r0.i(r1)
                r0 = 0
                return r0
        }

        @Override // p088dk.e
        public final boolean isInline() {
                r0 = this;
                fk.K r0 = r0.f58896a
                r0.getClass()
                r0 = 0
                return r0
        }
    }

    static {
            gk.A r0 = new gk.A
            r0.<init>()
            gk.A.f58892a = r0
            gk.A$a r0 = gk.A.a.f58894b
            gk.A.f58893b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r2) {
            r1 = this;
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r2, r1)
            O2.j.b(r2)
            gk.y r1 = new gk.y
            fk.o0 r0 = fk.o0.f58340a
            gk.n r0 = gk.n.f58932a
            fk.L r0 = p066ck.a.a(r0)
            java.lang.Object r2 = r0.deserialize(r2)
            java.util.Map r2 = (java.util.Map) r2
            r1.<init>(r2)
            return r1
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            gk.A$a r0 = gk.A.f58893b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            gk.y r2 = (gk.y) r2
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            O2.j.c(r1)
            fk.o0 r0 = fk.o0.f58340a
            gk.n r0 = gk.n.f58932a
            fk.L r0 = p066ck.a.a(r0)
            r0.serialize(r1, r2)
            return
    }
}
