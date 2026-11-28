package Re;

import android.os.RemoteException;

/* JADX INFO: renamed from: Re.b3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1895b3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f17729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K2 f17730b;

    public RunnableC1895b3(K2 k10, k4 k4Var) {
        this.f17729a = k4Var;
        this.f17730b = k10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k4 k4Var = this.f17729a;
        K2 k10 = this.f17730b;
        U u9 = k10.f17447d;
        if (u9 == null) {
            k10.j().f17994j.b("Failed to send app backgrounded");
            return;
        }
        try {
            u9.l0(k4Var);
            k10.A();
        } catch (RemoteException e10) {
            k10.j().f17991f.a(e10, "Failed to send app backgrounded to the service");
        }
    }
}
