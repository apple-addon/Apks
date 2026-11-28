package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4575c1 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ android.app.Activity f53698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0.c f53699f;

    public C4575c1(com.google.android.gms.internal.measurement.C0.c r1, android.app.Activity r2) {
            r0 = this;
            r0.f53698e = r2
            r0.f53699f = r1
            r2 = 1
            com.google.android.gms.internal.measurement.C0 r1 = r1.f53409a
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws android.os.RemoteException {
            r4 = this;
            com.google.android.gms.internal.measurement.C0$c r0 = r4.f53699f
            com.google.android.gms.internal.measurement.C0 r0 = r0.f53409a
            com.google.android.gms.internal.measurement.k0 r0 = r0.f53403h
            p283ne.C5538m.h(r0)
            android.app.Activity r1 = r4.f53698e
            com.google.android.gms.internal.measurement.A0 r1 = com.google.android.gms.internal.measurement.A0.a0(r1)
            long r2 = r4.f53405b
            r0.onActivityStartedByScionActivityInfo(r1, r2)
            return
    }
}
