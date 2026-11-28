package Ee;

import C3.C0984b;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class u extends p {
    @Override // Ee.p
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) q.a(parcel, Status.CREATOR);
        Xd.b bVar = (Xd.b) q.a(parcel, Xd.b.CREATOR);
        q.b(parcel);
        C0984b.m(status, bVar, ((i) this).f3374f);
        return true;
    }
}
