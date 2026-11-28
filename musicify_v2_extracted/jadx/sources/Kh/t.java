package Kh;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.i f11146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f11147b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f11148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Boolean f11149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ah.b f11150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public T f11151d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f11152e;

        public a(p522zh.o oVar, Boolean bool) {
            this.f11148a = oVar;
            this.f11149b = bool;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f11150c, bVar)) {
                this.f11150c = bVar;
                this.f11148a.a(this);
            }
        }

        @Override // p522zh.k
        public final void b() {
            if (this.f11152e) {
                return;
            }
            this.f11152e = true;
            Boolean bool = this.f11151d;
            this.f11151d = null;
            if (bool == null) {
                bool = this.f11149b;
            }
            p522zh.o<? super T> oVar = this.f11148a;
            if (bool != null) {
                oVar.onSuccess(bool);
            } else {
                oVar.onError(new NoSuchElementException());
            }
        }

        @Override // p522zh.k
        public final void c(T t9) {
            if (this.f11152e) {
                return;
            }
            if (this.f11151d == null) {
                this.f11151d = t9;
                return;
            }
            this.f11152e = true;
            this.f11150c.dispose();
            this.f11148a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // Ah.b
        public final void dispose() {
            this.f11150c.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f11150c.e();
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            if (this.f11152e) {
                Vh.a.a(th2);
            } else {
                this.f11152e = true;
                this.f11148a.onError(th2);
            }
        }
    }

    public t(p522zh.i iVar, Boolean bool) {
        this.f11146a = iVar;
        this.f11147b = bool;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        this.f11146a.d(new a(oVar, this.f11147b));
    }
}
