package p058Ce;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: Ce.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C0624a implements IInterface {

    /* JADX INFO: renamed from: f */
    public final IBinder f2128f;

    public C0624a(IBinder iBinder) {
        this.f2128f = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f2128f;
    }

    /* JADX INFO: renamed from: s */
    public final Parcel m1187s(Parcel parcel, int i10) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f2128f.transact(i10, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th2) {
            parcel.recycle();
            throw th2;
        }
    }
}
