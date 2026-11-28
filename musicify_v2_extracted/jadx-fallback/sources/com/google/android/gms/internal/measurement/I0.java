package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I0 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f53453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f53454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.BinderC4637l0 f53455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0 f53456h;

    public I0(com.google.android.gms.internal.measurement.C0 r1, java.lang.String r2, java.lang.String r3, com.google.android.gms.internal.measurement.BinderC4637l0 r4) {
            r0 = this;
            r0.f53453e = r2
            r0.f53454f = r3
            r0.f53455g = r4
            r0.f53456h = r1
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws android.os.RemoteException {
            r3 = this;
            com.google.android.gms.internal.measurement.C0 r0 = r3.f53456h
            com.google.android.gms.internal.measurement.k0 r0 = r0.f53403h
            p283ne.C5538m.h(r0)
            java.lang.String r1 = r3.f53453e
            java.lang.String r2 = r3.f53454f
            com.google.android.gms.internal.measurement.l0 r3 = r3.f53455g
            r0.getConditionalUserProperties(r1, r2, r3)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void b() {
            r1 = this;
            com.google.android.gms.internal.measurement.l0 r1 = r1.f53455g
            r0 = 0
            r1.o(r0)
            return
    }
}
