package p343qe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f74292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f74293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74294c;

    public a(java.lang.String r7, java.lang.String... r8) {
            r6 = this;
            int r0 = r8.length
            if (r0 != 0) goto L6
            java.lang.String r8 = ""
            goto L30
        L6:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 91
            r1.append(r2)
            r2 = 0
        L11:
            if (r2 >= r0) goto L27
            r3 = r8[r2]
            int r4 = r1.length()
            r5 = 1
            if (r4 <= r5) goto L21
            java.lang.String r4 = ","
            r1.append(r4)
        L21:
            r1.append(r3)
            int r2 = r2 + 1
            goto L11
        L27:
            java.lang.String r8 = "] "
            r1.append(r8)
            java.lang.String r8 = r1.toString()
        L30:
            r6.<init>()
            r6.f74293b = r8
            r6.f74292a = r7
            int r8 = r7.length()
            r0 = 23
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r1}
            if (r8 > r0) goto L59
            r7 = 2
        L48:
            r8 = 7
            if (r7 > r8) goto L56
            java.lang.String r8 = r6.f74292a
            boolean r8 = android.util.Log.isLoggable(r8, r7)
            if (r8 != 0) goto L56
            int r7 = r7 + 1
            goto L48
        L56:
            r6.f74294c = r7
            return
        L59:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "tag \"%s\" is longer than the %d character maximum"
            java.lang.String r7 = java.lang.String.format(r8, r7)
            r6.<init>(r7)
            throw r6
    }

    public final void a(java.lang.String r2, java.lang.Object... r3) {
            r1 = this;
            int r0 = r3.length
            if (r0 <= 0) goto L9
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r2 = java.lang.String.format(r0, r2, r3)
        L9:
            java.lang.String r1 = r1.f74293b
            r1.concat(r2)
            return
    }
}
