package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super java.lang.Throwable, ? extends T> f12569b;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements p522zh.o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.n f12571b;

        public a(Mh.n r1, p522zh.o<? super T> r2) {
                r0 = this;
                r0.<init>()
                r0.f12571b = r1
                r0.f12570a = r2
                return
        }

        @Override // p522zh.o
        public final void a(Ah.b r1) {
                r0 = this;
                zh.o<? super T> r0 = r0.f12570a
                r0.a(r1)
                return
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r3) {
                r2 = this;
                Mh.n r0 = r2.f12571b
                Dh.g<? super java.lang.Throwable, ? extends T> r0 = r0.f12569b
                zh.o<? super T> r2 = r2.f12570a
                if (r0 == 0) goto L1e
                java.lang.Object r0 = r0.mo3apply(r3)     // Catch: java.lang.Throwable -> Ld
                goto L1f
            Ld:
                r0 = move-exception
                Bh.b.j(r0)
                Bh.a r1 = new Bh.a
                java.lang.Throwable[] r3 = new java.lang.Throwable[]{r3, r0}
                r1.<init>(r3)
                r2.onError(r1)
                return
            L1e:
                r0 = 0
            L1f:
                if (r0 != 0) goto L2f
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                java.lang.String r1 = "Value supplied was null"
                r0.<init>(r1)
                r0.initCause(r3)
                r2.onError(r0)
                return
            L2f:
                r2.onSuccess(r0)
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T r1) {
                r0 = this;
                zh.o<? super T> r0 = r0.f12570a
                r0.onSuccess(r1)
                return
        }
    }

    public n(p522zh.m r1, Dh.g r2) {
            r0 = this;
            r0.<init>()
            r0.f12568a = r1
            r0.f12569b = r2
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r2) {
            r1 = this;
            Mh.n$a r0 = new Mh.n$a
            r0.<init>(r1, r2)
            zh.m r1 = r1.f12568a
            r1.b(r0)
            return
    }
}
