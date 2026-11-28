package p283ne;

import Ie.i;
import Ie.j;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l0 extends i {
    @Override // Ie.i
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 == 1) {
            int i11 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) j.a(parcel, Bundle.CREATOR);
            j.c(parcel);
            T t9 = (T) this;
            C5538m.i(t9.f65924f, "onPostInitComplete can be called only once per call to getRemoteService");
            t9.f65924f.E(i11, strongBinder, bundle, t9.f65925g);
            t9.f65924f = null;
        } else if (i10 == 2) {
            parcel.readInt();
            j.c(parcel);
            new Exception();
        } else {
            if (i10 != 3) {
                return false;
            }
            int i12 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            Y y10 = (Y) j.a(parcel, Y.CREATOR);
            j.c(parcel);
            T t10 = (T) this;
            AbstractC5527b abstractC5527b = t10.f65924f;
            C5538m.i(abstractC5527b, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            C5538m.h(y10);
            abstractC5527b.f65947Z = y10;
            if (abstractC5527b.F()) {
                C5530e c5530e = y10.f65934d;
                C5539n c5539nA = C5539n.a();
                C5540o c5540o = c5530e == null ? null : c5530e.f65986a;
                synchronized (c5539nA) {
                    try {
                        if (c5540o == null) {
                            c5540o = C5539n.f66035c;
                        } else {
                            C5540o c5540o2 = c5539nA.f66036a;
                            if (c5540o2 == null || c5540o2.f66037a < c5540o.f66037a) {
                            }
                        }
                        c5539nA.f66036a = c5540o;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            Bundle bundle2 = y10.f65931a;
            C5538m.i(t10.f65924f, "onPostInitComplete can be called only once per call to getRemoteService");
            t10.f65924f.E(i12, strongBinder2, bundle2, t10.f65925g);
            t10.f65924f = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
