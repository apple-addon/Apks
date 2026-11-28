package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends ej.h.d<Yi.r> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final Yi.r.a f27356H = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Yi.r f27357y = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f27362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Yi.r.c f27363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.util.List<Yi.p> f27364h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.util.List<java.lang.Integer> f27365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f27366k;
    public byte l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f27367x;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<Yi.r> {
        @Override // p109ej.r
        public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                r0 = this;
                Yi.r r0 = new Yi.r
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<Yi.r, Yi.r.b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27368d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27369e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27370f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f27371g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Yi.r.c f27372h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public java.util.List<Yi.p> f27373j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public java.util.List<java.lang.Integer> f27374k;

        public b() {
                r1 = this;
                r1.<init>()
                Yi.r$c r0 = Yi.r.c.INV
                r1.f27372h = r0
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.f27373j = r0
                r1.f27374k = r0
                return
        }

        @Override // p109ej.a.AbstractC0676a
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a b(p109ej.d r1, p109ej.f r2) throws java.io.IOException {
                r0 = this;
                r0.i(r1, r2)
                return r0
        }

        @Override // ej.p.a
        public final p109ej.p build() {
                r1 = this;
                Yi.r r1 = r1.g()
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
                Yi.r$b r0 = new Yi.r$b
                r0.<init>()
                Yi.r r1 = r1.g()
                r0.h(r1)
                return r0
        }

        @Override // ej.h.b
        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r1 = this;
                Yi.r$b r0 = new Yi.r$b
                r0.<init>()
                Yi.r r1 = r1.g()
                r0.h(r1)
                return r0
        }

        @Override // p109ej.a.AbstractC0676a, ej.p.a
        public final /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d r1, p109ej.f r2) throws java.io.IOException {
                r0 = this;
                r0.i(r1, r2)
                return r0
        }

        @Override // ej.h.b
        public final /* bridge */ /* synthetic */ ej.h.b e(p109ej.h r1) {
                r0 = this;
                Yi.r r1 = (Yi.r) r1
                r0.h(r1)
                return r0
        }

        public final Yi.r g() {
                r5 = this;
                Yi.r r0 = new Yi.r
                r0.<init>(r5)
                int r1 = r5.f27368d
                r2 = r1 & 1
                r3 = 1
                if (r2 != r3) goto Ld
                goto Le
            Ld:
                r3 = 0
            Le:
                int r2 = r5.f27369e
                r0.f27360d = r2
                r2 = r1 & 2
                r4 = 2
                if (r2 != r4) goto L19
                r3 = r3 | 2
            L19:
                int r2 = r5.f27370f
                r0.f27361e = r2
                r2 = r1 & 4
                r4 = 4
                if (r2 != r4) goto L24
                r3 = r3 | 4
            L24:
                boolean r2 = r5.f27371g
                r0.f27362f = r2
                r2 = r1 & 8
                r4 = 8
                if (r2 != r4) goto L30
                r3 = r3 | 8
            L30:
                Yi.r$c r2 = r5.f27372h
                r0.f27363g = r2
                r2 = 16
                r1 = r1 & r2
                if (r1 != r2) goto L47
                java.util.List<Yi.p> r1 = r5.f27373j
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                r5.f27373j = r1
                int r1 = r5.f27368d
                r1 = r1 & (-17)
                r5.f27368d = r1
            L47:
                java.util.List<Yi.p> r1 = r5.f27373j
                r0.f27364h = r1
                int r1 = r5.f27368d
                r2 = 32
                r1 = r1 & r2
                if (r1 != r2) goto L60
                java.util.List<java.lang.Integer> r1 = r5.f27374k
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                r5.f27374k = r1
                int r1 = r5.f27368d
                r1 = r1 & (-33)
                r5.f27368d = r1
            L60:
                java.util.List<java.lang.Integer> r5 = r5.f27374k
                r0.f27365j = r5
                r0.f27359c = r3
                return r0
        }

        public final void h(Yi.r r5) {
                r4 = this;
                Yi.r r0 = Yi.r.f27357y
                if (r5 != r0) goto L5
                return
            L5:
                int r0 = r5.f27359c
                r1 = r0 & 1
                r2 = 1
                if (r1 != r2) goto L15
                int r1 = r5.f27360d
                int r3 = r4.f27368d
                r2 = r2 | r3
                r4.f27368d = r2
                r4.f27369e = r1
            L15:
                r1 = r0 & 2
                r2 = 2
                if (r1 != r2) goto L23
                int r1 = r5.f27361e
                int r3 = r4.f27368d
                r2 = r2 | r3
                r4.f27368d = r2
                r4.f27370f = r1
            L23:
                r1 = r0 & 4
                r2 = 4
                if (r1 != r2) goto L31
                boolean r1 = r5.f27362f
                int r3 = r4.f27368d
                r2 = r2 | r3
                r4.f27368d = r2
                r4.f27371g = r1
            L31:
                r1 = 8
                r0 = r0 & r1
                if (r0 != r1) goto L42
                Yi.r$c r0 = r5.f27363g
                r0.getClass()
                int r2 = r4.f27368d
                r1 = r1 | r2
                r4.f27368d = r1
                r4.f27372h = r0
            L42:
                java.util.List<Yi.p> r0 = r5.f27364h
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L79
                java.util.List<Yi.p> r0 = r4.f27373j
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L5d
                java.util.List<Yi.p> r0 = r5.f27364h
                r4.f27373j = r0
                int r0 = r4.f27368d
                r0 = r0 & (-17)
                r4.f27368d = r0
                goto L79
            L5d:
                int r0 = r4.f27368d
                r1 = 16
                r0 = r0 & r1
                if (r0 == r1) goto L72
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<Yi.p> r2 = r4.f27373j
                r0.<init>(r2)
                r4.f27373j = r0
                int r0 = r4.f27368d
                r0 = r0 | r1
                r4.f27368d = r0
            L72:
                java.util.List<Yi.p> r0 = r4.f27373j
                java.util.List<Yi.p> r1 = r5.f27364h
                r0.addAll(r1)
            L79:
                java.util.List<java.lang.Integer> r0 = r5.f27365j
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Lb0
                java.util.List<java.lang.Integer> r0 = r4.f27374k
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L94
                java.util.List<java.lang.Integer> r0 = r5.f27365j
                r4.f27374k = r0
                int r0 = r4.f27368d
                r0 = r0 & (-33)
                r4.f27368d = r0
                goto Lb0
            L94:
                int r0 = r4.f27368d
                r1 = 32
                r0 = r0 & r1
                if (r0 == r1) goto La9
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<java.lang.Integer> r2 = r4.f27374k
                r0.<init>(r2)
                r4.f27374k = r0
                int r0 = r4.f27368d
                r0 = r0 | r1
                r4.f27368d = r0
            La9:
                java.util.List<java.lang.Integer> r0 = r4.f27374k
                java.util.List<java.lang.Integer> r1 = r5.f27365j
                r0.addAll(r1)
            Lb0:
                r4.f(r5)
                ej.c r0 = r4.f57381a
                ej.c r5 = r5.f27358b
                ej.c r5 = r0.e(r5)
                r4.f57381a = r5
                return
        }

        public final void i(p109ej.d r3, p109ej.f r4) throws java.io.IOException {
                r2 = this;
                r0 = 0
                Yi.r$a r1 = Yi.r.f27356H     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                Yi.r r1 = new Yi.r     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r2.h(r1)
                return
            Lf:
                r3 = move-exception
                goto L19
            L11:
                r3 = move-exception
                ej.p r4 = r3.f57396a     // Catch: java.lang.Throwable -> Lf
                Yi.r r4 = (Yi.r) r4     // Catch: java.lang.Throwable -> Lf
                throw r3     // Catch: java.lang.Throwable -> L17
            L17:
                r3 = move-exception
                r0 = r4
            L19:
                if (r0 == 0) goto L1e
                r2.h(r0)
            L1e:
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<Yi.r.c> implements ej.i.a {
        private static final /* synthetic */ Yi.r.c[] $VALUES = null;
        public static final Yi.r.c IN = null;
        public static final Yi.r.c INV = null;
        public static final Yi.r.c OUT = null;
        private static ej.i.b<Yi.r.c> internalValueMap;
        private final int value;

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements ej.i.b<Yi.r.c> {
        }

        static {
                Yi.r$c r0 = new Yi.r$c
                java.lang.String r1 = "IN"
                r2 = 0
                r0.<init>(r1, r2, r2)
                Yi.r.c.IN = r0
                Yi.r$c r1 = new Yi.r$c
                java.lang.String r2 = "OUT"
                r3 = 1
                r1.<init>(r2, r3, r3)
                Yi.r.c.OUT = r1
                Yi.r$c r2 = new Yi.r$c
                java.lang.String r3 = "INV"
                r4 = 2
                r2.<init>(r3, r4, r4)
                Yi.r.c.INV = r2
                Yi.r$c[] r0 = new Yi.r.c[]{r0, r1, r2}
                Yi.r.c.$VALUES = r0
                Yi.r$c$a r0 = new Yi.r$c$a
                r0.<init>()
                Yi.r.c.internalValueMap = r0
                return
        }

        public c(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static Yi.r.c valueOf(java.lang.String r1) {
                java.lang.Class<Yi.r$c> r0 = Yi.r.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Yi.r$c r1 = (Yi.r.c) r1
                return r1
        }

        public static Yi.r.c[] values() {
                Yi.r$c[] r0 = Yi.r.c.$VALUES
                java.lang.Object r0 = r0.clone()
                Yi.r$c[] r0 = (Yi.r.c[]) r0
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
            Yi.r$a r0 = new Yi.r$a
            r0.<init>()
            Yi.r.f27356H = r0
            Yi.r r0 = new Yi.r
            r1 = 0
            r0.<init>(r1)
            Yi.r.f27357y = r0
            r0.f27360d = r1
            r0.f27361e = r1
            r0.f27362f = r1
            Yi.r$c r1 = Yi.r.c.INV
            r0.f27363g = r1
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.f27364h = r1
            r0.f27365j = r1
            return
    }

    public r() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public r(int r1) {
            r0 = this;
            r0.<init>()
            r1 = -1
            r0.f27366k = r1
            r0.l = r1
            r0.f27367x = r1
            ej.o r1 = p109ej.c.f57350a
            r0.f27358b = r1
            return
    }

    public r(Yi.r.b r2) {
            r1 = this;
            r1.<init>(r2)
            r0 = -1
            r1.f27366k = r0
            r1.l = r0
            r1.f27367x = r0
            ej.c r2 = r2.f57381a
            r1.f27358b = r2
            return
    }

    public r(p109ej.d r13, p109ej.f r14) throws p109ej.j {
            r12 = this;
            r12.<init>()
            r0 = -1
            r12.f27366k = r0
            r12.l = r0
            r12.f27367x = r0
            r0 = 0
            r12.f27360d = r0
            r12.f27361e = r0
            r12.f27362f = r0
            Yi.r$c r1 = Yi.r.c.INV
            r12.f27363g = r1
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r12.f27364h = r1
            r12.f27365j = r1
            ej.c$b r1 = new ej.c$b
            r1.<init>()
            r2 = 1
            ej.e r3 = p109ej.e.j(r1, r2)
            r4 = r0
            r5 = r4
        L27:
            r6 = 16
            r7 = 32
            if (r4 != 0) goto L15b
            int r8 = r13.n()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            if (r8 == 0) goto L52
            r9 = 8
            if (r8 == r9) goto L111
            r10 = 2
            if (r8 == r6) goto L104
            r11 = 24
            if (r8 == r11) goto Led
            if (r8 == r7) goto Lc6
            r9 = 42
            if (r8 == r9) goto Lac
            r9 = 48
            if (r8 == r9) goto L90
            r9 = 50
            if (r8 == r9) goto L5d
            boolean r6 = r12.i(r13, r3, r14, r8)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            if (r6 != 0) goto L27
        L52:
            r4 = r2
            goto L27
        L54:
            r13 = move-exception
            goto L12d
        L57:
            r13 = move-exception
            goto L11e
        L5a:
            r13 = move-exception
            goto L12a
        L5d:
            int r8 = r13.k()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            int r8 = r13.d(r8)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r9 = r5 & 32
            if (r9 == r7) goto L78
            int r9 = r13.b()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            if (r9 <= 0) goto L78
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r9.<init>()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r12.f27365j = r9     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r5 = r5 | 32
        L78:
            int r9 = r13.b()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            if (r9 <= 0) goto L8c
            java.util.List<java.lang.Integer> r9 = r12.f27365j     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            int r10 = r13.k()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r9.add(r10)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            goto L78
        L8c:
            r13.c(r8)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            goto L27
        L90:
            r8 = r5 & 32
            if (r8 == r7) goto L9d
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r8.<init>()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r12.f27365j = r8     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r5 = r5 | 32
        L9d:
            java.util.List<java.lang.Integer> r8 = r12.f27365j     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            int r9 = r13.k()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r8.add(r9)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            goto L27
        Lac:
            r8 = r5 & 16
            if (r8 == r6) goto Lb9
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r8.<init>()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r12.f27364h = r8     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r5 = r5 | 16
        Lb9:
            java.util.List<Yi.p> r8 = r12.f27364h     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            Yi.p$a r9 = Yi.p.f27288W     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            ej.p r9 = r13.g(r9, r14)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r8.add(r9)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            goto L27
        Lc6:
            int r11 = r13.k()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            if (r11 == 0) goto Ld8
            if (r11 == r2) goto Ld5
            if (r11 == r10) goto Ld2
            r10 = 0
            goto Lda
        Ld2:
            Yi.r$c r10 = Yi.r.c.INV     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            goto Lda
        Ld5:
            Yi.r$c r10 = Yi.r.c.OUT     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            goto Lda
        Ld8:
            Yi.r$c r10 = Yi.r.c.IN     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
        Lda:
            if (r10 != 0) goto Le4
            r3.v(r8)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r3.v(r11)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            goto L27
        Le4:
            int r8 = r12.f27359c     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r8 = r8 | r9
            r12.f27359c = r8     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r12.f27363g = r10     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            goto L27
        Led:
            int r8 = r12.f27359c     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r8 = r8 | 4
            r12.f27359c = r8     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            long r8 = r13.l()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r10 = 0
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto Lff
            r8 = r2
            goto L100
        Lff:
            r8 = r0
        L100:
            r12.f27362f = r8     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            goto L27
        L104:
            int r8 = r12.f27359c     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r8 = r8 | r10
            r12.f27359c = r8     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            int r8 = r13.k()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r12.f27361e = r8     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            goto L27
        L111:
            int r8 = r12.f27359c     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r8 = r8 | r2
            r12.f27359c = r8     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            int r8 = r13.k()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            r12.f27360d = r8     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57 p109ej.j -> L5a
            goto L27
        L11e:
            ej.j r14 = new ej.j     // Catch: java.lang.Throwable -> L54
            java.lang.String r13 = r13.getMessage()     // Catch: java.lang.Throwable -> L54
            r14.<init>(r13)     // Catch: java.lang.Throwable -> L54
            r14.f57396a = r12     // Catch: java.lang.Throwable -> L54
            throw r14     // Catch: java.lang.Throwable -> L54
        L12a:
            r13.f57396a = r12     // Catch: java.lang.Throwable -> L54
            throw r13     // Catch: java.lang.Throwable -> L54
        L12d:
            r14 = r5 & 16
            if (r14 != r6) goto L139
            java.util.List<Yi.p> r14 = r12.f27364h
            java.util.List r14 = java.util.Collections.unmodifiableList(r14)
            r12.f27364h = r14
        L139:
            r14 = r5 & 32
            if (r14 != r7) goto L145
            java.util.List<java.lang.Integer> r14 = r12.f27365j
            java.util.List r14 = java.util.Collections.unmodifiableList(r14)
            r12.f27365j = r14
        L145:
            r3.i()     // Catch: java.io.IOException -> L148 java.lang.Throwable -> L14f
        L148:
            ej.c r14 = r1.c()
            r12.f27358b = r14
            goto L157
        L14f:
            r13 = move-exception
            ej.c r14 = r1.c()
            r12.f27358b = r14
            throw r13
        L157:
            r12.h()
            throw r13
        L15b:
            r13 = r5 & 16
            if (r13 != r6) goto L167
            java.util.List<Yi.p> r13 = r12.f27364h
            java.util.List r13 = java.util.Collections.unmodifiableList(r13)
            r12.f27364h = r13
        L167:
            r13 = r5 & 32
            if (r13 != r7) goto L173
            java.util.List<java.lang.Integer> r13 = r12.f27365j
            java.util.List r13 = java.util.Collections.unmodifiableList(r13)
            r12.f27365j = r13
        L173:
            r3.i()     // Catch: java.io.IOException -> L176 java.lang.Throwable -> L17d
        L176:
            ej.c r13 = r1.c()
            r12.f27358b = r13
            goto L185
        L17d:
            r13 = move-exception
            ej.c r14 = r1.c()
            r12.f27358b = r14
            throw r13
        L185:
            r12.h()
            return
    }

    @Override // p109ej.p
    public final void a(p109ej.e r6) throws java.io.IOException {
            r5 = this;
            r5.getSerializedSize()
            ej.h$d$a r0 = new ej.h$d$a
            r0.<init>(r5)
            int r1 = r5.f27359c
            r2 = 1
            r1 = r1 & r2
            if (r1 != r2) goto L13
            int r1 = r5.f27360d
            r6.m(r2, r1)
        L13:
            int r1 = r5.f27359c
            r2 = 2
            r1 = r1 & r2
            if (r1 != r2) goto L1e
            int r1 = r5.f27361e
            r6.m(r2, r1)
        L1e:
            int r1 = r5.f27359c
            r2 = 4
            r1 = r1 & r2
            r3 = 0
            if (r1 != r2) goto L2e
            boolean r1 = r5.f27362f
            r4 = 3
            r6.x(r4, r3)
            r6.q(r1)
        L2e:
            int r1 = r5.f27359c
            r4 = 8
            r1 = r1 & r4
            if (r1 != r4) goto L3e
            Yi.r$c r1 = r5.f27363g
            int r1 = r1.getNumber()
            r6.l(r2, r1)
        L3e:
            r1 = r3
        L3f:
            java.util.List<Yi.p> r2 = r5.f27364h
            int r2 = r2.size()
            if (r1 >= r2) goto L56
            java.util.List<Yi.p> r2 = r5.f27364h
            java.lang.Object r2 = r2.get(r1)
            ej.p r2 = (p109ej.p) r2
            r4 = 5
            r6.o(r4, r2)
            int r1 = r1 + 1
            goto L3f
        L56:
            java.util.List<java.lang.Integer> r1 = r5.f27365j
            int r1 = r1.size()
            if (r1 <= 0) goto L68
            r1 = 50
            r6.v(r1)
            int r1 = r5.f27366k
            r6.v(r1)
        L68:
            java.util.List<java.lang.Integer> r1 = r5.f27365j
            int r1 = r1.size()
            if (r3 >= r1) goto L82
            java.util.List<java.lang.Integer> r1 = r5.f27365j
            java.lang.Object r1 = r1.get(r3)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r6.n(r1)
            int r3 = r3 + 1
            goto L68
        L82:
            r1 = 1000(0x3e8, float:1.401E-42)
            r0.a(r1, r6)
            ej.c r5 = r5.f27358b
            r6.r(r5)
            return
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
            r0 = this;
            Yi.r r0 = Yi.r.f27357y
            return r0
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
            r5 = this;
            int r0 = r5.f27367x
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r5.f27359c
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 != r1) goto L14
            int r0 = r5.f27360d
            int r0 = p109ej.e.b(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            int r3 = r5.f27359c
            r4 = 2
            r3 = r3 & r4
            if (r3 != r4) goto L22
            int r3 = r5.f27361e
            int r3 = p109ej.e.b(r4, r3)
            int r0 = r0 + r3
        L22:
            int r3 = r5.f27359c
            r4 = 4
            r3 = r3 & r4
            if (r3 != r4) goto L2f
            r3 = 3
            int r3 = p109ej.e.h(r3)
            int r3 = r3 + r1
            int r0 = r0 + r3
        L2f:
            int r1 = r5.f27359c
            r3 = 8
            r1 = r1 & r3
            if (r1 != r3) goto L41
            Yi.r$c r1 = r5.f27363g
            int r1 = r1.getNumber()
            int r1 = p109ej.e.a(r4, r1)
            int r0 = r0 + r1
        L41:
            r1 = r2
        L42:
            java.util.List<Yi.p> r3 = r5.f27364h
            int r3 = r3.size()
            if (r1 >= r3) goto L5b
            java.util.List<Yi.p> r3 = r5.f27364h
            java.lang.Object r3 = r3.get(r1)
            ej.p r3 = (p109ej.p) r3
            r4 = 5
            int r3 = p109ej.e.d(r4, r3)
            int r0 = r0 + r3
            int r1 = r1 + 1
            goto L42
        L5b:
            r1 = r2
        L5c:
            java.util.List<java.lang.Integer> r3 = r5.f27365j
            int r3 = r3.size()
            if (r2 >= r3) goto L78
            java.util.List<java.lang.Integer> r3 = r5.f27365j
            java.lang.Object r3 = r3.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r3 = p109ej.e.c(r3)
            int r1 = r1 + r3
            int r2 = r2 + 1
            goto L5c
        L78:
            int r0 = r0 + r1
            java.util.List<java.lang.Integer> r2 = r5.f27365j
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L88
            int r0 = r0 + 1
            int r2 = p109ej.e.c(r1)
            int r0 = r0 + r2
        L88:
            r5.f27366k = r1
            int r1 = r5.e()
            int r1 = r1 + r0
            ej.c r0 = r5.f27358b
            int r0 = r0.size()
            int r0 = r0 + r1
            r5.f27367x = r0
            return r0
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
            r4 = this;
            byte r0 = r4.l
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            r2 = 0
            if (r0 != 0) goto La
            return r2
        La:
            int r0 = r4.f27359c
            r3 = r0 & 1
            if (r3 != r1) goto L40
            r3 = 2
            r0 = r0 & r3
            if (r0 != r3) goto L3d
            r0 = r2
        L15:
            java.util.List<Yi.p> r3 = r4.f27364h
            int r3 = r3.size()
            if (r0 >= r3) goto L31
            java.util.List<Yi.p> r3 = r4.f27364h
            java.lang.Object r3 = r3.get(r0)
            Yi.p r3 = (Yi.p) r3
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L2e
            r4.l = r2
            return r2
        L2e:
            int r0 = r0 + 1
            goto L15
        L31:
            boolean r0 = r4.d()
            if (r0 != 0) goto L3a
            r4.l = r2
            return r2
        L3a:
            r4.l = r1
            return r1
        L3d:
            r4.l = r2
            return r2
        L40:
            r4.l = r2
            return r2
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
            r0 = this;
            Yi.r$b r0 = new Yi.r$b
            r0.<init>()
            return r0
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
            r1 = this;
            Yi.r$b r0 = new Yi.r$b
            r0.<init>()
            r0.h(r1)
            return r0
    }
}
