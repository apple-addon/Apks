package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fh.a.e f11056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.e<? super java.lang.Throwable> f11057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fh.a.d f11058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Fh.a.d f11059e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fh.a.e f11061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Dh.e<? super java.lang.Throwable> f11062c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Fh.a.d f11063d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Fh.a.d f11064e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Ah.b f11065f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f11066g;

        public a(p522zh.k r1, Fh.a.e r2, Dh.e r3, Fh.a.d r4, Fh.a.d r5) {
                r0 = this;
                r0.<init>()
                r0.f11060a = r1
                r0.f11061b = r2
                r0.f11062c = r3
                r0.f11063d = r4
                r0.f11064e = r5
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f11065f
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f11065f = r2
                zh.k<? super T> r2 = r1.f11060a
                r2.a(r1)
            Lf:
                return
        }

        @Override // p522zh.k
        public final void b() {
                r1 = this;
                boolean r0 = r1.f11066g
                if (r0 == 0) goto L5
                goto L1f
            L5:
                Fh.a$d r0 = r1.f11063d     // Catch: java.lang.Throwable -> L20
                r0.getClass()     // Catch: java.lang.Throwable -> L20
                r0 = 1
                r1.f11066g = r0
                zh.k<? super T> r0 = r1.f11060a
                r0.b()
                Fh.a$d r1 = r1.f11064e     // Catch: java.lang.Throwable -> L18
                r1.getClass()     // Catch: java.lang.Throwable -> L18
                return
            L18:
                r1 = move-exception
                Bh.b.j(r1)
                Vh.a.a(r1)
            L1f:
                return
            L20:
                r0 = move-exception
                Bh.b.j(r0)
                r1.onError(r0)
                return
        }

        @Override // p522zh.k
        public final void c(T r2) {
                r1 = this;
                boolean r0 = r1.f11066g
                if (r0 == 0) goto L5
                return
            L5:
                Fh.a$e r0 = r1.f11061b     // Catch: java.lang.Throwable -> L10
                r0.getClass()     // Catch: java.lang.Throwable -> L10
                zh.k<? super T> r1 = r1.f11060a
                r1.c(r2)
                return
            L10:
                r2 = move-exception
                Bh.b.j(r2)
                Ah.b r0 = r1.f11065f
                r0.dispose()
                r1.onError(r2)
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r0 = this;
                Ah.b r0 = r0.f11065f
                r0.dispose()
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                Ah.b r0 = r0.f11065f
                boolean r0 = r0.e()
                return r0
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r3) {
                r2 = this;
                boolean r0 = r2.f11066g
                if (r0 == 0) goto L8
                Vh.a.a(r3)
                return
            L8:
                r0 = 1
                r2.f11066g = r0
                Dh.e<? super java.lang.Throwable> r0 = r2.f11062c     // Catch: java.lang.Throwable -> L11
                r0.accept(r3)     // Catch: java.lang.Throwable -> L11
                goto L1f
            L11:
                r0 = move-exception
                Bh.b.j(r0)
                Bh.a r1 = new Bh.a
                java.lang.Throwable[] r3 = new java.lang.Throwable[]{r3, r0}
                r1.<init>(r3)
                r3 = r1
            L1f:
                zh.k<? super T> r0 = r2.f11060a
                r0.onError(r3)
                Fh.a$d r2 = r2.f11064e     // Catch: java.lang.Throwable -> L2a
                r2.getClass()     // Catch: java.lang.Throwable -> L2a
                goto L31
            L2a:
                r2 = move-exception
                Bh.b.j(r2)
                Vh.a.a(r2)
            L31:
                return
        }
    }

    public e(p522zh.i r3, Dh.e r4) {
            r2 = this;
            Fh.a$e r0 = Fh.a.f4431d
            Fh.a$d r1 = Fh.a.f4430c
            r2.<init>(r3)
            r2.f11056b = r0
            r2.f11057c = r4
            r2.f11058d = r1
            r2.f11059e = r1
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r7) {
            r6 = this;
            Kh.e$a r0 = new Kh.e$a
            Fh.a$e r2 = r6.f11056b
            Dh.e<? super java.lang.Throwable> r3 = r6.f11057c
            Fh.a$d r4 = r6.f11058d
            Fh.a$d r5 = r6.f11059e
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            zh.j<T> r6 = r6.f11025a
            r6.d(r0)
            return
    }
}
