package Re;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W extends com.google.android.gms.internal.measurement.S implements U {
    public W(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // Re.U
    public final void B0(long j10, String str, String str2, String str3) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeLong(j10);
        parcelS.writeString(str);
        parcelS.writeString(str2);
        parcelS.writeString(str3);
        j1(parcelS, 10);
    }

    @Override // Re.U
    public final List<O3> C(k4 k4Var, Bundle bundle) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        com.google.android.gms.internal.measurement.U.c(parcelS, bundle);
        Parcel parcelA = A(parcelS, 24);
        ArrayList arrayListCreateTypedArrayList = parcelA.createTypedArrayList(O3.CREATOR);
        parcelA.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // Re.U
    public final void C2(G g10, k4 k4Var) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, g10);
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        j1(parcelS, 1);
    }

    @Override // Re.U
    public final List<C1926i> E0(String str, String str2, String str3) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(null);
        parcelS.writeString(str2);
        parcelS.writeString(str3);
        Parcel parcelA = A(parcelS, 17);
        ArrayList arrayListCreateTypedArrayList = parcelA.createTypedArrayList(C1926i.CREATOR);
        parcelA.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // Re.U
    public final List<i4> E3(String str, String str2, boolean z10, k4 k4Var) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        parcelS.writeString(str2);
        ClassLoader classLoader = com.google.android.gms.internal.measurement.U.f53608a;
        parcelS.writeInt(z10 ? 1 : 0);
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        Parcel parcelA = A(parcelS, 14);
        ArrayList arrayListCreateTypedArrayList = parcelA.createTypedArrayList(i4.CREATOR);
        parcelA.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // Re.U
    public final void G3(k4 k4Var, U3 u9, InterfaceC1887a0 interfaceC1887a0) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        com.google.android.gms.internal.measurement.U.c(parcelS, u9);
        com.google.android.gms.internal.measurement.U.b(parcelS, interfaceC1887a0);
        j1(parcelS, 29);
    }

    @Override // Re.U
    public final void J(k4 k4Var, C1916g c1916g) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        com.google.android.gms.internal.measurement.U.c(parcelS, c1916g);
        j1(parcelS, 30);
    }

    @Override // Re.U
    public final List<C1926i> J3(String str, String str2, k4 k4Var) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        parcelS.writeString(str2);
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        Parcel parcelA = A(parcelS, 16);
        ArrayList arrayListCreateTypedArrayList = parcelA.createTypedArrayList(C1926i.CREATOR);
        parcelA.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // Re.U
    public final void K2(k4 k4Var) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        j1(parcelS, 25);
    }

    @Override // Re.U
    public final void K3(k4 k4Var) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        j1(parcelS, 18);
    }

    @Override // Re.U
    public final C1946m L0(k4 k4Var) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        Parcel parcelA = A(parcelS, 21);
        C1946m c1946m = (C1946m) com.google.android.gms.internal.measurement.U.a(parcelA, C1946m.CREATOR);
        parcelA.recycle();
        return c1946m;
    }

    @Override // Re.U
    public final void M0(i4 i4Var, k4 k4Var) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, i4Var);
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        j1(parcelS, 2);
    }

    @Override // Re.U
    public final void Q(k4 k4Var) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        j1(parcelS, 4);
    }

    @Override // Re.U
    public final void V2(k4 k4Var) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        j1(parcelS, 6);
    }

    @Override // Re.U
    public final List<i4> b0(String str, String str2, String str3, boolean z10) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(null);
        parcelS.writeString(str2);
        parcelS.writeString(str3);
        ClassLoader classLoader = com.google.android.gms.internal.measurement.U.f53608a;
        parcelS.writeInt(z10 ? 1 : 0);
        Parcel parcelA = A(parcelS, 15);
        ArrayList arrayListCreateTypedArrayList = parcelA.createTypedArrayList(i4.CREATOR);
        parcelA.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // Re.U
    public final void k3(k4 k4Var) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        j1(parcelS, 26);
    }

    @Override // Re.U
    public final void l0(k4 k4Var) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        j1(parcelS, 27);
    }

    @Override // Re.U
    public final byte[] m3(G g10, String str) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, g10);
        parcelS.writeString(str);
        Parcel parcelA = A(parcelS, 9);
        byte[] bArrCreateByteArray = parcelA.createByteArray();
        parcelA.recycle();
        return bArrCreateByteArray;
    }

    @Override // Re.U
    public final void o2(C1926i c1926i, k4 k4Var) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, c1926i);
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        j1(parcelS, 12);
    }

    @Override // Re.U
    public final void r3(k4 k4Var) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        j1(parcelS, 20);
    }

    @Override // Re.U
    public final String x0(k4 k4Var) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        Parcel parcelA = A(parcelS, 11);
        String string = parcelA.readString();
        parcelA.recycle();
        return string;
    }

    @Override // Re.U
    public final void y1(k4 k4Var, Bundle bundle, V v9) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        com.google.android.gms.internal.measurement.U.c(parcelS, bundle);
        com.google.android.gms.internal.measurement.U.b(parcelS, v9);
        j1(parcelS, 31);
    }

    @Override // Re.U
    /* JADX INFO: renamed from: C */
    public final void mo6C(k4 k4Var, Bundle bundle) throws RemoteException {
        Parcel parcelS = s();
        com.google.android.gms.internal.measurement.U.c(parcelS, bundle);
        com.google.android.gms.internal.measurement.U.c(parcelS, k4Var);
        j1(parcelS, 19);
    }
}
