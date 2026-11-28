package p060ce;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.I;
import p441ve.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class H extends I {
    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        switch (i10) {
            case 1:
                b bVar = new b(((J) this).f37203f);
                parcel2.writeNoException();
                C4369c0.c(parcel2, bVar);
                return true;
            case 2:
                Bundle bundle = (Bundle) C4369c0.a(parcel, Bundle.CREATOR);
                C4369c0.d(parcel);
                ((J) this).f37203f.g(bundle);
                parcel2.writeNoException();
                return true;
            case 3:
                Bundle bundle2 = (Bundle) C4369c0.a(parcel, Bundle.CREATOR);
                C4369c0.d(parcel);
                ((J) this).f37203f.f(bundle2);
                parcel2.writeNoException();
                return true;
            case 4:
                int i11 = C4369c0.f53090a;
                boolean z10 = parcel.readInt() != 0;
                C4369c0.d(parcel);
                ((J) this).f37203f.a(z10);
                parcel2.writeNoException();
                return true;
            case 5:
                long jB = ((J) this).f37203f.b();
                parcel2.writeNoException();
                parcel2.writeLong(jB);
                return true;
            case 6:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 7:
                Bundle bundle3 = (Bundle) C4369c0.a(parcel, Bundle.CREATOR);
                C4369c0.d(parcel);
                ((J) this).f37203f.e(bundle3);
                parcel2.writeNoException();
                return true;
            case 8:
                Bundle bundle4 = (Bundle) C4369c0.a(parcel, Bundle.CREATOR);
                C4369c0.d(parcel);
                ((J) this).f37203f.d(bundle4);
                parcel2.writeNoException();
                return true;
            case 9:
                Bundle bundle5 = (Bundle) C4369c0.a(parcel, Bundle.CREATOR);
                C4369c0.d(parcel);
                ((J) this).f37203f.h(bundle5);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
