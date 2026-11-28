package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W4 implements X4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J2 f53647b;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        k10.b("measurement.collection.event_safelist", true);
        f53646a = k10.b("measurement.service.store_null_safelist", true);
        f53647b = k10.b("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.X4
    public final boolean b() {
        return f53646a.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.X4
    public final boolean c() {
        return f53647b.a().booleanValue();
    }
}
