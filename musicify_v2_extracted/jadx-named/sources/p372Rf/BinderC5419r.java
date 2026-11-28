package p372Rf;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import p268Mf.BinderC3732l;

/* JADX INFO: renamed from: Rf.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BinderC5419r extends Binder implements IInterface {
    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i10, parcel, parcel2, i11)) {
            return true;
        }
        AbstractBinderC5427z abstractBinderC5427z = (AbstractBinderC5427z) this;
        if (i10 == 2) {
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) C5421t.m8046a(parcel);
            C5421t.m8047b(parcel);
            abstractBinderC5427z.mo5748d3(bundle);
            return true;
        }
        if (i10 == 3) {
            Parcelable.Creator creator2 = Bundle.CREATOR;
            Bundle bundle2 = (Bundle) C5421t.m8046a(parcel);
            C5421t.m8047b(parcel);
            abstractBinderC5427z.mo5749k(bundle2);
            return true;
        }
        if (i10 == 4) {
            Parcelable.Creator creator3 = Bundle.CREATOR;
            C5421t.m8047b(parcel);
            BinderC3732l binderC3732l = (BinderC3732l) abstractBinderC5427z;
            binderC3732l.f12658g.f12668e.m8030c(binderC3732l.f12657f);
            return true;
        }
        if (i10 != 5) {
            return false;
        }
        Parcelable.Creator creator4 = Bundle.CREATOR;
        C5421t.m8047b(parcel);
        BinderC3732l binderC3732l2 = (BinderC3732l) abstractBinderC5427z;
        binderC3732l2.f12658g.f12668e.m8030c(binderC3732l2.f12657f);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
