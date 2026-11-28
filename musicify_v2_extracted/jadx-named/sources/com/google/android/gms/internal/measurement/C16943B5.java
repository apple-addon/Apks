package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.B5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16943B5 implements InterfaceC16950C5 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f54833a;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        f54833a = c17003k2.m20885b("measurement.experiment.enable_phenotype_experiment_reporting", true);
        c17003k2.m20885b("measurement.experiment.enable_experiment_reporting", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC16950C5
    /* JADX INFO: renamed from: a */
    public final boolean mo20743a() {
        return f54833a.m20753a().booleanValue();
    }
}
