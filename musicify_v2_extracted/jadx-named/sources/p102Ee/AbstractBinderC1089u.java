package p102Ee;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p047C3.C0514b;
import p490Xd.C7809b;

/* JADX INFO: renamed from: Ee.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC1089u extends BinderC1084p {
    @Override // p102Ee.BinderC1084p
    /* JADX INFO: renamed from: s */
    public final boolean mo1798s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) C1085q.m1799a(parcel, Status.CREATOR);
        C7809b c7809b = (C7809b) C1085q.m1799a(parcel, C7809b.CREATOR);
        C1085q.m1800b(parcel);
        C0514b.m954m(status, c7809b, ((BinderC1077i) this).f3381f);
        return true;
    }
}
