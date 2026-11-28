package Hh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f<T> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements p522zh.o<T>, Ah.b {
    private static final long serialVersionUID = -7012088219455310787L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dh.e<? super T> f6319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.e<? super java.lang.Throwable> f6320b;

    public f(Dh.e<? super T> r1, Dh.e<? super java.lang.Throwable> r2) {
            r0 = this;
            r0.<init>()
            r0.f6319a = r1
            r0.f6320b = r2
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
            Eh.b r0 = Eh.b.DISPOSED
            r1.lazySet(r0)
            Dh.e<? super java.lang.Throwable> r1 = r1.f6320b     // Catch: java.lang.Throwable -> Lb
            r1.accept(r2)     // Catch: java.lang.Throwable -> Lb
            return
        Lb:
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
            Eh.b r0 = Eh.b.DISPOSED
            r1.lazySet(r0)
            Dh.e<? super T> r1 = r1.f6319a     // Catch: java.lang.Throwable -> Lb
            r1.accept(r2)     // Catch: java.lang.Throwable -> Lb
            return
        Lb:
            r1 = move-exception
            Bh.b.j(r1)
            Vh.a.a(r1)
            return
    }
}
