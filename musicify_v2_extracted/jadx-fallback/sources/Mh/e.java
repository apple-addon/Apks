package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.e<? super java.lang.Throwable> f12537b;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements p522zh.o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.e f12539b;

        public a(Mh.e r1, p522zh.o<? super T> r2) {
                r0 = this;
                r0.<init>()
                r0.f12539b = r1
                r0.f12538a = r2
                return
        }

        @Override // p522zh.o
        public final void a(Ah.b r1) {
                r0 = this;
                zh.o<? super T> r0 = r0.f12538a
                r0.a(r1)
                return
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r3) {
                r2 = this;
                Mh.e r0 = r2.f12539b     // Catch: java.lang.Throwable -> L8
                Dh.e<? super java.lang.Throwable> r0 = r0.f12537b     // Catch: java.lang.Throwable -> L8
                r0.accept(r3)     // Catch: java.lang.Throwable -> L8
                goto L16
            L8:
                r0 = move-exception
                Bh.b.j(r0)
                Bh.a r1 = new Bh.a
                java.lang.Throwable[] r3 = new java.lang.Throwable[]{r3, r0}
                r1.<init>(r3)
                r3 = r1
            L16:
                zh.o<? super T> r2 = r2.f12538a
                r2.onError(r3)
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T r1) {
                r0 = this;
                zh.o<? super T> r0 = r0.f12538a
                r0.onSuccess(r1)
                return
        }
    }

    public e(p522zh.m r1, Dh.e r2) {
            r0 = this;
            r0.<init>()
            r0.f12536a = r1
            r0.f12537b = r2
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r2) {
            r1 = this;
            Mh.e$a r0 = new Mh.e$a
            r0.<init>(r1, r2)
            zh.m r1 = r1.f12536a
            r1.b(r0)
            return
    }
}
