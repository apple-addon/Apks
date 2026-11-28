package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E0 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f53426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0 f53427f;

    public E0(com.google.android.gms.internal.measurement.C0 r1, java.lang.String r2) {
            r0 = this;
            r0.f53426e = r2
            r0.f53427f = r1
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws android.os.RemoteException {
            r8 = this;
            com.google.android.gms.internal.measurement.C0 r0 = r8.f53427f
            com.google.android.gms.internal.measurement.k0 r1 = r0.f53403h
            p283ne.C5538m.h(r1)
            java.lang.String r0 = r8.f53426e
            ve.b r4 = new ve.b
            r4.<init>(r0)
            r5 = 1
            long r6 = r8.f53404a
            java.lang.String r2 = "fcm"
            java.lang.String r3 = "_ln"
            r1.setUserProperty(r2, r3, r4, r5, r6)
            return
    }
}
