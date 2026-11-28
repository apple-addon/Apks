package p247Le;

import android.os.RemoteException;
import java.util.HashMap;
import p329Pe.BinderC4626j;
import p750le.C20366h;

/* JADX INFO: renamed from: Le.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3517n {

    /* JADX INFO: renamed from: a */
    public final C3525v f11833a;

    /* JADX INFO: renamed from: b */
    public final HashMap f11834b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f11835c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final HashMap f11836d = new HashMap();

    public C3517n(C3525v c3525v) {
        this.f11833a = c3525v;
    }

    /* JADX INFO: renamed from: a */
    public final void m5452a(C3520q c3520q, C20366h c20366h, BinderC4626j binderC4626j) throws RemoteException {
        BinderC3514k binderC3514k;
        this.f11833a.f11857a.m27407r();
        C20366h.a aVar = c20366h.f66069c;
        if (aVar == null) {
            binderC3514k = null;
        } else {
            synchronized (this.f11836d) {
                try {
                    BinderC3514k binderC3514k2 = (BinderC3514k) this.f11836d.get(aVar);
                    if (binderC3514k2 == null) {
                        binderC3514k2 = new BinderC3514k(c20366h);
                    }
                    binderC3514k = binderC3514k2;
                    this.f11836d.put(aVar, binderC3514k);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        BinderC3514k binderC3514k3 = binderC3514k;
        if (binderC3514k3 == null) {
            return;
        }
        this.f11833a.m5457a().mo5447A1(new C3522s(1, c3520q, null, null, binderC3514k3, binderC4626j));
    }

    /* JADX INFO: renamed from: b */
    public final void m5453b() throws RemoteException {
        synchronized (this.f11834b) {
            try {
                for (BinderC3516m binderC3516m : this.f11834b.values()) {
                    if (binderC3516m != null) {
                        this.f11833a.m5457a().mo5447A1(new C3522s(2, null, binderC3516m, null, null, null));
                    }
                }
                this.f11834b.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f11836d) {
            try {
                for (BinderC3514k binderC3514k : this.f11836d.values()) {
                    if (binderC3514k != null) {
                        this.f11833a.m5457a().mo5447A1(new C3522s(2, null, null, null, binderC3514k, null));
                    }
                }
                this.f11836d.clear();
            } catch (Throwable th3) {
                throw th3;
            }
        }
        synchronized (this.f11835c) {
            try {
                for (BinderC3515l binderC3515l : this.f11835c.values()) {
                    if (binderC3515l != null) {
                        this.f11833a.m5457a().mo5448U0(new C3529z(2, null, binderC3515l, null));
                    }
                }
                this.f11835c.clear();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
