package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N5 implements P5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J2 f53565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final J2 f53566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final J2 f53567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final J2 f53568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final J2 f53569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final J2 f53570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final J2 f53571h;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        f53564a = k10.b("measurement.sgtm.client.scion_upload_action", true);
        f53565b = k10.b("measurement.sgtm.client.upload_on_backgrounded.dev", false);
        f53566c = k10.b("measurement.sgtm.google_signal.enable", false);
        f53567d = k10.b("measurement.sgtm.no_proxy.client", true);
        f53568e = k10.b("measurement.sgtm.no_proxy.service", false);
        k10.b("measurement.sgtm.preview_mode_enabled", true);
        k10.b("measurement.sgtm.rollout_percentage_fix", true);
        k10.b("measurement.sgtm.service", true);
        f53569f = k10.b("measurement.sgtm.service.batching_on_backgrounded", false);
        f53570g = k10.b("measurement.sgtm.upload_queue", false);
        f53571h = k10.b("measurement.sgtm.upload_on_uninstall", true);
        k10.a(0L, "measurement.id.sgtm");
    }

    @Override // com.google.android.gms.internal.measurement.P5
    public final boolean a() {
        return f53564a.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.P5
    public final boolean b() {
        return f53565b.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.P5
    public final boolean c() {
        return f53566c.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.P5
    public final boolean d() {
        return f53568e.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.P5
    public final boolean e() {
        return f53569f.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.P5
    public final boolean f() {
        return f53567d.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.P5
    public final boolean g() {
        return f53571h.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.P5
    public final boolean h() {
        return f53570g.a().booleanValue();
    }
}
