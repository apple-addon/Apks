package p060ce;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4352a;
import com.google.android.gms.internal.cast.C4369c0;
import p441ve.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends C4352a implements D {
    @Override // p060ce.D
    public final void E() throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(2153);
        j1(parcelS, 15);
    }

    @Override // p060ce.D
    public final int d() throws RemoteException {
        Parcel parcelA = A(s(), 17);
        int i10 = parcelA.readInt();
        parcelA.recycle();
        return i10;
    }

    @Override // p060ce.D
    public final a e() throws RemoteException {
        Parcel parcelA = A(s(), 1);
        a aVarA = a.AbstractBinderC0855a.A(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarA;
    }

    @Override // p060ce.D
    public final boolean i() throws RemoteException {
        Parcel parcelA = A(s(), 5);
        int i10 = C4369c0.f53090a;
        boolean z10 = parcelA.readInt() != 0;
        parcelA.recycle();
        return z10;
    }

    @Override // p060ce.D
    public final void i3(int i10) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(i10);
        j1(parcelS, 13);
    }

    @Override // p060ce.D
    public final boolean l() throws RemoteException {
        Parcel parcelA = A(s(), 9);
        int i10 = C4369c0.f53090a;
        boolean z10 = parcelA.readInt() != 0;
        parcelA.recycle();
        return z10;
    }

    @Override // p060ce.D
    public final void x() throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeInt(2151);
        j1(parcelS, 12);
    }

    @Override // p060ce.D
    public final int z() throws RemoteException {
        Parcel parcelA = A(s(), 18);
        int i10 = parcelA.readInt();
        parcelA.recycle();
        return i10;
    }
}
