package Mf;

import Rf.B;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final B f12506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f12507i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, Ve.l lVar) {
        super(pVar, lVar);
        Objects.requireNonNull(pVar);
        this.f12507i = pVar;
        this.f12506h = new B("OnRequestIntegrityTokenCallback");
    }

    @Override // Mf.l, Rf.A
    public final void k(Bundle bundle) throws RemoteException {
        super.k(bundle);
        this.f12506h.b("onRequestExpressIntegrityToken", new Object[0]);
        a aVarE = this.f12507i.f12514d.e(bundle);
        Ve.l lVar = this.f12504f;
        if (aVarE != null) {
            lVar.c(aVarE);
            return;
        }
        bundle.getLong("request.token.sid");
        B3.b.a("UID: [", Process.myUid(), "]  PID: [", Process.myPid(), "] ").concat("IntegrityDialogWrapper");
        String string = bundle.getString(MVPDLinkQueryParameters.TOKEN);
        if (string == null) {
            throw new NullPointerException("Null token");
        }
        lVar.d(new r(string));
    }
}
