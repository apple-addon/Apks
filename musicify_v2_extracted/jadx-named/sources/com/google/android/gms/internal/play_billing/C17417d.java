package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.android.billingclient.api.BinderC10479g;
import p868s6.BinderC23035E;
import p868s6.BinderC23036F;
import p868s6.BinderC23051V;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17417d extends C17437h implements InterfaceC17427f {
    @Override // com.google.android.gms.internal.play_billing.InterfaceC17427f
    /* JADX INFO: renamed from: A3 */
    public final void mo22035A3(Bundle bundle, BinderC23051V binderC23051V) throws RemoteException {
        Parcel parcelM22066s = m22066s();
        int i10 = C17447j.f55559a;
        parcelM22066s.writeInt(1);
        bundle.writeToParcel(parcelM22066s, 0);
        parcelM22066s.writeStrongBinder(binderC23051V);
        m22064M3(parcelM22066s, 2001);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17427f
    /* JADX INFO: renamed from: G0 */
    public final void mo22036G0(String str, Bundle bundle, BinderC23035E binderC23035E) throws RemoteException {
        Parcel parcelM22066s = m22066s();
        parcelM22066s.writeInt(25);
        parcelM22066s.writeString(str);
        int i10 = C17447j.f55559a;
        parcelM22066s.writeInt(1);
        bundle.writeToParcel(parcelM22066s, 0);
        parcelM22066s.writeStrongBinder(binderC23035E);
        m22064M3(parcelM22066s, 2101);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17427f
    /* JADX INFO: renamed from: K0 */
    public final int mo22037K0(int i10, String str, String str2) throws RemoteException {
        Parcel parcelM22066s = m22066s();
        parcelM22066s.writeInt(i10);
        parcelM22066s.writeString(str);
        parcelM22066s.writeString(str2);
        Parcel parcelM22063A = m22063A(parcelM22066s, 1);
        int i11 = parcelM22063A.readInt();
        parcelM22063A.recycle();
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17427f
    /* JADX INFO: renamed from: P */
    public final Bundle mo22038P(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelM22066s = m22066s();
        parcelM22066s.writeInt(9);
        parcelM22066s.writeString(str);
        parcelM22066s.writeString(str2);
        int i10 = C17447j.f55559a;
        parcelM22066s.writeInt(1);
        bundle.writeToParcel(parcelM22066s, 0);
        Parcel parcelM22063A = m22063A(parcelM22066s, 902);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) C17447j.m22083a(parcelM22063A);
        parcelM22063A.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17427f
    /* JADX INFO: renamed from: T1 */
    public final void mo22039T1(String str, Bundle bundle, BinderC10479g binderC10479g) throws RemoteException {
        Parcel parcelM22066s = m22066s();
        parcelM22066s.writeInt(18);
        parcelM22066s.writeString(str);
        int i10 = C17447j.f55559a;
        parcelM22066s.writeInt(1);
        bundle.writeToParcel(parcelM22066s, 0);
        parcelM22066s.writeStrongBinder(binderC10479g);
        m22065j1(parcelM22066s, 1301);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17427f
    /* JADX INFO: renamed from: Y1 */
    public final Bundle mo22040Y1(int i10, String str, String str2, String str3, Bundle bundle) throws RemoteException {
        Parcel parcelM22066s = m22066s();
        parcelM22066s.writeInt(i10);
        parcelM22066s.writeString(str);
        parcelM22066s.writeString(str2);
        parcelM22066s.writeString(str3);
        parcelM22066s.writeString(null);
        int i11 = C17447j.f55559a;
        parcelM22066s.writeInt(1);
        bundle.writeToParcel(parcelM22066s, 0);
        Parcel parcelM22063A = m22063A(parcelM22066s, 8);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) C17447j.m22083a(parcelM22063A);
        parcelM22063A.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17427f
    /* JADX INFO: renamed from: d2 */
    public final void mo22041d2(String str, Bundle bundle, BinderC23036F binderC23036F) throws RemoteException {
        Parcel parcelM22066s = m22066s();
        parcelM22066s.writeInt(12);
        parcelM22066s.writeString(str);
        int i10 = C17447j.f55559a;
        parcelM22066s.writeInt(1);
        bundle.writeToParcel(parcelM22066s, 0);
        parcelM22066s.writeStrongBinder(binderC23036F);
        m22065j1(parcelM22066s, 1201);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17427f
    /* JADX INFO: renamed from: e2 */
    public final Bundle mo22042e2(String str, String str2, String str3) throws RemoteException {
        Parcel parcelM22066s = m22066s();
        parcelM22066s.writeInt(3);
        parcelM22066s.writeString(str);
        parcelM22066s.writeString(str2);
        parcelM22066s.writeString(str3);
        Parcel parcelM22063A = m22063A(parcelM22066s, 4);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) C17447j.m22083a(parcelM22063A);
        parcelM22063A.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17427f
    /* JADX INFO: renamed from: k0 */
    public final int mo22043k0(int i10, Bundle bundle, String str, String str2) throws RemoteException {
        Parcel parcelM22066s = m22066s();
        parcelM22066s.writeInt(i10);
        parcelM22066s.writeString(str);
        parcelM22066s.writeString(str2);
        int i11 = C17447j.f55559a;
        parcelM22066s.writeInt(1);
        bundle.writeToParcel(parcelM22066s, 0);
        Parcel parcelM22063A = m22063A(parcelM22066s, 10);
        int i12 = parcelM22063A.readInt();
        parcelM22063A.recycle();
        return i12;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17427f
    /* JADX INFO: renamed from: w1 */
    public final Bundle mo22044w1(int i10, String str, String str2, String str3, Bundle bundle) throws RemoteException {
        Parcel parcelM22066s = m22066s();
        parcelM22066s.writeInt(i10);
        parcelM22066s.writeString(str);
        parcelM22066s.writeString(str2);
        parcelM22066s.writeString(str3);
        int i11 = C17447j.f55559a;
        parcelM22066s.writeInt(1);
        bundle.writeToParcel(parcelM22066s, 0);
        Parcel parcelM22063A = m22063A(parcelM22066s, 11);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) C17447j.m22083a(parcelM22063A);
        parcelM22063A.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17427f
    /* JADX INFO: renamed from: w3 */
    public final Bundle mo22045w3(String str, String str2, String str3) throws RemoteException {
        Parcel parcelM22066s = m22066s();
        parcelM22066s.writeInt(3);
        parcelM22066s.writeString(str);
        parcelM22066s.writeString(str2);
        parcelM22066s.writeString(str3);
        parcelM22066s.writeString(null);
        Parcel parcelM22063A = m22063A(parcelM22066s, 3);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) C17447j.m22083a(parcelM22063A);
        parcelM22063A.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17427f
    /* JADX INFO: renamed from: x3 */
    public final Bundle mo22046x3(int i10, String str, String str2, Bundle bundle, Bundle bundle2) throws RemoteException {
        Parcel parcelM22066s = m22066s();
        parcelM22066s.writeInt(i10);
        parcelM22066s.writeString(str);
        parcelM22066s.writeString(str2);
        int i11 = C17447j.f55559a;
        parcelM22066s.writeInt(1);
        bundle.writeToParcel(parcelM22066s, 0);
        parcelM22066s.writeInt(1);
        bundle2.writeToParcel(parcelM22066s, 0);
        Parcel parcelM22063A = m22063A(parcelM22066s, 901);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle3 = (Bundle) C17447j.m22083a(parcelM22063A);
        parcelM22063A.recycle();
        return bundle3;
    }
}
