package Mf;

import Rf.z;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class l extends z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ve.l f12504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f12505g;

    public l(p pVar, Ve.l lVar) {
        Objects.requireNonNull(pVar);
        this.f12505g = pVar;
        attachInterface(this, "com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.f12504f = lVar;
    }

    @Override // Rf.A
    public void d3(Bundle bundle) throws RemoteException {
        this.f12505g.f12515e.c(this.f12504f);
    }

    @Override // Rf.A
    public void k(Bundle bundle) throws RemoteException {
        this.f12505g.f12515e.c(this.f12504f);
    }
}
