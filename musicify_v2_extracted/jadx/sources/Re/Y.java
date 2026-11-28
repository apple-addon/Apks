package Re;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Y extends com.google.android.gms.internal.measurement.V implements V {
    @Override // com.google.android.gms.internal.measurement.V
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 2) {
            return false;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(O3.CREATOR);
        com.google.android.gms.internal.measurement.U.d(parcel);
        ((V2) this).H2(arrayListCreateTypedArrayList);
        return true;
    }
}
