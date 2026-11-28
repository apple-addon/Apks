package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W4 implements com.google.android.gms.internal.measurement.X4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.J2 f53646a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.J2 f53647b = null;

    static {
            java.lang.String r0 = "com.google.android.gms.measurement"
            android.net.Uri r2 = com.google.android.gms.internal.measurement.D2.a(r0)
            com.google.android.gms.internal.measurement.K2 r1 = new com.google.android.gms.internal.measurement.K2
            r6 = 1
            java.lang.String r3 = ""
            java.lang.String r4 = ""
            r5 = 1
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.String r0 = "measurement.collection.event_safelist"
            r2 = 1
            r1.b(r0, r2)
            java.lang.String r0 = "measurement.service.store_null_safelist"
            com.google.android.gms.internal.measurement.J2 r0 = r1.b(r0, r2)
            com.google.android.gms.internal.measurement.W4.f53646a = r0
            java.lang.String r0 = "measurement.service.store_safelist"
            com.google.android.gms.internal.measurement.J2 r0 = r1.b(r0, r2)
            com.google.android.gms.internal.measurement.W4.f53647b = r0
            return
    }

    @Override // com.google.android.gms.internal.measurement.X4
    public final boolean b() {
            r0 = this;
            com.google.android.gms.internal.measurement.J2 r0 = com.google.android.gms.internal.measurement.W4.f53646a
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.X4
    public final boolean c() {
            r0 = this;
            com.google.android.gms.internal.measurement.J2 r0 = com.google.android.gms.internal.measurement.W4.f53647b
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }
}
