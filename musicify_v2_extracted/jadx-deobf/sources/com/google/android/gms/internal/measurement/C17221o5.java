package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17221o5 implements InterfaceC17193k5 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f55282a;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        c17003k2.m20885b("measurement.gmscore_feature_tracking", true);
        f55282a = c17003k2.m20885b("measurement.gmscore_client_telemetry", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17193k5
    /* JADX INFO: renamed from: a */
    public final boolean mo21569a() {
        return f55282a.m20753a().booleanValue();
    }
}
