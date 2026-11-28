package Ih;

import C3.J;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q<T> extends b<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.g<? super Throwable, ? extends zk.a<? extends T>> f7778c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Qh.f implements p522zh.f<T> {
        private static final long serialVersionUID = 4063763155303814625L;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final p522zh.f f7779h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Dh.g<? super Throwable, ? extends zk.a<? extends T>> f7780j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f7781k;
        public boolean l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public long f7782x;

        public a(p522zh.f fVar, Dh.g gVar) {
            this.f7779h = fVar;
            this.f7780j = gVar;
        }

        @Override // zk.b
        public final void b() {
            if (this.l) {
                return;
            }
            this.l = true;
            this.f7781k = true;
            this.f7779h.b();
        }

        @Override // zk.b
        public final void c(T t9) {
            if (this.l) {
                return;
            }
            if (!this.f7781k) {
                this.f7782x++;
            }
            this.f7779h.c(t9);
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            if (this.f15867f) {
                cVar.cancel();
                return;
            }
            Objects.requireNonNull(cVar, "s is null");
            if (get() != 0 || !compareAndSet(0, 1)) {
                this.f15864c.getAndSet(cVar);
                a();
                return;
            }
            this.f15862a = cVar;
            long j10 = this.f15863b;
            if (decrementAndGet() != 0) {
                e();
            }
            if (j10 != 0) {
                cVar.s(j10);
            }
        }

        @Override // zk.b
        public final void onError(Throwable th2) {
            boolean z10 = this.f7781k;
            p522zh.f fVar = this.f7779h;
            if (z10) {
                if (this.l) {
                    Vh.a.a(th2);
                    return;
                } else {
                    fVar.onError(th2);
                    return;
                }
            }
            this.f7781k = true;
            try {
                zk.a<? extends T> aVarMo3apply = this.f7780j.mo3apply(th2);
                Objects.requireNonNull(aVarMo3apply, "The nextSupplier returned a null Publisher");
                zk.a<? extends T> aVar = aVarMo3apply;
                long j10 = this.f7782x;
                long j11 = 0;
                if (j10 != 0 && !this.f15868g) {
                    if (get() == 0 && compareAndSet(0, 1)) {
                        long j12 = this.f15863b;
                        if (j12 != Long.MAX_VALUE) {
                            long j13 = j12 - j10;
                            if (j13 < 0) {
                                Vh.a.a(new Bh.e(J.b(j13, "More produced than requested: ")));
                            } else {
                                j11 = j13;
                            }
                            this.f15863b = j11;
                        }
                        if (decrementAndGet() != 0) {
                            e();
                        }
                    } else {
                        com.apple.android.music.library3.librarypin.q.d(this.f15866e, j10);
                        a();
                    }
                }
                aVar.a(this);
            } catch (Throwable th3) {
                Bh.b.j(th3);
                fVar.onError(new Bh.a(th2, th3));
            }
        }
    }

    public q(p522zh.c<T> cVar, Dh.g<? super Throwable, ? extends zk.a<? extends T>> gVar) {
        super(cVar);
        this.f7778c = gVar;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        a aVar = new a(fVar, this.f7778c);
        fVar.d(aVar);
        this.f7640b.g(aVar);
    }
}
