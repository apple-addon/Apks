package Re;

import android.os.RemoteException;

/* JADX INFO: renamed from: Re.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1915f3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f17833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K2 f17834b;

    public RunnableC1915f3(K2 k10, k4 k4Var) {
        this.f17833a = k4Var;
        this.f17834b = k10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k4 k4Var = this.f17833a;
        K2 k10 = this.f17834b;
        U u9 = k10.f17447d;
        if (u9 == null) {
            k10.j().f17991f.b("Failed to send measurementEnabled to service");
            return;
        }
        try {
            u9.V2(k4Var);
            k10.A();
        } catch (RemoteException e10) {
            k10.j().f17991f.a(e10, "Failed to send measurementEnabled to the service");
        }
    }
}
