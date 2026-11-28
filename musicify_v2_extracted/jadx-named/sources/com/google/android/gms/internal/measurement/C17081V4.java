package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.V4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17081V4 implements InterfaceC17060S4 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f55067a;

    /* JADX INFO: renamed from: b */
    public static final C16996J2 f55068b;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        f55067a = c17003k2.m20885b("measurement.set_default_event_parameters_propagate_clear.client.dev", false);
        f55068b = c17003k2.m20885b("measurement.set_default_event_parameters_propagate_clear.service", false);
        c17003k2.m20884a(0L, "measurement.id.set_default_event_parameters_propagate_clear.experiment_id");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17060S4
    /* JADX INFO: renamed from: a */
    public final boolean mo21289a() {
        return f55067a.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17060S4
    /* JADX INFO: renamed from: b */
    public final boolean mo21290b() {
        return f55068b.m20753a().booleanValue();
    }
}
