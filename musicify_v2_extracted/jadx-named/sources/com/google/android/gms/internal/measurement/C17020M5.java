package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.M5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17020M5 implements InterfaceC16999J5 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f55000a;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        c17003k2.m20885b("measurement.client.sessions.background_sessions_enabled", true);
        f55000a = c17003k2.m20885b("measurement.client.sessions.enable_fix_background_engagement", false);
        c17003k2.m20885b("measurement.client.sessions.immediate_start_enabled_foreground", true);
        c17003k2.m20885b("measurement.client.sessions.enable_pause_engagement_in_background", true);
        c17003k2.m20885b("measurement.client.sessions.remove_expired_session_properties_enabled", true);
        c17003k2.m20885b("measurement.client.sessions.session_id_enabled", true);
        c17003k2.m20884a(0L, "measurement.id.client.sessions.enable_fix_background_engagement");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC16999J5
    /* JADX INFO: renamed from: a */
    public final boolean mo20882a() {
        return f55000a.m20753a().booleanValue();
    }
}
