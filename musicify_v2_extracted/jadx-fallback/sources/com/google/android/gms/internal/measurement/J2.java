package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J2 extends com.google.android.gms.internal.measurement.C2<java.lang.Boolean> {
    @Override // com.google.android.gms.internal.measurement.C2
    public final java.lang.Boolean c(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.lang.Boolean
            if (r0 == 0) goto L7
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            return r3
        L7:
            boolean r0 = r3 instanceof java.lang.String
            if (r0 == 0) goto L2c
            r0 = r3
            java.lang.String r0 = (java.lang.String) r0
            java.util.regex.Pattern r1 = com.google.android.gms.internal.measurement.C4611h2.f53770c
            java.util.regex.Matcher r1 = r1.matcher(r0)
            boolean r1 = r1.matches()
            if (r1 == 0) goto L1d
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            return r2
        L1d:
            java.util.regex.Pattern r1 = com.google.android.gms.internal.measurement.C4611h2.f53771d
            java.util.regex.Matcher r0 = r1.matcher(r0)
            boolean r0 = r0.matches()
            if (r0 == 0) goto L2c
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            return r2
        L2c:
            com.google.android.gms.internal.measurement.K2 r2 = r2.f53415a
            java.lang.String r2 = r2.f53471c
            if (r2 == 0) goto L36
            boolean r2 = r2.isEmpty()
        L36:
            java.lang.String.valueOf(r3)
            r2 = 0
            return r2
    }
}
