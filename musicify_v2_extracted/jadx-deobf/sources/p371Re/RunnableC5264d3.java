package p371Re;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: renamed from: Re.d3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5264d3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5307k4 f18033a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f18034b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5138F f18035c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Bundle f18036d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5166K2 f18037e;

    public RunnableC5264d3(C5166K2 c5166k2, C5307k4 c5307k4, boolean z10, C5138F c5138f, Bundle bundle) {
        this.f18033a = c5307k4;
        this.f18034b = z10;
        this.f18035c = c5138f;
        this.f18036d = bundle;
        this.f18037e = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        C5166K2 c5166k2 = this.f18037e;
        InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
        if (interfaceC5212U == null) {
            c5166k2.mo7589j().f18224f.m7868b("Failed to send default event parameters to service");
            return;
        }
        boolean zM7745r = c5166k2.f18376a.f17823g.m7745r(null, C5153I.f17607m1);
        C5307k4 c5307k4 = this.f18033a;
        if (zM7745r) {
            c5166k2.m7491q(interfaceC5212U, this.f18034b ? null : this.f18035c, c5307k4);
            return;
        }
        try {
            interfaceC5212U.mo7609C(c5307k4, this.f18036d);
            c5166k2.m7488A();
        } catch (RemoteException e10) {
            c5166k2.mo7589j().f18224f.m7867a(e10, "Failed to send default event parameters to service");
        }
    }
}
