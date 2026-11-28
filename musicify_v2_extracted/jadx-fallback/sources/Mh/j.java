package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.Callable<? extends T> f12556a;

    public j(java.util.concurrent.Callable<? extends T> r1) {
            r0 = this;
            r0.<init>()
            r0.f12556a = r1
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r3) {
            r2 = this;
            Fh.a$g r0 = Fh.a.f4429b
            Ah.e r1 = new Ah.e
            r1.<init>(r0)
            r3.a(r1)
            boolean r0 = r1.e()
            if (r0 == 0) goto L11
            goto L37
        L11:
            java.util.concurrent.Callable<? extends T> r2 = r2.f12556a     // Catch: java.lang.Throwable -> L26
            java.lang.Object r2 = r2.call()     // Catch: java.lang.Throwable -> L26
            java.lang.String r0 = "The callable returned a null value"
            java.util.Objects.requireNonNull(r2, r0)     // Catch: java.lang.Throwable -> L26
            boolean r0 = r1.e()
            if (r0 != 0) goto L37
            r3.onSuccess(r2)
            return
        L26:
            r2 = move-exception
            Bh.b.j(r2)
            boolean r0 = r1.e()
            if (r0 != 0) goto L34
            r3.onError(r2)
            goto L37
        L34:
            Vh.a.a(r2)
        L37:
            return
    }
}
