package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17104Z extends C17055S implements InterfaceC17090X {
    @Override // com.google.android.gms.internal.measurement.InterfaceC17090X
    /* JADX INFO: renamed from: o */
    public final Bundle mo21376o(Bundle bundle) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, bundle);
        Parcel parcelM21265A = m21265A(parcelM21268s, 1);
        Bundle bundle2 = (Bundle) C17069U.m21328a(parcelM21265A, Bundle.CREATOR);
        parcelM21265A.recycle();
        return bundle2;
    }
}
