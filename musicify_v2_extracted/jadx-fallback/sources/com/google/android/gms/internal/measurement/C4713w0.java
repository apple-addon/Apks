package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4713w0 extends com.google.android.gms.internal.measurement.S implements com.google.android.gms.internal.measurement.InterfaceC4699u0 {
    public C4713w0(android.os.IBinder r2) {
            r1 = this;
            java.lang.String r0 = "com.google.android.gms.measurement.api.internal.IEventHandlerProxy"
            r1.<init>(r2, r0)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4699u0
    public final int a() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 2
            android.os.Parcel r2 = r2.A(r0, r1)
            int r0 = r2.readInt()
            r2.recycle()
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4699u0
    public final void m1(long r2, android.os.Bundle r4, java.lang.String r5, java.lang.String r6) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r5)
            r0.writeString(r6)
            com.google.android.gms.internal.measurement.U.c(r0, r4)
            r0.writeLong(r2)
            r2 = 1
            r1.j1(r0, r2)
            return
    }
}
