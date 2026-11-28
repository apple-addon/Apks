package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17179i5 implements InterfaceC17186j5 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f55226a;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        c17003k2.m20884a(0L, "measurement.id.upload_controller_wait_initialization");
        f55226a = c17003k2.m20885b("measurement.upload_controller.wait_initialization", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17186j5
    /* JADX INFO: renamed from: a */
    public final boolean mo21534a() {
        return f55226a.m20753a().booleanValue();
    }
}
