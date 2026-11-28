package Jh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<T> extends p522zh.g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f9388a;

    public d(Throwable th2) {
        this.f9388a = th2;
    }

    @Override // p522zh.g
    public final void c(p522zh.h<? super T> hVar) {
        hVar.a(Eh.c.INSTANCE);
        hVar.onError(this.f9388a);
    }
}
