package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m<T, U> extends Ih.b<T, U> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.g<? super T, ? extends U> f7754c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U> extends Ph.a<T, U> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Dh.g<? super T, ? extends U> f7755f;

        public a(Th.a<? super U> r1, Dh.g<? super T, ? extends U> r2) {
                r0 = this;
                r0.<init>(r1)
                r0.f7755f = r2
                return
        }

        @Override // zk.b
        public final void c(T r3) {
                r2 = this;
                boolean r0 = r2.f15462d
                if (r0 == 0) goto L5
                goto L2b
            L5:
                int r0 = r2.f15463e
                Th.a<? super R> r1 = r2.f15459a
                if (r0 == 0) goto L10
                r2 = 0
                r1.c(r2)
                return
            L10:
                Dh.g<? super T, ? extends U> r0 = r2.f7755f     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r3 = r0.mo3apply(r3)     // Catch: java.lang.Throwable -> L1f
                java.lang.String r0 = "The mapper function returned a null value."
                java.util.Objects.requireNonNull(r3, r0)     // Catch: java.lang.Throwable -> L1f
                r1.c(r3)
                return
            L1f:
                r3 = move-exception
                Bh.b.j(r3)
                zk.c r0 = r2.f15460b
                r0.cancel()
                r2.onError(r3)
            L2b:
                return
        }

        @Override // Th.a
        public final boolean f(T r4) {
                r3 = this;
                boolean r0 = r3.f15462d
                r1 = 1
                if (r0 == 0) goto L6
                goto L2d
            L6:
                int r0 = r3.f15463e
                Th.a<? super R> r2 = r3.f15459a
                if (r0 == 0) goto L11
                r3 = 0
                r2.f(r3)
                return r1
            L11:
                Dh.g<? super T, ? extends U> r0 = r3.f7755f     // Catch: java.lang.Throwable -> L21
                java.lang.Object r4 = r0.mo3apply(r4)     // Catch: java.lang.Throwable -> L21
                java.lang.String r0 = "The mapper function returned a null value."
                java.util.Objects.requireNonNull(r4, r0)     // Catch: java.lang.Throwable -> L21
                boolean r3 = r2.f(r4)
                return r3
            L21:
                r4 = move-exception
                Bh.b.j(r4)
                zk.c r0 = r3.f15460b
                r0.cancel()
                r3.onError(r4)
            L2d:
                return r1
        }

        @Override // Th.g
        public final U poll() throws java.lang.Throwable {
                r1 = this;
                Th.d<T> r0 = r1.f15461c
                java.lang.Object r0 = r0.poll()
                if (r0 == 0) goto L14
                Dh.g<? super T, ? extends U> r1 = r1.f7755f
                java.lang.Object r1 = r1.mo3apply(r0)
                java.lang.String r0 = "The mapper function returned a null value."
                java.util.Objects.requireNonNull(r1, r0)
                return r1
            L14:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, U> extends Ph.b<T, U> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Dh.g<? super T, ? extends U> f7756f;

        public b(p522zh.f r1, Dh.g r2) {
                r0 = this;
                r0.<init>(r1)
                r0.f7756f = r2
                return
        }

        @Override // zk.b
        public final void c(T r3) {
                r2 = this;
                boolean r0 = r2.f15467d
                if (r0 == 0) goto L5
                goto L2b
            L5:
                int r0 = r2.f15468e
                zh.f r1 = r2.f15464a
                if (r0 == 0) goto L10
                r2 = 0
                r1.c(r2)
                return
            L10:
                Dh.g<? super T, ? extends U> r0 = r2.f7756f     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r3 = r0.mo3apply(r3)     // Catch: java.lang.Throwable -> L1f
                java.lang.String r0 = "The mapper function returned a null value."
                java.util.Objects.requireNonNull(r3, r0)     // Catch: java.lang.Throwable -> L1f
                r1.c(r3)
                return
            L1f:
                r3 = move-exception
                Bh.b.j(r3)
                zk.c r0 = r2.f15465b
                r0.cancel()
                r2.onError(r3)
            L2b:
                return
        }

        @Override // Th.g
        public final U poll() throws java.lang.Throwable {
                r1 = this;
                Th.d<T> r0 = r1.f15466c
                java.lang.Object r0 = r0.poll()
                if (r0 == 0) goto L14
                Dh.g<? super T, ? extends U> r1 = r1.f7756f
                java.lang.Object r1 = r1.mo3apply(r0)
                java.lang.String r0 = "The mapper function returned a null value."
                java.util.Objects.requireNonNull(r1, r0)
                return r1
            L14:
                r1 = 0
                return r1
        }
    }

    public m(p522zh.c<T> r1, Dh.g<? super T, ? extends U> r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f7754c = r2
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r3) {
            r2 = this;
            boolean r0 = r3 instanceof Th.a
            Dh.g<? super T, ? extends U> r1 = r2.f7754c
            zh.c<T> r2 = r2.f7640b
            if (r0 == 0) goto L13
            Ih.m$a r0 = new Ih.m$a
            Th.a r3 = (Th.a) r3
            r0.<init>(r3, r1)
            r2.g(r0)
            return
        L13:
            Ih.m$b r0 = new Ih.m$b
            r0.<init>(r3, r1)
            r2.g(r0)
            return
    }
}
