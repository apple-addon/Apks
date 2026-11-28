package p460we;

import Ie.a;
import Ie.j;
import android.os.Parcel;
import android.os.RemoteException;
import p441ve.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends a {
    public final p441ve.a M3(b bVar, String str, int i10, b bVar2) throws RemoteException {
        Parcel parcelA = A();
        j.b(parcelA, bVar);
        parcelA.writeString(str);
        parcelA.writeInt(i10);
        j.b(parcelA, bVar2);
        Parcel parcelS = s(parcelA, 3);
        p441ve.a aVarA = p441ve.a.AbstractBinderC0855a.A(parcelS.readStrongBinder());
        parcelS.recycle();
        return aVarA;
    }

    public final p441ve.a j1(b bVar, String str, int i10, b bVar2) throws RemoteException {
        Parcel parcelA = A();
        j.b(parcelA, bVar);
        parcelA.writeString(str);
        parcelA.writeInt(i10);
        j.b(parcelA, bVar2);
        Parcel parcelS = s(parcelA, 2);
        p441ve.a aVarA = p441ve.a.AbstractBinderC0855a.A(parcelS.readStrongBinder());
        parcelS.recycle();
        return aVarA;
    }
}
