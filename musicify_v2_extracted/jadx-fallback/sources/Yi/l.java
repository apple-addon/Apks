package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends ej.h.d<Yi.l> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Yi.l f27210k = null;
    public static final Yi.l.a l = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Yi.o f27213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Yi.n f27214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Yi.k f27215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.List<Yi.b> f27216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f27217h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f27218j;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<Yi.l> {
        @Override // p109ej.r
        public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                r0 = this;
                Yi.l r0 = new Yi.l
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<Yi.l, Yi.l.b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27219d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Yi.o f27220e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Yi.n f27221f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Yi.k f27222g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.util.List<Yi.b> f27223h;

        public b() {
                r1 = this;
                r1.<init>()
                Yi.o r0 = Yi.o.f27279e
                r1.f27220e = r0
                Yi.n r0 = Yi.n.f27258e
                r1.f27221f = r0
                Yi.k r0 = Yi.k.l
                r1.f27222g = r0
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.f27223h = r0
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
                Yi.l r1 = r1.g()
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
                Yi.l$b r0 = new Yi.l$b
                r0.<init>()
                Yi.l r1 = r1.g()
                r0.h(r1)
                return r0
        }

        @Override // ej.h.b
        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r1 = this;
                Yi.l$b r0 = new Yi.l$b
                r0.<init>()
                Yi.l r1 = r1.g()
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
                Yi.l r1 = (Yi.l) r1
                r0.h(r1)
                return r0
        }

        public final Yi.l g() {
                r5 = this;
                Yi.l r0 = new Yi.l
                r0.<init>(r5)
                int r1 = r5.f27219d
                r2 = r1 & 1
                r3 = 1
                if (r2 != r3) goto Ld
                goto Le
            Ld:
                r3 = 0
            Le:
                Yi.o r2 = r5.f27220e
                r0.f27213d = r2
                r2 = r1 & 2
                r4 = 2
                if (r2 != r4) goto L19
                r3 = r3 | 2
            L19:
                Yi.n r2 = r5.f27221f
                r0.f27214e = r2
                r2 = r1 & 4
                r4 = 4
                if (r2 != r4) goto L24
                r3 = r3 | 4
            L24:
                Yi.k r2 = r5.f27222g
                r0.f27215f = r2
                r2 = 8
                r1 = r1 & r2
                if (r1 != r2) goto L3b
                java.util.List<Yi.b> r1 = r5.f27223h
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                r5.f27223h = r1
                int r1 = r5.f27219d
                r1 = r1 & (-9)
                r5.f27219d = r1
            L3b:
                java.util.List<Yi.b> r5 = r5.f27223h
                r0.f27216g = r5
                r0.f27212c = r3
                return r0
        }

        public final void h(Yi.l r5) {
                r4 = this;
                Yi.l r0 = Yi.l.f27210k
                if (r5 != r0) goto L5
                return
            L5:
                int r0 = r5.f27212c
                r1 = 1
                r0 = r0 & r1
                if (r0 != r1) goto L31
                Yi.o r0 = r5.f27213d
                int r2 = r4.f27219d
                r2 = r2 & r1
                if (r2 != r1) goto L2a
                Yi.o r2 = r4.f27220e
                Yi.o r3 = Yi.o.f27279e
                if (r2 == r3) goto L2a
                Yi.o$b r3 = new Yi.o$b
                r3.<init>()
                r3.g(r2)
                r3.g(r0)
                Yi.o r0 = r3.f()
                r4.f27220e = r0
                goto L2c
            L2a:
                r4.f27220e = r0
            L2c:
                int r0 = r4.f27219d
                r0 = r0 | r1
                r4.f27219d = r0
            L31:
                int r0 = r5.f27212c
                r1 = 2
                r0 = r0 & r1
                if (r0 != r1) goto L5d
                Yi.n r0 = r5.f27214e
                int r2 = r4.f27219d
                r2 = r2 & r1
                if (r2 != r1) goto L56
                Yi.n r2 = r4.f27221f
                Yi.n r3 = Yi.n.f27258e
                if (r2 == r3) goto L56
                Yi.n$b r3 = new Yi.n$b
                r3.<init>()
                r3.g(r2)
                r3.g(r0)
                Yi.n r0 = r3.f()
                r4.f27221f = r0
                goto L58
            L56:
                r4.f27221f = r0
            L58:
                int r0 = r4.f27219d
                r0 = r0 | r1
                r4.f27219d = r0
            L5d:
                int r0 = r5.f27212c
                r1 = 4
                r0 = r0 & r1
                if (r0 != r1) goto L89
                Yi.k r0 = r5.f27215f
                int r2 = r4.f27219d
                r2 = r2 & r1
                if (r2 != r1) goto L82
                Yi.k r2 = r4.f27222g
                Yi.k r3 = Yi.k.l
                if (r2 == r3) goto L82
                Yi.k$b r3 = new Yi.k$b
                r3.<init>()
                r3.h(r2)
                r3.h(r0)
                Yi.k r0 = r3.g()
                r4.f27222g = r0
                goto L84
            L82:
                r4.f27222g = r0
            L84:
                int r0 = r4.f27219d
                r0 = r0 | r1
                r4.f27219d = r0
            L89:
                java.util.List<Yi.b> r0 = r5.f27216g
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Lc0
                java.util.List<Yi.b> r0 = r4.f27223h
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto La4
                java.util.List<Yi.b> r0 = r5.f27216g
                r4.f27223h = r0
                int r0 = r4.f27219d
                r0 = r0 & (-9)
                r4.f27219d = r0
                goto Lc0
            La4:
                int r0 = r4.f27219d
                r1 = 8
                r0 = r0 & r1
                if (r0 == r1) goto Lb9
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<Yi.b> r2 = r4.f27223h
                r0.<init>(r2)
                r4.f27223h = r0
                int r0 = r4.f27219d
                r0 = r0 | r1
                r4.f27219d = r0
            Lb9:
                java.util.List<Yi.b> r0 = r4.f27223h
                java.util.List<Yi.b> r1 = r5.f27216g
                r0.addAll(r1)
            Lc0:
                r4.f(r5)
                ej.c r0 = r4.f57381a
                ej.c r5 = r5.f27211b
                ej.c r5 = r0.e(r5)
                r4.f57381a = r5
                return
        }

        public final void i(p109ej.d r3, p109ej.f r4) throws java.io.IOException {
                r2 = this;
                r0 = 0
                Yi.l$a r1 = Yi.l.l     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                Yi.l r1 = new Yi.l     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r2.h(r1)
                return
            Lf:
                r3 = move-exception
                goto L19
            L11:
                r3 = move-exception
                ej.p r4 = r3.f57396a     // Catch: java.lang.Throwable -> Lf
                Yi.l r4 = (Yi.l) r4     // Catch: java.lang.Throwable -> Lf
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

    static {
            Yi.l$a r0 = new Yi.l$a
            r0.<init>()
            Yi.l.l = r0
            Yi.l r0 = new Yi.l
            r1 = 0
            r0.<init>(r1)
            Yi.l.f27210k = r0
            Yi.o r1 = Yi.o.f27279e
            r0.f27213d = r1
            Yi.n r1 = Yi.n.f27258e
            r0.f27214e = r1
            Yi.k r1 = Yi.k.l
            r0.f27215f = r1
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.f27216g = r1
            return
    }

    public l() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public l(int r1) {
            r0 = this;
            r0.<init>()
            r1 = -1
            r0.f27217h = r1
            r0.f27218j = r1
            ej.o r1 = p109ej.c.f57350a
            r0.f27211b = r1
            return
    }

    public l(Yi.l.b r2) {
            r1 = this;
            r1.<init>(r2)
            r0 = -1
            r1.f27217h = r0
            r1.f27218j = r0
            ej.c r2 = r2.f57381a
            r1.f27211b = r2
            return
    }

    public l(p109ej.d r10, p109ej.f r11) throws p109ej.j {
            r9 = this;
            r9.<init>()
            r0 = -1
            r9.f27217h = r0
            r9.f27218j = r0
            Yi.o r0 = Yi.o.f27279e
            r9.f27213d = r0
            Yi.n r0 = Yi.n.f27258e
            r9.f27214e = r0
            Yi.k r0 = Yi.k.l
            r9.f27215f = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r9.f27216g = r0
            ej.c$b r0 = new ej.c$b
            r0.<init>()
            r1 = 1
            ej.e r2 = p109ej.e.j(r0, r1)
            r3 = 0
            r4 = r3
        L24:
            r5 = 8
            if (r3 != 0) goto L124
            int r6 = r10.n()     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            if (r6 == 0) goto L45
            r7 = 10
            r8 = 0
            if (r6 == r7) goto Lc5
            r7 = 18
            if (r6 == r7) goto L96
            r7 = 26
            if (r6 == r7) goto L68
            r7 = 34
            if (r6 == r7) goto L50
            boolean r5 = r9.i(r10, r2, r11, r6)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            if (r5 != 0) goto L24
        L45:
            r3 = r1
            goto L24
        L47:
            r10 = move-exception
            goto L102
        L4a:
            r10 = move-exception
            goto Lf3
        L4d:
            r10 = move-exception
            goto Lff
        L50:
            r6 = r4 & 8
            if (r6 == r5) goto L5c
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r6.<init>()     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r9.f27216g = r6     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r4 = r5
        L5c:
            java.util.List<Yi.b> r6 = r9.f27216g     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            Yi.b$a r7 = Yi.b.f27037m0     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            ej.p r7 = r10.g(r7, r11)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r6.add(r7)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            goto L24
        L68:
            int r6 = r9.f27212c     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r7 = 4
            r6 = r6 & r7
            if (r6 != r7) goto L7b
            Yi.k r6 = r9.f27215f     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r6.getClass()     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            Yi.k$b r8 = new Yi.k$b     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r8.<init>()     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r8.h(r6)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
        L7b:
            Yi.k$a r6 = Yi.k.f27194x     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            ej.p r6 = r10.g(r6, r11)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            Yi.k r6 = (Yi.k) r6     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r9.f27215f = r6     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            if (r8 == 0) goto L90
            r8.h(r6)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            Yi.k r6 = r8.g()     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r9.f27215f = r6     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
        L90:
            int r6 = r9.f27212c     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r6 = r6 | r7
            r9.f27212c = r6     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            goto L24
        L96:
            int r6 = r9.f27212c     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r7 = 2
            r6 = r6 & r7
            if (r6 != r7) goto La9
            Yi.n r6 = r9.f27214e     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r6.getClass()     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            Yi.n$b r8 = new Yi.n$b     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r8.<init>()     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r8.g(r6)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
        La9:
            Yi.n$a r6 = Yi.n.f27259f     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            ej.p r6 = r10.g(r6, r11)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            Yi.n r6 = (Yi.n) r6     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r9.f27214e = r6     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            if (r8 == 0) goto Lbe
            r8.g(r6)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            Yi.n r6 = r8.f()     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r9.f27214e = r6     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
        Lbe:
            int r6 = r9.f27212c     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r6 = r6 | r7
            r9.f27212c = r6     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            goto L24
        Lc5:
            int r6 = r9.f27212c     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r6 = r6 & r1
            if (r6 != r1) goto Ld7
            Yi.o r6 = r9.f27213d     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r6.getClass()     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            Yi.o$b r8 = new Yi.o$b     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r8.<init>()     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r8.g(r6)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
        Ld7:
            Yi.o$a r6 = Yi.o.f27280f     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            ej.p r6 = r10.g(r6, r11)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            Yi.o r6 = (Yi.o) r6     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r9.f27213d = r6     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            if (r8 == 0) goto Lec
            r8.g(r6)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            Yi.o r6 = r8.f()     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r9.f27213d = r6     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
        Lec:
            int r6 = r9.f27212c     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            r6 = r6 | r1
            r9.f27212c = r6     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a p109ej.j -> L4d
            goto L24
        Lf3:
            ej.j r11 = new ej.j     // Catch: java.lang.Throwable -> L47
            java.lang.String r10 = r10.getMessage()     // Catch: java.lang.Throwable -> L47
            r11.<init>(r10)     // Catch: java.lang.Throwable -> L47
            r11.f57396a = r9     // Catch: java.lang.Throwable -> L47
            throw r11     // Catch: java.lang.Throwable -> L47
        Lff:
            r10.f57396a = r9     // Catch: java.lang.Throwable -> L47
            throw r10     // Catch: java.lang.Throwable -> L47
        L102:
            r11 = r4 & 8
            if (r11 != r5) goto L10e
            java.util.List<Yi.b> r11 = r9.f27216g
            java.util.List r11 = java.util.Collections.unmodifiableList(r11)
            r9.f27216g = r11
        L10e:
            r2.i()     // Catch: java.io.IOException -> L111 java.lang.Throwable -> L118
        L111:
            ej.c r11 = r0.c()
            r9.f27211b = r11
            goto L120
        L118:
            r10 = move-exception
            ej.c r11 = r0.c()
            r9.f27211b = r11
            throw r10
        L120:
            r9.h()
            throw r10
        L124:
            r10 = r4 & 8
            if (r10 != r5) goto L130
            java.util.List<Yi.b> r10 = r9.f27216g
            java.util.List r10 = java.util.Collections.unmodifiableList(r10)
            r9.f27216g = r10
        L130:
            r2.i()     // Catch: java.io.IOException -> L133 java.lang.Throwable -> L13a
        L133:
            ej.c r10 = r0.c()
            r9.f27211b = r10
            goto L142
        L13a:
            r10 = move-exception
            ej.c r11 = r0.c()
            r9.f27211b = r11
            throw r10
        L142:
            r9.h()
            return
    }

    @Override // p109ej.p
    public final void a(p109ej.e r5) throws java.io.IOException {
            r4 = this;
            r4.getSerializedSize()
            ej.h$d$a r0 = new ej.h$d$a
            r0.<init>(r4)
            int r1 = r4.f27212c
            r2 = 1
            r1 = r1 & r2
            if (r1 != r2) goto L13
            Yi.o r1 = r4.f27213d
            r5.o(r2, r1)
        L13:
            int r1 = r4.f27212c
            r2 = 2
            r1 = r1 & r2
            if (r1 != r2) goto L1e
            Yi.n r1 = r4.f27214e
            r5.o(r2, r1)
        L1e:
            int r1 = r4.f27212c
            r2 = 4
            r1 = r1 & r2
            if (r1 != r2) goto L2a
            r1 = 3
            Yi.k r3 = r4.f27215f
            r5.o(r1, r3)
        L2a:
            r1 = 0
        L2b:
            java.util.List<Yi.b> r3 = r4.f27216g
            int r3 = r3.size()
            if (r1 >= r3) goto L41
            java.util.List<Yi.b> r3 = r4.f27216g
            java.lang.Object r3 = r3.get(r1)
            ej.p r3 = (p109ej.p) r3
            r5.o(r2, r3)
            int r1 = r1 + 1
            goto L2b
        L41:
            r1 = 200(0xc8, float:2.8E-43)
            r0.a(r1, r5)
            ej.c r4 = r4.f27211b
            r5.r(r4)
            return
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
            r0 = this;
            Yi.l r0 = Yi.l.f27210k
            return r0
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
            r5 = this;
            int r0 = r5.f27218j
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r5.f27212c
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 != r1) goto L14
            Yi.o r0 = r5.f27213d
            int r0 = p109ej.e.d(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            int r1 = r5.f27212c
            r3 = 2
            r1 = r1 & r3
            if (r1 != r3) goto L22
            Yi.n r1 = r5.f27214e
            int r1 = p109ej.e.d(r3, r1)
            int r0 = r0 + r1
        L22:
            int r1 = r5.f27212c
            r3 = 4
            r1 = r1 & r3
            if (r1 != r3) goto L30
            r1 = 3
            Yi.k r4 = r5.f27215f
            int r1 = p109ej.e.d(r1, r4)
            int r0 = r0 + r1
        L30:
            java.util.List<Yi.b> r1 = r5.f27216g
            int r1 = r1.size()
            if (r2 >= r1) goto L48
            java.util.List<Yi.b> r1 = r5.f27216g
            java.lang.Object r1 = r1.get(r2)
            ej.p r1 = (p109ej.p) r1
            int r1 = p109ej.e.d(r3, r1)
            int r0 = r0 + r1
            int r2 = r2 + 1
            goto L30
        L48:
            int r1 = r5.e()
            int r1 = r1 + r0
            ej.c r0 = r5.f27211b
            int r0 = r0.size()
            int r0 = r0 + r1
            r5.f27218j = r0
            return r0
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
            r4 = this;
            byte r0 = r4.f27217h
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            r2 = 0
            if (r0 != 0) goto La
            return r2
        La:
            int r0 = r4.f27212c
            r3 = 2
            r0 = r0 & r3
            if (r0 != r3) goto L1b
            Yi.n r0 = r4.f27214e
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L1b
            r4.f27217h = r2
            return r2
        L1b:
            int r0 = r4.f27212c
            r3 = 4
            r0 = r0 & r3
            if (r0 != r3) goto L2c
            Yi.k r0 = r4.f27215f
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L2c
            r4.f27217h = r2
            return r2
        L2c:
            r0 = r2
        L2d:
            java.util.List<Yi.b> r3 = r4.f27216g
            int r3 = r3.size()
            if (r0 >= r3) goto L49
            java.util.List<Yi.b> r3 = r4.f27216g
            java.lang.Object r3 = r3.get(r0)
            Yi.b r3 = (Yi.b) r3
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L46
            r4.f27217h = r2
            return r2
        L46:
            int r0 = r0 + 1
            goto L2d
        L49:
            boolean r0 = r4.d()
            if (r0 != 0) goto L52
            r4.f27217h = r2
            return r2
        L52:
            r4.f27217h = r1
            return r1
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
            r0 = this;
            Yi.l$b r0 = new Yi.l$b
            r0.<init>()
            return r0
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
            r1 = this;
            Yi.l$b r0 = new Yi.l$b
            r0.<init>()
            r0.h(r1)
            return r0
    }
}
