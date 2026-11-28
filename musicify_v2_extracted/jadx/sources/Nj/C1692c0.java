package Nj;

/* JADX INFO: renamed from: Nj.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1692c0 extends AbstractC1731w0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC1688a0 f13609e;

    public C1692c0(InterfaceC1688a0 interfaceC1688a0) {
        this.f13609e = interfaceC1688a0;
    }

    @Override // Nj.AbstractC1731w0
    public final boolean i() {
        return false;
    }

    @Override // Nj.AbstractC1731w0
    public final void j(Throwable th2) {
        this.f13609e.dispose();
    }
}
