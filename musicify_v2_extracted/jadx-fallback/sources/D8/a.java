package D8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D8.a f2753a = null;

    static {
            D8.a r0 = new D8.a
            r0.<init>()
            D8.a.f2753a = r0
            return
    }

    public static java.lang.Long a(java.lang.String r3) {
            int r0 = Hj.a.f6551d
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            long r1 = Gj.C1149a.d(r3)     // Catch: java.lang.IllegalArgumentException -> L12
            Hj.a r3 = new Hj.a     // Catch: java.lang.IllegalArgumentException -> L12
            r3.<init>(r1)     // Catch: java.lang.IllegalArgumentException -> L12
            goto L13
        L12:
            r3 = r0
        L13:
            if (r3 == 0) goto L1f
            long r0 = r3.f6552a
            long r0 = Hj.a.n(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L1f:
            return r0
    }

    public static long b(java.lang.String r6) {
            java.time.Period r6 = java.time.Period.parse(r6)     // Catch: java.lang.Exception -> L5
            goto Lb
        L5:
            r6 = move-exception
            r6.getMessage()
            java.time.Period r6 = java.time.Period.ZERO
        Lb:
            int r0 = r6.getYears()
            long r0 = (long) r0
            java.time.temporal.ChronoUnit r2 = java.time.temporal.ChronoUnit.YEARS
            java.time.Duration r2 = r2.getDuration()
            long r2 = r2.toMillis()
            long r2 = r2 * r0
            int r0 = r6.getMonths()
            long r0 = (long) r0
            java.time.temporal.ChronoUnit r4 = java.time.temporal.ChronoUnit.MONTHS
            java.time.Duration r4 = r4.getDuration()
            long r4 = r4.toMillis()
            long r4 = r4 * r0
            long r4 = r4 + r2
            int r6 = r6.getDays()
            long r0 = (long) r6
            java.time.temporal.ChronoUnit r6 = java.time.temporal.ChronoUnit.DAYS
            java.time.Duration r6 = r6.getDuration()
            long r2 = r6.toMillis()
            long r2 = r2 * r0
            long r2 = r2 + r4
            return r2
    }
}
