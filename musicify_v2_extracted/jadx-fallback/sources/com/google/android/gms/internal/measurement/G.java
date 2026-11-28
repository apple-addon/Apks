package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends com.google.android.gms.internal.measurement.AbstractC4726y {
    @Override // com.google.android.gms.internal.measurement.AbstractC4726y
    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(java.lang.String r6, com.google.android.gms.internal.measurement.C4646m2 r7, java.util.ArrayList r8) {
            r5 = this;
            int[] r0 = com.google.android.gms.internal.measurement.J.f53459a
            com.google.android.gms.internal.measurement.T r1 = com.google.android.gms.internal.measurement.C4735z1.b(r6)
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == r3) goto L68
            if (r0 == r2) goto L44
            r4 = 3
            if (r0 != r4) goto L3f
            com.google.android.gms.internal.measurement.T r5 = com.google.android.gms.internal.measurement.T.zzav
            com.google.android.gms.internal.measurement.C4735z1.f(r5, r2, r8)
            java.lang.Object r5 = r8.get(r1)
            com.google.android.gms.internal.measurement.q r5 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r5
            com.google.android.gms.internal.measurement.C r6 = r7.f53817b
            com.google.android.gms.internal.measurement.q r5 = r6.a(r7, r5)
            java.lang.Boolean r6 = r5.f()
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L32
            return r5
        L32:
            java.lang.Object r5 = r8.get(r3)
            com.google.android.gms.internal.measurement.q r5 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r5
            com.google.android.gms.internal.measurement.C r6 = r7.f53817b
            com.google.android.gms.internal.measurement.q r5 = r6.a(r7, r5)
            return r5
        L3f:
            r5.b(r6)
            r5 = 0
            throw r5
        L44:
            com.google.android.gms.internal.measurement.T r5 = com.google.android.gms.internal.measurement.T.zzas
            com.google.android.gms.internal.measurement.C4735z1.f(r5, r3, r8)
            java.lang.Object r5 = r8.get(r1)
            com.google.android.gms.internal.measurement.q r5 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r5
            com.google.android.gms.internal.measurement.C r6 = r7.f53817b
            com.google.android.gms.internal.measurement.q r5 = r6.a(r7, r5)
            com.google.android.gms.internal.measurement.h r6 = new com.google.android.gms.internal.measurement.h
            java.lang.Boolean r5 = r5.f()
            boolean r5 = r5.booleanValue()
            r5 = r5 ^ r3
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r6.<init>(r5)
            return r6
        L68:
            com.google.android.gms.internal.measurement.T r5 = com.google.android.gms.internal.measurement.T.zzb
            com.google.android.gms.internal.measurement.C4735z1.f(r5, r2, r8)
            java.lang.Object r5 = r8.get(r1)
            com.google.android.gms.internal.measurement.q r5 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r5
            com.google.android.gms.internal.measurement.C r6 = r7.f53817b
            com.google.android.gms.internal.measurement.q r5 = r6.a(r7, r5)
            java.lang.Boolean r6 = r5.f()
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L84
            return r5
        L84:
            java.lang.Object r5 = r8.get(r3)
            com.google.android.gms.internal.measurement.q r5 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r5
            com.google.android.gms.internal.measurement.C r6 = r7.f53817b
            com.google.android.gms.internal.measurement.q r5 = r6.a(r7, r5)
            return r5
    }
}
