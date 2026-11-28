package p371Re;

import android.os.RemoteException;

/* JADX INFO: renamed from: Re.M2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5176M2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5166K2 f17704a;

    @Override // java.lang.Runnable
    public final void run() {
        C5166K2 c5166k2 = this.f17704a;
        InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
        if (interfaceC5212U == null) {
            c5166k2.mo7589j().f18224f.m7868b("Failed to send Dma consent settings to service");
            return;
        }
        try {
            interfaceC5212U.mo7623k3(c5166k2.m7489B(false));
            c5166k2.m7488A();
        } catch (RemoteException e10) {
            c5166k2.mo7589j().f18224f.m7867a(e10, "Failed to send Dma consent settings to the service");
        }
    }
}
