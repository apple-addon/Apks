package Re;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f17682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k4 f17683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K2 f17684c;

    public Y2(K2 k10, AtomicReference atomicReference, k4 k4Var) {
        this.f17682a = atomicReference;
        this.f17683b = k4Var;
        this.f17684c = k10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f17682a) {
            try {
                try {
                    if (!this.f17684c.d().s().i(C2007y1.a.ANALYTICS_STORAGE)) {
                        this.f17684c.j().l.b("Analytics storage consent denied; will not get app instance id");
                        this.f17684c.h().J(null);
                        this.f17684c.d().f18202h.b(null);
                        this.f17682a.set(null);
                        this.f17682a.notify();
                        return;
                    }
                    K2 k10 = this.f17684c;
                    U u9 = k10.f17447d;
                    if (u9 == null) {
                        k10.j().f17991f.b("Failed to get app instance id");
                        this.f17682a.notify();
                        return;
                    }
                    this.f17682a.set(u9.x0(this.f17683b));
                    String str = (String) this.f17682a.get();
                    if (str != null) {
                        this.f17684c.h().J(str);
                        this.f17684c.d().f18202h.b(str);
                    }
                    this.f17684c.A();
                    this.f17682a.notify();
                } catch (RemoteException e10) {
                    this.f17684c.j().f17991f.a(e10, "Failed to get app instance id");
                    this.f17682a.notify();
                }
            } catch (Throwable th2) {
                this.f17682a.notify();
                throw th2;
            }
        }
    }
}
