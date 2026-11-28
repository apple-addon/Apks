package p987z3;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import p434Uf.AbstractC6765E;

/* JADX INFO: renamed from: z3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC25730i extends Binder {

    /* JADX INFO: renamed from: f */
    public final AbstractC6765E<Bundle> f88681f;

    public BinderC25730i(List<Bundle> list) {
        this.f88681f = AbstractC6765E.m9125y(list);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC6765E<Bundle> m32136a(IBinder iBinder) {
        int i10;
        if (iBinder instanceof BinderC25730i) {
            return ((BinderC25730i) iBinder).f88681f;
        }
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        AbstractC6765E.a aVar = new AbstractC6765E.a();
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
                            aVar.m9111c(bundle);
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
        return aVar.m9128g();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 != 1) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        if (parcel2 == null) {
            return false;
        }
        AbstractC6765E<Bundle> abstractC6765E = this.f88681f;
        int size = abstractC6765E.size();
        int i12 = parcel.readInt();
        while (i12 < size && parcel2.dataSize() < C25732k.f88693a) {
            parcel2.writeInt(1);
            parcel2.writeBundle(abstractC6765E.get(i12));
            i12++;
        }
        parcel2.writeInt(i12 < size ? 2 : 0);
        return true;
    }
}
