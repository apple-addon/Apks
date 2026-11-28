package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4711v5 implements InterfaceC4718w5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J2 f53904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final J2 f53905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final J2 f53906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final J2 f53907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final J2 f53908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final J2 f53909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final J2 f53910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final J2 f53911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final J2 f53912j;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        f53903a = k10.b("measurement.rb.attribution.ad_campaign_info", true);
        k10.b("measurement.rb.attribution.client.bundle_on_backgrounded", true);
        k10.b("measurement.rb.attribution.service.bundle_on_backgrounded", true);
        f53904b = k10.b("measurement.rb.attribution.client2", true);
        k10.b("measurement.rb.attribution.dma_fix", true);
        f53905c = k10.b("measurement.rb.attribution.followup1.service", false);
        f53906d = k10.b("measurement.rb.attribution.client.get_trigger_uris_async", true);
        f53907e = k10.b("measurement.rb.attribution.service.trigger_uris_high_priority", true);
        k10.b("measurement.rb.attribution.index_out_of_bounds_fix", true);
        f53908f = k10.b("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true);
        f53909g = k10.b("measurement.rb.attribution.retry_disposition", false);
        f53910h = k10.b("measurement.rb.attribution.service", true);
        f53911i = k10.b("measurement.rb.attribution.enable_trigger_redaction", true);
        f53912j = k10.b("measurement.rb.attribution.uuid_generation", true);
        k10.a(0L, "measurement.id.rb.attribution.retry_disposition");
        k10.b("measurement.rb.attribution.improved_retry", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4718w5
    public final boolean b() {
        return f53903a.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4718w5
    public final boolean c() {
        return f53904b.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4718w5
    public final boolean d() {
        return f53906d.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4718w5
    public final boolean e() {
        return f53907e.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4718w5
    public final boolean f() {
        return f53905c.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4718w5
    public final boolean g() {
        return f53909g.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4718w5
    public final boolean h() {
        return f53908f.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4718w5
    public final boolean i() {
        return f53910h.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4718w5
    public final boolean j() {
        return f53911i.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4718w5
    public final boolean n() {
        return f53912j.a().booleanValue();
    }
}
