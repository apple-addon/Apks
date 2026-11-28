package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.util.regex.Pattern f61412j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.util.regex.Pattern f61413k = null;
    public static final java.util.regex.Pattern l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final java.util.regex.Pattern f61414m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f61415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f61416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f61417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f61418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f61419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f61420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f61421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f61422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f61423i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f61424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f61425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f61426c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.String f61427d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.lang.String f61428e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f61429f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f61430g;

        public a() {
                r2 = this;
                r2.<init>()
                r0 = 253402300799999(0xe677d21fdbff, double:1.251973714024093E-309)
                r2.f61426c = r0
                java.lang.String r0 = "/"
                r2.f61428e = r0
                return
        }

        public final jk.l a() {
                r11 = this;
                jk.l r0 = new jk.l
                java.lang.String r1 = r11.f61424a
                if (r1 == 0) goto L2c
                java.lang.String r2 = r11.f61425b
                if (r2 == 0) goto L24
                long r3 = r11.f61426c
                java.lang.String r5 = r11.f61427d
                if (r5 == 0) goto L1c
                java.lang.String r6 = r11.f61428e
                boolean r7 = r11.f61429f
                boolean r9 = r11.f61430g
                r10 = 0
                r8 = 0
                r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10)
                return r0
            L1c:
                java.lang.NullPointerException r11 = new java.lang.NullPointerException
                java.lang.String r0 = "builder.domain == null"
                r11.<init>(r0)
                throw r11
            L24:
                java.lang.NullPointerException r11 = new java.lang.NullPointerException
                java.lang.String r0 = "builder.value == null"
                r11.<init>(r0)
                throw r11
            L2c:
                java.lang.NullPointerException r11 = new java.lang.NullPointerException
                java.lang.String r0 = "builder.name == null"
                r11.<init>(r0)
                throw r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static int a(java.lang.String r4, int r5, int r6, boolean r7) {
            L0:
                if (r5 >= r6) goto L3c
                char r0 = r4.charAt(r5)
                r1 = 32
                r2 = 1
                if (r0 >= r1) goto Lf
                r1 = 9
                if (r0 != r1) goto L33
            Lf:
                r1 = 127(0x7f, float:1.78E-43)
                if (r0 >= r1) goto L33
                r1 = 48
                r3 = 58
                if (r1 > r0) goto L1c
                if (r0 >= r3) goto L1c
                goto L33
            L1c:
                r1 = 97
                if (r1 > r0) goto L25
                r1 = 123(0x7b, float:1.72E-43)
                if (r0 >= r1) goto L25
                goto L33
            L25:
                r1 = 65
                if (r1 > r0) goto L2e
                r1 = 91
                if (r0 >= r1) goto L2e
                goto L33
            L2e:
                if (r0 != r3) goto L31
                goto L33
            L31:
                r0 = 0
                goto L34
            L33:
                r0 = r2
            L34:
                r1 = r7 ^ 1
                if (r0 != r1) goto L39
                return r5
            L39:
                int r5 = r5 + 1
                goto L0
            L3c:
                return r6
        }

        public static jk.l b(jk.u r33, java.lang.String r34) {
                r1 = r33
                r2 = r34
                r3 = 1
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "setCookie"
                kotlin.jvm.internal.l.g(r2, r0)
                long r4 = java.lang.System.currentTimeMillis()
                byte[] r0 = kk.b.f62957a
                int r0 = r2.length()
                r6 = 59
                r7 = 0
                int r0 = kk.b.g(r2, r6, r7, r0)
                r8 = 61
                int r9 = kk.b.g(r2, r8, r7, r0)
                r10 = 0
                if (r9 != r0) goto L2a
                goto L48
            L2a:
                java.lang.String r12 = kk.b.z(r7, r9, r2)
                int r11 = r12.length()
                if (r11 != 0) goto L35
                goto L48
            L35:
                int r11 = kk.b.m(r12)
                r13 = -1
                if (r11 == r13) goto L3d
                goto L48
            L3d:
                int r9 = r9 + r3
                java.lang.String r9 = kk.b.z(r9, r0, r2)
                int r11 = kk.b.m(r9)
                if (r11 == r13) goto L49
            L48:
                return r10
            L49:
                int r0 = r0 + r3
                int r11 = r2.length()
                r15 = 253402300799999(0xe677d21fdbff, double:1.251973714024093E-309)
                r19 = r3
                r22 = r19
                r21 = r7
                r23 = r21
                r26 = r23
                r3 = r10
                r24 = r15
                r17 = -1
            L62:
                r27 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r29 = -9223372036854775808
                if (r0 >= r11) goto L124
                r31 = -1
                int r13 = kk.b.g(r2, r6, r0, r11)
                int r14 = kk.b.g(r2, r8, r0, r13)
                java.lang.String r0 = kk.b.z(r0, r14, r2)
                if (r14 >= r13) goto L82
                int r14 = r14 + 1
                java.lang.String r14 = kk.b.z(r14, r13, r2)
                goto L84
            L82:
                java.lang.String r14 = ""
            L84:
                java.lang.String r6 = "expires"
                boolean r6 = r0.equalsIgnoreCase(r6)
                if (r6 == 0) goto L98
                int r0 = r14.length()     // Catch: java.lang.Throwable -> L11c
                long r24 = d(r0, r14)     // Catch: java.lang.Throwable -> L11c
            L94:
                r23 = r19
                goto L11c
            L98:
                java.lang.String r6 = "max-age"
                boolean r6 = r0.equalsIgnoreCase(r6)
                if (r6 == 0) goto Ld1
                long r17 = java.lang.Long.parseLong(r14)     // Catch: java.lang.NumberFormatException -> Lad
                r27 = 0
                int r0 = (r17 > r27 ? 1 : (r17 == r27 ? 0 : -1))
                if (r0 > 0) goto L94
                r17 = r29
                goto L94
            Lad:
                r0 = move-exception
                java.lang.String r6 = "-?\\d+"
                java.util.regex.Pattern r6 = java.util.regex.Pattern.compile(r6)
                java.lang.String r8 = "compile(...)"
                kotlin.jvm.internal.l.f(r6, r8)
                java.util.regex.Matcher r6 = r6.matcher(r14)
                boolean r6 = r6.matches()
                if (r6 == 0) goto Ld0
                java.lang.String r0 = "-"
                boolean r0 = Gj.w.E(r14, r0, r7)
                if (r0 == 0) goto Lcd
                r27 = r29
            Lcd:
                r17 = r27
                goto L94
            Ld0:
                throw r0
            Ld1:
                java.lang.String r6 = "domain"
                boolean r6 = r0.equalsIgnoreCase(r6)
                if (r6 == 0) goto Lfd
                java.lang.String r0 = "."
                boolean r6 = Gj.w.x(r14, r0, r7)     // Catch: java.lang.Throwable -> L11c
                if (r6 != 0) goto Lf5
                java.lang.String r0 = Gj.A.V(r14, r0)     // Catch: java.lang.Throwable -> L11c
                java.lang.String r0 = Bh.b.k(r0)     // Catch: java.lang.Throwable -> L11c
                if (r0 == 0) goto Lef
                r3 = r0
                r22 = r7
                goto L11c
            Lef:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L11c
                r0.<init>()     // Catch: java.lang.Throwable -> L11c
                throw r0     // Catch: java.lang.Throwable -> L11c
            Lf5:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L11c
                java.lang.String r6 = "Failed requirement."
                r0.<init>(r6)     // Catch: java.lang.Throwable -> L11c
                throw r0     // Catch: java.lang.Throwable -> L11c
            Lfd:
                java.lang.String r6 = "path"
                boolean r6 = r0.equalsIgnoreCase(r6)
                if (r6 == 0) goto L107
                r10 = r14
                goto L11c
            L107:
                java.lang.String r6 = "secure"
                boolean r6 = r0.equalsIgnoreCase(r6)
                if (r6 == 0) goto L112
                r26 = r19
                goto L11c
            L112:
                java.lang.String r6 = "httponly"
                boolean r0 = r0.equalsIgnoreCase(r6)
                if (r0 == 0) goto L11c
                r21 = r19
            L11c:
                int r0 = r13 + 1
                r6 = 59
                r8 = 61
                goto L62
            L124:
                r31 = -1
                int r0 = (r17 > r29 ? 1 : (r17 == r29 ? 0 : -1))
                if (r0 != 0) goto L12d
                r14 = r29
                goto L151
            L12d:
                int r0 = (r17 > r31 ? 1 : (r17 == r31 ? 0 : -1))
                if (r0 == 0) goto L14f
                r13 = 9223372036854775(0x20c49ba5e353f7, double:4.663754807431093E-308)
                int r0 = (r17 > r13 ? 1 : (r17 == r13 ? 0 : -1))
                if (r0 > 0) goto L13f
                r0 = 1000(0x3e8, float:1.401E-42)
                long r13 = (long) r0
                long r27 = r17 * r13
            L13f:
                long r27 = r4 + r27
                int r0 = (r27 > r4 ? 1 : (r27 == r4 ? 0 : -1))
                if (r0 < 0) goto L14d
                int r0 = (r27 > r15 ? 1 : (r27 == r15 ? 0 : -1))
                if (r0 <= 0) goto L14a
                goto L14d
            L14a:
                r14 = r27
                goto L151
            L14d:
                r14 = r15
                goto L151
            L14f:
                r14 = r24
            L151:
                java.lang.String r0 = r1.f61455d
                if (r3 != 0) goto L157
                r3 = r0
                goto L17f
            L157:
                boolean r2 = kotlin.jvm.internal.l.c(r0, r3)
                if (r2 == 0) goto L15e
                goto L17f
            L15e:
                boolean r2 = Gj.w.x(r0, r3, r7)
                if (r2 == 0) goto L191
                int r2 = r0.length()
                int r4 = r3.length()
                int r2 = r2 - r4
                int r2 = r2 + (-1)
                char r2 = r0.charAt(r2)
                r4 = 46
                if (r2 != r4) goto L191
                Gj.n r2 = kk.b.f62962f
                boolean r2 = r2.e(r0)
                if (r2 != 0) goto L191
            L17f:
                int r0 = r0.length()
                int r2 = r3.length()
                if (r0 == r2) goto L193
                okhttp3.internal.publicsuffix.PublicSuffixDatabase r0 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.f67452g
                java.lang.String r0 = r0.a(r3)
                if (r0 != 0) goto L193
            L191:
                r10 = 0
                goto L1ca
            L193:
                java.lang.String r0 = "/"
                if (r10 == 0) goto L1a1
                boolean r2 = Gj.w.E(r10, r0, r7)
                if (r2 != 0) goto L19e
                goto L1a1
            L19e:
                r17 = r10
                goto L1b9
            L1a1:
                java.lang.String r1 = r1.b()
                r2 = 47
                r4 = 6
                int r2 = Gj.A.R(r1, r2, r7, r4)
                if (r2 == 0) goto L1b7
                java.lang.String r0 = r1.substring(r7, r2)
                java.lang.String r1 = "this as java.lang.String…ing(startIndex, endIndex)"
                kotlin.jvm.internal.l.f(r0, r1)
            L1b7:
                r10 = r0
                goto L19e
            L1b9:
                jk.l r11 = new jk.l
                r16 = r3
                r13 = r9
                r19 = r21
                r21 = r22
                r20 = r23
                r18 = r26
                r11.<init>(r12, r13, r14, r16, r17, r18, r19, r20, r21)
                r10 = r11
            L1ca:
                return r10
        }

        public static java.util.List c(jk.u r4, jk.t r5) {
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "headers"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "Set-Cookie"
                java.util.List r5 = r5.s(r0)
                int r0 = r5.size()
                r1 = 0
                r2 = 0
            L16:
                if (r2 >= r0) goto L32
                java.lang.Object r3 = r5.get(r2)
                java.lang.String r3 = (java.lang.String) r3
                jk.l r3 = b(r4, r3)
                if (r3 != 0) goto L25
                goto L2f
            L25:
                if (r1 != 0) goto L2c
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
            L2c:
                r1.add(r3)
            L2f:
                int r2 = r2 + 1
                goto L16
            L32:
                if (r1 == 0) goto L3e
                java.util.List r4 = java.util.Collections.unmodifiableList(r1)
                java.lang.String r5 = "{\n        Collections.un…ableList(cookies)\n      }"
                kotlin.jvm.internal.l.f(r4, r5)
                return r4
            L3e:
                bi.x r4 = p042bi.x.f36258a
                return r4
        }

        public static long d(int r14, java.lang.String r15) {
                r0 = 0
                int r1 = a(r15, r0, r14, r0)
                java.util.regex.Pattern r2 = jk.l.f61414m
                java.util.regex.Matcher r2 = r2.matcher(r15)
                r3 = -1
                r4 = r3
                r5 = r4
                r6 = r5
                r7 = r6
                r8 = r7
                r9 = r8
            L12:
                r10 = 1
                r11 = 2
                if (r1 >= r14) goto Lc7
                int r12 = r1 + 1
                int r12 = a(r15, r12, r14, r10)
                r2.region(r1, r12)
                java.lang.String r1 = "matcher.group(1)"
                if (r5 != r3) goto L56
                java.util.regex.Pattern r13 = jk.l.f61414m
                java.util.regex.Matcher r13 = r2.usePattern(r13)
                boolean r13 = r13.matches()
                if (r13 == 0) goto L56
                java.lang.String r5 = r2.group(r10)
                kotlin.jvm.internal.l.f(r5, r1)
                int r5 = java.lang.Integer.parseInt(r5)
                java.lang.String r1 = r2.group(r11)
                java.lang.String r8 = "matcher.group(2)"
                kotlin.jvm.internal.l.f(r1, r8)
                int r8 = java.lang.Integer.parseInt(r1)
                r1 = 3
                java.lang.String r1 = r2.group(r1)
                java.lang.String r9 = "matcher.group(3)"
                kotlin.jvm.internal.l.f(r1, r9)
                int r9 = java.lang.Integer.parseInt(r1)
                goto Lbf
            L56:
                if (r6 != r3) goto L70
                java.util.regex.Pattern r11 = jk.l.l
                java.util.regex.Matcher r11 = r2.usePattern(r11)
                boolean r11 = r11.matches()
                if (r11 == 0) goto L70
                java.lang.String r6 = r2.group(r10)
                kotlin.jvm.internal.l.f(r6, r1)
                int r6 = java.lang.Integer.parseInt(r6)
                goto Lbf
            L70:
                if (r7 != r3) goto La6
                java.util.regex.Pattern r11 = jk.l.f61413k
                java.util.regex.Matcher r13 = r2.usePattern(r11)
                boolean r13 = r13.matches()
                if (r13 == 0) goto La6
                java.lang.String r7 = r2.group(r10)
                kotlin.jvm.internal.l.f(r7, r1)
                java.util.Locale r1 = java.util.Locale.US
                java.lang.String r10 = "US"
                kotlin.jvm.internal.l.f(r1, r10)
                java.lang.String r1 = r7.toLowerCase(r1)
                java.lang.String r7 = "this as java.lang.String).toLowerCase(locale)"
                kotlin.jvm.internal.l.f(r1, r7)
                java.lang.String r7 = r11.pattern()
                java.lang.String r10 = "MONTH_PATTERN.pattern()"
                kotlin.jvm.internal.l.f(r7, r10)
                r10 = 6
                int r1 = Gj.A.O(r7, r1, r0, r0, r10)
                int r7 = r1 / 4
                goto Lbf
            La6:
                if (r4 != r3) goto Lbf
                java.util.regex.Pattern r11 = jk.l.f61412j
                java.util.regex.Matcher r11 = r2.usePattern(r11)
                boolean r11 = r11.matches()
                if (r11 == 0) goto Lbf
                java.lang.String r4 = r2.group(r10)
                kotlin.jvm.internal.l.f(r4, r1)
                int r4 = java.lang.Integer.parseInt(r4)
            Lbf:
                int r12 = r12 + 1
                int r1 = a(r15, r12, r14, r0)
                goto L12
            Lc7:
                r14 = 70
                if (r14 > r4) goto Ld1
                r15 = 100
                if (r4 >= r15) goto Ld1
                int r4 = r4 + 1900
            Ld1:
                if (r4 < 0) goto Ld7
                if (r4 >= r14) goto Ld7
                int r4 = r4 + 2000
            Ld7:
                r14 = 1601(0x641, float:2.243E-42)
                java.lang.String r15 = "Failed requirement."
                if (r4 < r14) goto L141
                if (r7 == r3) goto L13b
                if (r10 > r6) goto L135
                r14 = 32
                if (r6 >= r14) goto L135
                if (r5 < 0) goto L12f
                r14 = 24
                if (r5 >= r14) goto L12f
                if (r8 < 0) goto L129
                r14 = 60
                if (r8 >= r14) goto L129
                if (r9 < 0) goto L123
                if (r9 >= r14) goto L123
                java.util.GregorianCalendar r14 = new java.util.GregorianCalendar
                java.util.TimeZone r15 = kk.b.f62961e
                r14.<init>(r15)
                r14.setLenient(r0)
                r14.set(r10, r4)
                int r7 = r7 - r10
                r14.set(r11, r7)
                r15 = 5
                r14.set(r15, r6)
                r15 = 11
                r14.set(r15, r5)
                r15 = 12
                r14.set(r15, r8)
                r15 = 13
                r14.set(r15, r9)
                r15 = 14
                r14.set(r15, r0)
                long r14 = r14.getTimeInMillis()
                return r14
            L123:
                java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
                r14.<init>(r15)
                throw r14
            L129:
                java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
                r14.<init>(r15)
                throw r14
            L12f:
                java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
                r14.<init>(r15)
                throw r14
            L135:
                java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
                r14.<init>(r15)
                throw r14
            L13b:
                java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
                r14.<init>(r15)
                throw r14
            L141:
                java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
                r14.<init>(r15)
                throw r14
        }
    }

    static {
            java.lang.String r0 = "(\\d{2,4})[^\\d]*"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            jk.l.f61412j = r0
            java.lang.String r0 = "(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            jk.l.f61413k = r0
            java.lang.String r0 = "(\\d{1,2})[^\\d]*"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            jk.l.l = r0
            java.lang.String r0 = "(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            jk.l.f61414m = r0
            return
    }

    public l(java.lang.String r1, java.lang.String r2, long r3, java.lang.String r5, java.lang.String r6, boolean r7, boolean r8, boolean r9, boolean r10) {
            r0 = this;
            r0.<init>()
            r0.f61415a = r1
            r0.f61416b = r2
            r0.f61417c = r3
            r0.f61418d = r5
            r0.f61419e = r6
            r0.f61420f = r7
            r0.f61421g = r8
            r0.f61422h = r9
            r0.f61423i = r10
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof jk.l
            if (r0 == 0) goto L50
            jk.l r5 = (jk.l) r5
            java.lang.String r0 = r5.f61415a
            java.lang.String r1 = r4.f61415a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L50
            java.lang.String r0 = r5.f61416b
            java.lang.String r1 = r4.f61416b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L50
            long r0 = r5.f61417c
            long r2 = r4.f61417c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L50
            java.lang.String r0 = r5.f61418d
            java.lang.String r1 = r4.f61418d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L50
            java.lang.String r0 = r5.f61419e
            java.lang.String r1 = r4.f61419e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L50
            boolean r0 = r5.f61420f
            boolean r1 = r4.f61420f
            if (r0 != r1) goto L50
            boolean r0 = r5.f61421g
            boolean r1 = r4.f61421g
            if (r0 != r1) goto L50
            boolean r0 = r5.f61422h
            boolean r1 = r4.f61422h
            if (r0 != r1) goto L50
            boolean r5 = r5.f61423i
            boolean r4 = r4.f61423i
            if (r5 != r4) goto L50
            r4 = 1
            return r4
        L50:
            r4 = 0
            return r4
    }

    @org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
    public final int hashCode() {
            r5 = this;
            java.lang.String r0 = r5.f61415a
            r1 = 527(0x20f, float:7.38E-43)
            r2 = 31
            int r0 = J3.C.a(r1, r2, r0)
            java.lang.String r1 = r5.f61416b
            int r0 = J3.C.a(r0, r2, r1)
            long r3 = r5.f61417c
            int r0 = F9.h.b(r0, r2, r3)
            java.lang.String r1 = r5.f61418d
            int r0 = J3.C.a(r0, r2, r1)
            java.lang.String r1 = r5.f61419e
            int r0 = J3.C.a(r0, r2, r1)
            boolean r1 = r5.f61420f
            int r0 = F9.j.b(r0, r2, r1)
            boolean r1 = r5.f61421g
            int r0 = F9.j.b(r0, r2, r1)
            boolean r1 = r5.f61422h
            int r0 = F9.j.b(r0, r2, r1)
            boolean r5 = r5.f61423i
            int r5 = java.lang.Boolean.hashCode(r5)
            int r5 = r5 + r0
            return r5
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r5.f61415a
            r0.append(r1)
            r1 = 61
            r0.append(r1)
            java.lang.String r1 = r5.f61416b
            r0.append(r1)
            boolean r1 = r5.f61422h
            if (r1 == 0) goto L44
            long r1 = r5.f61417c
            r3 = -9223372036854775808
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 != 0) goto L26
            java.lang.String r1 = "; max-age=0"
            r0.append(r1)
            goto L44
        L26:
            java.lang.String r3 = "; expires="
            r0.append(r3)
            java.util.Date r3 = new java.util.Date
            r3.<init>(r1)
            ok.c$a r1 = ok.c.f67431a
            java.lang.Object r1 = r1.get()
            java.text.DateFormat r1 = (java.text.DateFormat) r1
            java.lang.String r1 = r1.format(r3)
            java.lang.String r2 = "STANDARD_DATE_FORMAT.get().format(this)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.append(r1)
        L44:
            boolean r1 = r5.f61423i
            if (r1 != 0) goto L52
            java.lang.String r1 = "; domain="
            r0.append(r1)
            java.lang.String r1 = r5.f61418d
            r0.append(r1)
        L52:
            java.lang.String r1 = "; path="
            r0.append(r1)
            java.lang.String r1 = r5.f61419e
            r0.append(r1)
            boolean r1 = r5.f61420f
            if (r1 == 0) goto L65
            java.lang.String r1 = "; secure"
            r0.append(r1)
        L65:
            boolean r5 = r5.f61421g
            if (r5 == 0) goto L6e
            java.lang.String r5 = "; httponly"
            r0.append(r5)
        L6e:
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = "toString()"
            kotlin.jvm.internal.l.f(r5, r0)
            return r5
    }
}
