package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4614h5 implements InterfaceC4593e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53777a;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        k10.a(0L, "measurement.id.prune_ees_config");
        f53777a = k10.b("measurement.fix_high_memory.prune_ees_config", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4593e5
    public final boolean a() {
        return f53777a.a().booleanValue();
    }
}
