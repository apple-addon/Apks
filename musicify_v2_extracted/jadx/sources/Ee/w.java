package Ee;

import C3.C0984b;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class w extends p {
    @Override // Ee.p
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) q.a(parcel, Status.CREATOR);
        PendingIntent pendingIntent = (PendingIntent) q.a(parcel, PendingIntent.CREATOR);
        q.b(parcel);
        C0984b.m(status, pendingIntent, ((k) this).f3376f);
        return true;
    }
}
