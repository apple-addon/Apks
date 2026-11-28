package p371Re;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.Y2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5235Y2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f17911a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5307k4 f17912b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5166K2 f17913c;

    public RunnableC5235Y2(C5166K2 c5166k2, AtomicReference atomicReference, C5307k4 c5307k4) {
        this.f17911a = atomicReference;
        this.f17912b = c5307k4;
        this.f17913c = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f17911a) {
            try {
                try {
                    if (!this.f17913c.m7964d().m7991s().m8009i(C5387y1.a.ANALYTICS_STORAGE)) {
                        this.f17913c.mo7589j().f18229l.m7868b("Analytics storage consent denied; will not get app instance id");
                        this.f17913c.m7518h().m7468J(null);
                        this.f17913c.m7964d().f18437h.m7414b(null);
                        this.f17911a.set(null);
                        this.f17911a.notify();
                        return;
                    }
                    C5166K2 c5166k2 = this.f17913c;
                    InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
                    if (interfaceC5212U == null) {
                        c5166k2.mo7589j().f18224f.m7868b("Failed to get app instance id");
                        this.f17911a.notify();
                        return;
                    }
                    this.f17911a.set(interfaceC5212U.mo7628x0(this.f17912b));
                    String str = (String) this.f17911a.get();
                    if (str != null) {
                        this.f17913c.m7518h().m7468J(str);
                        this.f17913c.m7964d().f18437h.m7414b(str);
                    }
                    this.f17913c.m7488A();
                    this.f17911a.notify();
                } catch (RemoteException e10) {
                    this.f17913c.mo7589j().f18224f.m7867a(e10, "Failed to get app instance id");
                    this.f17911a.notify();
                }
            } catch (Throwable th2) {
                this.f17911a.notify();
                throw th2;
            }
        }
    }
}
