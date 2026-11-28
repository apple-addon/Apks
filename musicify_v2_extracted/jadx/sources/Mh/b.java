package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A6.h f12526a;

    public b(A6.h hVar) {
        this.f12526a = hVar;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        try {
            ((p522zh.q) this.f12526a.get()).b(oVar);
        } catch (Throwable th2) {
            Bh.b.j(th2);
            oVar.a(Eh.c.INSTANCE);
            oVar.onError(th2);
        }
    }
}
