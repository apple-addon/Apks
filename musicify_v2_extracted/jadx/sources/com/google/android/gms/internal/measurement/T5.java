package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T5 implements Q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53607a;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        f53607a = k10.b("measurement.tcf.consent_fix", false);
        k10.b("measurement.tcf.client", true);
        k10.b("measurement.tcf.service", true);
    }

    @Override // com.google.android.gms.internal.measurement.Q5
    public final boolean a() {
        return f53607a.a().booleanValue();
    }
}
