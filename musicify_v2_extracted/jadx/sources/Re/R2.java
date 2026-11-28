package Re;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class R2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ K2 f17605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ AtomicReference f17606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ k4 f17607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ U3 f17608d;

    @Override // java.lang.Runnable
    public final void run() {
        K2 k10 = this.f17605a;
        AtomicReference atomicReference = this.f17606b;
        k4 k4Var = this.f17607c;
        U3 u9 = this.f17608d;
        synchronized (atomicReference) {
            try {
                U u10 = k10.f17447d;
                if (u10 == null) {
                    k10.j().f17991f.b("[sgtm] Failed to get upload batches; not connected to service");
                    return;
                }
                C5538m.h(k4Var);
                u10.G3(k4Var, u9, new X2(k10, atomicReference));
                k10.A();
            } catch (RemoteException e10) {
                k10.j().f17991f.a(e10, "[sgtm] Failed to get upload batches; remote exception");
                atomicReference.notifyAll();
            }
        }
    }
}
