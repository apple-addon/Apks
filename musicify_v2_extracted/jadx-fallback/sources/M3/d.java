package M3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends M3.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f12016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f12018g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f12019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f12020i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f12021j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f12022k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f12023m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f12024n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f12025o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f12026p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p509z3.C7053p f12027q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Uf.E f12028r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Uf.E f12029s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Uf.G f12030t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f12031u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final M3.d.g f12032v;
    public final Uf.E<M3.d.b> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Uf.E<p509z3.C7051n> f12033x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final M3.d.e f12034y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f12035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final double f12037c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f12038d;

        public a(java.lang.String r1, double r2) {
                r0 = this;
                r0.<init>()
                r0.f12035a = r1
                r1 = 2
                r0.f12036b = r1
                r0.f12037c = r2
                r1 = 0
                r0.f12038d = r1
                return
        }

        public a(java.lang.String r3, java.lang.String r4, int r5) {
                r2 = this;
                r2.<init>()
                r0 = 1
                if (r5 != r0) goto L18
                java.lang.String r1 = "0x"
                boolean r1 = r4.startsWith(r1)
                if (r1 != 0) goto L18
                java.lang.String r1 = "0X"
                boolean r1 = r4.startsWith(r1)
                if (r1 == 0) goto L17
                goto L18
            L17:
                r0 = 0
            L18:
                F3.m.y(r0)
                r2.f12035a = r3
                r2.f12036b = r5
                r2.f12038d = r4
                r3 = 0
                r2.f12037c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                if (r4 != r5) goto L3
                goto L2e
            L3:
                boolean r0 = r5 instanceof M3.d.a
                if (r0 != 0) goto L8
                goto L30
            L8:
                M3.d$a r5 = (M3.d.a) r5
                int r0 = r5.f12036b
                int r1 = r4.f12036b
                if (r1 != r0) goto L30
                double r0 = r4.f12037c
                double r2 = r5.f12037c
                int r0 = java.lang.Double.compare(r0, r2)
                if (r0 != 0) goto L30
                java.lang.String r0 = r4.f12035a
                java.lang.String r1 = r5.f12035a
                boolean r0 = java.util.Objects.equals(r0, r1)
                if (r0 == 0) goto L30
                java.lang.String r4 = r4.f12038d
                java.lang.String r5 = r5.f12038d
                boolean r4 = java.util.Objects.equals(r4, r5)
                if (r4 == 0) goto L30
            L2e:
                r4 = 1
                return r4
            L30:
                r4 = 0
                return r4
        }

        public final int hashCode() {
                r3 = this;
                int r0 = r3.f12036b
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                double r1 = r3.f12037c
                java.lang.Double r1 = java.lang.Double.valueOf(r1)
                java.lang.String r2 = r3.f12038d
                java.lang.String r3 = r3.f12035a
                java.lang.Object[] r3 = new java.lang.Object[]{r3, r0, r1, r2}
                int r3 = java.util.Objects.hash(r3)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f12039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.net.Uri f12040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.net.Uri f12041c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f12042d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f12043e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f12044f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f12045g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.util.ArrayList f12046h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f12047i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f12048j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final long f12049k;
        public final Uf.E<java.lang.String> l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final Uf.E<java.lang.String> f12050m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final Uf.l0 f12051n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final boolean f12052o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final java.lang.String f12053p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final java.lang.String f12054q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final long f12055r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final long f12056s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final java.lang.String f12057t;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.String f12058a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.util.HashMap f12059b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public android.net.Uri f12060c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public android.net.Uri f12061d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public long f12062e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public long f12063f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public long f12064g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public long f12065h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public java.util.ArrayList f12066i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public boolean f12067j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public long f12068k;
            public long l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public java.util.ArrayList f12069m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public java.util.ArrayList f12070n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            public java.lang.Boolean f12071o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public java.lang.String f12072p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public java.lang.String f12073q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public long f12074r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            public long f12075s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public java.lang.String f12076t;

            public a(java.lang.String r3) {
                    r2 = this;
                    r2.<init>()
                    r2.f12058a = r3
                    java.util.HashMap r3 = new java.util.HashMap
                    r3.<init>()
                    r2.f12059b = r3
                    r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                    r2.f12062e = r0
                    r2.f12063f = r0
                    r2.f12064g = r0
                    r2.f12065h = r0
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    r2.f12066i = r3
                    r2.f12068k = r0
                    r2.l = r0
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    r2.f12069m = r3
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    r2.f12070n = r3
                    r2.f12074r = r0
                    r2.f12075s = r0
                    return
            }

            public final M3.d.b a() {
                    r31 = this;
                    r0 = r31
                    android.net.Uri r3 = r0.f12061d
                    if (r3 != 0) goto La
                    android.net.Uri r1 = r0.f12060c
                    if (r1 != 0) goto L10
                La:
                    if (r3 == 0) goto L98
                    android.net.Uri r1 = r0.f12060c
                    if (r1 != 0) goto L98
                L10:
                    long r4 = r0.f12062e
                    r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                    int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                    if (r1 == 0) goto L98
                    M3.d$b r1 = new M3.d$b
                    android.net.Uri r2 = r0.f12060c
                    long r6 = r0.f12063f
                    long r8 = r0.f12064g
                    long r10 = r0.f12065h
                    java.util.ArrayList r12 = r0.f12066i
                    boolean r13 = r0.f12067j
                    long r14 = r0.f12068k
                    r16 = r1
                    r17 = r2
                    long r1 = r0.l
                    r18 = r1
                    java.util.ArrayList r1 = r0.f12069m
                    java.util.ArrayList r2 = r0.f12070n
                    r20 = r1
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r21 = r2
                    java.util.HashMap r2 = r0.f12059b
                    java.util.Collection r2 = r2.values()
                    r1.<init>(r2)
                    java.lang.Boolean r2 = r0.f12071o
                    if (r2 == 0) goto L55
                    boolean r2 = r2.booleanValue()
                    if (r2 == 0) goto L51
                    goto L55
                L51:
                    r2 = 0
                L52:
                    r22 = r1
                    goto L57
                L55:
                    r2 = 1
                    goto L52
                L57:
                    java.lang.String r1 = r0.f12072p
                    if (r1 == 0) goto L5e
                L5b:
                    r23 = r1
                    goto L61
                L5e:
                    java.lang.String r1 = "POINT"
                    goto L5b
                L61:
                    java.lang.String r1 = r0.f12073q
                    if (r1 == 0) goto L6a
                L65:
                    r25 = r1
                    r24 = r2
                    goto L6d
                L6a:
                    java.lang.String r1 = "HIGHLIGHT"
                    goto L65
                L6d:
                    long r1 = r0.f12074r
                    r26 = r1
                    long r1 = r0.f12075s
                    r28 = r1
                    java.lang.String r1 = r0.f12076t
                    java.lang.String r0 = r0.f12058a
                    r2 = r17
                    r30 = r1
                    r1 = r0
                    r0 = r16
                    r16 = r18
                    r18 = r20
                    r19 = r21
                    r20 = r22
                    r22 = r23
                    r21 = r24
                    r23 = r25
                    r24 = r26
                    r26 = r28
                    r28 = r30
                    r0.<init>(r1, r2, r3, r4, r6, r8, r10, r12, r13, r14, r16, r18, r19, r20, r21, r22, r23, r24, r26, r28)
                    return r0
                L98:
                    r0 = 0
                    return r0
            }
        }

        public b(java.lang.String r2, android.net.Uri r3, android.net.Uri r4, long r5, long r7, long r9, long r11, java.util.ArrayList r13, boolean r14, long r15, long r17, java.util.ArrayList r19, java.util.ArrayList r20, java.util.ArrayList r21, boolean r22, java.lang.String r23, java.lang.String r24, long r25, long r27, java.lang.String r29) {
                r1 = this;
                r1.<init>()
                if (r3 == 0) goto L7
                if (r4 != 0) goto Lc
            L7:
                if (r3 != 0) goto Le
                if (r4 == 0) goto Lc
                goto Le
            Lc:
                r0 = 0
                goto Lf
            Le:
                r0 = 1
            Lf:
                F3.m.n(r0)
                r1.f12039a = r2
                r1.f12040b = r3
                r1.f12041c = r4
                r1.f12042d = r5
                r1.f12043e = r7
                r1.f12044f = r9
                r1.f12045g = r11
                r1.f12046h = r13
                r1.f12047i = r14
                r2 = r15
                r1.f12048j = r2
                r2 = r17
                r1.f12049k = r2
                Uf.E r2 = Uf.E.y(r19)
                r1.l = r2
                Uf.E r2 = Uf.E.y(r20)
                r1.f12050m = r2
                M3.e r2 = new M3.e
                r2.<init>()
                r3 = r21
                Uf.l0 r2 = Uf.E.I(r2, r3)
                r1.f12051n = r2
                r2 = r22
                r1.f12052o = r2
                r2 = r23
                r1.f12053p = r2
                r2 = r24
                r1.f12054q = r2
                r2 = r25
                r1.f12055r = r2
                r2 = r27
                r1.f12056s = r2
                r2 = r29
                r1.f12057t = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                if (r4 != r5) goto L4
                goto Lbc
            L4:
                boolean r0 = r5 instanceof M3.d.b
                if (r0 != 0) goto La
                goto Lbe
            La:
                M3.d$b r5 = (M3.d.b) r5
                long r0 = r5.f12042d
                long r2 = r4.f12042d
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 != 0) goto Lbe
                long r0 = r4.f12043e
                long r2 = r5.f12043e
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto Lbe
                long r0 = r4.f12044f
                long r2 = r5.f12044f
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto Lbe
                long r0 = r4.f12045g
                long r2 = r5.f12045g
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto Lbe
                boolean r0 = r4.f12047i
                boolean r1 = r5.f12047i
                if (r0 != r1) goto Lbe
                long r0 = r4.f12048j
                long r2 = r5.f12048j
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto Lbe
                long r0 = r4.f12049k
                long r2 = r5.f12049k
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto Lbe
                boolean r0 = r4.f12052o
                boolean r1 = r5.f12052o
                if (r0 != r1) goto Lbe
                long r0 = r4.f12055r
                long r2 = r5.f12055r
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto Lbe
                long r0 = r4.f12056s
                long r2 = r5.f12056s
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto Lbe
                java.lang.String r0 = r4.f12039a
                java.lang.String r1 = r5.f12039a
                boolean r0 = java.util.Objects.equals(r0, r1)
                if (r0 == 0) goto Lbe
                android.net.Uri r0 = r4.f12040b
                android.net.Uri r1 = r5.f12040b
                boolean r0 = java.util.Objects.equals(r0, r1)
                if (r0 == 0) goto Lbe
                android.net.Uri r0 = r4.f12041c
                android.net.Uri r1 = r5.f12041c
                boolean r0 = java.util.Objects.equals(r0, r1)
                if (r0 == 0) goto Lbe
                java.util.ArrayList r0 = r4.f12046h
                java.util.ArrayList r1 = r5.f12046h
                boolean r0 = java.util.Objects.equals(r0, r1)
                if (r0 == 0) goto Lbe
                Uf.E<java.lang.String> r0 = r4.l
                Uf.E<java.lang.String> r1 = r5.l
                boolean r0 = java.util.Objects.equals(r0, r1)
                if (r0 == 0) goto Lbe
                Uf.E<java.lang.String> r0 = r4.f12050m
                Uf.E<java.lang.String> r1 = r5.f12050m
                boolean r0 = java.util.Objects.equals(r0, r1)
                if (r0 == 0) goto Lbe
                Uf.l0 r0 = r4.f12051n
                Uf.l0 r1 = r5.f12051n
                boolean r0 = java.util.Objects.equals(r0, r1)
                if (r0 == 0) goto Lbe
                java.lang.String r0 = r4.f12053p
                java.lang.String r1 = r5.f12053p
                boolean r0 = java.util.Objects.equals(r0, r1)
                if (r0 == 0) goto Lbe
                java.lang.String r0 = r4.f12054q
                java.lang.String r1 = r5.f12054q
                boolean r0 = java.util.Objects.equals(r0, r1)
                if (r0 == 0) goto Lbe
                java.lang.String r4 = r4.f12057t
                java.lang.String r5 = r5.f12057t
                boolean r4 = java.util.Objects.equals(r4, r5)
                if (r4 == 0) goto Lbe
            Lbc:
                r4 = 1
                return r4
            Lbe:
                r4 = 0
                return r4
        }

        public final int hashCode() {
                r23 = this;
                r0 = r23
                long r1 = r0.f12042d
                java.lang.Long r6 = java.lang.Long.valueOf(r1)
                long r1 = r0.f12043e
                java.lang.Long r7 = java.lang.Long.valueOf(r1)
                long r1 = r0.f12044f
                java.lang.Long r8 = java.lang.Long.valueOf(r1)
                long r1 = r0.f12045g
                java.lang.Long r9 = java.lang.Long.valueOf(r1)
                boolean r1 = r0.f12047i
                java.lang.Boolean r11 = java.lang.Boolean.valueOf(r1)
                long r1 = r0.f12048j
                java.lang.Long r12 = java.lang.Long.valueOf(r1)
                long r1 = r0.f12049k
                java.lang.Long r13 = java.lang.Long.valueOf(r1)
                boolean r1 = r0.f12052o
                java.lang.Boolean r17 = java.lang.Boolean.valueOf(r1)
                long r1 = r0.f12055r
                java.lang.Long r20 = java.lang.Long.valueOf(r1)
                long r1 = r0.f12056s
                java.lang.Long r21 = java.lang.Long.valueOf(r1)
                java.util.ArrayList r10 = r0.f12046h
                java.lang.String r1 = r0.f12053p
                java.lang.String r2 = r0.f12054q
                java.lang.String r3 = r0.f12039a
                android.net.Uri r4 = r0.f12040b
                android.net.Uri r5 = r0.f12041c
                Uf.E<java.lang.String> r14 = r0.l
                Uf.E<java.lang.String> r15 = r0.f12050m
                r18 = r1
                Uf.l0 r1 = r0.f12051n
                java.lang.String r0 = r0.f12057t
                r22 = r0
                r16 = r1
                r19 = r2
                java.lang.Object[] r0 = new java.lang.Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22}
                int r0 = java.util.Objects.hash(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends M3.d.f {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final boolean f12077x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final boolean f12078y;

        public c(java.lang.String r1, M3.d.e r2, long r3, int r5, long r6, p509z3.C7053p r8, java.lang.String r9, java.lang.String r10, long r11, long r13, boolean r15, boolean r16, boolean r17) {
                r0 = this;
                r0.<init>(r1, r2, r3, r5, r6, r8, r9, r10, r11, r13, r15)
                r1 = r16
                r0.f12077x = r1
                r1 = r17
                r0.f12078y = r1
                return
        }
    }

    /* JADX INFO: renamed from: M3.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0113d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.net.Uri f12079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f12080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f12081c;

        public C0113d(android.net.Uri r1, long r2, int r4) {
                r0 = this;
                r0.<init>()
                r0.f12079a = r1
                r0.f12080b = r2
                r0.f12081c = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends M3.d.f {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final java.lang.String f12082x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final Uf.E f12083y;

        public e(java.lang.String r20, long r21, long r23, java.lang.String r25, java.lang.String r26) {
                r19 = this;
                Uf.E$b r0 = Uf.E.f22670b
                Uf.l0 r18 = Uf.l0.f22820e
                r10 = 0
                r17 = 0
                r3 = 0
                java.lang.String r4 = ""
                r5 = 0
                r7 = -1
                r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r1 = r19
                r2 = r20
                r13 = r21
                r15 = r23
                r11 = r25
                r12 = r26
                r1.<init>(r2, r3, r4, r5, r7, r8, r10, r11, r12, r13, r15, r17, r18)
                return
        }

        public e(java.lang.String r17, M3.d.e r18, java.lang.String r19, long r20, int r22, long r23, p509z3.C7053p r25, java.lang.String r26, java.lang.String r27, long r28, long r30, boolean r32, java.util.List<M3.d.c> r33) {
                r16 = this;
                r0 = r16
                r1 = r17
                r2 = r18
                r3 = r20
                r5 = r22
                r6 = r23
                r8 = r25
                r9 = r26
                r10 = r27
                r11 = r28
                r13 = r30
                r15 = r32
                r0.<init>(r1, r2, r3, r5, r6, r8, r9, r10, r11, r13, r15)
                r1 = r19
                r0.f12082x = r1
                Uf.E r1 = Uf.E.y(r33)
                r0.f12083y = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f implements java.lang.Comparable<java.lang.Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f12084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final M3.d.e f12085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f12086c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f12087d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f12088e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final p509z3.C7053p f12089f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final java.lang.String f12090g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.lang.String f12091h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f12092j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final long f12093k;
        public final boolean l;

        public f(java.lang.String r1, M3.d.e r2, long r3, int r5, long r6, p509z3.C7053p r8, java.lang.String r9, java.lang.String r10, long r11, long r13, boolean r15) {
                r0 = this;
                r0.<init>()
                r0.f12084a = r1
                r0.f12085b = r2
                r0.f12086c = r3
                r0.f12087d = r5
                r0.f12088e = r6
                r0.f12089f = r8
                r0.f12090g = r9
                r0.f12091h = r10
                r0.f12092j = r11
                r0.f12093k = r13
                r0.l = r15
                return
        }

        @Override // java.lang.Comparable
        public final int compareTo(java.lang.Long r5) {
                r4 = this;
                java.lang.Long r5 = (java.lang.Long) r5
                long r0 = r5.longValue()
                long r2 = r4.f12088e
                int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r4 <= 0) goto Le
                r4 = 1
                return r4
            Le:
                long r4 = r5.longValue()
                int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r4 >= 0) goto L18
                r4 = -1
                return r4
            L18:
                r4 = 0
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f12094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f12095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f12096c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f12097d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f12098e;

        public g(long r1, boolean r3, long r4, long r6, boolean r8) {
                r0 = this;
                r0.<init>()
                r0.f12094a = r1
                r0.f12095b = r3
                r0.f12096c = r4
                r0.f12097d = r6
                r0.f12098e = r8
                return
        }
    }

    public d(int r5, java.lang.String r6, java.util.List<java.lang.String> r7, long r8, boolean r10, long r11, boolean r13, int r14, long r15, int r17, long r18, long r20, boolean r22, boolean r23, boolean r24, p509z3.C7053p r25, java.util.List<M3.d.e> r26, java.util.List<M3.d.c> r27, M3.d.g r28, java.util.Map<android.net.Uri, M3.d.C0113d> r29, java.util.List<M3.d.b> r30, java.util.List<p509z3.C7051n> r31, M3.d.e r32) {
            r4 = this;
            r0 = r22
            r4.<init>(r6, r7, r0)
            r4.f12015d = r5
            r4.f12019h = r11
            r4.f12018g = r10
            r4.f12020i = r13
            r4.f12021j = r14
            r5 = r15
            r4.f12022k = r5
            r5 = r17
            r4.l = r5
            r5 = r18
            r4.f12023m = r5
            r5 = r20
            r4.f12024n = r5
            r5 = r23
            r4.f12025o = r5
            r5 = r24
            r4.f12026p = r5
            r5 = r25
            r4.f12027q = r5
            Uf.E r5 = Uf.E.y(r26)
            r4.f12028r = r5
            Uf.E r5 = Uf.E.y(r27)
            r4.f12029s = r5
            Uf.G r5 = Uf.G.b(r29)
            r4.f12030t = r5
            Uf.E r5 = Uf.E.y(r30)
            r4.w = r5
            Uf.E r5 = Uf.E.y(r31)
            r4.f12033x = r5
            r5 = r32
            r4.f12034y = r5
            boolean r5 = r27.isEmpty()
            r6 = 0
            if (r5 != 0) goto L62
            java.lang.Object r5 = Re.M.d(r27)
            M3.d$c r5 = (M3.d.c) r5
            long r0 = r5.f12088e
            long r2 = r5.f12086c
            long r0 = r0 + r2
            r4.f12031u = r0
            goto L78
        L62:
            boolean r5 = r26.isEmpty()
            if (r5 != 0) goto L76
            java.lang.Object r5 = Re.M.d(r26)
            M3.d$e r5 = (M3.d.e) r5
            long r0 = r5.f12088e
            long r2 = r5.f12086c
            long r0 = r0 + r2
            r4.f12031u = r0
            goto L78
        L76:
            r4.f12031u = r6
        L78:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r5 != 0) goto L82
            goto L94
        L82:
            int r5 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r5 < 0) goto L8d
            long r0 = r4.f12031u
            long r0 = java.lang.Math.min(r0, r8)
            goto L94
        L8d:
            long r0 = r4.f12031u
            long r0 = r0 + r8
            long r0 = java.lang.Math.max(r6, r0)
        L94:
            r4.f12016e = r0
            int r5 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r5 < 0) goto L9c
            r5 = 1
            goto L9d
        L9c:
            r5 = 0
        L9d:
            r4.f12017f = r5
            r5 = r28
            r4.f12032v = r5
            return
    }

    @Override // Q3.a
    public final M3.g copy(java.util.List r1) {
            r0 = this;
            return r0
    }
}
