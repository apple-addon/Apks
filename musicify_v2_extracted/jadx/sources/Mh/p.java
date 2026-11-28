package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p<T> extends p522zh.c<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p522zh.m f12577b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Qh.c<T> implements p522zh.o<T> {
        private static final long serialVersionUID = 187782011903685568L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ah.b f12578c;

        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f12578c, bVar)) {
                this.f12578c = bVar;
                this.f15858a.d(this);
            }
        }

        @Override // zk.c
        public final void cancel() {
            set(4);
            this.f15859b = null;
            this.f12578c.dispose();
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
            this.f15858a.onError(th2);
        }
    }

    public p(p522zh.m mVar) {
        this.f12577b = mVar;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        this.f12577b.b(new a(fVar));
    }
}
