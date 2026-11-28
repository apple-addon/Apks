package Mh;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i<T, R> extends p522zh.m<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super T, ? extends p522zh.q<? extends R>> f12551b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> extends AtomicReference<Ah.b> implements p522zh.o<T>, Ah.b {
        private static final long serialVersionUID = 3258103020495908596L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super R> f12552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends p522zh.q<? extends R>> f12553b;

        /* JADX INFO: renamed from: Mh.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0121a<R> implements p522zh.o<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a f12554a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final p522zh.o<? super R> f12555b;

            public C0121a(a aVar, p522zh.o oVar) {
                this.f12554a = aVar;
                this.f12555b = oVar;
            }

            @Override // p522zh.o
            public final void a(Ah.b bVar) {
                Eh.b.n(this.f12554a, bVar);
            }

            @Override // p522zh.o
            public final void onError(Throwable th2) {
                this.f12555b.onError(th2);
            }

            @Override // p522zh.o, Ve.g
            public final void onSuccess(R r10) {
                this.f12555b.onSuccess(r10);
            }
        }

        public a(p522zh.o<? super R> oVar, Dh.g<? super T, ? extends p522zh.q<? extends R>> gVar) {
            this.f12552a = oVar;
            this.f12553b = gVar;
        }

        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            if (Eh.b.o(this, bVar)) {
                this.f12552a.a(this);
            }
        }

        @Override // Ah.b
        public final void dispose() {
            Eh.b.a(this);
        }

        @Override // Ah.b
        public final boolean e() {
            return Eh.b.g(get());
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
            this.f12552a.onError(th2);
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T t9) {
            p522zh.o<? super R> oVar = this.f12552a;
            try {
                p522zh.q<? extends R> qVarMo3apply = this.f12553b.mo3apply(t9);
                Objects.requireNonNull(qVarMo3apply, "The single returned by the mapper is null");
                p522zh.q<? extends R> qVar = qVarMo3apply;
                if (e()) {
                    return;
                }
                qVar.b(new C0121a(this, oVar));
            } catch (Throwable th2) {
                Bh.b.j(th2);
                oVar.onError(th2);
            }
        }
    }

    public i(p522zh.m mVar, Dh.g gVar) {
        this.f12551b = gVar;
        this.f12550a = mVar;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super R> oVar) {
        this.f12550a.b(new a(oVar, this.f12551b));
    }
}
