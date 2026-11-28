package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E4 implements F4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53429a;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        f53429a = k10.b("measurement.service.ad_impression.convert_value_to_double", true);
        k10.b("measurement.client.ad_impression", true);
        k10.b("measurement.service.separate_public_internal_event_blacklisting", true);
        k10.b("measurement.service.ad_impression", true);
    }

    @Override // com.google.android.gms.internal.measurement.F4
    public final boolean a() {
        return f53429a.a().booleanValue();
    }
}
