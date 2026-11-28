package Mh;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.a f12533b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<Dh.a> implements p522zh.o<T>, Ah.b {
        private static final long serialVersionUID = -8583764624474935784L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Ah.b f12535b;

        public a(p522zh.o<? super T> oVar, Dh.a aVar) {
            this.f12534a = oVar;
            lazySet(aVar);
        }

        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f12535b, bVar)) {
                this.f12535b = bVar;
                this.f12534a.a(this);
            }
        }

        @Override // Ah.b
        public final void dispose() {
            Dh.a andSet = getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.run();
                } catch (Throwable th2) {
                    Bh.b.j(th2);
                    Vh.a.a(th2);
                }
                this.f12535b.dispose();
            }
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f12535b.e();
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
            this.f12534a.onError(th2);
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T t9) {
            this.f12534a.onSuccess(t9);
        }
    }

    public d(p522zh.m mVar, Dh.a aVar) {
        this.f12532a = mVar;
        this.f12533b = aVar;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        this.f12532a.b(new a(oVar, this.f12533b));
    }
}
