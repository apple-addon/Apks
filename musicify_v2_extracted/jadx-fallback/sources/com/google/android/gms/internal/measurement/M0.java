package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M0 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f53553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0 f53554f;

    public M0(com.google.android.gms.internal.measurement.C0 r1, java.lang.String r2) {
            r0 = this;
            r0.f53553e = r2
            r0.f53554f = r1
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws android.os.RemoteException {
            r4 = this;
            com.google.android.gms.internal.measurement.C0 r0 = r4.f53554f
            com.google.android.gms.internal.measurement.k0 r0 = r0.f53403h
            p283ne.C5538m.h(r0)
            java.lang.String r1 = r4.f53553e
            long r2 = r4.f53405b
            r0.beginAdUnitExposure(r1, r2)
            return
    }
}
