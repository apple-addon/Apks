package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.WeakHashMap<java.lang.String, java.text.NumberFormat> f78362a = null;

    static {
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            p446w0.M.f78362a = r0
            return
    }

    public static java.lang.String a(int r6, java.util.Locale r7) {
            if (r7 != 0) goto L6
            java.util.Locale r7 = java.util.Locale.getDefault()
        L6:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 1
            r0.append(r1)
            r2 = 46
            r0.append(r2)
            r3 = 40
            r0.append(r3)
            r0.append(r2)
            r4 = 0
            r0.append(r4)
            r0.append(r2)
            java.lang.String r2 = r7.toLanguageTag()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.util.WeakHashMap<java.lang.String, java.text.NumberFormat> r2 = p446w0.M.f78362a
            java.lang.Object r5 = r2.get(r0)
            if (r5 != 0) goto L46
            java.text.NumberFormat r5 = java.text.NumberFormat.getIntegerInstance(r7)
            r5.setGroupingUsed(r4)
            r5.setMinimumIntegerDigits(r1)
            r5.setMaximumIntegerDigits(r3)
            r2.put(r0, r5)
        L46:
            java.text.NumberFormat r5 = (java.text.NumberFormat) r5
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.String r6 = r5.format(r6)
            return r6
    }
}
