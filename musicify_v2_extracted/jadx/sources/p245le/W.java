package p245le;

import Ei.k0;
import N5.C1671w;
import O2.j;
import Ve.l;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import p206je.C5157d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f64377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f64378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k0 f64379d;

    public W(int i10, P p8, l lVar, k0 k0Var) {
        super(i10);
        this.f64378c = lVar;
        this.f64377b = p8;
        this.f64379d = k0Var;
        if (i10 == 2 && p8.f64444b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // p245le.Y
    public final void a(Status status) {
        this.f64379d.getClass();
        this.f64378c.c(j.g(status));
    }

    @Override // p245le.Y
    public final void b(RuntimeException runtimeException) {
        this.f64378c.c(runtimeException);
    }

    @Override // p245le.Y
    public final void c(r rVar, boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        Map map = rVar.f64452b;
        l lVar = this.f64378c;
        map.put(lVar, boolValueOf);
        lVar.f24187a.b(new C1671w(rVar, lVar));
    }

    @Override // p245le.Y
    public final void d(C5419y c5419y) throws DeadObjectException {
        l lVar = this.f64378c;
        try {
            P p8 = this.f64377b;
            p8.f64373d.f64446a.accept(c5419y.f64460g, lVar);
        } catch (DeadObjectException e10) {
            throw e10;
        } catch (RemoteException e11) {
            a(Y.e(e11));
        } catch (RuntimeException e12) {
            lVar.c(e12);
        }
    }

    @Override // p245le.H
    public final C5157d[] f(C5419y c5419y) {
        return this.f64377b.f64443a;
    }

    @Override // p245le.H
    public final boolean g(C5419y c5419y) {
        return this.f64377b.f64444b;
    }
}
