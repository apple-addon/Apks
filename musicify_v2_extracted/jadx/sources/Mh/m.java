package Mh;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p522zh.l f12563b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<Ah.b> implements p522zh.o<T>, Ah.b, Runnable {
        private static final long serialVersionUID = 3528003840217436037L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p522zh.l f12565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f12566c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Throwable f12567d;

        public a(p522zh.o<? super T> oVar, p522zh.l lVar) {
            this.f12564a = oVar;
            this.f12565b = lVar;
        }

        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            if (Eh.b.o(this, bVar)) {
                this.f12564a.a(this);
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
            this.f12567d = th2;
            Eh.b.n(this, this.f12565b.c(this));
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T t9) {
            this.f12566c = t9;
            Eh.b.n(this, this.f12565b.c(this));
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th2 = this.f12567d;
            p522zh.o<? super T> oVar = this.f12564a;
            if (th2 != null) {
                oVar.onError(th2);
            } else {
                oVar.onSuccess(this.f12566c);
            }
        }
    }

    public m(p522zh.m mVar, p522zh.l lVar) {
        this.f12562a = mVar;
        this.f12563b = lVar;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        this.f12562a.b(new a(oVar, this.f12563b));
    }
}
