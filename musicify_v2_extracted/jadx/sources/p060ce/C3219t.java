package p060ce;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4352a;
import com.google.android.gms.internal.cast.C4369c0;
import p038be.C3115d;
import p206je.C5155b;

/* JADX INFO: renamed from: ce.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3219t extends C4352a implements InterfaceC3221v {
    @Override // p060ce.InterfaceC3221v
    public final void G1(C5155b c5155b) throws RemoteException {
        Parcel parcelS = s();
        C4369c0.b(parcelS, c5155b);
        j1(parcelS, 3);
    }

    @Override // p060ce.InterfaceC3221v
    public final void h1(C3115d c3115d, String str, String str2, boolean z10) throws RemoteException {
        Parcel parcelS = s();
        C4369c0.b(parcelS, c3115d);
        parcelS.writeString(str);
        parcelS.writeString(str2);
        parcelS.writeInt(z10 ? 1 : 0);
        j1(parcelS, 4);
    }

    @Override // p060ce.InterfaceC3221v
    public final void m(int i10) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(i10);
        j1(parcelS, 2);
    }

    @Override // p060ce.InterfaceC3221v
    public final void o3() throws RemoteException {
        Parcel parcelS = s();
        int i10 = C4369c0.f53090a;
        parcelS.writeInt(0);
        j1(parcelS, 1);
    }

    @Override // p060ce.InterfaceC3221v
    public final void q(int i10) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(i10);
        j1(parcelS, 5);
    }

    @Override // p060ce.InterfaceC3221v
    public final void s2(boolean z10) throws RemoteException {
        Parcel parcelS = s();
        int i10 = C4369c0.f53090a;
        parcelS.writeInt(z10 ? 1 : 0);
        parcelS.writeInt(0);
        j1(parcelS, 6);
    }
}
