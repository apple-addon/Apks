package p372Rf;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p268Mf.BinderC3733m;
import p268Mf.BinderC3734n;

/* JADX INFO: renamed from: Rf.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5424w implements InterfaceC5426y, IInterface {

    /* JADX INFO: renamed from: f */
    public final IBinder f18532f;

    public C5424w(IBinder iBinder) {
        this.f18532f = iBinder;
    }

    @Override // p372Rf.InterfaceC5426y
    /* JADX INFO: renamed from: C1 */
    public final void mo8050C1(Bundle bundle, BinderC3733m binderC3733m) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
        int i10 = C5421t.f18529a;
        parcelObtain.writeInt(1);
        bundle.writeToParcel(parcelObtain, 0);
        parcelObtain.writeStrongBinder(binderC3733m);
        try {
            this.f18532f.transact(3, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f18532f;
    }

    @Override // p372Rf.InterfaceC5426y
    /* JADX INFO: renamed from: c2 */
    public final void mo8051c2(Bundle bundle, BinderC3734n binderC3734n) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
        int i10 = C5421t.f18529a;
        parcelObtain.writeInt(1);
        bundle.writeToParcel(parcelObtain, 0);
        parcelObtain.writeStrongBinder(binderC3734n);
        try {
            this.f18532f.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
