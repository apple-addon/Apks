package Le;

import Pe.AbstractC1818b;
import android.content.Context;
import android.os.Looper;
import android.os.RemoteException;
import p245le.C5403h;
import p245le.C5419y;
import p283ne.C5529d;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends w {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final n f11702h0;

    public o(Context context, Looper looper, C5419y c5419y, C5419y c5419y2, C5529d c5529d) {
        super(context, looper, c5419y, c5419y2, c5529d);
        this.f11702h0 = new n(this.f11723g0);
    }

    @Override // p283ne.AbstractC5527b
    public final boolean F() {
        return true;
    }

    public final void I(C5403h.a aVar, Pe.i iVar) throws RemoteException {
        n nVar = this.f11702h0;
        nVar.f11698a.f11721a.r();
        C5538m.i(aVar, "Invalid null listener key");
        synchronized (nVar.f11701d) {
            k kVar = (k) nVar.f11701d.remove(aVar);
            if (kVar != null) {
                synchronized (kVar) {
                    C5403h<AbstractC1818b> c5403h = kVar.f11697g;
                    c5403h.f64424b = null;
                    c5403h.f64425c = null;
                }
                nVar.f11698a.a().A1(new s(2, null, null, null, kVar, iVar));
            }
        }
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final void j() {
        synchronized (this.f11702h0) {
            if (k()) {
                try {
                    this.f11702h0.b();
                    this.f11702h0.getClass();
                } catch (Exception unused) {
                }
            }
            super.j();
        }
    }
}
