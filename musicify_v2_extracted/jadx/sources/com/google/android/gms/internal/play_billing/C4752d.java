package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4752d extends C4768h implements InterfaceC4760f {
    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final void A3(Bundle bundle, p377s6.V v9) throws RemoteException {
        Parcel parcelS = s();
        int i10 = C4776j.f54114a;
        parcelS.writeInt(1);
        bundle.writeToParcel(parcelS, 0);
        parcelS.writeStrongBinder(v9);
        M3(parcelS, 2001);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final void G0(String str, Bundle bundle, p377s6.E e10) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(25);
        parcelS.writeString(str);
        int i10 = C4776j.f54114a;
        parcelS.writeInt(1);
        bundle.writeToParcel(parcelS, 0);
        parcelS.writeStrongBinder(e10);
        M3(parcelS, 2101);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final int K0(int i10, String str, String str2) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(i10);
        parcelS.writeString(str);
        parcelS.writeString(str2);
        Parcel parcelA = A(parcelS, 1);
        int i11 = parcelA.readInt();
        parcelA.recycle();
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final Bundle P(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(9);
        parcelS.writeString(str);
        parcelS.writeString(str2);
        int i10 = C4776j.f54114a;
        parcelS.writeInt(1);
        bundle.writeToParcel(parcelS, 0);
        Parcel parcelA = A(parcelS, 902);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) C4776j.a(parcelA);
        parcelA.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final void T1(String str, Bundle bundle, com.android.billingclient.api.g gVar) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(18);
        parcelS.writeString(str);
        int i10 = C4776j.f54114a;
        parcelS.writeInt(1);
        bundle.writeToParcel(parcelS, 0);
        parcelS.writeStrongBinder(gVar);
        j1(parcelS, 1301);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final Bundle Y1(int i10, String str, String str2, String str3, Bundle bundle) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(i10);
        parcelS.writeString(str);
        parcelS.writeString(str2);
        parcelS.writeString(str3);
        parcelS.writeString(null);
        int i11 = C4776j.f54114a;
        parcelS.writeInt(1);
        bundle.writeToParcel(parcelS, 0);
        Parcel parcelA = A(parcelS, 8);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) C4776j.a(parcelA);
        parcelA.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final void d2(String str, Bundle bundle, p377s6.F f10) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(12);
        parcelS.writeString(str);
        int i10 = C4776j.f54114a;
        parcelS.writeInt(1);
        bundle.writeToParcel(parcelS, 0);
        parcelS.writeStrongBinder(f10);
        j1(parcelS, 1201);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final Bundle e2(String str, String str2, String str3) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(3);
        parcelS.writeString(str);
        parcelS.writeString(str2);
        parcelS.writeString(str3);
        Parcel parcelA = A(parcelS, 4);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) C4776j.a(parcelA);
        parcelA.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final int k0(int i10, Bundle bundle, String str, String str2) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(i10);
        parcelS.writeString(str);
        parcelS.writeString(str2);
        int i11 = C4776j.f54114a;
        parcelS.writeInt(1);
        bundle.writeToParcel(parcelS, 0);
        Parcel parcelA = A(parcelS, 10);
        int i12 = parcelA.readInt();
        parcelA.recycle();
        return i12;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final Bundle w1(int i10, String str, String str2, String str3, Bundle bundle) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(i10);
        parcelS.writeString(str);
        parcelS.writeString(str2);
        parcelS.writeString(str3);
        int i11 = C4776j.f54114a;
        parcelS.writeInt(1);
        bundle.writeToParcel(parcelS, 0);
        Parcel parcelA = A(parcelS, 11);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) C4776j.a(parcelA);
        parcelA.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final Bundle w3(String str, String str2, String str3) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(3);
        parcelS.writeString(str);
        parcelS.writeString(str2);
        parcelS.writeString(str3);
        parcelS.writeString(null);
        Parcel parcelA = A(parcelS, 3);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) C4776j.a(parcelA);
        parcelA.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final Bundle x3(int i10, String str, String str2, Bundle bundle, Bundle bundle2) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(i10);
        parcelS.writeString(str);
        parcelS.writeString(str2);
        int i11 = C4776j.f54114a;
        parcelS.writeInt(1);
        bundle.writeToParcel(parcelS, 0);
        parcelS.writeInt(1);
        bundle2.writeToParcel(parcelS, 0);
        Parcel parcelA = A(parcelS, 901);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle3 = (Bundle) C4776j.a(parcelA);
        parcelA.recycle();
        return bundle3;
    }
}
