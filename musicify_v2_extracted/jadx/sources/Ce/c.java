package Ce;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends a implements e {
    @Override // Ce.e
    public final String c() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        Parcel parcelS = s(parcelObtain, 1);
        String string = parcelS.readString();
        parcelS.recycle();
        return string;
    }

    @Override // Ce.e
    public final boolean d() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        int i10 = b.f2132a;
        parcelObtain.writeInt(1);
        Parcel parcelS = s(parcelObtain, 2);
        boolean z10 = parcelS.readInt() != 0;
        parcelS.recycle();
        return z10;
    }
}
