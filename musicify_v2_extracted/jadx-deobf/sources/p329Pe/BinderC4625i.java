package p329Pe;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import ke.C19921b;
import p247Le.AbstractBinderC3508e;
import p247Le.C3505b;
import p296O2.C4315j;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Pe.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC4625i extends AbstractBinderC3508e {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7202l f15612f;

    public BinderC4625i(C7202l c7202l) {
        this.f15612f = c7202l;
    }

    @Override // p247Le.InterfaceC3509f
    /* JADX INFO: renamed from: N0 */
    public final void mo5445N0(C3505b c3505b) throws RemoteException {
        Status status = c3505b.f11830a;
        C7202l c7202l = this.f15612f;
        if (status == null) {
            c7202l.m9687c(new C19921b(new Status(8, "Got null status from location service", null, null)));
        } else if (status.f54261a == 0) {
            c7202l.m9686b(Boolean.TRUE);
        } else {
            c7202l.m9687c(C4315j.m6552g(status));
        }
    }

    @Override // p247Le.InterfaceC3509f
    /* JADX INFO: renamed from: c */
    public final void mo5446c() {
    }
}
