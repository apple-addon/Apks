package ae;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: ae.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC8498h extends BinderC8494d {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C8499i f29480f;

    public BinderC8498h(C8499i c8499i) {
        this.f29480f = c8499i;
    }

    @Override // ae.BinderC8494d, ae.InterfaceC8507q
    /* JADX INFO: renamed from: Z2 */
    public final void mo11017Z2(Status status) throws RemoteException {
        this.f29480f.m20344a(status);
    }
}
