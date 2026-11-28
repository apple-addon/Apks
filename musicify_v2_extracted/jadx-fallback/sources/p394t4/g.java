package p394t4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f75969A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Z3.InterfaceC2808p f75970B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public t4.g.b[] f75971C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long[][] f75972D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f75973E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public p176i4.b f75974F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w4.n.a f75975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f75976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f75977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3.K f75978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C3.K f75979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3.K f75980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3.K f75981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.ArrayDeque<D3.d.a> f75982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p394t4.j f75983i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.ArrayList f75984j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Uf.l0 f75985k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f75986m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f75987n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f75988o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C3.K f75989p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f75990q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f75991r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f75992s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f75993t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f75994u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f75995v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f75996x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f75997y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f75998z;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Z3.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f75999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t4.g.b[] f76000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f76001c;

        public a(long r1, t4.g.b[] r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.f75999a = r1
                r0.f76000b = r3
                r0.f76001c = r4
                return
        }

        @Override // Z3.F
        public final long getDurationUs() {
                r2 = this;
                long r0 = r2.f75999a
                return r0
        }

        @Override // Z3.F
        public final Z3.F.a getSeekPoints(long r20) {
                r19 = this;
                r0 = r19
                r1 = r20
                t4.g$b[] r3 = r0.f76000b
                int r4 = r3.length
                Z3.G r5 = Z3.G.f27979c
                if (r4 != 0) goto L11
                Z3.F$a r0 = new Z3.F$a
                r0.<init>(r5, r5)
                return r0
            L11:
                r4 = -1
                int r0 = r0.f76001c
                r8 = -1
                if (r0 == r4) goto L5b
                r10 = r3[r0]
                t4.o r10 = r10.f76003b
                int r11 = r10.a(r1)
                if (r11 != r4) goto L26
                int r11 = r10.b(r1)
            L26:
                if (r11 != r4) goto L2e
                Z3.F$a r0 = new Z3.F$a
                r0.<init>(r5, r5)
                return r0
            L2e:
                long[] r5 = r10.f76057f
                r12 = r5[r11]
                long[] r14 = r10.f76054c
                r15 = r14[r11]
                int r17 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
                if (r17 >= 0) goto L52
                r17 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r6 = r10.f76053b
                int r6 = r6 + (-1)
                if (r11 >= r6) goto L57
                int r1 = r10.b(r1)
                if (r1 == r4) goto L57
                if (r1 == r11) goto L57
                r5 = r5[r1]
                r8 = r14[r1]
                goto L59
            L52:
                r17 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            L57:
                r5 = r17
            L59:
                r1 = r12
                goto L67
            L5b:
                r17 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r15 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r5 = r17
            L67:
                r7 = 0
                r10 = r15
            L69:
                int r12 = r3.length
                if (r7 >= r12) goto Laf
                if (r7 == r0) goto Laa
                r12 = r3[r7]
                t4.o r12 = r12.f76003b
                int r13 = r12.a(r1)
                if (r13 != r4) goto L7c
                int r13 = r12.b(r1)
            L7c:
                long[] r14 = r12.f76054c
                if (r13 != r4) goto L83
                r19 = r5
                goto L8b
            L83:
                r19 = r5
                r4 = r14[r13]
                long r10 = java.lang.Math.min(r4, r10)
            L8b:
                int r4 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
                if (r4 == 0) goto La6
                r5 = r19
                int r4 = r12.a(r5)
                r15 = -1
                if (r4 != r15) goto L9c
                int r4 = r12.b(r5)
            L9c:
                if (r4 != r15) goto L9f
                goto Lab
            L9f:
                r12 = r14[r4]
                long r8 = java.lang.Math.min(r12, r8)
                goto Lab
            La6:
                r15 = -1
                r5 = r19
                goto Lab
            Laa:
                r15 = r4
            Lab:
                int r7 = r7 + 1
                r4 = r15
                goto L69
            Laf:
                Z3.G r0 = new Z3.G
                r0.<init>(r1, r10)
                int r1 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
                if (r1 != 0) goto Lbe
                Z3.F$a r1 = new Z3.F$a
                r1.<init>(r0, r0)
                return r1
            Lbe:
                Z3.G r1 = new Z3.G
                r1.<init>(r5, r8)
                Z3.F$a r2 = new Z3.F$a
                r2.<init>(r0, r1)
                return r2
        }

        @Override // Z3.F
        public final boolean isSeekable() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p394t4.l f76002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p394t4.o f76003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Z3.M f76004c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Z3.N f76005d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f76006e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p509z3.r f76007f;

        public b(p394t4.l r1, p394t4.o r2, Z3.M r3) {
                r0 = this;
                r0.<init>()
                r0.f76002a = r1
                r0.f76003b = r2
                r0.f76004c = r3
                z3.r r1 = r1.f76026g
                java.lang.String r1 = r1.f86915o
                java.lang.String r2 = "audio/true-hd"
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L1b
                Z3.N r1 = new Z3.N
                r1.<init>()
                goto L1c
            L1b:
                r1 = 0
            L1c:
                r0.f76005d = r1
                return
        }
    }

    static {
            return
    }

    public g(w4.n.a r2, int r3) {
            r1 = this;
            r1.<init>()
            r1.f75975a = r2
            r1.f75976b = r3
            r2 = r3 & 256(0x100, float:3.59E-43)
            r0 = 0
            if (r2 == 0) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = r0
        Lf:
            r1.f75977c = r2
            Uf.E$b r2 = Uf.E.f22670b
            Uf.l0 r2 = Uf.l0.f22820e
            r1.f75985k = r2
            r2 = r3 & 4
            if (r2 == 0) goto L1d
            r2 = 3
            goto L1e
        L1d:
            r2 = r0
        L1e:
            r1.l = r2
            t4.j r2 = new t4.j
            r2.<init>()
            r1.f75983i = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f75984j = r2
            C3.K r2 = new C3.K
            r3 = 16
            r2.<init>(r3)
            r1.f75981g = r2
            java.util.ArrayDeque r2 = new java.util.ArrayDeque
            r2.<init>()
            r1.f75982h = r2
            C3.K r2 = new C3.K
            byte[] r3 = D3.g.f2557a
            r2.<init>(r3)
            r1.f75978d = r2
            C3.K r2 = new C3.K
            r3 = 6
            r2.<init>(r3)
            r1.f75979e = r2
            C3.K r2 = new C3.K
            r2.<init>()
            r1.f75980f = r2
            r2 = -1
            r1.f75990q = r2
            Z3.p$a r2 = Z3.InterfaceC2808p.f28120q
            r1.f75970B = r2
            t4.g$b[] r2 = new t4.g.b[r0]
            r1.f75971C = r2
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r3) {
            r2 = this;
            int r0 = r2.f75976b
            r0 = r0 & 16
            if (r0 != 0) goto Le
            w4.o r0 = new w4.o
            w4.n$a r1 = r2.f75975a
            r0.<init>(r3, r1)
            r3 = r0
        Le:
            r2.f75970B = r3
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.f75976b
            r0 = r0 & 2
            r1 = 1
            r2 = 0
            if (r0 == 0) goto La
            r0 = r1
            goto Lb
        La:
            r0 = r2
        Lb:
            Z3.J r4 = p394t4.k.b(r4, r2, r0)
            if (r4 == 0) goto L16
            Uf.l0 r0 = Uf.E.E(r4)
            goto L1a
        L16:
            Uf.E$b r0 = Uf.E.f22670b
            Uf.l0 r0 = Uf.l0.f22820e
        L1a:
            r3.f75985k = r0
            if (r4 != 0) goto L1f
            return r1
        L1f:
            return r2
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r48, Z3.E r49) throws java.io.IOException {
            r47 = this;
            r0 = r47
            r1 = r48
            r2 = r49
            r4 = 3
            r6 = 0
            r7 = 2
            r8 = 4
            r9 = 1
            boolean r10 = r0.f75977c
            if (r10 == 0) goto L17
            boolean r10 = r0.f75998z
            if (r10 == 0) goto L17
        L13:
            r19 = -1
            goto L790
        L17:
            int r10 = r0.l
            java.util.ArrayDeque<D3.d$a> r12 = r0.f75982h
            C3.K r14 = r0.f75980f
            int r15 = r0.f75976b
            r16 = -1
            r13 = 0
            r20 = r12
            if (r10 == 0) goto L57e
            r21 = 262144(0x40000, double:1.295163E-318)
            if (r10 == r9) goto L4c4
            r23 = 8
            if (r10 == r7) goto L262
            if (r10 != r4) goto L25c
            java.util.ArrayList r3 = r0.f75984j
            t4.j r10 = r0.f75983i
            int r14 = r10.f76015b
            if (r14 == 0) goto L234
            if (r14 == r9) goto L200
            java.util.ArrayList r15 = r10.f76014a
            r25 = 8
            r5 = 2817(0xb01, float:3.947E-42)
            r12 = 2816(0xb00, float:3.946E-42)
            r11 = 2192(0x890, float:3.072E-42)
            if (r14 == r7) goto L182
            if (r14 != r4) goto L17c
            long r17 = r1.getPosition()
            long r20 = r1.getLength()
            long r22 = r1.getPosition()
            long r20 = r20 - r22
            int r10 = r10.f76016c
            long r9 = (long) r10
            long r9 = r20 - r9
            int r9 = (int) r9
            C3.K r10 = new C3.K
            r10.<init>(r9)
            byte[] r14 = r10.f1638a
            r1.readFully(r14, r6, r9)
            r1 = r6
        L68:
            int r9 = r15.size()
            if (r1 >= r9) goto L175
            java.lang.Object r9 = r15.get(r1)
            t4.j$a r9 = (t4.j.a) r9
            long r6 = r9.f76017a
            long r6 = r6 - r17
            int r6 = (int) r6
            r10.N(r6)
            r10.O(r8)
            int r6 = r10.o()
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r14 = r10.y(r6, r7)
            int r21 = r14.hashCode()
            r31 = r8
            switch(r21) {
                case -1711564334: goto Lc1;
                case -1332107749: goto Lb6;
                case -1251387154: goto Lab;
                case -830665521: goto La0;
                case 1760745220: goto L94;
                default: goto L92;
            }
        L92:
            r8 = -1
            goto Lcb
        L94:
            java.lang.String r8 = "Super_SlowMotion_BGM"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto L9d
            goto Lc9
        L9d:
            r8 = r31
            goto Lcb
        La0:
            java.lang.String r8 = "Super_SlowMotion_Deflickering_On"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto La9
            goto Lc9
        La9:
            r8 = r4
            goto Lcb
        Lab:
            java.lang.String r8 = "Super_SlowMotion_Data"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto Lb4
            goto Lc9
        Lb4:
            r8 = 2
            goto Lcb
        Lb6:
            java.lang.String r8 = "Super_SlowMotion_Edit_Data"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto Lbf
            goto Lc9
        Lbf:
            r8 = 1
            goto Lcb
        Lc1:
            java.lang.String r8 = "SlowMotion_Data"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto Lca
        Lc9:
            goto L92
        Lca:
            r8 = 0
        Lcb:
            switch(r8) {
                case 0: goto Ldf;
                case 1: goto Ldc;
                case 2: goto Lda;
                case 3: goto Ld7;
                case 4: goto Ld5;
                default: goto Lce;
            }
        Lce:
            java.lang.String r0 = "Invalid SEF name"
            z3.B r0 = p509z3.B.a(r13, r0)
            throw r0
        Ld5:
            r8 = r5
            goto Le0
        Ld7:
            r8 = 2820(0xb04, float:3.952E-42)
            goto Le0
        Lda:
            r8 = r12
            goto Le0
        Ldc:
            r8 = 2819(0xb03, float:3.95E-42)
            goto Le0
        Ldf:
            r8 = r11
        Le0:
            int r6 = r6 + 8
            int r9 = r9.f76018b
            int r9 = r9 - r6
            if (r8 == r11) goto Lfd
            if (r8 == r12) goto Lfa
            if (r8 == r5) goto Lfa
            r14 = 2819(0xb03, float:3.95E-42)
            if (r8 == r14) goto Lfa
            r6 = 2820(0xb04, float:3.952E-42)
            if (r8 != r6) goto Lf4
            goto Lfa
        Lf4:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        Lfa:
            r28 = 1
            goto L16d
        Lfd:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.String r7 = r10.y(r9, r7)
            Tf.q r8 = p394t4.j.f76013e
            java.util.List r7 = r8.b(r7)
            r8 = 0
        L10d:
            int r9 = r7.size()
            if (r8 >= r9) goto L164
            java.lang.Object r9 = r7.get(r8)
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            Tf.q r14 = p394t4.j.f76012d
            java.util.List r9 = r14.b(r9)
            int r14 = r9.size()
            if (r14 != r4) goto L15f
            r14 = 0
            java.lang.Object r21 = r9.get(r14)     // Catch: java.lang.NumberFormatException -> L159
            java.lang.String r21 = (java.lang.String) r21     // Catch: java.lang.NumberFormatException -> L159
            long r34 = java.lang.Long.parseLong(r21)     // Catch: java.lang.NumberFormatException -> L159
            r14 = 1
            java.lang.Object r21 = r9.get(r14)     // Catch: java.lang.NumberFormatException -> L159
            java.lang.String r21 = (java.lang.String) r21     // Catch: java.lang.NumberFormatException -> L159
            long r36 = java.lang.Long.parseLong(r21)     // Catch: java.lang.NumberFormatException -> L159
            r14 = 2
            java.lang.Object r9 = r9.get(r14)     // Catch: java.lang.NumberFormatException -> L159
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.NumberFormatException -> L159
            int r9 = java.lang.Integer.parseInt(r9)     // Catch: java.lang.NumberFormatException -> L159
            r28 = 1
            int r9 = r9 + (-1)
            int r33 = r28 << r9
            o4.b$a r32 = new o4.b$a     // Catch: java.lang.NumberFormatException -> L159
            r32.<init>(r33, r34, r36)     // Catch: java.lang.NumberFormatException -> L159
            r9 = r32
            r6.add(r9)     // Catch: java.lang.NumberFormatException -> L159
            int r8 = r8 + 1
            goto L10d
        L159:
            r0 = move-exception
            z3.B r0 = p509z3.B.a(r0, r13)
            throw r0
        L15f:
            z3.B r0 = p509z3.B.a(r13, r13)
            throw r0
        L164:
            o4.b r7 = new o4.b
            r7.<init>(r6)
            r3.add(r7)
            goto Lfa
        L16d:
            int r1 = r1 + 1
            r8 = r31
            r6 = 0
            r7 = 2
            goto L68
        L175:
            r6 = 0
            r2.f27974a = r6
        L179:
            r14 = 1
            goto L24b
        L17c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L182:
            long r6 = r1.getLength()
            int r3 = r10.f76016c
            int r3 = r3 + (-20)
            C3.K r8 = new C3.K
            r8.<init>(r3)
            byte[] r9 = r8.f1638a
            r14 = 0
            r1.readFully(r9, r14, r3)
            r1 = 0
        L196:
            int r9 = r3 / 12
            if (r1 >= r9) goto L1e5
            r14 = 2
            r8.O(r14)
            short r9 = r8.q()
            if (r9 == r11) goto L1ba
            if (r9 == r12) goto L1ba
            if (r9 == r5) goto L1ba
            r14 = 2819(0xb03, float:3.95E-42)
            r13 = 2820(0xb04, float:3.952E-42)
            if (r9 == r14) goto L1be
            if (r9 == r13) goto L1be
            r9 = r25
            r8.O(r9)
            r17 = r6
        L1b7:
            r28 = 1
            goto L1d8
        L1ba:
            r13 = 2820(0xb04, float:3.952E-42)
            r14 = 2819(0xb03, float:3.95E-42)
        L1be:
            int r9 = r10.f76016c
            r17 = r6
            long r5 = (long) r9
            long r6 = r17 - r5
            int r5 = r8.o()
            long r11 = (long) r5
            long r6 = r6 - r11
            int r5 = r8.o()
            t4.j$a r11 = new t4.j$a
            r11.<init>(r6, r5)
            r15.add(r11)
            goto L1b7
        L1d8:
            int r1 = r1 + 1
            r6 = r17
            r5 = 2817(0xb01, float:3.947E-42)
            r11 = 2192(0x890, float:3.072E-42)
            r12 = 2816(0xb00, float:3.946E-42)
            r25 = 8
            goto L196
        L1e5:
            boolean r1 = r15.isEmpty()
            if (r1 == 0) goto L1f1
            r6 = 0
            r2.f27974a = r6
            r14 = 0
            goto L179
        L1f1:
            r10.f76015b = r4
            r14 = 0
            java.lang.Object r1 = r15.get(r14)
            t4.j$a r1 = (t4.j.a) r1
            long r3 = r1.f76017a
            r2.f27974a = r3
            goto L179
        L200:
            r14 = r6
            C3.K r3 = new C3.K
            r9 = 8
            r3.<init>(r9)
            byte[] r4 = r3.f1638a
            r1.readFully(r4, r14, r9)
            int r4 = r3.o()
            int r4 = r4 + r9
            r10.f76016c = r4
            int r3 = r3.m()
            r4 = 1397048916(0x53454654, float:8.472885E11)
            if (r3 == r4) goto L223
            r6 = 0
            r2.f27974a = r6
            goto L179
        L223:
            long r3 = r1.getPosition()
            int r1 = r10.f76016c
            int r1 = r1 + (-12)
            long r5 = (long) r1
            long r3 = r3 - r5
            r2.f27974a = r3
            r14 = 2
            r10.f76015b = r14
            goto L179
        L234:
            long r3 = r1.getLength()
            int r1 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r1 == 0) goto L244
            int r1 = (r3 > r23 ? 1 : (r3 == r23 ? 0 : -1))
            if (r1 >= 0) goto L241
            goto L244
        L241:
            long r3 = r3 - r23
            goto L246
        L244:
            r3 = 0
        L246:
            r2.f27974a = r3
            r14 = 1
            r10.f76015b = r14
        L24b:
            long r1 = r2.f27974a
            r26 = 0
            int r1 = (r1 > r26 ? 1 : (r1 == r26 ? 0 : -1))
            if (r1 != 0) goto L259
            r1 = 0
            r0.l = r1
            r0.f75988o = r1
            return r14
        L259:
            r10 = r14
            goto L577
        L25c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L262:
            r31 = r8
            long r4 = r1.getPosition()
            int r6 = r0.f75990q
            r7 = -1
            if (r6 != r7) goto L2ea
            r8 = -1
            r9 = -1
            r10 = 1
            r11 = 1
            r12 = 0
            r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r32 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r34 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r36 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L286:
            t4.g$b[] r6 = r0.f75971C
            int r7 = r6.length
            if (r12 >= r7) goto L2d1
            r6 = r6[r12]
            int r7 = r6.f76006e
            t4.o r6 = r6.f76003b
            int r3 = r6.f76053b
            if (r7 != r3) goto L298
        L295:
            r28 = 1
            goto L2ce
        L298:
            long[] r3 = r6.f76054c
            r39 = r3[r7]
            long[][] r3 = r0.f75972D
            r3.getClass()
            r3 = r3[r12]
            r6 = r3[r7]
            long r39 = r39 - r4
            r26 = 0
            int r3 = (r39 > r26 ? 1 : (r39 == r26 ? 0 : -1))
            if (r3 < 0) goto L2b4
            int r3 = (r39 > r21 ? 1 : (r39 == r21 ? 0 : -1))
            if (r3 < 0) goto L2b2
            goto L2b4
        L2b2:
            r3 = 0
            goto L2b5
        L2b4:
            r3 = 1
        L2b5:
            if (r3 != 0) goto L2b9
            if (r11 != 0) goto L2bf
        L2b9:
            if (r3 != r11) goto L2c5
            int r18 = (r39 > r34 ? 1 : (r39 == r34 ? 0 : -1))
            if (r18 >= 0) goto L2c5
        L2bf:
            r11 = r3
            r32 = r6
            r9 = r12
            r34 = r39
        L2c5:
            int r18 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r18 >= 0) goto L295
            r10 = r3
            r16 = r6
            r8 = r12
            goto L295
        L2ce:
            int r12 = r12 + 1
            goto L286
        L2d1:
            int r3 = (r16 > r36 ? 1 : (r16 == r36 ? 0 : -1))
            if (r3 == 0) goto L2e0
            if (r10 == 0) goto L2e0
            r6 = 10485760(0xa00000, double:5.180654E-317)
            long r16 = r16 + r6
            int r3 = (r32 > r16 ? 1 : (r32 == r16 ? 0 : -1))
            if (r3 >= 0) goto L2e1
        L2e0:
            r8 = r9
        L2e1:
            r0.f75990q = r8
            r7 = -1
            if (r8 != r7) goto L2ea
            r19 = r7
            goto L790
        L2ea:
            t4.g$b[] r3 = r0.f75971C
            int r6 = r0.f75990q
            r3 = r3[r6]
            Z3.M r6 = r3.f76004c
            int r7 = r3.f76006e
            t4.o r8 = r3.f76003b
            long[] r9 = r8.f76054c
            r9 = r9[r7]
            long r11 = r0.f75969A
            long r9 = r9 + r11
            int[] r11 = r8.f76055d
            r12 = r11[r7]
            long r4 = r9 - r4
            int r13 = r0.f75991r
            r16 = r4
            long r4 = (long) r13
            long r4 = r16 + r4
            r26 = 0
            int r13 = (r4 > r26 ? 1 : (r4 == r26 ? 0 : -1))
            if (r13 < 0) goto L314
            int r13 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r13 < 0) goto L318
        L314:
            r28 = 1
            goto L4c1
        L318:
            t4.l r2 = r3.f76002a
            int r9 = r2.f76027h
            r10 = 1
            if (r9 != r10) goto L323
            long r4 = r4 + r23
            int r12 = r12 + (-8)
        L323:
            int r4 = (int) r4
            r1.skipFully(r4)
            z3.r r4 = r2.f76026g
            java.lang.String r5 = r4.f86915o
            java.lang.String r9 = "video/avc"
            boolean r5 = java.util.Objects.equals(r5, r9)
            java.lang.String r9 = r4.f86915o
            if (r5 == 0) goto L33c
            r5 = r15 & 32
            if (r5 == 0) goto L33a
            goto L348
        L33a:
            r10 = 1
            goto L34a
        L33c:
            java.lang.String r5 = "video/hevc"
            boolean r5 = java.util.Objects.equals(r9, r5)
            if (r5 == 0) goto L33a
            r5 = r15 & 128(0x80, float:1.8E-43)
            if (r5 == 0) goto L33a
        L348:
            r10 = 1
            goto L34c
        L34a:
            r0.f75994u = r10
        L34c:
            int r2 = r2.f76030k
            Z3.N r5 = r3.f76005d
            if (r2 == 0) goto L3e7
            C3.K r9 = r0.f75979e
            byte[] r13 = r9.f1638a
            r29 = 0
            r13[r29] = r29
            r13[r10] = r29
            r30 = 2
            r13[r30] = r29
            int r10 = 4 - r2
            int r12 = r12 + r10
        L363:
            int r14 = r0.f75992s
            if (r14 >= r12) goto L3e4
            int r14 = r0.f75993t
            if (r14 != 0) goto L3cd
            boolean r14 = r0.f75994u
            if (r14 != 0) goto L384
            int r14 = D3.g.e(r4)
            int r14 = r14 + r2
            r15 = r11[r7]
            r16 = r2
            int r2 = r0.f75991r
            int r15 = r15 - r2
            if (r14 > r15) goto L386
            int r2 = D3.g.e(r4)
            int r14 = r16 + r2
            goto L389
        L384:
            r16 = r2
        L386:
            r14 = r16
            r2 = 0
        L389:
            r1.readFully(r13, r10, r14)
            int r15 = r0.f75991r
            int r15 = r15 + r14
            r0.f75991r = r15
            r14 = 0
            r9.N(r14)
            int r15 = r9.m()
            if (r15 < 0) goto L3c5
            int r15 = r15 - r2
            r0.f75993t = r15
            C3.K r15 = r0.f75978d
            r15.N(r14)
            r14 = r31
            r6.b(r14, r15)
            int r15 = r0.f75992s
            int r15 = r15 + r14
            r0.f75992s = r15
            if (r2 <= 0) goto L3c0
            r6.b(r2, r9)
            int r14 = r0.f75992s
            int r14 = r14 + r2
            r0.f75992s = r14
            boolean r2 = D3.g.d(r13, r2, r4)
            if (r2 == 0) goto L3c0
            r14 = 1
            r0.f75994u = r14
        L3c0:
            r2 = r16
            r31 = 4
            goto L363
        L3c5:
            java.lang.String r0 = "Invalid NAL length"
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L3cd:
            r16 = r2
            r2 = 0
            int r14 = r6.a(r1, r14, r2)
            int r2 = r0.f75991r
            int r2 = r2 + r14
            r0.f75991r = r2
            int r2 = r0.f75992s
            int r2 = r2 + r14
            r0.f75992s = r2
            int r2 = r0.f75993t
            int r2 = r2 - r14
            r0.f75993t = r2
            goto L3c0
        L3e4:
            r10 = r12
            goto L475
        L3e7:
            java.lang.String r2 = "audio/ac4"
            boolean r2 = r2.equals(r9)
            if (r2 == 0) goto L403
            int r2 = r0.f75992s
            if (r2 != 0) goto L400
            Z3.C2795c.a(r12, r14)
            r9 = 7
            r6.b(r9, r14)
            int r2 = r0.f75992s
            int r2 = r2 + r9
            r0.f75992s = r2
            goto L401
        L400:
            r9 = 7
        L401:
            int r12 = r12 + r9
            goto L45a
        L403:
            z3.r r2 = r3.f76007f
            if (r2 == 0) goto L455
            java.lang.String r2 = "audio/mpeg"
            boolean r2 = java.util.Objects.equals(r9, r2)
            if (r2 == 0) goto L455
            z3.r r2 = r3.f76007f
            r4 = 4
            r14.K(r4)
            byte[] r9 = r14.f1638a
            r10 = 0
            r1.peekFully(r9, r10, r4)
            r1.resetPeekPosition()
            Z3.D$a r4 = new Z3.D$a
            r4.<init>()
            int r9 = r14.m()
            boolean r9 = r4.a(r9)
            if (r9 == 0) goto L44c
            java.lang.String r9 = r2.f86915o
            java.lang.String r10 = r4.f27968b
            boolean r9 = java.util.Objects.equals(r9, r10)
            if (r9 != 0) goto L44c
            z3.r$a r2 = r2.a()
            java.lang.String r4 = r4.f27968b
            r4.getClass()
            java.lang.String r4 = p509z3.A.n(r4)
            r2.f86959n = r4
            z3.r r4 = new z3.r
            r4.<init>(r2)
            r2 = r4
        L44c:
            Z3.M r4 = r3.f76004c
            r4.f(r2)
            r2 = 0
            r3.f76007f = r2
            goto L45a
        L455:
            if (r5 == 0) goto L45a
            r5.c(r1)
        L45a:
            int r2 = r0.f75992s
            if (r2 >= r12) goto L3e4
            int r2 = r12 - r2
            r14 = 0
            int r2 = r6.a(r1, r2, r14)
            int r4 = r0.f75991r
            int r4 = r4 + r2
            r0.f75991r = r4
            int r4 = r0.f75992s
            int r4 = r4 + r2
            r0.f75992s = r4
            int r4 = r0.f75993t
            int r4 = r4 - r2
            r0.f75993t = r4
            goto L45a
        L475:
            long[] r1 = r8.f76057f
            r41 = r1[r7]
            int[] r1 = r8.f76058g
            r1 = r1[r7]
            boolean r2 = r0.f75994u
            if (r2 != 0) goto L484
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            r1 = r1 | r2
        L484:
            r9 = r1
            if (r5 == 0) goto L4a5
            r45 = 0
            r46 = 0
            r39 = r5
            r40 = r6
            r43 = r9
            r44 = r10
            r39.b(r40, r41, r43, r44, r45, r46)
            r1 = r39
            r28 = 1
            int r7 = r7 + 1
            int r2 = r8.f76053b
            if (r7 != r2) goto L4ae
            r2 = 0
            r1.a(r6, r2)
            goto L4ae
        L4a5:
            r7 = r41
            r28 = 1
            r11 = 0
            r12 = 0
            r6.e(r7, r9, r10, r11, r12)
        L4ae:
            int r1 = r3.f76006e
            int r1 = r1 + 1
            r3.f76006e = r1
            r7 = -1
            r0.f75990q = r7
            r14 = 0
            r0.f75991r = r14
            r0.f75992s = r14
            r0.f75993t = r14
            r0.f75994u = r14
            return r14
        L4c1:
            r2.f27974a = r9
            return r28
        L4c4:
            r9 = 7
            long r5 = r0.f75987n
            int r3 = r0.f75988o
            long r7 = (long) r3
            long r5 = r5 - r7
            long r7 = r1.getPosition()
            long r7 = r7 + r5
            C3.K r3 = r0.f75989p
            if (r3 == 0) goto L538
            byte[] r10 = r3.f1638a
            int r11 = r0.f75988o
            int r5 = (int) r5
            r1.readFully(r10, r11, r5)
            int r5 = r0.f75986m
            r6 = 1718909296(0x66747970, float:2.8862439E23)
            if (r5 != r6) goto L51f
            r14 = 1
            r0.f75995v = r14
            r5 = 8
            r3.N(r5)
            int r5 = r3.m()
            r6 = 1903435808(0x71742020, float:1.2088509E30)
            r10 = 1751476579(0x68656963, float:4.333464E24)
            if (r5 == r10) goto L4fd
            if (r5 == r6) goto L4fb
            r5 = 0
            goto L4fe
        L4fb:
            r5 = 1
            goto L4fe
        L4fd:
            r5 = 2
        L4fe:
            if (r5 == 0) goto L501
            goto L51c
        L501:
            r14 = 4
            r3.O(r14)
        L505:
            int r5 = r3.a()
            if (r5 <= 0) goto L51b
            int r5 = r3.m()
            if (r5 == r10) goto L517
            if (r5 == r6) goto L515
            r5 = 0
            goto L518
        L515:
            r5 = 1
            goto L518
        L517:
            r5 = 2
        L518:
            if (r5 == 0) goto L505
            goto L51c
        L51b:
            r5 = 0
        L51c:
            r0.f75973E = r5
            goto L54e
        L51f:
            boolean r5 = r20.isEmpty()
            if (r5 != 0) goto L54e
            java.lang.Object r5 = r20.peek()
            D3.d$a r5 = (D3.d.a) r5
            D3.d$b r6 = new D3.d$b
            int r10 = r0.f75986m
            r6.<init>(r10, r3)
            java.util.ArrayList r3 = r5.f2549c
            r3.add(r6)
            goto L54e
        L538:
            boolean r3 = r0.f75995v
            if (r3 != 0) goto L546
            int r3 = r0.f75986m
            r10 = 1835295092(0x6d646174, float:4.4175247E27)
            if (r3 != r10) goto L546
            r14 = 1
            r0.f75973E = r14
        L546:
            int r3 = (r5 > r21 ? 1 : (r5 == r21 ? 0 : -1))
            if (r3 >= 0) goto L550
            int r3 = (int) r5
            r1.skipFully(r3)
        L54e:
            r3 = 0
            goto L558
        L550:
            long r10 = r1.getPosition()
            long r10 = r10 + r5
            r2.f27974a = r10
            r3 = 1
        L558:
            r0.f(r7)
            boolean r5 = r0.w
            if (r5 == 0) goto L56a
            r14 = 1
            r0.f75997y = r14
            long r5 = r0.f75996x
            r2.f27974a = r5
            r14 = 0
            r0.w = r14
            r3 = 1
        L56a:
            if (r3 == 0) goto L573
            int r3 = r0.l
            r14 = 2
            if (r3 == r14) goto L573
            r3 = 1
            goto L574
        L573:
            r3 = 0
        L574:
            if (r3 == 0) goto L578
            r10 = 1
        L577:
            return r10
        L578:
            r6 = 0
            r7 = 2
            r8 = 4
            r9 = 1
            goto L17
        L57e:
            r10 = r9
            r9 = 7
            int r3 = r0.f75988o
            C3.K r5 = r0.f75981g
            if (r3 != 0) goto L5f0
            byte[] r3 = r5.f1638a
            r6 = 0
            r7 = 8
            boolean r3 = r1.readFully(r3, r6, r7, r10)
            if (r3 != 0) goto L5d9
            int r3 = r0.f75973E
            r7 = 2
            if (r3 != r7) goto L5d0
            r3 = r15 & 2
            if (r3 == 0) goto L5d0
            Z3.p r3 = r0.f75970B
            r8 = 4
            Z3.M r3 = r3.track(r6, r8)
            i4.b r5 = r0.f75974F
            if (r5 != 0) goto L5a7
            r13 = 0
            goto L5b1
        L5a7:
            z3.z r13 = new z3.z
            r14 = 1
            z3.z$a[] r10 = new z3.z.a[r14]
            r10[r6] = r5
            r13.<init>(r10)
        L5b1:
            z3.r$a r5 = new z3.r$a
            r5.<init>()
            r5.f86957k = r13
            J3.C1365w.a(r5, r3)
            Z3.p r3 = r0.f75970B
            r3.endTracks()
            Z3.p r3 = r0.f75970B
            Z3.F$b r5 = new Z3.F$b
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.<init>(r10)
            r3.b(r5)
            goto L5d1
        L5d0:
            r8 = 4
        L5d1:
            r6 = 8
            r10 = 1
            r14 = 0
            r29 = 0
            goto L78c
        L5d9:
            r3 = 8
            r7 = 2
            r8 = 4
            r0.f75988o = r3
            r6 = 0
            r5.N(r6)
            long r10 = r5.C()
            r0.f75987n = r10
            int r3 = r5.m()
            r0.f75986m = r3
            goto L5f2
        L5f0:
            r7 = 2
            r8 = 4
        L5f2:
            long r10 = r0.f75987n
            r12 = 1
            int r3 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r3 != 0) goto L60d
            byte[] r3 = r5.f1638a
            r6 = 8
            r1.readFully(r3, r6, r6)
            int r3 = r0.f75988o
            int r3 = r3 + r6
            r0.f75988o = r3
            long r10 = r5.G()
            r0.f75987n = r10
            goto L634
        L60d:
            r26 = 0
            int r3 = (r10 > r26 ? 1 : (r10 == r26 ? 0 : -1))
            if (r3 != 0) goto L634
            long r10 = r1.getLength()
            int r3 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r3 != 0) goto L625
            java.lang.Object r3 = r20.peek()
            D3.d$a r3 = (D3.d.a) r3
            if (r3 == 0) goto L625
            long r10 = r3.f2548b
        L625:
            int r3 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r3 == 0) goto L634
            long r12 = r1.getPosition()
            long r10 = r10 - r12
            int r3 = r0.f75988o
            long r12 = (long) r3
            long r10 = r10 + r12
            r0.f75987n = r10
        L634:
            long r10 = r0.f75987n
            int r3 = r0.f75988o
            long r12 = (long) r3
            int r6 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r6 >= 0) goto L652
            int r6 = r0.f75986m
            r10 = 1718773093(0x66726565, float:2.8617077E23)
            if (r6 != r10) goto L64b
            r6 = 8
            if (r3 != r6) goto L64b
            r0.f75987n = r12
            goto L652
        L64b:
            java.lang.String r0 = "Atom size less than header length (unsupported)."
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L652:
            int r6 = r0.f75986m
            r10 = 1836019574(0x6d6f6f76, float:4.631354E27)
            r11 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r6 == r10) goto L67c
            r10 = 1953653099(0x7472616b, float:7.681346E31)
            if (r6 == r10) goto L67c
            r10 = 1835297121(0x6d646961, float:4.4181236E27)
            if (r6 == r10) goto L67c
            r10 = 1835626086(0x6d696e66, float:4.515217E27)
            if (r6 == r10) goto L67c
            r10 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r6 == r10) goto L67c
            r10 = 1701082227(0x65647473, float:6.742798E22)
            if (r6 == r10) goto L67c
            if (r6 == r11) goto L67c
            r10 = 1635284069(0x61787465, float:2.8644873E20)
            if (r6 != r10) goto L67f
        L67c:
            r10 = 1
            goto L73d
        L67f:
            r10 = 1835296868(0x6d646864, float:4.418049E27)
            if (r6 == r10) goto L6d9
            r10 = 1836476516(0x6d766864, float:4.7662196E27)
            if (r6 == r10) goto L6d9
            r10 = 1751411826(0x68646c72, float:4.3148E24)
            if (r6 == r10) goto L6d9
            r10 = 1937011556(0x73747364, float:1.9367383E31)
            if (r6 == r10) goto L6d9
            r10 = 1937011827(0x73747473, float:1.9367711E31)
            if (r6 == r10) goto L6d9
            r10 = 1937011571(0x73747373, float:1.9367401E31)
            if (r6 == r10) goto L6d9
            r10 = 1668576371(0x63747473, float:4.5093966E21)
            if (r6 == r10) goto L6d9
            r10 = 1701606260(0x656c7374, float:6.9788014E22)
            if (r6 == r10) goto L6d9
            r10 = 1937011555(0x73747363, float:1.9367382E31)
            if (r6 == r10) goto L6d9
            r10 = 1937011578(0x7374737a, float:1.936741E31)
            if (r6 == r10) goto L6d9
            r10 = 1937013298(0x73747a32, float:1.9369489E31)
            if (r6 == r10) goto L6d9
            r10 = 1937007471(0x7374636f, float:1.9362445E31)
            if (r6 == r10) goto L6d9
            r10 = 1668232756(0x636f3634, float:4.4126776E21)
            if (r6 == r10) goto L6d9
            r10 = 1953196132(0x746b6864, float:7.46037E31)
            if (r6 == r10) goto L6d9
            r10 = 1718909296(0x66747970, float:2.8862439E23)
            if (r6 == r10) goto L6d9
            r10 = 1969517665(0x75647461, float:2.8960062E32)
            if (r6 == r10) goto L6d9
            r10 = 1801812339(0x6b657973, float:2.7741754E26)
            if (r6 == r10) goto L6d9
            r10 = 1768715124(0x696c7374, float:1.7865732E25)
            if (r6 != r10) goto L6dc
        L6d9:
            r6 = 8
            goto L70e
        L6dc:
            long r5 = r1.getPosition()
            int r3 = r0.f75988o
            long r10 = (long) r3
            long r36 = r5 - r10
            int r3 = r0.f75986m
            r5 = 1836086884(0x6d707664, float:4.6512205E27)
            if (r3 != r5) goto L702
            i4.b r33 = new i4.b
            long r40 = r36 + r10
            long r5 = r0.f75987n
            long r42 = r5 - r10
            r34 = 0
            r38 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r33.<init>(r34, r36, r38, r40, r42)
            r3 = r33
            r0.f75974F = r3
        L702:
            r3 = 0
            r0.f75989p = r3
            r14 = 1
            r0.l = r14
            r10 = r14
        L709:
            r6 = 8
        L70b:
            r14 = 0
            goto L78a
        L70e:
            if (r3 != r6) goto L712
            r3 = 1
            goto L713
        L712:
            r3 = 0
        L713:
            F3.m.y(r3)
            long r10 = r0.f75987n
            r12 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r3 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r3 > 0) goto L721
            r3 = 1
            goto L722
        L721:
            r3 = 0
        L722:
            F3.m.y(r3)
            C3.K r3 = new C3.K
            long r10 = r0.f75987n
            int r6 = (int) r10
            r3.<init>(r6)
            byte[] r5 = r5.f1638a
            byte[] r6 = r3.f1638a
            r10 = 8
            r14 = 0
            java.lang.System.arraycopy(r5, r14, r6, r14, r10)
            r0.f75989p = r3
            r10 = 1
            r0.l = r10
            goto L709
        L73d:
            long r5 = r1.getPosition()
            long r12 = r0.f75987n
            long r5 = r5 + r12
            int r3 = r0.f75988o
            r16 = r5
            long r4 = (long) r3
            long r7 = r16 - r4
            int r3 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r3 == 0) goto L76a
            int r3 = r0.f75986m
            if (r3 != r11) goto L76a
            r6 = 8
            r14.K(r6)
            byte[] r3 = r14.f1638a
            r4 = 0
            r1.peekFully(r3, r4, r6)
            p394t4.b.a(r14)
            int r3 = r14.f1639b
            r1.skipFully(r3)
            r1.resetPeekPosition()
            goto L76c
        L76a:
            r6 = 8
        L76c:
            D3.d$a r3 = new D3.d$a
            int r4 = r0.f75986m
            r3.<init>(r4, r7)
            r4 = r20
            r4.push(r3)
            long r3 = r0.f75987n
            int r5 = r0.f75988o
            long r11 = (long) r5
            int r3 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r3 != 0) goto L785
            r0.f(r7)
            goto L70b
        L785:
            r14 = 0
            r0.l = r14
            r0.f75988o = r14
        L78a:
            r29 = r10
        L78c:
            if (r29 != 0) goto L791
            goto L13
        L790:
            return r19
        L791:
            r19 = -1
            r9 = r10
            r6 = r14
            r4 = 3
            r7 = 2
            r8 = 4
            goto L17
    }

    @Override // Z3.InterfaceC2806n
    public final java.util.List e() {
            r0 = this;
            Uf.l0 r0 = r0.f75985k
            return r0
    }

    public final void f(long r44) throws p509z3.B {
            r43 = this;
            r0 = r43
            r1 = 0
            r2 = 1
        L4:
            java.util.ArrayDeque<D3.d$a> r3 = r0.f75982h
            boolean r4 = r3.isEmpty()
            r5 = 2
            if (r4 != 0) goto L44a
            java.lang.Object r4 = r3.peek()
            D3.d$a r4 = (D3.d.a) r4
            long r6 = r4.f2548b
            int r4 = (r6 > r44 ? 1 : (r6 == r44 ? 0 : -1))
            if (r4 != 0) goto L44a
            java.lang.Object r4 = r3.pop()
            r6 = r4
            D3.d$a r6 = (D3.d.a) r6
            int r4 = r6.f2547a
            r7 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r4 != r7) goto L432
            r4 = 1835365473(0x6d657461, float:4.4382975E27)
            D3.d$a r4 = r6.b(r4)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            boolean r8 = r0.f75977c
            r16 = 0
            int r9 = r0.f75976b
            if (r4 == 0) goto L151
            z3.z r4 = p394t4.b.f(r4)
            boolean r10 = r0.f75997y
            java.lang.Class<D3.b> r11 = D3.b.class
            if (r10 == 0) goto Lf2
            r4.getClass()
            z3.z$a[] r7 = r4.f87227a
            int r10 = r7.length
            r12 = r1
        L4c:
            if (r12 >= r10) goto L74
            r13 = r7[r12]
            java.lang.Class r14 = r13.getClass()
            boolean r14 = r11.isAssignableFrom(r14)
            if (r14 == 0) goto L6e
            java.lang.Object r13 = r11.cast(r13)
            z3.z$a r13 = (z3.z.a) r13
            r14 = r13
            D3.b r14 = (D3.b) r14
            java.lang.String r14 = r14.f2542a
            java.lang.String r15 = "auxiliary.tracks.interleaved"
            boolean r14 = r14.equals(r15)
            if (r14 == 0) goto L6e
            goto L6f
        L6e:
            r13 = 0
        L6f:
            if (r13 == 0) goto L72
            goto L75
        L72:
            int r12 = r12 + r2
            goto L4c
        L74:
            r13 = 0
        L75:
            D3.b r13 = (D3.b) r13
            if (r13 == 0) goto L86
            byte[] r10 = r13.f2543b
            r10 = r10[r1]
            if (r10 != 0) goto L86
            long r12 = r0.f75996x
            r14 = 16
            long r12 = r12 + r14
            r0.f75969A = r12
        L86:
            int r10 = r7.length
            r12 = r1
        L88:
            if (r12 >= r10) goto Lb0
            r13 = r7[r12]
            java.lang.Class r14 = r13.getClass()
            boolean r14 = r11.isAssignableFrom(r14)
            if (r14 == 0) goto Laa
            java.lang.Object r13 = r11.cast(r13)
            z3.z$a r13 = (z3.z.a) r13
            r14 = r13
            D3.b r14 = (D3.b) r14
            java.lang.String r14 = r14.f2542a
            java.lang.String r15 = "auxiliary.tracks.map"
            boolean r14 = r14.equals(r15)
            if (r14 == 0) goto Laa
            goto Lab
        Laa:
            r13 = 0
        Lab:
            if (r13 == 0) goto Lae
            goto Lb1
        Lae:
            int r12 = r12 + r2
            goto L88
        Lb0:
            r13 = 0
        Lb1:
            D3.b r13 = (D3.b) r13
            r13.getClass()
            java.util.ArrayList r7 = r13.b()
            java.util.ArrayList r10 = new java.util.ArrayList
            int r11 = r7.size()
            r10.<init>(r11)
            r11 = r1
        Lc4:
            int r12 = r7.size()
            if (r11 >= r12) goto Led
            java.lang.Object r12 = r7.get(r11)
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            if (r12 == 0) goto Le3
            if (r12 == r2) goto Le1
            r13 = 3
            if (r12 == r5) goto Le4
            if (r12 == r13) goto Ldf
            r13 = r1
            goto Le4
        Ldf:
            r13 = 4
            goto Le4
        Le1:
            r13 = r5
            goto Le4
        Le3:
            r13 = r2
        Le4:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r13)
            r10.add(r12)
            int r11 = r11 + r2
            goto Lc4
        Led:
            r18 = r1
            r1 = r10
            goto L155
        Lf2:
            if (r4 == 0) goto Lf8
            r10 = r9 & 64
            if (r10 != 0) goto Lfb
        Lf8:
            r18 = r1
            goto L14f
        Lfb:
            z3.z$a[] r10 = r4.f87227a
            int r12 = r10.length
            r13 = r1
        Lff:
            if (r13 >= r12) goto L12d
            r14 = r10[r13]
            java.lang.Class r15 = r14.getClass()
            boolean r15 = r11.isAssignableFrom(r15)
            if (r15 == 0) goto L123
            java.lang.Object r14 = r11.cast(r14)
            z3.z$a r14 = (z3.z.a) r14
            r15 = r14
            D3.b r15 = (D3.b) r15
            java.lang.String r15 = r15.f2542a
            r18 = r1
            java.lang.String r1 = "auxiliary.tracks.offset"
            boolean r1 = r15.equals(r1)
            if (r1 == 0) goto L125
            goto L126
        L123:
            r18 = r1
        L125:
            r14 = 0
        L126:
            if (r14 == 0) goto L129
            goto L130
        L129:
            int r13 = r13 + r2
            r1 = r18
            goto Lff
        L12d:
            r18 = r1
            r14 = 0
        L130:
            D3.b r14 = (D3.b) r14
            if (r14 != 0) goto L135
            goto L14f
        L135:
            C3.K r1 = new C3.K
            byte[] r10 = r14.f2543b
            r1.<init>(r10)
            long r10 = r1.G()
            int r1 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r1 > 0) goto L145
            goto L14f
        L145:
            r0.f75996x = r10
            r0.w = r2
            r26 = r3
            r21 = r8
            goto L422
        L14f:
            r1 = r7
            goto L155
        L151:
            r18 = r1
            r1 = r7
            r4 = 0
        L155:
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            int r7 = r0.f75973E
            if (r7 != r2) goto L160
            r12 = r2
            goto L162
        L160:
            r12 = r18
        L162:
            Z3.z r7 = new Z3.z
            r7.<init>()
            r10 = 1969517665(0x75647461, float:2.8960062E32)
            D3.d$b r10 = r6.c(r10)
            if (r10 == 0) goto L178
            z3.z r10 = p394t4.b.j(r10)
            r7.b(r10)
            goto L179
        L178:
            r10 = 0
        L179:
            z3.z r11 = new z3.z
            r13 = 1836476516(0x6d766864, float:4.7662196E27)
            D3.d$b r13 = r6.c(r13)
            r13.getClass()
            C3.K r13 = r13.f2551b
            D3.f r13 = p394t4.b.g(r13)
            z3.z$a[] r14 = new z3.z.a[r2]
            r14[r18] = r13
            r11.<init>(r14)
            r13 = r9 & 1
            if (r13 == 0) goto L199
            r13 = r11
            r11 = r2
            goto L19c
        L199:
            r13 = r11
            r11 = r18
        L19c:
            F9.d r14 = new F9.d
            r19 = r2
            r2 = 7
            r14.<init>(r2)
            r2 = r10
            r10 = 0
            r20 = r13
            r13 = r14
            boolean r14 = r0.f75977c
            r21 = r8
            r22 = r9
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r23 = r20
            java.util.ArrayList r6 = p394t4.b.i(r6, r7, r8, r10, r11, r12, r13, r14)
            boolean r8 = r0.f75997y
            if (r8 == 0) goto L1e4
            int r8 = r1.size()
            int r9 = r6.size()
            if (r8 != r9) goto L1cb
            r8 = r19
            goto L1cd
        L1cb:
            r8 = r18
        L1cd:
            java.util.Locale r9 = java.util.Locale.US
            int r9 = r1.size()
            int r10 = r6.size()
            java.lang.String r11 = "The number of auxiliary track types from metadata ("
            java.lang.String r12 = ") is not same as the number of auxiliary tracks ("
            java.lang.String r13 = ")"
            java.lang.String r9 = B3.b.a(r11, r9, r12, r10, r13)
            F3.m.x(r9, r8)
        L1e4:
            java.lang.String r8 = Nj.C1727u0.j(r6)
            r12 = r18
            r13 = r12
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r14 = -1
            r24 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L1f6:
            int r9 = r6.size()
            if (r12 >= r9) goto L386
            java.lang.Object r9 = r6.get(r12)
            t4.o r9 = (p394t4.o) r9
            int r5 = r9.f76053b
            if (r5 != 0) goto L216
            r33 = r1
            r26 = r3
            r5 = r4
            r28 = r6
            r29 = r8
            r37 = r12
            r4 = r23
            r1 = -1
            goto L374
        L216:
            t4.g$b r5 = new t4.g$b
            r26 = r3
            Z3.p r3 = r0.f75970B
            int r27 = r13 + 1
            r28 = r6
            t4.l r6 = r9.f76052a
            r29 = r8
            int r8 = r6.f76021b
            Z3.M r3 = r3.track(r13, r8)
            r5.<init>(r6, r9, r3)
            r8 = r4
            r13 = r5
            long r4 = r6.f76024e
            int r30 = (r4 > r24 ? 1 : (r4 == r24 ? 0 : -1))
            if (r30 == 0) goto L236
            goto L238
        L236:
            long r4 = r9.f76060i
        L238:
            r3.g(r4)
            long r10 = java.lang.Math.max(r10, r4)
            z3.r r3 = r6.f76026g
            r30 = r8
            java.lang.String r8 = r3.f86915o
            r31 = r10
            java.lang.String r10 = "audio/true-hd"
            boolean r8 = r10.equals(r8)
            int r10 = r9.f76056e
            if (r8 == 0) goto L254
            int r10 = r10 * 16
            goto L256
        L254:
            int r10 = r10 + 30
        L256:
            z3.r$a r8 = r3.a()
            r8.f86960o = r10
            int r6 = r6.f76021b
            r10 = 2
            if (r6 != r10) goto L285
            r10 = r22 & 8
            int r11 = r3.f86907f
            if (r10 == 0) goto L26f
            r10 = -1
            if (r14 != r10) goto L26d
            r10 = r19
            goto L26e
        L26d:
            r10 = 2
        L26e:
            r11 = r11 | r10
        L26f:
            boolean r10 = r0.f75997y
            if (r10 == 0) goto L283
            r10 = 32768(0x8000, float:4.5918E-41)
            r11 = r11 | r10
            java.lang.Object r10 = r1.get(r12)
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            r8.f86953g = r10
        L283:
            r8.f86952f = r11
        L285:
            java.lang.String r10 = r3.f86915o
            boolean r11 = p509z3.A.m(r10)
            if (r11 == 0) goto L2f9
            long[] r11 = r9.f76057f
            r33 = r1
            int r1 = r11.length
            if (r1 <= 0) goto L2f6
            int[] r1 = r9.f76059h
            r34 = r11
            boolean r11 = r9.f76061j
            if (r11 == 0) goto L2a3
            r35 = r11
            int r11 = r9.f76053b
        L2a0:
            r36 = r1
            goto L2a7
        L2a3:
            r35 = r11
            int r11 = r1.length
            goto L2a0
        L2a7:
            r1 = 20
            int r1 = java.lang.Math.min(r11, r1)
            int r11 = (r4 > r24 ? 1 : (r4 == r24 ? 0 : -1))
            if (r11 == 0) goto L2b4
            r11 = r19
            goto L2b6
        L2b4:
            r11 = r18
        L2b6:
            F3.m.y(r11)
            r37 = r12
            r11 = 10000000(0x989680, double:4.9406565E-317)
            long r4 = java.lang.Math.min(r4, r11)
            r38 = r4
            r11 = r18
            r12 = r11
            r4 = -1
        L2c8:
            if (r11 >= r1) goto L2d6
            if (r35 == 0) goto L2ce
            r5 = r11
            goto L2d0
        L2ce:
            r5 = r36[r11]
        L2d0:
            r40 = r34[r5]
            int r42 = (r40 > r38 ? 1 : (r40 == r38 ? 0 : -1))
            if (r42 <= 0) goto L2d8
        L2d6:
            r1 = -1
            goto L2ee
        L2d8:
            int r40 = (r40 > r16 ? 1 : (r40 == r16 ? 0 : -1))
            if (r40 < 0) goto L2e7
            r40 = r1
            int[] r1 = r9.f76055d
            r1 = r1[r5]
            if (r1 <= r12) goto L2e9
            r12 = r1
            r4 = r5
            goto L2e9
        L2e7:
            r40 = r1
        L2e9:
            int r11 = r11 + 1
            r1 = r40
            goto L2c8
        L2ee:
            if (r4 != r1) goto L2f3
        L2f0:
            r4 = r24
            goto L2fc
        L2f3:
            r4 = r34[r4]
            goto L2fc
        L2f6:
            r37 = r12
            goto L2f0
        L2f9:
            r33 = r1
            goto L2f6
        L2fc:
            int r1 = (r4 > r24 ? 1 : (r4 == r24 ? 0 : -1))
            if (r1 == 0) goto L311
            z3.z r1 = new z3.z
            i4.c r9 = new i4.c
            r9.<init>(r4)
            r4 = r19
            z3.z$a[] r5 = new z3.z.a[r4]
            r5[r18] = r9
            r1.<init>(r5)
            goto L314
        L311:
            r4 = r19
            r1 = 0
        L314:
            if (r6 != r4) goto L323
            int r4 = r7.f28140a
            r5 = -1
            if (r4 == r5) goto L323
            int r9 = r7.f28141b
            if (r9 == r5) goto L323
            r8.f86934I = r4
            r8.f86935J = r9
        L323:
            java.util.ArrayList r4 = r0.f75984j
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L32f
            r5 = 0
        L32c:
            r4 = r23
            goto L335
        L32f:
            z3.z r5 = new z3.z
            r5.<init>(r4)
            goto L32c
        L335:
            z3.z[] r1 = new p509z3.z[]{r5, r2, r4, r1}
            z3.z r3 = r3.l
            r5 = r30
            p394t4.f.f(r6, r5, r8, r3, r1)
            java.lang.String r1 = p509z3.A.n(r29)
            r8.f86958m = r1
            java.lang.String r1 = "audio/mpeg"
            boolean r1 = java.util.Objects.equals(r10, r1)
            if (r1 == 0) goto L357
            z3.r r1 = new z3.r
            r1.<init>(r8)
            r13.f76007f = r1
        L355:
            r10 = 2
            goto L362
        L357:
            z3.r r1 = new z3.r
            r1.<init>(r8)
            Z3.M r3 = r13.f76004c
            r3.f(r1)
            goto L355
        L362:
            r1 = -1
            if (r6 != r10) goto L36b
            if (r14 != r1) goto L36b
            int r14 = r15.size()
        L36b:
            r15.add(r13)
            r13 = r27
            r10 = r31
            r19 = 1
        L374:
            int r12 = r37 + 1
            r23 = r4
            r4 = r5
            r3 = r26
            r6 = r28
            r8 = r29
            r1 = r33
            r5 = 2
            r19 = 1
            goto L1f6
        L386:
            r26 = r3
            r3 = r18
            r1 = -1
            t4.g$b[] r2 = new t4.g.b[r3]
            java.lang.Object[] r2 = r15.toArray(r2)
            t4.g$b[] r2 = (t4.g.b[]) r2
            r0.f75971C = r2
            if (r21 != 0) goto L40e
            int r3 = r2.length
            long[][] r15 = new long[r3][]
            int r3 = r2.length
            int[] r3 = new int[r3]
            int r4 = r2.length
            long[] r4 = new long[r4]
            int r5 = r2.length
            boolean[] r5 = new boolean[r5]
            r6 = 0
        L3a4:
            int r7 = r2.length
            if (r6 >= r7) goto L3c2
            r7 = r2[r6]
            t4.o r7 = r7.f76003b
            int r7 = r7.f76053b
            long[] r7 = new long[r7]
            r15[r6] = r7
            r7 = r2[r6]
            t4.o r7 = r7.f76003b
            long[] r7 = r7.f76057f
            r18 = 0
            r7 = r7[r18]
            r4[r6] = r7
            r19 = 1
            int r6 = r6 + 1
            goto L3a4
        L3c2:
            r6 = 0
        L3c3:
            int r7 = r2.length
            if (r6 >= r7) goto L40f
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r12 = r1
            r8 = r7
            r7 = 0
        L3ce:
            int r13 = r2.length
            if (r7 >= r13) goto L3e3
            boolean r13 = r5[r7]
            if (r13 != 0) goto L3de
            r22 = r4[r7]
            int r13 = (r22 > r8 ? 1 : (r22 == r8 ? 0 : -1))
            if (r13 > 0) goto L3de
            r12 = r7
            r8 = r22
        L3de:
            r19 = 1
            int r7 = r7 + 1
            goto L3ce
        L3e3:
            r19 = 1
            r7 = r3[r12]
            r8 = r15[r12]
            r8[r7] = r16
            r9 = r2[r12]
            t4.o r9 = r9.f76003b
            int[] r13 = r9.f76055d
            r13 = r13[r7]
            r22 = r2
            long r1 = (long) r13
            long r16 = r16 + r1
            int r7 = r7 + 1
            r3[r12] = r7
            int r1 = r8.length
            if (r7 >= r1) goto L406
            long[] r1 = r9.f76057f
            r1 = r1[r7]
            r4[r12] = r1
            goto L40a
        L406:
            r5[r12] = r19
            int r6 = r6 + 1
        L40a:
            r2 = r22
            r1 = -1
            goto L3c3
        L40e:
            r15 = 0
        L40f:
            r0.f75972D = r15
            Z3.p r1 = r0.f75970B
            r1.endTracks()
            Z3.p r1 = r0.f75970B
            t4.g$a r2 = new t4.g$a
            t4.g$b[] r3 = r0.f75971C
            r2.<init>(r10, r3, r14)
            r1.b(r2)
        L422:
            r26.clear()
            r4 = 1
            r0.f75998z = r4
            boolean r1 = r0.w
            if (r1 != 0) goto L446
            if (r21 != 0) goto L446
            r10 = 2
            r0.l = r10
            goto L446
        L432:
            r4 = r2
            r26 = r3
            boolean r1 = r26.isEmpty()
            if (r1 != 0) goto L446
            java.lang.Object r1 = r26.peek()
            D3.d$a r1 = (D3.d.a) r1
            java.util.ArrayList r1 = r1.f2550d
            r1.add(r6)
        L446:
            r2 = r4
            r1 = 0
            goto L4
        L44a:
            int r1 = r0.l
            r10 = 2
            if (r1 == r10) goto L454
            r3 = 0
            r0.l = r3
            r0.f75988o = r3
        L454:
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r6, long r8) {
            r5 = this;
            java.util.ArrayDeque<D3.d$a> r0 = r5.f75982h
            r0.clear()
            r0 = 0
            r5.f75988o = r0
            r1 = -1
            r5.f75990q = r1
            r5.f75991r = r0
            r5.f75992s = r0
            r5.f75993t = r0
            r5.f75994u = r0
            r5.f75998z = r0
            r2 = 0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 != 0) goto L34
            int r6 = r5.l
            r7 = 3
            if (r6 == r7) goto L25
            r5.l = r0
            r5.f75988o = r0
            return
        L25:
            t4.j r6 = r5.f75983i
            java.util.ArrayList r7 = r6.f76014a
            r7.clear()
            r6.f76015b = r0
            java.util.ArrayList r5 = r5.f75984j
            r5.clear()
            return
        L34:
            t4.g$b[] r5 = r5.f75971C
            int r6 = r5.length
            r7 = r0
        L38:
            if (r7 >= r6) goto L55
            r2 = r5[r7]
            t4.o r3 = r2.f76003b
            int r4 = r3.a(r8)
            if (r4 != r1) goto L48
            int r4 = r3.b(r8)
        L48:
            r2.f76006e = r4
            Z3.N r2 = r2.f76005d
            if (r2 == 0) goto L52
            r2.f28000b = r0
            r2.f28001c = r0
        L52:
            int r7 = r7 + 1
            goto L38
        L55:
            return
    }
}
