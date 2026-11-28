package Re;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f17641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k4 f17642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f17643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K2 f17644d;

    public T2(K2 k10, AtomicReference atomicReference, k4 k4Var, Bundle bundle) {
        this.f17641a = atomicReference;
        this.f17642b = k4Var;
        this.f17643c = bundle;
        this.f17644d = k10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f17641a) {
            try {
                try {
                    K2 k10 = this.f17644d;
                    U u9 = k10.f17447d;
                    if (u9 == null) {
                        k10.j().f17991f.b("Failed to get trigger URIs; not connected to service");
                        this.f17641a.notify();
                    } else {
                        this.f17641a.set(u9.C(this.f17642b, this.f17643c));
                        this.f17644d.A();
                        this.f17641a.notify();
                    }
                } catch (RemoteException e10) {
                    this.f17644d.j().f17991f.a(e10, "Failed to get trigger URIs; remote exception");
                    this.f17641a.notify();
                }
            } catch (Throwable th2) {
                this.f17641a.notify();
                throw th2;
            }
        }
    }
}
