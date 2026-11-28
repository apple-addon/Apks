package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H0 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f53446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0 f53447f;

    public H0(com.google.android.gms.internal.measurement.C0 r1, android.os.Bundle r2) {
            r0 = this;
            r0.f53446e = r2
            r0.f53447f = r1
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws android.os.RemoteException {
            r4 = this;
            com.google.android.gms.internal.measurement.C0 r0 = r4.f53447f
            com.google.android.gms.internal.measurement.k0 r0 = r0.f53403h
            p283ne.C5538m.h(r0)
            android.os.Bundle r1 = r4.f53446e
            long r2 = r4.f53404a
            r0.setConditionalUserProperty(r1, r2)
            return
    }
}
