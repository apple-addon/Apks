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
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f12578c
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f12578c = r2
                zh.f r2 = r1.f15858a
                r2.d(r1)
            Lf:
                return
        }

        @Override // zk.c
        public final void cancel() {
                r1 = this;
                r0 = 4
                r1.set(r0)
                r0 = 0
                r1.f15859b = r0
                Ah.b r1 = r1.f12578c
                r1.dispose()
                return
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                zh.f r0 = r0.f15858a
                r0.onError(r1)
                return
        }
    }

    public p(p522zh.m r1) {
            r0 = this;
            r0.<init>()
            r0.f12577b = r1
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r2) {
            r1 = this;
            Mh.p$a r0 = new Mh.p$a
            r0.<init>(r2)
            zh.m r1 = r1.f12577b
            r1.b(r0)
            return
    }
}
