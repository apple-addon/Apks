package p283ne;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I implements InterfaceC5535j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IBinder f65913f;

    public I(IBinder iBinder) {
        this.f65913f = iBinder;
    }

    @Override // p283ne.InterfaceC5535j
    public final void E1(T t9, C5531f c5531f) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(t9);
            parcelObtain.writeInt(1);
            b0.a(c5531f, parcelObtain, 0);
            this.f65913f.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f65913f;
    }
}
