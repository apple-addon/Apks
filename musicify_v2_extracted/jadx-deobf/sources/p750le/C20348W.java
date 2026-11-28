package p750le;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import je.C19514d;
import p106Ei.C1151k0;
import p279N5.C3909w;
import p296O2.C4315j;
import p452Ve.C7202l;

/* JADX INFO: renamed from: le.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20348W extends AbstractC20334H {

    /* JADX INFO: renamed from: b */
    public final C20342P f66020b;

    /* JADX INFO: renamed from: c */
    public final C7202l f66021c;

    /* JADX INFO: renamed from: d */
    public final C1151k0 f66022d;

    public C20348W(int i10, C20342P c20342p, C7202l c7202l, C1151k0 c1151k0) {
        super(i10);
        this.f66021c = c7202l;
        this.f66020b = c20342p;
        this.f66022d = c1151k0;
        if (i10 == 2 && c20342p.f66088b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // p750le.AbstractC20350Y
    /* JADX INFO: renamed from: a */
    public final void mo26809a(Status status) {
        this.f66022d.getClass();
        this.f66021c.m9687c(C4315j.m6552g(status));
    }

    @Override // p750le.AbstractC20350Y
    /* JADX INFO: renamed from: b */
    public final void mo26810b(RuntimeException runtimeException) {
        this.f66021c.m9687c(runtimeException);
    }

    @Override // p750le.AbstractC20350Y
    /* JADX INFO: renamed from: c */
    public final void mo26813c(C20378r c20378r, boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        Map map = c20378r.f66096b;
        C7202l c7202l = this.f66021c;
        map.put(c7202l, boolValueOf);
        c7202l.f24506a.mo9662b(new C3909w(c20378r, c7202l));
    }

    @Override // p750le.AbstractC20350Y
    /* JADX INFO: renamed from: d */
    public final void mo26811d(C20385y c20385y) throws DeadObjectException {
        C7202l c7202l = this.f66021c;
        try {
            C20342P c20342p = this.f66020b;
            c20342p.f66016d.f66090a.accept(c20385y.f66104g, c7202l);
        } catch (DeadObjectException e10) {
            throw e10;
        } catch (RemoteException e11) {
            mo26809a(AbstractC20350Y.m26814e(e11));
        } catch (RuntimeException e12) {
            c7202l.m9687c(e12);
        }
    }

    @Override // p750le.AbstractC20334H
    /* JADX INFO: renamed from: f */
    public final C19514d[] mo26804f(C20385y c20385y) {
        return this.f66020b.f66087a;
    }

    @Override // p750le.AbstractC20334H
    /* JADX INFO: renamed from: g */
    public final boolean mo26805g(C20385y c20385y) {
        return this.f66020b.f66088b;
    }
}
