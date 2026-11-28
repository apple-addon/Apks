package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J1 {
    public static final com.google.android.gms.internal.play_billing.I1 a(java.lang.Object r1, java.lang.Object r2) {
            com.google.android.gms.internal.play_billing.I1 r1 = (com.google.android.gms.internal.play_billing.I1) r1
            com.google.android.gms.internal.play_billing.I1 r2 = (com.google.android.gms.internal.play_billing.I1) r2
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L1e
            boolean r0 = r1.f53964a
            if (r0 != 0) goto L12
            com.google.android.gms.internal.play_billing.I1 r1 = r1.a()
        L12:
            r1.c()
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L1e
            r1.putAll(r2)
        L1e:
            return r1
    }
}
