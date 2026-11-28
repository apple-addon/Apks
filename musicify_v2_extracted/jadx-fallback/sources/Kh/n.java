package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n<T> extends p522zh.i<T> implements Th.e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f11112a;

    public n(T r1) {
            r0 = this;
            r0.<init>()
            r0.f11112a = r1
            return
    }

    @Override // Dh.i
    public final T get() {
            r0 = this;
            T r0 = r0.f11112a
            return r0
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r2) {
            r1 = this;
            Kh.s$a r0 = new Kh.s$a
            T r1 = r1.f11112a
            r0.<init>(r2, r1)
            r2.a(r0)
            r0.run()
            return
    }
}
