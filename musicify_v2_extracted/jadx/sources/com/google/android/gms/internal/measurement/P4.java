package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P4 implements M4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G2 f53581a;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        k10.b("measurement.client.3p_consent_state_v1", true);
        k10.b("measurement.service.consent_state_v1_W36", true);
        f53581a = k10.a(203600L, "measurement.service.storage_consent_support_version");
    }

    @Override // com.google.android.gms.internal.measurement.M4
    public final long a() {
        return f53581a.a().longValue();
    }
}
