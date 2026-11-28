package p371Re;

import android.os.RemoteException;

/* JADX INFO: renamed from: Re.P2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5191P2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5166K2 f17786a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ C5307k4 f17787b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ C5278g f17788c;

    @Override // java.lang.Runnable
    public final void run() {
        C5307k4 c5307k4 = this.f17787b;
        C5278g c5278g = this.f17788c;
        C5166K2 c5166k2 = this.f17786a;
        InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
        if (interfaceC5212U == null) {
            c5166k2.mo7589j().f18224f.m7868b("[sgtm] Discarding data. Failed to update batch upload status.");
            return;
        }
        try {
            interfaceC5212U.mo7614J(c5307k4, c5278g);
            c5166k2.m7488A();
        } catch (RemoteException e10) {
            C5315m0 c5315m0Mo7589j = c5166k2.mo7589j();
            c5315m0Mo7589j.f18224f.m7869c("[sgtm] Failed to update batch upload status, rowId, exception", Long.valueOf(c5278g.f18068a), e10);
        }
    }
}
