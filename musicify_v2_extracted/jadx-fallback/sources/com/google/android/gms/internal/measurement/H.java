package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H implements java.util.Comparator<com.google.android.gms.internal.measurement.InterfaceC4671q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.AbstractC4643m f53444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C4646m2 f53445b;

    public H(com.google.android.gms.internal.measurement.AbstractC4643m r1, com.google.android.gms.internal.measurement.C4646m2 r2) {
            r0 = this;
            r0.<init>()
            r0.f53444a = r1
            r0.f53445b = r2
            return
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(com.google.android.gms.internal.measurement.InterfaceC4671q r5, com.google.android.gms.internal.measurement.InterfaceC4671q r6) {
            r4 = this;
            r0 = 0
            r1 = 1
            com.google.android.gms.internal.measurement.q r5 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r5
            com.google.android.gms.internal.measurement.q r6 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r6
            boolean r2 = r5 instanceof com.google.android.gms.internal.measurement.C4719x
            if (r2 == 0) goto L10
            boolean r4 = r6 instanceof com.google.android.gms.internal.measurement.C4719x
            if (r4 != 0) goto Lf
            return r1
        Lf:
            return r0
        L10:
            boolean r2 = r6 instanceof com.google.android.gms.internal.measurement.C4719x
            if (r2 == 0) goto L16
            r4 = -1
            return r4
        L16:
            com.google.android.gms.internal.measurement.m r2 = r4.f53444a
            if (r2 != 0) goto L27
            java.lang.String r4 = r5.e()
            java.lang.String r5 = r6.e()
            int r4 = r4.compareTo(r5)
            return r4
        L27:
            r3 = 2
            com.google.android.gms.internal.measurement.q[] r3 = new com.google.android.gms.internal.measurement.InterfaceC4671q[r3]
            r3[r0] = r5
            r3[r1] = r6
            java.util.List r5 = java.util.Arrays.asList(r3)
            com.google.android.gms.internal.measurement.m2 r4 = r4.f53445b
            com.google.android.gms.internal.measurement.q r4 = r2.a(r4, r5)
            java.lang.Double r4 = r4.d()
            double r4 = r4.doubleValue()
            double r4 = com.google.android.gms.internal.measurement.C4735z1.a(r4)
            int r4 = (int) r4
            return r4
    }
}
