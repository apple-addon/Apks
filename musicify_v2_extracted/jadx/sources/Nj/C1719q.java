package Nj;

/* JADX INFO: renamed from: Nj.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1719q extends AbstractC1731w0 implements InterfaceC1717p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1733x0 f13651e;

    public C1719q(C1733x0 c1733x0) {
        this.f13651e = c1733x0;
    }

    @Override // Nj.InterfaceC1717p
    public final boolean a(Throwable th2) {
        return h().U(th2);
    }

    @Override // Nj.AbstractC1731w0
    public final boolean i() {
        return true;
    }

    @Override // Nj.AbstractC1731w0
    public final void j(Throwable th2) {
        this.f13651e.P(h());
    }
}
