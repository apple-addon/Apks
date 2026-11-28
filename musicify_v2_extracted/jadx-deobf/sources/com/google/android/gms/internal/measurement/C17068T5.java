package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.T5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17068T5 implements InterfaceC17048Q5 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f55050a;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        f55050a = c17003k2.m20885b("measurement.tcf.consent_fix", false);
        c17003k2.m20885b("measurement.tcf.client", true);
        c17003k2.m20885b("measurement.tcf.service", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17048Q5
    /* JADX INFO: renamed from: a */
    public final boolean mo21254a() {
        return f55050a.m20753a().booleanValue();
    }
}
