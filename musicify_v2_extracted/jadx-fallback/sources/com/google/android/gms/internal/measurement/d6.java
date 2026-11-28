package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d6 extends com.google.android.gms.internal.measurement.AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Re.K0 f53715c;

    public d6(Re.K0 r2) {
            r1 = this;
            java.lang.String r0 = "internal.appMetadata"
            r1.<init>(r0)
            r1.f53715c = r2
            return
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(com.google.android.gms.internal.measurement.C4646m2 r1, java.util.List<com.google.android.gms.internal.measurement.InterfaceC4671q> r2) {
            r0 = this;
            Re.K0 r0 = r0.f53715c     // Catch: java.lang.Exception -> Lb
            java.lang.Object r0 = r0.call()     // Catch: java.lang.Exception -> Lb
            com.google.android.gms.internal.measurement.q r0 = com.google.android.gms.internal.measurement.Y2.b(r0)     // Catch: java.lang.Exception -> Lb
            return r0
        Lb:
            com.google.android.gms.internal.measurement.x r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r0
    }
}
