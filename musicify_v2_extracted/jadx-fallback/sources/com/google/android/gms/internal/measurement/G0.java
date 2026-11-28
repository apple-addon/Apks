package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G0 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f53439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f53440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f53441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0 f53442h;

    public G0(com.google.android.gms.internal.measurement.C0 r1, java.lang.String r2, java.lang.String r3, android.os.Bundle r4) {
            r0 = this;
            r0.f53439e = r2
            r0.f53440f = r3
            r0.f53441g = r4
            r0.f53442h = r1
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws android.os.RemoteException {
            r3 = this;
            com.google.android.gms.internal.measurement.C0 r0 = r3.f53442h
            com.google.android.gms.internal.measurement.k0 r0 = r0.f53403h
            p283ne.C5538m.h(r0)
            java.lang.String r1 = r3.f53439e
            java.lang.String r2 = r3.f53440f
            android.os.Bundle r3 = r3.f53441g
            r0.clearConditionalUserProperty(r1, r2, r3)
            return
    }
}
