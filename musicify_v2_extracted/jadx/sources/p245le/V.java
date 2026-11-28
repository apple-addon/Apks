package p245le;

import Ve.l;
import android.os.RemoteException;
import p206je.C5157d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V extends T {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f64376c;

    public V(J j10, l lVar) {
        super(3, lVar);
        this.f64376c = j10;
    }

    @Override // p245le.H
    public final C5157d[] f(C5419y c5419y) {
        return this.f64376c.f64359a.f64434b;
    }

    @Override // p245le.H
    public final boolean g(C5419y c5419y) {
        return true;
    }

    @Override // p245le.T
    public final void h(C5419y c5419y) throws RemoteException {
        J j10 = this.f64376c;
        K k10 = j10.f64359a;
        k10.f64361d.f64438a.accept(c5419y.f64460g, this.f64374b);
        C5403h.a aVar = k10.f64433a.f64425c;
        if (aVar != null) {
            c5419y.f64464k.put(aVar, j10);
        }
    }

    @Override // p245le.Y
    public final /* bridge */ /* synthetic */ void c(r rVar, boolean z10) {
    }
}
