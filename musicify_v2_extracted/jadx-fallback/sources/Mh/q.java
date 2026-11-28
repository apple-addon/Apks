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
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f12580c
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f12580c = r2
                zh.k<? super T> r2 = r1.f6321a
                r2.a(r1)
            Lf:
                return
        }

        @Override // Hh.g, Ah.b
        public final void dispose() {
                r0 = this;
                super.dispose()
                Ah.b r0 = r0.f12580c
                r0.dispose()
                return
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                int r0 = r1.get()
                r0 = r0 & 54
                if (r0 == 0) goto Lc
                Vh.a.a(r2)
                return
            Lc:
                r0 = 2
                r1.lazySet(r0)
                zh.k<? super T> r1 = r1.f6321a
                r1.onError(r2)
                return
        }
    }

    public q(p522zh.m r1) {
            r0 = this;
            r0.<init>()
            r0.f12579a = r1
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r2) {
            r1 = this;
            Mh.q$a r0 = new Mh.q$a
            r0.<init>(r2)
            zh.m r1 = r1.f12579a
            r1.b(r0)
            return
    }
}
