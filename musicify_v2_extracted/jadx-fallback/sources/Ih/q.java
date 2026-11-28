package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q<T> extends Ih.b<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.g<? super java.lang.Throwable, ? extends zk.a<? extends T>> f7778c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Qh.f implements p522zh.f<T> {
        private static final long serialVersionUID = 4063763155303814625L;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final p522zh.f f7779h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Dh.g<? super java.lang.Throwable, ? extends zk.a<? extends T>> f7780j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f7781k;
        public boolean l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public long f7782x;

        public a(p522zh.f r1, Dh.g r2) {
                r0 = this;
                r0.<init>()
                r0.f7779h = r1
                r0.f7780j = r2
                return
        }

        @Override // zk.b
        public final void b() {
                r1 = this;
                boolean r0 = r1.l
                if (r0 == 0) goto L5
                return
            L5:
                r0 = 1
                r1.l = r0
                r1.f7781k = r0
                zh.f r1 = r1.f7779h
                r1.b()
                return
        }

        @Override // zk.b
        public final void c(T r5) {
                r4 = this;
                boolean r0 = r4.l
                if (r0 == 0) goto L5
                return
            L5:
                boolean r0 = r4.f7781k
                if (r0 != 0) goto L10
                long r0 = r4.f7782x
                r2 = 1
                long r0 = r0 + r2
                r4.f7782x = r0
            L10:
                zh.f r4 = r4.f7779h
                r4.c(r5)
                return
        }

        @Override // zk.b
        public final void d(zk.c r5) {
                r4 = this;
                boolean r0 = r4.f15867f
                if (r0 == 0) goto L8
                r5.cancel()
                return
            L8:
                java.lang.String r0 = "s is null"
                java.util.Objects.requireNonNull(r5, r0)
                int r0 = r4.get()
                if (r0 != 0) goto L32
                r0 = 0
                r1 = 1
                boolean r0 = r4.compareAndSet(r0, r1)
                if (r0 == 0) goto L32
                r4.f15862a = r5
                long r0 = r4.f15863b
                int r2 = r4.decrementAndGet()
                if (r2 == 0) goto L28
                r4.e()
            L28:
                r2 = 0
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 == 0) goto L31
                r5.s(r0)
            L31:
                return
            L32:
                java.util.concurrent.atomic.AtomicReference<zk.c> r0 = r4.f15864c
                java.lang.Object r5 = r0.getAndSet(r5)
                zk.c r5 = (zk.c) r5
                r4.a()
                return
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r10) {
                r9 = this;
                boolean r0 = r9.f7781k
                zh.f r1 = r9.f7779h
                if (r0 == 0) goto L12
                boolean r9 = r9.l
                if (r9 == 0) goto Le
                Vh.a.a(r10)
                return
            Le:
                r1.onError(r10)
                return
            L12:
                r0 = 1
                r9.f7781k = r0
                Dh.g<? super java.lang.Throwable, ? extends zk.a<? extends T>> r2 = r9.f7780j     // Catch: java.lang.Throwable -> L75
                java.lang.Object r2 = r2.mo3apply(r10)     // Catch: java.lang.Throwable -> L75
                java.lang.String r3 = "The nextSupplier returned a null Publisher"
                java.util.Objects.requireNonNull(r2, r3)     // Catch: java.lang.Throwable -> L75
                zk.a r2 = (zk.a) r2     // Catch: java.lang.Throwable -> L75
                long r3 = r9.f7782x
                r5 = 0
                int r10 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r10 == 0) goto L71
                boolean r10 = r9.f15868g
                if (r10 == 0) goto L2f
                goto L71
            L2f:
                int r10 = r9.get()
                if (r10 != 0) goto L69
                r10 = 0
                boolean r10 = r9.compareAndSet(r10, r0)
                if (r10 == 0) goto L69
                long r0 = r9.f15863b
                r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r10 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                if (r10 == 0) goto L5e
                long r0 = r0 - r3
                int r10 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r10 >= 0) goto L5b
                Bh.e r10 = new Bh.e
                java.lang.String r3 = "More produced than requested: "
                java.lang.String r0 = C3.J.b(r0, r3)
                r10.<init>(r0)
                Vh.a.a(r10)
                goto L5c
            L5b:
                r5 = r0
            L5c:
                r9.f15863b = r5
            L5e:
                int r10 = r9.decrementAndGet()
                if (r10 != 0) goto L65
                goto L71
            L65:
                r9.e()
                goto L71
            L69:
                java.util.concurrent.atomic.AtomicLong r10 = r9.f15866e
                com.apple.android.music.library3.librarypin.q.d(r10, r3)
                r9.a()
            L71:
                r2.a(r9)
                return
            L75:
                r9 = move-exception
                Bh.b.j(r9)
                Bh.a r0 = new Bh.a
                java.lang.Throwable[] r9 = new java.lang.Throwable[]{r10, r9}
                r0.<init>(r9)
                r1.onError(r0)
                return
        }
    }

    public q(p522zh.c<T> r1, Dh.g<? super java.lang.Throwable, ? extends zk.a<? extends T>> r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f7778c = r2
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r3) {
            r2 = this;
            Ih.q$a r0 = new Ih.q$a
            Dh.g<? super java.lang.Throwable, ? extends zk.a<? extends T>> r1 = r2.f7778c
            r0.<init>(r3, r1)
            r3.d(r0)
            zh.c<T> r2 = r2.f7640b
            r2.g(r0)
            return
    }
}
