package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends com.google.android.gms.internal.measurement.AbstractC4726y {
    @Override // com.google.android.gms.internal.measurement.AbstractC4726y
    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(java.lang.String r2, com.google.android.gms.internal.measurement.C4646m2 r3, java.util.ArrayList r4) {
            r1 = this;
            if (r2 == 0) goto L2b
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L2b
            boolean r1 = r3.f(r2)
            if (r1 == 0) goto L2b
            com.google.android.gms.internal.measurement.q r1 = r3.c(r2)
            boolean r0 = r1 instanceof com.google.android.gms.internal.measurement.AbstractC4643m
            if (r0 == 0) goto L1d
            com.google.android.gms.internal.measurement.m r1 = (com.google.android.gms.internal.measurement.AbstractC4643m) r1
            com.google.android.gms.internal.measurement.q r1 = r1.a(r3, r4)
            return r1
        L1d:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Function "
            java.lang.String r4 = " is not defined"
            java.lang.String r2 = F9.j.c(r3, r2, r4)
            r1.<init>(r2)
            throw r1
        L2b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Command not found: "
            java.lang.String r2 = A.b.e(r3, r2)
            r1.<init>(r2)
            throw r1
    }
}
