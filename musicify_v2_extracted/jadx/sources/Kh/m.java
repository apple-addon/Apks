package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m<T> extends p522zh.i<T> implements Dh.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.library.a f11111a;

    public m(com.apple.android.music.library.a aVar) {
        this.f11111a = aVar;
    }

    @Override // Dh.i
    public final T get() throws Throwable {
        T t9 = (T) this.f11111a.call();
        Rh.f.a aVar = Rh.f.f18301a;
        return t9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        Hh.g gVar = new Hh.g(kVar);
        kVar.a(gVar);
        if (gVar.e()) {
            return;
        }
        try {
            Object objCall = this.f11111a.call();
            Rh.f.a aVar = Rh.f.f18301a;
            gVar.d(objCall);
        } catch (Throwable th2) {
            Bh.b.j(th2);
            if (gVar.e()) {
                Vh.a.a(th2);
            } else {
                kVar.onError(th2);
            }
        }
    }
}
