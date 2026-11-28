package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V4 implements com.google.android.gms.internal.measurement.S4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.J2 f53624a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.J2 f53625b = null;

    static {
            java.lang.String r0 = "com.google.android.gms.measurement"
            android.net.Uri r2 = com.google.android.gms.internal.measurement.D2.a(r0)
            com.google.android.gms.internal.measurement.K2 r1 = new com.google.android.gms.internal.measurement.K2
            r6 = 1
            java.lang.String r3 = ""
            java.lang.String r4 = ""
            r5 = 1
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.String r0 = "measurement.set_default_event_parameters_propagate_clear.client.dev"
            r2 = 0
            com.google.android.gms.internal.measurement.J2 r0 = r1.b(r0, r2)
            com.google.android.gms.internal.measurement.V4.f53624a = r0
            java.lang.String r0 = "measurement.set_default_event_parameters_propagate_clear.service"
            com.google.android.gms.internal.measurement.J2 r0 = r1.b(r0, r2)
            com.google.android.gms.internal.measurement.V4.f53625b = r0
            java.lang.String r0 = "measurement.id.set_default_event_parameters_propagate_clear.experiment_id"
            r2 = 0
            r1.a(r2, r0)
            return
    }

    @Override // com.google.android.gms.internal.measurement.S4
    public final boolean a() {
            r0 = this;
            com.google.android.gms.internal.measurement.J2 r0 = com.google.android.gms.internal.measurement.V4.f53624a
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.S4
    public final boolean b() {
            r0 = this;
            com.google.android.gms.internal.measurement.J2 r0 = com.google.android.gms.internal.measurement.V4.f53625b
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }
}
