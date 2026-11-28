package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4692t0 extends V implements InterfaceC4699u0 {
    @Override // com.google.android.gms.internal.measurement.V
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            int iIdentityHashCode = System.identityHashCode(((C0.b) this).f53408f);
            parcel2.writeNoException();
            parcel2.writeInt(iIdentityHashCode);
            return true;
        }
        String string = parcel.readString();
        String string2 = parcel.readString();
        Bundle bundle = (Bundle) U.a(parcel, Bundle.CREATOR);
        long j10 = parcel.readLong();
        U.d(parcel);
        ((C0.b) this).m1(j10, bundle, string, string2);
        parcel2.writeNoException();
        return true;
    }
}
