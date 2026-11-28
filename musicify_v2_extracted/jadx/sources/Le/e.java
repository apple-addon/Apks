package Le;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends p implements f {
    public e() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // Le.p
    public final boolean s(Parcel parcel, int i10) throws RemoteException {
        if (i10 == 1) {
            N0((b) u.a(parcel, b.CREATOR));
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        c();
        return true;
    }
}
