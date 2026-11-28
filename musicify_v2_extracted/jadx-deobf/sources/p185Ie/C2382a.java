package p185Ie;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: Ie.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C2382a implements IInterface {

    /* JADX INFO: renamed from: f */
    public final IBinder f7695f;

    /* JADX INFO: renamed from: g */
    public final String f7696g;

    public C2382a(IBinder iBinder, String str) {
        this.f7695f = iBinder;
        this.f7696g = str;
    }

    /* JADX INFO: renamed from: A */
    public final Parcel m3750A() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f7696g);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f7695f;
    }

    /* JADX INFO: renamed from: s */
    public final Parcel m3751s(Parcel parcel, int i10) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f7695f.transact(i10, parcel, parcelObtain, 0);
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
