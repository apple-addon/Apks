package Mf;

import Rf.B;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final B f12508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f12509i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, Ve.l lVar) {
        super(pVar, lVar);
        Objects.requireNonNull(pVar);
        this.f12509i = pVar;
        this.f12508h = new B("OnWarmUpIntegrityTokenCallback");
    }

    @Override // Mf.l, Rf.A
    public final void d3(Bundle bundle) throws RemoteException {
        super.d3(bundle);
        this.f12508h.b("onWarmUpExpressIntegrityToken", new Object[0]);
        a aVarE = this.f12509i.f12514d.e(bundle);
        Ve.l lVar = this.f12504f;
        if (aVarE != null) {
            lVar.c(aVarE);
        } else {
            lVar.d(Long.valueOf(bundle.getLong("warm.up.sid")));
        }
    }
}
