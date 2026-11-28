package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<T> extends Ih.b<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.h<? super T> f7703c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Ph.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Dh.h<? super T> f7704f;

        public a(Th.a<? super T> r1, Dh.h<? super T> r2) {
                r0 = this;
                r0.<init>(r1)
                r0.f7704f = r2
                return
        }

        @Override // zk.b
        public final void c(T r3) {
                r2 = this;
                boolean r3 = r2.f(r3)
                if (r3 != 0) goto Ld
                zk.c r2 = r2.f15460b
                r0 = 1
                r2.s(r0)
            Ld:
                return
        }

        @Override // Th.a
        public final boolean f(T r3) {
                r2 = this;
                boolean r0 = r2.f15462d
                if (r0 == 0) goto L5
                goto L20
            L5:
                int r0 = r2.f15463e
                Th.a<? super R> r1 = r2.f15459a
                if (r0 == 0) goto L11
                r2 = 0
                boolean r2 = r1.f(r2)
                return r2
            L11:
                Dh.h<? super T> r0 = r2.f7704f     // Catch: java.lang.Throwable -> L22
                boolean r2 = r0.test(r3)     // Catch: java.lang.Throwable -> L22
                if (r2 == 0) goto L20
                boolean r2 = r1.f(r3)
                if (r2 == 0) goto L20
                goto L2e
            L20:
                r2 = 0
                return r2
            L22:
                r3 = move-exception
                Bh.b.j(r3)
                zk.c r0 = r2.f15460b
                r0.cancel()
                r2.onError(r3)
            L2e:
                r2 = 1
                return r2
        }

        @Override // Th.g
        public final T poll() throws java.lang.Throwable {
                r3 = this;
                Th.d<T> r0 = r3.f15461c
            L2:
                java.lang.Object r1 = r0.poll()
                if (r1 != 0) goto La
                r3 = 0
                return r3
            La:
                Dh.h<? super T> r2 = r3.f7704f
                boolean r2 = r2.test(r1)
                if (r2 == 0) goto L13
                return r1
            L13:
                int r1 = r3.f15463e
                r2 = 2
                if (r1 != r2) goto L2
                r1 = 1
                r0.s(r1)
                goto L2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends Ph.b<T, T> implements Th.a<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Dh.h<? super T> f7705f;

        public b(p522zh.f r1, Dh.h r2) {
                r0 = this;
                r0.<init>(r1)
                r0.f7705f = r2
                return
        }

        @Override // zk.b
        public final void c(T r3) {
                r2 = this;
                boolean r3 = r2.f(r3)
                if (r3 != 0) goto Ld
                zk.c r2 = r2.f15465b
                r0 = 1
                r2.s(r0)
            Ld:
                return
        }

        @Override // Th.a
        public final boolean f(T r4) {
                r3 = this;
                boolean r0 = r3.f15467d
                if (r0 == 0) goto L6
                r3 = 0
                return r3
            L6:
                int r0 = r3.f15468e
                r1 = 1
                zh.f r2 = r3.f15464a
                if (r0 == 0) goto L12
                r3 = 0
                r2.c(r3)
                return r1
            L12:
                Dh.h<? super T> r0 = r3.f7705f     // Catch: java.lang.Throwable -> L1e
                boolean r3 = r0.test(r4)     // Catch: java.lang.Throwable -> L1e
                if (r3 == 0) goto L1d
                r2.c(r4)
            L1d:
                return r3
            L1e:
                r4 = move-exception
                Bh.b.j(r4)
                zk.c r0 = r3.f15465b
                r0.cancel()
                r3.onError(r4)
                return r1
        }

        @Override // Th.g
        public final T poll() throws java.lang.Throwable {
                r3 = this;
                Th.d<T> r0 = r3.f15466c
            L2:
                java.lang.Object r1 = r0.poll()
                if (r1 != 0) goto La
                r3 = 0
                return r3
            La:
                Dh.h<? super T> r2 = r3.f7705f
                boolean r2 = r2.test(r1)
                if (r2 == 0) goto L13
                return r1
            L13:
                int r1 = r3.f15468e
                r2 = 2
                if (r1 != r2) goto L2
                r1 = 1
                r0.s(r1)
                goto L2
        }
    }

    public g(p522zh.c<T> r1, Dh.h<? super T> r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f7703c = r2
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r3) {
            r2 = this;
            boolean r0 = r3 instanceof Th.a
            Dh.h<? super T> r1 = r2.f7703c
            zh.c<T> r2 = r2.f7640b
            if (r0 == 0) goto L13
            Ih.g$a r0 = new Ih.g$a
            Th.a r3 = (Th.a) r3
            r0.<init>(r3, r1)
            r2.g(r0)
            return
        L13:
            Ih.g$b r0 = new Ih.g$b
            r0.<init>(r3, r1)
            r2.g(r0)
            return
    }
}
