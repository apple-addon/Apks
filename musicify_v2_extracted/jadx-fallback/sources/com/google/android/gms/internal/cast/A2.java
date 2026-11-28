package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.A2 f52866a = null;

    static {
            com.google.android.gms.internal.cast.A2 r0 = new com.google.android.gms.internal.cast.A2
            r0.<init>()
            com.google.android.gms.internal.cast.A2.f52866a = r0
            return
    }

    public static java.lang.String a(java.lang.String r5) {
            int r0 = r5.length()
            r1 = 0
        L5:
            if (r1 >= r0) goto L2f
            char r2 = r5.charAt(r1)
            r3 = 97
            if (r2 < r3) goto L2c
            r4 = 122(0x7a, float:1.71E-43)
            if (r2 > r4) goto L2c
            char[] r5 = r5.toCharArray()
        L17:
            if (r1 >= r0) goto L27
            char r2 = r5[r1]
            if (r2 < r3) goto L24
            if (r2 > r4) goto L24
            r2 = r2 ^ 32
            char r2 = (char) r2
            r5[r1] = r2
        L24:
            int r1 = r1 + 1
            goto L17
        L27:
            java.lang.String r5 = java.lang.String.valueOf(r5)
            return r5
        L2c:
            int r1 = r1 + 1
            goto L5
        L2f:
            return r5
    }
}
