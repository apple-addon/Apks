package Ih;

import J3.C1352n;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<T> extends b<T, T> implements Dh.e<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.e<? super T> f7773c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicLong implements p522zh.f<T>, zk.c {
        private static final long serialVersionUID = -6246093802440953054L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.f f7774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.e<? super T> f7775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public zk.c f7776c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f7777d;

        public a(p522zh.f fVar, Dh.e eVar) {
            this.f7774a = fVar;
            this.f7775b = eVar;
        }

        @Override // zk.b
        public final void b() {
            if (this.f7777d) {
                return;
            }
            this.f7777d = true;
            this.f7774a.b();
        }

        @Override // zk.b
        public final void c(T t9) {
            if (this.f7777d) {
                return;
            }
            if (get() != 0) {
                this.f7774a.c(t9);
                com.apple.android.music.library3.librarypin.q.m(this, 1L);
                return;
            }
            try {
                this.f7775b.accept(t9);
            } catch (Throwable th2) {
                Bh.b.j(th2);
                cancel();
                onError(th2);
            }
        }

        @Override // zk.c
        public final void cancel() {
            this.f7776c.cancel();
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            if (Qh.g.n(this.f7776c, cVar)) {
                this.f7776c = cVar;
                this.f7774a.d(this);
                cVar.s(Long.MAX_VALUE);
            }
        }

        @Override // zk.b
        public final void onError(Throwable th2) {
            if (this.f7777d) {
                Vh.a.a(th2);
            } else {
                this.f7777d = true;
                this.f7774a.onError(th2);
            }
        }

        @Override // zk.c
        public final void s(long j10) {
            if (Qh.g.g(j10)) {
                com.apple.android.music.library3.librarypin.q.d(this, j10);
            }
        }
    }

    public o(k kVar) {
        super(kVar);
        this.f7773c = this;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        this.f7640b.g(new a(fVar, this.f7773c));
    }

    public o(p pVar, C1352n c1352n) {
        super(pVar);
        this.f7773c = c1352n;
    }

    @Override // Dh.e
    public final void accept(T t9) {
    }
}
