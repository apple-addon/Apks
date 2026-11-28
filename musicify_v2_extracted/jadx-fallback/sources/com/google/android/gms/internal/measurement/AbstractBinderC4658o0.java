package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4658o0 extends com.google.android.gms.internal.measurement.V implements com.google.android.gms.internal.measurement.InterfaceC4665p0 {
    @Override // com.google.android.gms.internal.measurement.V
    public final boolean s(int r2, android.os.Parcel r3, android.os.Parcel r4) throws android.os.RemoteException {
            r1 = this;
            r0 = 1
            if (r2 != r0) goto L17
            android.os.Parcelable$Creator r2 = android.os.Bundle.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.U.a(r3, r2)
            android.os.Bundle r2 = (android.os.Bundle) r2
            com.google.android.gms.internal.measurement.U.d(r3)
            com.google.android.gms.internal.measurement.l0 r1 = (com.google.android.gms.internal.measurement.BinderC4637l0) r1
            r1.o(r2)
            r4.writeNoException()
            return r0
        L17:
            r1 = 0
            return r1
    }
}
