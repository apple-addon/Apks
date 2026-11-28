package p060ce;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4352a;
import com.google.android.gms.internal.cast.C4369c0;
import p441ve.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends C4352a implements F {
    @Override // p060ce.F
    public final void T0(K k10) throws RemoteException {
        Parcel parcelS = s();
        C4369c0.c(parcelS, k10);
        j1(parcelS, 2);
    }

    @Override // p060ce.F
    public final a d() throws RemoteException {
        Parcel parcelA = A(s(), 1);
        a aVarA = a.AbstractBinderC0855a.A(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarA;
    }

    @Override // p060ce.F
    public final void g1(K k10) throws RemoteException {
        Parcel parcelS = s();
        C4369c0.c(parcelS, k10);
        j1(parcelS, 3);
    }

    @Override // p060ce.F
    public final a n() throws RemoteException {
        Parcel parcelA = A(s(), 7);
        a aVarA = a.AbstractBinderC0855a.A(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarA;
    }

    @Override // p060ce.F
    public final void u3(boolean z10) throws RemoteException {
        Parcel parcelS = s();
        int i10 = C4369c0.f53090a;
        parcelS.writeInt(1);
        parcelS.writeInt(z10 ? 1 : 0);
        j1(parcelS, 6);
    }
}
