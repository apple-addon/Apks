package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.e<? super Throwable> f12537b;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements p522zh.o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12538a;

        public a(p522zh.o<? super T> oVar) {
            this.f12538a = oVar;
        }

        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            this.f12538a.a(bVar);
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
            try {
                e.this.f12537b.accept(th2);
            } catch (Throwable th3) {
                Bh.b.j(th3);
                th2 = new Bh.a(th2, th3);
            }
            this.f12538a.onError(th2);
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T t9) {
            this.f12538a.onSuccess(t9);
        }
    }

    public e(p522zh.m mVar, Dh.e eVar) {
        this.f12536a = mVar;
        this.f12537b = eVar;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        this.f12536a.b(new a(oVar));
    }
}
