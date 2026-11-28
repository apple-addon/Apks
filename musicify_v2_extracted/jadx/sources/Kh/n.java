package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n<T> extends p522zh.i<T> implements Th.e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f11112a;

    public n(T t9) {
        this.f11112a = t9;
    }

    @Override // Dh.i
    public final T get() {
        return this.f11112a;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        s.a aVar = new s.a(kVar, this.f11112a);
        kVar.a(aVar);
        aVar.run();
    }
}
