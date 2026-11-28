package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.Pair<java.lang.Long, java.lang.Long> f60354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Integer f60355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f60356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.Pair<java.lang.String, java.lang.String> f60357d;

    public x(kotlin.Pair<java.lang.Long, java.lang.Long> r6, java.lang.Integer r7) {
            r5 = this;
            r5.<init>()
            r5.f60354a = r6
            r5.f60355b = r7
            java.lang.Object r7 = r6.getFirst()
            java.lang.Number r7 = (java.lang.Number) r7
            long r0 = r7.longValue()
            java.time.Instant r7 = java.time.Instant.ofEpochMilli(r0)
            java.time.ZoneOffset r0 = java.time.ZoneOffset.UTC
            java.time.ZonedDateTime r7 = r7.atZone(r0)
            java.lang.Object r1 = r6.getSecond()
            java.lang.Number r1 = (java.lang.Number) r1
            long r1 = r1.longValue()
            java.time.Instant r1 = java.time.Instant.ofEpochMilli(r1)
            java.time.ZonedDateTime r0 = r1.atZone(r0)
            java.time.LocalDate r1 = java.time.LocalDate.now()
            int r1 = r1.getYear()
            int r2 = r7.getYear()
            java.lang.String r3 = "UTC"
            if (r1 != r2) goto L76
            int r7 = r7.getYear()
            int r0 = r0.getYear()
            if (r7 != r0) goto L76
            java.lang.String r7 = "MMMd"
            java.util.Locale r0 = java.util.Locale.getDefault()
            android.icu.text.DateIntervalFormat r7 = android.icu.text.DateIntervalFormat.getInstance(r7, r0)
            android.icu.util.TimeZone r0 = android.icu.util.TimeZone.getTimeZone(r3)
            r7.setTimeZone(r0)
            android.icu.util.DateInterval r0 = new android.icu.util.DateInterval
            java.lang.Object r1 = r6.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            long r1 = r1.longValue()
            java.lang.Object r3 = r6.getSecond()
            java.lang.Number r3 = (java.lang.Number) r3
            long r3 = r3.longValue()
            r0.<init>(r1, r3)
            java.lang.String r7 = r7.format(r0)
            goto La4
        L76:
            java.lang.String r7 = "yMMMd"
            java.util.Locale r0 = java.util.Locale.getDefault()
            android.icu.text.DateIntervalFormat r7 = android.icu.text.DateIntervalFormat.getInstance(r7, r0)
            android.icu.util.TimeZone r0 = android.icu.util.TimeZone.getTimeZone(r3)
            r7.setTimeZone(r0)
            android.icu.util.DateInterval r0 = new android.icu.util.DateInterval
            java.lang.Object r1 = r6.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            long r1 = r1.longValue()
            java.lang.Object r3 = r6.getSecond()
            java.lang.Number r3 = (java.lang.Number) r3
            long r3 = r3.longValue()
            r0.<init>(r1, r3)
            java.lang.String r7 = r7.format(r0)
        La4:
            r5.f60356c = r7
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Object r0 = r6.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            java.lang.String r0 = p200j8.z.a(r0)
            java.lang.Object r6 = r6.getSecond()
            java.lang.Number r6 = (java.lang.Number) r6
            long r1 = r6.longValue()
            java.lang.String r6 = p200j8.z.a(r1)
            r7.<init>(r0, r6)
            r5.f60357d = r7
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p200j8.x
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            j8.x r5 = (p200j8.x) r5
            kotlin.Pair<java.lang.Long, java.lang.Long> r1 = r5.f60354a
            kotlin.Pair<java.lang.Long, java.lang.Long> r3 = r4.f60354a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Integer r4 = r4.f60355b
            java.lang.Integer r5 = r5.f60355b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            kotlin.Pair<java.lang.Long, java.lang.Long> r0 = r1.f60354a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.Integer r1 = r1.f60355b
            if (r1 != 0) goto Le
            r1 = 0
            goto L12
        Le:
            int r1 = r1.hashCode()
        L12:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DateOption(utcMsRange="
            r0.<init>(r1)
            kotlin.Pair<java.lang.Long, java.lang.Long> r1 = r2.f60354a
            r0.append(r1)
            java.lang.String r1 = ", resId="
            r0.append(r1)
            java.lang.Integer r2 = r2.f60355b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
