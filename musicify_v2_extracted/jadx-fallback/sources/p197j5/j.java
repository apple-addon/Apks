package p197j5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f60199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f60200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.AbstractSet f60201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.AbstractSet f60202d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f60203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f60204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f60205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f60206d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f60207e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f60208f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f60209g;

        public a(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, boolean r6, int r7) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "type"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.f60203a = r3
                r1.f60204b = r4
                r1.f60205c = r6
                r1.f60206d = r2
                r1.f60207e = r5
                r1.f60208f = r7
                java.util.Locale r2 = java.util.Locale.ROOT
                java.lang.String r2 = r4.toUpperCase(r2)
                java.lang.String r3 = "toUpperCase(...)"
                kotlin.jvm.internal.l.f(r2, r3)
                java.lang.String r3 = "INT"
                r4 = 0
                boolean r3 = Gj.A.F(r2, r3, r4)
                if (r3 == 0) goto L2f
                r2 = 3
                goto L70
            L2f:
                java.lang.String r3 = "CHAR"
                boolean r3 = Gj.A.F(r2, r3, r4)
                if (r3 != 0) goto L6f
                java.lang.String r3 = "CLOB"
                boolean r3 = Gj.A.F(r2, r3, r4)
                if (r3 != 0) goto L6f
                java.lang.String r3 = "TEXT"
                boolean r3 = Gj.A.F(r2, r3, r4)
                if (r3 == 0) goto L48
                goto L6f
            L48:
                java.lang.String r3 = "BLOB"
                boolean r3 = Gj.A.F(r2, r3, r4)
                if (r3 == 0) goto L52
                r2 = 5
                goto L70
            L52:
                java.lang.String r3 = "REAL"
                boolean r3 = Gj.A.F(r2, r3, r4)
                if (r3 != 0) goto L6d
                java.lang.String r3 = "FLOA"
                boolean r3 = Gj.A.F(r2, r3, r4)
                if (r3 != 0) goto L6d
                java.lang.String r3 = "DOUB"
                boolean r2 = Gj.A.F(r2, r3, r4)
                if (r2 == 0) goto L6b
                goto L6d
            L6b:
                r2 = 1
                goto L70
            L6d:
                r2 = 4
                goto L70
            L6f:
                r2 = 2
            L70:
                r1.f60209g = r2
                return
        }

        public final boolean equals(java.lang.Object r9) {
                r8 = this;
                r0 = 1
                if (r8 != r9) goto L5
                goto L6a
            L5:
                boolean r1 = r9 instanceof j5.j.a
                r2 = 0
                if (r1 != 0) goto Lc
                goto L6b
            Lc:
                int r1 = r8.f60206d
                if (r1 <= 0) goto L12
                r1 = r0
                goto L13
            L12:
                r1 = r2
            L13:
                j5.j$a r9 = (j5.j.a) r9
                int r3 = r9.f60206d
                if (r3 <= 0) goto L1b
                r3 = r0
                goto L1c
            L1b:
                r3 = r2
            L1c:
                if (r1 == r3) goto L1f
                goto L6b
            L1f:
                java.lang.String r1 = r8.f60203a
                java.lang.String r3 = r9.f60203a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2a
                goto L6b
            L2a:
                boolean r1 = r8.f60205c
                boolean r3 = r9.f60205c
                if (r1 == r3) goto L31
                goto L6b
            L31:
                int r1 = r9.f60208f
                java.lang.String r3 = r9.f60207e
                r4 = 2
                int r5 = r8.f60208f
                java.lang.String r6 = r8.f60207e
                if (r5 != r0) goto L47
                if (r1 != r4) goto L47
                if (r6 == 0) goto L47
                boolean r7 = p197j5.m.a(r6, r3)
                if (r7 != 0) goto L47
                goto L6b
            L47:
                if (r5 != r4) goto L54
                if (r1 != r0) goto L54
                if (r3 == 0) goto L54
                boolean r4 = p197j5.m.a(r3, r6)
                if (r4 != 0) goto L54
                goto L6b
            L54:
                if (r5 == 0) goto L64
                if (r5 != r1) goto L64
                if (r6 == 0) goto L61
                boolean r1 = p197j5.m.a(r6, r3)
                if (r1 != 0) goto L64
                goto L6b
            L61:
                if (r3 == 0) goto L64
                goto L6b
            L64:
                int r8 = r8.f60209g
                int r9 = r9.f60209g
                if (r8 != r9) goto L6b
            L6a:
                return r0
            L6b:
                return r2
        }

        public final int hashCode() {
                r2 = this;
                java.lang.String r0 = r2.f60203a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                int r1 = r2.f60209g
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.f60205c
                if (r1 == 0) goto L14
                r1 = 1231(0x4cf, float:1.725E-42)
                goto L16
            L14:
                r1 = 1237(0x4d5, float:1.733E-42)
            L16:
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r2 = r2.f60206d
                int r0 = r0 + r2
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "\n            |Column {\n            |   name = '"
                r0.<init>(r1)
                java.lang.String r1 = r2.f60203a
                r0.append(r1)
                java.lang.String r1 = "',\n            |   type = '"
                r0.append(r1)
                java.lang.String r1 = r2.f60204b
                r0.append(r1)
                java.lang.String r1 = "',\n            |   affinity = '"
                r0.append(r1)
                int r1 = r2.f60209g
                r0.append(r1)
                java.lang.String r1 = "',\n            |   notNull = '"
                r0.append(r1)
                boolean r1 = r2.f60205c
                r0.append(r1)
                java.lang.String r1 = "',\n            |   primaryKeyPosition = '"
                r0.append(r1)
                int r1 = r2.f60206d
                r0.append(r1)
                java.lang.String r1 = "',\n            |   defaultValue = '"
                r0.append(r1)
                java.lang.String r2 = r2.f60207e
                if (r2 != 0) goto L3f
                java.lang.String r2 = "undefined"
            L3f:
                r0.append(r2)
                java.lang.String r2 = "'\n            |}\n        "
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                java.lang.String r2 = Gj.s.m(r2)
                java.lang.String r0 = "    "
                java.lang.String r2 = Gj.s.j(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static p197j5.j a(java.lang.String r29, p295o5.a r30) {
                r0 = r29
                r1 = r30
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "PRAGMA table_info(`"
                r2.<init>(r3)
                r2.append(r0)
                java.lang.String r3 = "`)"
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                o5.c r2 = r1.J0(r2)
                boolean r4 = r2.H0()     // Catch: java.lang.Throwable -> L1f2
                r7 = 0
                java.lang.String r9 = "name"
                if (r4 != 0) goto L2e
                bi.y r4 = p042bi.y.f36259a     // Catch: java.lang.Throwable -> L1f2
                r2.close()
                goto L95
            L2b:
                r1 = r0
                goto L1f5
            L2e:
                int r4 = Bi.e.c(r2, r9)     // Catch: java.lang.Throwable -> L1f2
                java.lang.String r11 = "type"
                int r11 = Bi.e.c(r2, r11)     // Catch: java.lang.Throwable -> L1f2
                java.lang.String r12 = "notnull"
                int r12 = Bi.e.c(r2, r12)     // Catch: java.lang.Throwable -> L1f2
                java.lang.String r13 = "pk"
                int r13 = Bi.e.c(r2, r13)     // Catch: java.lang.Throwable -> L1f2
                java.lang.String r14 = "dflt_value"
                int r14 = Bi.e.c(r2, r14)     // Catch: java.lang.Throwable -> L1f2
                ci.c r15 = new ci.c     // Catch: java.lang.Throwable -> L1f2
                r15.<init>()     // Catch: java.lang.Throwable -> L1f2
            L4f:
                java.lang.String r18 = r2.y0(r4)     // Catch: java.lang.Throwable -> L1f2
                java.lang.String r19 = r2.y0(r11)     // Catch: java.lang.Throwable -> L1f2
                long r16 = r2.n0(r12)     // Catch: java.lang.Throwable -> L1f2
                int r16 = (r16 > r7 ? 1 : (r16 == r7 ? 0 : -1))
                if (r16 == 0) goto L62
                r21 = 1
                goto L64
            L62:
                r21 = 0
            L64:
                long r5 = r2.n0(r13)     // Catch: java.lang.Throwable -> L1f2
                int r5 = (int) r5     // Catch: java.lang.Throwable -> L1f2
                boolean r6 = r2.N(r14)     // Catch: java.lang.Throwable -> L1f2
                if (r6 == 0) goto L72
                r20 = 0
                goto L78
            L72:
                java.lang.String r6 = r2.y0(r14)     // Catch: java.lang.Throwable -> L1f2
                r20 = r6
            L78:
                j5.j$a r16 = new j5.j$a     // Catch: java.lang.Throwable -> L1f2
                r22 = 2
                r17 = r5
                r16.<init>(r17, r18, r19, r20, r21, r22)     // Catch: java.lang.Throwable -> L1f2
                r6 = r16
                r5 = r18
                r15.put(r5, r6)     // Catch: java.lang.Throwable -> L1f2
                boolean r5 = r2.H0()     // Catch: java.lang.Throwable -> L1f2
                if (r5 != 0) goto L4f
                ci.c r4 = r15.b()     // Catch: java.lang.Throwable -> L1f2
                r2.close()
            L95:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r5 = "PRAGMA foreign_key_list(`"
                r2.<init>(r5)
                r2.append(r0)
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                o5.c r2 = r1.J0(r2)
                java.lang.String r5 = "id"
                int r5 = Bi.e.c(r2, r5)     // Catch: java.lang.Throwable -> L11e
                java.lang.String r6 = "seq"
                int r6 = Bi.e.c(r2, r6)     // Catch: java.lang.Throwable -> L11e
                java.lang.String r11 = "table"
                int r11 = Bi.e.c(r2, r11)     // Catch: java.lang.Throwable -> L11e
                java.lang.String r12 = "on_delete"
                int r12 = Bi.e.c(r2, r12)     // Catch: java.lang.Throwable -> L11e
                java.lang.String r13 = "on_update"
                int r13 = Bi.e.c(r2, r13)     // Catch: java.lang.Throwable -> L11e
                java.util.List r14 = p197j5.i.b(r2)     // Catch: java.lang.Throwable -> L11e
                r2.reset()     // Catch: java.lang.Throwable -> L11e
                ci.i r15 = new ci.i     // Catch: java.lang.Throwable -> L11e
                r15.<init>()     // Catch: java.lang.Throwable -> L11e
            Ld4:
                boolean r16 = r2.H0()     // Catch: java.lang.Throwable -> L11e
                if (r16 == 0) goto L165
                long r16 = r2.n0(r6)     // Catch: java.lang.Throwable -> L11e
                int r16 = (r16 > r7 ? 1 : (r16 == r7 ? 0 : -1))
                if (r16 == 0) goto Le3
                goto Ld4
            Le3:
                long r7 = r2.n0(r5)     // Catch: java.lang.Throwable -> L11e
                int r7 = (int) r7     // Catch: java.lang.Throwable -> L11e
                java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L11e
                r8.<init>()     // Catch: java.lang.Throwable -> L11e
                java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L11e
                r10.<init>()     // Catch: java.lang.Throwable -> L11e
                r19 = r14
                java.lang.Iterable r19 = (java.lang.Iterable) r19     // Catch: java.lang.Throwable -> L11e
                r20 = r5
                java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L11e
                r5.<init>()     // Catch: java.lang.Throwable -> L11e
                java.util.Iterator r19 = r19.iterator()     // Catch: java.lang.Throwable -> L11e
            L101:
                boolean r21 = r19.hasNext()     // Catch: java.lang.Throwable -> L11e
                if (r21 == 0) goto L122
                r21 = r6
                java.lang.Object r6 = r19.next()     // Catch: java.lang.Throwable -> L11e
                r22 = r14
                r14 = r6
                j5.e r14 = (p197j5.e) r14     // Catch: java.lang.Throwable -> L11e
                int r14 = r14.f60191a     // Catch: java.lang.Throwable -> L11e
                if (r14 != r7) goto L119
                r5.add(r6)     // Catch: java.lang.Throwable -> L11e
            L119:
                r6 = r21
                r14 = r22
                goto L101
            L11e:
                r0 = move-exception
                r1 = r0
                goto L1ec
            L122:
                r21 = r6
                r22 = r14
                java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L11e
            L12a:
                boolean r6 = r5.hasNext()     // Catch: java.lang.Throwable -> L11e
                if (r6 == 0) goto L141
                java.lang.Object r6 = r5.next()     // Catch: java.lang.Throwable -> L11e
                j5.e r6 = (p197j5.e) r6     // Catch: java.lang.Throwable -> L11e
                java.lang.String r7 = r6.f60193c     // Catch: java.lang.Throwable -> L11e
                r8.add(r7)     // Catch: java.lang.Throwable -> L11e
                java.lang.String r6 = r6.f60194d     // Catch: java.lang.Throwable -> L11e
                r10.add(r6)     // Catch: java.lang.Throwable -> L11e
                goto L12a
            L141:
                j5.j$c r23 = new j5.j$c     // Catch: java.lang.Throwable -> L11e
                java.lang.String r24 = r2.y0(r11)     // Catch: java.lang.Throwable -> L11e
                java.lang.String r25 = r2.y0(r12)     // Catch: java.lang.Throwable -> L11e
                java.lang.String r26 = r2.y0(r13)     // Catch: java.lang.Throwable -> L11e
                r27 = r8
                r28 = r10
                r23.<init>(r24, r25, r26, r27, r28)     // Catch: java.lang.Throwable -> L11e
                r5 = r23
                r15.add(r5)     // Catch: java.lang.Throwable -> L11e
                r5 = r20
                r6 = r21
                r14 = r22
                r7 = 0
                goto Ld4
            L165:
                ci.i r5 = G.b.e(r15)     // Catch: java.lang.Throwable -> L11e
                r2.close()
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r6 = "PRAGMA index_list(`"
                r2.<init>(r6)
                r2.append(r0)
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                o5.c r2 = r1.J0(r2)
                int r3 = Bi.e.c(r2, r9)     // Catch: java.lang.Throwable -> L1d1
                java.lang.String r6 = "origin"
                int r6 = Bi.e.c(r2, r6)     // Catch: java.lang.Throwable -> L1d1
                java.lang.String r7 = "unique"
                int r7 = Bi.e.c(r2, r7)     // Catch: java.lang.Throwable -> L1d1
                r8 = -1
                if (r3 == r8) goto L1dc
                if (r6 == r8) goto L1dc
                if (r7 != r8) goto L199
                goto L1dc
            L199:
                ci.i r8 = new ci.i     // Catch: java.lang.Throwable -> L1d1
                r8.<init>()     // Catch: java.lang.Throwable -> L1d1
            L19e:
                boolean r9 = r2.H0()     // Catch: java.lang.Throwable -> L1d1
                if (r9 == 0) goto L1d4
                java.lang.String r9 = r2.y0(r6)     // Catch: java.lang.Throwable -> L1d1
                java.lang.String r10 = "c"
                boolean r9 = r10.equals(r9)     // Catch: java.lang.Throwable -> L1d1
                if (r9 != 0) goto L1b1
                goto L19e
            L1b1:
                java.lang.String r9 = r2.y0(r3)     // Catch: java.lang.Throwable -> L1d1
                long r10 = r2.n0(r7)     // Catch: java.lang.Throwable -> L1d1
                r12 = 1
                int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r10 != 0) goto L1c1
                r10 = 1
                goto L1c2
            L1c1:
                r10 = 0
            L1c2:
                j5.j$d r9 = p197j5.i.c(r1, r9, r10)     // Catch: java.lang.Throwable -> L1d1
                if (r9 != 0) goto L1cd
                r2.close()
            L1cb:
                r10 = 0
                goto L1e0
            L1cd:
                r8.add(r9)     // Catch: java.lang.Throwable -> L1d1
                goto L19e
            L1d1:
                r0 = move-exception
                r1 = r0
                goto L1e6
            L1d4:
                ci.i r10 = G.b.e(r8)     // Catch: java.lang.Throwable -> L1d1
                r2.close()
                goto L1e0
            L1dc:
                r2.close()
                goto L1cb
            L1e0:
                j5.j r1 = new j5.j
                r1.<init>(r0, r4, r5, r10)
                return r1
            L1e6:
                throw r1     // Catch: java.lang.Throwable -> L1e7
            L1e7:
                r0 = move-exception
                N5.b0.b(r2, r1)
                throw r0
            L1ec:
                throw r1     // Catch: java.lang.Throwable -> L1ed
            L1ed:
                r0 = move-exception
                N5.b0.b(r2, r1)
                throw r0
            L1f2:
                r0 = move-exception
                goto L2b
            L1f5:
                throw r1     // Catch: java.lang.Throwable -> L1f6
            L1f6:
                r0 = move-exception
                N5.b0.b(r2, r1)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f60210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f60211b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f60212c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.List<java.lang.String> f60213d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.List<java.lang.String> f60214e;

        public c(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.util.List<java.lang.String> r5, java.util.List<java.lang.String> r6) {
                r1 = this;
                java.lang.String r0 = "referenceTable"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "onDelete"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "onUpdate"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.f60210a = r2
                r1.f60211b = r3
                r1.f60212c = r4
                r1.f60213d = r5
                r1.f60214e = r6
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L4
                r2 = 1
                return r2
            L4:
                boolean r0 = r3 instanceof j5.j.c
                if (r0 != 0) goto L9
                goto L36
            L9:
                j5.j$c r3 = (j5.j.c) r3
                java.lang.String r0 = r3.f60210a
                java.lang.String r1 = r2.f60210a
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 != 0) goto L16
                goto L36
            L16:
                java.lang.String r0 = r2.f60211b
                java.lang.String r1 = r3.f60211b
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L21
                goto L36
            L21:
                java.lang.String r0 = r2.f60212c
                java.lang.String r1 = r3.f60212c
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L2c
                goto L36
            L2c:
                java.util.List<java.lang.String> r0 = r2.f60213d
                java.util.List<java.lang.String> r1 = r3.f60213d
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L38
            L36:
                r2 = 0
                return r2
            L38:
                java.util.List<java.lang.String> r2 = r2.f60214e
                java.util.List<java.lang.String> r3 = r3.f60214e
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                return r2
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f60210a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r3.f60211b
                int r0 = J3.C.a(r0, r1, r2)
                java.lang.String r2 = r3.f60212c
                int r0 = J3.C.a(r0, r1, r2)
                java.util.List<java.lang.String> r2 = r3.f60213d
                int r0 = F9.i.d(r0, r1, r2)
                java.util.List<java.lang.String> r3 = r3.f60214e
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r9 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "\n            |ForeignKey {\n            |   referenceTable = '"
                r0.<init>(r1)
                java.lang.String r1 = r9.f60210a
                r0.append(r1)
                java.lang.String r1 = "',\n            |   onDelete = '"
                r0.append(r1)
                java.lang.String r1 = r9.f60211b
                r0.append(r1)
                java.lang.String r1 = "',\n            |   onUpdate = '"
                r0.append(r1)
                java.lang.String r1 = r9.f60212c
                r0.append(r1)
                java.lang.String r1 = "',\n            |   columnNames = {"
                r0.append(r1)
                java.util.List<java.lang.String> r1 = r9.f60213d
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.List r1 = p042bi.v.D0(r1)
                java.util.Collection r1 = (java.util.Collection) r1
                r2 = r1
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                r4 = 0
                r7 = 62
                java.lang.String r3 = ","
                r5 = 0
                r6 = 0
                java.lang.String r1 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
                Gj.s.k(r1)
                java.lang.String r1 = "},"
                java.lang.String r2 = "    "
                Gj.s.j(r1, r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r0.append(r1)
                java.lang.String r3 = "\n            |   referenceColumnNames = {"
                r0.append(r3)
                java.util.List<java.lang.String> r9 = r9.f60214e
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.List r9 = p042bi.v.D0(r9)
                java.util.Collection r9 = (java.util.Collection) r9
                r3 = r9
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                r5 = 0
                r8 = 62
                java.lang.String r4 = ","
                r6 = 0
                r7 = 0
                java.lang.String r9 = p042bi.v.j0(r3, r4, r5, r6, r7, r8)
                Gj.s.k(r9)
                java.lang.String r9 = " }"
                Gj.s.j(r9, r2)
                r0.append(r1)
                java.lang.String r9 = "\n            |}\n        "
                r0.append(r9)
                java.lang.String r9 = r0.toString()
                java.lang.String r9 = Gj.s.m(r9)
                java.lang.String r9 = Gj.s.j(r9, r2)
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f60215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f60216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.List<java.lang.String> f60217c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.List<java.lang.String> f60218d;

        public d(java.lang.String r2, boolean r3, java.util.List<java.lang.String> r4, java.util.List<java.lang.String> r5) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f60215a = r2
                r1.f60216b = r3
                r1.f60217c = r4
                r1.f60218d = r5
                java.util.Collection r5 = (java.util.Collection) r5
                boolean r2 = r5.isEmpty()
                if (r2 == 0) goto L2c
                int r2 = r4.size()
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>(r2)
                r3 = 0
            L22:
                if (r3 >= r2) goto L2c
                java.lang.String r4 = "ASC"
                r5.add(r4)
                int r3 = r3 + 1
                goto L22
            L2c:
                java.util.List r5 = (java.util.List) r5
                r1.f60218d = r5
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                if (r3 != r4) goto L4
                r3 = 1
                return r3
            L4:
                boolean r0 = r4 instanceof j5.j.d
                r1 = 0
                if (r0 != 0) goto La
                goto L28
            La:
                j5.j$d r4 = (j5.j.d) r4
                boolean r0 = r4.f60216b
                boolean r2 = r3.f60216b
                if (r2 == r0) goto L13
                goto L28
            L13:
                java.util.List<java.lang.String> r0 = r3.f60217c
                java.util.List<java.lang.String> r2 = r4.f60217c
                boolean r0 = r0.equals(r2)
                if (r0 != 0) goto L1e
                goto L28
            L1e:
                java.util.List<java.lang.String> r0 = r3.f60218d
                java.util.List<java.lang.String> r2 = r4.f60218d
                boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
                if (r0 != 0) goto L29
            L28:
                return r1
            L29:
                java.lang.String r3 = r3.f60215a
                java.lang.String r0 = "index_"
                boolean r2 = Gj.w.E(r3, r0, r1)
                java.lang.String r4 = r4.f60215a
                if (r2 == 0) goto L3a
                boolean r3 = Gj.w.E(r4, r0, r1)
                return r3
            L3a:
                boolean r3 = r3.equals(r4)
                return r3
        }

        public final int hashCode() {
                r3 = this;
                r0 = 0
                java.lang.String r1 = r3.f60215a
                java.lang.String r2 = "index_"
                boolean r0 = Gj.w.E(r1, r2, r0)
                if (r0 == 0) goto Lf
                r0 = -1184239155(0xffffffffb969f1cd, float:-2.231069E-4)
                goto L13
            Lf:
                int r0 = r1.hashCode()
            L13:
                r1 = 31
                int r0 = r0 * r1
                boolean r2 = r3.f60216b
                int r0 = r0 + r2
                int r0 = r0 * r1
                java.util.List<java.lang.String> r2 = r3.f60217c
                int r0 = F9.i.d(r0, r1, r2)
                java.util.List<java.lang.String> r3 = r3.f60218d
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r9 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "\n            |Index {\n            |   name = '"
                r0.<init>(r1)
                java.lang.String r1 = r9.f60215a
                r0.append(r1)
                java.lang.String r1 = "',\n            |   unique = '"
                r0.append(r1)
                boolean r1 = r9.f60216b
                r0.append(r1)
                java.lang.String r1 = "',\n            |   columns = {"
                r0.append(r1)
                java.util.List<java.lang.String> r1 = r9.f60217c
                java.util.Collection r1 = (java.util.Collection) r1
                r2 = r1
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                r4 = 0
                r7 = 62
                java.lang.String r3 = ","
                r5 = 0
                r6 = 0
                java.lang.String r1 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
                Gj.s.k(r1)
                java.lang.String r1 = "},"
                java.lang.String r2 = "    "
                Gj.s.j(r1, r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r0.append(r1)
                java.lang.String r3 = "\n            |   orders = {"
                r0.append(r3)
                java.util.List<java.lang.String> r9 = r9.f60218d
                java.util.Collection r9 = (java.util.Collection) r9
                r3 = r9
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                r5 = 0
                r8 = 62
                java.lang.String r4 = ","
                r6 = 0
                r7 = 0
                java.lang.String r9 = p042bi.v.j0(r3, r4, r5, r6, r7, r8)
                Gj.s.k(r9)
                java.lang.String r9 = " }"
                Gj.s.j(r9, r2)
                r0.append(r1)
                java.lang.String r9 = "\n            |}\n        "
                r0.append(r9)
                java.lang.String r9 = r0.toString()
                java.lang.String r9 = Gj.s.m(r9)
                java.lang.String r9 = Gj.s.j(r9, r2)
                return r9
        }
    }

    public j(java.lang.String r2, java.util.Map r3, java.util.AbstractSet r4, java.util.AbstractSet r5) {
            r1 = this;
            java.lang.String r0 = "foreignKeys"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f60199a = r2
            r1.f60200b = r3
            r1.f60201c = r4
            r1.f60202d = r5
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L3a
        L3:
            boolean r0 = r3 instanceof p197j5.j
            if (r0 != 0) goto L8
            goto L2a
        L8:
            j5.j r3 = (p197j5.j) r3
            java.lang.String r0 = r3.f60199a
            java.lang.String r1 = r2.f60199a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L2a
        L15:
            java.lang.Object r0 = r2.f60200b
            java.lang.Object r1 = r3.f60200b
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L20
            goto L2a
        L20:
            java.util.AbstractSet r0 = r2.f60201c
            java.util.AbstractSet r1 = r3.f60201c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2c
        L2a:
            r2 = 0
            return r2
        L2c:
            java.util.AbstractSet r2 = r2.f60202d
            if (r2 == 0) goto L3a
            java.util.AbstractSet r3 = r3.f60202d
            if (r3 != 0) goto L35
            goto L3a
        L35:
            boolean r2 = r2.equals(r3)
            return r2
        L3a:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f60199a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.Object r1 = r2.f60200b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.util.AbstractSet r2 = r2.f60201c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "\n            |TableInfo {\n            |    name = '"
            r0.<init>(r1)
            java.lang.String r1 = r3.f60199a
            r0.append(r1)
            java.lang.String r1 = "',\n            |    columns = {"
            r0.append(r1)
            java.lang.Object r1 = r3.f60200b
            java.util.Collection r1 = r1.values()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            j5.k r2 = new j5.k
            r2.<init>()
            java.util.List r1 = p042bi.v.E0(r1, r2)
            java.util.Collection r1 = (java.util.Collection) r1
            java.lang.String r1 = p197j5.m.b(r1)
            r0.append(r1)
            java.lang.String r1 = "\n            |    foreignKeys = {"
            r0.append(r1)
            java.util.AbstractSet r1 = r3.f60201c
            java.lang.String r1 = p197j5.m.b(r1)
            r0.append(r1)
            java.lang.String r1 = "\n            |    indices = {"
            r0.append(r1)
            java.util.AbstractSet r3 = r3.f60202d
            if (r3 == 0) goto L4c
            j5.l r1 = new j5.l
            r1.<init>()
            java.util.List r3 = p042bi.v.E0(r3, r1)
            goto L4e
        L4c:
            bi.x r3 = p042bi.x.f36258a
        L4e:
            java.util.Collection r3 = (java.util.Collection) r3
            java.lang.String r3 = p197j5.m.b(r3)
            r0.append(r3)
            java.lang.String r3 = "\n            |}\n        "
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r3 = Gj.s.m(r3)
            return r3
    }
}
