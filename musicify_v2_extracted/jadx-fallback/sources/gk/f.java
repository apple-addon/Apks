package gk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements p044bk.c<gk.C5006d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gk.f f58905a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gk.f.a f58906b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p088dk.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final gk.f.a f58907b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final java.lang.String f58908c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ fk.C4961d f58909a;

        static {
                gk.f$a r0 = new gk.f$a
                r0.<init>()
                gk.f.a.f58907b = r0
                java.lang.String r0 = "kotlinx.serialization.json.JsonArray"
                gk.f.a.f58908c = r0
                return
        }

        public a() {
                r2 = this;
                r2.<init>()
                gk.n r0 = gk.n.f58932a
                fk.d r1 = new fk.d
                dk.e r0 = r0.getDescriptor()
                r1.<init>(r0)
                r2.f58909a = r1
                return
        }

        @Override // p088dk.e
        public final boolean b() {
                r0 = this;
                fk.d r0 = r0.f58909a
                r0.getClass()
                r0 = 0
                return r0
        }

        @Override // p088dk.e
        public final int c(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                fk.d r1 = r1.f58909a
                int r1 = r1.c(r2)
                return r1
        }

        @Override // p088dk.e
        public final int d() {
                r0 = this;
                fk.d r0 = r0.f58909a
                r0.getClass()
                r0 = 1
                return r0
        }

        @Override // p088dk.e
        public final java.lang.String e(int r1) {
                r0 = this;
                fk.d r0 = r0.f58909a
                r0.getClass()
                java.lang.String r0 = java.lang.String.valueOf(r1)
                return r0
        }

        @Override // p088dk.e
        public final java.util.List<java.lang.annotation.Annotation> f(int r1) {
                r0 = this;
                fk.d r0 = r0.f58909a
                r0.f(r1)
                bi.x r0 = p042bi.x.f36258a
                return r0
        }

        @Override // p088dk.e
        public final p088dk.e g(int r1) {
                r0 = this;
                fk.d r0 = r0.f58909a
                dk.e r0 = r0.g(r1)
                return r0
        }

        @Override // p088dk.e
        public final java.util.List<java.lang.annotation.Annotation> getAnnotations() {
                r0 = this;
                fk.d r0 = r0.f58909a
                r0.getClass()
                bi.x r0 = p042bi.x.f36258a
                return r0
        }

        @Override // p088dk.e
        public final p088dk.i getKind() {
                r0 = this;
                fk.d r0 = r0.f58909a
                r0.getClass()
                dk.j$b r0 = dk.j.b.f56977a
                return r0
        }

        @Override // p088dk.e
        public final java.lang.String h() {
                r0 = this;
                java.lang.String r0 = gk.f.a.f58908c
                return r0
        }

        @Override // p088dk.e
        public final boolean i(int r1) {
                r0 = this;
                fk.d r0 = r0.f58909a
                r0.i(r1)
                r0 = 0
                return r0
        }

        @Override // p088dk.e
        public final boolean isInline() {
                r0 = this;
                fk.d r0 = r0.f58909a
                r0.getClass()
                r0 = 0
                return r0
        }
    }

    static {
            gk.f r0 = new gk.f
            r0.<init>()
            gk.f.f58905a = r0
            gk.f$a r0 = gk.f.a.f58907b
            gk.f.f58906b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r3) {
            r2 = this;
            java.lang.String r2 = "decoder"
            kotlin.jvm.internal.l.g(r3, r2)
            O2.j.b(r3)
            gk.d r2 = new gk.d
            gk.n r0 = gk.n.f58932a
            fk.e r1 = new fk.e
            r1.<init>(r0)
            java.lang.Object r3 = r1.deserialize(r3)
            java.util.List r3 = (java.util.List) r3
            r2.<init>(r3)
            return r2
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            gk.f$a r0 = gk.f.f58906b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r5, java.lang.Object r6) {
            r4 = this;
            gk.d r6 = (gk.C5006d) r6
            java.lang.String r4 = "encoder"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "value"
            kotlin.jvm.internal.l.g(r6, r4)
            O2.j.c(r5)
            gk.n r4 = gk.n.f58932a
            fk.d r0 = new fk.d
            dk.e r1 = r4.getDescriptor()
            r0.<init>(r1)
            int r1 = r6.size()
            ek.b r5 = r5.t(r0)
            java.util.Iterator r6 = r6.iterator()
            r2 = 0
        L27:
            if (r2 >= r1) goto L33
            java.lang.Object r3 = r6.next()
            r5.v(r0, r2, r4, r3)
            int r2 = r2 + 1
            goto L27
        L33:
            r5.c(r0)
            return
    }
}
