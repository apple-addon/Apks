package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends ej.h.d<Yi.k> {
    public static final Yi.k l = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Yi.k.a f27194x = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.List<Yi.h> f27197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.List<Yi.m> f27198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.List<Yi.q> f27199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Yi.s f27200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Yi.v f27201h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f27202j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f27203k;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<Yi.k> {
        @Override // p109ej.r
        public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                r0 = this;
                Yi.k r0 = new Yi.k
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<Yi.k, Yi.k.b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27204d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.util.List<Yi.h> f27205e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.util.List<Yi.m> f27206f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.util.List<Yi.q> f27207g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Yi.s f27208h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Yi.v f27209j;

        public b() {
                r1 = this;
                r1.<init>()
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.f27205e = r0
                r1.f27206f = r0
                r1.f27207g = r0
                Yi.s r0 = Yi.s.f27375g
                r1.f27208h = r0
                Yi.v r0 = Yi.v.f27422e
                r1.f27209j = r0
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
                Yi.k r1 = r1.g()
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
                Yi.k$b r0 = new Yi.k$b
                r0.<init>()
                Yi.k r1 = r1.g()
                r0.h(r1)
                return r0
        }

        @Override // ej.h.b
        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r1 = this;
                Yi.k$b r0 = new Yi.k$b
                r0.<init>()
                Yi.k r1 = r1.g()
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
                Yi.k r1 = (Yi.k) r1
                r0.h(r1)
                return r0
        }

        public final Yi.k g() {
                r5 = this;
                Yi.k r0 = new Yi.k
                r0.<init>(r5)
                int r1 = r5.f27204d
                r2 = r1 & 1
                r3 = 1
                if (r2 != r3) goto L1a
                java.util.List<Yi.h> r2 = r5.f27205e
                java.util.List r2 = java.util.Collections.unmodifiableList(r2)
                r5.f27205e = r2
                int r2 = r5.f27204d
                r2 = r2 & (-2)
                r5.f27204d = r2
            L1a:
                java.util.List<Yi.h> r2 = r5.f27205e
                r0.f27197d = r2
                int r2 = r5.f27204d
                r4 = 2
                r2 = r2 & r4
                if (r2 != r4) goto L32
                java.util.List<Yi.m> r2 = r5.f27206f
                java.util.List r2 = java.util.Collections.unmodifiableList(r2)
                r5.f27206f = r2
                int r2 = r5.f27204d
                r2 = r2 & (-3)
                r5.f27204d = r2
            L32:
                java.util.List<Yi.m> r2 = r5.f27206f
                r0.f27198e = r2
                int r2 = r5.f27204d
                r4 = 4
                r2 = r2 & r4
                if (r2 != r4) goto L4a
                java.util.List<Yi.q> r2 = r5.f27207g
                java.util.List r2 = java.util.Collections.unmodifiableList(r2)
                r5.f27207g = r2
                int r2 = r5.f27204d
                r2 = r2 & (-5)
                r5.f27204d = r2
            L4a:
                java.util.List<Yi.q> r2 = r5.f27207g
                r0.f27199f = r2
                r2 = r1 & 8
                r4 = 8
                if (r2 != r4) goto L55
                goto L56
            L55:
                r3 = 0
            L56:
                Yi.s r2 = r5.f27208h
                r0.f27200g = r2
                r2 = 16
                r1 = r1 & r2
                if (r1 != r2) goto L61
                r3 = r3 | 2
            L61:
                Yi.v r5 = r5.f27209j
                r0.f27201h = r5
                r0.f27196c = r3
                return r0
        }

        public final void h(Yi.k r6) {
                r5 = this;
                Yi.k r0 = Yi.k.l
                if (r6 != r0) goto L5
                return
            L5:
                java.util.List<Yi.h> r0 = r6.f27197d
                boolean r0 = r0.isEmpty()
                r1 = 1
                if (r0 != 0) goto L3b
                java.util.List<Yi.h> r0 = r5.f27205e
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L21
                java.util.List<Yi.h> r0 = r6.f27197d
                r5.f27205e = r0
                int r0 = r5.f27204d
                r0 = r0 & (-2)
                r5.f27204d = r0
                goto L3b
            L21:
                int r0 = r5.f27204d
                r0 = r0 & r1
                if (r0 == r1) goto L34
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<Yi.h> r2 = r5.f27205e
                r0.<init>(r2)
                r5.f27205e = r0
                int r0 = r5.f27204d
                r0 = r0 | r1
                r5.f27204d = r0
            L34:
                java.util.List<Yi.h> r0 = r5.f27205e
                java.util.List<Yi.h> r2 = r6.f27197d
                r0.addAll(r2)
            L3b:
                java.util.List<Yi.m> r0 = r6.f27198e
                boolean r0 = r0.isEmpty()
                r2 = 2
                if (r0 != 0) goto L71
                java.util.List<Yi.m> r0 = r5.f27206f
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L57
                java.util.List<Yi.m> r0 = r6.f27198e
                r5.f27206f = r0
                int r0 = r5.f27204d
                r0 = r0 & (-3)
                r5.f27204d = r0
                goto L71
            L57:
                int r0 = r5.f27204d
                r0 = r0 & r2
                if (r0 == r2) goto L6a
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<Yi.m> r3 = r5.f27206f
                r0.<init>(r3)
                r5.f27206f = r0
                int r0 = r5.f27204d
                r0 = r0 | r2
                r5.f27204d = r0
            L6a:
                java.util.List<Yi.m> r0 = r5.f27206f
                java.util.List<Yi.m> r3 = r6.f27198e
                r0.addAll(r3)
            L71:
                java.util.List<Yi.q> r0 = r6.f27199f
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto La7
                java.util.List<Yi.q> r0 = r5.f27207g
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L8c
                java.util.List<Yi.q> r0 = r6.f27199f
                r5.f27207g = r0
                int r0 = r5.f27204d
                r0 = r0 & (-5)
                r5.f27204d = r0
                goto La7
            L8c:
                int r0 = r5.f27204d
                r3 = 4
                r0 = r0 & r3
                if (r0 == r3) goto La0
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<Yi.q> r4 = r5.f27207g
                r0.<init>(r4)
                r5.f27207g = r0
                int r0 = r5.f27204d
                r0 = r0 | r3
                r5.f27204d = r0
            La0:
                java.util.List<Yi.q> r0 = r5.f27207g
                java.util.List<Yi.q> r3 = r6.f27199f
                r0.addAll(r3)
            La7:
                int r0 = r6.f27196c
                r0 = r0 & r1
                if (r0 != r1) goto Ld0
                Yi.s r0 = r6.f27200g
                int r1 = r5.f27204d
                r3 = 8
                r1 = r1 & r3
                if (r1 != r3) goto Lc9
                Yi.s r1 = r5.f27208h
                Yi.s r4 = Yi.s.f27375g
                if (r1 == r4) goto Lc9
                Yi.s$b r1 = Yi.s.d(r1)
                r1.g(r0)
                Yi.s r0 = r1.f()
                r5.f27208h = r0
                goto Lcb
            Lc9:
                r5.f27208h = r0
            Lcb:
                int r0 = r5.f27204d
                r0 = r0 | r3
                r5.f27204d = r0
            Ld0:
                int r0 = r6.f27196c
                r0 = r0 & r2
                if (r0 != r2) goto Lfd
                Yi.v r0 = r6.f27201h
                int r1 = r5.f27204d
                r2 = 16
                r1 = r1 & r2
                if (r1 != r2) goto Lf6
                Yi.v r1 = r5.f27209j
                Yi.v r3 = Yi.v.f27422e
                if (r1 == r3) goto Lf6
                Yi.v$b r3 = new Yi.v$b
                r3.<init>()
                r3.g(r1)
                r3.g(r0)
                Yi.v r0 = r3.f()
                r5.f27209j = r0
                goto Lf8
            Lf6:
                r5.f27209j = r0
            Lf8:
                int r0 = r5.f27204d
                r0 = r0 | r2
                r5.f27204d = r0
            Lfd:
                r5.f(r6)
                ej.c r0 = r5.f57381a
                ej.c r6 = r6.f27195b
                ej.c r6 = r0.e(r6)
                r5.f57381a = r6
                return
        }

        public final void i(p109ej.d r3, p109ej.f r4) throws java.io.IOException {
                r2 = this;
                r0 = 0
                Yi.k$a r1 = Yi.k.f27194x     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                Yi.k r1 = new Yi.k     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r2.h(r1)
                return
            Lf:
                r3 = move-exception
                goto L19
            L11:
                r3 = move-exception
                ej.p r4 = r3.f57396a     // Catch: java.lang.Throwable -> Lf
                Yi.k r4 = (Yi.k) r4     // Catch: java.lang.Throwable -> Lf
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
            Yi.k$a r0 = new Yi.k$a
            r0.<init>()
            Yi.k.f27194x = r0
            Yi.k r0 = new Yi.k
            r1 = 0
            r0.<init>(r1)
            Yi.k.l = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.f27197d = r1
            r0.f27198e = r1
            r0.f27199f = r1
            Yi.s r1 = Yi.s.f27375g
            r0.f27200g = r1
            Yi.v r1 = Yi.v.f27422e
            r0.f27201h = r1
            return
    }

    public k() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public k(int r1) {
            r0 = this;
            r0.<init>()
            r1 = -1
            r0.f27202j = r1
            r0.f27203k = r1
            ej.o r1 = p109ej.c.f57350a
            r0.f27195b = r1
            return
    }

    public k(Yi.k.b r2) {
            r1 = this;
            r1.<init>(r2)
            r0 = -1
            r1.f27202j = r0
            r1.f27203k = r0
            ej.c r2 = r2.f57381a
            r1.f27195b = r2
            return
    }

    public k(p109ej.d r11, p109ej.f r12) throws p109ej.j {
            r10 = this;
            r10.<init>()
            r0 = -1
            r10.f27202j = r0
            r10.f27203k = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r10.f27197d = r0
            r10.f27198e = r0
            r10.f27199f = r0
            Yi.s r0 = Yi.s.f27375g
            r10.f27200g = r0
            Yi.v r0 = Yi.v.f27422e
            r10.f27201h = r0
            ej.c$b r0 = new ej.c$b
            r0.<init>()
            r1 = 1
            ej.e r2 = p109ej.e.j(r0, r1)
            r3 = 0
            r4 = r3
        L24:
            r5 = 4
            r6 = 2
            if (r3 != 0) goto L142
            int r7 = r11.n()     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            if (r7 == 0) goto L49
            r8 = 26
            if (r7 == r8) goto Ldf
            r8 = 34
            if (r7 == r8) goto Lc5
            r8 = 42
            if (r7 == r8) goto Lab
            r8 = 242(0xf2, float:3.39E-43)
            r9 = 0
            if (r7 == r8) goto L81
            r8 = 258(0x102, float:3.62E-43)
            if (r7 == r8) goto L54
            boolean r5 = r10.i(r11, r2, r12, r7)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            if (r5 != 0) goto L24
        L49:
            r3 = r1
            goto L24
        L4b:
            r11 = move-exception
            goto L108
        L4e:
            r11 = move-exception
            goto Lf9
        L51:
            r11 = move-exception
            goto L105
        L54:
            int r7 = r10.f27196c     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r7 = r7 & r6
            if (r7 != r6) goto L66
            Yi.v r7 = r10.f27201h     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r7.getClass()     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            Yi.v$b r9 = new Yi.v$b     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r9.<init>()     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r9.g(r7)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
        L66:
            Yi.v$a r7 = Yi.v.f27423f     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            ej.p r7 = r11.g(r7, r12)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            Yi.v r7 = (Yi.v) r7     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r10.f27201h = r7     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            if (r9 == 0) goto L7b
            r9.g(r7)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            Yi.v r7 = r9.f()     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r10.f27201h = r7     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
        L7b:
            int r7 = r10.f27196c     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r7 = r7 | r6
            r10.f27196c = r7     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            goto L24
        L81:
            int r7 = r10.f27196c     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r7 = r7 & r1
            if (r7 != r1) goto L8f
            Yi.s r7 = r10.f27200g     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r7.getClass()     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            Yi.s$b r9 = Yi.s.d(r7)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
        L8f:
            Yi.s$a r7 = Yi.s.f27376h     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            ej.p r7 = r11.g(r7, r12)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            Yi.s r7 = (Yi.s) r7     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r10.f27200g = r7     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            if (r9 == 0) goto La4
            r9.g(r7)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            Yi.s r7 = r9.f()     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r10.f27200g = r7     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
        La4:
            int r7 = r10.f27196c     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r7 = r7 | r1
            r10.f27196c = r7     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            goto L24
        Lab:
            r7 = r4 & 4
            if (r7 == r5) goto Lb8
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r7.<init>()     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r10.f27199f = r7     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r4 = r4 | 4
        Lb8:
            java.util.List<Yi.q> r7 = r10.f27199f     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            Yi.q$a r8 = Yi.q.f27334M     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            ej.p r8 = r11.g(r8, r12)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r7.add(r8)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            goto L24
        Lc5:
            r7 = r4 & 2
            if (r7 == r6) goto Ld2
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r7.<init>()     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r10.f27198e = r7     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r4 = r4 | 2
        Ld2:
            java.util.List<Yi.m> r7 = r10.f27198e     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            Yi.m$a r8 = Yi.m.f27225X     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            ej.p r8 = r11.g(r8, r12)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r7.add(r8)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            goto L24
        Ldf:
            r7 = r4 & 1
            if (r7 == r1) goto Lec
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r7.<init>()     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r10.f27197d = r7     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r4 = r4 | 1
        Lec:
            java.util.List<Yi.h> r7 = r10.f27197d     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            Yi.h$a r8 = Yi.h.f27161X     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            ej.p r8 = r11.g(r8, r12)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            r7.add(r8)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L4e p109ej.j -> L51
            goto L24
        Lf9:
            ej.j r12 = new ej.j     // Catch: java.lang.Throwable -> L4b
            java.lang.String r11 = r11.getMessage()     // Catch: java.lang.Throwable -> L4b
            r12.<init>(r11)     // Catch: java.lang.Throwable -> L4b
            r12.f57396a = r10     // Catch: java.lang.Throwable -> L4b
            throw r12     // Catch: java.lang.Throwable -> L4b
        L105:
            r11.f57396a = r10     // Catch: java.lang.Throwable -> L4b
            throw r11     // Catch: java.lang.Throwable -> L4b
        L108:
            r12 = r4 & 1
            if (r12 != r1) goto L114
            java.util.List<Yi.h> r12 = r10.f27197d
            java.util.List r12 = java.util.Collections.unmodifiableList(r12)
            r10.f27197d = r12
        L114:
            r12 = r4 & 2
            if (r12 != r6) goto L120
            java.util.List<Yi.m> r12 = r10.f27198e
            java.util.List r12 = java.util.Collections.unmodifiableList(r12)
            r10.f27198e = r12
        L120:
            r12 = r4 & 4
            if (r12 != r5) goto L12c
            java.util.List<Yi.q> r12 = r10.f27199f
            java.util.List r12 = java.util.Collections.unmodifiableList(r12)
            r10.f27199f = r12
        L12c:
            r2.i()     // Catch: java.io.IOException -> L12f java.lang.Throwable -> L136
        L12f:
            ej.c r12 = r0.c()
            r10.f27195b = r12
            goto L13e
        L136:
            r11 = move-exception
            ej.c r12 = r0.c()
            r10.f27195b = r12
            throw r11
        L13e:
            r10.h()
            throw r11
        L142:
            r11 = r4 & 1
            if (r11 != r1) goto L14e
            java.util.List<Yi.h> r11 = r10.f27197d
            java.util.List r11 = java.util.Collections.unmodifiableList(r11)
            r10.f27197d = r11
        L14e:
            r11 = r4 & 2
            if (r11 != r6) goto L15a
            java.util.List<Yi.m> r11 = r10.f27198e
            java.util.List r11 = java.util.Collections.unmodifiableList(r11)
            r10.f27198e = r11
        L15a:
            r11 = r4 & 4
            if (r11 != r5) goto L166
            java.util.List<Yi.q> r11 = r10.f27199f
            java.util.List r11 = java.util.Collections.unmodifiableList(r11)
            r10.f27199f = r11
        L166:
            r2.i()     // Catch: java.io.IOException -> L169 java.lang.Throwable -> L170
        L169:
            ej.c r11 = r0.c()
            r10.f27195b = r11
            goto L178
        L170:
            r11 = move-exception
            ej.c r12 = r0.c()
            r10.f27195b = r12
            throw r11
        L178:
            r10.h()
            return
    }

    @Override // p109ej.p
    public final void a(p109ej.e r6) throws java.io.IOException {
            r5 = this;
            r5.getSerializedSize()
            ej.h$d$a r0 = new ej.h$d$a
            r0.<init>(r5)
            r1 = 0
            r2 = r1
        La:
            java.util.List<Yi.h> r3 = r5.f27197d
            int r3 = r3.size()
            if (r2 >= r3) goto L21
            java.util.List<Yi.h> r3 = r5.f27197d
            java.lang.Object r3 = r3.get(r2)
            ej.p r3 = (p109ej.p) r3
            r4 = 3
            r6.o(r4, r3)
            int r2 = r2 + 1
            goto La
        L21:
            r2 = r1
        L22:
            java.util.List<Yi.m> r3 = r5.f27198e
            int r3 = r3.size()
            if (r2 >= r3) goto L39
            java.util.List<Yi.m> r3 = r5.f27198e
            java.lang.Object r3 = r3.get(r2)
            ej.p r3 = (p109ej.p) r3
            r4 = 4
            r6.o(r4, r3)
            int r2 = r2 + 1
            goto L22
        L39:
            java.util.List<Yi.q> r2 = r5.f27199f
            int r2 = r2.size()
            if (r1 >= r2) goto L50
            java.util.List<Yi.q> r2 = r5.f27199f
            java.lang.Object r2 = r2.get(r1)
            ej.p r2 = (p109ej.p) r2
            r3 = 5
            r6.o(r3, r2)
            int r1 = r1 + 1
            goto L39
        L50:
            int r1 = r5.f27196c
            r2 = 1
            r1 = r1 & r2
            if (r1 != r2) goto L5d
            r1 = 30
            Yi.s r2 = r5.f27200g
            r6.o(r1, r2)
        L5d:
            int r1 = r5.f27196c
            r2 = 2
            r1 = r1 & r2
            if (r1 != r2) goto L6a
            r1 = 32
            Yi.v r2 = r5.f27201h
            r6.o(r1, r2)
        L6a:
            r1 = 200(0xc8, float:2.8E-43)
            r0.a(r1, r6)
            ej.c r5 = r5.f27195b
            r6.r(r5)
            return
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
            r0 = this;
            Yi.k r0 = Yi.k.l
            return r0
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
            r5 = this;
            int r0 = r5.f27203k
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            r0 = 0
            r1 = r0
            r2 = r1
        L9:
            java.util.List<Yi.h> r3 = r5.f27197d
            int r3 = r3.size()
            if (r1 >= r3) goto L22
            java.util.List<Yi.h> r3 = r5.f27197d
            java.lang.Object r3 = r3.get(r1)
            ej.p r3 = (p109ej.p) r3
            r4 = 3
            int r3 = p109ej.e.d(r4, r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L9
        L22:
            r1 = r0
        L23:
            java.util.List<Yi.m> r3 = r5.f27198e
            int r3 = r3.size()
            if (r1 >= r3) goto L3c
            java.util.List<Yi.m> r3 = r5.f27198e
            java.lang.Object r3 = r3.get(r1)
            ej.p r3 = (p109ej.p) r3
            r4 = 4
            int r3 = p109ej.e.d(r4, r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L23
        L3c:
            java.util.List<Yi.q> r1 = r5.f27199f
            int r1 = r1.size()
            if (r0 >= r1) goto L55
            java.util.List<Yi.q> r1 = r5.f27199f
            java.lang.Object r1 = r1.get(r0)
            ej.p r1 = (p109ej.p) r1
            r3 = 5
            int r1 = p109ej.e.d(r3, r1)
            int r2 = r2 + r1
            int r0 = r0 + 1
            goto L3c
        L55:
            int r0 = r5.f27196c
            r1 = 1
            r0 = r0 & r1
            if (r0 != r1) goto L64
            r0 = 30
            Yi.s r1 = r5.f27200g
            int r0 = p109ej.e.d(r0, r1)
            int r2 = r2 + r0
        L64:
            int r0 = r5.f27196c
            r1 = 2
            r0 = r0 & r1
            if (r0 != r1) goto L73
            r0 = 32
            Yi.v r1 = r5.f27201h
            int r0 = p109ej.e.d(r0, r1)
            int r2 = r2 + r0
        L73:
            int r0 = r5.e()
            int r0 = r0 + r2
            ej.c r1 = r5.f27195b
            int r1 = r1.size()
            int r1 = r1 + r0
            r5.f27203k = r1
            return r1
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
            r4 = this;
            byte r0 = r4.f27202j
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
            java.util.List<Yi.h> r3 = r4.f27197d
            int r3 = r3.size()
            if (r0 >= r3) goto L27
            java.util.List<Yi.h> r3 = r4.f27197d
            java.lang.Object r3 = r3.get(r0)
            Yi.h r3 = (Yi.h) r3
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L24
            r4.f27202j = r2
            return r2
        L24:
            int r0 = r0 + 1
            goto Lb
        L27:
            r0 = r2
        L28:
            java.util.List<Yi.m> r3 = r4.f27198e
            int r3 = r3.size()
            if (r0 >= r3) goto L44
            java.util.List<Yi.m> r3 = r4.f27198e
            java.lang.Object r3 = r3.get(r0)
            Yi.m r3 = (Yi.m) r3
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L41
            r4.f27202j = r2
            return r2
        L41:
            int r0 = r0 + 1
            goto L28
        L44:
            r0 = r2
        L45:
            java.util.List<Yi.q> r3 = r4.f27199f
            int r3 = r3.size()
            if (r0 >= r3) goto L61
            java.util.List<Yi.q> r3 = r4.f27199f
            java.lang.Object r3 = r3.get(r0)
            Yi.q r3 = (Yi.q) r3
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L5e
            r4.f27202j = r2
            return r2
        L5e:
            int r0 = r0 + 1
            goto L45
        L61:
            int r0 = r4.f27196c
            r0 = r0 & r1
            if (r0 != r1) goto L71
            Yi.s r0 = r4.f27200g
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L71
            r4.f27202j = r2
            return r2
        L71:
            boolean r0 = r4.d()
            if (r0 != 0) goto L7a
            r4.f27202j = r2
            return r2
        L7a:
            r4.f27202j = r1
            return r1
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
            r0 = this;
            Yi.k$b r0 = new Yi.k$b
            r0.<init>()
            return r0
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
            r1 = this;
            Yi.k$b r0 = new Yi.k$b
            r0.<init>()
            r0.h(r1)
            return r0
    }
}
