package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V4 implements S4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J2 f53625b;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        f53624a = k10.b("measurement.set_default_event_parameters_propagate_clear.client.dev", false);
        f53625b = k10.b("measurement.set_default_event_parameters_propagate_clear.service", false);
        k10.a(0L, "measurement.id.set_default_event_parameters_propagate_clear.experiment_id");
    }

    @Override // com.google.android.gms.internal.measurement.S4
    public final boolean a() {
        return f53624a.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.S4
    public final boolean b() {
        return f53625b.a().booleanValue();
    }
}
