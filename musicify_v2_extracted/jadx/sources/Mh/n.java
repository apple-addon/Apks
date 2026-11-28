package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super Throwable, ? extends T> f12569b;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements p522zh.o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12570a;

        public a(p522zh.o<? super T> oVar) {
            this.f12570a = oVar;
        }

        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            this.f12570a.a(bVar);
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
            T tMo3apply;
            Dh.g<? super Throwable, ? extends T> gVar = n.this.f12569b;
            p522zh.o<? super T> oVar = this.f12570a;
            if (gVar != null) {
                try {
                    tMo3apply = gVar.mo3apply(th2);
                } catch (Throwable th3) {
                    Bh.b.j(th3);
                    oVar.onError(new Bh.a(th2, th3));
                    return;
                }
            } else {
                tMo3apply = null;
            }
            if (tMo3apply != null) {
                oVar.onSuccess(tMo3apply);
                return;
            }
            NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
            nullPointerException.initCause(th2);
            oVar.onError(nullPointerException);
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T t9) {
            this.f12570a.onSuccess(t9);
        }
    }

    public n(p522zh.m mVar, Dh.g gVar) {
        this.f12568a = mVar;
        this.f12569b = gVar;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        this.f12568a.b(new a(oVar));
    }
}
