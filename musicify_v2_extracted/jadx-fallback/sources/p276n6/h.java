package p276n6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements jk.InterfaceC5167f, p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.InterfaceC5166e f65747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nj.C1709l f65748b;

    public h(jk.InterfaceC5166e r1, Nj.C1709l r2) {
            r0 = this;
            r0.<init>()
            r0.f65747a = r1
            r0.f65748b = r2
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            jk.e r0 = r0.f65747a     // Catch: java.lang.Throwable -> L7
            r0.cancel()     // Catch: java.lang.Throwable -> L7
        L7:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // jk.InterfaceC5167f
    public final void onFailure(jk.InterfaceC5166e r1, java.io.IOException r2) {
            r0 = this;
            boolean r1 = r1.isCanceled()
            if (r1 != 0) goto Lf
            ai.q$a r1 = p020ai.r.a(r2)
            Nj.l r0 = r0.f65748b
            r0.resumeWith(r1)
        Lf:
            return
    }

    @Override // jk.InterfaceC5167f
    public final void onResponse(jk.InterfaceC5166e r1, jk.D r2) {
            r0 = this;
            Nj.l r0 = r0.f65748b
            r0.resumeWith(r2)
            return
    }
}
