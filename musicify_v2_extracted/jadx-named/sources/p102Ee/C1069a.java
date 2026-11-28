package p102Ee;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: Ee.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1069a implements IInterface {

    /* JADX INFO: renamed from: f */
    public final IBinder f3372f;

    /* JADX INFO: renamed from: g */
    public final String f3373g;

    public C1069a(IBinder iBinder, String str) {
        this.f3372f = iBinder;
        this.f3373g = str;
    }

    /* JADX INFO: renamed from: A */
    public final void m1789A(Parcel parcel, int i10) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f3372f.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3372f;
    }

    /* JADX INFO: renamed from: s */
    public final Parcel m1790s() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f3373g);
        return parcelObtain;
    }
}
