package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC17216o0 extends BinderC17076V implements InterfaceC17223p0 {
    @Override // com.google.android.gms.internal.measurement.BinderC17076V
    /* JADX INFO: renamed from: s */
    public final boolean mo7603s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) C17069U.m21328a(parcel, Bundle.CREATOR);
        C17069U.m21331d(parcel);
        ((BinderC17195l0) this).mo21572o(bundle);
        parcel2.writeNoException();
        return true;
    }
}
