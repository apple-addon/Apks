package Kh;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<T> extends p522zh.m<T> implements Gh.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f11075a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f11076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Ah.b f11077b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f11078c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f11079d;

        public a(p522zh.o oVar) {
            this.f11076a = oVar;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f11077b, bVar)) {
                this.f11077b = bVar;
                this.f11076a.a(this);
            }
        }

        @Override // p522zh.k
        public final void b() {
            if (this.f11079d) {
                return;
            }
            this.f11079d = true;
            this.f11076a.onError(new NoSuchElementException());
        }

        @Override // p522zh.k
        public final void c(T t9) {
            if (this.f11079d) {
                return;
            }
            long j10 = this.f11078c;
            if (j10 != 0) {
                this.f11078c = j10 + 1;
                return;
            }
            this.f11079d = true;
            this.f11077b.dispose();
            this.f11076a.onSuccess(t9);
        }

        @Override // Ah.b
        public final void dispose() {
            this.f11077b.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f11077b.e();
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            if (this.f11079d) {
                Vh.a.a(th2);
            } else {
                this.f11079d = true;
                this.f11076a.onError(th2);
            }
        }
    }

    public h(j jVar) {
        this.f11075a = jVar;
    }

    @Override // Gh.c
    public final g a() {
        return new g(this.f11075a);
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        this.f11075a.d(new a(oVar));
    }
}
