package Re;

import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f17690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K2 f17691b;

    public Z2(K2 k10, k4 k4Var) {
        this.f17690a = k4Var;
        this.f17691b = k10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k4 k4Var = this.f17690a;
        K2 k10 = this.f17691b;
        U u9 = k10.f17447d;
        if (u9 == null) {
            k10.j().f17991f.b("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            u9.K3(k4Var);
        } catch (RemoteException e10) {
            k10.j().f17991f.a(e10, "Failed to reset data on the service: remote exception");
        }
        k10.A();
    }
}
