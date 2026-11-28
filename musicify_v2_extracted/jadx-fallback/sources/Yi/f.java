package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends ej.h.d<Yi.f> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Yi.f f27131g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Yi.f.a f27132h = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f27136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27137f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<Yi.f> {
        @Override // p109ej.r
        public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                r0 = this;
                Yi.f r0 = new Yi.f
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<Yi.f, Yi.f.b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27139e;

        @Override // p109ej.a.AbstractC0676a
        public final /* bridge */ /* synthetic */ p109ej.a.AbstractC0676a b(p109ej.d r1, p109ej.f r2) throws java.io.IOException {
                r0 = this;
                r0.h(r1, r2)
                return r0
        }

        @Override // ej.p.a
        public final p109ej.p build() {
                r3 = this;
                Yi.f r0 = new Yi.f
                r0.<init>(r3)
                int r1 = r3.f27138d
                r2 = 1
                r1 = r1 & r2
                if (r1 != r2) goto Lc
                goto Ld
            Lc:
                r2 = 0
            Ld:
                int r3 = r3.f27139e
                r0.f27135d = r3
                r0.f27134c = r2
                boolean r3 = r0.isInitialized()
                if (r3 == 0) goto L1a
                return r0
            L1a:
                ej.v r3 = new ej.v
                r3.<init>()
                throw r3
        }

        @Override // ej.h.b
        public final ej.h.b c() {
                r4 = this;
                Yi.f$b r0 = new Yi.f$b
                r0.<init>()
                Yi.f r1 = new Yi.f
                r1.<init>(r4)
                int r2 = r4.f27138d
                r3 = 1
                r2 = r2 & r3
                if (r2 != r3) goto L11
                goto L12
            L11:
                r3 = 0
            L12:
                int r4 = r4.f27139e
                r1.f27135d = r4
                r1.f27134c = r3
                r0.g(r1)
                return r0
        }

        @Override // ej.h.b
        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r4 = this;
                Yi.f$b r0 = new Yi.f$b
                r0.<init>()
                Yi.f r1 = new Yi.f
                r1.<init>(r4)
                int r2 = r4.f27138d
                r3 = 1
                r2 = r2 & r3
                if (r2 != r3) goto L11
                goto L12
            L11:
                r3 = 0
            L12:
                int r4 = r4.f27139e
                r1.f27135d = r4
                r1.f27134c = r3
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
                Yi.f r1 = (Yi.f) r1
                r0.g(r1)
                return r0
        }

        public final void g(Yi.f r4) {
                r3 = this;
                Yi.f r0 = Yi.f.f27131g
                if (r4 != r0) goto L5
                return
            L5:
                int r0 = r4.f27134c
                r1 = 1
                r0 = r0 & r1
                if (r0 != r1) goto L14
                int r0 = r4.f27135d
                int r2 = r3.f27138d
                r1 = r1 | r2
                r3.f27138d = r1
                r3.f27139e = r0
            L14:
                r3.f(r4)
                ej.c r0 = r3.f57381a
                ej.c r4 = r4.f27133b
                ej.c r4 = r0.e(r4)
                r3.f57381a = r4
                return
        }

        public final void h(p109ej.d r3, p109ej.f r4) throws java.io.IOException {
                r2 = this;
                r0 = 0
                Yi.f$a r1 = Yi.f.f27132h     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                Yi.f r1 = new Yi.f     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r2.g(r1)
                return
            Lf:
                r3 = move-exception
                goto L19
            L11:
                r3 = move-exception
                ej.p r4 = r3.f57396a     // Catch: java.lang.Throwable -> Lf
                Yi.f r4 = (Yi.f) r4     // Catch: java.lang.Throwable -> Lf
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
            Yi.f$a r0 = new Yi.f$a
            r0.<init>()
            Yi.f.f27132h = r0
            Yi.f r0 = new Yi.f
            r1 = 0
            r0.<init>(r1)
            Yi.f.f27131g = r0
            r0.f27135d = r1
            return
    }

    public f() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public f(int r1) {
            r0 = this;
            r0.<init>()
            r1 = -1
            r0.f27136e = r1
            r0.f27137f = r1
            ej.o r1 = p109ej.c.f57350a
            r0.f27133b = r1
            return
    }

    public f(Yi.f.b r2) {
            r1 = this;
            r1.<init>(r2)
            r0 = -1
            r1.f27136e = r0
            r1.f27137f = r0
            ej.c r2 = r2.f57381a
            r1.f27133b = r2
            return
    }

    public f(p109ej.d r7, p109ej.f r8) throws p109ej.j {
            r6 = this;
            r6.<init>()
            r0 = -1
            r6.f27136e = r0
            r6.f27137f = r0
            r0 = 0
            r6.f27135d = r0
            ej.c$b r1 = new ej.c$b
            r1.<init>()
            r2 = 1
            ej.e r3 = p109ej.e.j(r1, r2)
        L15:
            if (r0 != 0) goto L60
            int r4 = r7.n()     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b p109ej.j -> L2d
            if (r4 == 0) goto L27
            r5 = 8
            if (r4 == r5) goto L2f
            boolean r4 = r6.i(r7, r3, r8, r4)     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b p109ej.j -> L2d
            if (r4 != 0) goto L15
        L27:
            r0 = r2
            goto L15
        L29:
            r7 = move-exception
            goto L4a
        L2b:
            r7 = move-exception
            goto L3b
        L2d:
            r7 = move-exception
            goto L47
        L2f:
            int r4 = r6.f27134c     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b p109ej.j -> L2d
            r4 = r4 | r2
            r6.f27134c = r4     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b p109ej.j -> L2d
            int r4 = r7.k()     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b p109ej.j -> L2d
            r6.f27135d = r4     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b p109ej.j -> L2d
            goto L15
        L3b:
            ej.j r8 = new ej.j     // Catch: java.lang.Throwable -> L29
            java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> L29
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L29
            r8.f57396a = r6     // Catch: java.lang.Throwable -> L29
            throw r8     // Catch: java.lang.Throwable -> L29
        L47:
            r7.f57396a = r6     // Catch: java.lang.Throwable -> L29
            throw r7     // Catch: java.lang.Throwable -> L29
        L4a:
            r3.i()     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L54
        L4d:
            ej.c r8 = r1.c()
            r6.f27133b = r8
            goto L5c
        L54:
            r7 = move-exception
            ej.c r8 = r1.c()
            r6.f27133b = r8
            throw r7
        L5c:
            r6.h()
            throw r7
        L60:
            r3.i()     // Catch: java.io.IOException -> L63 java.lang.Throwable -> L6a
        L63:
            ej.c r7 = r1.c()
            r6.f27133b = r7
            goto L72
        L6a:
            r7 = move-exception
            ej.c r8 = r1.c()
            r6.f27133b = r8
            throw r7
        L72:
            r6.h()
            return
    }

    @Override // p109ej.p
    public final void a(p109ej.e r4) throws java.io.IOException {
            r3 = this;
            r3.getSerializedSize()
            ej.h$d$a r0 = new ej.h$d$a
            r0.<init>(r3)
            int r1 = r3.f27134c
            r2 = 1
            r1 = r1 & r2
            if (r1 != r2) goto L13
            int r1 = r3.f27135d
            r4.m(r2, r1)
        L13:
            r1 = 200(0xc8, float:2.8E-43)
            r0.a(r1, r4)
            ej.c r3 = r3.f27133b
            r4.r(r3)
            return
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
            r0 = this;
            Yi.f r0 = Yi.f.f27131g
            return r0
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
            r2 = this;
            int r0 = r2.f27137f
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r2.f27134c
            r1 = 1
            r0 = r0 & r1
            if (r0 != r1) goto L13
            int r0 = r2.f27135d
            int r0 = p109ej.e.b(r1, r0)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r2.e()
            int r1 = r1 + r0
            ej.c r0 = r2.f27133b
            int r0 = r0.size()
            int r0 = r0 + r1
            r2.f27137f = r0
            return r0
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
            r3 = this;
            byte r0 = r3.f27136e
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            r2 = 0
            if (r0 != 0) goto La
            return r2
        La:
            boolean r0 = r3.d()
            if (r0 != 0) goto L13
            r3.f27136e = r2
            return r2
        L13:
            r3.f27136e = r1
            return r1
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
            r0 = this;
            Yi.f$b r0 = new Yi.f$b
            r0.<init>()
            return r0
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
            r1 = this;
            Yi.f$b r0 = new Yi.f$b
            r0.<init>()
            r0.g(r1)
            return r0
    }
}
