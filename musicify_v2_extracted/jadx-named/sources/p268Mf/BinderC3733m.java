package p268Mf;

import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import java.util.Objects;
import p025B3.C0230b;
import p372Rf.C5396B;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Mf.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC3733m extends BinderC3732l {

    /* JADX INFO: renamed from: h */
    public final C5396B f12659h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C3736p f12660i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC3733m(C3736p c3736p, C7202l c7202l) {
        super(c3736p, c7202l);
        Objects.requireNonNull(c3736p);
        this.f12660i = c3736p;
        this.f12659h = new C5396B("OnRequestIntegrityTokenCallback");
    }

    @Override // p268Mf.BinderC3732l, p372Rf.InterfaceC5395A
    /* JADX INFO: renamed from: k */
    public final void mo5749k(Bundle bundle) throws RemoteException {
        super.mo5749k(bundle);
        this.f12659h.m8026b("onRequestExpressIntegrityToken", new Object[0]);
        C3721a c3721aM5187e = this.f12660i.f12667d.m5187e(bundle);
        C7202l c7202l = this.f12657f;
        if (c3721aM5187e != null) {
            c7202l.m9687c(c3721aM5187e);
            return;
        }
        bundle.getLong("request.token.sid");
        C0230b.m479a("UID: [", Process.myUid(), "]  PID: [", Process.myPid(), "] ").concat("IntegrityDialogWrapper");
        String string = bundle.getString(MVPDLinkQueryParameters.TOKEN);
        if (string == null) {
            throw new NullPointerException("Null token");
        }
        c7202l.m9688d(new C3738r(string));
    }
}
