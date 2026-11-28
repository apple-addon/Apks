package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends p109ej.h implements p109ej.q {
    public static final Yi.u l = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Yi.u.a f27404x = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f27405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Yi.u.c f27409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Yi.u.d f27412h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f27413j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f27414k;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<Yi.u> {
        @Override // p109ej.r
        public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                r0 = this;
                Yi.u r0 = new Yi.u
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.b<Yi.u, Yi.u.b> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27416c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27417d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Yi.u.c f27418e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27419f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f27420g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Yi.u.d f27421h;

        public b() {
                r1 = this;
                r1.<init>()
                Yi.u$c r0 = Yi.u.c.ERROR
                r1.f27418e = r0
                Yi.u$d r0 = Yi.u.d.LANGUAGE_VERSION
                r1.f27421h = r0
                return
        }

        @Override // p109ej.a.AbstractC0676a
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a b(p109ej.d r1, p109ej.f r2) throws java.io.IOException {
                r0 = this;
                r0.h(r1, r2)
                return r0
        }

        @Override // ej.p.a
        public final p109ej.p build() {
                r1 = this;
                Yi.u r1 = r1.f()
                boolean r0 = r1.isInitialized()
                if (r0 == 0) goto Lb
                return r1
            Lb:
                ej.v r1 = new ej.v
                r1.<init>()
                throw r1
        }

        @Override // ej.h.b
        public final ej.h.b c() {
                r1 = this;
                Yi.u$b r0 = new Yi.u$b
                r0.<init>()
                Yi.u r1 = r1.f()
                r0.g(r1)
                return r0
        }

        @Override // ej.h.b
        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r1 = this;
                Yi.u$b r0 = new Yi.u$b
                r0.<init>()
                Yi.u r1 = r1.f()
                r0.g(r1)
                return r0
        }

        @Override // p109ej.a.AbstractC0676a, ej.p.a
        public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d r1, p109ej.f r2) throws java.io.IOException {
                r0 = this;
                r0.h(r1, r2)
                return r0
        }

        @Override // ej.h.b
        public final /* bridge */ /* synthetic */ ej.h.b e(p109ej.h r1) {
                r0 = this;
                Yi.u r1 = (Yi.u) r1
                r0.g(r1)
                return r0
        }

        public final Yi.u f() {
                r5 = this;
                Yi.u r0 = new Yi.u
                r0.<init>(r5)
                int r1 = r5.f27415b
                r2 = r1 & 1
                r3 = 1
                if (r2 != r3) goto Ld
                goto Le
            Ld:
                r3 = 0
            Le:
                int r2 = r5.f27416c
                r0.f27407c = r2
                r2 = r1 & 2
                r4 = 2
                if (r2 != r4) goto L19
                r3 = r3 | 2
            L19:
                int r2 = r5.f27417d
                r0.f27408d = r2
                r2 = r1 & 4
                r4 = 4
                if (r2 != r4) goto L24
                r3 = r3 | 4
            L24:
                Yi.u$c r2 = r5.f27418e
                r0.f27409e = r2
                r2 = r1 & 8
                r4 = 8
                if (r2 != r4) goto L30
                r3 = r3 | 8
            L30:
                int r2 = r5.f27419f
                r0.f27410f = r2
                r2 = r1 & 16
                r4 = 16
                if (r2 != r4) goto L3c
                r3 = r3 | 16
            L3c:
                int r2 = r5.f27420g
                r0.f27411g = r2
                r2 = 32
                r1 = r1 & r2
                if (r1 != r2) goto L47
                r3 = r3 | 32
            L47:
                Yi.u$d r5 = r5.f27421h
                r0.f27412h = r5
                r0.f27406b = r3
                return r0
        }

        public final void g(Yi.u r5) {
                r4 = this;
                Yi.u r0 = Yi.u.l
                if (r5 != r0) goto L5
                return
            L5:
                int r0 = r5.f27406b
                r1 = r0 & 1
                r2 = 1
                if (r1 != r2) goto L15
                int r1 = r5.f27407c
                int r3 = r4.f27415b
                r2 = r2 | r3
                r4.f27415b = r2
                r4.f27416c = r1
            L15:
                r1 = r0 & 2
                r2 = 2
                if (r1 != r2) goto L23
                int r1 = r5.f27408d
                int r3 = r4.f27415b
                r2 = r2 | r3
                r4.f27415b = r2
                r4.f27417d = r1
            L23:
                r1 = 4
                r0 = r0 & r1
                if (r0 != r1) goto L33
                Yi.u$c r0 = r5.f27409e
                r0.getClass()
                int r2 = r4.f27415b
                r1 = r1 | r2
                r4.f27415b = r1
                r4.f27418e = r0
            L33:
                int r0 = r5.f27406b
                r1 = r0 & 8
                r2 = 8
                if (r1 != r2) goto L44
                int r1 = r5.f27410f
                int r3 = r4.f27415b
                r2 = r2 | r3
                r4.f27415b = r2
                r4.f27419f = r1
            L44:
                r1 = r0 & 16
                r2 = 16
                if (r1 != r2) goto L53
                int r1 = r5.f27411g
                int r3 = r4.f27415b
                r2 = r2 | r3
                r4.f27415b = r2
                r4.f27420g = r1
            L53:
                r1 = 32
                r0 = r0 & r1
                if (r0 != r1) goto L64
                Yi.u$d r0 = r5.f27412h
                r0.getClass()
                int r2 = r4.f27415b
                r1 = r1 | r2
                r4.f27415b = r1
                r4.f27421h = r0
            L64:
                ej.c r0 = r4.f57381a
                ej.c r5 = r5.f27405a
                ej.c r5 = r0.e(r5)
                r4.f57381a = r5
                return
        }

        public final void h(p109ej.d r2, p109ej.f r3) throws java.io.IOException {
                r1 = this;
                r3 = 0
                Yi.u$a r0 = Yi.u.f27404x     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r0.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                Yi.u r0 = new Yi.u     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.g(r0)
                return
            Lf:
                r2 = move-exception
                goto L19
            L11:
                r2 = move-exception
                ej.p r0 = r2.f57396a     // Catch: java.lang.Throwable -> Lf
                Yi.u r0 = (Yi.u) r0     // Catch: java.lang.Throwable -> Lf
                throw r2     // Catch: java.lang.Throwable -> L17
            L17:
                r2 = move-exception
                r3 = r0
            L19:
                if (r3 == 0) goto L1e
                r1.g(r3)
            L1e:
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<Yi.u.c> implements ej.i.a {
        private static final /* synthetic */ Yi.u.c[] $VALUES = null;
        public static final Yi.u.c ERROR = null;
        public static final Yi.u.c HIDDEN = null;
        public static final Yi.u.c WARNING = null;
        private static ej.i.b<Yi.u.c> internalValueMap;
        private final int value;

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements ej.i.b<Yi.u.c> {
        }

        static {
                Yi.u$c r0 = new Yi.u$c
                java.lang.String r1 = "WARNING"
                r2 = 0
                r0.<init>(r1, r2, r2)
                Yi.u.c.WARNING = r0
                Yi.u$c r1 = new Yi.u$c
                java.lang.String r2 = "ERROR"
                r3 = 1
                r1.<init>(r2, r3, r3)
                Yi.u.c.ERROR = r1
                Yi.u$c r2 = new Yi.u$c
                java.lang.String r3 = "HIDDEN"
                r4 = 2
                r2.<init>(r3, r4, r4)
                Yi.u.c.HIDDEN = r2
                Yi.u$c[] r0 = new Yi.u.c[]{r0, r1, r2}
                Yi.u.c.$VALUES = r0
                Yi.u$c$a r0 = new Yi.u$c$a
                r0.<init>()
                Yi.u.c.internalValueMap = r0
                return
        }

        public c(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static Yi.u.c valueOf(java.lang.String r1) {
                java.lang.Class<Yi.u$c> r0 = Yi.u.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Yi.u$c r1 = (Yi.u.c) r1
                return r1
        }

        public static Yi.u.c[] values() {
                Yi.u$c[] r0 = Yi.u.c.$VALUES
                java.lang.Object r0 = r0.clone()
                Yi.u$c[] r0 = (Yi.u.c[]) r0
                return r0
        }

        @Override // ej.i.a
        public final int getNumber() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<Yi.u.d> implements ej.i.a {
        private static final /* synthetic */ Yi.u.d[] $VALUES = null;
        public static final Yi.u.d API_VERSION = null;
        public static final Yi.u.d COMPILER_VERSION = null;
        public static final Yi.u.d LANGUAGE_VERSION = null;
        private static ej.i.b<Yi.u.d> internalValueMap;
        private final int value;

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements ej.i.b<Yi.u.d> {
        }

        static {
                Yi.u$d r0 = new Yi.u$d
                java.lang.String r1 = "LANGUAGE_VERSION"
                r2 = 0
                r0.<init>(r1, r2, r2)
                Yi.u.d.LANGUAGE_VERSION = r0
                Yi.u$d r1 = new Yi.u$d
                java.lang.String r2 = "COMPILER_VERSION"
                r3 = 1
                r1.<init>(r2, r3, r3)
                Yi.u.d.COMPILER_VERSION = r1
                Yi.u$d r2 = new Yi.u$d
                java.lang.String r3 = "API_VERSION"
                r4 = 2
                r2.<init>(r3, r4, r4)
                Yi.u.d.API_VERSION = r2
                Yi.u$d[] r0 = new Yi.u.d[]{r0, r1, r2}
                Yi.u.d.$VALUES = r0
                Yi.u$d$a r0 = new Yi.u$d$a
                r0.<init>()
                Yi.u.d.internalValueMap = r0
                return
        }

        public d(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static Yi.u.d valueOf(java.lang.String r1) {
                java.lang.Class<Yi.u$d> r0 = Yi.u.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Yi.u$d r1 = (Yi.u.d) r1
                return r1
        }

        public static Yi.u.d[] values() {
                Yi.u$d[] r0 = Yi.u.d.$VALUES
                java.lang.Object r0 = r0.clone()
                Yi.u$d[] r0 = (Yi.u.d[]) r0
                return r0
        }

        @Override // ej.i.a
        public final int getNumber() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    static {
            Yi.u$a r0 = new Yi.u$a
            r0.<init>()
            Yi.u.f27404x = r0
            Yi.u r0 = new Yi.u
            r0.<init>()
            Yi.u.l = r0
            r1 = 0
            r0.f27407c = r1
            r0.f27408d = r1
            Yi.u$c r2 = Yi.u.c.ERROR
            r0.f27409e = r2
            r0.f27410f = r1
            r0.f27411g = r1
            Yi.u$d r1 = Yi.u.d.LANGUAGE_VERSION
            r0.f27412h = r1
            return
    }

    public u() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f27413j = r0
            r1.f27414k = r0
            ej.o r0 = p109ej.c.f57350a
            r1.f27405a = r0
            return
    }

    public u(Yi.u.b r2) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f27413j = r0
            r1.f27414k = r0
            ej.c r2 = r2.f57381a
            r1.f27405a = r2
            return
    }

    public u(p109ej.d r11) throws p109ej.j {
            r10 = this;
            r10.<init>()
            r0 = -1
            r10.f27413j = r0
            r10.f27414k = r0
            r0 = 0
            r10.f27407c = r0
            r10.f27408d = r0
            Yi.u$c r1 = Yi.u.c.ERROR
            r10.f27409e = r1
            r10.f27410f = r0
            r10.f27411g = r0
            Yi.u$d r1 = Yi.u.d.LANGUAGE_VERSION
            r10.f27412h = r1
            ej.c$b r1 = new ej.c$b
            r1.<init>()
            r2 = 1
            ej.e r3 = p109ej.e.j(r1, r2)
        L23:
            if (r0 != 0) goto Lf4
            int r4 = r11.n()     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            if (r4 == 0) goto L4b
            r5 = 8
            if (r4 == r5) goto Lc5
            r6 = 2
            r7 = 16
            if (r4 == r7) goto Lb8
            r8 = 24
            r9 = 0
            if (r4 == r8) goto L91
            r8 = 32
            if (r4 == r8) goto L85
            r5 = 40
            if (r4 == r5) goto L79
            r5 = 48
            if (r4 == r5) goto L4d
            boolean r4 = r11.q(r4, r3)     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            if (r4 != 0) goto L23
        L4b:
            r0 = r2
            goto L23
        L4d:
            int r5 = r11.k()     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            if (r5 == 0) goto L5e
            if (r5 == r2) goto L5b
            if (r5 == r6) goto L58
            goto L60
        L58:
            Yi.u$d r9 = Yi.u.d.API_VERSION     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            goto L60
        L5b:
            Yi.u$d r9 = Yi.u.d.COMPILER_VERSION     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            goto L60
        L5e:
            Yi.u$d r9 = Yi.u.d.LANGUAGE_VERSION     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
        L60:
            if (r9 != 0) goto L71
            r3.v(r4)     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            r3.v(r5)     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            goto L23
        L69:
            r11 = move-exception
            goto Le1
        L6c:
            r11 = move-exception
            goto Ld2
        L6e:
            r11 = move-exception
            goto Lde
        L71:
            int r4 = r10.f27406b     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            r4 = r4 | r8
            r10.f27406b = r4     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            r10.f27412h = r9     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            goto L23
        L79:
            int r4 = r10.f27406b     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            r4 = r4 | r7
            r10.f27406b = r4     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            int r4 = r11.k()     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            r10.f27411g = r4     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            goto L23
        L85:
            int r4 = r10.f27406b     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            r4 = r4 | r5
            r10.f27406b = r4     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            int r4 = r11.k()     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            r10.f27410f = r4     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            goto L23
        L91:
            int r5 = r11.k()     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            if (r5 == 0) goto La2
            if (r5 == r2) goto L9f
            if (r5 == r6) goto L9c
            goto La4
        L9c:
            Yi.u$c r9 = Yi.u.c.HIDDEN     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            goto La4
        L9f:
            Yi.u$c r9 = Yi.u.c.ERROR     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            goto La4
        La2:
            Yi.u$c r9 = Yi.u.c.WARNING     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
        La4:
            if (r9 != 0) goto Lae
            r3.v(r4)     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            r3.v(r5)     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            goto L23
        Lae:
            int r4 = r10.f27406b     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            r4 = r4 | 4
            r10.f27406b = r4     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            r10.f27409e = r9     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            goto L23
        Lb8:
            int r4 = r10.f27406b     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            r4 = r4 | r6
            r10.f27406b = r4     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            int r4 = r11.k()     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            r10.f27408d = r4     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            goto L23
        Lc5:
            int r4 = r10.f27406b     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            r4 = r4 | r2
            r10.f27406b = r4     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            int r4 = r11.k()     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            r10.f27407c = r4     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6c p109ej.j -> L6e
            goto L23
        Ld2:
            ej.j r0 = new ej.j     // Catch: java.lang.Throwable -> L69
            java.lang.String r11 = r11.getMessage()     // Catch: java.lang.Throwable -> L69
            r0.<init>(r11)     // Catch: java.lang.Throwable -> L69
            r0.f57396a = r10     // Catch: java.lang.Throwable -> L69
            throw r0     // Catch: java.lang.Throwable -> L69
        Lde:
            r11.f57396a = r10     // Catch: java.lang.Throwable -> L69
            throw r11     // Catch: java.lang.Throwable -> L69
        Le1:
            r3.i()     // Catch: java.io.IOException -> Le4 java.lang.Throwable -> Leb
        Le4:
            ej.c r0 = r1.c()
            r10.f27405a = r0
            goto Lf3
        Leb:
            r11 = move-exception
            ej.c r0 = r1.c()
            r10.f27405a = r0
            throw r11
        Lf3:
            throw r11
        Lf4:
            r3.i()     // Catch: java.lang.Throwable -> Lfe java.io.IOException -> L106
            ej.c r11 = r1.c()
            r10.f27405a = r11
            return
        Lfe:
            r11 = move-exception
            ej.c r0 = r1.c()
            r10.f27405a = r0
            throw r11
        L106:
            ej.c r11 = r1.c()
            r10.f27405a = r11
            return
    }

    @Override // p109ej.p
    public final void a(p109ej.e r4) throws java.io.IOException {
            r3 = this;
            r3.getSerializedSize()
            int r0 = r3.f27406b
            r1 = 1
            r0 = r0 & r1
            if (r0 != r1) goto Le
            int r0 = r3.f27407c
            r4.m(r1, r0)
        Le:
            int r0 = r3.f27406b
            r1 = 2
            r0 = r0 & r1
            if (r0 != r1) goto L19
            int r0 = r3.f27408d
            r4.m(r1, r0)
        L19:
            int r0 = r3.f27406b
            r1 = 4
            r0 = r0 & r1
            if (r0 != r1) goto L29
            Yi.u$c r0 = r3.f27409e
            int r0 = r0.getNumber()
            r2 = 3
            r4.l(r2, r0)
        L29:
            int r0 = r3.f27406b
            r2 = 8
            r0 = r0 & r2
            if (r0 != r2) goto L35
            int r0 = r3.f27410f
            r4.m(r1, r0)
        L35:
            int r0 = r3.f27406b
            r1 = 16
            r0 = r0 & r1
            if (r0 != r1) goto L42
            r0 = 5
            int r1 = r3.f27411g
            r4.m(r0, r1)
        L42:
            int r0 = r3.f27406b
            r1 = 32
            r0 = r0 & r1
            if (r0 != r1) goto L53
            Yi.u$d r0 = r3.f27412h
            int r0 = r0.getNumber()
            r1 = 6
            r4.l(r1, r0)
        L53:
            ej.c r3 = r3.f27405a
            r4.r(r3)
            return
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
            r4 = this;
            int r0 = r4.f27414k
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r4.f27406b
            r1 = 1
            r0 = r0 & r1
            if (r0 != r1) goto L13
            int r0 = r4.f27407c
            int r0 = p109ej.e.b(r1, r0)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r4.f27406b
            r2 = 2
            r1 = r1 & r2
            if (r1 != r2) goto L21
            int r1 = r4.f27408d
            int r1 = p109ej.e.b(r2, r1)
            int r0 = r0 + r1
        L21:
            int r1 = r4.f27406b
            r2 = 4
            r1 = r1 & r2
            if (r1 != r2) goto L33
            Yi.u$c r1 = r4.f27409e
            int r1 = r1.getNumber()
            r3 = 3
            int r1 = p109ej.e.a(r3, r1)
            int r0 = r0 + r1
        L33:
            int r1 = r4.f27406b
            r3 = 8
            r1 = r1 & r3
            if (r1 != r3) goto L41
            int r1 = r4.f27410f
            int r1 = p109ej.e.b(r2, r1)
            int r0 = r0 + r1
        L41:
            int r1 = r4.f27406b
            r2 = 16
            r1 = r1 & r2
            if (r1 != r2) goto L50
            r1 = 5
            int r2 = r4.f27411g
            int r1 = p109ej.e.b(r1, r2)
            int r0 = r0 + r1
        L50:
            int r1 = r4.f27406b
            r2 = 32
            r1 = r1 & r2
            if (r1 != r2) goto L63
            Yi.u$d r1 = r4.f27412h
            int r1 = r1.getNumber()
            r2 = 6
            int r1 = p109ej.e.a(r2, r1)
            int r0 = r0 + r1
        L63:
            ej.c r1 = r4.f27405a
            int r1 = r1.size()
            int r1 = r1 + r0
            r4.f27414k = r1
            return r1
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
            r2 = this;
            byte r0 = r2.f27413j
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            r2.f27413j = r1
            return r1
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
            r0 = this;
            Yi.u$b r0 = new Yi.u$b
            r0.<init>()
            return r0
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
            r1 = this;
            Yi.u$b r0 = new Yi.u$b
            r0.<init>()
            r0.g(r1)
            return r0
    }
}
