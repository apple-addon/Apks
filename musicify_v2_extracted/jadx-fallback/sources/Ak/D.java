package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.reflect.Method f588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jk.u f589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final jk.t f592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final jk.w f593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f596i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Ak.z<?>[] f597j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f598k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final java.util.regex.Pattern f599x = null;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final java.util.regex.Pattern f600y = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ak.G f601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.reflect.Method f602b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.annotation.Annotation[] f603c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.annotation.Annotation[][] f604d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.reflect.Type[] f605e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f606f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f607g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f608h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f609i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f610j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f611k;
        public boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f612m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public java.lang.String f613n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f614o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f615p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f616q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public java.lang.String f617r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public jk.t f618s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public jk.w f619t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public java.util.LinkedHashSet f620u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Ak.z<?>[] f621v;
        public boolean w;

        static {
                java.lang.String r0 = "\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}"
                java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
                Ak.D.a.f599x = r0
                java.lang.String r0 = "[a-zA-Z][a-zA-Z0-9_-]*"
                java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
                Ak.D.a.f600y = r0
                return
        }

        public a(Ak.G r1, java.lang.reflect.Method r2) {
                r0 = this;
                r0.<init>()
                r0.f601a = r1
                r0.f602b = r2
                java.lang.annotation.Annotation[] r1 = r2.getAnnotations()
                r0.f603c = r1
                java.lang.reflect.Type[] r1 = r2.getGenericParameterTypes()
                r0.f605e = r1
                java.lang.annotation.Annotation[][] r1 = r2.getParameterAnnotations()
                r0.f604d = r1
                return
        }

        public static java.lang.Class<?> a(java.lang.Class<?> r1) {
                java.lang.Class r0 = java.lang.Boolean.TYPE
                if (r0 != r1) goto L7
                java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
                return r1
            L7:
                java.lang.Class r0 = java.lang.Byte.TYPE
                if (r0 != r1) goto Le
                java.lang.Class<java.lang.Byte> r1 = java.lang.Byte.class
                return r1
            Le:
                java.lang.Class r0 = java.lang.Character.TYPE
                if (r0 != r1) goto L15
                java.lang.Class<java.lang.Character> r1 = java.lang.Character.class
                return r1
            L15:
                java.lang.Class r0 = java.lang.Double.TYPE
                if (r0 != r1) goto L1c
                java.lang.Class<java.lang.Double> r1 = java.lang.Double.class
                return r1
            L1c:
                java.lang.Class r0 = java.lang.Float.TYPE
                if (r0 != r1) goto L23
                java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
                return r1
            L23:
                java.lang.Class r0 = java.lang.Integer.TYPE
                if (r0 != r1) goto L2a
                java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
                return r1
            L2a:
                java.lang.Class r0 = java.lang.Long.TYPE
                if (r0 != r1) goto L31
                java.lang.Class<java.lang.Long> r1 = java.lang.Long.class
                return r1
            L31:
                java.lang.Class r0 = java.lang.Short.TYPE
                if (r0 != r1) goto L37
                java.lang.Class<java.lang.Short> r1 = java.lang.Short.class
            L37:
                return r1
        }

        public final void b(java.lang.String r5, java.lang.String r6, boolean r7) {
                r4 = this;
                java.lang.String r0 = r4.f613n
                java.lang.reflect.Method r1 = r4.f602b
                r2 = 0
                if (r0 != 0) goto L5c
                r4.f613n = r5
                r4.f614o = r7
                boolean r5 = r6.isEmpty()
                if (r5 == 0) goto L12
                return
            L12:
                r5 = 63
                int r5 = r6.indexOf(r5)
                r7 = -1
                java.util.regex.Pattern r0 = Ak.D.a.f599x
                r3 = 1
                if (r5 == r7) goto L40
                int r7 = r6.length()
                int r7 = r7 - r3
                if (r5 >= r7) goto L40
                int r5 = r5 + r3
                java.lang.String r5 = r6.substring(r5)
                java.util.regex.Matcher r7 = r0.matcher(r5)
                boolean r7 = r7.find()
                if (r7 != 0) goto L35
                goto L40
            L35:
                java.lang.Object[] r4 = new java.lang.Object[]{r5}
                java.lang.String r5 = "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query."
                java.lang.IllegalArgumentException r4 = Ak.K.j(r1, r2, r5, r4)
                throw r4
            L40:
                r4.f617r = r6
                java.util.regex.Matcher r5 = r0.matcher(r6)
                java.util.LinkedHashSet r6 = new java.util.LinkedHashSet
                r6.<init>()
            L4b:
                boolean r7 = r5.find()
                if (r7 == 0) goto L59
                java.lang.String r7 = r5.group(r3)
                r6.add(r7)
                goto L4b
            L59:
                r4.f620u = r6
                return
            L5c:
                java.lang.Object[] r4 = new java.lang.Object[]{r0, r5}
                java.lang.String r5 = "Only one HTTP method is allowed. Found: %s and %s."
                java.lang.IllegalArgumentException r4 = Ak.K.j(r1, r2, r5, r4)
                throw r4
        }

        public final void c(int r2, java.lang.reflect.Type r3) {
                r1 = this;
                boolean r0 = Ak.K.g(r3)
                if (r0 != 0) goto L7
                return
            L7:
                java.lang.Object[] r3 = new java.lang.Object[]{r3}
                java.lang.reflect.Method r1 = r1.f602b
                java.lang.String r0 = "Parameter type must not include a type variable or wildcard: %s"
                java.lang.IllegalArgumentException r1 = Ak.K.k(r1, r2, r0, r3)
                throw r1
        }
    }

    public D(Ak.D.a r2) {
            r1 = this;
            r1.<init>()
            java.lang.reflect.Method r0 = r2.f602b
            r1.f588a = r0
            Ak.G r0 = r2.f601a
            jk.u r0 = r0.f628c
            r1.f589b = r0
            java.lang.String r0 = r2.f613n
            r1.f590c = r0
            java.lang.String r0 = r2.f617r
            r1.f591d = r0
            jk.t r0 = r2.f618s
            r1.f592e = r0
            jk.w r0 = r2.f619t
            r1.f593f = r0
            boolean r0 = r2.f614o
            r1.f594g = r0
            boolean r0 = r2.f615p
            r1.f595h = r0
            boolean r0 = r2.f616q
            r1.f596i = r0
            Ak.z<?>[] r0 = r2.f621v
            r1.f597j = r0
            boolean r2 = r2.w
            r1.f598k = r2
            return
    }
}
