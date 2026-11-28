package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G0<T> extends AbstractC1731w0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1733x0.a f13565e;

    public G0(C1733x0.a aVar) {
        this.f13565e = aVar;
    }

    @Override // Nj.AbstractC1731w0
    public final boolean i() {
        return false;
    }

    @Override // Nj.AbstractC1731w0
    public final void j(Throwable th2) {
        Object obj = C1733x0.f13666a.get(h());
        boolean z10 = obj instanceof C1726u;
        C1733x0.a aVar = this.f13565e;
        if (z10) {
            aVar.resumeWith(p020ai.r.a(((C1726u) obj).f13662a));
        } else {
            aVar.resumeWith(y0.a(obj));
        }
    }
}
