package p330Pf;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p309Of.BinderC4500h;

/* JADX INFO: renamed from: Pf.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4645c implements InterfaceC4647e, IInterface {

    /* JADX INFO: renamed from: f */
    public final IBinder f15624f;

    public C4645c(IBinder iBinder) {
        this.f15624f = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f15624f;
    }

    @Override // p330Pf.InterfaceC4647e
    /* JADX INFO: renamed from: c3 */
    public final void mo6912c3(String str, Bundle bundle, BinderC4500h binderC4500h) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
        parcelObtain.writeString(str);
        int i10 = C4644b.f15623a;
        parcelObtain.writeInt(1);
        bundle.writeToParcel(parcelObtain, 0);
        parcelObtain.writeStrongBinder(binderC4500h);
        try {
            this.f15624f.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
