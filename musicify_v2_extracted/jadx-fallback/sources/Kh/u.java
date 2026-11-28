package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Oh.f f11153b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements p522zh.k<T>, Ah.b {
        private static final long serialVersionUID = 8094547886072529208L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReference<Ah.b> f11155b;

        public a(p522zh.k<? super T> r1) {
                r0 = this;
                r0.<init>()
                r0.f11154a = r1
                java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
                r1.<init>()
                r0.f11155b = r1
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r1) {
                r0 = this;
                java.util.concurrent.atomic.AtomicReference<Ah.b> r0 = r0.f11155b
                Eh.b.o(r0, r1)
                return
        }

        @Override // p522zh.k
        public final void b() {
                r0 = this;
                zh.k<? super T> r0 = r0.f11154a
                r0.b()
                return
        }

        @Override // p522zh.k
        public final void c(T r1) {
                r0 = this;
                zh.k<? super T> r0 = r0.f11154a
                r0.c(r1)
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                java.util.concurrent.atomic.AtomicReference<Ah.b> r0 = r1.f11155b
                Eh.b.a(r0)
                Eh.b.a(r1)
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                java.lang.Object r0 = r0.get()
                Ah.b r0 = (Ah.b) r0
                boolean r0 = Eh.b.g(r0)
                return r0
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                zh.k<? super T> r0 = r0.f11154a
                r0.onError(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Kh.u.a<T> f11156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Kh.u f11157b;

        public b(Kh.u r1, Kh.u.a<T> r2) {
                r0 = this;
                r0.<init>()
                r0.f11157b = r1
                r0.f11156a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                Kh.u r0 = r1.f11157b
                zh.j<T> r0 = r0.f11025a
                Kh.u$a<T> r1 = r1.f11156a
                r0.d(r1)
                return
        }
    }

    public u(p522zh.i r1, Oh.f r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f11153b = r2
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r2) {
            r1 = this;
            Kh.u$a r0 = new Kh.u$a
            r0.<init>(r2)
            r2.a(r0)
            Kh.u$b r2 = new Kh.u$b
            r2.<init>(r1, r0)
            Oh.f r1 = r1.f11153b
            Ah.b r1 = r1.c(r2)
            Eh.b.o(r0, r1)
            return
    }
}
