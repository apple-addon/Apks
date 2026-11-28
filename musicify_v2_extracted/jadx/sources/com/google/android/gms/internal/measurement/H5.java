package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H5 implements I5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53452a;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        k10.b("measurement.collection.enable_session_stitching_token.client.dev", true);
        f53452a = k10.b("measurement.session_stitching_token_enabled", false);
        k10.b("measurement.link_sst_to_sid", true);
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final boolean b() {
        return f53452a.a().booleanValue();
    }
}
