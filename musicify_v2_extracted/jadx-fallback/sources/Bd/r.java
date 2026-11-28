package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends java.text.DateFormat {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.regex.Pattern f1271f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.regex.Pattern f1272g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String[] f1273h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.util.TimeZone f1274j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.util.Locale f1275k = null;
    public static final java.text.SimpleDateFormat l = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Bd.r f1276x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final java.util.GregorianCalendar f1277y = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient java.util.TimeZone f1278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Locale f1279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Boolean f1280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient java.util.Calendar f1281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient java.text.DateFormat f1282e;

    static {
            java.lang.String r0 = "\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            Bd.r.f1271f = r0
            java.lang.String r0 = "\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d[T]\\d\\d[:]\\d\\d(?:[:]\\d\\d)?(\\.\\d+)?(Z|[+-]\\d\\d(?:[:]?\\d\\d)?)?"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)     // Catch: java.lang.Throwable -> L4b
            Bd.r.f1272g = r0
            java.lang.String r0 = "yyyy-MM-dd'T'HH:mm:ss.SSSZ"
            java.lang.String r1 = "yyyy-MM-dd'T'HH:mm:ss.SSS"
            java.lang.String r2 = "EEE, dd MMM yyyy HH:mm:ss zzz"
            java.lang.String r3 = "yyyy-MM-dd"
            java.lang.String[] r1 = new java.lang.String[]{r0, r1, r2, r3}
            Bd.r.f1273h = r1
            java.lang.String r1 = "UTC"
            java.util.TimeZone r1 = java.util.TimeZone.getTimeZone(r1)
            Bd.r.f1274j = r1
            java.util.Locale r3 = java.util.Locale.US
            Bd.r.f1275k = r3
            java.text.SimpleDateFormat r4 = new java.text.SimpleDateFormat
            r4.<init>(r2, r3)
            Bd.r.l = r4
            r4.setTimeZone(r1)
            java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat
            r2.<init>(r0, r3)
            r2.setTimeZone(r1)
            Bd.r r0 = new Bd.r
            r0.<init>()
            Bd.r.f1276x = r0
            java.util.GregorianCalendar r0 = new java.util.GregorianCalendar
            r0.<init>(r1, r3)
            Bd.r.f1277y = r0
            return
        L4b:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }

    public r() {
            r1 = this;
            r1.<init>()
            java.util.Locale r0 = Bd.r.f1275k
            r1.f1279b = r0
            return
    }

    public r(java.util.TimeZone r1, java.util.Locale r2, java.lang.Boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f1278a = r1
            r0.f1279b = r2
            r0.f1280c = r3
            return
    }

    public static int b(int r1, java.lang.String r2) {
            char r0 = r2.charAt(r1)
            int r0 = r0 + (-48)
            int r0 = r0 * 10
            int r1 = r1 + 1
            char r1 = r2.charAt(r1)
            int r1 = r1 + (-48)
            int r1 = r1 + r0
            return r1
    }

    public static int c(java.lang.String r2) {
            r0 = 0
            char r0 = r2.charAt(r0)
            int r0 = r0 + (-48)
            int r0 = r0 * 1000
            r1 = 1
            char r1 = r2.charAt(r1)
            int r1 = r1 + (-48)
            int r1 = r1 * 100
            int r1 = r1 + r0
            r0 = 2
            char r0 = r2.charAt(r0)
            int r0 = r0 + (-48)
            int r0 = r0 * 10
            int r0 = r0 + r1
            r1 = 3
            char r2 = r2.charAt(r1)
            int r2 = r2 + (-48)
            int r2 = r2 + r0
            return r2
    }

    public static void g(java.lang.StringBuffer r3, int r4) {
            int r0 = r4 / 10
            r1 = 48
            if (r0 != 0) goto La
            r3.append(r1)
            goto L13
        La:
            int r2 = r0 + 48
            char r2 = (char) r2
            r3.append(r2)
            int r0 = r0 * 10
            int r4 = r4 - r0
        L13:
            int r4 = r4 + r1
            char r4 = (char) r4
            r3.append(r4)
            return
    }

    public static void h(java.lang.StringBuffer r2, int r3) {
            int r0 = r3 / 100
            if (r0 != 0) goto Ld
            r0 = 48
            r2.append(r0)
            r2.append(r0)
            goto L1b
        Ld:
            r1 = 99
            if (r0 <= r1) goto L15
            r2.append(r0)
            goto L18
        L15:
            g(r2, r0)
        L18:
            int r0 = r0 * 100
            int r3 = r3 - r0
        L1b:
            g(r2, r3)
            return
    }

    public final java.util.Calendar a(java.util.TimeZone r3) {
            r2 = this;
            java.util.Calendar r0 = r2.f1281d
            if (r0 != 0) goto Le
            java.util.GregorianCalendar r0 = Bd.r.f1277y
            java.lang.Object r0 = r0.clone()
            java.util.Calendar r0 = (java.util.Calendar) r0
            r2.f1281d = r0
        Le:
            java.util.TimeZone r1 = r0.getTimeZone()
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1b
            r0.setTimeZone(r3)
        L1b:
            boolean r2 = r2.isLenient()
            r0.setLenient(r2)
            return r0
    }

    @Override // java.text.DateFormat, java.text.Format
    public final java.lang.Object clone() {
            r3 = this;
            Bd.r r0 = new Bd.r
            java.util.TimeZone r1 = r3.f1278a
            java.lang.Boolean r2 = r3.f1280c
            java.util.Locale r3 = r3.f1279b
            r0.<init>(r1, r3, r2)
            return r0
    }

    public final java.util.Date e(java.lang.String r18) throws java.lang.IllegalArgumentException, java.text.ParseException {
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r1.length()
            java.util.TimeZone r3 = r0.f1278a
            if (r3 == 0) goto L19
            int r3 = r2 + (-1)
            char r3 = r1.charAt(r3)
            r4 = 90
            if (r4 == r3) goto L19
            java.util.TimeZone r3 = r0.f1278a
            goto L1b
        L19:
            java.util.TimeZone r3 = Bd.r.f1274j
        L1b:
            java.util.Calendar r4 = r0.a(r3)
            r4.clear()
            r3 = 1
            java.lang.String r11 = "Cannot parse date \""
            r5 = 8
            r12 = 10
            r6 = 5
            r13 = 14
            r14 = 0
            if (r2 > r12) goto L5c
            java.util.regex.Pattern r2 = Bd.r.f1271f
            java.util.regex.Matcher r2 = r2.matcher(r1)
            boolean r2 = r2.matches()
            if (r2 == 0) goto L58
            int r0 = c(r1)
            int r2 = b(r6, r1)
            int r6 = r2 + (-1)
            int r7 = b(r5, r1)
            r10 = 0
            r8 = 0
            r9 = 0
            r5 = r0
            r4.set(r5, r6, r7, r8, r9, r10)
            r4.set(r13, r14)
            java.util.Date r0 = r4.getTime()
            return r0
        L58:
            java.lang.String r2 = "yyyy-MM-dd"
            goto L130
        L5c:
            java.util.regex.Pattern r7 = Bd.r.f1272g
            java.util.regex.Matcher r15 = r7.matcher(r1)
            boolean r7 = r15.matches()
            if (r7 == 0) goto L12e
            r0 = 2
            int r7 = r15.start(r0)
            int r8 = r15.end(r0)
            int r9 = r8 - r7
            r10 = 16
            if (r9 <= r3) goto La1
            r16 = r12
            int r12 = r7 + 1
            int r12 = b(r12, r1)
            int r12 = r12 * 3600
            if (r9 < r6) goto L8b
            int r8 = r8 - r0
            int r8 = b(r8, r1)
            int r8 = r8 * 60
            int r12 = r12 + r8
        L8b:
            char r7 = r1.charAt(r7)
            r8 = 45
            if (r7 != r8) goto L96
            int r12 = r12 * (-1000)
            goto L98
        L96:
            int r12 = r12 * 1000
        L98:
            r7 = 15
            r4.set(r7, r12)
            r4.set(r10, r14)
            goto La3
        La1:
            r16 = r12
        La3:
            int r7 = c(r1)
            int r6 = b(r6, r1)
            int r6 = r6 - r3
            int r5 = b(r5, r1)
            r8 = 11
            int r8 = b(r8, r1)
            int r9 = b(r13, r1)
            if (r2 <= r10) goto Lcf
            char r2 = r1.charAt(r10)
            r10 = 58
            if (r2 != r10) goto Lcf
            r2 = 17
            int r2 = b(r2, r1)
            r10 = r7
            r7 = r5
            r5 = r10
            r10 = r2
            goto Ld3
        Lcf:
            r10 = r7
            r7 = r5
            r5 = r10
            r10 = r14
        Ld3:
            r4.set(r5, r6, r7, r8, r9, r10)
            int r2 = r15.start(r3)
            int r5 = r2 + 1
            int r6 = r15.end(r3)
            if (r5 < r6) goto Le6
            r4.set(r13, r14)
            goto L129
        Le6:
            int r6 = r6 - r5
            if (r6 == 0) goto L126
            if (r6 == r3) goto L11d
            if (r6 == r0) goto L113
            r7 = 3
            if (r6 == r7) goto L10b
            r7 = 9
            if (r6 > r7) goto Lf5
            goto L10b
        Lf5:
            java.text.ParseException r0 = new java.text.ParseException
            java.lang.String r2 = r15.group(r3)
            java.lang.String r2 = r2.substring(r3)
            java.lang.String r3 = "\": invalid fractional seconds '"
            java.lang.String r4 = "'; can use at most 9 digits"
            java.lang.String r1 = J3.C1344j.e(r11, r1, r3, r2, r4)
            r0.<init>(r1, r5)
            throw r0
        L10b:
            int r3 = r2 + 3
            char r3 = r1.charAt(r3)
            int r14 = r3 + (-48)
        L113:
            int r2 = r2 + r0
            char r0 = r1.charAt(r2)
            int r0 = r0 + (-48)
            int r0 = r0 * 10
            int r14 = r14 + r0
        L11d:
            char r0 = r1.charAt(r5)
            int r0 = r0 + (-48)
            int r0 = r0 * 100
            int r14 = r14 + r0
        L126:
            r4.set(r13, r14)
        L129:
            java.util.Date r0 = r4.getTime()
            return r0
        L12e:
            java.lang.String r2 = "yyyy-MM-dd'T'HH:mm:ss.SSSZ"
        L130:
            java.text.ParseException r3 = new java.text.ParseException
            java.lang.Boolean r0 = r0.f1280c
            java.lang.String r4 = "\": while it seems to fit format '"
            java.lang.String r5 = "', parsing fails (leniency? "
            java.lang.StringBuilder r1 = A6.m.b(r11, r1, r4, r2, r5)
            r1.append(r0)
            java.lang.String r0 = ")"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r3.<init>(r0, r14)
            throw r3
    }

    @Override // java.text.DateFormat
    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            if (r1 != r0) goto L4
            r0 = 1
            return r0
        L4:
            r0 = 0
            return r0
    }

    public final java.util.Date f(java.lang.String r6, java.text.ParsePosition r7) throws java.text.ParseException {
            r5 = this;
            int r0 = r6.length()
            r1 = 7
            r2 = 45
            r3 = 0
            if (r0 < r1) goto L4d
            char r0 = r6.charAt(r3)
            boolean r0 = java.lang.Character.isDigit(r0)
            if (r0 == 0) goto L4d
            r0 = 3
            char r0 = r6.charAt(r0)
            boolean r0 = java.lang.Character.isDigit(r0)
            if (r0 == 0) goto L4d
            r0 = 4
            char r0 = r6.charAt(r0)
            if (r0 != r2) goto L4d
            r0 = 5
            char r0 = r6.charAt(r0)
            boolean r0 = java.lang.Character.isDigit(r0)
            if (r0 == 0) goto L4d
            java.util.Date r5 = r5.e(r6)     // Catch: java.lang.IllegalArgumentException -> L36
            return r5
        L36:
            r5 = move-exception
            java.text.ParseException r0 = new java.text.ParseException
            java.lang.String r5 = r5.getMessage()
            java.lang.String r1 = "Cannot parse date \""
            java.lang.String r2 = "\", problem: "
            java.lang.String r5 = J4.C1480w1.d(r1, r6, r2, r5)
            int r6 = r7.getErrorIndex()
            r0.<init>(r5, r6)
            throw r0
        L4d:
            int r0 = r6.length()
        L51:
            int r0 = r0 + (-1)
            if (r0 < 0) goto L65
            char r1 = r6.charAt(r0)
            r4 = 48
            if (r1 < r4) goto L61
            r4 = 57
            if (r1 <= r4) goto L51
        L61:
            if (r0 > 0) goto L65
            if (r1 == r2) goto L51
        L65:
            if (r0 >= 0) goto Lac
            char r0 = r6.charAt(r3)
            if (r0 == r2) goto L90
            java.lang.String r0 = p205jd.c.f61102a
            int r1 = r0.length()
            int r2 = r6.length()
            if (r2 >= r1) goto L7a
            goto L90
        L7a:
            if (r2 <= r1) goto L7d
            goto Lac
        L7d:
            if (r3 >= r1) goto L90
            char r2 = r6.charAt(r3)
            char r4 = r0.charAt(r3)
            int r2 = r2 - r4
            if (r2 == 0) goto L8d
            if (r2 >= 0) goto Lac
            goto L90
        L8d:
            int r3 = r3 + 1
            goto L7d
        L90:
            long r5 = p205jd.c.a(r6)     // Catch: java.lang.NumberFormatException -> L9a
            java.util.Date r7 = new java.util.Date
            r7.<init>(r5)
            return r7
        L9a:
            java.text.ParseException r5 = new java.text.ParseException
            java.lang.String r0 = "Timestamp value "
            java.lang.String r1 = " out of 64-bit value range"
            java.lang.String r6 = F9.j.c(r0, r6, r1)
            int r7 = r7.getErrorIndex()
            r5.<init>(r6, r7)
            throw r5
        Lac:
            java.text.DateFormat r0 = r5.f1282e
            if (r0 != 0) goto Le5
            java.text.SimpleDateFormat r0 = Bd.r.l
            java.util.TimeZone r1 = r5.f1278a
            java.lang.Boolean r2 = r5.f1280c
            java.util.Locale r3 = Bd.r.f1275k
            java.util.Locale r4 = r5.f1279b
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lcf
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r3 = "EEE, dd MMM yyyy HH:mm:ss zzz"
            r0.<init>(r3, r4)
            if (r1 != 0) goto Lcb
            java.util.TimeZone r1 = Bd.r.f1274j
        Lcb:
            r0.setTimeZone(r1)
            goto Lda
        Lcf:
            java.lang.Object r0 = r0.clone()
            java.text.DateFormat r0 = (java.text.DateFormat) r0
            if (r1 == 0) goto Lda
            r0.setTimeZone(r1)
        Lda:
            if (r2 == 0) goto Le3
            boolean r1 = r2.booleanValue()
            r0.setLenient(r1)
        Le3:
            r5.f1282e = r0
        Le5:
            java.text.DateFormat r5 = r5.f1282e
            java.util.Date r5 = r5.parse(r6, r7)
            return r5
    }

    @Override // java.text.DateFormat
    public final java.lang.StringBuffer format(java.util.Date r6, java.lang.StringBuffer r7, java.text.FieldPosition r8) {
            r5 = this;
            java.util.TimeZone r8 = r5.f1278a
            if (r8 != 0) goto L6
            java.util.TimeZone r8 = Bd.r.f1274j
        L6:
            java.util.Calendar r5 = r5.a(r8)
            r5.setTime(r6)
            r6 = 1
            int r0 = r5.get(r6)
            r1 = 0
            int r1 = r5.get(r1)
            r2 = 43
            java.lang.String r3 = "+0000"
            r4 = 45
            if (r1 != 0) goto L2d
            if (r0 != r6) goto L25
            r7.append(r3)
            goto L37
        L25:
            int r0 = r0 - r6
            r7.append(r4)
            h(r7, r0)
            goto L37
        L2d:
            r1 = 9999(0x270f, float:1.4012E-41)
            if (r0 <= r1) goto L34
            r7.append(r2)
        L34:
            h(r7, r0)
        L37:
            r7.append(r4)
            r0 = 2
            int r0 = r5.get(r0)
            int r0 = r0 + r6
            g(r7, r0)
            r7.append(r4)
            r6 = 5
            int r6 = r5.get(r6)
            g(r7, r6)
            r6 = 84
            r7.append(r6)
            r6 = 11
            int r6 = r5.get(r6)
            g(r7, r6)
            r6 = 58
            r7.append(r6)
            r0 = 12
            int r0 = r5.get(r0)
            g(r7, r0)
            r7.append(r6)
            r6 = 13
            int r6 = r5.get(r6)
            g(r7, r6)
            r6 = 46
            r7.append(r6)
            r6 = 14
            int r6 = r5.get(r6)
            int r0 = r6 / 100
            if (r0 != 0) goto L8b
            r0 = 48
            r7.append(r0)
            goto L94
        L8b:
            int r1 = r0 + 48
            char r1 = (char) r1
            r7.append(r1)
            int r0 = r0 * 100
            int r6 = r6 - r0
        L94:
            g(r7, r6)
            long r5 = r5.getTimeInMillis()
            int r5 = r8.getOffset(r5)
            if (r5 == 0) goto Lbf
            r6 = 60000(0xea60, float:8.4078E-41)
            int r6 = r5 / r6
            int r8 = r6 / 60
            int r8 = java.lang.Math.abs(r8)
            int r6 = r6 % 60
            int r6 = java.lang.Math.abs(r6)
            if (r5 >= 0) goto Lb5
            r2 = r4
        Lb5:
            r7.append(r2)
            g(r7, r8)
            g(r7, r6)
            return r7
        Lbf:
            r7.append(r3)
            return r7
    }

    @Override // java.text.DateFormat
    public final java.util.TimeZone getTimeZone() {
            r0 = this;
            java.util.TimeZone r0 = r0.f1278a
            return r0
    }

    @Override // java.text.DateFormat
    public final int hashCode() {
            r0 = this;
            int r0 = java.lang.System.identityHashCode(r0)
            return r0
    }

    @Override // java.text.DateFormat
    public final boolean isLenient() {
            r0 = this;
            java.lang.Boolean r0 = r0.f1280c
            if (r0 == 0) goto Ld
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lb
            goto Ld
        Lb:
            r0 = 0
            return r0
        Ld:
            r0 = 1
            return r0
    }

    @Override // java.text.DateFormat
    public final java.util.Date parse(java.lang.String r8) throws java.text.ParseException {
            r7 = this;
            java.lang.String r8 = r8.trim()
            java.text.ParsePosition r0 = new java.text.ParsePosition
            r1 = 0
            r0.<init>(r1)
            java.util.Date r7 = r7.f(r8, r0)
            if (r7 == 0) goto L11
            return r7
        L11:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String[] r2 = Bd.r.f1273h
            int r3 = r2.length
        L19:
            r4 = 34
            if (r1 >= r3) goto L34
            r5 = r2[r1]
            int r6 = r7.length()
            if (r6 <= 0) goto L2b
            java.lang.String r4 = "\", \""
            r7.append(r4)
            goto L2e
        L2b:
            r7.append(r4)
        L2e:
            r7.append(r5)
            int r1 = r1 + 1
            goto L19
        L34:
            r7.append(r4)
            java.text.ParseException r1 = new java.text.ParseException
            java.lang.String r7 = r7.toString()
            java.lang.String r2 = "Cannot parse date \""
            java.lang.String r3 = "\": not compatible with any of standard forms ("
            java.lang.String r4 = ")"
            java.lang.String r7 = J3.C1344j.e(r2, r8, r3, r7, r4)
            int r8 = r0.getErrorIndex()
            r1.<init>(r7, r8)
            throw r1
    }

    @Override // java.text.DateFormat
    public final java.util.Date parse(java.lang.String r1, java.text.ParsePosition r2) {
            r0 = this;
            java.util.Date r0 = r0.f(r1, r2)     // Catch: java.text.ParseException -> L5
            return r0
        L5:
            r0 = 0
            return r0
    }

    @Override // java.text.DateFormat
    public final void setLenient(boolean r2) {
            r1 = this;
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.Boolean r0 = r1.f1280c
            if (r2 != r0) goto L9
            goto Lf
        L9:
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L10
        Lf:
            return
        L10:
            r1.f1280c = r2
            r2 = 0
            r1.f1282e = r2
            return
    }

    @Override // java.text.DateFormat
    public final void setTimeZone(java.util.TimeZone r2) {
            r1 = this;
            java.util.TimeZone r0 = r1.f1278a
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Ld
            r0 = 0
            r1.f1282e = r0
            r1.f1278a = r2
        Ld:
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.Class<Bd.r> r0 = Bd.r.class
            java.lang.String r0 = r0.getName()
            java.util.TimeZone r1 = r3.f1278a
            java.util.Locale r2 = r3.f1279b
            java.lang.Boolean r3 = r3.f1280c
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r2, r3}
            java.lang.String r0 = "DateFormat %s: (timezone: %s, locale: %s, lenient: %s)"
            java.lang.String r3 = java.lang.String.format(r0, r3)
            return r3
    }
}
