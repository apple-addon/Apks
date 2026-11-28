package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.N5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17027N5 implements InterfaceC17041P5 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f55007a;

    /* JADX INFO: renamed from: b */
    public static final C16996J2 f55008b;

    /* JADX INFO: renamed from: c */
    public static final C16996J2 f55009c;

    /* JADX INFO: renamed from: d */
    public static final C16996J2 f55010d;

    /* JADX INFO: renamed from: e */
    public static final C16996J2 f55011e;

    /* JADX INFO: renamed from: f */
    public static final C16996J2 f55012f;

    /* JADX INFO: renamed from: g */
    public static final C16996J2 f55013g;

    /* JADX INFO: renamed from: h */
    public static final C16996J2 f55014h;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        f55007a = c17003k2.m20885b("measurement.sgtm.client.scion_upload_action", true);
        f55008b = c17003k2.m20885b("measurement.sgtm.client.upload_on_backgrounded.dev", false);
        f55009c = c17003k2.m20885b("measurement.sgtm.google_signal.enable", false);
        f55010d = c17003k2.m20885b("measurement.sgtm.no_proxy.client", true);
        f55011e = c17003k2.m20885b("measurement.sgtm.no_proxy.service", false);
        c17003k2.m20885b("measurement.sgtm.preview_mode_enabled", true);
        c17003k2.m20885b("measurement.sgtm.rollout_percentage_fix", true);
        c17003k2.m20885b("measurement.sgtm.service", true);
        f55012f = c17003k2.m20885b("measurement.sgtm.service.batching_on_backgrounded", false);
        f55013g = c17003k2.m20885b("measurement.sgtm.upload_queue", false);
        f55014h = c17003k2.m20885b("measurement.sgtm.upload_on_uninstall", true);
        c17003k2.m20884a(0L, "measurement.id.sgtm");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17041P5
    /* JADX INFO: renamed from: a */
    public final boolean mo21013a() {
        return f55007a.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17041P5
    /* JADX INFO: renamed from: b */
    public final boolean mo21014b() {
        return f55008b.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17041P5
    /* JADX INFO: renamed from: c */
    public final boolean mo21015c() {
        return f55009c.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17041P5
    /* JADX INFO: renamed from: d */
    public final boolean mo21016d() {
        return f55011e.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17041P5
    /* JADX INFO: renamed from: e */
    public final boolean mo21017e() {
        return f55012f.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17041P5
    /* JADX INFO: renamed from: f */
    public final boolean mo21018f() {
        return f55010d.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17041P5
    /* JADX INFO: renamed from: g */
    public final boolean mo21019g() {
        return f55014h.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17041P5
    /* JADX INFO: renamed from: h */
    public final boolean mo21020h() {
        return f55013g.m20753a().booleanValue();
    }
}
