package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends ej.h.d<Yi.c> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Yi.c f27095j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Yi.c.a f27096k = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p109ej.c f27097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.List<Yi.t> f27100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.List<java.lang.Integer> f27101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f27102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27103h;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p109ej.b<Yi.c> {
        @Override // p109ej.r
        public final java.lang.Object a(p109ej.d r1, p109ej.f r2) throws p109ej.j {
                r0 = this;
                Yi.c r0 = new Yi.c
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ej.h.c<Yi.c, Yi.c.b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27104d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27105e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.util.List<Yi.t> f27106f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.util.List<java.lang.Integer> f27107g;

        public b() {
                r1 = this;
                r1.<init>()
                r0 = 6
                r1.f27105e = r0
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.f27106f = r0
                r1.f27107g = r0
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
                Yi.c r1 = r1.g()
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
                Yi.c$b r0 = new Yi.c$b
                r0.<init>()
                Yi.c r1 = r1.g()
                r0.h(r1)
                return r0
        }

        @Override // ej.h.b
        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r1 = this;
                Yi.c$b r0 = new Yi.c$b
                r0.<init>()
                Yi.c r1 = r1.g()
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
                Yi.c r1 = (Yi.c) r1
                r0.h(r1)
                return r0
        }

        public final Yi.c g() {
                r4 = this;
                Yi.c r0 = new Yi.c
                r0.<init>(r4)
                int r1 = r4.f27104d
                r2 = r1 & 1
                r3 = 1
                if (r2 != r3) goto Ld
                goto Le
            Ld:
                r3 = 0
            Le:
                int r2 = r4.f27105e
                r0.f27099d = r2
                r2 = 2
                r1 = r1 & r2
                if (r1 != r2) goto L24
                java.util.List<Yi.t> r1 = r4.f27106f
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                r4.f27106f = r1
                int r1 = r4.f27104d
                r1 = r1 & (-3)
                r4.f27104d = r1
            L24:
                java.util.List<Yi.t> r1 = r4.f27106f
                r0.f27100e = r1
                int r1 = r4.f27104d
                r2 = 4
                r1 = r1 & r2
                if (r1 != r2) goto L3c
                java.util.List<java.lang.Integer> r1 = r4.f27107g
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                r4.f27107g = r1
                int r1 = r4.f27104d
                r1 = r1 & (-5)
                r4.f27104d = r1
            L3c:
                java.util.List<java.lang.Integer> r4 = r4.f27107g
                r0.f27101f = r4
                r0.f27098c = r3
                return r0
        }

        public final void h(Yi.c r4) {
                r3 = this;
                Yi.c r0 = Yi.c.f27095j
                if (r4 != r0) goto L5
                return
            L5:
                int r0 = r4.f27098c
                r1 = 1
                r0 = r0 & r1
                if (r0 != r1) goto L14
                int r0 = r4.f27099d
                int r2 = r3.f27104d
                r1 = r1 | r2
                r3.f27104d = r1
                r3.f27105e = r0
            L14:
                java.util.List<Yi.t> r0 = r4.f27100e
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L4a
                java.util.List<Yi.t> r0 = r3.f27106f
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L2f
                java.util.List<Yi.t> r0 = r4.f27100e
                r3.f27106f = r0
                int r0 = r3.f27104d
                r0 = r0 & (-3)
                r3.f27104d = r0
                goto L4a
            L2f:
                int r0 = r3.f27104d
                r1 = 2
                r0 = r0 & r1
                if (r0 == r1) goto L43
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<Yi.t> r2 = r3.f27106f
                r0.<init>(r2)
                r3.f27106f = r0
                int r0 = r3.f27104d
                r0 = r0 | r1
                r3.f27104d = r0
            L43:
                java.util.List<Yi.t> r0 = r3.f27106f
                java.util.List<Yi.t> r1 = r4.f27100e
                r0.addAll(r1)
            L4a:
                java.util.List<java.lang.Integer> r0 = r4.f27101f
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L80
                java.util.List<java.lang.Integer> r0 = r3.f27107g
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L65
                java.util.List<java.lang.Integer> r0 = r4.f27101f
                r3.f27107g = r0
                int r0 = r3.f27104d
                r0 = r0 & (-5)
                r3.f27104d = r0
                goto L80
            L65:
                int r0 = r3.f27104d
                r1 = 4
                r0 = r0 & r1
                if (r0 == r1) goto L79
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<java.lang.Integer> r2 = r3.f27107g
                r0.<init>(r2)
                r3.f27107g = r0
                int r0 = r3.f27104d
                r0 = r0 | r1
                r3.f27104d = r0
            L79:
                java.util.List<java.lang.Integer> r0 = r3.f27107g
                java.util.List<java.lang.Integer> r1 = r4.f27101f
                r0.addAll(r1)
            L80:
                r3.f(r4)
                ej.c r0 = r3.f57381a
                ej.c r4 = r4.f27097b
                ej.c r4 = r0.e(r4)
                r3.f57381a = r4
                return
        }

        public final void i(p109ej.d r3, p109ej.f r4) throws java.io.IOException {
                r2 = this;
                r0 = 0
                Yi.c$a r1 = Yi.c.f27096k     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.getClass()     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                Yi.c r1 = new Yi.c     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf p109ej.j -> L11
                r2.h(r1)
                return
            Lf:
                r3 = move-exception
                goto L19
            L11:
                r3 = move-exception
                ej.p r4 = r3.f57396a     // Catch: java.lang.Throwable -> Lf
                Yi.c r4 = (Yi.c) r4     // Catch: java.lang.Throwable -> Lf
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
            Yi.c$a r0 = new Yi.c$a
            r0.<init>()
            Yi.c.f27096k = r0
            Yi.c r0 = new Yi.c
            r1 = 0
            r0.<init>(r1)
            Yi.c.f27095j = r0
            r1 = 6
            r0.f27099d = r1
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.f27100e = r1
            r0.f27101f = r1
            return
    }

    public c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public c(int r1) {
            r0 = this;
            r0.<init>()
            r1 = -1
            r0.f27102g = r1
            r0.f27103h = r1
            ej.o r1 = p109ej.c.f57350a
            r0.f27097b = r1
            return
    }

    public c(Yi.c.b r2) {
            r1 = this;
            r1.<init>(r2)
            r0 = -1
            r1.f27102g = r0
            r1.f27103h = r0
            ej.c r2 = r2.f57381a
            r1.f27097b = r2
            return
    }

    public c(p109ej.d r11, p109ej.f r12) throws p109ej.j {
            r10 = this;
            r10.<init>()
            r0 = -1
            r10.f27102g = r0
            r10.f27103h = r0
            r0 = 6
            r10.f27099d = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r10.f27100e = r0
            r10.f27101f = r0
            ej.c$b r0 = new ej.c$b
            r0.<init>()
            r1 = 1
            ej.e r2 = p109ej.e.j(r0, r1)
            r3 = 0
            r4 = r3
        L1d:
            r5 = 2
            r6 = 4
            if (r3 != 0) goto Lfa
            int r7 = r11.n()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            if (r7 == 0) goto L3d
            r8 = 8
            if (r7 == r8) goto Lb0
            r8 = 18
            if (r7 == r8) goto L96
            r8 = 248(0xf8, float:3.48E-43)
            if (r7 == r8) goto L7b
            r8 = 250(0xfa, float:3.5E-43)
            if (r7 == r8) goto L48
            boolean r5 = r10.i(r11, r2, r12, r7)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            if (r5 != 0) goto L1d
        L3d:
            r3 = r1
            goto L1d
        L3f:
            r11 = move-exception
            goto Lcc
        L42:
            r11 = move-exception
            goto Lbd
        L45:
            r11 = move-exception
            goto Lc9
        L48:
            int r7 = r11.k()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            int r7 = r11.d(r7)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            r8 = r4 & 4
            if (r8 == r6) goto L63
            int r8 = r11.b()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            if (r8 <= 0) goto L63
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            r8.<init>()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            r10.f27101f = r8     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            r4 = r4 | 4
        L63:
            int r8 = r11.b()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            if (r8 <= 0) goto L77
            java.util.List<java.lang.Integer> r8 = r10.f27101f     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            int r9 = r11.k()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            r8.add(r9)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            goto L63
        L77:
            r11.c(r7)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            goto L1d
        L7b:
            r7 = r4 & 4
            if (r7 == r6) goto L88
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            r7.<init>()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            r10.f27101f = r7     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            r4 = r4 | 4
        L88:
            java.util.List<java.lang.Integer> r7 = r10.f27101f     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            int r8 = r11.k()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            r7.add(r8)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            goto L1d
        L96:
            r7 = r4 & 2
            if (r7 == r5) goto La3
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            r7.<init>()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            r10.f27100e = r7     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            r4 = r4 | 2
        La3:
            java.util.List<Yi.t> r7 = r10.f27100e     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            Yi.t$a r8 = Yi.t.f27387y     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            ej.p r8 = r11.g(r8, r12)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            r7.add(r8)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            goto L1d
        Lb0:
            int r7 = r10.f27098c     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            r7 = r7 | r1
            r10.f27098c = r7     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            int r7 = r11.k()     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            r10.f27099d = r7     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L42 p109ej.j -> L45
            goto L1d
        Lbd:
            ej.j r12 = new ej.j     // Catch: java.lang.Throwable -> L3f
            java.lang.String r11 = r11.getMessage()     // Catch: java.lang.Throwable -> L3f
            r12.<init>(r11)     // Catch: java.lang.Throwable -> L3f
            r12.f57396a = r10     // Catch: java.lang.Throwable -> L3f
            throw r12     // Catch: java.lang.Throwable -> L3f
        Lc9:
            r11.f57396a = r10     // Catch: java.lang.Throwable -> L3f
            throw r11     // Catch: java.lang.Throwable -> L3f
        Lcc:
            r12 = r4 & 2
            if (r12 != r5) goto Ld8
            java.util.List<Yi.t> r12 = r10.f27100e
            java.util.List r12 = java.util.Collections.unmodifiableList(r12)
            r10.f27100e = r12
        Ld8:
            r12 = r4 & 4
            if (r12 != r6) goto Le4
            java.util.List<java.lang.Integer> r12 = r10.f27101f
            java.util.List r12 = java.util.Collections.unmodifiableList(r12)
            r10.f27101f = r12
        Le4:
            r2.i()     // Catch: java.io.IOException -> Le7 java.lang.Throwable -> Lee
        Le7:
            ej.c r12 = r0.c()
            r10.f27097b = r12
            goto Lf6
        Lee:
            r11 = move-exception
            ej.c r12 = r0.c()
            r10.f27097b = r12
            throw r11
        Lf6:
            r10.h()
            throw r11
        Lfa:
            r11 = r4 & 2
            if (r11 != r5) goto L106
            java.util.List<Yi.t> r11 = r10.f27100e
            java.util.List r11 = java.util.Collections.unmodifiableList(r11)
            r10.f27100e = r11
        L106:
            r11 = r4 & 4
            if (r11 != r6) goto L112
            java.util.List<java.lang.Integer> r11 = r10.f27101f
            java.util.List r11 = java.util.Collections.unmodifiableList(r11)
            r10.f27101f = r11
        L112:
            r2.i()     // Catch: java.io.IOException -> L115 java.lang.Throwable -> L11c
        L115:
            ej.c r11 = r0.c()
            r10.f27097b = r11
            goto L124
        L11c:
            r11 = move-exception
            ej.c r12 = r0.c()
            r10.f27097b = r12
            throw r11
        L124:
            r10.h()
            return
    }

    @Override // p109ej.p
    public final void a(p109ej.e r6) throws java.io.IOException {
            r5 = this;
            r5.getSerializedSize()
            ej.h$d$a r0 = new ej.h$d$a
            r0.<init>(r5)
            int r1 = r5.f27098c
            r2 = 1
            r1 = r1 & r2
            if (r1 != r2) goto L13
            int r1 = r5.f27099d
            r6.m(r2, r1)
        L13:
            r1 = 0
            r2 = r1
        L15:
            java.util.List<Yi.t> r3 = r5.f27100e
            int r3 = r3.size()
            if (r2 >= r3) goto L2c
            java.util.List<Yi.t> r3 = r5.f27100e
            java.lang.Object r3 = r3.get(r2)
            ej.p r3 = (p109ej.p) r3
            r4 = 2
            r6.o(r4, r3)
            int r2 = r2 + 1
            goto L15
        L2c:
            java.util.List<java.lang.Integer> r2 = r5.f27101f
            int r2 = r2.size()
            if (r1 >= r2) goto L48
            java.util.List<java.lang.Integer> r2 = r5.f27101f
            java.lang.Object r2 = r2.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r3 = 31
            r6.m(r3, r2)
            int r1 = r1 + 1
            goto L2c
        L48:
            r1 = 19000(0x4a38, float:2.6625E-41)
            r0.a(r1, r6)
            ej.c r5 = r5.f27097b
            r6.r(r5)
            return
    }

    @Override // p109ej.q
    public final p109ej.p getDefaultInstanceForType() {
            r0 = this;
            Yi.c r0 = Yi.c.f27095j
            return r0
    }

    @Override // p109ej.p
    public final int getSerializedSize() {
            r5 = this;
            int r0 = r5.f27103h
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r5.f27098c
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 != r1) goto L14
            int r0 = r5.f27099d
            int r0 = p109ej.e.b(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            r1 = r2
        L16:
            java.util.List<Yi.t> r3 = r5.f27100e
            int r3 = r3.size()
            r4 = 2
            if (r1 >= r3) goto L2f
            java.util.List<Yi.t> r3 = r5.f27100e
            java.lang.Object r3 = r3.get(r1)
            ej.p r3 = (p109ej.p) r3
            int r3 = p109ej.e.d(r4, r3)
            int r0 = r0 + r3
            int r1 = r1 + 1
            goto L16
        L2f:
            r1 = r2
        L30:
            java.util.List<java.lang.Integer> r3 = r5.f27101f
            int r3 = r3.size()
            if (r2 >= r3) goto L4c
            java.util.List<java.lang.Integer> r3 = r5.f27101f
            java.lang.Object r3 = r3.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r3 = p109ej.e.c(r3)
            int r1 = r1 + r3
            int r2 = r2 + 1
            goto L30
        L4c:
            int r0 = r0 + r1
            java.util.List<java.lang.Integer> r1 = r5.f27101f
            int r1 = r1.size()
            int r1 = r1 * r4
            int r1 = r1 + r0
            int r0 = r5.e()
            int r0 = r0 + r1
            ej.c r1 = r5.f27097b
            int r1 = r1.size()
            int r1 = r1 + r0
            r5.f27103h = r1
            return r1
    }

    @Override // p109ej.q
    public final boolean isInitialized() {
            r4 = this;
            byte r0 = r4.f27102g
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
            java.util.List<Yi.t> r3 = r4.f27100e
            int r3 = r3.size()
            if (r0 >= r3) goto L27
            java.util.List<Yi.t> r3 = r4.f27100e
            java.lang.Object r3 = r3.get(r0)
            Yi.t r3 = (Yi.t) r3
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L24
            r4.f27102g = r2
            return r2
        L24:
            int r0 = r0 + 1
            goto Lb
        L27:
            boolean r0 = r4.d()
            if (r0 != 0) goto L30
            r4.f27102g = r2
            return r2
        L30:
            r4.f27102g = r1
            return r1
    }

    @Override // p109ej.p
    public final ej.p.a newBuilderForType() {
            r0 = this;
            Yi.c$b r0 = new Yi.c$b
            r0.<init>()
            return r0
    }

    @Override // p109ej.p
    public final ej.p.a toBuilder() {
            r1 = this;
            Yi.c$b r0 = new Yi.c$b
            r0.<init>()
            r0.h(r1)
            return r0
    }
}
