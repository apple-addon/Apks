package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4603g1 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ android.app.Activity f53750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.BinderC4637l0 f53751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0.c f53752g;

    public C4603g1(com.google.android.gms.internal.measurement.C0.c r1, android.app.Activity r2, com.google.android.gms.internal.measurement.BinderC4637l0 r3) {
            r0 = this;
            r0.f53750e = r2
            r0.f53751f = r3
            r0.f53752g = r1
            r2 = 1
            com.google.android.gms.internal.measurement.C0 r1 = r1.f53409a
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws android.os.RemoteException {
            r5 = this;
            com.google.android.gms.internal.measurement.C0$c r0 = r5.f53752g
            com.google.android.gms.internal.measurement.C0 r0 = r0.f53409a
            com.google.android.gms.internal.measurement.k0 r0 = r0.f53403h
            p283ne.C5538m.h(r0)
            android.app.Activity r1 = r5.f53750e
            com.google.android.gms.internal.measurement.A0 r1 = com.google.android.gms.internal.measurement.A0.a0(r1)
            com.google.android.gms.internal.measurement.l0 r2 = r5.f53751f
            long r3 = r5.f53405b
            r0.onActivitySaveInstanceStateByScionActivityInfo(r1, r2, r3)
            return
    }
}
