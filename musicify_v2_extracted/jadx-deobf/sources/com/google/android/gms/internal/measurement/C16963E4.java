package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.E4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16963E4 implements InterfaceC16970F4 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f54870a;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        f54870a = c17003k2.m20885b("measurement.service.ad_impression.convert_value_to_double", true);
        c17003k2.m20885b("measurement.client.ad_impression", true);
        c17003k2.m20885b("measurement.service.separate_public_internal_event_blacklisting", true);
        c17003k2.m20885b("measurement.service.ad_impression", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC16970F4
    /* JADX INFO: renamed from: a */
    public final boolean mo20797a() {
        return f54870a.m20753a().booleanValue();
    }
}
