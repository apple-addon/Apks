package Nj;

/* JADX INFO: renamed from: Nj.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1692c0 extends Nj.AbstractC1731w0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Nj.InterfaceC1688a0 f13609e;

    public C1692c0(Nj.InterfaceC1688a0 r1) {
            r0 = this;
            r0.<init>()
            r0.f13609e = r1
            return
    }

    @Override // Nj.AbstractC1731w0
    public final boolean i() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Nj.AbstractC1731w0
    public final void j(java.lang.Throwable r1) {
            r0 = this;
            Nj.a0 r0 = r0.f13609e
            r0.dispose()
            return
    }
}
