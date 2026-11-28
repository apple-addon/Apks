package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q<T> extends p522zh.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12579a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Hh.g<T> implements p522zh.o<T> {
        private static final long serialVersionUID = 3786543492451018833L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ah.b f12580c;

        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f12580c, bVar)) {
                this.f12580c = bVar;
                this.f6321a.a(this);
            }
        }

        @Override // Hh.g, Ah.b
        public final void dispose() {
            super.dispose();
            this.f12580c.dispose();
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
            if ((get() & 54) != 0) {
                Vh.a.a(th2);
            } else {
                lazySet(2);
                this.f6321a.onError(th2);
            }
        }
    }

    public q(p522zh.m mVar) {
        this.f12579a = mVar;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        this.f12579a.b(new a(kVar));
    }
}
