package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H0 extends Nj.AbstractC1731w0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Nj.C1709l f13566e;

    public H0(Nj.C1709l r1) {
            r0 = this;
            r0.<init>()
            r0.f13566e = r1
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
            kotlin.Unit r1 = kotlin.Unit.f62964a
            Nj.l r0 = r0.f13566e
            r0.resumeWith(r1)
            return
    }
}
