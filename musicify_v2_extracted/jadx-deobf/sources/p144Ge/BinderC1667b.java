package p144Ge;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p412Te.AbstractBinderC6451e;
import p412Te.C6457k;
import p750le.BinderC20341O;
import p750le.RunnableC20340N;

/* JADX INFO: renamed from: Ge.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BinderC1667b extends Binder implements IInterface {
    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i10, parcel, parcel2, i11)) {
            return true;
        }
        AbstractBinderC6451e abstractBinderC6451e = (AbstractBinderC6451e) this;
        switch (i10) {
            case 3:
                C1668c.m2799b(parcel);
                break;
            case 4:
                C1668c.m2799b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                C1668c.m2799b(parcel);
                break;
            case 7:
                C1668c.m2799b(parcel);
                break;
            case 8:
                C6457k c6457k = (C6457k) C1668c.m2798a(parcel, C6457k.CREATOR);
                C1668c.m2799b(parcel);
                BinderC20341O binderC20341O = (BinderC20341O) abstractBinderC6451e;
                binderC20341O.f66010g.post(new RunnableC20340N(binderC20341O, c6457k));
                break;
            case 9:
                C1668c.m2799b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
