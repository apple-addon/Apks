package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T0 extends com.google.android.gms.internal.measurement.C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f53600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f53601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f53602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.BinderC4637l0 f53603h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C0 f53604j;

    public T0(com.google.android.gms.internal.measurement.C0 r1, java.lang.String r2, java.lang.String r3, boolean r4, com.google.android.gms.internal.measurement.BinderC4637l0 r5) {
            r0 = this;
            r0.f53600e = r2
            r0.f53601f = r3
            r0.f53602g = r4
            r0.f53603h = r5
            r0.f53604j = r1
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws android.os.RemoteException {
            r4 = this;
            com.google.android.gms.internal.measurement.C0 r0 = r4.f53604j
            com.google.android.gms.internal.measurement.k0 r0 = r0.f53403h
            p283ne.C5538m.h(r0)
            java.lang.String r1 = r4.f53600e
            java.lang.String r2 = r4.f53601f
            boolean r3 = r4.f53602g
            com.google.android.gms.internal.measurement.l0 r4 = r4.f53603h
            r0.getUserProperties(r1, r2, r3, r4)
            return
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void b() {
            r1 = this;
            com.google.android.gms.internal.measurement.l0 r1 = r1.f53603h
            r0 = 0
            r1.o(r0)
            return
    }
}
