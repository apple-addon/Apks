package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U0 extends p283ne.AbstractC5532g {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference f53006f0;

    public U0(android.content.Context r8, android.os.Looper r9, p245le.C5419y r10, p245le.C5419y r11, p283ne.C5529d r12) {
            r7 = this;
            r3 = 41
            r0 = r7
            r1 = r8
            r2 = r9
            r5 = r10
            r6 = r11
            r4 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.util.concurrent.atomic.AtomicReference r7 = new java.util.concurrent.atomic.AtomicReference
            r7.<init>()
            r0.f53006f0 = r7
            return
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String A() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.usagereporting.internal.IUsageReportingService"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String B() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.usagereporting.service.START"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final boolean F() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final void j() {
            r4 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r4.f53006f0     // Catch: android.os.RemoteException -> L24
            r1 = 0
            java.lang.Object r0 = r0.getAndSet(r1)     // Catch: android.os.RemoteException -> L24
            com.google.android.gms.internal.cast.T0 r0 = (com.google.android.gms.internal.cast.T0) r0     // Catch: android.os.RemoteException -> L24
            if (r0 == 0) goto L24
            com.google.android.gms.internal.cast.S0 r1 = new com.google.android.gms.internal.cast.S0     // Catch: android.os.RemoteException -> L24
            r1.<init>()     // Catch: android.os.RemoteException -> L24
            android.os.IInterface r2 = r4.z()     // Catch: android.os.RemoteException -> L24
            com.google.android.gms.internal.cast.P0 r2 = (com.google.android.gms.internal.cast.P0) r2     // Catch: android.os.RemoteException -> L24
            android.os.Parcel r3 = r2.s()     // Catch: android.os.RemoteException -> L24
            com.google.android.gms.internal.cast.C4369c0.c(r3, r0)     // Catch: android.os.RemoteException -> L24
            com.google.android.gms.internal.cast.C4369c0.c(r3, r1)     // Catch: android.os.RemoteException -> L24
            r0 = 5
            r2.j1(r3, r0)     // Catch: android.os.RemoteException -> L24
        L24:
            super.j()
            return
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
            r0 = this;
            r0 = 12600000(0xc042c0, float:1.765636E-38)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.IInterface s(android.os.IBinder r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.String r2 = "com.google.android.gms.usagereporting.internal.IUsageReportingService"
            android.os.IInterface r0 = r3.queryLocalInterface(r2)
            boolean r1 = r0 instanceof com.google.android.gms.internal.cast.P0
            if (r1 == 0) goto L11
            com.google.android.gms.internal.cast.P0 r0 = (com.google.android.gms.internal.cast.P0) r0
            return r0
        L11:
            com.google.android.gms.internal.cast.P0 r0 = new com.google.android.gms.internal.cast.P0
            r0.<init>(r3, r2)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final p206je.C5157d[] u() {
            r0 = this;
            je.d[] r0 = com.google.android.gms.internal.cast.C4552z0.f53376a
            return r0
    }
}
