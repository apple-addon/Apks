package p371Re;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.O2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5186O2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5166K2 f17726a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ AtomicReference f17727b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ C5307k4 f17728c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Bundle f17729d;

    @Override // java.lang.Runnable
    public final void run() {
        C5166K2 c5166k2 = this.f17726a;
        AtomicReference atomicReference = this.f17727b;
        C5307k4 c5307k4 = this.f17728c;
        Bundle bundle = this.f17729d;
        synchronized (atomicReference) {
            try {
                InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
                if (interfaceC5212U == null) {
                    c5166k2.mo7589j().f18224f.m7868b("Failed to request trigger URIs; not connected to service");
                } else {
                    interfaceC5212U.mo7629y1(c5307k4, bundle, new BinderC5220V2(atomicReference));
                    c5166k2.m7488A();
                }
            } catch (RemoteException e10) {
                c5166k2.mo7589j().f18224f.m7867a(e10, "Failed to request trigger URIs; remote exception");
                atomicReference.notifyAll();
            }
        }
    }
}
