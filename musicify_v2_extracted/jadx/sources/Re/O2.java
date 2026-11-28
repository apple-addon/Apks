package Re;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class O2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ K2 f17500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ AtomicReference f17501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ k4 f17502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Bundle f17503d;

    @Override // java.lang.Runnable
    public final void run() {
        K2 k10 = this.f17500a;
        AtomicReference atomicReference = this.f17501b;
        k4 k4Var = this.f17502c;
        Bundle bundle = this.f17503d;
        synchronized (atomicReference) {
            try {
                U u9 = k10.f17447d;
                if (u9 == null) {
                    k10.j().f17991f.b("Failed to request trigger URIs; not connected to service");
                } else {
                    u9.y1(k4Var, bundle, new V2(atomicReference));
                    k10.A();
                }
            } catch (RemoteException e10) {
                k10.j().f17991f.a(e10, "Failed to request trigger URIs; remote exception");
                atomicReference.notifyAll();
            }
        }
    }
}
