package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.P4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17040P4 implements InterfaceC17019M4 {

    /* JADX INFO: renamed from: a */
    public static final C16975G2 f55024a;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        c17003k2.m20885b("measurement.client.3p_consent_state_v1", true);
        c17003k2.m20885b("measurement.service.consent_state_v1_W36", true);
        f55024a = c17003k2.m20884a(203600L, "measurement.service.storage_consent_support_version");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17019M4
    /* JADX INFO: renamed from: a */
    public final long mo20991a() {
        return f55024a.m20753a().longValue();
    }
}
