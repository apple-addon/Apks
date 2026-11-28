package p371Re;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;
import ne.C20856m;

/* JADX INFO: renamed from: Re.R2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5200R2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5166K2 f17834a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ AtomicReference f17835b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ C5307k4 f17836c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ C5216U3 f17837d;

    @Override // java.lang.Runnable
    public final void run() {
        C5166K2 c5166k2 = this.f17834a;
        AtomicReference atomicReference = this.f17835b;
        C5307k4 c5307k4 = this.f17836c;
        C5216U3 c5216u3 = this.f17837d;
        synchronized (atomicReference) {
            try {
                InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
                if (interfaceC5212U == null) {
                    c5166k2.mo7589j().f18224f.m7868b("[sgtm] Failed to get upload batches; not connected to service");
                    return;
                }
                C20856m.m27427h(c5307k4);
                interfaceC5212U.mo7613G3(c5307k4, c5216u3, new BinderC5230X2(c5166k2, atomicReference));
                c5166k2.m7488A();
            } catch (RemoteException e10) {
                c5166k2.mo7589j().f18224f.m7867a(e10, "[sgtm] Failed to get upload batches; remote exception");
                atomicReference.notifyAll();
            }
        }
    }
}
