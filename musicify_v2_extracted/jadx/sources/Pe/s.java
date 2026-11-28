package Pe;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class s extends Le.p implements t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f15427f = 0;

    @Override // Le.p
    public final boolean s(Parcel parcel, int i10) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        synchronized (((Le.m) this)) {
            throw null;
        }
    }
}
