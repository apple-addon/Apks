package p268Mf;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;
import p372Rf.C5396B;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Mf.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC3734n extends BinderC3732l {

    /* JADX INFO: renamed from: h */
    public final C5396B f12661h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C3736p f12662i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC3734n(C3736p c3736p, C7202l c7202l) {
        super(c3736p, c7202l);
        Objects.requireNonNull(c3736p);
        this.f12662i = c3736p;
        this.f12661h = new C5396B("OnWarmUpIntegrityTokenCallback");
    }

    @Override // p268Mf.BinderC3732l, p372Rf.InterfaceC5395A
    /* JADX INFO: renamed from: d3 */
    public final void mo5748d3(Bundle bundle) throws RemoteException {
        super.mo5748d3(bundle);
        this.f12661h.m8026b("onWarmUpExpressIntegrityToken", new Object[0]);
        C3721a c3721aM5187e = this.f12662i.f12667d.m5187e(bundle);
        C7202l c7202l = this.f12657f;
        if (c3721aM5187e != null) {
            c7202l.m9687c(c3721aM5187e);
        } else {
            c7202l.m9688d(Long.valueOf(bundle.getLong("warm.up.sid")));
        }
    }
}
