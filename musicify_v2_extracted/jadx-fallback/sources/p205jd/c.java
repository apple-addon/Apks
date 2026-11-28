package p205jd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String f61102a = null;

    static {
            r0 = -9223372036854775808
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1 = 1
            r0.substring(r1)
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            p205jd.c.f61102a = r0
            return
    }

    public static long a(java.lang.String r10) {
            int r0 = r10.length()
            r1 = 9
            if (r0 > r1) goto L92
            r0 = 0
            char r2 = r10.charAt(r0)
            int r3 = r10.length()
            r4 = 45
            r5 = 1
            if (r2 != r4) goto L17
            r0 = r5
        L17:
            r4 = 10
            r6 = 2
            if (r0 == 0) goto L2d
            if (r3 == r5) goto L27
            if (r3 <= r4) goto L21
            goto L27
        L21:
            char r2 = r10.charAt(r5)
            r5 = r6
            goto L35
        L27:
            int r10 = java.lang.Integer.parseInt(r10)
            goto L90
        L2d:
            if (r3 <= r1) goto L35
            int r10 = java.lang.Integer.parseInt(r10)
            goto L90
        L35:
            r1 = 57
            if (r2 > r1) goto L8c
            r7 = 48
            if (r2 >= r7) goto L3e
            goto L8c
        L3e:
            int r2 = r2 - r7
            if (r5 >= r3) goto L73
            int r8 = r5 + 1
            char r9 = r10.charAt(r5)
            if (r9 > r1) goto L83
            if (r9 >= r7) goto L4c
            goto L83
        L4c:
            int r2 = r2 * 10
            int r9 = r9 - r7
            int r9 = r9 + r2
            if (r8 >= r3) goto L81
            int r5 = r5 + r6
            char r2 = r10.charAt(r8)
            if (r2 > r1) goto L7c
            if (r2 >= r7) goto L5c
            goto L7c
        L5c:
            int r9 = r9 * 10
            int r2 = r2 - r7
            int r2 = r2 + r9
            if (r5 >= r3) goto L73
        L62:
            int r6 = r5 + 1
            char r5 = r10.charAt(r5)
            if (r5 > r1) goto L77
            if (r5 >= r7) goto L6d
            goto L77
        L6d:
            int r2 = r2 * r4
            int r5 = r5 + (-48)
            int r2 = r2 + r5
            if (r6 < r3) goto L75
        L73:
            r10 = r2
            goto L88
        L75:
            r5 = r6
            goto L62
        L77:
            int r10 = java.lang.Integer.parseInt(r10)
            goto L90
        L7c:
            int r10 = java.lang.Integer.parseInt(r10)
            goto L90
        L81:
            r10 = r9
            goto L88
        L83:
            int r10 = java.lang.Integer.parseInt(r10)
            goto L90
        L88:
            if (r0 == 0) goto L90
            int r10 = -r10
            goto L90
        L8c:
            int r10 = java.lang.Integer.parseInt(r10)
        L90:
            long r0 = (long) r10
            return r0
        L92:
            long r0 = java.lang.Long.parseLong(r10)
            return r0
    }
}
