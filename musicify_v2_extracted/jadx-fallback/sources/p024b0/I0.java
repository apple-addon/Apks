package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I0 {
    public static final void a(int r4, int r5) {
            r0 = 0
            r1 = 1
            if (r4 <= 0) goto L8
            if (r5 <= 0) goto L8
            r2 = r1
            goto L9
        L8:
            r2 = r0
        L9:
            if (r2 != 0) goto L29
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "both minLines "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r3 = " and maxLines "
            r2.append(r3)
            r2.append(r5)
            java.lang.String r3 = " must be greater than zero"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            R.d.a(r2)
        L29:
            if (r4 > r5) goto L2c
            r0 = r1
        L2c:
            if (r0 != 0) goto L47
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "minLines "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = " must be less than or equal to maxLines "
            r0.append(r4)
            r0.append(r5)
            java.lang.String r4 = r0.toString()
            R.d.a(r4)
        L47:
            return
    }
}
