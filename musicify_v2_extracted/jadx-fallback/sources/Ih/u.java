package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u<T, R> extends p522zh.c<R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f7817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.g<? super T, ? extends zk.a<? extends R>> f7818c;

    public u(T r1, Dh.g<? super T, ? extends zk.a<? extends R>> r2) {
            r0 = this;
            r0.<init>()
            r0.f7817b = r1
            r0.f7818c = r2
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r2) {
            r1 = this;
            Dh.g<? super T, ? extends zk.a<? extends R>> r0 = r1.f7818c     // Catch: java.lang.Throwable -> L39
            T r1 = r1.f7817b     // Catch: java.lang.Throwable -> L39
            java.lang.Object r1 = r0.mo3apply(r1)     // Catch: java.lang.Throwable -> L39
            java.lang.String r0 = "The mapper returned a null Publisher"
            java.util.Objects.requireNonNull(r1, r0)     // Catch: java.lang.Throwable -> L39
            zk.a r1 = (zk.a) r1     // Catch: java.lang.Throwable -> L39
            boolean r0 = r1 instanceof Dh.i
            if (r0 == 0) goto L35
            Dh.i r1 = (Dh.i) r1     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L2d
            if (r1 != 0) goto L24
            Qh.d r1 = Qh.d.INSTANCE
            r2.d(r1)
            r2.b()
            return
        L24:
            Qh.e r0 = new Qh.e
            r0.<init>(r2, r1)
            r2.d(r0)
            return
        L2d:
            r1 = move-exception
            Bh.b.j(r1)
            Qh.d.a(r1, r2)
            return
        L35:
            r1.a(r2)
            return
        L39:
            r1 = move-exception
            Bh.b.j(r1)
            Qh.d.a(r1, r2)
            return
    }
}
