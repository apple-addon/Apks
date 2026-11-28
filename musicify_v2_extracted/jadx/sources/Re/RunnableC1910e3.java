package Re;

import android.os.RemoteException;

/* JADX INFO: renamed from: Re.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1910e3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D2 f17818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K2 f17819b;

    public RunnableC1910e3(K2 k10, D2 d10) {
        this.f17818a = d10;
        this.f17819b = k10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K2 k10 = this.f17819b;
        U u9 = k10.f17447d;
        if (u9 == null) {
            k10.j().f17991f.b("Failed to send current screen to service");
            return;
        }
        try {
            D2 d10 = this.f17818a;
            if (d10 == null) {
                u9.B0(0L, null, null, k10.f18141a.f17583a.getPackageName());
            } else {
                u9.B0(d10.f17227c, d10.f17225a, d10.f17226b, k10.f18141a.f17583a.getPackageName());
            }
            k10.A();
        } catch (RemoteException e10) {
            k10.j().f17991f.a(e10, "Failed to send current screen to the service");
        }
    }
}
