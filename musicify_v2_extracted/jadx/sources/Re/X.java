package Re;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X extends com.google.android.gms.internal.measurement.S implements V {
    @Override // Re.V
    public final void H2(List<O3> list) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeTypedList(list);
        M3(parcelS);
    }
}
