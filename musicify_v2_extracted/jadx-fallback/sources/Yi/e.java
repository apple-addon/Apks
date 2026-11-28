package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends p109ej.h implements p109ej.q {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Yi.e f27116j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Yi.e.a f27117k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f27118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Yi.e.c f27120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.List<Yi.g> f27121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Yi.g f27122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Yi.e.d f27123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f27124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27125h;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<Yi.e> {
        @Override // p109ej.r
        public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                r0 = this;
                Yi.e r0 = new Yi.e
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.b<Yi.e, Yi.e.b> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Yi.e.c f27127c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.util.List<Yi.g> f27128d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Yi.g f27129e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Yi.e.d f27130f;

        public b() {
                r1 = this;
                r1.<init>()
                Yi.e$c r0 = Yi.e.c.RETURNS_CONSTANT
                r1.f27127c = r0
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.f27128d = r0
                Yi.g r0 = Yi.g.f27140x
                r1.f27129e = r0
                Yi.e$d r0 = Yi.e.d.AT_MOST_ONCE
                r1.f27130f = r0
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
                Yi.e r1 = r1.f()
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
                Yi.e$b r0 = new Yi.e$b
                r0.<init>()
                Yi.e r1 = r1.f()
                r0.g(r1)
                return r0
        }

        @Override // ej.h.b
        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r1 = this;
                Yi.e$b r0 = new Yi.e$b
                r0.<init>()
                Yi.e r1 = r1.f()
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
                Yi.e r1 = (Yi.e) r1
                r0.g(r1)
                return r0
        }

        public final Yi.e f() {
                r5 = this;
                Yi.e r0 = new Yi.e
                r0.<init>(r5)
                int r1 = r5.f27126b
                r2 = r1 & 1
                r3 = 1
                if (r2 != r3) goto Ld
                goto Le
            Ld:
                r3 = 0
            Le:
                Yi.e$c r2 = r5.f27127c
                r0.f27120c = r2
                r2 = r1 & 2
                r4 = 2
                if (r2 != r4) goto L25
                java.util.List<Yi.g> r2 = r5.f27128d
                java.util.List r2 = java.util.Collections.unmodifiableList(r2)
                r5.f27128d = r2
                int r2 = r5.f27126b
                r2 = r2 & (-3)
                r5.f27126b = r2
            L25:
                java.util.List<Yi.g> r2 = r5.f27128d
                r0.f27121d = r2
                r2 = r1 & 4
                r4 = 4
                if (r2 != r4) goto L30
                r3 = r3 | 2
            L30:
                Yi.g r2 = r5.f27129e
                r0.f27122e = r2
                r2 = 8
                r1 = r1 & r2
                if (r1 != r2) goto L3b
                r3 = r3 | 4
            L3b:
                Yi.e$d r5 = r5.f27130f
                r0.f27123f = r5
                r0.f27119b = r3
                return r0
        }

        public final void g(Yi.e r5) {
                r4 = this;
                Yi.e r0 = Yi.e.f27116j
                if (r5 != r0) goto L5
                return
            L5:
                int r0 = r5.f27119b
                r1 = 1
                r0 = r0 & r1
                if (r0 != r1) goto L17
                Yi.e$c r0 = r5.f27120c
                r0.getClass()
                int r2 = r4.f27126b
                r2 = r2 | r1
                r4.f27126b = r2
                r4.f27127c = r0
            L17:
                java.util.List<Yi.g> r0 = r5.f27121d
                boolean r0 = r0.isEmpty()
                r2 = 2
                if (r0 != 0) goto L4d
                java.util.List<Yi.g> r0 = r4.f27128d
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L33
                java.util.List<Yi.g> r0 = r5.f27121d
                r4.f27128d = r0
                int r0 = r4.f27126b
                r0 = r0 & (-3)
                r4.f27126b = r0
                goto L4d
            L33:
                int r0 = r4.f27126b
                r0 = r0 & r2
                if (r0 == r2) goto L46
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<Yi.g> r3 = r4.f27128d
                r0.<init>(r3)
                r4.f27128d = r0
                int r0 = r4.f27126b
                r0 = r0 | r2
                r4.f27126b = r0
            L46:
                java.util.List<Yi.g> r0 = r4.f27128d
                java.util.List<Yi.g> r3 = r5.f27121d
                r0.addAll(r3)
            L4d:
                int r0 = r5.f27119b
                r0 = r0 & r2
                if (r0 != r2) goto L53
                goto L54
            L53:
                r1 = 0
            L54:
                r0 = 4
                if (r1 == 0) goto L7d
                Yi.g r1 = r5.f27122e
                int r2 = r4.f27126b
                r2 = r2 & r0
                if (r2 != r0) goto L76
                Yi.g r2 = r4.f27129e
                Yi.g r3 = Yi.g.f27140x
                if (r2 == r3) goto L76
                Yi.g$b r3 = new Yi.g$b
                r3.<init>()
                r3.g(r2)
                r3.g(r1)
                Yi.g r1 = r3.f()
                r4.f27129e = r1
                goto L78
            L76:
                r4.f27129e = r1
            L78:
                int r1 = r4.f27126b
                r1 = r1 | r0
                r4.f27126b = r1
            L7d:
                int r1 = r5.f27119b
                r1 = r1 & r0
                if (r1 != r0) goto L8f
                Yi.e$d r0 = r5.f27123f
                r0.getClass()
                int r1 = r4.f27126b
                r1 = r1 | 8
                r4.f27126b = r1
                r4.f27130f = r0
            L8f:
                ej.c r0 = r4.f57381a
                ej.c r5 = r5.f27118a
                ej.c r5 = r0.e(r5)
                r4.f57381a = r5
                return
        }

        public final void h(p109ej.d r3, p109ej.f r4) throws java.io.IOException {
                r2 = this;
                r0 = 0
                Yi.e$a r1 = Yi.e.f27117k     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                Yi.e r1 = new Yi.e     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r2.g(r1)
                return
            Lf:
                r3 = move-exception
                goto L19
            L11:
                r3 = move-exception
                ej.p r4 = r3.f57396a     // Catch: java.lang.Throwable -> Lf
                Yi.e r4 = (Yi.e) r4     // Catch: java.lang.Throwable -> Lf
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
    public static final enum c extends java.lang.Enum<Yi.e.c> implements ej.i.a {
        private static final /* synthetic */ Yi.e.c[] $VALUES = null;
        public static final Yi.e.c CALLS = null;
        public static final Yi.e.c RETURNS_CONSTANT = null;
        public static final Yi.e.c RETURNS_NOT_NULL = null;
        private static ej.i.b<Yi.e.c> internalValueMap;
        private final int value;

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements ej.i.b<Yi.e.c> {
        }

        static {
                Yi.e$c r0 = new Yi.e$c
                java.lang.String r1 = "RETURNS_CONSTANT"
                r2 = 0
                r0.<init>(r1, r2, r2)
                Yi.e.c.RETURNS_CONSTANT = r0
                Yi.e$c r1 = new Yi.e$c
                java.lang.String r2 = "CALLS"
                r3 = 1
                r1.<init>(r2, r3, r3)
                Yi.e.c.CALLS = r1
                Yi.e$c r2 = new Yi.e$c
                java.lang.String r3 = "RETURNS_NOT_NULL"
                r4 = 2
                r2.<init>(r3, r4, r4)
                Yi.e.c.RETURNS_NOT_NULL = r2
                Yi.e$c[] r0 = new Yi.e.c[]{r0, r1, r2}
                Yi.e.c.$VALUES = r0
                Yi.e$c$a r0 = new Yi.e$c$a
                r0.<init>()
                Yi.e.c.internalValueMap = r0
                return
        }

        public c(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static Yi.e.c valueOf(java.lang.String r1) {
                java.lang.Class<Yi.e$c> r0 = Yi.e.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Yi.e$c r1 = (Yi.e.c) r1
                return r1
        }

        public static Yi.e.c[] values() {
                Yi.e$c[] r0 = Yi.e.c.$VALUES
                java.lang.Object r0 = r0.clone()
                Yi.e$c[] r0 = (Yi.e.c[]) r0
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
    public static final enum d extends java.lang.Enum<Yi.e.d> implements ej.i.a {
        private static final /* synthetic */ Yi.e.d[] $VALUES = null;
        public static final Yi.e.d AT_LEAST_ONCE = null;
        public static final Yi.e.d AT_MOST_ONCE = null;
        public static final Yi.e.d EXACTLY_ONCE = null;
        private static ej.i.b<Yi.e.d> internalValueMap;
        private final int value;

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements ej.i.b<Yi.e.d> {
        }

        static {
                Yi.e$d r0 = new Yi.e$d
                java.lang.String r1 = "AT_MOST_ONCE"
                r2 = 0
                r0.<init>(r1, r2, r2)
                Yi.e.d.AT_MOST_ONCE = r0
                Yi.e$d r1 = new Yi.e$d
                java.lang.String r2 = "EXACTLY_ONCE"
                r3 = 1
                r1.<init>(r2, r3, r3)
                Yi.e.d.EXACTLY_ONCE = r1
                Yi.e$d r2 = new Yi.e$d
                java.lang.String r3 = "AT_LEAST_ONCE"
                r4 = 2
                r2.<init>(r3, r4, r4)
                Yi.e.d.AT_LEAST_ONCE = r2
                Yi.e$d[] r0 = new Yi.e.d[]{r0, r1, r2}
                Yi.e.d.$VALUES = r0
                Yi.e$d$a r0 = new Yi.e$d$a
                r0.<init>()
                Yi.e.d.internalValueMap = r0
                return
        }

        public d(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static Yi.e.d valueOf(java.lang.String r1) {
                java.lang.Class<Yi.e$d> r0 = Yi.e.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Yi.e$d r1 = (Yi.e.d) r1
                return r1
        }

        public static Yi.e.d[] values() {
                Yi.e$d[] r0 = Yi.e.d.$VALUES
                java.lang.Object r0 = r0.clone()
                Yi.e$d[] r0 = (Yi.e.d[]) r0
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
            Yi.e$a r0 = new Yi.e$a
            r0.<init>()
            Yi.e.f27117k = r0
            Yi.e r0 = new Yi.e
            r0.<init>()
            Yi.e.f27116j = r0
            Yi.e$c r1 = Yi.e.c.RETURNS_CONSTANT
            r0.f27120c = r1
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.f27121d = r1
            Yi.g r1 = Yi.g.f27140x
            r0.f27122e = r1
            Yi.e$d r1 = Yi.e.d.AT_MOST_ONCE
            r0.f27123f = r1
            return
    }

    public e() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f27124g = r0
            r1.f27125h = r0
            ej.o r0 = p109ej.c.f57350a
            r1.f27118a = r0
            return
    }

    public e(Yi.e.b r2) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f27124g = r0
            r1.f27125h = r0
            ej.c r2 = r2.f57381a
            r1.f27118a = r2
            return
    }

    public e(p109ej.d r10, p109ej.f r11) throws p109ej.j {
            r9 = this;
            r9.<init>()
            r0 = -1
            r9.f27124g = r0
            r9.f27125h = r0
            Yi.e$c r0 = Yi.e.c.RETURNS_CONSTANT
            r9.f27120c = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r9.f27121d = r0
            Yi.g r0 = Yi.g.f27140x
            r9.f27122e = r0
            Yi.e$d r0 = Yi.e.d.AT_MOST_ONCE
            r9.f27123f = r0
            ej.c$b r0 = new ej.c$b
            r0.<init>()
            r1 = 1
            ej.e r2 = p109ej.e.j(r0, r1)
            r3 = 0
            r4 = r3
        L24:
            r5 = 2
            if (r3 != 0) goto L10e
            int r6 = r10.n()     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            if (r6 == 0) goto L44
            r7 = 8
            r8 = 0
            if (r6 == r7) goto Lba
            r7 = 18
            if (r6 == r7) goto La1
            r7 = 26
            if (r6 == r7) goto L74
            r7 = 32
            if (r6 == r7) goto L46
            boolean r5 = r10.q(r6, r2)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            if (r5 != 0) goto L24
        L44:
            r3 = r1
            goto L24
        L46:
            int r7 = r10.k()     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            if (r7 == 0) goto L57
            if (r7 == r1) goto L54
            if (r7 == r5) goto L51
            goto L59
        L51:
            Yi.e$d r8 = Yi.e.d.AT_LEAST_ONCE     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            goto L59
        L54:
            Yi.e$d r8 = Yi.e.d.EXACTLY_ONCE     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            goto L59
        L57:
            Yi.e$d r8 = Yi.e.d.AT_MOST_ONCE     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
        L59:
            if (r8 != 0) goto L6b
            r2.v(r6)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r2.v(r7)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            goto L24
        L62:
            r10 = move-exception
            goto Lef
        L65:
            r10 = move-exception
            goto Le0
        L68:
            r10 = move-exception
            goto Lec
        L6b:
            int r6 = r9.f27119b     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r6 = r6 | 4
            r9.f27119b = r6     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r9.f27123f = r8     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            goto L24
        L74:
            int r6 = r9.f27119b     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r6 = r6 & r5
            if (r6 != r5) goto L86
            Yi.g r6 = r9.f27122e     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r6.getClass()     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            Yi.g$b r8 = new Yi.g$b     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r8.<init>()     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r8.g(r6)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
        L86:
            Yi.g$a r6 = Yi.g.f27141y     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            ej.p r6 = r10.g(r6, r11)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            Yi.g r6 = (Yi.g) r6     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r9.f27122e = r6     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            if (r8 == 0) goto L9b
            r8.g(r6)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            Yi.g r6 = r8.f()     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r9.f27122e = r6     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
        L9b:
            int r6 = r9.f27119b     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r6 = r6 | r5
            r9.f27119b = r6     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            goto L24
        La1:
            r6 = r4 & 2
            if (r6 == r5) goto Lad
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r6.<init>()     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r9.f27121d = r6     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r4 = r5
        Lad:
            java.util.List<Yi.g> r6 = r9.f27121d     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            Yi.g$a r7 = Yi.g.f27141y     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            ej.p r7 = r10.g(r7, r11)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r6.add(r7)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            goto L24
        Lba:
            int r7 = r10.k()     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            if (r7 == 0) goto Lcb
            if (r7 == r1) goto Lc8
            if (r7 == r5) goto Lc5
            goto Lcd
        Lc5:
            Yi.e$c r8 = Yi.e.c.RETURNS_NOT_NULL     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            goto Lcd
        Lc8:
            Yi.e$c r8 = Yi.e.c.CALLS     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            goto Lcd
        Lcb:
            Yi.e$c r8 = Yi.e.c.RETURNS_CONSTANT     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
        Lcd:
            if (r8 != 0) goto Ld7
            r2.v(r6)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r2.v(r7)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            goto L24
        Ld7:
            int r6 = r9.f27119b     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r6 = r6 | r1
            r9.f27119b = r6     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            r9.f27120c = r8     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65 p109ej.j -> L68
            goto L24
        Le0:
            ej.j r11 = new ej.j     // Catch: java.lang.Throwable -> L62
            java.lang.String r10 = r10.getMessage()     // Catch: java.lang.Throwable -> L62
            r11.<init>(r10)     // Catch: java.lang.Throwable -> L62
            r11.f57396a = r9     // Catch: java.lang.Throwable -> L62
            throw r11     // Catch: java.lang.Throwable -> L62
        Lec:
            r10.f57396a = r9     // Catch: java.lang.Throwable -> L62
            throw r10     // Catch: java.lang.Throwable -> L62
        Lef:
            r11 = r4 & 2
            if (r11 != r5) goto Lfb
            java.util.List<Yi.g> r11 = r9.f27121d
            java.util.List r11 = java.util.Collections.unmodifiableList(r11)
            r9.f27121d = r11
        Lfb:
            r2.i()     // Catch: java.io.IOException -> Lfe java.lang.Throwable -> L105
        Lfe:
            ej.c r11 = r0.c()
            r9.f27118a = r11
            goto L10d
        L105:
            r10 = move-exception
            ej.c r11 = r0.c()
            r9.f27118a = r11
            throw r10
        L10d:
            throw r10
        L10e:
            r10 = r4 & 2
            if (r10 != r5) goto L11a
            java.util.List<Yi.g> r10 = r9.f27121d
            java.util.List r10 = java.util.Collections.unmodifiableList(r10)
            r9.f27121d = r10
        L11a:
            r2.i()     // Catch: java.lang.Throwable -> L124 java.io.IOException -> L12c
            ej.c r10 = r0.c()
            r9.f27118a = r10
            return
        L124:
            r10 = move-exception
            ej.c r11 = r0.c()
            r9.f27118a = r11
            throw r10
        L12c:
            ej.c r10 = r0.c()
            r9.f27118a = r10
            return
    }

    @Override // p109ej.p
    public final void a(p109ej.e r4) throws java.io.IOException {
            r3 = this;
            r3.getSerializedSize()
            int r0 = r3.f27119b
            r1 = 1
            r0 = r0 & r1
            if (r0 != r1) goto L12
            Yi.e$c r0 = r3.f27120c
            int r0 = r0.getNumber()
            r4.l(r1, r0)
        L12:
            r0 = 0
        L13:
            java.util.List<Yi.g> r1 = r3.f27121d
            int r1 = r1.size()
            r2 = 2
            if (r0 >= r1) goto L2a
            java.util.List<Yi.g> r1 = r3.f27121d
            java.lang.Object r1 = r1.get(r0)
            ej.p r1 = (p109ej.p) r1
            r4.o(r2, r1)
            int r0 = r0 + 1
            goto L13
        L2a:
            int r0 = r3.f27119b
            r0 = r0 & r2
            if (r0 != r2) goto L35
            r0 = 3
            Yi.g r1 = r3.f27122e
            r4.o(r0, r1)
        L35:
            int r0 = r3.f27119b
            r1 = 4
            r0 = r0 & r1
            if (r0 != r1) goto L44
            Yi.e$d r0 = r3.f27123f
            int r0 = r0.getNumber()
            r4.l(r1, r0)
        L44:
            ej.c r3 = r3.f27118a
            r4.r(r3)
            return
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
            r4 = this;
            int r0 = r4.f27125h
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r4.f27119b
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 != r1) goto L18
            Yi.e$c r0 = r4.f27120c
            int r0 = r0.getNumber()
            int r0 = p109ej.e.a(r1, r0)
            goto L19
        L18:
            r0 = r2
        L19:
            java.util.List<Yi.g> r1 = r4.f27121d
            int r1 = r1.size()
            r3 = 2
            if (r2 >= r1) goto L32
            java.util.List<Yi.g> r1 = r4.f27121d
            java.lang.Object r1 = r1.get(r2)
            ej.p r1 = (p109ej.p) r1
            int r1 = p109ej.e.d(r3, r1)
            int r0 = r0 + r1
            int r2 = r2 + 1
            goto L19
        L32:
            int r1 = r4.f27119b
            r1 = r1 & r3
            if (r1 != r3) goto L3f
            r1 = 3
            Yi.g r2 = r4.f27122e
            int r1 = p109ej.e.d(r1, r2)
            int r0 = r0 + r1
        L3f:
            int r1 = r4.f27119b
            r2 = 4
            r1 = r1 & r2
            if (r1 != r2) goto L50
            Yi.e$d r1 = r4.f27123f
            int r1 = r1.getNumber()
            int r1 = p109ej.e.a(r2, r1)
            int r0 = r0 + r1
        L50:
            ej.c r1 = r4.f27118a
            int r1 = r1.size()
            int r1 = r1 + r0
            r4.f27125h = r1
            return r1
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
            r4 = this;
            byte r0 = r4.f27124g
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
            java.util.List<Yi.g> r3 = r4.f27121d
            int r3 = r3.size()
            if (r0 >= r3) goto L27
            java.util.List<Yi.g> r3 = r4.f27121d
            java.lang.Object r3 = r3.get(r0)
            Yi.g r3 = (Yi.g) r3
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L24
            r4.f27124g = r2
            return r2
        L24:
            int r0 = r0 + 1
            goto Lb
        L27:
            int r0 = r4.f27119b
            r3 = 2
            r0 = r0 & r3
            if (r0 != r3) goto L38
            Yi.g r0 = r4.f27122e
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L38
            r4.f27124g = r2
            return r2
        L38:
            r4.f27124g = r1
            return r1
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
            r0 = this;
            Yi.e$b r0 = new Yi.e$b
            r0.<init>()
            return r0
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
            r1 = this;
            Yi.e$b r0 = new Yi.e$b
            r0.<init>()
            r0.g(r1)
            return r0
    }
}
