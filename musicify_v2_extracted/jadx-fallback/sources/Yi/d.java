package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends p109ej.h implements p109ej.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Yi.d f27108e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Yi.d.a f27109f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f27110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.List<Yi.e> f27111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f27112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27113d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<Yi.d> {
        @Override // p109ej.r
        public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                r0 = this;
                Yi.d r0 = new Yi.d
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.b<Yi.d, Yi.d.b> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.List<Yi.e> f27115c;

        public b() {
                r1 = this;
                r1.<init>()
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.f27115c = r0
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
                Yi.d r1 = r1.f()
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
                Yi.d$b r0 = new Yi.d$b
                r0.<init>()
                Yi.d r1 = r1.f()
                r0.g(r1)
                return r0
        }

        @Override // ej.h.b
        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r1 = this;
                Yi.d$b r0 = new Yi.d$b
                r0.<init>()
                Yi.d r1 = r1.f()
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
                Yi.d r1 = (Yi.d) r1
                r0.g(r1)
                return r0
        }

        public final Yi.d f() {
                r3 = this;
                Yi.d r0 = new Yi.d
                r0.<init>(r3)
                int r1 = r3.f27114b
                r2 = 1
                r1 = r1 & r2
                if (r1 != r2) goto L19
                java.util.List<Yi.e> r1 = r3.f27115c
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                r3.f27115c = r1
                int r1 = r3.f27114b
                r1 = r1 & (-2)
                r3.f27114b = r1
            L19:
                java.util.List<Yi.e> r3 = r3.f27115c
                r0.f27111b = r3
                return r0
        }

        public final void g(Yi.d r4) {
                r3 = this;
                Yi.d r0 = Yi.d.f27108e
                if (r4 != r0) goto L5
                return
            L5:
                java.util.List<Yi.e> r0 = r4.f27111b
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L3b
                java.util.List<Yi.e> r0 = r3.f27115c
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L20
                java.util.List<Yi.e> r0 = r4.f27111b
                r3.f27115c = r0
                int r0 = r3.f27114b
                r0 = r0 & (-2)
                r3.f27114b = r0
                goto L3b
            L20:
                int r0 = r3.f27114b
                r1 = 1
                r0 = r0 & r1
                if (r0 == r1) goto L34
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<Yi.e> r2 = r3.f27115c
                r0.<init>(r2)
                r3.f27115c = r0
                int r0 = r3.f27114b
                r0 = r0 | r1
                r3.f27114b = r0
            L34:
                java.util.List<Yi.e> r0 = r3.f27115c
                java.util.List<Yi.e> r1 = r4.f27111b
                r0.addAll(r1)
            L3b:
                ej.c r0 = r3.f57381a
                ej.c r4 = r4.f27110a
                ej.c r4 = r0.e(r4)
                r3.f57381a = r4
                return
        }

        public final void h(p109ej.d r3, p109ej.f r4) throws java.io.IOException {
                r2 = this;
                r0 = 0
                Yi.d$a r1 = Yi.d.f27109f     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                Yi.d r1 = new Yi.d     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r2.g(r1)
                return
            Lf:
                r3 = move-exception
                goto L19
            L11:
                r3 = move-exception
                ej.p r4 = r3.f57396a     // Catch: java.lang.Throwable -> Lf
                Yi.d r4 = (Yi.d) r4     // Catch: java.lang.Throwable -> Lf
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
            Yi.d$a r0 = new Yi.d$a
            r0.<init>()
            Yi.d.f27109f = r0
            Yi.d r0 = new Yi.d
            r0.<init>()
            Yi.d.f27108e = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.f27111b = r1
            return
    }

    public d() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f27112c = r0
            r1.f27113d = r0
            ej.o r0 = p109ej.c.f57350a
            r1.f27110a = r0
            return
    }

    public d(Yi.d.b r2) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f27112c = r0
            r1.f27113d = r0
            ej.c r2 = r2.f57381a
            r1.f27110a = r2
            return
    }

    public d(p109ej.d r8, p109ej.f r9) throws p109ej.j {
            r7 = this;
            r7.<init>()
            r0 = -1
            r7.f27112c = r0
            r7.f27113d = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r7.f27111b = r0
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
            r7.f27111b = r5     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39 p109ej.j -> L3b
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
            java.util.List<Yi.e> r5 = r7.f27111b     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39 p109ej.j -> L3b
            Yi.e$a r6 = Yi.e.f27117k     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L39 p109ej.j -> L3b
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
            java.util.List<Yi.e> r9 = r7.f27111b
            java.util.List r9 = java.util.Collections.unmodifiableList(r9)
            r7.f27111b = r9
        L62:
            r2.i()     // Catch: java.io.IOException -> L65 java.lang.Throwable -> L6c
        L65:
            ej.c r9 = r0.c()
            r7.f27110a = r9
            goto L74
        L6c:
            r8 = move-exception
            ej.c r9 = r0.c()
            r7.f27110a = r9
            throw r8
        L74:
            throw r8
        L75:
            if (r4 != r1) goto L7f
            java.util.List<Yi.e> r8 = r7.f27111b
            java.util.List r8 = java.util.Collections.unmodifiableList(r8)
            r7.f27111b = r8
        L7f:
            r2.i()     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L91
            ej.c r8 = r0.c()
            r7.f27110a = r8
            return
        L89:
            r8 = move-exception
            ej.c r9 = r0.c()
            r7.f27110a = r9
            throw r8
        L91:
            ej.c r8 = r0.c()
            r7.f27110a = r8
            return
    }

    @Override // p109ej.p
    public final void a(p109ej.e r4) throws java.io.IOException {
            r3 = this;
            r3.getSerializedSize()
            r0 = 0
        L4:
            java.util.List<Yi.e> r1 = r3.f27111b
            int r1 = r1.size()
            if (r0 >= r1) goto L1b
            java.util.List<Yi.e> r1 = r3.f27111b
            java.lang.Object r1 = r1.get(r0)
            ej.p r1 = (p109ej.p) r1
            r2 = 1
            r4.o(r2, r1)
            int r0 = r0 + 1
            goto L4
        L1b:
            ej.c r3 = r3.f27110a
            r4.r(r3)
            return
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
            r4 = this;
            int r0 = r4.f27113d
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            r0 = 0
            r1 = r0
        L8:
            java.util.List<Yi.e> r2 = r4.f27111b
            int r2 = r2.size()
            if (r0 >= r2) goto L21
            java.util.List<Yi.e> r2 = r4.f27111b
            java.lang.Object r2 = r2.get(r0)
            ej.p r2 = (p109ej.p) r2
            r3 = 1
            int r2 = p109ej.e.d(r3, r2)
            int r1 = r1 + r2
            int r0 = r0 + 1
            goto L8
        L21:
            ej.c r0 = r4.f27110a
            int r0 = r0.size()
            int r0 = r0 + r1
            r4.f27113d = r0
            return r0
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
            r4 = this;
            byte r0 = r4.f27112c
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
            java.util.List<Yi.e> r3 = r4.f27111b
            int r3 = r3.size()
            if (r0 >= r3) goto L27
            java.util.List<Yi.e> r3 = r4.f27111b
            java.lang.Object r3 = r3.get(r0)
            Yi.e r3 = (Yi.e) r3
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L24
            r4.f27112c = r2
            return r2
        L24:
            int r0 = r0 + 1
            goto Lb
        L27:
            r4.f27112c = r1
            return r1
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
            r0 = this;
            Yi.d$b r0 = new Yi.d$b
            r0.<init>()
            return r0
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
            r1 = this;
            Yi.d$b r0 = new Yi.d$b
            r0.<init>()
            r0.g(r1)
            return r0
    }
}
