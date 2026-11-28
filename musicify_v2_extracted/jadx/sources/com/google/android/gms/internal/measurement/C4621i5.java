package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4621i5 implements InterfaceC4628j5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53782a;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        k10.a(0L, "measurement.id.upload_controller_wait_initialization");
        f53782a = k10.b("measurement.upload_controller.wait_initialization", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4628j5
    public final boolean a() {
        return f53782a.a().booleanValue();
    }
}
