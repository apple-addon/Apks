package Pf;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements e, IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IBinder f15433f;

    public c(IBinder iBinder) {
        this.f15433f = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f15433f;
    }

    @Override // Pf.e
    public final void c3(String str, Bundle bundle, Of.h hVar) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
        parcelObtain.writeString(str);
        int i10 = b.f15432a;
        parcelObtain.writeInt(1);
        bundle.writeToParcel(parcelObtain, 0);
        parcelObtain.writeStrongBinder(hVar);
        try {
            this.f15433f.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
