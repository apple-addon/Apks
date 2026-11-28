package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z5 extends com.google.android.gms.internal.measurement.AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ji.d f53673c;

    public Z5(Ji.d r6) {
            r5 = this;
            java.lang.String r0 = "internal.logger"
            r5.<init>(r0)
            r5.f53673c = r6
            java.util.HashMap r6 = r5.f53815b
            com.google.android.gms.internal.measurement.b6 r0 = new com.google.android.gms.internal.measurement.b6
            r1 = 0
            r2 = 1
            r0.<init>(r5, r1, r2)
            java.lang.String r3 = "log"
            r6.put(r3, r0)
            java.util.HashMap r6 = r5.f53815b
            com.google.android.gms.internal.measurement.O5 r0 = new com.google.android.gms.internal.measurement.O5
            java.lang.String r4 = "silent"
            r0.<init>(r4)
            r6.put(r4, r0)
            java.util.HashMap r6 = r5.f53815b
            java.lang.Object r6 = r6.get(r4)
            com.google.android.gms.internal.measurement.m r6 = (com.google.android.gms.internal.measurement.AbstractC4643m) r6
            com.google.android.gms.internal.measurement.b6 r0 = new com.google.android.gms.internal.measurement.b6
            r0.<init>(r5, r2, r2)
            r6.s(r3, r0)
            java.util.HashMap r6 = r5.f53815b
            com.google.android.gms.internal.measurement.c r0 = new com.google.android.gms.internal.measurement.c
            java.lang.String r2 = "unmonitored"
            r4 = 1
            r0.<init>(r2, r4)
            r6.put(r2, r0)
            java.util.HashMap r6 = r5.f53815b
            java.lang.Object r6 = r6.get(r2)
            com.google.android.gms.internal.measurement.m r6 = (com.google.android.gms.internal.measurement.AbstractC4643m) r6
            com.google.android.gms.internal.measurement.b6 r0 = new com.google.android.gms.internal.measurement.b6
            r0.<init>(r5, r1, r1)
            r6.s(r3, r0)
            return
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(com.google.android.gms.internal.measurement.C4646m2 r1, java.util.List<com.google.android.gms.internal.measurement.InterfaceC4671q> r2) {
            r0 = this;
            com.google.android.gms.internal.measurement.x r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r0
    }
}
