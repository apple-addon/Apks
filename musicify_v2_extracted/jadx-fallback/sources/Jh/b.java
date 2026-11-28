package Jh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements p522zh.h<T>, Ah.b {
    private static final long serialVersionUID = -6076952298809384986L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dh.e<? super T> f9384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.e<? super java.lang.Throwable> f9385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fh.a.d f9386c;

    public b(Dh.e r2, Dh.e r3) {
            r1 = this;
            Fh.a$d r0 = Fh.a.f4430c
            r1.<init>()
            r1.f9384a = r2
            r1.f9385b = r3
            r1.f9386c = r0
            return
    }

    @Override // p522zh.h
    public final void a(Ah.b r1) {
            r0 = this;
            Eh.b.o(r0, r1)
            return
    }

    @Override // p522zh.h
    public final void b() {
            r1 = this;
            Eh.b r0 = Eh.b.DISPOSED
            r1.lazySet(r0)
            Fh.a$d r1 = r1.f9386c     // Catch: java.lang.Throwable -> Lb
            r1.getClass()     // Catch: java.lang.Throwable -> Lb
            return
        Lb:
            r1 = move-exception
            Bh.b.j(r1)
            Vh.a.a(r1)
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
            r0 = this;
            java.lang.Object r0 = r0.get()
            Ah.b r0 = (Ah.b) r0
            boolean r0 = Eh.b.g(r0)
            return r0
    }

    @Override // p522zh.h
    public final void onError(java.lang.Throwable r2) {
            r1 = this;
            Eh.b r0 = Eh.b.DISPOSED
            r1.lazySet(r0)
            Dh.e<? super java.lang.Throwable> r1 = r1.f9385b     // Catch: java.lang.Throwable -> Lb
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

    @Override // p522zh.h
    public final void onSuccess(T r2) {
            r1 = this;
            Eh.b r0 = Eh.b.DISPOSED
            r1.lazySet(r0)
            Dh.e<? super T> r1 = r1.f9384a     // Catch: java.lang.Throwable -> Lb
            r1.accept(r2)     // Catch: java.lang.Throwable -> Lb
            return
        Lb:
            r1 = move-exception
            Bh.b.j(r1)
            Vh.a.a(r1)
            return
    }
}
