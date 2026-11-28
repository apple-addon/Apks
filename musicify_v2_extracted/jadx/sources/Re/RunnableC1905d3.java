package Re;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: renamed from: Re.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1905d3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f17802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f17803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F f17804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f17805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K2 f17806e;

    public RunnableC1905d3(K2 k10, k4 k4Var, boolean z10, F f10, Bundle bundle) {
        this.f17802a = k4Var;
        this.f17803b = z10;
        this.f17804c = f10;
        this.f17805d = bundle;
        this.f17806e = k10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        K2 k10 = this.f17806e;
        U u9 = k10.f17447d;
        if (u9 == null) {
            k10.j().f17991f.b("Failed to send default event parameters to service");
            return;
        }
        boolean zR = k10.f18141a.f17595g.r(null, I.f17385m1);
        k4 k4Var = this.f17802a;
        if (zR) {
            k10.q(u9, this.f17803b ? null : this.f17804c, k4Var);
            return;
        }
        try {
            u9.mo6C(k4Var, this.f17805d);
            k10.A();
        } catch (RemoteException e10) {
            k10.j().f17991f.a(e10, "Failed to send default event parameters to service");
        }
    }
}
