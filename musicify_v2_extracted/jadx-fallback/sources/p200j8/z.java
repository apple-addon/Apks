package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60358a = null;

        static {
                j8.y[] r0 = p200j8.y.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                j8.y r1 = p200j8.y.Today     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                j8.y r1 = p200j8.y.Tomorrow     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                j8.y r1 = p200j8.y.ThisWeekend     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                j8.y r1 = p200j8.y.NextWeekend     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                j8.y r1 = p200j8.y.ThisMonth     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                j8.z.a.f60358a = r0
                return
        }
    }

    public static java.lang.String a(long r2) {
            java.lang.String r0 = "yyyy-MM-dd"
            java.time.format.DateTimeFormatter r0 = java.time.format.DateTimeFormatter.ofPattern(r0)
            java.time.ZoneOffset r1 = java.time.ZoneOffset.UTC
            java.time.format.DateTimeFormatter r0 = r0.withZone(r1)
            java.time.Instant r2 = java.time.Instant.ofEpochMilli(r2)
            java.lang.String r2 = r0.format(r2)
            java.lang.String r3 = "format(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
    }

    public static p200j8.x b() {
            java.time.ZoneId r0 = java.time.ZoneId.systemDefault()
            java.time.LocalDate r0 = java.time.LocalDate.now(r0)
            java.time.ZoneId r1 = java.time.ZoneId.systemDefault()
            java.time.DayOfWeek r2 = java.time.DayOfWeek.FRIDAY
            int r2 = r2.getValue()
            java.time.DayOfWeek r3 = r0.getDayOfWeek()
            int r3 = r3.getValue()
            int r2 = r2 - r3
            int r2 = r2 + 7
            int r2 = r2 % 7
            r3 = 7
            if (r2 != 0) goto L24
            goto L26
        L24:
            long r5 = (long) r2
            long r3 = r3 + r5
        L26:
            java.time.LocalDate r0 = r0.plusDays(r3)
            r2 = 2
            java.time.LocalDate r2 = r0.plusDays(r2)
            java.time.ZonedDateTime r0 = r0.atStartOfDay(r1)
            java.time.ZonedDateTime r1 = r2.atStartOfDay(r1)
            java.time.ZoneOffset r2 = java.time.ZoneOffset.UTC
            java.time.ZonedDateTime r0 = r0.withZoneSameLocal(r2)
            java.time.Instant r0 = r0.toInstant()
            long r3 = r0.toEpochMilli()
            java.time.ZonedDateTime r0 = r1.withZoneSameLocal(r2)
            java.time.Instant r0 = r0.toInstant()
            long r0 = r0.toEpochMilli()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.<init>(r3, r0)
            j8.x r0 = new j8.x
            j8.y r1 = p200j8.y.NextWeekend
            int r1 = r1.e()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r2, r1)
            return r0
    }

    public static p200j8.x c() {
            java.time.ZoneId r0 = java.time.ZoneId.systemDefault()
            java.time.LocalDate r0 = java.time.LocalDate.now(r0)
            java.time.ZoneId r1 = java.time.ZoneId.systemDefault()
            java.time.ZonedDateTime r2 = r0.atStartOfDay(r1)
            int r3 = r0.lengthOfMonth()
            java.time.LocalDate r0 = r0.withDayOfMonth(r3)
            java.time.ZonedDateTime r0 = r0.atStartOfDay(r1)
            java.time.ZoneOffset r1 = java.time.ZoneOffset.UTC
            java.time.ZonedDateTime r2 = r2.withZoneSameLocal(r1)
            java.time.Instant r2 = r2.toInstant()
            long r2 = r2.toEpochMilli()
            java.time.ZonedDateTime r0 = r0.withZoneSameLocal(r1)
            java.time.Instant r0 = r0.toInstant()
            long r0 = r0.toEpochMilli()
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.<init>(r2, r0)
            j8.x r0 = new j8.x
            j8.y r1 = p200j8.y.ThisMonth
            int r1 = r1.e()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r4, r1)
            return r0
    }

    public static p200j8.x d() {
            java.time.ZoneId r0 = java.time.ZoneId.systemDefault()
            java.time.LocalDate r1 = java.time.LocalDate.now(r0)
            java.time.DayOfWeek r2 = java.time.DayOfWeek.FRIDAY
            int r2 = r2.getValue()
            java.time.DayOfWeek r3 = r1.getDayOfWeek()
            int r3 = r3.getValue()
            int r2 = r2 - r3
            int r2 = r2 + 7
            int r2 = r2 % 7
            long r2 = (long) r2
            java.time.LocalDate r1 = r1.plusDays(r2)
            r2 = 2
            java.time.LocalDate r2 = r1.plusDays(r2)
            java.time.ZonedDateTime r1 = r1.atStartOfDay(r0)
            java.time.ZonedDateTime r0 = r2.atStartOfDay(r0)
            java.time.ZoneOffset r2 = java.time.ZoneOffset.UTC
            java.time.ZonedDateTime r1 = r1.withZoneSameLocal(r2)
            java.time.Instant r1 = r1.toInstant()
            long r3 = r1.toEpochMilli()
            java.time.ZonedDateTime r0 = r0.withZoneSameLocal(r2)
            java.time.Instant r0 = r0.toInstant()
            long r0 = r0.toEpochMilli()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.<init>(r3, r0)
            j8.x r0 = new j8.x
            j8.y r1 = p200j8.y.ThisWeekend
            int r1 = r1.e()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r2, r1)
            return r0
    }

    public static p200j8.x e() {
            java.time.ZoneId r0 = java.time.ZoneId.systemDefault()
            java.time.LocalDate r0 = java.time.LocalDate.now(r0)
            java.time.ZoneId r1 = java.time.ZoneId.systemDefault()
            java.time.ZonedDateTime r0 = r0.atStartOfDay(r1)
            java.time.ZoneOffset r1 = java.time.ZoneOffset.UTC
            java.time.ZonedDateTime r0 = r0.withZoneSameLocal(r1)
            java.time.Instant r0 = r0.toInstant()
            long r0 = r0.toEpochMilli()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.<init>(r3, r0)
            j8.x r0 = new j8.x
            j8.y r1 = p200j8.y.Today
            int r1 = r1.e()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r2, r1)
            return r0
    }

    public static p200j8.x f() {
            java.time.ZoneId r0 = java.time.ZoneId.systemDefault()
            java.time.LocalDate r0 = java.time.LocalDate.now(r0)
            r1 = 1
            java.time.LocalDate r0 = r0.plusDays(r1)
            java.time.ZoneId r1 = java.time.ZoneId.systemDefault()
            java.time.ZonedDateTime r0 = r0.atStartOfDay(r1)
            java.time.ZoneOffset r1 = java.time.ZoneOffset.UTC
            java.time.ZonedDateTime r0 = r0.withZoneSameLocal(r1)
            java.time.Instant r0 = r0.toInstant()
            long r0 = r0.toEpochMilli()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.<init>(r3, r0)
            j8.x r0 = new j8.x
            j8.y r1 = p200j8.y.Tomorrow
            int r1 = r1.e()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r2, r1)
            return r0
    }
}
