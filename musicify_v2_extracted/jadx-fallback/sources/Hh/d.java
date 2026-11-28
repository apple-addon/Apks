package Hh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<T> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements p522zh.o<T>, Ah.b {
    private static final long serialVersionUID = 4943102778943297569L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G8.x.d f6314a;

    public d(G8.x.d r1) {
            r0 = this;
            r0.<init>()
            r0.f6314a = r1
            return
    }

    @Override // p522zh.o
    public final void a(Ah.b r1) {
            r0 = this;
            Eh.b.o(r0, r1)
            return
    }

    @Override // Ah.b
    public final void dispose() {
            r0 = this;
            Eh.b.a(r0)
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r1 = this;
            java.lang.Object r1 = r1.get()
            Eh.b r0 = Eh.b.DISPOSED
            if (r1 != r0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // p522zh.o
    public final void onError(java.lang.Throwable r2) {
            r1 = this;
            Eh.b r0 = Eh.b.DISPOSED     // Catch: java.lang.Throwable -> Lc
            r1.lazySet(r0)     // Catch: java.lang.Throwable -> Lc
            G8.x$d r1 = r1.f6314a     // Catch: java.lang.Throwable -> Lc
            r0 = 0
            r1.a(r2, r0)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r1 = move-exception
            Bh.b.j(r1)
            Bh.a r0 = new Bh.a
            java.lang.Throwable[] r1 = new java.lang.Throwable[]{r2, r1}
            r0.<init>(r1)
            Vh.a.a(r0)
            return
    }

    @Override // p522zh.o, Ve.g
    public final void onSuccess(T r2) {
            r1 = this;
            Eh.b r0 = Eh.b.DISPOSED     // Catch: java.lang.Throwable -> Lc
            r1.lazySet(r0)     // Catch: java.lang.Throwable -> Lc
            G8.x$d r1 = r1.f6314a     // Catch: java.lang.Throwable -> Lc
            r0 = 0
            r1.a(r0, r2)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r1 = move-exception
            Bh.b.j(r1)
            Vh.a.a(r1)
            return
    }
}
