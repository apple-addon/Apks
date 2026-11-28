package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G6.j f12546b;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements p522zh.o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.g f12548b;

        public a(Mh.g r1, p522zh.o<? super T> r2) {
                r0 = this;
                r0.<init>()
                r0.f12548b = r1
                r0.f12547a = r2
                return
        }

        @Override // p522zh.o
        public final void a(Ah.b r1) {
                r0 = this;
                zh.o<? super T> r0 = r0.f12547a
                r0.a(r1)
                return
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r3) {
                r2 = this;
                Mh.g r0 = r2.f12548b     // Catch: java.lang.Throwable -> L8
                G6.j r0 = r0.f12546b     // Catch: java.lang.Throwable -> L8
                r0.run()     // Catch: java.lang.Throwable -> L8
                goto L16
            L8:
                r0 = move-exception
                Bh.b.j(r0)
                Bh.a r1 = new Bh.a
                java.lang.Throwable[] r3 = new java.lang.Throwable[]{r3, r0}
                r1.<init>(r3)
                r3 = r1
            L16:
                zh.o<? super T> r2 = r2.f12547a
                r2.onError(r3)
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T r2) {
                r1 = this;
                zh.o<? super T> r0 = r1.f12547a
                Mh.g r1 = r1.f12548b     // Catch: java.lang.Throwable -> Ld
                G6.j r1 = r1.f12546b     // Catch: java.lang.Throwable -> Ld
                r1.run()     // Catch: java.lang.Throwable -> Ld
                r0.onSuccess(r2)
                return
            Ld:
                r1 = move-exception
                Bh.b.j(r1)
                r0.onError(r1)
                return
        }
    }

    public g(p522zh.m r1, G6.j r2) {
            r0 = this;
            r0.<init>()
            r0.f12545a = r1
            r0.f12546b = r2
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r2) {
            r1 = this;
            Mh.g$a r0 = new Mh.g$a
            r0.<init>(r1, r2)
            zh.m r1 = r1.f12545a
            r1.b(r0)
            return
    }
}
