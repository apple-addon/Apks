package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M5 implements com.google.android.gms.internal.measurement.J5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.J2 f53557a = null;

    static {
            java.lang.String r0 = "com.google.android.gms.measurement"
            android.net.Uri r2 = com.google.android.gms.internal.measurement.D2.a(r0)
            com.google.android.gms.internal.measurement.K2 r1 = new com.google.android.gms.internal.measurement.K2
            r6 = 1
            java.lang.String r3 = ""
            java.lang.String r4 = ""
            r5 = 1
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.String r0 = "measurement.client.sessions.background_sessions_enabled"
            r2 = 1
            r1.b(r0, r2)
            java.lang.String r0 = "measurement.client.sessions.enable_fix_background_engagement"
            r3 = 0
            com.google.android.gms.internal.measurement.J2 r0 = r1.b(r0, r3)
            com.google.android.gms.internal.measurement.M5.f53557a = r0
            java.lang.String r0 = "measurement.client.sessions.immediate_start_enabled_foreground"
            r1.b(r0, r2)
            java.lang.String r0 = "measurement.client.sessions.enable_pause_engagement_in_background"
            r1.b(r0, r2)
            java.lang.String r0 = "measurement.client.sessions.remove_expired_session_properties_enabled"
            r1.b(r0, r2)
            java.lang.String r0 = "measurement.client.sessions.session_id_enabled"
            r1.b(r0, r2)
            java.lang.String r0 = "measurement.id.client.sessions.enable_fix_background_engagement"
            r2 = 0
            r1.a(r2, r0)
            return
    }

    @Override // com.google.android.gms.internal.measurement.J5
    public final boolean a() {
            r0 = this;
            com.google.android.gms.internal.measurement.J2 r0 = com.google.android.gms.internal.measurement.M5.f53557a
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }
}
