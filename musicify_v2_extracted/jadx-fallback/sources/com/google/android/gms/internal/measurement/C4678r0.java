package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4678r0 extends com.google.android.gms.internal.measurement.S implements com.google.android.gms.internal.measurement.InterfaceC4665p0 {
    public C4678r0(android.os.IBinder r2) {
            r1 = this;
            java.lang.String r0 = "com.google.android.gms.measurement.api.internal.IBundleReceiver"
            r1.<init>(r2, r0)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4665p0
    public final void o(android.os.Bundle r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r2 = 1
            r1.j1(r0, r2)
            return
    }
}
