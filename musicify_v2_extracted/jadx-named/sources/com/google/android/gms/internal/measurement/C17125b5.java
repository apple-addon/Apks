package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17125b5 implements InterfaceC17102Y4 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f55134a;

    /* JADX INFO: renamed from: b */
    public static final C16996J2 f55135b;

    /* JADX INFO: renamed from: c */
    public static final C16996J2 f55136c;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        c17003k2.m20885b("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f55134a = c17003k2.m20885b("measurement.audience.refresh_event_count_filters_timestamp", false);
        f55135b = c17003k2.m20885b("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f55136c = c17003k2.m20885b("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17102Y4
    /* JADX INFO: renamed from: b */
    public final boolean mo21387b() {
        return f55134a.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17102Y4
    /* JADX INFO: renamed from: c */
    public final boolean mo21388c() {
        return f55135b.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17102Y4
    /* JADX INFO: renamed from: f */
    public final boolean mo21389f() {
        return f55136c.m20753a().booleanValue();
    }
}
