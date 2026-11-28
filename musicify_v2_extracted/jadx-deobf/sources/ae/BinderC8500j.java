package ae;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: ae.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC8500j extends BinderC8494d {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C8501k f29481f;

    public BinderC8500j(C8501k c8501k) {
        this.f29481f = c8501k;
    }

    @Override // ae.BinderC8494d, ae.InterfaceC8507q
    /* JADX INFO: renamed from: S2 */
    public final void mo11016S2(Status status) throws RemoteException {
        this.f29481f.m20344a(status);
    }
}
