package Kh;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f11069b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f11071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ah.b f11072c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f11073d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f11074e;

        public a(p522zh.k kVar, boolean z10) {
            this.f11070a = kVar;
            this.f11071b = z10;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f11072c, bVar)) {
                this.f11072c = bVar;
                this.f11070a.a(this);
            }
        }

        @Override // p522zh.k
        public final void b() {
            if (this.f11074e) {
                return;
            }
            this.f11074e = true;
            p522zh.k<? super T> kVar = this.f11070a;
            if (this.f11071b) {
                kVar.onError(new NoSuchElementException());
            } else {
                kVar.b();
            }
        }

        @Override // p522zh.k
        public final void c(T t9) {
            if (this.f11074e) {
                return;
            }
            long j10 = this.f11073d;
            if (j10 != 0) {
                this.f11073d = j10 + 1;
                return;
            }
            this.f11074e = true;
            this.f11072c.dispose();
            p522zh.k<? super T> kVar = this.f11070a;
            kVar.c(t9);
            kVar.b();
        }

        @Override // Ah.b
        public final void dispose() {
            this.f11072c.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f11072c.e();
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            if (this.f11074e) {
                Vh.a.a(th2);
            } else {
                this.f11074e = true;
                this.f11070a.onError(th2);
            }
        }
    }

    public g(j jVar) {
        super(jVar);
        this.f11069b = true;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        this.f11025a.d(new a(kVar, this.f11069b));
    }
}
