package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P4 implements com.google.android.gms.internal.measurement.M4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.G2 f53581a = null;

    static {
            java.lang.String r0 = "com.google.android.gms.measurement"
            android.net.Uri r2 = com.google.android.gms.internal.measurement.D2.a(r0)
            com.google.android.gms.internal.measurement.K2 r1 = new com.google.android.gms.internal.measurement.K2
            r6 = 1
            java.lang.String r3 = ""
            java.lang.String r4 = ""
            r5 = 1
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.String r0 = "measurement.client.3p_consent_state_v1"
            r2 = 1
            r1.b(r0, r2)
            java.lang.String r0 = "measurement.service.consent_state_v1_W36"
            r1.b(r0, r2)
            java.lang.String r0 = "measurement.service.storage_consent_support_version"
            r2 = 203600(0x31b50, double:1.00592E-318)
            com.google.android.gms.internal.measurement.G2 r0 = r1.a(r2, r0)
            com.google.android.gms.internal.measurement.P4.f53581a = r0
            return
    }

    @Override // com.google.android.gms.internal.measurement.M4
    public final long a() {
            r2 = this;
            com.google.android.gms.internal.measurement.G2 r2 = com.google.android.gms.internal.measurement.P4.f53581a
            java.lang.Object r2 = r2.a()
            java.lang.Long r2 = (java.lang.Long) r2
            long r0 = r2.longValue()
            return r0
    }
}
