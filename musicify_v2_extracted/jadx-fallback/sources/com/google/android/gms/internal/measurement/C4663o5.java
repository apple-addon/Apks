package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4663o5 implements com.google.android.gms.internal.measurement.InterfaceC4635k5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.J2 f53838a = null;

    static {
            java.lang.String r0 = "com.google.android.gms.measurement"
            android.net.Uri r2 = com.google.android.gms.internal.measurement.D2.a(r0)
            com.google.android.gms.internal.measurement.K2 r1 = new com.google.android.gms.internal.measurement.K2
            r6 = 1
            java.lang.String r3 = ""
            java.lang.String r4 = ""
            r5 = 1
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.String r0 = "measurement.gmscore_feature_tracking"
            r2 = 1
            r1.b(r0, r2)
            java.lang.String r0 = "measurement.gmscore_client_telemetry"
            r2 = 0
            com.google.android.gms.internal.measurement.J2 r0 = r1.b(r0, r2)
            com.google.android.gms.internal.measurement.C4663o5.f53838a = r0
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4635k5
    public final boolean a() {
            r0 = this;
            com.google.android.gms.internal.measurement.J2 r0 = com.google.android.gms.internal.measurement.C4663o5.f53838a
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }
}
