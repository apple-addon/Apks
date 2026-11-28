package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17270v5 implements InterfaceC17277w5 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f55348a;

    /* JADX INFO: renamed from: b */
    public static final C16996J2 f55349b;

    /* JADX INFO: renamed from: c */
    public static final C16996J2 f55350c;

    /* JADX INFO: renamed from: d */
    public static final C16996J2 f55351d;

    /* JADX INFO: renamed from: e */
    public static final C16996J2 f55352e;

    /* JADX INFO: renamed from: f */
    public static final C16996J2 f55353f;

    /* JADX INFO: renamed from: g */
    public static final C16996J2 f55354g;

    /* JADX INFO: renamed from: h */
    public static final C16996J2 f55355h;

    /* JADX INFO: renamed from: i */
    public static final C16996J2 f55356i;

    /* JADX INFO: renamed from: j */
    public static final C16996J2 f55357j;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        f55348a = c17003k2.m20885b("measurement.rb.attribution.ad_campaign_info", true);
        c17003k2.m20885b("measurement.rb.attribution.client.bundle_on_backgrounded", true);
        c17003k2.m20885b("measurement.rb.attribution.service.bundle_on_backgrounded", true);
        f55349b = c17003k2.m20885b("measurement.rb.attribution.client2", true);
        c17003k2.m20885b("measurement.rb.attribution.dma_fix", true);
        f55350c = c17003k2.m20885b("measurement.rb.attribution.followup1.service", false);
        f55351d = c17003k2.m20885b("measurement.rb.attribution.client.get_trigger_uris_async", true);
        f55352e = c17003k2.m20885b("measurement.rb.attribution.service.trigger_uris_high_priority", true);
        c17003k2.m20885b("measurement.rb.attribution.index_out_of_bounds_fix", true);
        f55353f = c17003k2.m20885b("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true);
        f55354g = c17003k2.m20885b("measurement.rb.attribution.retry_disposition", false);
        f55355h = c17003k2.m20885b("measurement.rb.attribution.service", true);
        f55356i = c17003k2.m20885b("measurement.rb.attribution.enable_trigger_redaction", true);
        f55357j = c17003k2.m20885b("measurement.rb.attribution.uuid_generation", true);
        c17003k2.m20884a(0L, "measurement.id.rb.attribution.retry_disposition");
        c17003k2.m20885b("measurement.rb.attribution.improved_retry", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17277w5
    /* JADX INFO: renamed from: b */
    public final boolean mo21733b() {
        return f55348a.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17277w5
    /* JADX INFO: renamed from: c */
    public final boolean mo21734c() {
        return f55349b.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17277w5
    /* JADX INFO: renamed from: d */
    public final boolean mo21735d() {
        return f55351d.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17277w5
    /* JADX INFO: renamed from: e */
    public final boolean mo21736e() {
        return f55352e.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17277w5
    /* JADX INFO: renamed from: f */
    public final boolean mo21737f() {
        return f55350c.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17277w5
    /* JADX INFO: renamed from: g */
    public final boolean mo21738g() {
        return f55354g.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17277w5
    /* JADX INFO: renamed from: h */
    public final boolean mo21739h() {
        return f55353f.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17277w5
    /* JADX INFO: renamed from: i */
    public final boolean mo21740i() {
        return f55355h.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17277w5
    /* JADX INFO: renamed from: j */
    public final boolean mo21741j() {
        return f55356i.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17277w5
    /* JADX INFO: renamed from: n */
    public final boolean mo21742n() {
        return f55357j.m20753a().booleanValue();
    }
}
