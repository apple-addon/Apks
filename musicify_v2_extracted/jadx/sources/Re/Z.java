package Re;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Z extends com.google.android.gms.internal.measurement.V implements InterfaceC1887a0 {
    @Override // com.google.android.gms.internal.measurement.V
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 2) {
            return false;
        }
        W3 w10 = (W3) com.google.android.gms.internal.measurement.U.a(parcel, W3.CREATOR);
        com.google.android.gms.internal.measurement.U.d(parcel);
        ((X2) this).r1(w10);
        return true;
    }
}
