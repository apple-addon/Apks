package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q4 implements R4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J2 f53587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final J2 f53588c;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        k10.b("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        k10.b("measurement.defensively_copy_bundles_validate_default_params", true);
        k10.b("measurement.set_default_event_parameters_with_backfill.service", true);
        f53586a = k10.b("measurement.set_default_event_parameters.fix_app_update_logging", true);
        f53587b = k10.b("measurement.set_default_event_parameters.fix_deferred_analytics_collection", true);
        f53588c = k10.b("measurement.set_default_event_parameters.fix_service_request_ordering", false);
        k10.b("measurement.set_default_event_parameters.fix_subsequent_launches", true);
    }

    @Override // com.google.android.gms.internal.measurement.R4
    public final boolean a() {
        return f53586a.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.R4
    public final boolean b() {
        return f53587b.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.R4
    public final boolean c() {
        return f53588c.a().booleanValue();
    }
}
