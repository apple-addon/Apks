package p509z3;

import Uf.E;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: renamed from: z3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC7046i extends Binder {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final E<Bundle> f86752f;

    public BinderC7046i(List<Bundle> list) {
        this.f86752f = E.y(list);
    }

    public static E<Bundle> a(IBinder iBinder) {
        int i10;
        if (iBinder instanceof BinderC7046i) {
            return ((BinderC7046i) iBinder).f86752f;
        }
        E.b bVar = E.f22670b;
        E.a aVar = new E.a();
        int i11 = 1;
        int i12 = 0;
        while (i11 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i12);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i10 = parcelObtain2.readInt();
                        if (i10 == 1) {
                            Bundle bundle = parcelObtain2.readBundle();
                            bundle.getClass();
                            aVar.c(bundle);
                            i12++;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i11 = i10;
                } catch (RemoteException e10) {
                    throw new RuntimeException(e10);
                }
            } catch (Throwable th2) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th2;
            }
        }
        return aVar.g();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 != 1) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        if (parcel2 == null) {
            return false;
        }
        E<Bundle> e10 = this.f86752f;
        int size = e10.size();
        int i12 = parcel.readInt();
        while (i12 < size && parcel2.dataSize() < C7048k.f86764a) {
            parcel2.writeInt(1);
            parcel2.writeBundle(e10.get(i12));
            i12++;
        }
        parcel2.writeInt(i12 < size ? 2 : 0);
        return true;
    }
}
