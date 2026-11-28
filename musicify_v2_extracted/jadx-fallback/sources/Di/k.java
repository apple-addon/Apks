package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends Bi.m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f2934h = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Di.i f2935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p408tj.i f2936g;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Di.k.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ Di.k.a[] $VALUES = null;
        public static final Di.k.a FALLBACK = null;
        public static final Di.k.a FROM_CLASS_LOADER = null;
        public static final Di.k.a FROM_DEPENDENCIES = null;

        static {
                Di.k$a r0 = new Di.k$a
                java.lang.String r1 = "FROM_DEPENDENCIES"
                r2 = 0
                r0.<init>(r1, r2)
                Di.k.a.FROM_DEPENDENCIES = r0
                Di.k$a r1 = new Di.k$a
                java.lang.String r2 = "FROM_CLASS_LOADER"
                r3 = 1
                r1.<init>(r2, r3)
                Di.k.a.FROM_CLASS_LOADER = r1
                Di.k$a r2 = new Di.k$a
                java.lang.String r3 = "FALLBACK"
                r4 = 2
                r2.<init>(r3, r4)
                Di.k.a.FALLBACK = r2
                Di.k$a[] r0 = new Di.k.a[]{r0, r1, r2}
                Di.k.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                Di.k.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Di.k.a valueOf(java.lang.String r1) {
                java.lang.Class<Di.k$a> r0 = Di.k.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Di.k$a r1 = (Di.k.a) r1
                return r1
        }

        public static Di.k.a[] values() {
                Di.k$a[] r0 = Di.k.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Di.k$a[] r0 = (Di.k.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Hi.N f2937a;

        public b(Hi.N r1) {
                r0 = this;
                r0.<init>()
                r0.f2937a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2938a = null;

        static {
                Di.k$a[] r0 = Di.k.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Di.k$a r1 = Di.k.a.FROM_DEPENDENCIES     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Di.k$a r1 = Di.k.a.FROM_CLASS_LOADER     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Di.k$a r1 = Di.k.a.FALLBACK     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Di.k.c.f2938a = r0
                return
        }
    }

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<Di.k> r1 = Di.k.class
            java.lang.String r2 = "customizer"
            java.lang.String r3 = "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r1.g(r0)
            r1 = 1
            vi.l[] r1 = new p445vi.l[r1]
            r1[r4] = r0
            Di.k.f2934h = r1
            return
    }

    public k(p408tj.c r3, Di.k.a r4) {
            r2 = this;
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.<init>(r3)
            Di.h r0 = new Di.h
            r0.<init>(r2, r3)
            tj.c$h r1 = new tj.c$h
            r1.<init>(r3, r0)
            r2.f2936g = r1
            int[] r3 = Di.k.c.f2938a
            int r4 = r4.ordinal()
            r3 = r3[r4]
            r4 = 1
            if (r3 == r4) goto L33
            r0 = 2
            if (r3 == r0) goto L2f
            r0 = 3
            if (r3 != r0) goto L29
            r2.c(r4)
            return
        L29:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L2f:
            r3 = 0
            r2.c(r3)
        L33:
            return
    }

    public final Di.t L() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = Di.k.f2934h
            r1 = 0
            r0 = r0[r1]
            tj.i r2 = r2.f2936g
            java.lang.Object r2 = D1.v.f(r2, r0)
            Di.t r2 = (Di.t) r2
            return r2
    }

    @Override // Bi.m
    public final Gi.a d() {
            r0 = this;
            Di.t r0 = r0.L()
            return r0
    }

    @Override // Bi.m
    public final java.lang.Iterable m() {
            r4 = this;
            java.lang.Iterable r0 = super.m()
            Di.g r1 = new Di.g
            tj.c r2 = r4.f1464d
            Hi.N r4 = r4.l()
            java.lang.String r3 = "getBuiltInsModule(...)"
            kotlin.jvm.internal.l.f(r4, r3)
            r1.<init>(r2, r4)
            java.util.ArrayList r4 = p042bi.v.t0(r0, r1)
            return r4
    }

    @Override // Bi.m
    public final Gi.c q() {
            r0 = this;
            Di.t r0 = r0.L()
            return r0
    }
}
