package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z0 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f53663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f53664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f53665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0 f53666h;

    public Z0(com.google.android.gms.internal.measurement.C0 r1, java.lang.String r2, java.lang.String r3, android.os.Bundle r4) {
            r0 = this;
            r0.f53663e = r2
            r0.f53664f = r3
            r0.f53665g = r4
            r0.f53666h = r1
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws android.os.RemoteException {
            r8 = this;
            long r6 = r8.f53404a
            com.google.android.gms.internal.measurement.C0 r0 = r8.f53666h
            com.google.android.gms.internal.measurement.k0 r0 = r0.f53403h
            p283ne.C5538m.h(r0)
            java.lang.String r1 = r8.f53663e
            java.lang.String r2 = r8.f53664f
            android.os.Bundle r3 = r8.f53665g
            r4 = 1
            r5 = 1
            r0.logEvent(r1, r2, r3, r4, r5, r6)
            return
    }
}
