package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends ej.h.d<Yi.t> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Yi.t f27386x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Yi.t.a f27387y = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Yi.p f27392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Yi.p f27394h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f27395j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte f27396k;
    public int l;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<Yi.t> {
        @Override // p109ej.r
        public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                r0 = this;
                Yi.t r0 = new Yi.t
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<Yi.t, Yi.t.b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27397d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27398e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27399f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Yi.p f27400g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f27401h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Yi.p f27402j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f27403k;

        public b() {
                r1 = this;
                r1.<init>()
                Yi.p r0 = Yi.p.f27287V
                r1.f27400g = r0
                r1.f27402j = r0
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
                Yi.t r1 = r1.g()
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
                Yi.t$b r0 = new Yi.t$b
                r0.<init>()
                Yi.t r1 = r1.g()
                r0.h(r1)
                return r0
        }

        @Override // ej.h.b
        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r1 = this;
                Yi.t$b r0 = new Yi.t$b
                r0.<init>()
                Yi.t r1 = r1.g()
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
                Yi.t r1 = (Yi.t) r1
                r0.h(r1)
                return r0
        }

        public final Yi.t g() {
                r5 = this;
                Yi.t r0 = new Yi.t
                r0.<init>(r5)
                int r1 = r5.f27397d
                r2 = r1 & 1
                r3 = 1
                if (r2 != r3) goto Ld
                goto Le
            Ld:
                r3 = 0
            Le:
                int r2 = r5.f27398e
                r0.f27390d = r2
                r2 = r1 & 2
                r4 = 2
                if (r2 != r4) goto L19
                r3 = r3 | 2
            L19:
                int r2 = r5.f27399f
                r0.f27391e = r2
                r2 = r1 & 4
                r4 = 4
                if (r2 != r4) goto L24
                r3 = r3 | 4
            L24:
                Yi.p r2 = r5.f27400g
                r0.f27392f = r2
                r2 = r1 & 8
                r4 = 8
                if (r2 != r4) goto L30
                r3 = r3 | 8
            L30:
                int r2 = r5.f27401h
                r0.f27393g = r2
                r2 = r1 & 16
                r4 = 16
                if (r2 != r4) goto L3c
                r3 = r3 | 16
            L3c:
                Yi.p r2 = r5.f27402j
                r0.f27394h = r2
                r2 = 32
                r1 = r1 & r2
                if (r1 != r2) goto L47
                r3 = r3 | 32
            L47:
                int r5 = r5.f27403k
                r0.f27395j = r5
                r0.f27389c = r3
                return r0
        }

        public final void h(Yi.t r5) {
                r4 = this;
                Yi.t r0 = Yi.t.f27386x
                if (r5 != r0) goto L5
                return
            L5:
                int r0 = r5.f27389c
                r1 = r0 & 1
                r2 = 1
                if (r1 != r2) goto L15
                int r1 = r5.f27390d
                int r3 = r4.f27397d
                r2 = r2 | r3
                r4.f27397d = r2
                r4.f27398e = r1
            L15:
                r1 = r0 & 2
                r2 = 2
                if (r1 != r2) goto L23
                int r1 = r5.f27391e
                int r3 = r4.f27397d
                r2 = r2 | r3
                r4.f27397d = r2
                r4.f27399f = r1
            L23:
                r1 = 4
                r0 = r0 & r1
                if (r0 != r1) goto L49
                Yi.p r0 = r5.f27392f
                int r2 = r4.f27397d
                r2 = r2 & r1
                if (r2 != r1) goto L42
                Yi.p r2 = r4.f27400g
                Yi.p r3 = Yi.p.f27287V
                if (r2 == r3) goto L42
                Yi.p$c r2 = Yi.p.l(r2)
                r2.h(r0)
                Yi.p r0 = r2.g()
                r4.f27400g = r0
                goto L44
            L42:
                r4.f27400g = r0
            L44:
                int r0 = r4.f27397d
                r0 = r0 | r1
                r4.f27397d = r0
            L49:
                int r0 = r5.f27389c
                r1 = r0 & 8
                r2 = 8
                if (r1 != r2) goto L5a
                int r1 = r5.f27393g
                int r3 = r4.f27397d
                r2 = r2 | r3
                r4.f27397d = r2
                r4.f27401h = r1
            L5a:
                r1 = 16
                r0 = r0 & r1
                if (r0 != r1) goto L81
                Yi.p r0 = r5.f27394h
                int r2 = r4.f27397d
                r2 = r2 & r1
                if (r2 != r1) goto L7a
                Yi.p r2 = r4.f27402j
                Yi.p r3 = Yi.p.f27287V
                if (r2 == r3) goto L7a
                Yi.p$c r2 = Yi.p.l(r2)
                r2.h(r0)
                Yi.p r0 = r2.g()
                r4.f27402j = r0
                goto L7c
            L7a:
                r4.f27402j = r0
            L7c:
                int r0 = r4.f27397d
                r0 = r0 | r1
                r4.f27397d = r0
            L81:
                int r0 = r5.f27389c
                r1 = 32
                r0 = r0 & r1
                if (r0 != r1) goto L91
                int r0 = r5.f27395j
                int r2 = r4.f27397d
                r1 = r1 | r2
                r4.f27397d = r1
                r4.f27403k = r0
            L91:
                r4.f(r5)
                ej.c r0 = r4.f57381a
                ej.c r5 = r5.f27388b
                ej.c r5 = r0.e(r5)
                r4.f57381a = r5
                return
        }

        public final void i(p109ej.d r3, p109ej.f r4) throws java.io.IOException {
                r2 = this;
                r0 = 0
                Yi.t$a r1 = Yi.t.f27387y     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                Yi.t r1 = new Yi.t     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r2.h(r1)
                return
            Lf:
                r3 = move-exception
                goto L19
            L11:
                r3 = move-exception
                ej.p r4 = r3.f57396a     // Catch: java.lang.Throwable -> Lf
                Yi.t r4 = (Yi.t) r4     // Catch: java.lang.Throwable -> Lf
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
            Yi.t$a r0 = new Yi.t$a
            r0.<init>()
            Yi.t.f27387y = r0
            Yi.t r0 = new Yi.t
            r1 = 0
            r0.<init>(r1)
            Yi.t.f27386x = r0
            r0.f27390d = r1
            r0.f27391e = r1
            Yi.p r2 = Yi.p.f27287V
            r0.f27392f = r2
            r0.f27393g = r1
            r0.f27394h = r2
            r0.f27395j = r1
            return
    }

    public t() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public t(int r1) {
            r0 = this;
            r0.<init>()
            r1 = -1
            r0.f27396k = r1
            r0.l = r1
            ej.o r1 = p109ej.c.f57350a
            r0.f27388b = r1
            return
    }

    public t(Yi.t.b r2) {
            r1 = this;
            r1.<init>(r2)
            r0 = -1
            r1.f27396k = r0
            r1.l = r0
            ej.c r2 = r2.f57381a
            r1.f27388b = r2
            return
    }

    public t(p109ej.d r10, p109ej.f r11) throws p109ej.j {
            r9 = this;
            r9.<init>()
            r0 = -1
            r9.f27396k = r0
            r9.l = r0
            r0 = 0
            r9.f27390d = r0
            r9.f27391e = r0
            Yi.p r1 = Yi.p.f27287V
            r9.f27392f = r1
            r9.f27393g = r0
            r9.f27394h = r1
            r9.f27395j = r0
            ej.c$b r1 = new ej.c$b
            r1.<init>()
            r2 = 1
            ej.e r3 = p109ej.e.j(r1, r2)
        L21:
            if (r0 != 0) goto L100
            int r4 = r10.n()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            if (r4 == 0) goto L48
            r5 = 8
            if (r4 == r5) goto Lce
            r6 = 16
            if (r4 == r6) goto Lc0
            r7 = 26
            r8 = 0
            if (r4 == r7) goto L95
            r7 = 34
            if (r4 == r7) goto L6c
            r6 = 40
            if (r4 == r6) goto L60
            r5 = 48
            if (r4 == r5) goto L53
            boolean r4 = r9.i(r10, r3, r11, r4)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            if (r4 != 0) goto L21
        L48:
            r0 = r2
            goto L21
        L4a:
            r10 = move-exception
            goto Lea
        L4d:
            r10 = move-exception
            goto Ldb
        L50:
            r10 = move-exception
            goto Le7
        L53:
            int r4 = r9.f27389c     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r4 = r4 | 32
            r9.f27389c = r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            int r4 = r10.k()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r9.f27395j = r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            goto L21
        L60:
            int r4 = r9.f27389c     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r4 = r4 | r5
            r9.f27389c = r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            int r4 = r10.k()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r9.f27393g = r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            goto L21
        L6c:
            int r4 = r9.f27389c     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r4 = r4 & r6
            if (r4 != r6) goto L7a
            Yi.p r4 = r9.f27394h     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r4.getClass()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            Yi.p$c r8 = Yi.p.l(r4)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
        L7a:
            Yi.p$a r4 = Yi.p.f27288W     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            ej.p r4 = r10.g(r4, r11)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            Yi.p r4 = (Yi.p) r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r9.f27394h = r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            if (r8 == 0) goto L8f
            r8.h(r4)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            Yi.p r4 = r8.g()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r9.f27394h = r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
        L8f:
            int r4 = r9.f27389c     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r4 = r4 | r6
            r9.f27389c = r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            goto L21
        L95:
            int r4 = r9.f27389c     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r5 = 4
            r4 = r4 & r5
            if (r4 != r5) goto La4
            Yi.p r4 = r9.f27392f     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r4.getClass()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            Yi.p$c r8 = Yi.p.l(r4)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
        La4:
            Yi.p$a r4 = Yi.p.f27288W     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            ej.p r4 = r10.g(r4, r11)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            Yi.p r4 = (Yi.p) r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r9.f27392f = r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            if (r8 == 0) goto Lb9
            r8.h(r4)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            Yi.p r4 = r8.g()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r9.f27392f = r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
        Lb9:
            int r4 = r9.f27389c     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r4 = r4 | r5
            r9.f27389c = r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            goto L21
        Lc0:
            int r4 = r9.f27389c     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r4 = r4 | 2
            r9.f27389c = r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            int r4 = r10.k()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r9.f27391e = r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            goto L21
        Lce:
            int r4 = r9.f27389c     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r4 = r4 | r2
            r9.f27389c = r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            int r4 = r10.k()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            r9.f27390d = r4     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d p109ej.j -> L50
            goto L21
        Ldb:
            ej.j r11 = new ej.j     // Catch: java.lang.Throwable -> L4a
            java.lang.String r10 = r10.getMessage()     // Catch: java.lang.Throwable -> L4a
            r11.<init>(r10)     // Catch: java.lang.Throwable -> L4a
            r11.f57396a = r9     // Catch: java.lang.Throwable -> L4a
            throw r11     // Catch: java.lang.Throwable -> L4a
        Le7:
            r10.f57396a = r9     // Catch: java.lang.Throwable -> L4a
            throw r10     // Catch: java.lang.Throwable -> L4a
        Lea:
            r3.i()     // Catch: java.io.IOException -> Led java.lang.Throwable -> Lf4
        Led:
            ej.c r11 = r1.c()
            r9.f27388b = r11
            goto Lfc
        Lf4:
            r10 = move-exception
            ej.c r11 = r1.c()
            r9.f27388b = r11
            throw r10
        Lfc:
            r9.h()
            throw r10
        L100:
            r3.i()     // Catch: java.io.IOException -> L103 java.lang.Throwable -> L10a
        L103:
            ej.c r10 = r1.c()
            r9.f27388b = r10
            goto L112
        L10a:
            r10 = move-exception
            ej.c r11 = r1.c()
            r9.f27388b = r11
            throw r10
        L112:
            r9.h()
            return
    }

    @Override // p109ej.p
    public final void a(p109ej.e r5) throws java.io.IOException {
            r4 = this;
            r4.getSerializedSize()
            ej.h$d$a r0 = new ej.h$d$a
            r0.<init>(r4)
            int r1 = r4.f27389c
            r2 = 1
            r1 = r1 & r2
            if (r1 != r2) goto L13
            int r1 = r4.f27390d
            r5.m(r2, r1)
        L13:
            int r1 = r4.f27389c
            r2 = 2
            r1 = r1 & r2
            if (r1 != r2) goto L1e
            int r1 = r4.f27391e
            r5.m(r2, r1)
        L1e:
            int r1 = r4.f27389c
            r2 = 4
            r1 = r1 & r2
            if (r1 != r2) goto L2a
            r1 = 3
            Yi.p r3 = r4.f27392f
            r5.o(r1, r3)
        L2a:
            int r1 = r4.f27389c
            r3 = 16
            r1 = r1 & r3
            if (r1 != r3) goto L36
            Yi.p r1 = r4.f27394h
            r5.o(r2, r1)
        L36:
            int r1 = r4.f27389c
            r2 = 8
            r1 = r1 & r2
            if (r1 != r2) goto L43
            r1 = 5
            int r2 = r4.f27393g
            r5.m(r1, r2)
        L43:
            int r1 = r4.f27389c
            r2 = 32
            r1 = r1 & r2
            if (r1 != r2) goto L50
            r1 = 6
            int r2 = r4.f27395j
            r5.m(r1, r2)
        L50:
            r1 = 200(0xc8, float:2.8E-43)
            r0.a(r1, r5)
            ej.c r4 = r4.f27388b
            r5.r(r4)
            return
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
            r0 = this;
            Yi.t r0 = Yi.t.f27386x
            return r0
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
            r4 = this;
            int r0 = r4.l
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r4.f27389c
            r1 = 1
            r0 = r0 & r1
            if (r0 != r1) goto L13
            int r0 = r4.f27390d
            int r0 = p109ej.e.b(r1, r0)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r4.f27389c
            r2 = 2
            r1 = r1 & r2
            if (r1 != r2) goto L21
            int r1 = r4.f27391e
            int r1 = p109ej.e.b(r2, r1)
            int r0 = r0 + r1
        L21:
            int r1 = r4.f27389c
            r2 = 4
            r1 = r1 & r2
            if (r1 != r2) goto L2f
            r1 = 3
            Yi.p r3 = r4.f27392f
            int r1 = p109ej.e.d(r1, r3)
            int r0 = r0 + r1
        L2f:
            int r1 = r4.f27389c
            r3 = 16
            r1 = r1 & r3
            if (r1 != r3) goto L3d
            Yi.p r1 = r4.f27394h
            int r1 = p109ej.e.d(r2, r1)
            int r0 = r0 + r1
        L3d:
            int r1 = r4.f27389c
            r2 = 8
            r1 = r1 & r2
            if (r1 != r2) goto L4c
            r1 = 5
            int r2 = r4.f27393g
            int r1 = p109ej.e.b(r1, r2)
            int r0 = r0 + r1
        L4c:
            int r1 = r4.f27389c
            r2 = 32
            r1 = r1 & r2
            if (r1 != r2) goto L5b
            r1 = 6
            int r2 = r4.f27395j
            int r1 = p109ej.e.b(r1, r2)
            int r0 = r0 + r1
        L5b:
            int r1 = r4.e()
            int r1 = r1 + r0
            ej.c r0 = r4.f27388b
            int r0 = r0.size()
            int r0 = r0 + r1
            r4.l = r0
            return r0
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
            r5 = this;
            byte r0 = r5.f27396k
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            r2 = 0
            if (r0 != 0) goto La
            return r2
        La:
            int r0 = r5.f27389c
            r3 = r0 & 2
            r4 = 2
            if (r3 != r4) goto L3e
            r3 = 4
            r0 = r0 & r3
            if (r0 != r3) goto L20
            Yi.p r0 = r5.f27392f
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L20
            r5.f27396k = r2
            return r2
        L20:
            int r0 = r5.f27389c
            r3 = 16
            r0 = r0 & r3
            if (r0 != r3) goto L32
            Yi.p r0 = r5.f27394h
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L32
            r5.f27396k = r2
            return r2
        L32:
            boolean r0 = r5.d()
            if (r0 != 0) goto L3b
            r5.f27396k = r2
            return r2
        L3b:
            r5.f27396k = r1
            return r1
        L3e:
            r5.f27396k = r2
            return r2
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
            r0 = this;
            Yi.t$b r0 = new Yi.t$b
            r0.<init>()
            return r0
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
            r1 = this;
            Yi.t$b r0 = new Yi.t$b
            r0.<init>()
            r0.h(r1)
            return r0
    }
}
