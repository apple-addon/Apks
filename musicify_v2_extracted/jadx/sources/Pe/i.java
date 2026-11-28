package Pe;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends Le.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ve.l f15421f;

    public i(Ve.l lVar) {
        this.f15421f = lVar;
    }

    @Override // Le.f
    public final void N0(Le.b bVar) throws RemoteException {
        Status status = bVar.f11695a;
        Ve.l lVar = this.f15421f;
        if (status == null) {
            lVar.c(new p227ke.b(new Status(8, "Got null status from location service", null, null)));
        } else if (status.f52827a == 0) {
            lVar.b(Boolean.TRUE);
        } else {
            lVar.c(O2.j.g(status));
        }
    }

    @Override // Le.f
    public final void c() {
    }
}
