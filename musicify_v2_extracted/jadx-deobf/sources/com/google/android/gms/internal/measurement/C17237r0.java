package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17237r0 extends C17055S implements InterfaceC17223p0 {
    public C17237r0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17223p0
    /* JADX INFO: renamed from: o */
    public final void mo21572o(Bundle bundle) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, bundle);
        m21267j1(parcelM21268s, 1);
    }
}
