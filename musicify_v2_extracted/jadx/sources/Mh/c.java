package Mh;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.a f12528b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicInteger implements p522zh.o<T>, Ah.b {
        private static final long serialVersionUID = 4109457741734051389L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.a f12530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ah.b f12531c;

        public a(p522zh.o<? super T> oVar, Dh.a aVar) {
            this.f12529a = oVar;
            this.f12530b = aVar;
        }

        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f12531c, bVar)) {
                this.f12531c = bVar;
                this.f12529a.a(this);
            }
        }

        public final void b() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f12530b.run();
                } catch (Throwable th2) {
                    Bh.b.j(th2);
                    Vh.a.a(th2);
                }
            }
        }

        @Override // Ah.b
        public final void dispose() {
            this.f12531c.dispose();
            b();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f12531c.e();
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
            this.f12529a.onError(th2);
            b();
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T t9) {
            this.f12529a.onSuccess(t9);
            b();
        }
    }

    public c(p522zh.m mVar, Dh.a aVar) {
        this.f12527a = mVar;
        this.f12528b = aVar;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        this.f12527a.b(new a(oVar, this.f12528b));
    }
}
