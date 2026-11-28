package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z extends S implements X {
    @Override // com.google.android.gms.internal.measurement.X
    public final Bundle o(Bundle bundle) throws RemoteException {
        Parcel parcelS = s();
        U.c(parcelS, bundle);
        Parcel parcelA = A(parcelS, 1);
        Bundle bundle2 = (Bundle) U.a(parcelA, Bundle.CREATOR);
        parcelA.recycle();
        return bundle2;
    }
}
