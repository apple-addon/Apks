package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W0 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Exception f53627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0 f53628f;

    public W0(com.google.android.gms.internal.measurement.C0 r1, java.lang.Exception r2) {
            r0 = this;
            r0.f53627e = r2
            r0.f53628f = r1
            r2 = 0
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws android.os.RemoteException {
            r7 = this;
            com.google.android.gms.internal.measurement.C0 r0 = r7.f53628f
            com.google.android.gms.internal.measurement.k0 r1 = r0.f53403h
            p283ne.C5538m.h(r1)
            java.lang.Exception r7 = r7.f53627e
            ve.b r4 = new ve.b
            r4.<init>(r7)
            ve.b r5 = new ve.b
            r7 = 0
            r5.<init>(r7)
            ve.b r6 = new ve.b
            r6.<init>(r7)
            r2 = 5
            java.lang.String r3 = "Error with data collection. Data lost."
            r1.logHealthData(r2, r3, r4, r5, r6)
            return
    }
}
