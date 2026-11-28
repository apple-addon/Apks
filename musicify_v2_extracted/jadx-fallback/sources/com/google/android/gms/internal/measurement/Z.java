package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z extends com.google.android.gms.internal.measurement.S implements com.google.android.gms.internal.measurement.X {
    @Override // com.google.android.gms.internal.measurement.X
    public final android.os.Bundle o(android.os.Bundle r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r2 = 1
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.Parcelable$Creator r2 = android.os.Bundle.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.U.a(r1, r2)
            android.os.Bundle r2 = (android.os.Bundle) r2
            r1.recycle()
            return r2
    }
}
