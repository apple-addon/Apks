package ne;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: ne.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20815I implements InterfaceC20850j {

    /* JADX INFO: renamed from: f */
    public final IBinder f67569f;

    public C20815I(IBinder iBinder) {
        this.f67569f = iBinder;
    }

    @Override // ne.InterfaceC20850j
    /* JADX INFO: renamed from: E1 */
    public final void mo27389E1(BinderC20825T binderC20825T, C20842f c20842f) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(binderC20825T);
            parcelObtain.writeInt(1);
            C20835b0.m27412a(c20842f, parcelObtain, 0);
            this.f67569f.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f67569f;
    }
}
