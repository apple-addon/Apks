package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ve.F f24187a;

    public l() {
            r1 = this;
            r1.<init>()
            Ve.F r0 = new Ve.F
            r0.<init>()
            r1.f24187a = r0
            return
    }

    public l(E5.b r2) {
            r1 = this;
            r1.<init>()
            Ve.F r0 = new Ve.F
            r0.<init>()
            r1.f24187a = r0
            Pe.d r0 = new Pe.d
            r0.<init>(r1)
            r2.getClass()
            M0.k r1 = new M0.k
            r1.<init>(r2, r0)
            Ve.E r0 = Ve.m.f24188a
            java.lang.Object r2 = r2.f3194a
            Ve.F r2 = (Ve.F) r2
            r2.g(r0, r1)
            return
    }

    public final void a(java.lang.Exception r1) {
            r0 = this;
            Ve.F r0 = r0.f24187a
            r0.t(r1)
            return
    }

    public final void b(TResult r1) {
            r0 = this;
            Ve.F r0 = r0.f24187a
            r0.r(r1)
            return
    }

    public final void c(java.lang.Exception r3) {
            r2 = this;
            Ve.F r2 = r2.f24187a
            r2.getClass()
            java.lang.String r0 = "Exception must not be null"
            p283ne.C5538m.i(r3, r0)
            java.lang.Object r0 = r2.f24179a
            monitor-enter(r0)
            boolean r1 = r2.f24181c     // Catch: java.lang.Throwable -> L13
            if (r1 == 0) goto L15
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            return
        L13:
            r2 = move-exception
            goto L21
        L15:
            r1 = 1
            r2.f24181c = r1     // Catch: java.lang.Throwable -> L13
            r2.f24184f = r3     // Catch: java.lang.Throwable -> L13
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            Ve.C r3 = r2.f24180b
            r3.b(r2)
            return
        L21:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r2
    }

    public final void d(java.lang.Object r1) {
            r0 = this;
            Ve.F r0 = r0.f24187a
            r0.s(r1)
            return
    }
}
