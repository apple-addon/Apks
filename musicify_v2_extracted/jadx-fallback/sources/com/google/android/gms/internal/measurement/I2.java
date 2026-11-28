package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I2 extends com.google.android.gms.internal.measurement.C2<java.lang.Double> {
    @Override // com.google.android.gms.internal.measurement.C2
    public final java.lang.Double c(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.lang.Double
            if (r0 == 0) goto L7
            java.lang.Double r3 = (java.lang.Double) r3
            return r3
        L7:
            boolean r0 = r3 instanceof java.lang.Float
            if (r0 == 0) goto L16
            java.lang.Float r3 = (java.lang.Float) r3
            double r2 = r3.doubleValue()
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            return r2
        L16:
            boolean r0 = r3 instanceof java.lang.String
            if (r0 == 0) goto L26
            r0 = r3
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.NumberFormatException -> L26
            double r0 = java.lang.Double.parseDouble(r0)     // Catch: java.lang.NumberFormatException -> L26
            java.lang.Double r2 = java.lang.Double.valueOf(r0)     // Catch: java.lang.NumberFormatException -> L26
            return r2
        L26:
            com.google.android.gms.internal.measurement.K2 r2 = r2.f53415a
            java.lang.String r2 = r2.f53471c
            if (r2 == 0) goto L30
            boolean r2 = r2.isEmpty()
        L30:
            java.lang.String.valueOf(r3)
            r2 = 0
            return r2
    }
}
