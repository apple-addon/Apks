package p016ae;

import Ee.q;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p extends Ee.p implements q {
    @Override // Ee.p
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        switch (i10) {
            case 101:
                q.b(parcel);
                throw new UnsupportedOperationException();
            case 102:
                Status status = (Status) q.a(parcel, Status.CREATOR);
                q.b(parcel);
                Z2(status);
                break;
            case 103:
                Status status2 = (Status) q.a(parcel, Status.CREATOR);
                q.b(parcel);
                S2(status2);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
