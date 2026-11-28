package ae;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p102Ee.BinderC1084p;
import p102Ee.C1085q;

/* JADX INFO: renamed from: ae.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC8506p extends BinderC1084p implements InterfaceC8507q {
    @Override // p102Ee.BinderC1084p
    /* JADX INFO: renamed from: s */
    public final boolean mo1798s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        switch (i10) {
            case 101:
                C1085q.m1800b(parcel);
                throw new UnsupportedOperationException();
            case 102:
                Status status = (Status) C1085q.m1799a(parcel, Status.CREATOR);
                C1085q.m1800b(parcel);
                mo11017Z2(status);
                break;
            case 103:
                Status status2 = (Status) C1085q.m1799a(parcel, Status.CREATOR);
                C1085q.m1800b(parcel);
                mo11016S2(status2);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
