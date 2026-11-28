package p371Re;

import android.os.RemoteException;

/* JADX INFO: renamed from: Re.N2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5181N2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5166K2 f17714a;

    @Override // java.lang.Runnable
    public final void run() {
        C5166K2 c5166k2 = this.f17714a;
        InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
        if (interfaceC5212U == null) {
            c5166k2.mo7589j().f18224f.m7868b("Failed to send storage consent settings to service");
            return;
        }
        try {
            interfaceC5212U.mo7616K2(c5166k2.m7489B(false));
            c5166k2.m7488A();
        } catch (RemoteException e10) {
            c5166k2.mo7589j().f18224f.m7867a(e10, "Failed to send storage consent settings to the service");
        }
    }
}
