package com.google.android.gms.internal.cast;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends C4352a implements O {
    @Override // com.google.android.gms.internal.cast.O
    public final void D0(String str, Bundle bundle) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        C4369c0.b(parcelS, bundle);
        j1(parcelS, 1);
    }

    @Override // com.google.android.gms.internal.cast.O
    public final void I(String str, Bundle bundle) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        C4369c0.b(parcelS, bundle);
        j1(parcelS, 4);
    }

    @Override // com.google.android.gms.internal.cast.O
    public final void L2(int i10, Bundle bundle, String str, String str2) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        parcelS.writeString(str2);
        C4369c0.b(parcelS, bundle);
        parcelS.writeInt(i10);
        j1(parcelS, 10);
    }

    @Override // com.google.android.gms.internal.cast.O
    public final void V1(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        parcelS.writeString(str2);
        C4369c0.b(parcelS, bundle);
        j1(parcelS, 9);
    }

    @Override // com.google.android.gms.internal.cast.O
    public final int d() throws RemoteException {
        Parcel parcelA = A(s(), 7);
        int i10 = parcelA.readInt();
        parcelA.recycle();
        return i10;
    }

    @Override // com.google.android.gms.internal.cast.O
    public final void g0(String str, Bundle bundle) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        C4369c0.b(parcelS, bundle);
        j1(parcelS, 3);
    }

    @Override // com.google.android.gms.internal.cast.O
    public final void i2(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        parcelS.writeString(str2);
        C4369c0.b(parcelS, bundle);
        j1(parcelS, 8);
    }

    @Override // com.google.android.gms.internal.cast.O
    public final void s0(String str, Bundle bundle) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        C4369c0.b(parcelS, bundle);
        j1(parcelS, 2);
    }

    @Override // com.google.android.gms.internal.cast.O
    public final void s1(String str, int i10, Bundle bundle) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        C4369c0.b(parcelS, bundle);
        parcelS.writeInt(i10);
        j1(parcelS, 6);
    }
}
