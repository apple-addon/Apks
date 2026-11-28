package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class P5 {
    public static /* synthetic */ boolean a(sun.misc.Unsafe r1, com.google.android.gms.internal.cast.T5 r2, long r3, com.google.android.gms.internal.cast.I5 r5, com.google.android.gms.internal.cast.I5 r6) {
        L0:
            boolean r0 = r1.compareAndSwapObject(r2, r3, r5, r6)
            if (r0 == 0) goto L8
            r1 = 1
            return r1
        L8:
            java.lang.Object r0 = r1.getObject(r2, r3)
            if (r0 == r5) goto L0
            r1 = 0
            return r1
    }
}
