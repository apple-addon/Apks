package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M5 implements J5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53557a;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        k10.b("measurement.client.sessions.background_sessions_enabled", true);
        f53557a = k10.b("measurement.client.sessions.enable_fix_background_engagement", false);
        k10.b("measurement.client.sessions.immediate_start_enabled_foreground", true);
        k10.b("measurement.client.sessions.enable_pause_engagement_in_background", true);
        k10.b("measurement.client.sessions.remove_expired_session_properties_enabled", true);
        k10.b("measurement.client.sessions.session_id_enabled", true);
        k10.a(0L, "measurement.id.client.sessions.enable_fix_background_engagement");
    }

    @Override // com.google.android.gms.internal.measurement.J5
    public final boolean a() {
        return f53557a.a().booleanValue();
    }
}
