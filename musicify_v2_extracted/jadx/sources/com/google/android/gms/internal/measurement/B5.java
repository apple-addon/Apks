package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B5 implements C5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53392a;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        f53392a = k10.b("measurement.experiment.enable_phenotype_experiment_reporting", true);
        k10.b("measurement.experiment.enable_experiment_reporting", true);
    }

    @Override // com.google.android.gms.internal.measurement.C5
    public final boolean a() {
        return f53392a.a().booleanValue();
    }
}
