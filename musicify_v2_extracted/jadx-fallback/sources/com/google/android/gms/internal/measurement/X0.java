package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X0 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f53648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.BinderC4637l0 f53649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0 f53650g;

    public X0(com.google.android.gms.internal.measurement.C0 r1, java.lang.String r2, com.google.android.gms.internal.measurement.BinderC4637l0 r3) {
            r0 = this;
            r0.f53648e = r2
            r0.f53649f = r3
            r0.f53650g = r1
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws android.os.RemoteException {
            r2 = this;
            com.google.android.gms.internal.measurement.C0 r0 = r2.f53650g
            com.google.android.gms.internal.measurement.k0 r0 = r0.f53403h
            p283ne.C5538m.h(r0)
            java.lang.String r1 = r2.f53648e
            com.google.android.gms.internal.measurement.l0 r2 = r2.f53649f
            r0.getMaxUserProperties(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void b() {
            r1 = this;
            com.google.android.gms.internal.measurement.l0 r1 = r1.f53649f
            r0 = 0
            r1.o(r0)
            return
    }
}
