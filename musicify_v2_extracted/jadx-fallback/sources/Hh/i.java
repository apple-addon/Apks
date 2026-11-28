package Hh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i<T> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements p522zh.k<T>, Ah.b {
    private static final long serialVersionUID = -7251123623727029452L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dh.e<? super T> f6327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.e<? super java.lang.Throwable> f6328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fh.a.d f6329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fh.a.e f6330d;

    public i(Dh.e r3, Dh.e r4) {
            r2 = this;
            Fh.a$d r0 = Fh.a.f4430c
            Fh.a$e r1 = Fh.a.f4431d
            r2.<init>()
            r2.f6327a = r3
            r2.f6328b = r4
            r2.f6329c = r0
            r2.f6330d = r1
            return
    }

    @Override // p522zh.k
    public final void a(Ah.b r2) {
            r1 = this;
            boolean r0 = Eh.b.o(r1, r2)
            if (r0 == 0) goto L16
            Fh.a$e r0 = r1.f6330d     // Catch: java.lang.Throwable -> Lc
            r0.getClass()     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            Bh.b.j(r0)
            r2.dispose()
            r1.onError(r0)
        L16:
            return
    }

    @Override // p522zh.k
    public final void b() {
            r1 = this;
            boolean r0 = r1.e()
            if (r0 != 0) goto L18
            Eh.b r0 = Eh.b.DISPOSED
            r1.lazySet(r0)
            Fh.a$d r1 = r1.f6329c     // Catch: java.lang.Throwable -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> L11
            return
        L11:
            r1 = move-exception
            Bh.b.j(r1)
            Vh.a.a(r1)
        L18:
            return
    }

    @Override // p522zh.k
    public final void c(T r2) {
            r1 = this;
            boolean r0 = r1.e()
            if (r0 != 0) goto L1c
            Dh.e<? super T> r0 = r1.f6327a     // Catch: java.lang.Throwable -> Lc
            r0.accept(r2)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r2 = move-exception
            Bh.b.j(r2)
            java.lang.Object r0 = r1.get()
            Ah.b r0 = (Ah.b) r0
            r0.dispose()
            r1.onError(r2)
        L1c:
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

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r2) {
            r1 = this;
            boolean r0 = r1.e()
            if (r0 != 0) goto L22
            Eh.b r0 = Eh.b.DISPOSED
            r1.lazySet(r0)
            Dh.e<? super java.lang.Throwable> r1 = r1.f6328b     // Catch: java.lang.Throwable -> L11
            r1.accept(r2)     // Catch: java.lang.Throwable -> L11
            return
        L11:
            r1 = move-exception
            Bh.b.j(r1)
            Bh.a r0 = new Bh.a
            java.lang.Throwable[] r1 = new java.lang.Throwable[]{r2, r1}
            r0.<init>(r1)
            Vh.a.a(r0)
            return
        L22:
            Vh.a.a(r2)
            return
    }
}
