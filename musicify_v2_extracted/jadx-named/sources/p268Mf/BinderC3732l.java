package p268Mf;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;
import p372Rf.AbstractBinderC5427z;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Mf.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BinderC3732l extends AbstractBinderC5427z {

    /* JADX INFO: renamed from: f */
    public final C7202l f12657f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C3736p f12658g;

    public BinderC3732l(C3736p c3736p, C7202l c7202l) {
        Objects.requireNonNull(c3736p);
        this.f12658g = c3736p;
        attachInterface(this, "com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.f12657f = c7202l;
    }

    @Override // p372Rf.InterfaceC5395A
    /* JADX INFO: renamed from: d3 */
    public void mo5748d3(Bundle bundle) throws RemoteException {
        this.f12658g.f12668e.m8030c(this.f12657f);
    }

    @Override // p372Rf.InterfaceC5395A
    /* JADX INFO: renamed from: k */
    public void mo5749k(Bundle bundle) throws RemoteException {
        this.f12658g.f12668e.m8030c(this.f12657f);
    }
}
