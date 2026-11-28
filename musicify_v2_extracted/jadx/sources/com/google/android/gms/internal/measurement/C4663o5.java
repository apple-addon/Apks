package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4663o5 implements InterfaceC4635k5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53838a;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        k10.b("measurement.gmscore_feature_tracking", true);
        f53838a = k10.b("measurement.gmscore_client_telemetry", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4635k5
    public final boolean a() {
        return f53838a.a().booleanValue();
    }
}
