package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fh.a.i f12549a;

    public h(Fh.a.i iVar) {
        this.f12549a = iVar;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        try {
            th = this.f12549a.f4437a;
            Rh.f.a aVar = Rh.f.f18301a;
        } catch (Throwable th2) {
            th = th2;
            Bh.b.j(th);
        }
        oVar.a(Eh.c.INSTANCE);
        oVar.onError(th);
    }
}
