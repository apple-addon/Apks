package p102Ee;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p047C3.C0514b;
import p490Xd.C7813f;

/* JADX INFO: renamed from: Ee.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC1093y extends BinderC1084p {
    @Override // p102Ee.BinderC1084p
    /* JADX INFO: renamed from: s */
    public final boolean mo1798s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) C1085q.m1799a(parcel, Status.CREATOR);
        C7813f c7813f = (C7813f) C1085q.m1799a(parcel, C7813f.CREATOR);
        C1085q.m1800b(parcel);
        C0514b.m954m(status, c7813f, ((BinderC1071c) this).f3374f);
        return true;
    }
}
