package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<T> extends Ih.b<T, T> implements Dh.e<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.e<? super T> f7773c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends java.util.concurrent.atomic.AtomicLong implements p522zh.f<T>, zk.c {
        private static final long serialVersionUID = -6246093802440953054L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.f f7774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.e<? super T> f7775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public zk.c f7776c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f7777d;

        public a(p522zh.f r1, Dh.e r2) {
                r0 = this;
                r0.<init>()
                r0.f7774a = r1
                r0.f7775b = r2
                return
        }

        @Override // zk.b
        public final void b() {
                r1 = this;
                boolean r0 = r1.f7777d
                if (r0 == 0) goto L5
                return
            L5:
                r0 = 1
                r1.f7777d = r0
                zh.f r1 = r1.f7774a
                r1.b()
                return
        }

        @Override // zk.b
        public final void c(T r5) {
                r4 = this;
                boolean r0 = r4.f7777d
                if (r0 == 0) goto L5
                goto L2a
            L5:
                long r0 = r4.get()
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L1a
                zh.f r0 = r4.f7774a
                r0.c(r5)
                r0 = 1
                com.apple.android.music.library3.librarypin.q.m(r4, r0)
                return
            L1a:
                Dh.e<? super T> r0 = r4.f7775b     // Catch: java.lang.Throwable -> L20
                r0.accept(r5)     // Catch: java.lang.Throwable -> L20
                return
            L20:
                r5 = move-exception
                Bh.b.j(r5)
                r4.cancel()
                r4.onError(r5)
            L2a:
                return
        }

        @Override // zk.c
        public final void cancel() {
                r0 = this;
                zk.c r0 = r0.f7776c
                r0.cancel()
                return
        }

        @Override // zk.b
        public final void d(zk.c r3) {
                r2 = this;
                zk.c r0 = r2.f7776c
                boolean r0 = Qh.g.n(r0, r3)
                if (r0 == 0) goto L17
                r2.f7776c = r3
                zh.f r0 = r2.f7774a
                r0.d(r2)
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r3.s(r0)
            L17:
                return
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.f7777d
                if (r0 == 0) goto L8
                Vh.a.a(r2)
                return
            L8:
                r0 = 1
                r1.f7777d = r0
                zh.f r1 = r1.f7774a
                r1.onError(r2)
                return
        }

        @Override // zk.c
        public final void s(long r2) {
                r1 = this;
                boolean r0 = Qh.g.g(r2)
                if (r0 == 0) goto L9
                com.apple.android.music.library3.librarypin.q.d(r1, r2)
            L9:
                return
        }
    }

    public o(Ih.k r1) {
            r0 = this;
            r0.<init>(r1)
            r0.f7773c = r0
            return
    }

    public o(Ih.p r1, J3.C1352n r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f7773c = r2
            return
    }

    @Override // Dh.e
    public final void accept(T r1) {
            r0 = this;
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r3) {
            r2 = this;
            Ih.o$a r0 = new Ih.o$a
            Dh.e<? super T> r1 = r2.f7773c
            r0.<init>(r3, r1)
            zh.c<T> r2 = r2.f7640b
            r2.g(r0)
            return
    }
}
