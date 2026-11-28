package Kh;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Oh.f f11153b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<Ah.b> implements p522zh.k<T>, Ah.b {
        private static final long serialVersionUID = 8094547886072529208L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReference<Ah.b> f11155b = new AtomicReference<>();

        public a(p522zh.k<? super T> kVar) {
            this.f11154a = kVar;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            Eh.b.o(this.f11155b, bVar);
        }

        @Override // p522zh.k
        public final void b() {
            this.f11154a.b();
        }

        @Override // p522zh.k
        public final void c(T t9) {
            this.f11154a.c(t9);
        }

        @Override // Ah.b
        public final void dispose() {
            Eh.b.a(this.f11155b);
            Eh.b.a(this);
        }

        @Override // Ah.b
        public final boolean e() {
            return Eh.b.g(get());
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            this.f11154a.onError(th2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a<T> f11156a;

        public b(a<T> aVar) {
            this.f11156a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            u.this.f11025a.d(this.f11156a);
        }
    }

    public u(p522zh.i iVar, Oh.f fVar) {
        super(iVar);
        this.f11153b = fVar;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        a aVar = new a(kVar);
        kVar.a(aVar);
        Eh.b.o(aVar, this.f11153b.c(new b(aVar)));
    }
}
