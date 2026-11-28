package Mh;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l<T, R> extends p522zh.m<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super T, ? extends R> f12559b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> implements p522zh.o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super R> f12560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends R> f12561b;

        public a(p522zh.o<? super R> oVar, Dh.g<? super T, ? extends R> gVar) {
            this.f12560a = oVar;
            this.f12561b = gVar;
        }

        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            this.f12560a.a(bVar);
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
            this.f12560a.onError(th2);
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T t9) {
            try {
                R rMo3apply = this.f12561b.mo3apply(t9);
                Objects.requireNonNull(rMo3apply, "The mapper function returned a null value.");
                this.f12560a.onSuccess(rMo3apply);
            } catch (Throwable th2) {
                Bh.b.j(th2);
                onError(th2);
            }
        }
    }

    public l(p522zh.m mVar, Dh.g gVar) {
        this.f12558a = mVar;
        this.f12559b = gVar;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super R> oVar) {
        this.f12558a.b(new a(oVar, this.f12559b));
    }
}
