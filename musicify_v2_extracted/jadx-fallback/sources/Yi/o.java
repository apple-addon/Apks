package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends p109ej.h implements p109ej.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Yi.o f27279e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Yi.o.a f27280f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f27281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p109ej.n f27282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f27283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27284d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<Yi.o> {
        @Override // p109ej.r
        public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                r0 = this;
                Yi.o r0 = new Yi.o
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.b<Yi.o, Yi.o.b> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p109ej.n f27286c;

        public b() {
                r1 = this;
                r1.<init>()
                ej.w r0 = p109ej.m.f57400b
                r1.f27286c = r0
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
                Yi.o r1 = r1.f()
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
                Yi.o$b r0 = new Yi.o$b
                r0.<init>()
                Yi.o r1 = r1.f()
                r0.g(r1)
                return r0
        }

        @Override // ej.h.b
        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r1 = this;
                Yi.o$b r0 = new Yi.o$b
                r0.<init>()
                Yi.o r1 = r1.f()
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
                Yi.o r1 = (Yi.o) r1
                r0.g(r1)
                return r0
        }

        public final Yi.o f() {
                r3 = this;
                Yi.o r0 = new Yi.o
                r0.<init>(r3)
                int r1 = r3.f27285b
                r2 = 1
                r1 = r1 & r2
                if (r1 != r2) goto L19
                ej.n r1 = r3.f27286c
                ej.w r1 = r1.o()
                r3.f27286c = r1
                int r1 = r3.f27285b
                r1 = r1 & (-2)
                r3.f27285b = r1
            L19:
                ej.n r3 = r3.f27286c
                r0.f27282b = r3
                return r0
        }

        public final void g(Yi.o r4) {
                r3 = this;
                Yi.o r0 = Yi.o.f27279e
                if (r4 != r0) goto L5
                return
            L5:
                ej.n r0 = r4.f27282b
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L3b
                ej.n r0 = r3.f27286c
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L20
                ej.n r0 = r4.f27282b
                r3.f27286c = r0
                int r0 = r3.f27285b
                r0 = r0 & (-2)
                r3.f27285b = r0
                goto L3b
            L20:
                int r0 = r3.f27285b
                r1 = 1
                r0 = r0 & r1
                if (r0 == r1) goto L34
                ej.m r0 = new ej.m
                ej.n r2 = r3.f27286c
                r0.<init>(r2)
                r3.f27286c = r0
                int r0 = r3.f27285b
                r0 = r0 | r1
                r3.f27285b = r0
            L34:
                ej.n r0 = r3.f27286c
                ej.n r1 = r4.f27282b
                r0.addAll(r1)
            L3b:
                ej.c r0 = r3.f57381a
                ej.c r4 = r4.f27281a
                ej.c r4 = r0.e(r4)
                r3.f57381a = r4
                return
        }

        public final void h(p109ej.d r2, p109ej.f r3) throws java.io.IOException {
                r1 = this;
                r3 = 0
                Yi.o$a r0 = Yi.o.f27280f     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r0.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                Yi.o r0 = new Yi.o     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.g(r0)
                return
            Lf:
                r2 = move-exception
                goto L19
            L11:
                r2 = move-exception
                ej.p r0 = r2.f57396a     // Catch: java.lang.Throwable -> Lf
                Yi.o r0 = (Yi.o) r0     // Catch: java.lang.Throwable -> Lf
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

    static {
            Yi.o$a r0 = new Yi.o$a
            r0.<init>()
            Yi.o.f27280f = r0
            Yi.o r0 = new Yi.o
            r0.<init>()
            Yi.o.f27279e = r0
            ej.w r1 = p109ej.m.f57400b
            r0.f27282b = r1
            return
    }

    public o() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f27283c = r0
            r1.f27284d = r0
            ej.o r0 = p109ej.c.f57350a
            r1.f27281a = r0
            return
    }

    public o(Yi.o.b r2) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f27283c = r0
            r1.f27284d = r0
            ej.c r2 = r2.f57381a
            r1.f27281a = r2
            return
    }

    public o(p109ej.d r8) throws p109ej.j {
            r7 = this;
            r7.<init>()
            r0 = -1
            r7.f27283c = r0
            r7.f27284d = r0
            ej.w r0 = p109ej.m.f57400b
            r7.f27282b = r0
            ej.c$b r0 = new ej.c$b
            r0.<init>()
            r1 = 1
            ej.e r2 = p109ej.e.j(r0, r1)
            r3 = 0
            r4 = r3
        L18:
            if (r3 != 0) goto L73
            int r5 = r8.n()     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d p109ej.j -> L3f
            if (r5 == 0) goto L2a
            r6 = 10
            if (r5 == r6) goto L2c
            boolean r5 = r8.q(r5, r2)     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d p109ej.j -> L3f
            if (r5 != 0) goto L18
        L2a:
            r3 = r1
            goto L18
        L2c:
            ej.o r5 = r8.e()     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d p109ej.j -> L3f
            if (r4 == r1) goto L41
            ej.m r6 = new ej.m     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d p109ej.j -> L3f
            r6.<init>()     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d p109ej.j -> L3f
            r7.f27282b = r6     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d p109ej.j -> L3f
            r4 = r1
            goto L41
        L3b:
            r8 = move-exception
            goto L56
        L3d:
            r8 = move-exception
            goto L47
        L3f:
            r8 = move-exception
            goto L53
        L41:
            ej.n r6 = r7.f27282b     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d p109ej.j -> L3f
            r6.A0(r5)     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d p109ej.j -> L3f
            goto L18
        L47:
            ej.j r3 = new ej.j     // Catch: java.lang.Throwable -> L3b
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L3b
            r3.<init>(r8)     // Catch: java.lang.Throwable -> L3b
            r3.f57396a = r7     // Catch: java.lang.Throwable -> L3b
            throw r3     // Catch: java.lang.Throwable -> L3b
        L53:
            r8.f57396a = r7     // Catch: java.lang.Throwable -> L3b
            throw r8     // Catch: java.lang.Throwable -> L3b
        L56:
            if (r4 != r1) goto L60
            ej.n r1 = r7.f27282b
            ej.w r1 = r1.o()
            r7.f27282b = r1
        L60:
            r2.i()     // Catch: java.io.IOException -> L63 java.lang.Throwable -> L6a
        L63:
            ej.c r0 = r0.c()
            r7.f27281a = r0
            goto L72
        L6a:
            r8 = move-exception
            ej.c r0 = r0.c()
            r7.f27281a = r0
            throw r8
        L72:
            throw r8
        L73:
            if (r4 != r1) goto L7d
            ej.n r8 = r7.f27282b
            ej.w r8 = r8.o()
            r7.f27282b = r8
        L7d:
            r2.i()     // Catch: java.lang.Throwable -> L87 java.io.IOException -> L8f
            ej.c r8 = r0.c()
            r7.f27281a = r8
            return
        L87:
            r8 = move-exception
            ej.c r0 = r0.c()
            r7.f27281a = r0
            throw r8
        L8f:
            ej.c r8 = r0.c()
            r7.f27281a = r8
            return
    }

    @Override // p109ej.p
    public final void a(p109ej.e r5) throws java.io.IOException {
            r4 = this;
            r4.getSerializedSize()
            r0 = 0
        L4:
            ej.n r1 = r4.f27282b
            int r1 = r1.size()
            if (r0 >= r1) goto L24
            ej.n r1 = r4.f27282b
            ej.c r1 = r1.t(r0)
            r2 = 2
            r3 = 1
            r5.x(r3, r2)
            int r2 = r1.size()
            r5.v(r2)
            r5.r(r1)
            int r0 = r0 + 1
            goto L4
        L24:
            ej.c r4 = r4.f27281a
            r5.r(r4)
            return
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
            r4 = this;
            int r0 = r4.f27284d
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            r0 = 0
            r1 = r0
        L8:
            ej.n r2 = r4.f27282b
            int r2 = r2.size()
            if (r0 >= r2) goto L27
            ej.n r2 = r4.f27282b
            ej.c r2 = r2.t(r0)
            int r3 = r2.size()
            int r3 = p109ej.e.f(r3)
            int r2 = r2.size()
            int r2 = r2 + r3
            int r1 = r1 + r2
            int r0 = r0 + 1
            goto L8
        L27:
            ej.n r0 = r4.f27282b
            int r0 = r0.size()
            int r0 = r0 + r1
            ej.c r1 = r4.f27281a
            int r1 = r1.size()
            int r1 = r1 + r0
            r4.f27284d = r1
            return r1
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
            r2 = this;
            byte r0 = r2.f27283c
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            r2.f27283c = r1
            return r1
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
            r0 = this;
            Yi.o$b r0 = new Yi.o$b
            r0.<init>()
            return r0
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
            r1 = this;
            Yi.o$b r0 = new Yi.o$b
            r0.<init>()
            r0.g(r1)
            return r0
    }
}
