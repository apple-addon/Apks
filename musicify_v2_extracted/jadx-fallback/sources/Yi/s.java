package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends p109ej.h implements p109ej.q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Yi.s f27375g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Yi.s.a f27376h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f27377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.List<Yi.p> f27379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f27381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27382f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<Yi.s> {
        @Override // p109ej.r
        public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                r0 = this;
                Yi.s r0 = new Yi.s
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.b<Yi.s, Yi.s.b> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.List<Yi.p> f27384c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27385d;

        public b() {
                r1 = this;
                r1.<init>()
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.f27384c = r0
                r0 = -1
                r1.f27385d = r0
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
                Yi.s r1 = r1.f()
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
                Yi.s$b r0 = new Yi.s$b
                r0.<init>()
                Yi.s r1 = r1.f()
                r0.g(r1)
                return r0
        }

        @Override // ej.h.b
        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r1 = this;
                Yi.s$b r0 = new Yi.s$b
                r0.<init>()
                Yi.s r1 = r1.f()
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
                Yi.s r1 = (Yi.s) r1
                r0.g(r1)
                return r0
        }

        public final Yi.s f() {
                r4 = this;
                Yi.s r0 = new Yi.s
                r0.<init>(r4)
                int r1 = r4.f27383b
                r2 = r1 & 1
                r3 = 1
                if (r2 != r3) goto L1a
                java.util.List<Yi.p> r2 = r4.f27384c
                java.util.List r2 = java.util.Collections.unmodifiableList(r2)
                r4.f27384c = r2
                int r2 = r4.f27383b
                r2 = r2 & (-2)
                r4.f27383b = r2
            L1a:
                java.util.List<Yi.p> r2 = r4.f27384c
                r0.f27379c = r2
                r2 = 2
                r1 = r1 & r2
                if (r1 != r2) goto L23
                goto L24
            L23:
                r3 = 0
            L24:
                int r4 = r4.f27385d
                r0.f27380d = r4
                r0.f27378b = r3
                return r0
        }

        public final void g(Yi.s r4) {
                r3 = this;
                Yi.s r0 = Yi.s.f27375g
                if (r4 != r0) goto L5
                return
            L5:
                java.util.List<Yi.p> r0 = r4.f27379c
                boolean r0 = r0.isEmpty()
                r1 = 1
                if (r0 != 0) goto L3b
                java.util.List<Yi.p> r0 = r3.f27384c
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L21
                java.util.List<Yi.p> r0 = r4.f27379c
                r3.f27384c = r0
                int r0 = r3.f27383b
                r0 = r0 & (-2)
                r3.f27383b = r0
                goto L3b
            L21:
                int r0 = r3.f27383b
                r0 = r0 & r1
                if (r0 == r1) goto L34
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<Yi.p> r2 = r3.f27384c
                r0.<init>(r2)
                r3.f27384c = r0
                int r0 = r3.f27383b
                r0 = r0 | r1
                r3.f27383b = r0
            L34:
                java.util.List<Yi.p> r0 = r3.f27384c
                java.util.List<Yi.p> r2 = r4.f27379c
                r0.addAll(r2)
            L3b:
                int r0 = r4.f27378b
                r0 = r0 & r1
                if (r0 != r1) goto L4a
                int r0 = r4.f27380d
                int r1 = r3.f27383b
                r1 = r1 | 2
                r3.f27383b = r1
                r3.f27385d = r0
            L4a:
                ej.c r0 = r3.f57381a
                ej.c r4 = r4.f27377a
                ej.c r4 = r0.e(r4)
                r3.f57381a = r4
                return
        }

        public final void h(p109ej.d r3, p109ej.f r4) throws java.io.IOException {
                r2 = this;
                r0 = 0
                Yi.s$a r1 = Yi.s.f27376h     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                Yi.s r1 = new Yi.s     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r2.g(r1)
                return
            Lf:
                r3 = move-exception
                goto L19
            L11:
                r3 = move-exception
                ej.p r4 = r3.f57396a     // Catch: java.lang.Throwable -> Lf
                Yi.s r4 = (Yi.s) r4     // Catch: java.lang.Throwable -> Lf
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

    static {
            Yi.s$a r0 = new Yi.s$a
            r0.<init>()
            Yi.s.f27376h = r0
            Yi.s r0 = new Yi.s
            r0.<init>()
            Yi.s.f27375g = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.f27379c = r1
            r1 = -1
            r0.f27380d = r1
            return
    }

    public s() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f27381e = r0
            r1.f27382f = r0
            ej.o r0 = p109ej.c.f57350a
            r1.f27377a = r0
            return
    }

    public s(Yi.s.b r2) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f27381e = r0
            r1.f27382f = r0
            ej.c r2 = r2.f57381a
            r1.f27377a = r2
            return
    }

    public s(p109ej.d r8, p109ej.f r9) throws p109ej.j {
            r7 = this;
            r7.<init>()
            r0 = -1
            r7.f27381e = r0
            r7.f27382f = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r7.f27379c = r1
            r7.f27380d = r0
            ej.c$b r0 = new ej.c$b
            r0.<init>()
            r1 = 1
            ej.e r2 = p109ej.e.j(r0, r1)
            r3 = 0
            r4 = r3
        L1a:
            if (r3 != 0) goto L86
            int r5 = r8.n()     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 p109ej.j -> L42
            if (r5 == 0) goto L30
            r6 = 10
            if (r5 == r6) goto L44
            r6 = 16
            if (r5 == r6) goto L32
            boolean r5 = r8.q(r5, r2)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 p109ej.j -> L42
            if (r5 != 0) goto L1a
        L30:
            r3 = r1
            goto L1a
        L32:
            int r5 = r7.f27378b     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 p109ej.j -> L42
            r5 = r5 | r1
            r7.f27378b = r5     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 p109ej.j -> L42
            int r5 = r8.k()     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 p109ej.j -> L42
            r7.f27380d = r5     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 p109ej.j -> L42
            goto L1a
        L3e:
            r8 = move-exception
            goto L69
        L40:
            r8 = move-exception
            goto L5a
        L42:
            r8 = move-exception
            goto L66
        L44:
            if (r4 == r1) goto L4e
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 p109ej.j -> L42
            r5.<init>()     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 p109ej.j -> L42
            r7.f27379c = r5     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 p109ej.j -> L42
            r4 = r1
        L4e:
            java.util.List<Yi.p> r5 = r7.f27379c     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 p109ej.j -> L42
            Yi.p$a r6 = Yi.p.f27288W     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 p109ej.j -> L42
            ej.p r6 = r8.g(r6, r9)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 p109ej.j -> L42
            r5.add(r6)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40 p109ej.j -> L42
            goto L1a
        L5a:
            ej.j r9 = new ej.j     // Catch: java.lang.Throwable -> L3e
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L3e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L3e
            r9.f57396a = r7     // Catch: java.lang.Throwable -> L3e
            throw r9     // Catch: java.lang.Throwable -> L3e
        L66:
            r8.f57396a = r7     // Catch: java.lang.Throwable -> L3e
            throw r8     // Catch: java.lang.Throwable -> L3e
        L69:
            if (r4 != r1) goto L73
            java.util.List<Yi.p> r9 = r7.f27379c
            java.util.List r9 = java.util.Collections.unmodifiableList(r9)
            r7.f27379c = r9
        L73:
            r2.i()     // Catch: java.io.IOException -> L76 java.lang.Throwable -> L7d
        L76:
            ej.c r9 = r0.c()
            r7.f27377a = r9
            goto L85
        L7d:
            r8 = move-exception
            ej.c r9 = r0.c()
            r7.f27377a = r9
            throw r8
        L85:
            throw r8
        L86:
            if (r4 != r1) goto L90
            java.util.List<Yi.p> r8 = r7.f27379c
            java.util.List r8 = java.util.Collections.unmodifiableList(r8)
            r7.f27379c = r8
        L90:
            r2.i()     // Catch: java.lang.Throwable -> L9a java.io.IOException -> La2
            ej.c r8 = r0.c()
            r7.f27377a = r8
            return
        L9a:
            r8 = move-exception
            ej.c r9 = r0.c()
            r7.f27377a = r9
            throw r8
        La2:
            ej.c r8 = r0.c()
            r7.f27377a = r8
            return
    }

    public static Yi.s.b d(Yi.s r1) {
            Yi.s$b r0 = new Yi.s$b
            r0.<init>()
            r0.g(r1)
            return r0
    }

    @Override // p109ej.p
    public final void a(p109ej.e r4) throws java.io.IOException {
            r3 = this;
            r3.getSerializedSize()
            r0 = 0
        L4:
            java.util.List<Yi.p> r1 = r3.f27379c
            int r1 = r1.size()
            r2 = 1
            if (r0 >= r1) goto L1b
            java.util.List<Yi.p> r1 = r3.f27379c
            java.lang.Object r1 = r1.get(r0)
            ej.p r1 = (p109ej.p) r1
            r4.o(r2, r1)
            int r0 = r0 + 1
            goto L4
        L1b:
            int r0 = r3.f27378b
            r0 = r0 & r2
            if (r0 != r2) goto L26
            r0 = 2
            int r1 = r3.f27380d
            r4.m(r0, r1)
        L26:
            ej.c r3 = r3.f27377a
            r4.r(r3)
            return
    }

    public final Yi.s.b e() {
            r0 = this;
            Yi.s$b r0 = d(r0)
            return r0
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
            r4 = this;
            int r0 = r4.f27382f
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            r0 = 0
            r1 = r0
        L8:
            java.util.List<Yi.p> r2 = r4.f27379c
            int r2 = r2.size()
            r3 = 1
            if (r0 >= r2) goto L21
            java.util.List<Yi.p> r2 = r4.f27379c
            java.lang.Object r2 = r2.get(r0)
            ej.p r2 = (p109ej.p) r2
            int r2 = p109ej.e.d(r3, r2)
            int r1 = r1 + r2
            int r0 = r0 + 1
            goto L8
        L21:
            int r0 = r4.f27378b
            r0 = r0 & r3
            if (r0 != r3) goto L2e
            r0 = 2
            int r2 = r4.f27380d
            int r0 = p109ej.e.b(r0, r2)
            int r1 = r1 + r0
        L2e:
            ej.c r0 = r4.f27377a
            int r0 = r0.size()
            int r0 = r0 + r1
            r4.f27382f = r0
            return r0
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
            r4 = this;
            byte r0 = r4.f27381e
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
            java.util.List<Yi.p> r3 = r4.f27379c
            int r3 = r3.size()
            if (r0 >= r3) goto L27
            java.util.List<Yi.p> r3 = r4.f27379c
            java.lang.Object r3 = r3.get(r0)
            Yi.p r3 = (Yi.p) r3
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L24
            r4.f27381e = r2
            return r2
        L24:
            int r0 = r0 + 1
            goto Lb
        L27:
            r4.f27381e = r1
            return r1
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
            r0 = this;
            Yi.s$b r0 = new Yi.s$b
            r0.<init>()
            return r0
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
            r0 = this;
            Yi.s$b r0 = d(r0)
            return r0
    }
}
