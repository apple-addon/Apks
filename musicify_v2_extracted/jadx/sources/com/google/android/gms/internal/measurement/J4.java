package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J4 implements G4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53466a;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        f53466a = k10.b("measurement.chimera.parameter.service", false);
        k10.a(0L, "measurement.id.chimera_parameter_service");
    }

    @Override // com.google.android.gms.internal.measurement.G4
    public final boolean b() {
        return f53466a.a().booleanValue();
    }
}
