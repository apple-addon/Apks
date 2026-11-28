package p750le;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: le.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC20350Y {

    /* JADX INFO: renamed from: a */
    public final int f66024a;

    public AbstractC20350Y(int i10) {
        this.f66024a = i10;
    }

    /* JADX INFO: renamed from: e */
    public static Status m26814e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo26809a(Status status);

    /* JADX INFO: renamed from: b */
    public abstract void mo26810b(RuntimeException runtimeException);

    /* JADX INFO: renamed from: c */
    public abstract void mo26813c(C20378r c20378r, boolean z10);

    /* JADX INFO: renamed from: d */
    public abstract void mo26811d(C20385y c20385y) throws DeadObjectException;
}
