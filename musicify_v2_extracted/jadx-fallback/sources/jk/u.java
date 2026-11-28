package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final char[] f61451k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f61452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f61453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f61454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f61455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f61456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList f61457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f61458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f61459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f61460i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f61461j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f61462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f61463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f61464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.String f61465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f61466e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.util.ArrayList f61467f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.util.ArrayList f61468g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.lang.String f61469h;

        public a() {
                r2 = this;
                r2.<init>()
                java.lang.String r0 = ""
                r2.f61463b = r0
                r2.f61464c = r0
                r1 = -1
                r2.f61466e = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r2.f61467f = r1
                r1.add(r0)
                return
        }

        public final void a(java.lang.String r5, java.lang.String r6) {
                r4 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r5, r0)
                java.util.ArrayList r0 = r4.f61468g
                if (r0 != 0) goto L10
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r4.f61468g = r0
            L10:
                java.util.ArrayList r0 = r4.f61468g
                kotlin.jvm.internal.l.d(r0)
                r1 = 0
                java.lang.String r2 = " !\"#$&'(),/:;<=>?@[]\\^`{|}~"
                r3 = 219(0xdb, float:3.07E-43)
                java.lang.String r5 = jk.u.b.a(r1, r1, r3, r5, r2)
                r0.add(r5)
                java.util.ArrayList r4 = r4.f61468g
                kotlin.jvm.internal.l.d(r4)
                if (r6 == 0) goto L2d
                java.lang.String r5 = jk.u.b.a(r1, r1, r3, r6, r2)
                goto L2e
            L2d:
                r5 = 0
            L2e:
                r4.add(r5)
                return
        }

        public final jk.u b() {
                r13 = this;
                java.lang.String r1 = r13.f61462a
                if (r1 == 0) goto L8d
                java.lang.String r0 = r13.f61463b
                r2 = 0
                r3 = 7
                java.lang.String r0 = jk.u.b.c(r2, r2, r0, r3)
                java.lang.String r4 = r13.f61464c
                java.lang.String r4 = jk.u.b.c(r2, r2, r4, r3)
                r5 = r3
                r3 = r4
                java.lang.String r4 = r13.f61465d
                if (r4 == 0) goto L85
                r6 = r5
                int r5 = r13.c()
                java.util.ArrayList r7 = r13.f61467f
                r8 = r6
                java.util.ArrayList r6 = new java.util.ArrayList
                r9 = 10
                int r10 = p042bi.p.A(r7, r9)
                r6.<init>(r10)
                java.util.Iterator r7 = r7.iterator()
            L2f:
                boolean r10 = r7.hasNext()
                if (r10 == 0) goto L43
                java.lang.Object r10 = r7.next()
                java.lang.String r10 = (java.lang.String) r10
                java.lang.String r10 = jk.u.b.c(r2, r2, r10, r8)
                r6.add(r10)
                goto L2f
            L43:
                java.util.ArrayList r7 = r13.f61468g
                r10 = 0
                if (r7 == 0) goto L70
                java.util.ArrayList r11 = new java.util.ArrayList
                int r9 = p042bi.p.A(r7, r9)
                r11.<init>(r9)
                java.util.Iterator r7 = r7.iterator()
            L55:
                boolean r9 = r7.hasNext()
                if (r9 == 0) goto L6e
                java.lang.Object r9 = r7.next()
                java.lang.String r9 = (java.lang.String) r9
                if (r9 == 0) goto L69
                r12 = 3
                java.lang.String r9 = jk.u.b.c(r2, r2, r9, r12)
                goto L6a
            L69:
                r9 = r10
            L6a:
                r11.add(r9)
                goto L55
            L6e:
                r7 = r11
                goto L71
            L70:
                r7 = r10
            L71:
                java.lang.String r9 = r13.f61469h
                if (r9 == 0) goto L79
                java.lang.String r10 = jk.u.b.c(r2, r2, r9, r8)
            L79:
                r8 = r10
                java.lang.String r9 = r13.toString()
                r2 = r0
                jk.u r0 = new jk.u
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return r0
            L85:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "host == null"
                r13.<init>(r0)
                throw r13
            L8d:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "scheme == null"
                r13.<init>(r0)
                throw r13
        }

        public final int c() {
                r2 = this;
                int r0 = r2.f61466e
                r1 = -1
                if (r0 == r1) goto L6
                return r0
            L6:
                java.lang.String r2 = r2.f61462a
                kotlin.jvm.internal.l.d(r2)
                java.lang.String r0 = "http"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L16
                r1 = 80
                goto L20
            L16:
                java.lang.String r0 = "https"
                boolean r2 = r2.equals(r0)
                if (r2 == 0) goto L20
                r1 = 443(0x1bb, float:6.21E-43)
            L20:
                return r1
        }

        public final void d(jk.u r19, java.lang.String r20) {
                r18 = this;
                r0 = r18
                r1 = r19
                r2 = r20
                r4 = 1
                java.lang.String r5 = "input"
                kotlin.jvm.internal.l.g(r2, r5)
                byte[] r5 = kk.b.f62957a
                int r5 = r2.length()
                r6 = 0
                int r5 = kk.b.n(r6, r5, r2)
                int r7 = r2.length()
                int r7 = kk.b.o(r5, r7, r2)
                int r8 = r7 - r5
                r9 = -1
                r10 = 91
                r11 = 2
                r12 = 58
                if (r8 >= r11) goto L2a
                goto L7f
            L2a:
                char r8 = r2.charAt(r5)
                r13 = 97
                int r14 = kotlin.jvm.internal.l.h(r8, r13)
                r15 = 65
                if (r14 < 0) goto L40
                r14 = 122(0x7a, float:1.71E-43)
                int r14 = kotlin.jvm.internal.l.h(r8, r14)
                if (r14 <= 0) goto L4f
            L40:
                int r14 = kotlin.jvm.internal.l.h(r8, r15)
                if (r14 < 0) goto L7f
                r14 = 90
                int r8 = kotlin.jvm.internal.l.h(r8, r14)
                if (r8 <= 0) goto L4f
                goto L7f
            L4f:
                int r8 = r5 + 1
            L51:
                if (r8 >= r7) goto L7f
                char r14 = r2.charAt(r8)
                if (r13 > r14) goto L5e
                r13 = 123(0x7b, float:1.72E-43)
                if (r14 >= r13) goto L5e
                goto L78
            L5e:
                if (r15 > r14) goto L63
                if (r14 >= r10) goto L63
                goto L78
            L63:
                r13 = 48
                if (r13 > r14) goto L6a
                if (r14 >= r12) goto L6a
                goto L78
            L6a:
                r13 = 43
                if (r14 != r13) goto L6f
                goto L78
            L6f:
                r13 = 45
                if (r14 != r13) goto L74
                goto L78
            L74:
                r13 = 46
                if (r14 != r13) goto L7c
            L78:
                int r8 = r8 + r4
                r13 = 97
                goto L51
            L7c:
                if (r14 != r12) goto L7f
                goto L80
            L7f:
                r8 = r9
            L80:
                java.lang.String r13 = "http"
                java.lang.String r14 = "https"
                java.lang.String r15 = "this as java.lang.String…ing(startIndex, endIndex)"
                if (r8 == r9) goto Lc4
                r16 = 6
                java.lang.String r3 = "https:"
                boolean r3 = Gj.w.D(r2, r3, r5, r4)
                if (r3 == 0) goto L97
                r0.f61462a = r14
                int r5 = r5 + 6
                goto Lcc
            L97:
                java.lang.String r3 = "http:"
                boolean r3 = Gj.w.D(r2, r3, r5, r4)
                if (r3 == 0) goto La4
                r0.f61462a = r13
                int r5 = r5 + 5
                goto Lcc
            La4:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = "Expected URL scheme 'http' or 'https' but was '"
                r1.<init>(r3)
                java.lang.String r2 = r2.substring(r6, r8)
                kotlin.jvm.internal.l.f(r2, r15)
                r1.append(r2)
                r2 = 39
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            Lc4:
                r16 = 6
                if (r1 == 0) goto L37c
                java.lang.String r3 = r1.f61452a
                r0.f61462a = r3
            Lcc:
                r17 = r4
                r3 = r5
                r8 = r6
            Ld0:
                r4 = 47
                r10 = 92
                if (r3 >= r7) goto Le7
                char r12 = r2.charAt(r3)
                if (r12 == r10) goto Lde
                if (r12 != r4) goto Le7
            Lde:
                int r8 = r8 + 1
                int r3 = r3 + 1
                r10 = 91
                r12 = 58
                goto Ld0
            Le7:
                java.util.ArrayList r3 = r0.f61467f
                java.lang.String r12 = " \"'<>#"
                java.lang.String r10 = ""
                r4 = 35
                if (r8 >= r11) goto L13a
                if (r1 == 0) goto L13a
                java.lang.String r11 = r0.f61462a
                java.lang.String r9 = r1.f61452a
                boolean r9 = kotlin.jvm.internal.l.c(r9, r11)
                if (r9 != 0) goto Lfe
                goto L13a
            Lfe:
                java.lang.String r8 = r1.e()
                r0.f61463b = r8
                java.lang.String r8 = r1.a()
                r0.f61464c = r8
                java.lang.String r8 = r1.f61455d
                r0.f61465d = r8
                int r8 = r1.f61456e
                r0.f61466e = r8
                r3.clear()
                java.util.ArrayList r8 = r1.c()
                r3.addAll(r8)
                if (r5 == r7) goto L124
                char r8 = r2.charAt(r5)
                if (r8 != r4) goto L25d
            L124:
                java.lang.String r1 = r1.d()
                if (r1 == 0) goto L135
                r8 = 211(0xd3, float:2.96E-43)
                java.lang.String r1 = jk.u.b.a(r6, r6, r8, r1, r12)
                java.util.ArrayList r1 = jk.u.b.d(r1)
                goto L136
            L135:
                r1 = 0
            L136:
                r0.f61468g = r1
                goto L25d
            L13a:
                int r5 = r5 + r8
                r1 = r6
                r8 = r1
            L13d:
                java.lang.String r9 = "@/\\?#"
                int r9 = kk.b.f(r5, r7, r2, r9)
                if (r9 == r7) goto L14b
                char r11 = r2.charAt(r9)
            L149:
                r6 = -1
                goto L14d
            L14b:
                r11 = -1
                goto L149
            L14d:
                if (r11 == r6) goto L1c3
                if (r11 == r4) goto L1c3
                r6 = 47
                if (r11 == r6) goto L1c3
                r6 = 92
                if (r11 == r6) goto L1c3
                r6 = 63
                if (r11 == r6) goto L1c3
                r6 = 64
                if (r11 == r6) goto L163
            L161:
                r6 = 0
                goto L13d
            L163:
                java.lang.String r6 = " \"':;<=>@[]^`{}|/\\?#"
                java.lang.String r11 = "%40"
                if (r1 != 0) goto L19c
                r19 = r1
                r4 = 58
                int r1 = kk.b.g(r2, r4, r5, r9)
                r4 = 240(0xf0, float:3.36E-43)
                java.lang.String r5 = jk.u.b.a(r5, r1, r4, r2, r6)
                if (r8 == 0) goto L184
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r4 = r0.f61463b
                java.lang.String r5 = F9.k.c(r8, r4, r11, r5)
            L184:
                r0.f61463b = r5
                if (r1 == r9) goto L195
                int r1 = r1 + 1
                r4 = 240(0xf0, float:3.36E-43)
                java.lang.String r1 = jk.u.b.a(r1, r9, r4, r2, r6)
                r0.f61464c = r1
                r1 = r17
                goto L199
            L195:
                r4 = 240(0xf0, float:3.36E-43)
                r1 = r19
            L199:
                r8 = r17
                goto L1be
            L19c:
                r19 = r1
                r4 = 240(0xf0, float:3.36E-43)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r4 = r0.f61464c
                r1.append(r4)
                r1.append(r11)
                r4 = 240(0xf0, float:3.36E-43)
                java.lang.String r5 = jk.u.b.a(r5, r9, r4, r2, r6)
                r1.append(r5)
                java.lang.String r1 = r1.toString()
                r0.f61464c = r1
                r1 = r19
            L1be:
                int r5 = r9 + 1
                r4 = 35
                goto L161
            L1c3:
                r1 = r5
            L1c4:
                if (r1 >= r9) goto L1e5
                char r4 = r2.charAt(r1)
                r6 = 91
                if (r4 != r6) goto L1dd
            L1ce:
                int r1 = r1 + 1
                if (r1 >= r9) goto L1da
                char r4 = r2.charAt(r1)
                r8 = 93
                if (r4 != r8) goto L1ce
            L1da:
                r8 = 58
                goto L1e2
            L1dd:
                r8 = 58
                if (r4 != r8) goto L1e2
                goto L1e6
            L1e2:
                int r1 = r1 + 1
                goto L1c4
            L1e5:
                r1 = r9
            L1e6:
                int r4 = r1 + 1
                r6 = 4
                r8 = 34
                if (r4 >= r9) goto L233
                java.lang.String r6 = jk.u.b.c(r5, r1, r2, r6)
                java.lang.String r6 = Bh.b.k(r6)
                r0.f61465d = r6
                r6 = 248(0xf8, float:3.48E-43)
                java.lang.String r6 = jk.u.b.a(r4, r9, r6, r2, r10)     // Catch: java.lang.NumberFormatException -> L20a
                int r6 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.NumberFormatException -> L20a
                r11 = r17
                if (r11 > r6) goto L20a
                r11 = 65536(0x10000, float:9.1835E-41)
                if (r6 >= r11) goto L20a
                goto L20b
            L20a:
                r6 = -1
            L20b:
                r0.f61466e = r6
                r11 = -1
                if (r6 == r11) goto L211
                goto L258
            L211:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Invalid URL port: \""
                r0.<init>(r1)
                java.lang.String r1 = r2.substring(r4, r9)
                kotlin.jvm.internal.l.f(r1, r15)
                r0.append(r1)
                r0.append(r8)
                java.lang.String r0 = r0.toString()
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r0 = r0.toString()
                r1.<init>(r0)
                throw r1
            L233:
                r11 = -1
                java.lang.String r4 = jk.u.b.c(r5, r1, r2, r6)
                java.lang.String r4 = Bh.b.k(r4)
                r0.f61465d = r4
                java.lang.String r4 = r0.f61462a
                kotlin.jvm.internal.l.d(r4)
                boolean r6 = r4.equals(r13)
                if (r6 == 0) goto L24c
                r4 = 80
                goto L256
            L24c:
                boolean r4 = r4.equals(r14)
                if (r4 == 0) goto L255
                r4 = 443(0x1bb, float:6.21E-43)
                goto L256
            L255:
                r4 = r11
            L256:
                r0.f61466e = r4
            L258:
                java.lang.String r4 = r0.f61465d
                if (r4 == 0) goto L35a
                r5 = r9
            L25d:
                java.lang.String r1 = "?#"
                int r1 = kk.b.f(r5, r7, r2, r1)
                if (r5 != r1) goto L269
            L265:
                r17 = 1
                goto L324
            L269:
                char r4 = r2.charAt(r5)
                r6 = 47
                if (r4 == r6) goto L275
                r6 = 92
                if (r4 != r6) goto L278
            L275:
                r17 = 1
                goto L284
            L278:
                int r4 = r3.size()
                r17 = 1
                int r4 = r4 + (-1)
                r3.set(r4, r10)
                goto L28c
            L284:
                r3.clear()
                r3.add(r10)
                int r5 = r5 + 1
            L28c:
                if (r5 >= r1) goto L265
                java.lang.String r4 = "/\\"
                int r4 = kk.b.f(r5, r1, r2, r4)
                if (r4 >= r1) goto L298
                r6 = 1
                goto L299
            L298:
                r6 = 0
            L299:
                java.lang.String r8 = " \"<>^`{}|/\\?#"
                r9 = 240(0xf0, float:3.36E-43)
                java.lang.String r5 = jk.u.b.a(r5, r4, r9, r2, r8)
                java.lang.String r8 = "."
                boolean r8 = r5.equals(r8)
                if (r8 != 0) goto L2f1
                java.lang.String r8 = "%2e"
                boolean r8 = r5.equalsIgnoreCase(r8)
                if (r8 == 0) goto L2b2
                goto L2f1
            L2b2:
                java.lang.String r8 = ".."
                boolean r8 = r5.equals(r8)
                if (r8 != 0) goto L2f4
                java.lang.String r8 = "%2e."
                boolean r8 = r5.equalsIgnoreCase(r8)
                if (r8 != 0) goto L2f4
                java.lang.String r8 = ".%2e"
                boolean r8 = r5.equalsIgnoreCase(r8)
                if (r8 != 0) goto L2f4
                java.lang.String r8 = "%2e%2e"
                boolean r8 = r5.equalsIgnoreCase(r8)
                if (r8 == 0) goto L2d3
                goto L2f4
            L2d3:
                r11 = 1
                java.lang.Object r8 = J3.C1330c.b(r11, r3)
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8
                int r8 = r8.length()
                if (r8 != 0) goto L2e9
                int r8 = r3.size()
                int r8 = r8 - r11
                r3.set(r8, r5)
                goto L2ec
            L2e9:
                r3.add(r5)
            L2ec:
                if (r6 == 0) goto L2f1
                r3.add(r10)
            L2f1:
                r17 = 1
                goto L31b
            L2f4:
                int r5 = r3.size()
                r17 = 1
                int r5 = r5 + (-1)
                java.lang.Object r5 = r3.remove(r5)
                java.lang.String r5 = (java.lang.String) r5
                int r5 = r5.length()
                if (r5 != 0) goto L318
                boolean r5 = r3.isEmpty()
                if (r5 != 0) goto L318
                int r5 = r3.size()
                int r5 = r5 + (-1)
                r3.set(r5, r10)
                goto L31b
            L318:
                r3.add(r10)
            L31b:
                if (r6 == 0) goto L321
                int r5 = r4 + 1
                goto L28c
            L321:
                r5 = r4
                goto L28c
            L324:
                if (r1 >= r7) goto L343
                char r3 = r2.charAt(r1)
                r6 = 63
                if (r3 != r6) goto L343
                r3 = 35
                int r4 = kk.b.g(r2, r3, r1, r7)
                int r1 = r1 + 1
                r3 = 208(0xd0, float:2.91E-43)
                java.lang.String r1 = jk.u.b.a(r1, r4, r3, r2, r12)
                java.util.ArrayList r1 = jk.u.b.d(r1)
                r0.f61468g = r1
                r1 = r4
            L343:
                if (r1 >= r7) goto L359
                char r3 = r2.charAt(r1)
                r4 = 35
                if (r3 != r4) goto L359
                r17 = 1
                int r1 = r1 + 1
                r3 = 176(0xb0, float:2.47E-43)
                java.lang.String r1 = jk.u.b.a(r1, r7, r3, r2, r10)
                r0.f61469h = r1
            L359:
                return
            L35a:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r3 = "Invalid URL host: \""
                r0.<init>(r3)
                java.lang.String r1 = r2.substring(r5, r1)
                kotlin.jvm.internal.l.f(r1, r15)
                r0.append(r1)
                r0.append(r8)
                java.lang.String r0 = r0.toString()
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r0 = r0.toString()
                r1.<init>(r0)
                throw r1
            L37c:
                int r0 = r2.length()
                r1 = r16
                if (r0 <= r1) goto L38f
                java.lang.String r0 = Gj.B.q0(r1, r2)
                java.lang.String r1 = "..."
                java.lang.String r0 = r0.concat(r1)
                goto L390
            L38f:
                r0 = r2
            L390:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "Expected URL scheme 'http' or 'https' but no scheme was found for "
                java.lang.String r0 = A.b.e(r2, r0)
                r1.<init>(r0)
                throw r1
        }

        public final java.lang.String toString() {
                r6 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r6.f61462a
                if (r1 == 0) goto L12
                r0.append(r1)
                java.lang.String r1 = "://"
                r0.append(r1)
                goto L17
            L12:
                java.lang.String r1 = "//"
                r0.append(r1)
            L17:
                java.lang.String r1 = r6.f61463b
                int r1 = r1.length()
                r2 = 58
                if (r1 <= 0) goto L22
                goto L2a
            L22:
                java.lang.String r1 = r6.f61464c
                int r1 = r1.length()
                if (r1 <= 0) goto L44
            L2a:
                java.lang.String r1 = r6.f61463b
                r0.append(r1)
                java.lang.String r1 = r6.f61464c
                int r1 = r1.length()
                if (r1 <= 0) goto L3f
                r0.append(r2)
                java.lang.String r1 = r6.f61464c
                r0.append(r1)
            L3f:
                r1 = 64
                r0.append(r1)
            L44:
                java.lang.String r1 = r6.f61465d
                if (r1 == 0) goto L63
                boolean r1 = Gj.A.G(r1, r2)
                if (r1 == 0) goto L5e
                r1 = 91
                r0.append(r1)
                java.lang.String r1 = r6.f61465d
                r0.append(r1)
                r1 = 93
                r0.append(r1)
                goto L63
            L5e:
                java.lang.String r1 = r6.f61465d
                r0.append(r1)
            L63:
                int r1 = r6.f61466e
                r3 = -1
                if (r1 != r3) goto L6c
                java.lang.String r1 = r6.f61462a
                if (r1 == 0) goto L91
            L6c:
                int r1 = r6.c()
                java.lang.String r4 = r6.f61462a
                if (r4 == 0) goto L8b
                java.lang.String r5 = "http"
                boolean r5 = r4.equals(r5)
                if (r5 == 0) goto L7f
                r3 = 80
                goto L89
            L7f:
                java.lang.String r5 = "https"
                boolean r4 = r4.equals(r5)
                if (r4 == 0) goto L89
                r3 = 443(0x1bb, float:6.21E-43)
            L89:
                if (r1 == r3) goto L91
            L8b:
                r0.append(r2)
                r0.append(r1)
            L91:
                java.util.ArrayList r1 = r6.f61467f
                java.lang.String r2 = "<this>"
                kotlin.jvm.internal.l.g(r1, r2)
                int r2 = r1.size()
                r3 = 0
            L9d:
                if (r3 >= r2) goto Lb0
                r4 = 47
                r0.append(r4)
                java.lang.Object r4 = r1.get(r3)
                java.lang.String r4 = (java.lang.String) r4
                r0.append(r4)
                int r3 = r3 + 1
                goto L9d
            Lb0:
                java.util.ArrayList r1 = r6.f61468g
                if (r1 == 0) goto Lc1
                r1 = 63
                r0.append(r1)
                java.util.ArrayList r1 = r6.f61468g
                kotlin.jvm.internal.l.d(r1)
                jk.u.b.e(r1, r0)
            Lc1:
                java.lang.String r1 = r6.f61469h
                if (r1 == 0) goto Lcf
                r1 = 35
                r0.append(r1)
                java.lang.String r6 = r6.f61469h
                r0.append(r6)
            Lcf:
                java.lang.String r6 = r0.toString()
                java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
                kotlin.jvm.internal.l.f(r6, r0)
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static java.lang.String a(int r17, int r18, int r19, java.lang.String r20, java.lang.String r21) {
                r0 = r20
                r1 = r21
                r2 = r19 & 1
                r3 = 0
                if (r2 == 0) goto Lb
                r2 = r3
                goto Ld
            Lb:
                r2 = r17
            Ld:
                r4 = r19 & 2
                if (r4 == 0) goto L16
                int r4 = r0.length()
                goto L18
            L16:
                r4 = r18
            L18:
                r5 = r19 & 8
                r6 = 1
                if (r5 == 0) goto L1f
                r5 = r3
                goto L20
            L1f:
                r5 = r6
            L20:
                r7 = r19 & 16
                if (r7 == 0) goto L26
                r7 = r3
                goto L27
            L26:
                r7 = r6
            L27:
                r8 = r19 & 32
                if (r8 == 0) goto L2d
                r8 = r3
                goto L2e
            L2d:
                r8 = r6
            L2e:
                r9 = r19 & 64
                if (r9 == 0) goto L33
                goto L34
            L33:
                r3 = r6
            L34:
                java.lang.String r6 = "<this>"
                kotlin.jvm.internal.l.g(r0, r6)
                r6 = r2
            L3a:
                if (r6 >= r4) goto L108
                int r9 = r0.codePointAt(r6)
                r10 = 32
                r11 = 128(0x80, float:1.8E-43)
                r12 = 43
                r13 = 37
                r14 = 127(0x7f, float:1.78E-43)
                if (r9 < r10) goto L70
                if (r9 == r14) goto L70
                if (r9 < r11) goto L52
                if (r3 == 0) goto L70
            L52:
                char r15 = (char) r9
                boolean r15 = Gj.A.G(r1, r15)
                if (r15 != 0) goto L70
                if (r9 != r13) goto L65
                if (r5 == 0) goto L70
                if (r7 == 0) goto L65
                boolean r15 = b(r6, r4, r0)
                if (r15 == 0) goto L70
            L65:
                if (r9 != r12) goto L6a
                if (r8 == 0) goto L6a
                goto L70
            L6a:
                int r9 = java.lang.Character.charCount(r9)
                int r6 = r6 + r9
                goto L3a
            L70:
                wk.f r9 = new wk.f
                r9.<init>()
                r9.L0(r2, r6, r0)
                r2 = 0
            L79:
                if (r6 >= r4) goto L103
                int r15 = r0.codePointAt(r6)
                if (r5 == 0) goto L92
                r13 = 9
                if (r15 == r13) goto Lc2
                r13 = 10
                if (r15 == r13) goto Lc2
                r13 = 12
                if (r15 == r13) goto Lc2
                r13 = 13
                if (r15 != r13) goto L92
                goto Lc2
            L92:
                if (r15 != r12) goto La1
                if (r8 == 0) goto La1
                if (r5 == 0) goto L9b
                java.lang.String r13 = "+"
                goto L9d
            L9b:
                java.lang.String r13 = "%2B"
            L9d:
                r9.M0(r13)
                goto Lc2
            La1:
                if (r15 < r10) goto Lc5
                if (r15 == r14) goto Lc5
                if (r15 < r11) goto La9
                if (r3 == 0) goto Lc5
            La9:
                char r13 = (char) r15
                boolean r13 = Gj.A.G(r1, r13)
                if (r13 != 0) goto Lc5
                r13 = 37
                if (r15 != r13) goto Lbf
                if (r5 == 0) goto Lc5
                if (r7 == 0) goto Lbf
                boolean r13 = b(r6, r4, r0)
                if (r13 != 0) goto Lbf
                goto Lc5
            Lbf:
                r9.N0(r15)
            Lc2:
                r11 = 37
                goto Lf7
            Lc5:
                if (r2 != 0) goto Lcc
                wk.f r2 = new wk.f
                r2.<init>()
            Lcc:
                r2.N0(r15)
            Lcf:
                boolean r13 = r2.h()
                if (r13 != 0) goto Lc2
                byte r13 = r2.m()
                r10 = r13 & 255(0xff, float:3.57E-43)
                r11 = 37
                r9.o0(r11)
                char[] r16 = jk.u.f61451k
                int r10 = r10 >> 4
                r10 = r10 & 15
                char r10 = r16[r10]
                r9.o0(r10)
                r10 = r13 & 15
                char r10 = r16[r10]
                r9.o0(r10)
                r10 = 32
                r11 = 128(0x80, float:1.8E-43)
                goto Lcf
            Lf7:
                int r10 = java.lang.Character.charCount(r15)
                int r6 = r6 + r10
                r13 = r11
                r10 = 32
                r11 = 128(0x80, float:1.8E-43)
                goto L79
            L103:
                java.lang.String r0 = r9.z()
                return r0
            L108:
                java.lang.String r0 = r0.substring(r2, r4)
                java.lang.String r1 = "this as java.lang.String…ing(startIndex, endIndex)"
                kotlin.jvm.internal.l.f(r0, r1)
                return r0
        }

        public static boolean b(int r2, int r3, java.lang.String r4) {
                int r0 = r2 + 2
                if (r0 >= r3) goto L24
                char r3 = r4.charAt(r2)
                r1 = 37
                if (r3 != r1) goto L24
                r3 = 1
                int r2 = r2 + r3
                char r2 = r4.charAt(r2)
                int r2 = kk.b.r(r2)
                r1 = -1
                if (r2 == r1) goto L24
                char r2 = r4.charAt(r0)
                int r2 = kk.b.r(r2)
                if (r2 == r1) goto L24
                return r3
            L24:
                r2 = 0
                return r2
        }

        public static java.lang.String c(int r8, int r9, java.lang.String r10, int r11) {
                r0 = r11 & 1
                r1 = 0
                if (r0 == 0) goto L6
                r8 = r1
            L6:
                r0 = r11 & 2
                if (r0 == 0) goto Le
                int r9 = r10.length()
            Le:
                r11 = r11 & 4
                if (r11 == 0) goto L13
                goto L14
            L13:
                r1 = 1
            L14:
                java.lang.String r11 = "<this>"
                kotlin.jvm.internal.l.g(r10, r11)
                r11 = r8
            L1a:
                if (r11 >= r9) goto L80
                char r0 = r10.charAt(r11)
                r2 = 43
                r3 = 37
                if (r0 == r3) goto L2e
                if (r0 != r2) goto L2b
                if (r1 == 0) goto L2b
                goto L2e
            L2b:
                int r11 = r11 + 1
                goto L1a
            L2e:
                wk.f r0 = new wk.f
                r0.<init>()
                r0.L0(r8, r11, r10)
            L36:
                if (r11 >= r9) goto L7b
                int r8 = r10.codePointAt(r11)
                if (r8 != r3) goto L66
                int r4 = r11 + 2
                if (r4 >= r9) goto L66
                int r5 = r11 + 1
                char r5 = r10.charAt(r5)
                int r5 = kk.b.r(r5)
                char r6 = r10.charAt(r4)
                int r6 = kk.b.r(r6)
                r7 = -1
                if (r5 == r7) goto L72
                if (r6 == r7) goto L72
                int r11 = r5 << 4
                int r11 = r11 + r6
                r0.o0(r11)
                int r8 = java.lang.Character.charCount(r8)
                int r11 = r8 + r4
                goto L36
            L66:
                if (r8 != r2) goto L72
                if (r1 == 0) goto L72
                r8 = 32
                r0.o0(r8)
                int r11 = r11 + 1
                goto L36
            L72:
                r0.N0(r8)
                int r8 = java.lang.Character.charCount(r8)
                int r11 = r11 + r8
                goto L36
            L7b:
                java.lang.String r8 = r0.z()
                return r8
            L80:
                java.lang.String r8 = r10.substring(r8, r9)
                java.lang.String r9 = "this as java.lang.String…ing(startIndex, endIndex)"
                kotlin.jvm.internal.l.f(r8, r9)
                return r8
        }

        public static java.util.ArrayList d(java.lang.String r6) {
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1 = 0
            L6:
                int r2 = r6.length()
                if (r1 > r2) goto L4f
                r2 = 38
                r3 = 4
                int r2 = Gj.A.N(r6, r2, r1, r3)
                r4 = -1
                if (r2 != r4) goto L1a
                int r2 = r6.length()
            L1a:
                r5 = 61
                int r3 = Gj.A.N(r6, r5, r1, r3)
                java.lang.String r5 = "this as java.lang.String…ing(startIndex, endIndex)"
                if (r3 == r4) goto L3e
                if (r3 <= r2) goto L27
                goto L3e
            L27:
                java.lang.String r1 = r6.substring(r1, r3)
                kotlin.jvm.internal.l.f(r1, r5)
                r0.add(r1)
                int r3 = r3 + 1
                java.lang.String r1 = r6.substring(r3, r2)
                kotlin.jvm.internal.l.f(r1, r5)
                r0.add(r1)
                goto L4c
            L3e:
                java.lang.String r1 = r6.substring(r1, r2)
                kotlin.jvm.internal.l.f(r1, r5)
                r0.add(r1)
                r1 = 0
                r0.add(r1)
            L4c:
                int r1 = r2 + 1
                goto L6
            L4f:
                return r0
        }

        public static void e(java.util.ArrayList r6, java.lang.StringBuilder r7) {
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r6, r0)
                r0 = 0
                int r1 = r6.size()
                ui.f r0 = p425ui.j.n(r0, r1)
                r1 = 2
                ui.d r0 = p425ui.j.m(r1, r0)
                int r1 = r0.f76976a
                int r2 = r0.f76977b
                int r0 = r0.f76978c
                if (r0 <= 0) goto L1d
                if (r1 <= r2) goto L21
            L1d:
                if (r0 >= 0) goto L47
                if (r2 > r1) goto L47
            L21:
                java.lang.Object r3 = r6.get(r1)
                java.lang.String r3 = (java.lang.String) r3
                int r4 = r1 + 1
                java.lang.Object r4 = r6.get(r4)
                java.lang.String r4 = (java.lang.String) r4
                if (r1 <= 0) goto L36
                r5 = 38
                r7.append(r5)
            L36:
                r7.append(r3)
                if (r4 == 0) goto L43
                r3 = 61
                r7.append(r3)
                r7.append(r4)
            L43:
                if (r1 == r2) goto L47
                int r1 = r1 + r0
                goto L21
            L47:
                return
        }
    }

    static {
            r0 = 16
            char[] r0 = new char[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70} // fill-array
            jk.u.f61451k = r0
            return
    }

    public u(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, java.util.ArrayList r7, java.util.ArrayList r8, java.lang.String r9, java.lang.String r10) {
            r1 = this;
            java.lang.String r0 = "scheme"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "host"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f61452a = r2
            r1.f61453b = r3
            r1.f61454c = r4
            r1.f61455d = r5
            r1.f61456e = r6
            r1.f61457f = r7
            r1.f61458g = r8
            r1.f61459h = r9
            r1.f61460i = r10
            java.lang.String r3 = "https"
            boolean r2 = r2.equals(r3)
            r1.f61461j = r2
            return
    }

    public final java.lang.String a() {
            r4 = this;
            java.lang.String r0 = r4.f61454c
            int r0 = r0.length()
            if (r0 != 0) goto Lb
            java.lang.String r4 = ""
            return r4
        Lb:
            java.lang.String r0 = r4.f61452a
            int r0 = r0.length()
            int r0 = r0 + 3
            java.lang.String r4 = r4.f61460i
            r1 = 58
            r2 = 4
            int r0 = Gj.A.N(r4, r1, r0, r2)
            int r0 = r0 + 1
            r1 = 64
            r2 = 0
            r3 = 6
            int r1 = Gj.A.N(r4, r1, r2, r3)
            java.lang.String r4 = r4.substring(r0, r1)
            java.lang.String r0 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.l.f(r4, r0)
            return r4
    }

    public final java.lang.String b() {
            r3 = this;
            java.lang.String r0 = r3.f61452a
            int r0 = r0.length()
            int r0 = r0 + 3
            java.lang.String r3 = r3.f61460i
            r1 = 47
            r2 = 4
            int r0 = Gj.A.N(r3, r1, r0, r2)
            int r1 = r3.length()
            java.lang.String r2 = "?#"
            int r1 = kk.b.f(r0, r1, r3, r2)
            java.lang.String r3 = r3.substring(r0, r1)
            java.lang.String r0 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
    }

    public final java.util.ArrayList c() {
            r6 = this;
            java.lang.String r0 = r6.f61452a
            int r0 = r0.length()
            int r0 = r0 + 3
            java.lang.String r6 = r6.f61460i
            r1 = 47
            r2 = 4
            int r0 = Gj.A.N(r6, r1, r0, r2)
            int r2 = r6.length()
            java.lang.String r3 = "?#"
            int r2 = kk.b.f(r0, r2, r6, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L20:
            if (r0 >= r2) goto L36
            int r0 = r0 + 1
            int r4 = kk.b.g(r6, r1, r0, r2)
            java.lang.String r0 = r6.substring(r0, r4)
            java.lang.String r5 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.l.f(r0, r5)
            r3.add(r0)
            r0 = r4
            goto L20
        L36:
            return r3
    }

    public final java.lang.String d() {
            r3 = this;
            java.util.ArrayList r0 = r3.f61458g
            if (r0 != 0) goto L6
            r3 = 0
            return r3
        L6:
            java.lang.String r3 = r3.f61460i
            r0 = 63
            r1 = 0
            r2 = 6
            int r0 = Gj.A.N(r3, r0, r1, r2)
            int r0 = r0 + 1
            int r1 = r3.length()
            r2 = 35
            int r1 = kk.b.g(r3, r2, r0, r1)
            java.lang.String r3 = r3.substring(r0, r1)
            java.lang.String r0 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
    }

    public final java.lang.String e() {
            r3 = this;
            java.lang.String r0 = r3.f61453b
            int r0 = r0.length()
            if (r0 != 0) goto Lb
            java.lang.String r3 = ""
            return r3
        Lb:
            java.lang.String r0 = r3.f61452a
            int r0 = r0.length()
            int r0 = r0 + 3
            java.lang.String r1 = ":@"
            java.lang.String r3 = r3.f61460i
            int r2 = r3.length()
            int r1 = kk.b.f(r0, r2, r3, r1)
            java.lang.String r3 = r3.substring(r0, r1)
            java.lang.String r0 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof jk.u
            if (r0 == 0) goto L12
            jk.u r2 = (jk.u) r2
            java.lang.String r2 = r2.f61460i
            java.lang.String r1 = r1.f61460i
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final jk.u.a f() {
            r6 = this;
            jk.u$a r0 = new jk.u$a
            r0.<init>()
            java.lang.String r1 = r6.f61452a
            r0.f61462a = r1
            java.lang.String r2 = r6.e()
            r0.f61463b = r2
            java.lang.String r2 = r6.a()
            r0.f61464c = r2
            java.lang.String r2 = r6.f61455d
            r0.f61465d = r2
            java.lang.String r2 = "scheme"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "http"
            boolean r2 = r1.equals(r2)
            r3 = -1
            if (r2 == 0) goto L2a
            r1 = 80
            goto L36
        L2a:
            java.lang.String r2 = "https"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L35
            r1 = 443(0x1bb, float:6.21E-43)
            goto L36
        L35:
            r1 = r3
        L36:
            int r2 = r6.f61456e
            if (r2 == r1) goto L3b
            r3 = r2
        L3b:
            r0.f61466e = r3
            java.util.ArrayList r1 = r0.f61467f
            r1.clear()
            java.util.ArrayList r2 = r6.c()
            r1.addAll(r2)
            java.lang.String r1 = r6.d()
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L5e
            r4 = 211(0xd3, float:2.96E-43)
            java.lang.String r5 = " \"'<>#"
            java.lang.String r1 = jk.u.b.a(r3, r3, r4, r1, r5)
            java.util.ArrayList r1 = jk.u.b.d(r1)
            goto L5f
        L5e:
            r1 = r2
        L5f:
            r0.f61468g = r1
            java.lang.String r1 = r6.f61459h
            if (r1 != 0) goto L66
            goto L7a
        L66:
            java.lang.String r6 = r6.f61460i
            r1 = 35
            r2 = 6
            int r1 = Gj.A.N(r6, r1, r3, r2)
            int r1 = r1 + 1
            java.lang.String r2 = r6.substring(r1)
            java.lang.String r6 = "this as java.lang.String).substring(startIndex)"
            kotlin.jvm.internal.l.f(r2, r6)
        L7a:
            r0.f61469h = r2
            return r0
    }

    public final jk.u.a g(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "link"
            kotlin.jvm.internal.l.g(r2, r0)
            jk.u$a r0 = new jk.u$a     // Catch: java.lang.IllegalArgumentException -> Le
            r0.<init>()     // Catch: java.lang.IllegalArgumentException -> Le
            r0.d(r1, r2)     // Catch: java.lang.IllegalArgumentException -> Le
            return r0
        Le:
            r1 = 0
            return r1
    }

    public final java.lang.String h() {
            r5 = this;
            java.lang.String r0 = "/..."
            jk.u$a r5 = r5.g(r0)
            kotlin.jvm.internal.l.d(r5)
            java.lang.String r0 = ""
            r1 = 0
            java.lang.String r2 = " \"':;<=>@[]^`{}|/\\?#"
            r3 = 251(0xfb, float:3.52E-43)
            java.lang.String r4 = jk.u.b.a(r1, r1, r3, r0, r2)
            r5.f61463b = r4
            java.lang.String r0 = jk.u.b.a(r1, r1, r3, r0, r2)
            r5.f61464c = r0
            jk.u r5 = r5.b()
            java.lang.String r5 = r5.f61460i
            return r5
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f61460i
            int r0 = r0.hashCode()
            return r0
    }

    public final java.net.URI i() {
            r11 = this;
            jk.u$a r11 = r11.f()
            java.lang.String r0 = r11.f61465d
            java.lang.String r1 = "replaceAll(...)"
            java.lang.String r2 = ""
            java.lang.String r3 = "compile(...)"
            r4 = 0
            if (r0 == 0) goto L24
            java.lang.String r5 = "[\"<>^`{|}]"
            java.util.regex.Pattern r5 = java.util.regex.Pattern.compile(r5)
            kotlin.jvm.internal.l.f(r5, r3)
            java.util.regex.Matcher r0 = r5.matcher(r0)
            java.lang.String r0 = r0.replaceAll(r2)
            kotlin.jvm.internal.l.f(r0, r1)
            goto L25
        L24:
            r0 = r4
        L25:
            r11.f61465d = r0
            java.util.ArrayList r0 = r11.f61467f
            int r5 = r0.size()
            r6 = 0
            r7 = r6
        L2f:
            if (r7 >= r5) goto L45
            java.lang.Object r8 = r0.get(r7)
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r9 = "[]"
            r10 = 227(0xe3, float:3.18E-43)
            java.lang.String r8 = jk.u.b.a(r6, r6, r10, r8, r9)
            r0.set(r7, r8)
            int r7 = r7 + 1
            goto L2f
        L45:
            java.util.ArrayList r0 = r11.f61468g
            if (r0 == 0) goto L68
            int r5 = r0.size()
            r7 = r6
        L4e:
            if (r7 >= r5) goto L68
            java.lang.Object r8 = r0.get(r7)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L61
            java.lang.String r9 = "\\^`{|}"
            r10 = 195(0xc3, float:2.73E-43)
            java.lang.String r8 = jk.u.b.a(r6, r6, r10, r8, r9)
            goto L62
        L61:
            r8 = r4
        L62:
            r0.set(r7, r8)
            int r7 = r7 + 1
            goto L4e
        L68:
            java.lang.String r0 = r11.f61469h
            if (r0 == 0) goto L74
            java.lang.String r4 = " \"#<>\\^`{|}"
            r5 = 163(0xa3, float:2.28E-43)
            java.lang.String r4 = jk.u.b.a(r6, r6, r5, r0, r4)
        L74:
            r11.f61469h = r4
            java.lang.String r11 = r11.toString()
            java.net.URI r0 = new java.net.URI     // Catch: java.net.URISyntaxException -> L80
            r0.<init>(r11)     // Catch: java.net.URISyntaxException -> L80
            return r0
        L80:
            r0 = move-exception
            java.lang.String r4 = "[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]"
            java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r4)     // Catch: java.lang.Exception -> L9f
            kotlin.jvm.internal.l.f(r4, r3)     // Catch: java.lang.Exception -> L9f
            java.util.regex.Matcher r11 = r4.matcher(r11)     // Catch: java.lang.Exception -> L9f
            java.lang.String r11 = r11.replaceAll(r2)     // Catch: java.lang.Exception -> L9f
            kotlin.jvm.internal.l.f(r11, r1)     // Catch: java.lang.Exception -> L9f
            java.net.URI r11 = java.net.URI.create(r11)     // Catch: java.lang.Exception -> L9f
            java.lang.String r0 = "{\n      // Unlikely edge…Unexpected!\n      }\n    }"
            kotlin.jvm.internal.l.f(r11, r0)
            return r11
        L9f:
            java.lang.RuntimeException r11 = new java.lang.RuntimeException
            r11.<init>(r0)
            throw r11
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f61460i
            return r0
    }
}
