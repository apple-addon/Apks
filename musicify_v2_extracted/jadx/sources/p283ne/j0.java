package p283ne;

import Ie.a;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 extends a implements k0 {
    @Override // p283ne.k0
    public final int d() throws RemoteException {
        Parcel parcelS = s(A(), 2);
        int i10 = parcelS.readInt();
        parcelS.recycle();
        return i10;
    }

    @Override // p283ne.k0
    public final p441ve.a f() throws RemoteException {
        Parcel parcelS = s(A(), 1);
        p441ve.a aVarA = p441ve.a.AbstractBinderC0855a.A(parcelS.readStrongBinder());
        parcelS.recycle();
        return aVarA;
    }
}
