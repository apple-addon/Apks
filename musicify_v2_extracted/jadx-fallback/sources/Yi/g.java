package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends p109ej.h implements p109ej.q {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Yi.g f27140x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Yi.g.a f27141y = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.c f27142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Yi.g.c f27146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Yi.p f27147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.util.List<Yi.g> f27149h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.util.List<Yi.g> f27150j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte f27151k;
    public int l;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<Yi.g> {
        @Override // p109ej.r
        public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                r0 = this;
                Yi.g r0 = new Yi.g
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.b<Yi.g, Yi.g.b> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27153c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27154d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Yi.g.c f27155e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Yi.p f27156f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f27157g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.util.List<Yi.g> f27158h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public java.util.List<Yi.g> f27159j;

        public b() {
                r1 = this;
                r1.<init>()
                Yi.g$c r0 = Yi.g.c.TRUE
                r1.f27155e = r0
                Yi.p r0 = Yi.p.f27287V
                r1.f27156f = r0
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.f27158h = r0
                r1.f27159j = r0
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
                Yi.g r1 = r1.f()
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
                Yi.g$b r0 = new Yi.g$b
                r0.<init>()
                Yi.g r1 = r1.f()
                r0.g(r1)
                return r0
        }

        @Override // ej.h.b
        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r1 = this;
                Yi.g$b r0 = new Yi.g$b
                r0.<init>()
                Yi.g r1 = r1.f()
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
                Yi.g r1 = (Yi.g) r1
                r0.g(r1)
                return r0
        }

        public final Yi.g f() {
                r5 = this;
                Yi.g r0 = new Yi.g
                r0.<init>(r5)
                int r1 = r5.f27152b
                r2 = r1 & 1
                r3 = 1
                if (r2 != r3) goto Ld
                goto Le
            Ld:
                r3 = 0
            Le:
                int r2 = r5.f27153c
                r0.f27144c = r2
                r2 = r1 & 2
                r4 = 2
                if (r2 != r4) goto L19
                r3 = r3 | 2
            L19:
                int r2 = r5.f27154d
                r0.f27145d = r2
                r2 = r1 & 4
                r4 = 4
                if (r2 != r4) goto L24
                r3 = r3 | 4
            L24:
                Yi.g$c r2 = r5.f27155e
                r0.f27146e = r2
                r2 = r1 & 8
                r4 = 8
                if (r2 != r4) goto L30
                r3 = r3 | 8
            L30:
                Yi.p r2 = r5.f27156f
                r0.f27147f = r2
                r2 = r1 & 16
                r4 = 16
                if (r2 != r4) goto L3c
                r3 = r3 | 16
            L3c:
                int r2 = r5.f27157g
                r0.f27148g = r2
                r2 = 32
                r1 = r1 & r2
                if (r1 != r2) goto L53
                java.util.List<Yi.g> r1 = r5.f27158h
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                r5.f27158h = r1
                int r1 = r5.f27152b
                r1 = r1 & (-33)
                r5.f27152b = r1
            L53:
                java.util.List<Yi.g> r1 = r5.f27158h
                r0.f27149h = r1
                int r1 = r5.f27152b
                r2 = 64
                r1 = r1 & r2
                if (r1 != r2) goto L6c
                java.util.List<Yi.g> r1 = r5.f27159j
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                r5.f27159j = r1
                int r1 = r5.f27152b
                r1 = r1 & (-65)
                r5.f27152b = r1
            L6c:
                java.util.List<Yi.g> r5 = r5.f27159j
                r0.f27150j = r5
                r0.f27143b = r3
                return r0
        }

        public final void g(Yi.g r5) {
                r4 = this;
                Yi.g r0 = Yi.g.f27140x
                if (r5 != r0) goto L5
                return
            L5:
                int r0 = r5.f27143b
                r1 = r0 & 1
                r2 = 1
                if (r1 != r2) goto L15
                int r1 = r5.f27144c
                int r3 = r4.f27152b
                r2 = r2 | r3
                r4.f27152b = r2
                r4.f27153c = r1
            L15:
                r1 = r0 & 2
                r2 = 2
                if (r1 != r2) goto L23
                int r1 = r5.f27145d
                int r3 = r4.f27152b
                r2 = r2 | r3
                r4.f27152b = r2
                r4.f27154d = r1
            L23:
                r1 = 4
                r0 = r0 & r1
                if (r0 != r1) goto L33
                Yi.g$c r0 = r5.f27146e
                r0.getClass()
                int r2 = r4.f27152b
                r1 = r1 | r2
                r4.f27152b = r1
                r4.f27155e = r0
            L33:
                int r0 = r5.f27143b
                r1 = 8
                r0 = r0 & r1
                if (r0 != r1) goto L5c
                Yi.p r0 = r5.f27147f
                int r2 = r4.f27152b
                r2 = r2 & r1
                if (r2 != r1) goto L55
                Yi.p r2 = r4.f27156f
                Yi.p r3 = Yi.p.f27287V
                if (r2 == r3) goto L55
                Yi.p$c r2 = Yi.p.l(r2)
                r2.h(r0)
                Yi.p r0 = r2.g()
                r4.f27156f = r0
                goto L57
            L55:
                r4.f27156f = r0
            L57:
                int r0 = r4.f27152b
                r0 = r0 | r1
                r4.f27152b = r0
            L5c:
                int r0 = r5.f27143b
                r1 = 16
                r0 = r0 & r1
                if (r0 != r1) goto L6c
                int r0 = r5.f27148g
                int r2 = r4.f27152b
                r1 = r1 | r2
                r4.f27152b = r1
                r4.f27157g = r0
            L6c:
                java.util.List<Yi.g> r0 = r5.f27149h
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto La3
                java.util.List<Yi.g> r0 = r4.f27158h
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L87
                java.util.List<Yi.g> r0 = r5.f27149h
                r4.f27158h = r0
                int r0 = r4.f27152b
                r0 = r0 & (-33)
                r4.f27152b = r0
                goto La3
            L87:
                int r0 = r4.f27152b
                r1 = 32
                r0 = r0 & r1
                if (r0 == r1) goto L9c
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<Yi.g> r2 = r4.f27158h
                r0.<init>(r2)
                r4.f27158h = r0
                int r0 = r4.f27152b
                r0 = r0 | r1
                r4.f27152b = r0
            L9c:
                java.util.List<Yi.g> r0 = r4.f27158h
                java.util.List<Yi.g> r1 = r5.f27149h
                r0.addAll(r1)
            La3:
                java.util.List<Yi.g> r0 = r5.f27150j
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Lda
                java.util.List<Yi.g> r0 = r4.f27159j
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Lbe
                java.util.List<Yi.g> r0 = r5.f27150j
                r4.f27159j = r0
                int r0 = r4.f27152b
                r0 = r0 & (-65)
                r4.f27152b = r0
                goto Lda
            Lbe:
                int r0 = r4.f27152b
                r1 = 64
                r0 = r0 & r1
                if (r0 == r1) goto Ld3
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<Yi.g> r2 = r4.f27159j
                r0.<init>(r2)
                r4.f27159j = r0
                int r0 = r4.f27152b
                r0 = r0 | r1
                r4.f27152b = r0
            Ld3:
                java.util.List<Yi.g> r0 = r4.f27159j
                java.util.List<Yi.g> r1 = r5.f27150j
                r0.addAll(r1)
            Lda:
                ej.c r0 = r4.f57381a
                ej.c r5 = r5.f27142a
                ej.c r5 = r0.e(r5)
                r4.f57381a = r5
                return
        }

        public final void h(p109ej.d r3, p109ej.f r4) throws java.io.IOException {
                r2 = this;
                r0 = 0
                Yi.g$a r1 = Yi.g.f27141y     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                Yi.g r1 = new Yi.g     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r2.g(r1)
                return
            Lf:
                r3 = move-exception
                goto L19
            L11:
                r3 = move-exception
                ej.p r4 = r3.f57396a     // Catch: java.lang.Throwable -> Lf
                Yi.g r4 = (Yi.g) r4     // Catch: java.lang.Throwable -> Lf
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
    public static final enum c extends java.lang.Enum<Yi.g.c> implements ej.i.a {
        private static final /* synthetic */ Yi.g.c[] $VALUES = null;
        public static final Yi.g.c FALSE = null;
        public static final Yi.g.c NULL = null;
        public static final Yi.g.c TRUE = null;
        private static ej.i.b<Yi.g.c> internalValueMap;
        private final int value;

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements ej.i.b<Yi.g.c> {
        }

        static {
                Yi.g$c r0 = new Yi.g$c
                java.lang.String r1 = "TRUE"
                r2 = 0
                r0.<init>(r1, r2, r2)
                Yi.g.c.TRUE = r0
                Yi.g$c r1 = new Yi.g$c
                java.lang.String r2 = "FALSE"
                r3 = 1
                r1.<init>(r2, r3, r3)
                Yi.g.c.FALSE = r1
                Yi.g$c r2 = new Yi.g$c
                java.lang.String r3 = "NULL"
                r4 = 2
                r2.<init>(r3, r4, r4)
                Yi.g.c.NULL = r2
                Yi.g$c[] r0 = new Yi.g.c[]{r0, r1, r2}
                Yi.g.c.$VALUES = r0
                Yi.g$c$a r0 = new Yi.g$c$a
                r0.<init>()
                Yi.g.c.internalValueMap = r0
                return
        }

        public c(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static Yi.g.c valueOf(java.lang.String r1) {
                java.lang.Class<Yi.g$c> r0 = Yi.g.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Yi.g$c r1 = (Yi.g.c) r1
                return r1
        }

        public static Yi.g.c[] values() {
                Yi.g$c[] r0 = Yi.g.c.$VALUES
                java.lang.Object r0 = r0.clone()
                Yi.g$c[] r0 = (Yi.g.c[]) r0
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
            Yi.g$a r0 = new Yi.g$a
            r0.<init>()
            Yi.g.f27141y = r0
            Yi.g r0 = new Yi.g
            r0.<init>()
            Yi.g.f27140x = r0
            r1 = 0
            r0.f27144c = r1
            r0.f27145d = r1
            Yi.g$c r2 = Yi.g.c.TRUE
            r0.f27146e = r2
            Yi.p r2 = Yi.p.f27287V
            r0.f27147f = r2
            r0.f27148g = r1
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.f27149h = r1
            r0.f27150j = r1
            return
    }

    public g() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f27151k = r0
            r1.l = r0
            ej.o r0 = p109ej.c.f57350a
            r1.f27142a = r0
            return
    }

    public g(Yi.g.b r2) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f27151k = r0
            r1.l = r0
            ej.c r2 = r2.f57381a
            r1.f27142a = r2
            return
    }

    public g(p109ej.d r14, p109ej.f r15) throws p109ej.j {
            r13 = this;
            r13.<init>()
            r0 = -1
            r13.f27151k = r0
            r13.l = r0
            r0 = 0
            r13.f27144c = r0
            r13.f27145d = r0
            Yi.g$c r1 = Yi.g.c.TRUE
            r13.f27146e = r1
            Yi.p r1 = Yi.p.f27287V
            r13.f27147f = r1
            r13.f27148g = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r13.f27149h = r1
            r13.f27150j = r1
            ej.c$b r1 = new ej.c$b
            r1.<init>()
            r2 = 1
            ej.e r3 = p109ej.e.j(r1, r2)
            r4 = r0
        L28:
            r5 = 64
            r6 = 32
            if (r0 != 0) goto L145
            int r7 = r14.n()     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            if (r7 == 0) goto L5a
            r8 = 8
            if (r7 == r8) goto Lfe
            r9 = 2
            r10 = 16
            if (r7 == r10) goto Lf1
            r11 = 24
            r12 = 0
            if (r7 == r11) goto Lca
            r9 = 34
            if (r7 == r9) goto La0
            r8 = 40
            if (r7 == r8) goto L94
            Yi.g$a r8 = Yi.g.f27141y
            r9 = 50
            if (r7 == r9) goto L7d
            r9 = 58
            if (r7 == r9) goto L5c
            boolean r5 = r14.q(r7, r3)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            if (r5 != 0) goto L28
        L5a:
            r0 = r2
            goto L28
        L5c:
            r7 = r4 & 64
            if (r7 == r5) goto L73
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r7.<init>()     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r13.f27150j = r7     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r4 = r4 | 64
            goto L73
        L6a:
            r14 = move-exception
            goto L11a
        L6d:
            r14 = move-exception
            goto L10b
        L70:
            r14 = move-exception
            goto L117
        L73:
            java.util.List<Yi.g> r7 = r13.f27150j     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            ej.p r8 = r14.g(r8, r15)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r7.add(r8)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            goto L28
        L7d:
            r7 = r4 & 32
            if (r7 == r6) goto L8a
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r7.<init>()     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r13.f27149h = r7     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r4 = r4 | 32
        L8a:
            java.util.List<Yi.g> r7 = r13.f27149h     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            ej.p r8 = r14.g(r8, r15)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r7.add(r8)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            goto L28
        L94:
            int r7 = r13.f27143b     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r7 = r7 | r10
            r13.f27143b = r7     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            int r7 = r14.k()     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r13.f27148g = r7     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            goto L28
        La0:
            int r7 = r13.f27143b     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r7 = r7 & r8
            if (r7 != r8) goto Lae
            Yi.p r7 = r13.f27147f     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r7.getClass()     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            Yi.p$c r12 = Yi.p.l(r7)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
        Lae:
            Yi.p$a r7 = Yi.p.f27288W     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            ej.p r7 = r14.g(r7, r15)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            Yi.p r7 = (Yi.p) r7     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r13.f27147f = r7     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            if (r12 == 0) goto Lc3
            r12.h(r7)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            Yi.p r7 = r12.g()     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r13.f27147f = r7     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
        Lc3:
            int r7 = r13.f27143b     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r7 = r7 | r8
            r13.f27143b = r7     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            goto L28
        Lca:
            int r8 = r14.k()     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            if (r8 == 0) goto Ldb
            if (r8 == r2) goto Ld8
            if (r8 == r9) goto Ld5
            goto Ldd
        Ld5:
            Yi.g$c r12 = Yi.g.c.NULL     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            goto Ldd
        Ld8:
            Yi.g$c r12 = Yi.g.c.FALSE     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            goto Ldd
        Ldb:
            Yi.g$c r12 = Yi.g.c.TRUE     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
        Ldd:
            if (r12 != 0) goto Le7
            r3.v(r7)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r3.v(r8)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            goto L28
        Le7:
            int r7 = r13.f27143b     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r7 = r7 | 4
            r13.f27143b = r7     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r13.f27146e = r12     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            goto L28
        Lf1:
            int r7 = r13.f27143b     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r7 = r7 | r9
            r13.f27143b = r7     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            int r7 = r14.k()     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r13.f27145d = r7     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            goto L28
        Lfe:
            int r7 = r13.f27143b     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r7 = r7 | r2
            r13.f27143b = r7     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            int r7 = r14.k()     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            r13.f27144c = r7     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d p109ej.j -> L70
            goto L28
        L10b:
            ej.j r15 = new ej.j     // Catch: java.lang.Throwable -> L6a
            java.lang.String r14 = r14.getMessage()     // Catch: java.lang.Throwable -> L6a
            r15.<init>(r14)     // Catch: java.lang.Throwable -> L6a
            r15.f57396a = r13     // Catch: java.lang.Throwable -> L6a
            throw r15     // Catch: java.lang.Throwable -> L6a
        L117:
            r14.f57396a = r13     // Catch: java.lang.Throwable -> L6a
            throw r14     // Catch: java.lang.Throwable -> L6a
        L11a:
            r15 = r4 & 32
            if (r15 != r6) goto L126
            java.util.List<Yi.g> r15 = r13.f27149h
            java.util.List r15 = java.util.Collections.unmodifiableList(r15)
            r13.f27149h = r15
        L126:
            r15 = r4 & 64
            if (r15 != r5) goto L132
            java.util.List<Yi.g> r15 = r13.f27150j
            java.util.List r15 = java.util.Collections.unmodifiableList(r15)
            r13.f27150j = r15
        L132:
            r3.i()     // Catch: java.io.IOException -> L135 java.lang.Throwable -> L13c
        L135:
            ej.c r15 = r1.c()
            r13.f27142a = r15
            goto L144
        L13c:
            r14 = move-exception
            ej.c r15 = r1.c()
            r13.f27142a = r15
            throw r14
        L144:
            throw r14
        L145:
            r14 = r4 & 32
            if (r14 != r6) goto L151
            java.util.List<Yi.g> r14 = r13.f27149h
            java.util.List r14 = java.util.Collections.unmodifiableList(r14)
            r13.f27149h = r14
        L151:
            r14 = r4 & 64
            if (r14 != r5) goto L15d
            java.util.List<Yi.g> r14 = r13.f27150j
            java.util.List r14 = java.util.Collections.unmodifiableList(r14)
            r13.f27150j = r14
        L15d:
            r3.i()     // Catch: java.lang.Throwable -> L167 java.io.IOException -> L16f
            ej.c r14 = r1.c()
            r13.f27142a = r14
            return
        L167:
            r14 = move-exception
            ej.c r15 = r1.c()
            r13.f27142a = r15
            throw r14
        L16f:
            ej.c r14 = r1.c()
            r13.f27142a = r14
            return
    }

    @Override // p109ej.p
    public final void a(p109ej.e r5) throws java.io.IOException {
            r4 = this;
            r4.getSerializedSize()
            int r0 = r4.f27143b
            r1 = 1
            r0 = r0 & r1
            if (r0 != r1) goto Le
            int r0 = r4.f27144c
            r5.m(r1, r0)
        Le:
            int r0 = r4.f27143b
            r1 = 2
            r0 = r0 & r1
            if (r0 != r1) goto L19
            int r0 = r4.f27145d
            r5.m(r1, r0)
        L19:
            int r0 = r4.f27143b
            r1 = 4
            r0 = r0 & r1
            if (r0 != r1) goto L29
            Yi.g$c r0 = r4.f27146e
            int r0 = r0.getNumber()
            r2 = 3
            r5.l(r2, r0)
        L29:
            int r0 = r4.f27143b
            r2 = 8
            r0 = r0 & r2
            if (r0 != r2) goto L35
            Yi.p r0 = r4.f27147f
            r5.o(r1, r0)
        L35:
            int r0 = r4.f27143b
            r1 = 16
            r0 = r0 & r1
            if (r0 != r1) goto L42
            r0 = 5
            int r1 = r4.f27148g
            r5.m(r0, r1)
        L42:
            r0 = 0
            r1 = r0
        L44:
            java.util.List<Yi.g> r2 = r4.f27149h
            int r2 = r2.size()
            if (r1 >= r2) goto L5b
            java.util.List<Yi.g> r2 = r4.f27149h
            java.lang.Object r2 = r2.get(r1)
            ej.p r2 = (p109ej.p) r2
            r3 = 6
            r5.o(r3, r2)
            int r1 = r1 + 1
            goto L44
        L5b:
            java.util.List<Yi.g> r1 = r4.f27150j
            int r1 = r1.size()
            if (r0 >= r1) goto L72
            java.util.List<Yi.g> r1 = r4.f27150j
            java.lang.Object r1 = r1.get(r0)
            ej.p r1 = (p109ej.p) r1
            r2 = 7
            r5.o(r2, r1)
            int r0 = r0 + 1
            goto L5b
        L72:
            ej.c r4 = r4.f27142a
            r5.r(r4)
            return
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
            r5 = this;
            int r0 = r5.l
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r5.f27143b
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 != r1) goto L14
            int r0 = r5.f27144c
            int r0 = p109ej.e.b(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            int r1 = r5.f27143b
            r3 = 2
            r1 = r1 & r3
            if (r1 != r3) goto L22
            int r1 = r5.f27145d
            int r1 = p109ej.e.b(r3, r1)
            int r0 = r0 + r1
        L22:
            int r1 = r5.f27143b
            r3 = 4
            r1 = r1 & r3
            if (r1 != r3) goto L34
            Yi.g$c r1 = r5.f27146e
            int r1 = r1.getNumber()
            r4 = 3
            int r1 = p109ej.e.a(r4, r1)
            int r0 = r0 + r1
        L34:
            int r1 = r5.f27143b
            r4 = 8
            r1 = r1 & r4
            if (r1 != r4) goto L42
            Yi.p r1 = r5.f27147f
            int r1 = p109ej.e.d(r3, r1)
            int r0 = r0 + r1
        L42:
            int r1 = r5.f27143b
            r3 = 16
            r1 = r1 & r3
            if (r1 != r3) goto L51
            r1 = 5
            int r3 = r5.f27148g
            int r1 = p109ej.e.b(r1, r3)
            int r0 = r0 + r1
        L51:
            r1 = r2
        L52:
            java.util.List<Yi.g> r3 = r5.f27149h
            int r3 = r3.size()
            if (r1 >= r3) goto L6b
            java.util.List<Yi.g> r3 = r5.f27149h
            java.lang.Object r3 = r3.get(r1)
            ej.p r3 = (p109ej.p) r3
            r4 = 6
            int r3 = p109ej.e.d(r4, r3)
            int r0 = r0 + r3
            int r1 = r1 + 1
            goto L52
        L6b:
            java.util.List<Yi.g> r1 = r5.f27150j
            int r1 = r1.size()
            if (r2 >= r1) goto L84
            java.util.List<Yi.g> r1 = r5.f27150j
            java.lang.Object r1 = r1.get(r2)
            ej.p r1 = (p109ej.p) r1
            r3 = 7
            int r1 = p109ej.e.d(r3, r1)
            int r0 = r0 + r1
            int r2 = r2 + 1
            goto L6b
        L84:
            ej.c r1 = r5.f27142a
            int r1 = r1.size()
            int r1 = r1 + r0
            r5.l = r1
            return r1
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
            r4 = this;
            byte r0 = r4.f27151k
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            r2 = 0
            if (r0 != 0) goto La
            return r2
        La:
            int r0 = r4.f27143b
            r3 = 8
            r0 = r0 & r3
            if (r0 != r3) goto L1c
            Yi.p r0 = r4.f27147f
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L1c
            r4.f27151k = r2
            return r2
        L1c:
            r0 = r2
        L1d:
            java.util.List<Yi.g> r3 = r4.f27149h
            int r3 = r3.size()
            if (r0 >= r3) goto L39
            java.util.List<Yi.g> r3 = r4.f27149h
            java.lang.Object r3 = r3.get(r0)
            Yi.g r3 = (Yi.g) r3
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L36
            r4.f27151k = r2
            return r2
        L36:
            int r0 = r0 + 1
            goto L1d
        L39:
            r0 = r2
        L3a:
            java.util.List<Yi.g> r3 = r4.f27150j
            int r3 = r3.size()
            if (r0 >= r3) goto L56
            java.util.List<Yi.g> r3 = r4.f27150j
            java.lang.Object r3 = r3.get(r0)
            Yi.g r3 = (Yi.g) r3
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L53
            r4.f27151k = r2
            return r2
        L53:
            int r0 = r0 + 1
            goto L3a
        L56:
            r4.f27151k = r1
            return r1
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
            r0 = this;
            Yi.g$b r0 = new Yi.g$b
            r0.<init>()
            return r0
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
            r1 = this;
            Yi.g$b r0 = new Yi.g$b
            r0.<init>()
            r0.g(r1)
            return r0
    }
}
