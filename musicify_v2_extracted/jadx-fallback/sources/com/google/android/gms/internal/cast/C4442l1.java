package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4442l1 {
    public static void a(int r2, java.lang.Object r3) {
            if (r3 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r0 = java.lang.String.valueOf(r2)
            int r0 = r0.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 9
            r1.<init>(r0)
            java.lang.String r0 = "at index "
            java.lang.String r2 = C3.c0.a(r2, r0, r1)
            r3.<init>(r2)
            throw r3
    }
}
