package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O0 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.RunnableC1989u3 f53573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0 f53574f;

    public O0(com.google.android.gms.internal.measurement.C0 r1, Re.RunnableC1989u3 r2) {
            r0 = this;
            r0.f53573e = r2
            r0.f53574f = r1
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws android.os.RemoteException {
            r2 = this;
            com.google.android.gms.internal.measurement.C0 r0 = r2.f53574f
            com.google.android.gms.internal.measurement.k0 r0 = r0.f53403h
            p283ne.C5538m.h(r0)
            com.google.android.gms.internal.measurement.N0 r1 = new com.google.android.gms.internal.measurement.N0
            Re.u3 r2 = r2.f53573e
            r1.<init>(r2)
            r0.retrieveAndUploadBatches(r1)
            return
    }
}
