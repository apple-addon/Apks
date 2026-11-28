package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P0 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.BinderC4637l0 f53579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0 f53580f;

    public P0(com.google.android.gms.internal.measurement.C0 r1, com.google.android.gms.internal.measurement.BinderC4637l0 r2) {
            r0 = this;
            r0.f53579e = r2
            r0.f53580f = r1
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws android.os.RemoteException {
            r1 = this;
            com.google.android.gms.internal.measurement.C0 r0 = r1.f53580f
            com.google.android.gms.internal.measurement.k0 r0 = r0.f53403h
            p283ne.C5538m.h(r0)
            com.google.android.gms.internal.measurement.l0 r1 = r1.f53579e
            r0.getCachedAppInstanceId(r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void b() {
            r1 = this;
            com.google.android.gms.internal.measurement.l0 r1 = r1.f53579e
            r0 = 0
            r1.o(r0)
            return
    }
}
