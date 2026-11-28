package p371Re;

import android.os.RemoteException;

/* JADX INFO: renamed from: Re.Z2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5240Z2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5307k4 f17919a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5166K2 f17920b;

    public RunnableC5240Z2(C5166K2 c5166k2, C5307k4 c5307k4) {
        this.f17919a = c5307k4;
        this.f17920b = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5307k4 c5307k4 = this.f17919a;
        C5166K2 c5166k2 = this.f17920b;
        InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
        if (interfaceC5212U == null) {
            c5166k2.mo7589j().f18224f.m7868b("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            interfaceC5212U.mo7617K3(c5307k4);
        } catch (RemoteException e10) {
            c5166k2.mo7589j().f18224f.m7867a(e10, "Failed to reset data on the service: remote exception");
        }
        c5166k2.m7488A();
    }
}
