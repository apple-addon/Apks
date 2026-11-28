package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17172h5 implements InterfaceC17149e5 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f55221a;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        c17003k2.m20884a(0L, "measurement.id.prune_ees_config");
        f55221a = c17003k2.m20885b("measurement.fix_high_memory.prune_ees_config", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17149e5
    /* JADX INFO: renamed from: a */
    public final boolean mo21444a() {
        return f55221a.m20753a().booleanValue();
    }
}
