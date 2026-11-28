package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17228p5 implements InterfaceC17235q5 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f55286a;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        c17003k2.m20885b("measurement.sdk.collection.enable_extend_user_property_size", true);
        f55286a = c17003k2.m20885b("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        c17003k2.m20884a(0L, "measurement.id.sdk.collection.last_deep_link_referrer2");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17235q5
    /* JADX INFO: renamed from: a */
    public final boolean mo21629a() {
        return f55286a.m20753a().booleanValue();
    }
}
