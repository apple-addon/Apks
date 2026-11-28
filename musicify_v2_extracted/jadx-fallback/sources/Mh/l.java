package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l<T, R> extends p522zh.m<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super T, ? extends R> f12559b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> implements p522zh.o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super R> f12560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends R> f12561b;

        public a(p522zh.o<? super R> r1, Dh.g<? super T, ? extends R> r2) {
                r0 = this;
                r0.<init>()
                r0.f12560a = r1
                r0.f12561b = r2
                return
        }

        @Override // p522zh.o
        public final void a(Ah.b r1) {
                r0 = this;
                zh.o<? super R> r0 = r0.f12560a
                r0.a(r1)
                return
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                zh.o<? super R> r0 = r0.f12560a
                r0.onError(r1)
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T r2) {
                r1 = this;
                Dh.g<? super T, ? extends R> r0 = r1.f12561b     // Catch: java.lang.Throwable -> L11
                java.lang.Object r2 = r0.mo3apply(r2)     // Catch: java.lang.Throwable -> L11
                java.lang.String r0 = "The mapper function returned a null value."
                java.util.Objects.requireNonNull(r2, r0)     // Catch: java.lang.Throwable -> L11
                zh.o<? super R> r1 = r1.f12560a
                r1.onSuccess(r2)
                return
            L11:
                r2 = move-exception
                Bh.b.j(r2)
                r1.onError(r2)
                return
        }
    }

    public l(p522zh.m r1, Dh.g r2) {
            r0 = this;
            r0.<init>()
            r0.f12558a = r1
            r0.f12559b = r2
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super R> r3) {
            r2 = this;
            Mh.l$a r0 = new Mh.l$a
            Dh.g<? super T, ? extends R> r1 = r2.f12559b
            r0.<init>(r3, r1)
            zh.m r2 = r2.f12558a
            r2.b(r0)
            return
    }
}
