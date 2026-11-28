package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super Throwable, ? extends p522zh.j<? extends T>> f11127b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.k<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super Throwable, ? extends p522zh.j<? extends T>> f11129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Eh.e f11130c = new Eh.e();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f11131d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f11132e;

        public a(p522zh.k<? super T> kVar, Dh.g<? super Throwable, ? extends p522zh.j<? extends T>> gVar) {
            this.f11128a = kVar;
            this.f11129b = gVar;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            Eh.e eVar = this.f11130c;
            eVar.getClass();
            Eh.b.n(eVar, bVar);
        }

        @Override // p522zh.k
        public final void b() {
            if (this.f11132e) {
                return;
            }
            this.f11132e = true;
            this.f11131d = true;
            this.f11128a.b();
        }

        @Override // p522zh.k
        public final void c(T t9) {
            if (this.f11132e) {
                return;
            }
            this.f11128a.c(t9);
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            boolean z10 = this.f11131d;
            p522zh.k<? super T> kVar = this.f11128a;
            if (z10) {
                if (this.f11132e) {
                    Vh.a.a(th2);
                    return;
                } else {
                    kVar.onError(th2);
                    return;
                }
            }
            this.f11131d = true;
            try {
                p522zh.j<? extends T> jVarMo3apply = this.f11129b.mo3apply(th2);
                if (jVarMo3apply != null) {
                    jVarMo3apply.d(this);
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(th2);
                kVar.onError(nullPointerException);
            } catch (Throwable th3) {
                Bh.b.j(th3);
                kVar.onError(new Bh.a(th2, th3));
            }
        }
    }

    public q(p522zh.i iVar, Dh.g gVar) {
        super(iVar);
        this.f11127b = gVar;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        a aVar = new a(kVar, this.f11127b);
        kVar.a(aVar.f11130c);
        this.f11025a.d(aVar);
    }
}
