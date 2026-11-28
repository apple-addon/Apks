package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V.C2522m f23052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList<V.S.a> f23053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f23058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.Object f23059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f23060i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f23062b;

        public a(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f23061a = r1
                r0.f23062b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements V.InterfaceC2532x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final V.S.b f23063a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static int f23064b;

        static {
                V.S$b r0 = new V.S$b
                r0.<init>()
                V.S.b.f23063a = r0
                return
        }

        @Override // V.InterfaceC2532x
        public final int a() {
                r0 = this;
                int r0 = V.S.b.f23064b
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Object f23066b;

        public c(int r1, java.util.List<V.C2512c> r2) {
                r0 = this;
                r0.<init>()
                r0.f23065a = r1
                r0.f23066b = r2
                return
        }
    }

    public S(V.C2522m r3) {
            r2 = this;
            r2.<init>()
            r2.f23052a = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            V.S$a r0 = new V.S$a
            r1 = 0
            r0.<init>(r1, r1)
            r3.add(r0)
            r2.f23053b = r3
            r3 = -1
            r2.f23057f = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f23058g = r3
            bi.x r3 = p042bi.x.f36258a
            r2.f23059h = r3
            return
    }

    public final int a() {
            r4 = this;
            int r0 = r4.d()
            double r0 = (double) r0
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r0 * r2
            int r4 = r4.f23060i
            double r2 = (double) r4
            double r0 = r0 / r2
            double r0 = java.lang.Math.sqrt(r0)
            int r4 = (int) r0
            int r4 = r4 + 1
            return r4
    }

    public final V.S.c b(int r13) {
            r12 = this;
            V.m r0 = r12.f23052a
            boolean r0 = r0.f23147c
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L40
            int r0 = r12.f23060i
            int r13 = r13 * r0
            V.S$c r3 = new V.S$c
            int r4 = r12.d()
            int r4 = r4 - r13
            if (r0 <= r4) goto L15
            r0 = r4
        L15:
            if (r0 >= 0) goto L18
            r0 = r2
        L18:
            java.lang.Object r4 = r12.f23059h
            int r4 = r4.size()
            if (r0 != r4) goto L23
            java.lang.Object r12 = r12.f23059h
            goto L3c
        L23:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r0)
        L28:
            if (r2 >= r0) goto L39
            long r5 = Gj.C1149a.b(r1)
            V.c r7 = new V.c
            r7.<init>(r5)
            r4.add(r7)
            int r2 = r2 + 1
            goto L28
        L39:
            r12.f23059h = r4
            r12 = r4
        L3c:
            r3.<init>(r13, r12)
            return r3
        L40:
            int r0 = r12.a()
            int r0 = r13 / r0
            java.util.ArrayList<V.S$a> r3 = r12.f23053b
            int r4 = r3.size()
            int r4 = r4 - r1
            int r0 = java.lang.Math.min(r0, r4)
            int r4 = r12.a()
            int r4 = r4 * r0
            java.lang.Object r5 = r3.get(r0)
            V.S$a r5 = (V.S.a) r5
            int r5 = r5.f23061a
            java.lang.Object r6 = r3.get(r0)
            V.S$a r6 = (V.S.a) r6
            int r6 = r6.f23062b
            int r7 = r12.f23054c
            java.util.ArrayList r8 = r12.f23058g
            if (r4 > r7) goto L74
            if (r7 > r13) goto L74
            int r5 = r12.f23055d
            int r6 = r12.f23056e
            r4 = r7
            goto L8c
        L74:
            int r7 = r12.f23057f
            if (r0 != r7) goto L8c
            int r7 = r13 - r4
            int r9 = r8.size()
            if (r7 >= r9) goto L8c
            java.lang.Object r4 = r8.get(r7)
            java.lang.Number r4 = (java.lang.Number) r4
            int r5 = r4.intValue()
            r4 = r13
            r6 = r2
        L8c:
            int r7 = r12.a()
            int r7 = r4 % r7
            if (r7 != 0) goto La0
            int r7 = r12.a()
            int r9 = r13 - r4
            r10 = 2
            if (r10 > r9) goto La0
            if (r9 >= r7) goto La0
            goto La1
        La0:
            r1 = r2
        La1:
            if (r1 == 0) goto La8
            r12.f23057f = r0
            r8.clear()
        La8:
            if (r4 > r13) goto Lab
            goto Lc9
        Lab:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r7 = "currentLine ("
            r0.<init>(r7)
            r0.append(r4)
            java.lang.String r7 = ") > lineIndex ("
            r0.append(r7)
            r0.append(r13)
            r7 = 41
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            R.d.c(r0)
        Lc9:
            if (r4 >= r13) goto L125
            int r0 = r12.d()
            if (r5 >= r0) goto L125
            if (r1 == 0) goto Lda
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r8.add(r0)
        Lda:
            r0 = r2
        Ldb:
            int r7 = r12.f23060i
            if (r0 >= r7) goto Lfa
            int r7 = r12.d()
            if (r5 >= r7) goto Lfa
            if (r6 != 0) goto Lef
            int r7 = r12.e(r5)
            r11 = r7
            r7 = r6
            r6 = r11
            goto Lf0
        Lef:
            r7 = r2
        Lf0:
            int r0 = r0 + r6
            int r9 = r12.f23060i
            if (r0 <= r9) goto Lf6
            goto Lfa
        Lf6:
            int r5 = r5 + 1
            r6 = r7
            goto Ldb
        Lfa:
            int r4 = r4 + 1
            int r0 = r12.a()
            int r0 = r4 % r0
            if (r0 != 0) goto Lc9
            int r0 = r12.d()
            if (r5 >= r0) goto Lc9
            int r0 = r12.a()
            int r0 = r4 / r0
            int r7 = r3.size()
            if (r7 != r0) goto L117
            goto L11c
        L117:
            java.lang.String r0 = "invalid starting point"
            R.d.c(r0)
        L11c:
            V.S$a r0 = new V.S$a
            r0.<init>(r5, r6)
            r3.add(r0)
            goto Lc9
        L125:
            r12.f23054c = r13
            r12.f23055d = r5
            r12.f23056e = r6
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            r0 = r2
            r1 = r5
        L132:
            int r3 = r12.f23060i
            if (r0 >= r3) goto L15c
            int r3 = r12.d()
            if (r1 >= r3) goto L15c
            if (r6 != 0) goto L146
            int r3 = r12.e(r1)
            r11 = r6
            r6 = r3
            r3 = r11
            goto L147
        L146:
            r3 = r2
        L147:
            int r0 = r0 + r6
            int r4 = r12.f23060i
            if (r0 > r4) goto L15c
            int r1 = r1 + 1
            long r6 = Gj.C1149a.b(r6)
            V.c r4 = new V.c
            r4.<init>(r6)
            r13.add(r4)
            r6 = r3
            goto L132
        L15c:
            V.S$c r12 = new V.S$c
            r12.<init>(r5, r13)
            return r12
    }

    public final int c(int r9) {
            r8 = this;
            int r0 = r8.d()
            r1 = 0
            if (r0 > 0) goto L8
            return r1
        L8:
            int r0 = r8.d()
            if (r9 >= r0) goto Lf
            goto L14
        Lf:
            java.lang.String r0 = "ItemIndex > total count"
            R.d.a(r0)
        L14:
            V.m r0 = r8.f23052a
            boolean r0 = r0.f23147c
            if (r0 != 0) goto L1e
            int r8 = r8.f23060i
            int r9 = r9 / r8
            return r9
        L1e:
            java.util.ArrayList<V.S$a> r0 = r8.f23053b
            int r2 = r0.size()
            int r3 = r0.size()
            p042bi.o.x(r3, r2)
            r3 = 1
            int r2 = r2 - r3
            r4 = r1
        L2e:
            if (r4 > r2) goto L46
            int r5 = r4 + r2
            int r5 = r5 >>> r3
            java.lang.Object r6 = r0.get(r5)
            V.S$a r6 = (V.S.a) r6
            int r6 = r6.f23061a
            int r6 = r6 - r9
            if (r6 >= 0) goto L41
            int r4 = r5 + 1
            goto L2e
        L41:
            if (r6 <= 0) goto L48
            int r2 = r5 + (-1)
            goto L2e
        L46:
            int r4 = r4 + r3
            int r5 = -r4
        L48:
            if (r5 < 0) goto L4b
            goto L4e
        L4b:
            int r2 = -r5
            int r5 = r2 + (-2)
        L4e:
            int r2 = r8.a()
            int r2 = r2 * r5
            java.lang.Object r4 = r0.get(r5)
            V.S$a r4 = (V.S.a) r4
            int r4 = r4.f23061a
            if (r4 > r9) goto L5e
            goto L63
        L5e:
            java.lang.String r5 = "currentItemIndex > itemIndex"
            R.d.a(r5)
        L63:
            r5 = r1
        L64:
            if (r4 >= r9) goto La0
            int r6 = r4 + 1
            int r4 = r8.e(r4)
            int r5 = r5 + r4
            int r7 = r8.f23060i
            if (r5 >= r7) goto L72
            goto L7b
        L72:
            if (r5 != r7) goto L78
            int r2 = r2 + 1
            r5 = r1
            goto L7b
        L78:
            int r2 = r2 + 1
            r5 = r4
        L7b:
            int r4 = r8.a()
            int r4 = r2 % r4
            if (r4 != 0) goto L9e
            int r4 = r8.a()
            int r4 = r2 / r4
            int r7 = r0.size()
            if (r4 < r7) goto L9e
            V.S$a r4 = new V.S$a
            if (r5 <= 0) goto L95
            r7 = r3
            goto L96
        L95:
            r7 = r1
        L96:
            int r7 = r6 - r7
            r4.<init>(r7, r1)
            r0.add(r4)
        L9e:
            r4 = r6
            goto L64
        La0:
            int r9 = r8.e(r9)
            int r9 = r9 + r5
            int r8 = r8.f23060i
            if (r9 <= r8) goto Laa
            int r2 = r2 + r3
        Laa:
            return r2
    }

    public final int d() {
            r0 = this;
            V.m r0 = r0.f23052a
            W.y0<V.i> r0 = r0.f23146b
            int r0 = r0.f24646b
            return r0
    }

    public final int e(int r3) {
            r2 = this;
            V.S$b r0 = V.S.b.f23063a
            int r1 = r2.f23060i
            V.S.b.f23064b = r1
            V.m r2 = r2.f23052a
            W.y0<V.i> r2 = r2.f23146b
            W.g r2 = r2.b(r3)
            int r1 = r2.f24503a
            int r3 = r3 - r1
            W.r$a r2 = r2.f24505c
            V.i r2 = (V.C2518i) r2
            oi.p<V.x, java.lang.Integer, V.c> r2 = r2.f23138b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r2.invoke(r0, r3)
            V.c r2 = (V.C2512c) r2
            long r2 = r2.f23115a
            int r2 = (int) r2
            return r2
    }
}
