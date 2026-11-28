package p247Le;

import android.content.Context;
import android.os.Looper;
import android.os.RemoteException;
import ne.C20838d;
import ne.C20856m;
import p329Pe.AbstractC4618b;
import p329Pe.BinderC4625i;
import p750le.C20366h;
import p750le.C20385y;

/* JADX INFO: renamed from: Le.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3518o extends C3526w {

    /* JADX INFO: renamed from: h0 */
    public final C3517n f11837h0;

    public C3518o(Context context, Looper looper, C20385y c20385y, C20385y c20385y2, C20838d c20838d) {
        super(context, looper, c20385y, c20385y2, c20838d);
        this.f11837h0 = new C3517n(this.f11859g0);
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: F */
    public final boolean mo1502F() {
        return true;
    }

    /* JADX INFO: renamed from: I */
    public final void m5454I(C20366h.a aVar, BinderC4625i binderC4625i) throws RemoteException {
        C3517n c3517n = this.f11837h0;
        c3517n.f11833a.f11857a.m27407r();
        C20856m.m27428i(aVar, "Invalid null listener key");
        synchronized (c3517n.f11836d) {
            BinderC3514k binderC3514k = (BinderC3514k) c3517n.f11836d.remove(aVar);
            if (binderC3514k != null) {
                synchronized (binderC3514k) {
                    C20366h<AbstractC4618b> c20366h = binderC3514k.f11832g;
                    c20366h.f66068b = null;
                    c20366h.f66069c = null;
                }
                c3517n.f11833a.m5457a().mo5447A1(new C3522s(2, null, null, null, binderC3514k, binderC4625i));
            }
        }
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: j */
    public final void mo5455j() {
        synchronized (this.f11837h0) {
            if (m27402k()) {
                try {
                    this.f11837h0.m5453b();
                    this.f11837h0.getClass();
                } catch (Exception unused) {
                }
            }
            super.mo5455j();
        }
    }
}
