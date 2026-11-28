package p371Re;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C17055S;
import com.google.android.gms.internal.measurement.C17069U;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Re.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5222W extends C17055S implements InterfaceC5212U {
    public C5222W(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: B0 */
    public final void mo7607B0(long j10, String str, String str2, String str3) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeLong(j10);
        parcelM21268s.writeString(str);
        parcelM21268s.writeString(str2);
        parcelM21268s.writeString(str3);
        m21267j1(parcelM21268s, 10);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: C */
    public final List<C5187O3> mo7608C(C5307k4 c5307k4, Bundle bundle) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5307k4);
        C17069U.m21330c(parcelM21268s, bundle);
        Parcel parcelM21265A = m21265A(parcelM21268s, 24);
        ArrayList arrayListCreateTypedArrayList = parcelM21265A.createTypedArrayList(C5187O3.CREATOR);
        parcelM21265A.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: C2 */
    public final void mo7610C2(C5143G c5143g, C5307k4 c5307k4) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5143g);
        C17069U.m21330c(parcelM21268s, c5307k4);
        m21267j1(parcelM21268s, 1);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: E0 */
    public final List<C5290i> mo7611E0(String str, String str2, String str3) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeString(null);
        parcelM21268s.writeString(str2);
        parcelM21268s.writeString(str3);
        Parcel parcelM21265A = m21265A(parcelM21268s, 17);
        ArrayList arrayListCreateTypedArrayList = parcelM21265A.createTypedArrayList(C5290i.CREATOR);
        parcelM21265A.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: E3 */
    public final List<C5295i4> mo7612E3(String str, String str2, boolean z10, C5307k4 c5307k4) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeString(str);
        parcelM21268s.writeString(str2);
        ClassLoader classLoader = C17069U.f55051a;
        parcelM21268s.writeInt(z10 ? 1 : 0);
        C17069U.m21330c(parcelM21268s, c5307k4);
        Parcel parcelM21265A = m21265A(parcelM21268s, 14);
        ArrayList arrayListCreateTypedArrayList = parcelM21265A.createTypedArrayList(C5295i4.CREATOR);
        parcelM21265A.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: G3 */
    public final void mo7613G3(C5307k4 c5307k4, C5216U3 c5216u3, InterfaceC5243a0 interfaceC5243a0) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5307k4);
        C17069U.m21330c(parcelM21268s, c5216u3);
        C17069U.m21329b(parcelM21268s, interfaceC5243a0);
        m21267j1(parcelM21268s, 29);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: J */
    public final void mo7614J(C5307k4 c5307k4, C5278g c5278g) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5307k4);
        C17069U.m21330c(parcelM21268s, c5278g);
        m21267j1(parcelM21268s, 30);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: J3 */
    public final List<C5290i> mo7615J3(String str, String str2, C5307k4 c5307k4) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeString(str);
        parcelM21268s.writeString(str2);
        C17069U.m21330c(parcelM21268s, c5307k4);
        Parcel parcelM21265A = m21265A(parcelM21268s, 16);
        ArrayList arrayListCreateTypedArrayList = parcelM21265A.createTypedArrayList(C5290i.CREATOR);
        parcelM21265A.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: K2 */
    public final void mo7616K2(C5307k4 c5307k4) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5307k4);
        m21267j1(parcelM21268s, 25);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: K3 */
    public final void mo7617K3(C5307k4 c5307k4) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5307k4);
        m21267j1(parcelM21268s, 18);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: L0 */
    public final C5314m mo7618L0(C5307k4 c5307k4) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5307k4);
        Parcel parcelM21265A = m21265A(parcelM21268s, 21);
        C5314m c5314m = (C5314m) C17069U.m21328a(parcelM21265A, C5314m.CREATOR);
        parcelM21265A.recycle();
        return c5314m;
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: M0 */
    public final void mo7619M0(C5295i4 c5295i4, C5307k4 c5307k4) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5295i4);
        C17069U.m21330c(parcelM21268s, c5307k4);
        m21267j1(parcelM21268s, 2);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: Q */
    public final void mo7620Q(C5307k4 c5307k4) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5307k4);
        m21267j1(parcelM21268s, 4);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: V2 */
    public final void mo7621V2(C5307k4 c5307k4) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5307k4);
        m21267j1(parcelM21268s, 6);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: b0 */
    public final List<C5295i4> mo7622b0(String str, String str2, String str3, boolean z10) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeString(null);
        parcelM21268s.writeString(str2);
        parcelM21268s.writeString(str3);
        ClassLoader classLoader = C17069U.f55051a;
        parcelM21268s.writeInt(z10 ? 1 : 0);
        Parcel parcelM21265A = m21265A(parcelM21268s, 15);
        ArrayList arrayListCreateTypedArrayList = parcelM21265A.createTypedArrayList(C5295i4.CREATOR);
        parcelM21265A.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: k3 */
    public final void mo7623k3(C5307k4 c5307k4) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5307k4);
        m21267j1(parcelM21268s, 26);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: l0 */
    public final void mo7624l0(C5307k4 c5307k4) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5307k4);
        m21267j1(parcelM21268s, 27);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: m3 */
    public final byte[] mo7625m3(C5143G c5143g, String str) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5143g);
        parcelM21268s.writeString(str);
        Parcel parcelM21265A = m21265A(parcelM21268s, 9);
        byte[] bArrCreateByteArray = parcelM21265A.createByteArray();
        parcelM21265A.recycle();
        return bArrCreateByteArray;
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: o2 */
    public final void mo7626o2(C5290i c5290i, C5307k4 c5307k4) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5290i);
        C17069U.m21330c(parcelM21268s, c5307k4);
        m21267j1(parcelM21268s, 12);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: r3 */
    public final void mo7627r3(C5307k4 c5307k4) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5307k4);
        m21267j1(parcelM21268s, 20);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: x0 */
    public final String mo7628x0(C5307k4 c5307k4) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5307k4);
        Parcel parcelM21265A = m21265A(parcelM21268s, 11);
        String string = parcelM21265A.readString();
        parcelM21265A.recycle();
        return string;
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: y1 */
    public final void mo7629y1(C5307k4 c5307k4, Bundle bundle, InterfaceC5217V interfaceC5217V) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, c5307k4);
        C17069U.m21330c(parcelM21268s, bundle);
        C17069U.m21329b(parcelM21268s, interfaceC5217V);
        m21267j1(parcelM21268s, 31);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: C */
    public final void mo7609C(C5307k4 c5307k4, Bundle bundle) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        C17069U.m21330c(parcelM21268s, bundle);
        C17069U.m21330c(parcelM21268s, c5307k4);
        m21267j1(parcelM21268s, 19);
    }
}
