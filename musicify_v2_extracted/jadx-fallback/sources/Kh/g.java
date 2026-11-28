package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f11069b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f11071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ah.b f11072c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f11073d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f11074e;

        public a(p522zh.k r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f11070a = r1
                r0.f11071b = r2
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f11072c
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f11072c = r2
                zh.k<? super T> r2 = r1.f11070a
                r2.a(r1)
            Lf:
                return
        }

        @Override // p522zh.k
        public final void b() {
                r1 = this;
                boolean r0 = r1.f11074e
                if (r0 != 0) goto L19
                r0 = 1
                r1.f11074e = r0
                zh.k<? super T> r0 = r1.f11070a
                boolean r1 = r1.f11071b
                if (r1 == 0) goto L16
                java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
                r1.<init>()
                r0.onError(r1)
                return
            L16:
                r0.b()
            L19:
                return
        }

        @Override // p522zh.k
        public final void c(T r5) {
                r4 = this;
                boolean r0 = r4.f11074e
                if (r0 == 0) goto L5
                return
            L5:
                long r0 = r4.f11073d
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L1e
                r0 = 1
                r4.f11074e = r0
                Ah.b r0 = r4.f11072c
                r0.dispose()
                zh.k<? super T> r4 = r4.f11070a
                r4.c(r5)
                r4.b()
                return
            L1e:
                r2 = 1
                long r0 = r0 + r2
                r4.f11073d = r0
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r0 = this;
                Ah.b r0 = r0.f11072c
                r0.dispose()
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                Ah.b r0 = r0.f11072c
                boolean r0 = r0.e()
                return r0
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.f11074e
                if (r0 == 0) goto L8
                Vh.a.a(r2)
                return
            L8:
                r0 = 1
                r1.f11074e = r0
                zh.k<? super T> r1 = r1.f11070a
                r1.onError(r2)
                return
        }
    }

    public g(Kh.j r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 1
            r0.f11069b = r1
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r3) {
            r2 = this;
            Kh.g$a r0 = new Kh.g$a
            boolean r1 = r2.f11069b
            r0.<init>(r3, r1)
            zh.j<T> r2 = r2.f11025a
            r2.d(r0)
            return
    }
}
