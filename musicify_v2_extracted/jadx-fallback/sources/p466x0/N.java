package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N extends p466x0.M {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.time.ZoneId f82548e = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f82550d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static java.time.format.DateTimeFormatter a(java.lang.String r2, java.util.Locale r3, java.util.LinkedHashMap r4) {
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "P:"
                r0.<init>(r1)
                r0.append(r2)
                java.lang.String r1 = r3.toLanguageTag()
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                java.lang.Object r1 = r4.get(r0)
                if (r1 != 0) goto L2a
                java.time.format.DateTimeFormatter r2 = java.time.format.DateTimeFormatter.ofPattern(r2, r3)
                java.time.format.DecimalStyle r3 = java.time.format.DecimalStyle.of(r3)
                java.time.format.DateTimeFormatter r1 = r2.withDecimalStyle(r3)
                r4.put(r0, r1)
            L2a:
                java.lang.String r2 = "null cannot be cast to non-null type java.time.format.DateTimeFormatter"
                kotlin.jvm.internal.l.e(r1, r2)
                java.time.format.DateTimeFormatter r1 = (java.time.format.DateTimeFormatter) r1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ p169hi.b f82551a = null;

        static {
                java.time.DayOfWeek[] r0 = java.time.DayOfWeek.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                x0.N.b.f82551a = r0
                return
        }
    }

    static {
            java.lang.String r0 = "UTC"
            java.time.ZoneId r0 = java.time.ZoneId.of(r0)
            p466x0.N.f82548e = r0
            return
    }

    public N(java.util.Locale r8) {
            r7 = this;
            r7.<init>(r8)
            java.time.temporal.WeekFields r0 = java.time.temporal.WeekFields.of(r8)
            java.time.DayOfWeek r0 = r0.getFirstDayOfWeek()
            int r0 = r0.getValue()
            r7.f82549c = r0
            hi.b r0 = x0.N.b.f82551a
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.d()
            r1.<init>(r2)
            int r2 = r0.d()
            r3 = 0
        L21:
            if (r3 >= r2) goto L40
            java.lang.Object r4 = r0.get(r3)
            java.time.DayOfWeek r4 = (java.time.DayOfWeek) r4
            java.time.format.TextStyle r5 = java.time.format.TextStyle.FULL_STANDALONE
            java.lang.String r5 = r4.getDisplayName(r5, r8)
            java.time.format.TextStyle r6 = java.time.format.TextStyle.NARROW_STANDALONE
            java.lang.String r4 = r4.getDisplayName(r6, r8)
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r5, r4)
            r1.add(r6)
            int r3 = r3 + 1
            goto L21
        L40:
            r7.f82550d = r1
            return
    }

    @Override // p466x0.M
    public final java.lang.String a(long r1, java.lang.String r3, java.util.Locale r4) {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f82547b
            java.time.format.DateTimeFormatter r0 = x0.N.a.a(r3, r4, r0)
            java.time.Instant r1 = java.time.Instant.ofEpochMilli(r1)
            java.time.ZoneId r2 = p466x0.N.f82548e
            java.time.ZonedDateTime r1 = r1.atZone(r2)
            java.time.LocalDate r1 = r1.toLocalDate()
            java.lang.String r0 = r1.format(r0)
            return r0
    }

    @Override // p466x0.M
    public final p466x0.L b(long r7) {
            r6 = this;
            java.time.Instant r6 = java.time.Instant.ofEpochMilli(r7)
            java.time.ZoneId r7 = p466x0.N.f82548e
            java.time.ZonedDateTime r6 = r6.atZone(r7)
            java.time.LocalDate r6 = r6.toLocalDate()
            x0.L r0 = new x0.L
            int r1 = r6.getYear()
            int r2 = r6.getMonthValue()
            int r5 = r6.getDayOfMonth()
            java.time.LocalDateTime r6 = r6.atStartOfDay()
            java.time.ZoneOffset r7 = java.time.ZoneOffset.UTC
            long r6 = r6.toEpochSecond(r7)
            r8 = 1000(0x3e8, float:1.401E-42)
            long r3 = (long) r8
            long r3 = r3 * r6
            r0.<init>(r1, r2, r3, r5)
            return r0
    }

    @Override // p466x0.M
    public final p466x0.T c(java.util.Locale r3) {
            r2 = this;
            java.time.format.FormatStyle r2 = java.time.format.FormatStyle.SHORT
            r0 = 0
            java.time.chrono.Chronology r1 = java.time.chrono.Chronology.ofLocale(r3)
            java.lang.String r2 = java.time.format.DateTimeFormatterBuilder.getLocalizedDateTimePattern(r2, r0, r1, r3)
            java.lang.String r3 = "[^dMy/\\-.]"
            java.util.regex.Pattern r3 = java.util.regex.Pattern.compile(r3)
            java.lang.String r0 = "compile(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            java.lang.String r1 = "input"
            kotlin.jvm.internal.l.g(r2, r1)
            java.util.regex.Matcher r2 = r3.matcher(r2)
            java.lang.String r3 = ""
            java.lang.String r2 = r2.replaceAll(r3)
            java.lang.String r3 = "replaceAll(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.String r1 = "d{1,2}"
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            kotlin.jvm.internal.l.f(r1, r0)
            java.util.regex.Matcher r2 = r1.matcher(r2)
            java.lang.String r1 = "dd"
            java.lang.String r2 = r2.replaceAll(r1)
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.String r1 = "M{1,2}"
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            kotlin.jvm.internal.l.f(r1, r0)
            java.util.regex.Matcher r2 = r1.matcher(r2)
            java.lang.String r1 = "MM"
            java.lang.String r2 = r2.replaceAll(r1)
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.String r1 = "y{1,4}"
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            kotlin.jvm.internal.l.f(r1, r0)
            java.util.regex.Matcher r2 = r1.matcher(r2)
            java.lang.String r1 = "yyyy"
            java.lang.String r2 = r2.replaceAll(r1)
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.String r3 = "My"
            java.lang.String r1 = "M/y"
            java.lang.String r2 = Gj.w.B(r2, r3, r1)
            java.lang.String r3 = "."
            java.lang.String r2 = Gj.A.W(r2, r3)
            java.lang.String r3 = "[/\\-.]"
            java.util.regex.Pattern r3 = java.util.regex.Pattern.compile(r3)
            kotlin.jvm.internal.l.f(r3, r0)
            java.util.regex.Matcher r3 = r3.matcher(r2)
            java.lang.String r0 = "matcher(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            r0 = 0
            Gj.k r3 = Gj.p.d(r3, r0, r2)
            kotlin.jvm.internal.l.d(r3)
            Gj.k$b r3 = r3.f5557c
            Gj.h r3 = r3.e(r0)
            kotlin.jvm.internal.l.d(r3)
            x0.T r1 = new x0.T
            java.lang.String r3 = r3.f5553a
            char r3 = r3.charAt(r0)
            r1.<init>(r2, r3)
            return r1
    }

    @Override // p466x0.M
    public final int d() {
            r0 = this;
            int r0 = r0.f82549c
            return r0
    }

    @Override // p466x0.M
    public final p466x0.P e(int r2, int r3) {
            r1 = this;
            r0 = 1
            java.time.LocalDate r2 = java.time.LocalDate.of(r2, r3, r0)
            x0.P r1 = r1.k(r2)
            return r1
    }

    @Override // p466x0.M
    public final p466x0.P f(long r1) {
            r0 = this;
            java.time.Instant r1 = java.time.Instant.ofEpochMilli(r1)
            java.time.ZoneId r2 = p466x0.N.f82548e
            java.time.ZonedDateTime r1 = r1.atZone(r2)
            r2 = 1
            java.time.ZonedDateTime r1 = r1.withDayOfMonth(r2)
            java.time.LocalDate r1 = r1.toLocalDate()
            x0.P r0 = r0.k(r1)
            return r0
    }

    @Override // p466x0.M
    public final p466x0.L g() {
            r6 = this;
            java.time.LocalDate r6 = java.time.LocalDate.now()
            x0.L r0 = new x0.L
            int r1 = r6.getYear()
            int r2 = r6.getMonthValue()
            int r5 = r6.getDayOfMonth()
            java.time.LocalTime r3 = java.time.LocalTime.MIDNIGHT
            java.time.LocalDateTime r6 = r6.atTime(r3)
            java.time.ZoneId r3 = p466x0.N.f82548e
            java.time.ZonedDateTime r6 = r6.atZone(r3)
            java.time.Instant r6 = r6.toInstant()
            long r3 = r6.toEpochMilli()
            r0.<init>(r1, r2, r3, r5)
            return r0
    }

    @Override // p466x0.M
    public final java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> h() {
            r0 = this;
            java.util.ArrayList r0 = r0.f82550d
            return r0
    }

    @Override // p466x0.M
    public final p466x0.L i(java.lang.String r7, java.lang.String r8, java.util.Locale r9) {
            r6 = this;
            java.util.LinkedHashMap r6 = r6.f82547b
            java.time.format.DateTimeFormatter r6 = x0.N.a.a(r8, r9, r6)
            java.time.LocalDate r6 = java.time.LocalDate.parse(r7, r6)     // Catch: java.time.format.DateTimeParseException -> L34
            x0.L r0 = new x0.L     // Catch: java.time.format.DateTimeParseException -> L34
            int r1 = r6.getYear()     // Catch: java.time.format.DateTimeParseException -> L34
            java.time.Month r7 = r6.getMonth()     // Catch: java.time.format.DateTimeParseException -> L34
            int r2 = r7.getValue()     // Catch: java.time.format.DateTimeParseException -> L34
            int r5 = r6.getDayOfMonth()     // Catch: java.time.format.DateTimeParseException -> L34
            java.time.LocalTime r7 = java.time.LocalTime.MIDNIGHT     // Catch: java.time.format.DateTimeParseException -> L34
            java.time.LocalDateTime r6 = r6.atTime(r7)     // Catch: java.time.format.DateTimeParseException -> L34
            java.time.ZoneId r7 = p466x0.N.f82548e     // Catch: java.time.format.DateTimeParseException -> L34
            java.time.ZonedDateTime r6 = r6.atZone(r7)     // Catch: java.time.format.DateTimeParseException -> L34
            java.time.Instant r6 = r6.toInstant()     // Catch: java.time.format.DateTimeParseException -> L34
            long r3 = r6.toEpochMilli()     // Catch: java.time.format.DateTimeParseException -> L34
            r0.<init>(r1, r2, r3, r5)     // Catch: java.time.format.DateTimeParseException -> L34
            return r0
        L34:
            r6 = 0
            return r6
    }

    @Override // p466x0.M
    public final p466x0.P j(p466x0.P r3, int r4) {
            r2 = this;
            if (r4 > 0) goto L3
            return r3
        L3:
            long r0 = r3.f82556e
            java.time.Instant r3 = java.time.Instant.ofEpochMilli(r0)
            java.time.ZoneId r0 = p466x0.N.f82548e
            java.time.ZonedDateTime r3 = r3.atZone(r0)
            java.time.LocalDate r3 = r3.toLocalDate()
            long r0 = (long) r4
            java.time.LocalDate r3 = r3.plusMonths(r0)
            x0.P r2 = r2.k(r3)
            return r2
    }

    public final p466x0.P k(java.time.LocalDate r9) {
            r8 = this;
            java.time.DayOfWeek r0 = r9.getDayOfWeek()
            int r0 = r0.getValue()
            int r8 = r8.f82549c
            int r0 = r0 - r8
            if (r0 >= 0) goto Lf
            int r0 = r0 + 7
        Lf:
            r5 = r0
            java.time.LocalTime r8 = java.time.LocalTime.MIDNIGHT
            java.time.LocalDateTime r8 = r9.atTime(r8)
            java.time.ZoneId r0 = p466x0.N.f82548e
            java.time.ZonedDateTime r8 = r8.atZone(r0)
            java.time.Instant r8 = r8.toInstant()
            long r6 = r8.toEpochMilli()
            x0.P r1 = new x0.P
            int r2 = r9.getYear()
            int r3 = r9.getMonthValue()
            int r4 = r9.lengthOfMonth()
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "CalendarModel"
            return r0
    }
}
