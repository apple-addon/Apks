package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.h<? super T> f11081b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Hh.a<T, T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Dh.h<? super T> f11082e;

        public a(p522zh.k<? super T> r1, Dh.h<? super T> r2) {
                r0 = this;
                r0.<init>(r1)
                r0.f11082e = r2
                return
        }

        @Override // p522zh.k
        public final void c(T r3) {
                r2 = this;
                zh.k<? super R> r0 = r2.f6310a
                Dh.h<? super T> r1 = r2.f11082e     // Catch: java.lang.Throwable -> Le
                boolean r2 = r1.test(r3)     // Catch: java.lang.Throwable -> Le
                if (r2 == 0) goto L1a
                r0.c(r3)
                return
            Le:
                r3 = move-exception
                Bh.b.j(r3)
                Ah.b r0 = r2.f6311b
                r0.dispose()
                r2.onError(r3)
            L1a:
                return
        }

        @Override // Th.c
        public final int g(int r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Th.g
        public final T poll() throws java.lang.Throwable {
                r2 = this;
            L0:
                Th.b<T> r0 = r2.f6312c
                java.lang.Object r0 = r0.poll()
                if (r0 == 0) goto L10
                Dh.h<? super T> r1 = r2.f11082e
                boolean r1 = r1.test(r0)
                if (r1 == 0) goto L0
            L10:
                return r0
        }
    }

    public j(p522zh.i r1, Dh.h r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f11081b = r2
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r3) {
            r2 = this;
            Kh.j$a r0 = new Kh.j$a
            Dh.h<? super T> r1 = r2.f11081b
            r0.<init>(r3, r1)
            zh.j<T> r2 = r2.f11025a
            r2.d(r0)
            return
    }
}
