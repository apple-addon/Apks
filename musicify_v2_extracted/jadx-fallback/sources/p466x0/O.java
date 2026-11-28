package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {
    public static final java.lang.String a(long r2, java.lang.String r4, java.util.Locale r5, java.util.LinkedHashMap r6) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "S:"
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r1 = r5.toLanguageTag()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.Object r1 = r6.get(r0)
            if (r1 != 0) goto L2c
            android.icu.text.DateFormat r1 = android.icu.text.DateFormat.getInstanceForSkeleton(r4, r5)
            android.icu.text.DisplayContext r4 = android.icu.text.DisplayContext.CAPITALIZATION_FOR_STANDALONE
            r1.setContext(r4)
            android.icu.util.TimeZone r4 = android.icu.util.TimeZone.GMT_ZONE
            r1.setTimeZone(r4)
            r6.put(r0, r1)
        L2c:
            android.icu.text.DateFormat r1 = (android.icu.text.DateFormat) r1
            java.util.Date r4 = new java.util.Date
            r4.<init>(r2)
            java.lang.String r2 = r1.format(r4)
            return r2
    }
}
