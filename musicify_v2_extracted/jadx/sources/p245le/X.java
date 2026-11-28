package p245le;

import Ve.l;
import android.os.RemoteException;
import p206je.C5157d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X extends T {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C5403h.a f64380c;

    public X(C5403h.a aVar, l lVar) {
        super(4, lVar);
        this.f64380c = aVar;
    }

    @Override // p245le.H
    public final C5157d[] f(C5419y c5419y) {
        J j10 = (J) c5419y.f64464k.get(this.f64380c);
        if (j10 == null) {
            return null;
        }
        return j10.f64359a.f64434b;
    }

    @Override // p245le.H
    public final boolean g(C5419y c5419y) {
        return ((J) c5419y.f64464k.get(this.f64380c)) != null;
    }

    @Override // p245le.T
    public final void h(C5419y c5419y) throws RemoteException {
        J j10 = (J) c5419y.f64464k.remove(this.f64380c);
        l lVar = this.f64374b;
        if (j10 == null) {
            lVar.d(Boolean.FALSE);
            return;
        }
        j10.f64360b.f64362b.f64439b.accept(c5419y.f64460g, lVar);
        C5403h c5403h = j10.f64359a.f64433a;
        c5403h.f64424b = null;
        c5403h.f64425c = null;
    }

    @Override // p245le.Y
    public final /* bridge */ /* synthetic */ void c(r rVar, boolean z10) {
    }
}
