package p102Ee;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p047C3.C0514b;

/* JADX INFO: renamed from: Ee.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC1092x extends BinderC1084p {
    @Override // p102Ee.BinderC1084p
    /* JADX INFO: renamed from: s */
    public final boolean mo1798s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) C1085q.m1799a(parcel, Status.CREATOR);
        PendingIntent pendingIntent = (PendingIntent) C1085q.m1799a(parcel, PendingIntent.CREATOR);
        C1085q.m1800b(parcel);
        C0514b.m954m(status, pendingIntent, ((BinderC1078j) this).f3382f);
        return true;
    }
}
