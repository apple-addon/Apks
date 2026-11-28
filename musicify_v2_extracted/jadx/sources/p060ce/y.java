package p060ce;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4352a;
import com.google.android.gms.internal.cast.C4369c0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends C4352a implements A {
    @Override // p060ce.A
    public final int S1(int i10, int i11, Intent intent) throws RemoteException {
        Parcel parcelS = s();
        C4369c0.b(parcelS, intent);
        parcelS.writeInt(i10);
        parcelS.writeInt(i11);
        Parcel parcelA = A(parcelS, 2);
        int i12 = parcelA.readInt();
        parcelA.recycle();
        return i12;
    }

    @Override // p060ce.A
    public final void g() throws RemoteException {
        j1(s(), 4);
    }

    @Override // p060ce.A
    public final IBinder n0(Intent intent) throws RemoteException {
        Parcel parcelS = s();
        C4369c0.b(parcelS, intent);
        Parcel parcelA = A(parcelS, 3);
        IBinder strongBinder = parcelA.readStrongBinder();
        parcelA.recycle();
        return strongBinder;
    }

    @Override // p060ce.A
    public final void y3() throws RemoteException {
        j1(s(), 1);
    }
}
