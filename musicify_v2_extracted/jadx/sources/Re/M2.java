package Re;

import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class M2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ K2 f17479a;

    @Override // java.lang.Runnable
    public final void run() {
        K2 k10 = this.f17479a;
        U u9 = k10.f17447d;
        if (u9 == null) {
            k10.j().f17991f.b("Failed to send Dma consent settings to service");
            return;
        }
        try {
            u9.k3(k10.B(false));
            k10.A();
        } catch (RemoteException e10) {
            k10.j().f17991f.a(e10, "Failed to send Dma consent settings to the service");
        }
    }
}
