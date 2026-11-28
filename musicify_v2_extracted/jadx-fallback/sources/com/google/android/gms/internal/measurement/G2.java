package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G2 extends com.google.android.gms.internal.measurement.C2<java.lang.Long> {
    @Override // com.google.android.gms.internal.measurement.C2
    public final java.lang.Long c(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.lang.Long
            if (r0 == 0) goto L7
            java.lang.Long r3 = (java.lang.Long) r3
            return r3
        L7:
            boolean r0 = r3 instanceof java.lang.String
            if (r0 == 0) goto L17
            r0 = r3
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.NumberFormatException -> L17
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L17
            java.lang.Long r2 = java.lang.Long.valueOf(r0)     // Catch: java.lang.NumberFormatException -> L17
            return r2
        L17:
            com.google.android.gms.internal.measurement.K2 r2 = r2.f53415a
            java.lang.String r2 = r2.f53471c
            if (r2 == 0) goto L21
            boolean r2 = r2.isEmpty()
        L21:
            java.lang.String.valueOf(r3)
            r2 = 0
            return r2
    }
}
