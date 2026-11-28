package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<T> extends p522zh.m<T> implements Gh.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Kh.j f11075a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f11076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Ah.b f11077b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f11078c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f11079d;

        public a(p522zh.o r1) {
                r0 = this;
                r0.<init>()
                r0.f11076a = r1
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f11077b
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f11077b = r2
                zh.o<? super T> r2 = r1.f11076a
                r2.a(r1)
            Lf:
                return
        }

        @Override // p522zh.k
        public final void b() {
                r1 = this;
                boolean r0 = r1.f11079d
                if (r0 != 0) goto L11
                r0 = 1
                r1.f11079d = r0
                zh.o<? super T> r1 = r1.f11076a
                java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                r0.<init>()
                r1.onError(r0)
            L11:
                return
        }

        @Override // p522zh.k
        public final void c(T r5) {
                r4 = this;
                boolean r0 = r4.f11079d
                if (r0 == 0) goto L5
                return
            L5:
                long r0 = r4.f11078c
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L1b
                r0 = 1
                r4.f11079d = r0
                Ah.b r0 = r4.f11077b
                r0.dispose()
                zh.o<? super T> r4 = r4.f11076a
                r4.onSuccess(r5)
                return
            L1b:
                r2 = 1
                long r0 = r0 + r2
                r4.f11078c = r0
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r0 = this;
                Ah.b r0 = r0.f11077b
                r0.dispose()
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                Ah.b r0 = r0.f11077b
                boolean r0 = r0.e()
                return r0
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.f11079d
                if (r0 == 0) goto L8
                Vh.a.a(r2)
                return
            L8:
                r0 = 1
                r1.f11079d = r0
                zh.o<? super T> r1 = r1.f11076a
                r1.onError(r2)
                return
        }
    }

    public h(Kh.j r1) {
            r0 = this;
            r0.<init>()
            r0.f11075a = r1
            return
    }

    @Override // Gh.c
    public final Kh.g a() {
            r1 = this;
            Kh.g r0 = new Kh.g
            Kh.j r1 = r1.f11075a
            r0.<init>(r1)
            return r0
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r2) {
            r1 = this;
            Kh.h$a r0 = new Kh.h$a
            r0.<init>(r2)
            Kh.j r1 = r1.f11075a
            r1.d(r0)
            return
    }
}
