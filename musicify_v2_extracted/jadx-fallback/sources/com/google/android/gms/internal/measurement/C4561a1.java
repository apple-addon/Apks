package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4561a1 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f53678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ android.app.Activity f53679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0.c f53680g;

    public C4561a1(com.google.android.gms.internal.measurement.C0.c r1, android.os.Bundle r2, android.app.Activity r3) {
            r0 = this;
            r0.f53678e = r2
            r0.f53679f = r3
            r0.f53680g = r1
            r2 = 1
            com.google.android.gms.internal.measurement.C0 r1 = r1.f53409a
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws android.os.RemoteException {
            r5 = this;
            android.os.Bundle r0 = r5.f53678e
            if (r0 == 0) goto L23
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            android.os.Bundle r1 = r5.f53678e
            java.lang.String r2 = "com.google.app_measurement.screen_service"
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L24
            android.os.Bundle r1 = r5.f53678e
            java.lang.Object r1 = r1.get(r2)
            boolean r3 = r1 instanceof android.os.Bundle
            if (r3 == 0) goto L24
            android.os.Bundle r1 = (android.os.Bundle) r1
            r0.putBundle(r2, r1)
            goto L24
        L23:
            r0 = 0
        L24:
            com.google.android.gms.internal.measurement.C0$c r1 = r5.f53680g
            com.google.android.gms.internal.measurement.C0 r1 = r1.f53409a
            com.google.android.gms.internal.measurement.k0 r1 = r1.f53403h
            p283ne.C5538m.h(r1)
            android.app.Activity r2 = r5.f53679f
            com.google.android.gms.internal.measurement.A0 r2 = com.google.android.gms.internal.measurement.A0.a0(r2)
            long r3 = r5.f53405b
            r1.onActivityCreatedByScionActivityInfo(r2, r0, r3)
            return
    }
}
