package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends ej.h.d<Yi.q> {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final Yi.q f27333L = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final Yi.q.a f27334M = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f27335H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.List<Yi.r> f27340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Yi.p f27341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27342h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Yi.p f27343j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f27344k;
    public java.util.List<Yi.a> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.util.List<java.lang.Integer> f27345x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public byte f27346y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<Yi.q> {
        @Override // p109ej.r
        public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                r0 = this;
                Yi.q r0 = new Yi.q
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<Yi.q, Yi.q.b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27347d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27348e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27349f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.util.List<Yi.r> f27350g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Yi.p f27351h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f27352j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Yi.p f27353k;
        public int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public java.util.List<Yi.a> f27354x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public java.util.List<java.lang.Integer> f27355y;

        public b() {
                r2 = this;
                r2.<init>()
                r0 = 6
                r2.f27348e = r0
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.f27350g = r0
                Yi.p r1 = Yi.p.f27287V
                r2.f27351h = r1
                r2.f27353k = r1
                r2.f27354x = r0
                r2.f27355y = r0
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
                Yi.q r1 = r1.g()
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
                Yi.q$b r0 = new Yi.q$b
                r0.<init>()
                Yi.q r1 = r1.g()
                r0.h(r1)
                return r0
        }

        @Override // ej.h.b
        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r1 = this;
                Yi.q$b r0 = new Yi.q$b
                r0.<init>()
                Yi.q r1 = r1.g()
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
                Yi.q r1 = (Yi.q) r1
                r0.h(r1)
                return r0
        }

        public final Yi.q g() {
                r5 = this;
                Yi.q r0 = new Yi.q
                r0.<init>(r5)
                int r1 = r5.f27347d
                r2 = r1 & 1
                r3 = 1
                if (r2 != r3) goto Ld
                goto Le
            Ld:
                r3 = 0
            Le:
                int r2 = r5.f27348e
                r0.f27338d = r2
                r2 = r1 & 2
                r4 = 2
                if (r2 != r4) goto L19
                r3 = r3 | 2
            L19:
                int r2 = r5.f27349f
                r0.f27339e = r2
                r2 = r1 & 4
                r4 = 4
                if (r2 != r4) goto L30
                java.util.List<Yi.r> r2 = r5.f27350g
                java.util.List r2 = java.util.Collections.unmodifiableList(r2)
                r5.f27350g = r2
                int r2 = r5.f27347d
                r2 = r2 & (-5)
                r5.f27347d = r2
            L30:
                java.util.List<Yi.r> r2 = r5.f27350g
                r0.f27340f = r2
                r2 = r1 & 8
                r4 = 8
                if (r2 != r4) goto L3c
                r3 = r3 | 4
            L3c:
                Yi.p r2 = r5.f27351h
                r0.f27341g = r2
                r2 = r1 & 16
                r4 = 16
                if (r2 != r4) goto L48
                r3 = r3 | 8
            L48:
                int r2 = r5.f27352j
                r0.f27342h = r2
                r2 = r1 & 32
                r4 = 32
                if (r2 != r4) goto L54
                r3 = r3 | 16
            L54:
                Yi.p r2 = r5.f27353k
                r0.f27343j = r2
                r2 = 64
                r1 = r1 & r2
                if (r1 != r2) goto L5f
                r3 = r3 | 32
            L5f:
                int r1 = r5.l
                r0.f27344k = r1
                int r1 = r5.f27347d
                r2 = 128(0x80, float:1.8E-43)
                r1 = r1 & r2
                if (r1 != r2) goto L78
                java.util.List<Yi.a> r1 = r5.f27354x
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                r5.f27354x = r1
                int r1 = r5.f27347d
                r1 = r1 & (-129(0xffffffffffffff7f, float:NaN))
                r5.f27347d = r1
            L78:
                java.util.List<Yi.a> r1 = r5.f27354x
                r0.l = r1
                int r1 = r5.f27347d
                r2 = 256(0x100, float:3.59E-43)
                r1 = r1 & r2
                if (r1 != r2) goto L91
                java.util.List<java.lang.Integer> r1 = r5.f27355y
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                r5.f27355y = r1
                int r1 = r5.f27347d
                r1 = r1 & (-257(0xfffffffffffffeff, float:NaN))
                r5.f27347d = r1
            L91:
                java.util.List<java.lang.Integer> r5 = r5.f27355y
                r0.f27345x = r5
                r0.f27337c = r3
                return r0
        }

        public final void h(Yi.q r5) {
                r4 = this;
                Yi.q r0 = Yi.q.f27333L
                if (r5 != r0) goto L5
                return
            L5:
                int r0 = r5.f27337c
                r1 = r0 & 1
                r2 = 1
                if (r1 != r2) goto L15
                int r1 = r5.f27338d
                int r3 = r4.f27347d
                r2 = r2 | r3
                r4.f27347d = r2
                r4.f27348e = r1
            L15:
                r1 = 2
                r0 = r0 & r1
                if (r0 != r1) goto L22
                int r0 = r5.f27339e
                int r2 = r4.f27347d
                r1 = r1 | r2
                r4.f27347d = r1
                r4.f27349f = r0
            L22:
                java.util.List<Yi.r> r0 = r5.f27340f
                boolean r0 = r0.isEmpty()
                r1 = 4
                if (r0 != 0) goto L58
                java.util.List<Yi.r> r0 = r4.f27350g
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L3e
                java.util.List<Yi.r> r0 = r5.f27340f
                r4.f27350g = r0
                int r0 = r4.f27347d
                r0 = r0 & (-5)
                r4.f27347d = r0
                goto L58
            L3e:
                int r0 = r4.f27347d
                r0 = r0 & r1
                if (r0 == r1) goto L51
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<Yi.r> r2 = r4.f27350g
                r0.<init>(r2)
                r4.f27350g = r0
                int r0 = r4.f27347d
                r0 = r0 | r1
                r4.f27347d = r0
            L51:
                java.util.List<Yi.r> r0 = r4.f27350g
                java.util.List<Yi.r> r2 = r5.f27340f
                r0.addAll(r2)
            L58:
                int r0 = r5.f27337c
                r0 = r0 & r1
                r2 = 8
                if (r0 != r1) goto L81
                Yi.p r0 = r5.f27341g
                int r1 = r4.f27347d
                r1 = r1 & r2
                if (r1 != r2) goto L7a
                Yi.p r1 = r4.f27351h
                Yi.p r3 = Yi.p.f27287V
                if (r1 == r3) goto L7a
                Yi.p$c r1 = Yi.p.l(r1)
                r1.h(r0)
                Yi.p r0 = r1.g()
                r4.f27351h = r0
                goto L7c
            L7a:
                r4.f27351h = r0
            L7c:
                int r0 = r4.f27347d
                r0 = r0 | r2
                r4.f27347d = r0
            L81:
                int r0 = r5.f27337c
                r1 = r0 & 8
                r3 = 16
                if (r1 != r2) goto L92
                int r1 = r5.f27342h
                int r2 = r4.f27347d
                r2 = r2 | r3
                r4.f27347d = r2
                r4.f27352j = r1
            L92:
                r0 = r0 & r3
                r1 = 32
                if (r0 != r3) goto Lb9
                Yi.p r0 = r5.f27343j
                int r2 = r4.f27347d
                r2 = r2 & r1
                if (r2 != r1) goto Lb2
                Yi.p r2 = r4.f27353k
                Yi.p r3 = Yi.p.f27287V
                if (r2 == r3) goto Lb2
                Yi.p$c r2 = Yi.p.l(r2)
                r2.h(r0)
                Yi.p r0 = r2.g()
                r4.f27353k = r0
                goto Lb4
            Lb2:
                r4.f27353k = r0
            Lb4:
                int r0 = r4.f27347d
                r0 = r0 | r1
                r4.f27347d = r0
            Lb9:
                int r0 = r5.f27337c
                r0 = r0 & r1
                if (r0 != r1) goto Lc8
                int r0 = r5.f27344k
                int r1 = r4.f27347d
                r1 = r1 | 64
                r4.f27347d = r1
                r4.l = r0
            Lc8:
                java.util.List<Yi.a> r0 = r5.l
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Lff
                java.util.List<Yi.a> r0 = r4.f27354x
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Le3
                java.util.List<Yi.a> r0 = r5.l
                r4.f27354x = r0
                int r0 = r4.f27347d
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r4.f27347d = r0
                goto Lff
            Le3:
                int r0 = r4.f27347d
                r1 = 128(0x80, float:1.8E-43)
                r0 = r0 & r1
                if (r0 == r1) goto Lf8
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<Yi.a> r2 = r4.f27354x
                r0.<init>(r2)
                r4.f27354x = r0
                int r0 = r4.f27347d
                r0 = r0 | r1
                r4.f27347d = r0
            Lf8:
                java.util.List<Yi.a> r0 = r4.f27354x
                java.util.List<Yi.a> r1 = r5.l
                r0.addAll(r1)
            Lff:
                java.util.List<java.lang.Integer> r0 = r5.f27345x
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L136
                java.util.List<java.lang.Integer> r0 = r4.f27355y
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L11a
                java.util.List<java.lang.Integer> r0 = r5.f27345x
                r4.f27355y = r0
                int r0 = r4.f27347d
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r4.f27347d = r0
                goto L136
            L11a:
                int r0 = r4.f27347d
                r1 = 256(0x100, float:3.59E-43)
                r0 = r0 & r1
                if (r0 == r1) goto L12f
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<java.lang.Integer> r2 = r4.f27355y
                r0.<init>(r2)
                r4.f27355y = r0
                int r0 = r4.f27347d
                r0 = r0 | r1
                r4.f27347d = r0
            L12f:
                java.util.List<java.lang.Integer> r0 = r4.f27355y
                java.util.List<java.lang.Integer> r1 = r5.f27345x
                r0.addAll(r1)
            L136:
                r4.f(r5)
                ej.c r0 = r4.f57381a
                ej.c r5 = r5.f27336b
                ej.c r5 = r0.e(r5)
                r4.f57381a = r5
                return
        }

        public final void i(p109ej.d r3, p109ej.f r4) throws java.io.IOException {
                r2 = this;
                r0 = 0
                Yi.q$a r1 = Yi.q.f27334M     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                Yi.q r1 = new Yi.q     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r2.h(r1)
                return
            Lf:
                r3 = move-exception
                goto L19
            L11:
                r3 = move-exception
                ej.p r4 = r3.f57396a     // Catch: java.lang.Throwable -> Lf
                Yi.q r4 = (Yi.q) r4     // Catch: java.lang.Throwable -> Lf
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
            Yi.q$a r0 = new Yi.q$a
            r0.<init>()
            Yi.q.f27334M = r0
            Yi.q r0 = new Yi.q
            r1 = 0
            r0.<init>(r1)
            Yi.q.f27333L = r0
            r2 = 6
            r0.f27338d = r2
            r0.f27339e = r1
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            r0.f27340f = r2
            Yi.p r3 = Yi.p.f27287V
            r0.f27341g = r3
            r0.f27342h = r1
            r0.f27343j = r3
            r0.f27344k = r1
            r0.l = r2
            r0.f27345x = r2
            return
    }

    public q() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public q(int r1) {
            r0 = this;
            r0.<init>()
            r1 = -1
            r0.f27346y = r1
            r0.f27335H = r1
            ej.o r1 = p109ej.c.f57350a
            r0.f27336b = r1
            return
    }

    public q(Yi.q.b r2) {
            r1 = this;
            r1.<init>(r2)
            r0 = -1
            r1.f27346y = r0
            r1.f27335H = r0
            ej.c r2 = r2.f57381a
            r1.f27336b = r2
            return
    }

    public q(p109ej.d r12, p109ej.f r13) throws p109ej.j {
            r11 = this;
            r11.<init>()
            r0 = -1
            r11.f27346y = r0
            r11.f27335H = r0
            r0 = 6
            r11.f27338d = r0
            r0 = 0
            r11.f27339e = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r11.f27340f = r1
            Yi.p r2 = Yi.p.f27287V
            r11.f27341g = r2
            r11.f27342h = r0
            r11.f27343j = r2
            r11.f27344k = r0
            r11.l = r1
            r11.f27345x = r1
            ej.c$b r1 = new ej.c$b
            r1.<init>()
            r2 = 1
            ej.e r3 = p109ej.e.j(r1, r2)
            r4 = r0
        L2b:
            r5 = 128(0x80, float:1.8E-43)
            r6 = 4
            r7 = 256(0x100, float:3.59E-43)
            if (r0 != 0) goto L1a3
            int r8 = r12.n()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r9 = 0
            switch(r8) {
                case 0: goto L40;
                case 8: goto L14d;
                case 16: goto L13f;
                case 26: goto L125;
                case 34: goto Lfb;
                case 40: goto Led;
                case 50: goto Lc1;
                case 56: goto Lb3;
                case 66: goto L99;
                case 248: goto L7e;
                case 250: goto L4b;
                default: goto L3a;
            }     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
        L3a:
            boolean r5 = r11.i(r12, r3, r13, r8)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            if (r5 != 0) goto L2b
        L40:
            r0 = r2
            goto L2b
        L42:
            r12 = move-exception
            goto L169
        L45:
            r12 = move-exception
            goto L15a
        L48:
            r12 = move-exception
            goto L166
        L4b:
            int r8 = r12.k()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            int r8 = r12.d(r8)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r9 = r4 & 256(0x100, float:3.59E-43)
            if (r9 == r7) goto L66
            int r9 = r12.b()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            if (r9 <= 0) goto L66
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r9.<init>()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r11.f27345x = r9     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r4 = r4 | 256(0x100, float:3.59E-43)
        L66:
            int r9 = r12.b()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            if (r9 <= 0) goto L7a
            java.util.List<java.lang.Integer> r9 = r11.f27345x     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            int r10 = r12.k()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r9.add(r10)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            goto L66
        L7a:
            r12.c(r8)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            goto L2b
        L7e:
            r8 = r4 & 256(0x100, float:3.59E-43)
            if (r8 == r7) goto L8b
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r8.<init>()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r11.f27345x = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r4 = r4 | 256(0x100, float:3.59E-43)
        L8b:
            java.util.List<java.lang.Integer> r8 = r11.f27345x     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            int r9 = r12.k()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r8.add(r9)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            goto L2b
        L99:
            r8 = r4 & 128(0x80, float:1.8E-43)
            if (r8 == r5) goto La6
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r8.<init>()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r11.l = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r4 = r4 | 128(0x80, float:1.8E-43)
        La6:
            java.util.List<Yi.a> r8 = r11.l     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            Yi.a$a r9 = Yi.a.f26988h     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            ej.p r9 = r12.g(r9, r13)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r8.add(r9)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            goto L2b
        Lb3:
            int r8 = r11.f27337c     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r8 = r8 | 32
            r11.f27337c = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            int r8 = r12.k()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r11.f27344k = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            goto L2b
        Lc1:
            int r8 = r11.f27337c     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r10 = 16
            r8 = r8 & r10
            if (r8 != r10) goto Ld1
            Yi.p r8 = r11.f27343j     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r8.getClass()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            Yi.p$c r9 = Yi.p.l(r8)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
        Ld1:
            Yi.p$a r8 = Yi.p.f27288W     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            ej.p r8 = r12.g(r8, r13)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            Yi.p r8 = (Yi.p) r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r11.f27343j = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            if (r9 == 0) goto Le6
            r9.h(r8)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            Yi.p r8 = r9.g()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r11.f27343j = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
        Le6:
            int r8 = r11.f27337c     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r8 = r8 | r10
            r11.f27337c = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            goto L2b
        Led:
            int r8 = r11.f27337c     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r8 = r8 | 8
            r11.f27337c = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            int r8 = r12.k()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r11.f27342h = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            goto L2b
        Lfb:
            int r8 = r11.f27337c     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r8 = r8 & r6
            if (r8 != r6) goto L109
            Yi.p r8 = r11.f27341g     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r8.getClass()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            Yi.p$c r9 = Yi.p.l(r8)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
        L109:
            Yi.p$a r8 = Yi.p.f27288W     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            ej.p r8 = r12.g(r8, r13)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            Yi.p r8 = (Yi.p) r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r11.f27341g = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            if (r9 == 0) goto L11e
            r9.h(r8)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            Yi.p r8 = r9.g()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r11.f27341g = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
        L11e:
            int r8 = r11.f27337c     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r8 = r8 | r6
            r11.f27337c = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            goto L2b
        L125:
            r8 = r4 & 4
            if (r8 == r6) goto L132
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r8.<init>()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r11.f27340f = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r4 = r4 | 4
        L132:
            java.util.List<Yi.r> r8 = r11.f27340f     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            Yi.r$a r9 = Yi.r.f27356H     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            ej.p r9 = r12.g(r9, r13)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r8.add(r9)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            goto L2b
        L13f:
            int r8 = r11.f27337c     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r8 = r8 | 2
            r11.f27337c = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            int r8 = r12.k()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r11.f27339e = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            goto L2b
        L14d:
            int r8 = r11.f27337c     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r8 = r8 | r2
            r11.f27337c = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            int r8 = r12.k()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            r11.f27338d = r8     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45 p109ej.j -> L48
            goto L2b
        L15a:
            ej.j r13 = new ej.j     // Catch: java.lang.Throwable -> L42
            java.lang.String r12 = r12.getMessage()     // Catch: java.lang.Throwable -> L42
            r13.<init>(r12)     // Catch: java.lang.Throwable -> L42
            r13.f57396a = r11     // Catch: java.lang.Throwable -> L42
            throw r13     // Catch: java.lang.Throwable -> L42
        L166:
            r12.f57396a = r11     // Catch: java.lang.Throwable -> L42
            throw r12     // Catch: java.lang.Throwable -> L42
        L169:
            r13 = r4 & 4
            if (r13 != r6) goto L175
            java.util.List<Yi.r> r13 = r11.f27340f
            java.util.List r13 = java.util.Collections.unmodifiableList(r13)
            r11.f27340f = r13
        L175:
            r13 = r4 & 128(0x80, float:1.8E-43)
            if (r13 != r5) goto L181
            java.util.List<Yi.a> r13 = r11.l
            java.util.List r13 = java.util.Collections.unmodifiableList(r13)
            r11.l = r13
        L181:
            r13 = r4 & 256(0x100, float:3.59E-43)
            if (r13 != r7) goto L18d
            java.util.List<java.lang.Integer> r13 = r11.f27345x
            java.util.List r13 = java.util.Collections.unmodifiableList(r13)
            r11.f27345x = r13
        L18d:
            r3.i()     // Catch: java.io.IOException -> L190 java.lang.Throwable -> L197
        L190:
            ej.c r13 = r1.c()
            r11.f27336b = r13
            goto L19f
        L197:
            r12 = move-exception
            ej.c r13 = r1.c()
            r11.f27336b = r13
            throw r12
        L19f:
            r11.h()
            throw r12
        L1a3:
            r12 = r4 & 4
            if (r12 != r6) goto L1af
            java.util.List<Yi.r> r12 = r11.f27340f
            java.util.List r12 = java.util.Collections.unmodifiableList(r12)
            r11.f27340f = r12
        L1af:
            r12 = r4 & 128(0x80, float:1.8E-43)
            if (r12 != r5) goto L1bb
            java.util.List<Yi.a> r12 = r11.l
            java.util.List r12 = java.util.Collections.unmodifiableList(r12)
            r11.l = r12
        L1bb:
            r12 = r4 & 256(0x100, float:3.59E-43)
            if (r12 != r7) goto L1c7
            java.util.List<java.lang.Integer> r12 = r11.f27345x
            java.util.List r12 = java.util.Collections.unmodifiableList(r12)
            r11.f27345x = r12
        L1c7:
            r3.i()     // Catch: java.io.IOException -> L1ca java.lang.Throwable -> L1d1
        L1ca:
            ej.c r12 = r1.c()
            r11.f27336b = r12
            goto L1d9
        L1d1:
            r12 = move-exception
            ej.c r13 = r1.c()
            r11.f27336b = r13
            throw r12
        L1d9:
            r11.h()
            return
    }

    @Override // p109ej.p
    public final void a(p109ej.e r6) throws java.io.IOException {
            r5 = this;
            r5.getSerializedSize()
            ej.h$d$a r0 = new ej.h$d$a
            r0.<init>(r5)
            int r1 = r5.f27337c
            r2 = 1
            r1 = r1 & r2
            if (r1 != r2) goto L13
            int r1 = r5.f27338d
            r6.m(r2, r1)
        L13:
            int r1 = r5.f27337c
            r2 = 2
            r1 = r1 & r2
            if (r1 != r2) goto L1e
            int r1 = r5.f27339e
            r6.m(r2, r1)
        L1e:
            r1 = 0
            r2 = r1
        L20:
            java.util.List<Yi.r> r3 = r5.f27340f
            int r3 = r3.size()
            if (r2 >= r3) goto L37
            java.util.List<Yi.r> r3 = r5.f27340f
            java.lang.Object r3 = r3.get(r2)
            ej.p r3 = (p109ej.p) r3
            r4 = 3
            r6.o(r4, r3)
            int r2 = r2 + 1
            goto L20
        L37:
            int r2 = r5.f27337c
            r3 = 4
            r2 = r2 & r3
            if (r2 != r3) goto L42
            Yi.p r2 = r5.f27341g
            r6.o(r3, r2)
        L42:
            int r2 = r5.f27337c
            r3 = 8
            r2 = r2 & r3
            if (r2 != r3) goto L4f
            r2 = 5
            int r4 = r5.f27342h
            r6.m(r2, r4)
        L4f:
            int r2 = r5.f27337c
            r4 = 16
            r2 = r2 & r4
            if (r2 != r4) goto L5c
            r2 = 6
            Yi.p r4 = r5.f27343j
            r6.o(r2, r4)
        L5c:
            int r2 = r5.f27337c
            r4 = 32
            r2 = r2 & r4
            if (r2 != r4) goto L69
            r2 = 7
            int r4 = r5.f27344k
            r6.m(r2, r4)
        L69:
            r2 = r1
        L6a:
            java.util.List<Yi.a> r4 = r5.l
            int r4 = r4.size()
            if (r2 >= r4) goto L80
            java.util.List<Yi.a> r4 = r5.l
            java.lang.Object r4 = r4.get(r2)
            ej.p r4 = (p109ej.p) r4
            r6.o(r3, r4)
            int r2 = r2 + 1
            goto L6a
        L80:
            java.util.List<java.lang.Integer> r2 = r5.f27345x
            int r2 = r2.size()
            if (r1 >= r2) goto L9c
            java.util.List<java.lang.Integer> r2 = r5.f27345x
            java.lang.Object r2 = r2.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r3 = 31
            r6.m(r3, r2)
            int r1 = r1 + 1
            goto L80
        L9c:
            r1 = 200(0xc8, float:2.8E-43)
            r0.a(r1, r6)
            ej.c r5 = r5.f27336b
            r6.r(r5)
            return
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
            r0 = this;
            Yi.q r0 = Yi.q.f27333L
            return r0
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
            r6 = this;
            int r0 = r6.f27335H
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r6.f27337c
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 != r1) goto L14
            int r0 = r6.f27338d
            int r0 = p109ej.e.b(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            int r1 = r6.f27337c
            r3 = 2
            r1 = r1 & r3
            if (r1 != r3) goto L22
            int r1 = r6.f27339e
            int r1 = p109ej.e.b(r3, r1)
            int r0 = r0 + r1
        L22:
            r1 = r2
        L23:
            java.util.List<Yi.r> r4 = r6.f27340f
            int r4 = r4.size()
            if (r1 >= r4) goto L3c
            java.util.List<Yi.r> r4 = r6.f27340f
            java.lang.Object r4 = r4.get(r1)
            ej.p r4 = (p109ej.p) r4
            r5 = 3
            int r4 = p109ej.e.d(r5, r4)
            int r0 = r0 + r4
            int r1 = r1 + 1
            goto L23
        L3c:
            int r1 = r6.f27337c
            r4 = 4
            r1 = r1 & r4
            if (r1 != r4) goto L49
            Yi.p r1 = r6.f27341g
            int r1 = p109ej.e.d(r4, r1)
            int r0 = r0 + r1
        L49:
            int r1 = r6.f27337c
            r4 = 8
            r1 = r1 & r4
            if (r1 != r4) goto L58
            r1 = 5
            int r5 = r6.f27342h
            int r1 = p109ej.e.b(r1, r5)
            int r0 = r0 + r1
        L58:
            int r1 = r6.f27337c
            r5 = 16
            r1 = r1 & r5
            if (r1 != r5) goto L67
            r1 = 6
            Yi.p r5 = r6.f27343j
            int r1 = p109ej.e.d(r1, r5)
            int r0 = r0 + r1
        L67:
            int r1 = r6.f27337c
            r5 = 32
            r1 = r1 & r5
            if (r1 != r5) goto L76
            r1 = 7
            int r5 = r6.f27344k
            int r1 = p109ej.e.b(r1, r5)
            int r0 = r0 + r1
        L76:
            r1 = r2
        L77:
            java.util.List<Yi.a> r5 = r6.l
            int r5 = r5.size()
            if (r1 >= r5) goto L8f
            java.util.List<Yi.a> r5 = r6.l
            java.lang.Object r5 = r5.get(r1)
            ej.p r5 = (p109ej.p) r5
            int r5 = p109ej.e.d(r4, r5)
            int r0 = r0 + r5
            int r1 = r1 + 1
            goto L77
        L8f:
            r1 = r2
        L90:
            java.util.List<java.lang.Integer> r4 = r6.f27345x
            int r4 = r4.size()
            if (r2 >= r4) goto Lac
            java.util.List<java.lang.Integer> r4 = r6.f27345x
            java.lang.Object r4 = r4.get(r2)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            int r4 = p109ej.e.c(r4)
            int r1 = r1 + r4
            int r2 = r2 + 1
            goto L90
        Lac:
            int r0 = r0 + r1
            java.util.List<java.lang.Integer> r1 = r6.f27345x
            int r1 = r1.size()
            int r1 = r1 * r3
            int r1 = r1 + r0
            int r0 = r6.e()
            int r0 = r0 + r1
            ej.c r1 = r6.f27336b
            int r1 = r1.size()
            int r1 = r1 + r0
            r6.f27335H = r1
            return r1
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
            r4 = this;
            byte r0 = r4.f27346y
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            r2 = 0
            if (r0 != 0) goto La
            return r2
        La:
            int r0 = r4.f27337c
            r3 = 2
            r0 = r0 & r3
            if (r0 != r3) goto L79
            r0 = r2
        L11:
            java.util.List<Yi.r> r3 = r4.f27340f
            int r3 = r3.size()
            if (r0 >= r3) goto L2d
            java.util.List<Yi.r> r3 = r4.f27340f
            java.lang.Object r3 = r3.get(r0)
            Yi.r r3 = (Yi.r) r3
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L2a
            r4.f27346y = r2
            return r2
        L2a:
            int r0 = r0 + 1
            goto L11
        L2d:
            int r0 = r4.f27337c
            r3 = 4
            r0 = r0 & r3
            if (r0 != r3) goto L3e
            Yi.p r0 = r4.f27341g
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L3e
            r4.f27346y = r2
            return r2
        L3e:
            int r0 = r4.f27337c
            r3 = 16
            r0 = r0 & r3
            if (r0 != r3) goto L50
            Yi.p r0 = r4.f27343j
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L50
            r4.f27346y = r2
            return r2
        L50:
            r0 = r2
        L51:
            java.util.List<Yi.a> r3 = r4.l
            int r3 = r3.size()
            if (r0 >= r3) goto L6d
            java.util.List<Yi.a> r3 = r4.l
            java.lang.Object r3 = r3.get(r0)
            Yi.a r3 = (Yi.a) r3
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L6a
            r4.f27346y = r2
            return r2
        L6a:
            int r0 = r0 + 1
            goto L51
        L6d:
            boolean r0 = r4.d()
            if (r0 != 0) goto L76
            r4.f27346y = r2
            return r2
        L76:
            r4.f27346y = r1
            return r1
        L79:
            r4.f27346y = r2
            return r2
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
            r0 = this;
            Yi.q$b r0 = new Yi.q$b
            r0.<init>()
            return r0
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
            r1 = this;
            Yi.q$b r0 = new Yi.q$b
            r0.<init>()
            r0.h(r1)
            return r0
    }
}
