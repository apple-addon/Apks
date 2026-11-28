package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends p109ej.h implements p109ej.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Yi.n f27258e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Yi.n.a f27259f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f27260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.List<Yi.n.c> f27261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f27262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27263d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<Yi.n> {
        @Override // p109ej.r
        public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                r0 = this;
                Yi.n r0 = new Yi.n
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.b<Yi.n, Yi.n.b> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.List<Yi.n.c> f27265c;

        public b() {
                r1 = this;
                r1.<init>()
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.f27265c = r0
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
                Yi.n r1 = r1.f()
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
                Yi.n$b r0 = new Yi.n$b
                r0.<init>()
                Yi.n r1 = r1.f()
                r0.g(r1)
                return r0
        }

        @Override // ej.h.b
        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r1 = this;
                Yi.n$b r0 = new Yi.n$b
                r0.<init>()
                Yi.n r1 = r1.f()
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
                Yi.n r1 = (Yi.n) r1
                r0.g(r1)
                return r0
        }

        public final Yi.n f() {
                r3 = this;
                Yi.n r0 = new Yi.n
                r0.<init>(r3)
                int r1 = r3.f27264b
                r2 = 1
                r1 = r1 & r2
                if (r1 != r2) goto L19
                java.util.List<Yi.n$c> r1 = r3.f27265c
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                r3.f27265c = r1
                int r1 = r3.f27264b
                r1 = r1 & (-2)
                r3.f27264b = r1
            L19:
                java.util.List<Yi.n$c> r3 = r3.f27265c
                r0.f27261b = r3
                return r0
        }

        public final void g(Yi.n r4) {
                r3 = this;
                Yi.n r0 = Yi.n.f27258e
                if (r4 != r0) goto L5
                return
            L5:
                java.util.List<Yi.n$c> r0 = r4.f27261b
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L3b
                java.util.List<Yi.n$c> r0 = r3.f27265c
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L20
                java.util.List<Yi.n$c> r0 = r4.f27261b
                r3.f27265c = r0
                int r0 = r3.f27264b
                r0 = r0 & (-2)
                r3.f27264b = r0
                goto L3b
            L20:
                int r0 = r3.f27264b
                r1 = 1
                r0 = r0 & r1
                if (r0 == r1) goto L34
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<Yi.n$c> r2 = r3.f27265c
                r0.<init>(r2)
                r3.f27265c = r0
                int r0 = r3.f27264b
                r0 = r0 | r1
                r3.f27264b = r0
            L34:
                java.util.List<Yi.n$c> r0 = r3.f27265c
                java.util.List<Yi.n$c> r1 = r4.f27261b
                r0.addAll(r1)
            L3b:
                ej.c r0 = r3.f57381a
                ej.c r4 = r4.f27260a
                ej.c r4 = r0.e(r4)
                r3.f57381a = r4
                return
        }

        public final void h(p109ej.d r3, p109ej.f r4) throws java.io.IOException {
                r2 = this;
                r0 = 0
                Yi.n$a r1 = Yi.n.f27259f     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                Yi.n r1 = new Yi.n     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r2.g(r1)
                return
            Lf:
                r3 = move-exception
                goto L19
            L11:
                r3 = move-exception
                ej.p r4 = r3.f57396a     // Catch: java.lang.Throwable -> Lf
                Yi.n r4 = (Yi.n) r4     // Catch: java.lang.Throwable -> Lf
                throw r3     // Catch: java.lang.Throwable -> L17
            L17:
                r3 = move-exception
                r0 = r4
            L19:
                if (r0 == 0) goto L1e
                r2.g(r0)
            L1e:
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p109ej.h implements p109ej.q {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Yi.n.c f27266h = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Yi.n.c.a f27267j = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p109ej.c f27268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27271d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Yi.n.c.EnumC0306c f27272e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte f27273f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f27274g;

        /* JADX INFO: compiled from: MusicApp */
        public static class a extends p109ej.b<Yi.n.c> {
            @Override // p109ej.r
            public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                    r0 = this;
                    Yi.n$c r0 = new Yi.n$c
                    r0.<init>(r1)
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends ej.h.b<Yi.n.c, Yi.n.c.b> implements p109ej.q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f27275b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f27276c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f27277d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public Yi.n.c.EnumC0306c f27278e;

            public b() {
                    r1 = this;
                    r1.<init>()
                    r0 = -1
                    r1.f27276c = r0
                    Yi.n$c$c r0 = Yi.n.c.EnumC0306c.PACKAGE
                    r1.f27278e = r0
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
                    Yi.n$c r1 = r1.f()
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
                    Yi.n$c$b r0 = new Yi.n$c$b
                    r0.<init>()
                    Yi.n$c r1 = r1.f()
                    r0.g(r1)
                    return r0
            }

            @Override // ej.h.b
            public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                    r1 = this;
                    Yi.n$c$b r0 = new Yi.n$c$b
                    r0.<init>()
                    Yi.n$c r1 = r1.f()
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
                    Yi.n$c r1 = (Yi.n.c) r1
                    r0.g(r1)
                    return r0
            }

            public final Yi.n.c f() {
                    r5 = this;
                    Yi.n$c r0 = new Yi.n$c
                    r0.<init>(r5)
                    int r1 = r5.f27275b
                    r2 = r1 & 1
                    r3 = 1
                    if (r2 != r3) goto Ld
                    goto Le
                Ld:
                    r3 = 0
                Le:
                    int r2 = r5.f27276c
                    r0.f27270c = r2
                    r2 = r1 & 2
                    r4 = 2
                    if (r2 != r4) goto L19
                    r3 = r3 | 2
                L19:
                    int r2 = r5.f27277d
                    r0.f27271d = r2
                    r2 = 4
                    r1 = r1 & r2
                    if (r1 != r2) goto L23
                    r3 = r3 | 4
                L23:
                    Yi.n$c$c r5 = r5.f27278e
                    r0.f27272e = r5
                    r0.f27269b = r3
                    return r0
            }

            public final void g(Yi.n.c r5) {
                    r4 = this;
                    Yi.n$c r0 = Yi.n.c.f27266h
                    if (r5 != r0) goto L5
                    return
                L5:
                    int r0 = r5.f27269b
                    r1 = r0 & 1
                    r2 = 1
                    if (r1 != r2) goto L15
                    int r1 = r5.f27270c
                    int r3 = r4.f27275b
                    r2 = r2 | r3
                    r4.f27275b = r2
                    r4.f27276c = r1
                L15:
                    r1 = r0 & 2
                    r2 = 2
                    if (r1 != r2) goto L23
                    int r1 = r5.f27271d
                    int r3 = r4.f27275b
                    r2 = r2 | r3
                    r4.f27275b = r2
                    r4.f27277d = r1
                L23:
                    r1 = 4
                    r0 = r0 & r1
                    if (r0 != r1) goto L33
                    Yi.n$c$c r0 = r5.f27272e
                    r0.getClass()
                    int r2 = r4.f27275b
                    r1 = r1 | r2
                    r4.f27275b = r1
                    r4.f27278e = r0
                L33:
                    ej.c r0 = r4.f57381a
                    ej.c r5 = r5.f27268a
                    ej.c r5 = r0.e(r5)
                    r4.f57381a = r5
                    return
            }

            public final void h(p109ej.d r2, p109ej.f r3) throws java.io.IOException {
                    r1 = this;
                    r3 = 0
                    Yi.n$c$a r0 = Yi.n.c.f27267j     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                    r0.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                    Yi.n$c r0 = new Yi.n$c     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                    r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                    r1.g(r0)
                    return
                Lf:
                    r2 = move-exception
                    goto L19
                L11:
                    r2 = move-exception
                    ej.p r0 = r2.f57396a     // Catch: java.lang.Throwable -> Lf
                    Yi.n$c r0 = (Yi.n.c) r0     // Catch: java.lang.Throwable -> Lf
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

        /* JADX INFO: renamed from: Yi.n$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final enum EnumC0306c extends java.lang.Enum<Yi.n.c.EnumC0306c> implements ej.i.a {
            private static final /* synthetic */ Yi.n.c.EnumC0306c[] $VALUES = null;
            public static final Yi.n.c.EnumC0306c CLASS = null;
            public static final Yi.n.c.EnumC0306c LOCAL = null;
            public static final Yi.n.c.EnumC0306c PACKAGE = null;
            private static ej.i.b<Yi.n.c.EnumC0306c> internalValueMap;
            private final int value;

            /* JADX INFO: renamed from: Yi.n$c$c$a */
            /* JADX INFO: compiled from: MusicApp */
            public static class a implements ej.i.b<Yi.n.c.EnumC0306c> {
            }

            static {
                    Yi.n$c$c r0 = new Yi.n$c$c
                    java.lang.String r1 = "CLASS"
                    r2 = 0
                    r0.<init>(r1, r2, r2)
                    Yi.n.c.EnumC0306c.CLASS = r0
                    Yi.n$c$c r1 = new Yi.n$c$c
                    java.lang.String r2 = "PACKAGE"
                    r3 = 1
                    r1.<init>(r2, r3, r3)
                    Yi.n.c.EnumC0306c.PACKAGE = r1
                    Yi.n$c$c r2 = new Yi.n$c$c
                    java.lang.String r3 = "LOCAL"
                    r4 = 2
                    r2.<init>(r3, r4, r4)
                    Yi.n.c.EnumC0306c.LOCAL = r2
                    Yi.n$c$c[] r0 = new Yi.n.c.EnumC0306c[]{r0, r1, r2}
                    Yi.n.c.EnumC0306c.$VALUES = r0
                    Yi.n$c$c$a r0 = new Yi.n$c$c$a
                    r0.<init>()
                    Yi.n.c.EnumC0306c.internalValueMap = r0
                    return
            }

            public EnumC0306c(java.lang.String r1, int r2, int r3) {
                    r0 = this;
                    r0.<init>(r1, r2)
                    r0.value = r3
                    return
            }

            public static Yi.n.c.EnumC0306c valueOf(java.lang.String r1) {
                    java.lang.Class<Yi.n$c$c> r0 = Yi.n.c.EnumC0306c.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    Yi.n$c$c r1 = (Yi.n.c.EnumC0306c) r1
                    return r1
            }

            public static Yi.n.c.EnumC0306c[] values() {
                    Yi.n$c$c[] r0 = Yi.n.c.EnumC0306c.$VALUES
                    java.lang.Object r0 = r0.clone()
                    Yi.n$c$c[] r0 = (Yi.n.c.EnumC0306c[]) r0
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
                Yi.n$c$a r0 = new Yi.n$c$a
                r0.<init>()
                Yi.n.c.f27267j = r0
                Yi.n$c r0 = new Yi.n$c
                r0.<init>()
                Yi.n.c.f27266h = r0
                r1 = -1
                r0.f27270c = r1
                r1 = 0
                r0.f27271d = r1
                Yi.n$c$c r1 = Yi.n.c.EnumC0306c.PACKAGE
                r0.f27272e = r1
                return
        }

        public c() {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.f27273f = r0
                r1.f27274g = r0
                ej.o r0 = p109ej.c.f57350a
                r1.f27268a = r0
                return
        }

        public c(Yi.n.c.b r2) {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.f27273f = r0
                r1.f27274g = r0
                ej.c r2 = r2.f57381a
                r1.f27268a = r2
                return
        }

        public c(p109ej.d r8) throws p109ej.j {
                r7 = this;
                r7.<init>()
                r0 = -1
                r7.f27273f = r0
                r7.f27274g = r0
                r7.f27270c = r0
                r0 = 0
                r7.f27271d = r0
                Yi.n$c$c r1 = Yi.n.c.EnumC0306c.PACKAGE
                r7.f27272e = r1
                ej.c$b r1 = new ej.c$b
                r1.<init>()
                r2 = 1
                ej.e r3 = p109ej.e.j(r1, r2)
            L1b:
                if (r0 != 0) goto L9e
                int r4 = r8.n()     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                if (r4 == 0) goto L36
                r5 = 8
                if (r4 == r5) goto L70
                r5 = 16
                r6 = 2
                if (r4 == r5) goto L64
                r5 = 24
                if (r4 == r5) goto L38
                boolean r4 = r8.q(r4, r3)     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                if (r4 != 0) goto L1b
            L36:
                r0 = r2
                goto L1b
            L38:
                int r5 = r8.k()     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                if (r5 == 0) goto L4a
                if (r5 == r2) goto L47
                if (r5 == r6) goto L44
                r6 = 0
                goto L4c
            L44:
                Yi.n$c$c r6 = Yi.n.c.EnumC0306c.LOCAL     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                goto L4c
            L47:
                Yi.n$c$c r6 = Yi.n.c.EnumC0306c.PACKAGE     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                goto L4c
            L4a:
                Yi.n$c$c r6 = Yi.n.c.EnumC0306c.CLASS     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
            L4c:
                if (r6 != 0) goto L5b
                r3.v(r4)     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                r3.v(r5)     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                goto L1b
            L55:
                r8 = move-exception
                goto L8b
            L57:
                r8 = move-exception
                goto L7c
            L59:
                r8 = move-exception
                goto L88
            L5b:
                int r4 = r7.f27269b     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                r4 = r4 | 4
                r7.f27269b = r4     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                r7.f27272e = r6     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                goto L1b
            L64:
                int r4 = r7.f27269b     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                r4 = r4 | r6
                r7.f27269b = r4     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                int r4 = r8.k()     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                r7.f27271d = r4     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                goto L1b
            L70:
                int r4 = r7.f27269b     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                r4 = r4 | r2
                r7.f27269b = r4     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                int r4 = r8.k()     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                r7.f27270c = r4     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57 p109ej.j -> L59
                goto L1b
            L7c:
                ej.j r0 = new ej.j     // Catch: java.lang.Throwable -> L55
                java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L55
                r0.<init>(r8)     // Catch: java.lang.Throwable -> L55
                r0.f57396a = r7     // Catch: java.lang.Throwable -> L55
                throw r0     // Catch: java.lang.Throwable -> L55
            L88:
                r8.f57396a = r7     // Catch: java.lang.Throwable -> L55
                throw r8     // Catch: java.lang.Throwable -> L55
            L8b:
                r3.i()     // Catch: java.io.IOException -> L8e java.lang.Throwable -> L95
            L8e:
                ej.c r0 = r1.c()
                r7.f27268a = r0
                goto L9d
            L95:
                r8 = move-exception
                ej.c r0 = r1.c()
                r7.f27268a = r0
                throw r8
            L9d:
                throw r8
            L9e:
                r3.i()     // Catch: java.lang.Throwable -> La8 java.io.IOException -> Lb0
                ej.c r8 = r1.c()
                r7.f27268a = r8
                return
            La8:
                r8 = move-exception
                ej.c r0 = r1.c()
                r7.f27268a = r0
                throw r8
            Lb0:
                ej.c r8 = r1.c()
                r7.f27268a = r8
                return
        }

        @Override // p109ej.p
        public final void a(p109ej.e r3) throws java.io.IOException {
                r2 = this;
                r2.getSerializedSize()
                int r0 = r2.f27269b
                r1 = 1
                r0 = r0 & r1
                if (r0 != r1) goto Le
                int r0 = r2.f27270c
                r3.m(r1, r0)
            Le:
                int r0 = r2.f27269b
                r1 = 2
                r0 = r0 & r1
                if (r0 != r1) goto L19
                int r0 = r2.f27271d
                r3.m(r1, r0)
            L19:
                int r0 = r2.f27269b
                r1 = 4
                r0 = r0 & r1
                if (r0 != r1) goto L29
                Yi.n$c$c r0 = r2.f27272e
                int r0 = r0.getNumber()
                r1 = 3
                r3.l(r1, r0)
            L29:
                ej.c r2 = r2.f27268a
                r3.r(r2)
                return
        }

        @Override // p109ej.p
        public final int getSerializedSize() {
                r3 = this;
                int r0 = r3.f27274g
                r1 = -1
                if (r0 == r1) goto L6
                return r0
            L6:
                int r0 = r3.f27269b
                r1 = 1
                r0 = r0 & r1
                if (r0 != r1) goto L13
                int r0 = r3.f27270c
                int r0 = p109ej.e.b(r1, r0)
                goto L14
            L13:
                r0 = 0
            L14:
                int r1 = r3.f27269b
                r2 = 2
                r1 = r1 & r2
                if (r1 != r2) goto L21
                int r1 = r3.f27271d
                int r1 = p109ej.e.b(r2, r1)
                int r0 = r0 + r1
            L21:
                int r1 = r3.f27269b
                r2 = 4
                r1 = r1 & r2
                if (r1 != r2) goto L33
                Yi.n$c$c r1 = r3.f27272e
                int r1 = r1.getNumber()
                r2 = 3
                int r1 = p109ej.e.a(r2, r1)
                int r0 = r0 + r1
            L33:
                ej.c r1 = r3.f27268a
                int r1 = r1.size()
                int r1 = r1 + r0
                r3.f27274g = r1
                return r1
        }

        @Override // p109ej.q
        public final boolean isInitialized() {
                r4 = this;
                byte r0 = r4.f27273f
                r1 = 1
                if (r0 != r1) goto L6
                return r1
            L6:
                r2 = 0
                if (r0 != 0) goto La
                return r2
            La:
                int r0 = r4.f27269b
                r3 = 2
                r0 = r0 & r3
                if (r0 != r3) goto L13
                r4.f27273f = r1
                return r1
            L13:
                r4.f27273f = r2
                return r2
        }

        @Override // p109ej.p
        public final ej.p.a newBuilderForType() {
                r0 = this;
                Yi.n$c$b r0 = new Yi.n$c$b
                r0.<init>()
                return r0
        }

        @Override // p109ej.p
        public final ej.p.a toBuilder() {
                r1 = this;
                Yi.n$c$b r0 = new Yi.n$c$b
                r0.<init>()
                r0.g(r1)
                return r0
        }
    }

    static {
            Yi.n$a r0 = new Yi.n$a
            r0.<init>()
            Yi.n.f27259f = r0
            Yi.n r0 = new Yi.n
            r0.<init>()
            Yi.n.f27258e = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.f27261b = r1
            return
    }

    public n() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f27262c = r0
            r1.f27263d = r0
            ej.o r0 = p109ej.c.f57350a
            r1.f27260a = r0
            return
    }

    public n(Yi.n.b r2) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f27262c = r0
            r1.f27263d = r0
            ej.c r2 = r2.f57381a
            r1.f27260a = r2
            return
    }

    public n(p109ej.d r8, p109ej.f r9) throws p109ej.j {
            r7 = this;
            r7.<init>()
            r0 = -1
            r7.f27262c = r0
            r7.f27263d = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r7.f27261b = r0
            ej.c$b r0 = new ej.c$b
            r0.<init>()
            r1 = 1
            ej.e r2 = p109ej.e.j(r0, r1)
            r3 = 0
            r4 = r3
        L18:
            if (r3 != 0) goto L75
            int r5 = r8.n()     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39 p109ej.j -> L3b
            if (r5 == 0) goto L2a
            r6 = 10
            if (r5 == r6) goto L2c
            boolean r5 = r8.q(r5, r2)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39 p109ej.j -> L3b
            if (r5 != 0) goto L18
        L2a:
            r3 = r1
            goto L18
        L2c:
            if (r4 == r1) goto L3d
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39 p109ej.j -> L3b
            r5.<init>()     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39 p109ej.j -> L3b
            r7.f27261b = r5     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39 p109ej.j -> L3b
            r4 = r1
            goto L3d
        L37:
            r8 = move-exception
            goto L58
        L39:
            r8 = move-exception
            goto L49
        L3b:
            r8 = move-exception
            goto L55
        L3d:
            java.util.List<Yi.n$c> r5 = r7.f27261b     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39 p109ej.j -> L3b
            Yi.n$c$a r6 = Yi.n.c.f27267j     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39 p109ej.j -> L3b
            ej.p r6 = r8.g(r6, r9)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39 p109ej.j -> L3b
            r5.add(r6)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39 p109ej.j -> L3b
            goto L18
        L49:
            ej.j r9 = new ej.j     // Catch: java.lang.Throwable -> L37
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L37
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L37
            r9.f57396a = r7     // Catch: java.lang.Throwable -> L37
            throw r9     // Catch: java.lang.Throwable -> L37
        L55:
            r8.f57396a = r7     // Catch: java.lang.Throwable -> L37
            throw r8     // Catch: java.lang.Throwable -> L37
        L58:
            if (r4 != r1) goto L62
            java.util.List<Yi.n$c> r9 = r7.f27261b
            java.util.List r9 = java.util.Collections.unmodifiableList(r9)
            r7.f27261b = r9
        L62:
            r2.i()     // Catch: java.io.IOException -> L65 java.lang.Throwable -> L6c
        L65:
            ej.c r9 = r0.c()
            r7.f27260a = r9
            goto L74
        L6c:
            r8 = move-exception
            ej.c r9 = r0.c()
            r7.f27260a = r9
            throw r8
        L74:
            throw r8
        L75:
            if (r4 != r1) goto L7f
            java.util.List<Yi.n$c> r8 = r7.f27261b
            java.util.List r8 = java.util.Collections.unmodifiableList(r8)
            r7.f27261b = r8
        L7f:
            r2.i()     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L91
            ej.c r8 = r0.c()
            r7.f27260a = r8
            return
        L89:
            r8 = move-exception
            ej.c r9 = r0.c()
            r7.f27260a = r9
            throw r8
        L91:
            ej.c r8 = r0.c()
            r7.f27260a = r8
            return
    }

    @Override // p109ej.p
    public final void a(p109ej.e r4) throws java.io.IOException {
            r3 = this;
            r3.getSerializedSize()
            r0 = 0
        L4:
            java.util.List<Yi.n$c> r1 = r3.f27261b
            int r1 = r1.size()
            if (r0 >= r1) goto L1b
            java.util.List<Yi.n$c> r1 = r3.f27261b
            java.lang.Object r1 = r1.get(r0)
            ej.p r1 = (p109ej.p) r1
            r2 = 1
            r4.o(r2, r1)
            int r0 = r0 + 1
            goto L4
        L1b:
            ej.c r3 = r3.f27260a
            r4.r(r3)
            return
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
            r4 = this;
            int r0 = r4.f27263d
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            r0 = 0
            r1 = r0
        L8:
            java.util.List<Yi.n$c> r2 = r4.f27261b
            int r2 = r2.size()
            if (r0 >= r2) goto L21
            java.util.List<Yi.n$c> r2 = r4.f27261b
            java.lang.Object r2 = r2.get(r0)
            ej.p r2 = (p109ej.p) r2
            r3 = 1
            int r2 = p109ej.e.d(r3, r2)
            int r1 = r1 + r2
            int r0 = r0 + 1
            goto L8
        L21:
            ej.c r0 = r4.f27260a
            int r0 = r0.size()
            int r0 = r0 + r1
            r4.f27263d = r0
            return r0
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
            r4 = this;
            byte r0 = r4.f27262c
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            r2 = 0
            if (r0 != 0) goto La
            return r2
        La:
            r0 = r2
        Lb:
            java.util.List<Yi.n$c> r3 = r4.f27261b
            int r3 = r3.size()
            if (r0 >= r3) goto L27
            java.util.List<Yi.n$c> r3 = r4.f27261b
            java.lang.Object r3 = r3.get(r0)
            Yi.n$c r3 = (Yi.n.c) r3
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L24
            r4.f27262c = r2
            return r2
        L24:
            int r0 = r0 + 1
            goto Lb
        L27:
            r4.f27262c = r1
            return r1
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
            r0 = this;
            Yi.n$b r0 = new Yi.n$b
            r0.<init>()
            return r0
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
            r1 = this;
            Yi.n$b r0 = new Yi.n$b
            r0.<init>()
            r0.g(r1)
            return r0
    }
}
