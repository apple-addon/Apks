package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC17251t0 extends BinderC17076V implements InterfaceC17258u0 {
    @Override // com.google.android.gms.internal.measurement.BinderC17076V
    /* JADX INFO: renamed from: s */
    public final boolean mo7603s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            int iIdentityHashCode = System.identityHashCode(((C16945C0.b) this).f54849f);
            parcel2.writeNoException();
            parcel2.writeInt(iIdentityHashCode);
            return true;
        }
        String string = parcel.readString();
        String string2 = parcel.readString();
        Bundle bundle = (Bundle) C17069U.m21328a(parcel, Bundle.CREATOR);
        long j10 = parcel.readLong();
        C17069U.m21331d(parcel);
        ((C16945C0.b) this).mo20752m1(j10, bundle, string, string2);
        parcel2.writeNoException();
        return true;
    }
}
