package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G6.j f12546b;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements p522zh.o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12547a;

        public a(p522zh.o<? super T> oVar) {
            this.f12547a = oVar;
        }

        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            this.f12547a.a(bVar);
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
            try {
                g.this.f12546b.run();
            } catch (Throwable th3) {
                Bh.b.j(th3);
                th2 = new Bh.a(th2, th3);
            }
            this.f12547a.onError(th2);
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T t9) {
            p522zh.o<? super T> oVar = this.f12547a;
            try {
                g.this.f12546b.run();
                oVar.onSuccess(t9);
            } catch (Throwable th2) {
                Bh.b.j(th2);
                oVar.onError(th2);
            }
        }
    }

    public g(p522zh.m mVar, G6.j jVar) {
        this.f12545a = mVar;
        this.f12546b = jVar;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        this.f12545a.b(new a(oVar));
    }
}
