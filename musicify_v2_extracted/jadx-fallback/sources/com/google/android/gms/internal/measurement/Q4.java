package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q4 implements com.google.android.gms.internal.measurement.R4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.J2 f53586a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.J2 f53587b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.J2 f53588c = null;

    static {
            java.lang.String r0 = "com.google.android.gms.measurement"
            android.net.Uri r2 = com.google.android.gms.internal.measurement.D2.a(r0)
            com.google.android.gms.internal.measurement.K2 r1 = new com.google.android.gms.internal.measurement.K2
            r6 = 1
            java.lang.String r3 = ""
            java.lang.String r4 = ""
            r5 = 1
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.String r0 = "measurement.set_default_event_parameters_with_backfill.client.dev"
            r2 = 0
            r1.b(r0, r2)
            java.lang.String r0 = "measurement.defensively_copy_bundles_validate_default_params"
            r3 = 1
            r1.b(r0, r3)
            java.lang.String r0 = "measurement.set_default_event_parameters_with_backfill.service"
            r1.b(r0, r3)
            java.lang.String r0 = "measurement.set_default_event_parameters.fix_app_update_logging"
            com.google.android.gms.internal.measurement.J2 r0 = r1.b(r0, r3)
            com.google.android.gms.internal.measurement.Q4.f53586a = r0
            java.lang.String r0 = "measurement.set_default_event_parameters.fix_deferred_analytics_collection"
            com.google.android.gms.internal.measurement.J2 r0 = r1.b(r0, r3)
            com.google.android.gms.internal.measurement.Q4.f53587b = r0
            java.lang.String r0 = "measurement.set_default_event_parameters.fix_service_request_ordering"
            com.google.android.gms.internal.measurement.J2 r0 = r1.b(r0, r2)
            com.google.android.gms.internal.measurement.Q4.f53588c = r0
            java.lang.String r0 = "measurement.set_default_event_parameters.fix_subsequent_launches"
            r1.b(r0, r3)
            return
    }

    @Override // com.google.android.gms.internal.measurement.R4
    public final boolean a() {
            r0 = this;
            com.google.android.gms.internal.measurement.J2 r0 = com.google.android.gms.internal.measurement.Q4.f53586a
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.R4
    public final boolean b() {
            r0 = this;
            com.google.android.gms.internal.measurement.J2 r0 = com.google.android.gms.internal.measurement.Q4.f53587b
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.R4
    public final boolean c() {
            r0 = this;
            com.google.android.gms.internal.measurement.J2 r0 = com.google.android.gms.internal.measurement.Q4.f53588c
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }
}
