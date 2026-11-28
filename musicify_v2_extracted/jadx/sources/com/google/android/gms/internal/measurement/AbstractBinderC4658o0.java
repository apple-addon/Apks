package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4658o0 extends V implements InterfaceC4665p0 {
    @Override // com.google.android.gms.internal.measurement.V
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) U.a(parcel, Bundle.CREATOR);
        U.d(parcel);
        ((BinderC4637l0) this).o(bundle);
        parcel2.writeNoException();
        return true;
    }
}
