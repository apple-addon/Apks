package p283ne;

import Ie.a;
import Ie.j;
import android.os.Parcel;
import android.os.RemoteException;
import p206je.A;
import p206je.C;
import p206je.E;
import p441ve.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends a implements L {
    @Override // p283ne.L
    public final C F0(A a10) throws RemoteException {
        Parcel parcelA = A();
        int i10 = j.f7628a;
        parcelA.writeInt(1);
        a10.writeToParcel(parcelA, 0);
        Parcel parcelS = s(parcelA, 6);
        C c10 = (C) j.a(parcelS, C.CREATOR);
        parcelS.recycle();
        return c10;
    }

    @Override // p283ne.L
    public final boolean h() throws RemoteException {
        Parcel parcelS = s(A(), 7);
        int i10 = j.f7628a;
        boolean z10 = parcelS.readInt() != 0;
        parcelS.recycle();
        return z10;
    }

    @Override // p283ne.L
    public final boolean h3(E e10, b bVar) throws RemoteException {
        Parcel parcelA = A();
        int i10 = j.f7628a;
        parcelA.writeInt(1);
        e10.writeToParcel(parcelA, 0);
        j.b(parcelA, bVar);
        Parcel parcelS = s(parcelA, 5);
        boolean z10 = parcelS.readInt() != 0;
        parcelS.recycle();
        return z10;
    }
}
