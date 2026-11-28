package p371Re;

import android.os.RemoteException;

/* JADX INFO: renamed from: Re.e3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5270e3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5131D2 f18049a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5166K2 f18050b;

    public RunnableC5270e3(C5166K2 c5166k2, C5131D2 c5131d2) {
        this.f18049a = c5131d2;
        this.f18050b = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5166K2 c5166k2 = this.f18050b;
        InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
        if (interfaceC5212U == null) {
            c5166k2.mo7589j().f18224f.m7868b("Failed to send current screen to service");
            return;
        }
        try {
            C5131D2 c5131d2 = this.f18049a;
            if (c5131d2 == null) {
                interfaceC5212U.mo7607B0(0L, null, null, c5166k2.f18376a.f17811a.getPackageName());
            } else {
                interfaceC5212U.mo7607B0(c5131d2.f17446c, c5131d2.f17444a, c5131d2.f17445b, c5166k2.f18376a.f17811a.getPackageName());
            }
            c5166k2.m7488A();
        } catch (RemoteException e10) {
            c5166k2.mo7589j().f18224f.m7867a(e10, "Failed to send current screen to the service");
        }
    }
}
