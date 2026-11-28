package p371Re;

import android.os.RemoteException;

/* JADX INFO: renamed from: Re.b3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5252b3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5307k4 f17959a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5166K2 f17960b;

    public RunnableC5252b3(C5166K2 c5166k2, C5307k4 c5307k4) {
        this.f17959a = c5307k4;
        this.f17960b = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5307k4 c5307k4 = this.f17959a;
        C5166K2 c5166k2 = this.f17960b;
        InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
        if (interfaceC5212U == null) {
            c5166k2.mo7589j().f18227j.m7868b("Failed to send app backgrounded");
            return;
        }
        try {
            interfaceC5212U.mo7624l0(c5307k4);
            c5166k2.m7488A();
        } catch (RemoteException e10) {
            c5166k2.mo7589j().f18224f.m7867a(e10, "Failed to send app backgrounded to the service");
        }
    }
}
