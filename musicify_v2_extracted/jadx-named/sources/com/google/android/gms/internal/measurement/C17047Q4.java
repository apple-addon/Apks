package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Q4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17047Q4 implements InterfaceC17053R4 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f55029a;

    /* JADX INFO: renamed from: b */
    public static final C16996J2 f55030b;

    /* JADX INFO: renamed from: c */
    public static final C16996J2 f55031c;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        c17003k2.m20885b("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        c17003k2.m20885b("measurement.defensively_copy_bundles_validate_default_params", true);
        c17003k2.m20885b("measurement.set_default_event_parameters_with_backfill.service", true);
        f55029a = c17003k2.m20885b("measurement.set_default_event_parameters.fix_app_update_logging", true);
        f55030b = c17003k2.m20885b("measurement.set_default_event_parameters.fix_deferred_analytics_collection", true);
        f55031c = c17003k2.m20885b("measurement.set_default_event_parameters.fix_service_request_ordering", false);
        c17003k2.m20885b("measurement.set_default_event_parameters.fix_subsequent_launches", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17053R4
    /* JADX INFO: renamed from: a */
    public final boolean mo21251a() {
        return f55029a.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17053R4
    /* JADX INFO: renamed from: b */
    public final boolean mo21252b() {
        return f55030b.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17053R4
    /* JADX INFO: renamed from: c */
    public final boolean mo21253c() {
        return f55031c.m20753a().booleanValue();
    }
}
