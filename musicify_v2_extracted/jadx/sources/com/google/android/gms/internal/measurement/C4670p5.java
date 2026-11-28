package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4670p5 implements InterfaceC4677q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53842a;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        k10.b("measurement.sdk.collection.enable_extend_user_property_size", true);
        f53842a = k10.b("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        k10.a(0L, "measurement.id.sdk.collection.last_deep_link_referrer2");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4677q5
    public final boolean a() {
        return f53842a.a().booleanValue();
    }
}
