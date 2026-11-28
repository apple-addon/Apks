package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super java.lang.Throwable, ? extends p522zh.j<? extends T>> f11127b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.k<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super java.lang.Throwable, ? extends p522zh.j<? extends T>> f11129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Eh.e f11130c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f11131d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f11132e;

        public a(p522zh.k<? super T> r1, Dh.g<? super java.lang.Throwable, ? extends p522zh.j<? extends T>> r2) {
                r0 = this;
                r0.<init>()
                r0.f11128a = r1
                r0.f11129b = r2
                Eh.e r1 = new Eh.e
                r1.<init>()
                r0.f11130c = r1
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r1) {
                r0 = this;
                Eh.e r0 = r0.f11130c
                r0.getClass()
                Eh.b.n(r0, r1)
                return
        }

        @Override // p522zh.k
        public final void b() {
                r1 = this;
                boolean r0 = r1.f11132e
                if (r0 == 0) goto L5
                return
            L5:
                r0 = 1
                r1.f11132e = r0
                r1.f11131d = r0
                zh.k<? super T> r1 = r1.f11128a
                r1.b()
                return
        }

        @Override // p522zh.k
        public final void c(T r2) {
                r1 = this;
                boolean r0 = r1.f11132e
                if (r0 == 0) goto L5
                return
            L5:
                zh.k<? super T> r1 = r1.f11128a
                r1.c(r2)
                return
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r3) {
                r2 = this;
                boolean r0 = r2.f11131d
                zh.k<? super T> r1 = r2.f11128a
                if (r0 == 0) goto L12
                boolean r2 = r2.f11132e
                if (r2 == 0) goto Le
                Vh.a.a(r3)
                return
            Le:
                r1.onError(r3)
                return
            L12:
                r0 = 1
                r2.f11131d = r0
                Dh.g<? super java.lang.Throwable, ? extends zh.j<? extends T>> r0 = r2.f11129b     // Catch: java.lang.Throwable -> L31
                java.lang.Object r0 = r0.mo3apply(r3)     // Catch: java.lang.Throwable -> L31
                zh.j r0 = (p522zh.j) r0     // Catch: java.lang.Throwable -> L31
                if (r0 != 0) goto L2d
                java.lang.NullPointerException r2 = new java.lang.NullPointerException
                java.lang.String r0 = "Observable is null"
                r2.<init>(r0)
                r2.initCause(r3)
                r1.onError(r2)
                return
            L2d:
                r0.d(r2)
                return
            L31:
                r2 = move-exception
                Bh.b.j(r2)
                Bh.a r0 = new Bh.a
                java.lang.Throwable[] r2 = new java.lang.Throwable[]{r3, r2}
                r0.<init>(r2)
                r1.onError(r0)
                return
        }
    }

    public q(p522zh.i r1, Dh.g r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f11127b = r2
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r3) {
            r2 = this;
            Kh.q$a r0 = new Kh.q$a
            Dh.g<? super java.lang.Throwable, ? extends zh.j<? extends T>> r1 = r2.f11127b
            r0.<init>(r3, r1)
            Eh.e r1 = r0.f11130c
            r3.a(r1)
            zh.j<T> r2 = r2.f11025a
            r2.d(r0)
            return
    }
}
