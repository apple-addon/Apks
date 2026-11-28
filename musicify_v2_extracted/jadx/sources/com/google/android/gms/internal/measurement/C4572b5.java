package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4572b5 implements Y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J2 f53691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final J2 f53692c;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        k10.b("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f53690a = k10.b("measurement.audience.refresh_event_count_filters_timestamp", false);
        f53691b = k10.b("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f53692c = k10.b("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.Y4
    public final boolean b() {
        return f53690a.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Y4
    public final boolean c() {
        return f53691b.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Y4
    public final boolean f() {
        return f53692c.a().booleanValue();
    }
}
