package p371Re;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.T2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5210T2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f17870a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5307k4 f17871b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Bundle f17872c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5166K2 f17873d;

    public RunnableC5210T2(C5166K2 c5166k2, AtomicReference atomicReference, C5307k4 c5307k4, Bundle bundle) {
        this.f17870a = atomicReference;
        this.f17871b = c5307k4;
        this.f17872c = bundle;
        this.f17873d = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f17870a) {
            try {
                try {
                    C5166K2 c5166k2 = this.f17873d;
                    InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
                    if (interfaceC5212U == null) {
                        c5166k2.mo7589j().f18224f.m7868b("Failed to get trigger URIs; not connected to service");
                        this.f17870a.notify();
                    } else {
                        this.f17870a.set(interfaceC5212U.mo7608C(this.f17871b, this.f17872c));
                        this.f17873d.m7488A();
                        this.f17870a.notify();
                    }
                } catch (RemoteException e10) {
                    this.f17873d.mo7589j().f18224f.m7867a(e10, "Failed to get trigger URIs; remote exception");
                    this.f17870a.notify();
                }
            } catch (Throwable th2) {
                this.f17870a.notify();
                throw th2;
            }
        }
    }
}
