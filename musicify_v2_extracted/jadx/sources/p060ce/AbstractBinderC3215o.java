package p060ce;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.E;
import com.google.android.gms.internal.cast.F;
import com.google.android.gms.internal.cast.I;
import java.util.Iterator;
import p441ve.b;

/* JADX INFO: renamed from: ce.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC3215o extends I {
    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 == 1) {
            b bVar = new b((F) this);
            parcel2.writeNoException();
            C4369c0.c(parcel2, bVar);
            return true;
        }
        if (i10 == 2) {
            F f10 = (F) this;
            F.f52896h.c("onAppEnteredForeground", new Object[0]);
            f10.f52899g = 1;
            Iterator it = f10.f52898f.iterator();
            while (it.hasNext()) {
                ((E) it.next()).a();
            }
            parcel2.writeNoException();
            return true;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(12451000);
            return true;
        }
        F f11 = (F) this;
        F.f52896h.c("onAppEnteredBackground", new Object[0]);
        f11.f52899g = 2;
        Iterator it2 = f11.f52898f.iterator();
        while (it2.hasNext()) {
            ((E) it2.next()).b();
        }
        parcel2.writeNoException();
        return true;
    }
}
