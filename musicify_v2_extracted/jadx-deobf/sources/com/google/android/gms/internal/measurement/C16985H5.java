package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.H5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16985H5 implements InterfaceC16992I5 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f54893a;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        c17003k2.m20885b("measurement.collection.enable_session_stitching_token.client.dev", true);
        f54893a = c17003k2.m20885b("measurement.session_stitching_token_enabled", false);
        c17003k2.m20885b("measurement.link_sst_to_sid", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC16992I5
    /* JADX INFO: renamed from: b */
    public final boolean mo20837b() {
        return f54893a.m20753a().booleanValue();
    }
}
