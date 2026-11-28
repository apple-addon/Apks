package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class E2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.E2 f52891a = null;

    static {
            com.google.android.gms.internal.cast.E2 r0 = new com.google.android.gms.internal.cast.E2
            r0.<init>()
            com.google.android.gms.internal.cast.E2.f52891a = r0
            return
    }

    public static int a(int r1, int r2) {
            if (r2 < 0) goto L19
            if (r2 > r1) goto L5
            return r1
        L5:
            int r0 = r1 >> 1
            int r1 = r1 + r0
            int r1 = r1 + 1
            if (r1 >= r2) goto L13
            int r2 = r2 + (-1)
            int r1 = java.lang.Integer.highestOneBit(r2)
            int r1 = r1 + r1
        L13:
            if (r1 >= 0) goto L18
            r1 = 2147483647(0x7fffffff, float:NaN)
        L18:
            return r1
        L19:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "cannot store more than Integer.MAX_VALUE elements"
            r1.<init>(r2)
            throw r1
    }
}
