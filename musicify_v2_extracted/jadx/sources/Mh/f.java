package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G6.i f12541b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final G6.i f12543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f12544c;

        public a(p522zh.o oVar, G6.i iVar) {
            this.f12542a = oVar;
            this.f12543b = iVar;
        }

        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            p522zh.o<? super T> oVar = this.f12542a;
            try {
                this.f12543b.accept(bVar);
                oVar.a(bVar);
            } catch (Throwable th2) {
                Bh.b.j(th2);
                this.f12544c = true;
                bVar.dispose();
                oVar.a(Eh.c.INSTANCE);
                oVar.onError(th2);
            }
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
            if (this.f12544c) {
                Vh.a.a(th2);
            } else {
                this.f12542a.onError(th2);
            }
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T t9) {
            if (this.f12544c) {
                return;
            }
            this.f12542a.onSuccess(t9);
        }
    }

    public f(p522zh.m mVar, G6.i iVar) {
        this.f12540a = mVar;
        this.f12541b = iVar;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        this.f12540a.b(new a(oVar, this.f12541b));
    }
}
