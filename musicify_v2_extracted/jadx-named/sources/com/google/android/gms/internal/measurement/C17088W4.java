package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.W4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17088W4 implements InterfaceC17095X4 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f55090a;

    /* JADX INFO: renamed from: b */
    public static final C16996J2 f55091b;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        c17003k2.m20885b("measurement.collection.event_safelist", true);
        f55090a = c17003k2.m20885b("measurement.service.store_null_safelist", true);
        f55091b = c17003k2.m20885b("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17095X4
    /* JADX INFO: renamed from: b */
    public final boolean mo21373b() {
        return f55090a.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17095X4
    /* JADX INFO: renamed from: c */
    public final boolean mo21374c() {
        return f55091b.m20753a().booleanValue();
    }
}
