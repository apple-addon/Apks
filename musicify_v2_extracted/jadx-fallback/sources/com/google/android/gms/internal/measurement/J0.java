package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J0 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.A0 f53460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f53461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f53462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0 f53463h;

    public J0(com.google.android.gms.internal.measurement.C0 r1, com.google.android.gms.internal.measurement.A0 r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.f53460e = r2
            r0.f53461f = r3
            r0.f53462g = r4
            r0.f53463h = r1
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws android.os.RemoteException {
            r7 = this;
            com.google.android.gms.internal.measurement.C0 r0 = r7.f53463h
            com.google.android.gms.internal.measurement.k0 r1 = r0.f53403h
            p283ne.C5538m.h(r1)
            com.google.android.gms.internal.measurement.A0 r2 = r7.f53460e
            java.lang.String r3 = r7.f53461f
            java.lang.String r4 = r7.f53462g
            long r5 = r7.f53404a
            r1.setCurrentScreenByScionActivityInfo(r2, r3, r4, r5)
            return
    }
}
