package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4670p5 implements com.google.android.gms.internal.measurement.InterfaceC4677q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.J2 f53842a = null;

    static {
            java.lang.String r0 = "com.google.android.gms.measurement"
            android.net.Uri r2 = com.google.android.gms.internal.measurement.D2.a(r0)
            com.google.android.gms.internal.measurement.K2 r1 = new com.google.android.gms.internal.measurement.K2
            r6 = 1
            java.lang.String r3 = ""
            java.lang.String r4 = ""
            r5 = 1
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.String r0 = "measurement.sdk.collection.enable_extend_user_property_size"
            r2 = 1
            r1.b(r0, r2)
            java.lang.String r0 = "measurement.sdk.collection.last_deep_link_referrer_campaign2"
            r2 = 0
            com.google.android.gms.internal.measurement.J2 r0 = r1.b(r0, r2)
            com.google.android.gms.internal.measurement.C4670p5.f53842a = r0
            java.lang.String r0 = "measurement.id.sdk.collection.last_deep_link_referrer2"
            r2 = 0
            r1.a(r2, r0)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4677q5
    public final boolean a() {
            r0 = this;
            com.google.android.gms.internal.measurement.J2 r0 = com.google.android.gms.internal.measurement.C4670p5.f53842a
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }
}
