package p371Re;

import android.os.RemoteException;

/* JADX INFO: renamed from: Re.f3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5276f3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5307k4 f18064a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5166K2 f18065b;

    public RunnableC5276f3(C5166K2 c5166k2, C5307k4 c5307k4) {
        this.f18064a = c5307k4;
        this.f18065b = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5307k4 c5307k4 = this.f18064a;
        C5166K2 c5166k2 = this.f18065b;
        InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
        if (interfaceC5212U == null) {
            c5166k2.mo7589j().f18224f.m7868b("Failed to send measurementEnabled to service");
            return;
        }
        try {
            interfaceC5212U.mo7621V2(c5307k4);
            c5166k2.m7488A();
        } catch (RemoteException e10) {
            c5166k2.mo7589j().f18224f.m7867a(e10, "Failed to send measurementEnabled to the service");
        }
    }
}
