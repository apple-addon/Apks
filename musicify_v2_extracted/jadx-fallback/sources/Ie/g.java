package Ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public static void a(int r2, java.lang.Object[] r3) {
            r0 = 0
        L1:
            if (r0 >= r2) goto L25
            r1 = r3[r0]
            if (r1 == 0) goto La
            int r0 = r0 + 1
            goto L1
        La:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = java.lang.String.valueOf(r0)
            int r3 = r3.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r3 = r3 + 9
            r1.<init>(r3)
            java.lang.String r3 = "at index "
            java.lang.String r3 = C3.c0.a(r0, r3, r1)
            r2.<init>(r3)
            throw r2
        L25:
            return
    }
}
