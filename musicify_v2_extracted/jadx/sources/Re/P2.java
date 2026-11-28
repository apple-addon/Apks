package Re;

import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class P2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ K2 f17558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ k4 f17559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ C1916g f17560c;

    @Override // java.lang.Runnable
    public final void run() {
        k4 k4Var = this.f17559b;
        C1916g c1916g = this.f17560c;
        K2 k10 = this.f17558a;
        U u9 = k10.f17447d;
        if (u9 == null) {
            k10.j().f17991f.b("[sgtm] Discarding data. Failed to update batch upload status.");
            return;
        }
        try {
            u9.J(k4Var, c1916g);
            k10.A();
        } catch (RemoteException e10) {
            C1947m0 c1947m0J = k10.j();
            c1947m0J.f17991f.c("[sgtm] Failed to update batch upload status, rowId, exception", Long.valueOf(c1916g.f17837a), e10);
        }
    }
}
