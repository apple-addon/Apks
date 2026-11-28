package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<T, U> extends Kh.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super T, ? extends U> f11113b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U> extends Hh.a<T, U> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Dh.g<? super T, ? extends U> f11114e;

        public a(p522zh.k<? super U> r1, Dh.g<? super T, ? extends U> r2) {
                r0 = this;
                r0.<init>(r1)
                r0.f11114e = r2
                return
        }

        @Override // p522zh.k
        public final void c(T r3) {
                r2 = this;
                boolean r0 = r2.f6313d
                if (r0 == 0) goto L5
                goto L22
            L5:
                zh.k<? super R> r0 = r2.f6310a
                Dh.g<? super T, ? extends U> r1 = r2.f11114e     // Catch: java.lang.Throwable -> L16
                java.lang.Object r3 = r1.mo3apply(r3)     // Catch: java.lang.Throwable -> L16
                java.lang.String r1 = "The mapper function returned a null value."
                java.util.Objects.requireNonNull(r3, r1)     // Catch: java.lang.Throwable -> L16
                r0.c(r3)
                return
            L16:
                r3 = move-exception
                Bh.b.j(r3)
                Ah.b r0 = r2.f6311b
                r0.dispose()
                r2.onError(r3)
            L22:
                return
        }

        @Override // Th.c
        public final int g(int r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Th.g
        public final U poll() throws java.lang.Throwable {
                r1 = this;
                Th.b<T> r0 = r1.f6312c
                java.lang.Object r0 = r0.poll()
                if (r0 == 0) goto L14
                Dh.g<? super T, ? extends U> r1 = r1.f11114e
                java.lang.Object r1 = r1.mo3apply(r0)
                java.lang.String r0 = "The mapper function returned a null value."
                java.util.Objects.requireNonNull(r1, r0)
                return r1
            L14:
                r1 = 0
                return r1
        }
    }

    public o(p522zh.i r1, Dh.g r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f11113b = r2
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super U> r3) {
            r2 = this;
            Kh.o$a r0 = new Kh.o$a
            Dh.g<? super T, ? extends U> r1 = r2.f11113b
            r0.<init>(r3, r1)
            zh.j<T> r2 = r2.f11025a
            r2.d(r0)
            return
    }
}
