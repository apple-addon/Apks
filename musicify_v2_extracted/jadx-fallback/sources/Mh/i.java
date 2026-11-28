package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i<T, R> extends p522zh.m<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super T, ? extends p522zh.q<? extends R>> f12551b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements p522zh.o<T>, Ah.b {
        private static final long serialVersionUID = 3258103020495908596L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super R> f12552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends p522zh.q<? extends R>> f12553b;

        /* JADX INFO: renamed from: Mh.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0121a<R> implements p522zh.o<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Mh.i.a f12554a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final p522zh.o<? super R> f12555b;

            public C0121a(Mh.i.a r1, p522zh.o r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f12554a = r1
                    r0.f12555b = r2
                    return
            }

            @Override // p522zh.o
            public final void a(Ah.b r1) {
                    r0 = this;
                    Mh.i$a r0 = r0.f12554a
                    Eh.b.n(r0, r1)
                    return
            }

            @Override // p522zh.o
            public final void onError(java.lang.Throwable r1) {
                    r0 = this;
                    zh.o<? super R> r0 = r0.f12555b
                    r0.onError(r1)
                    return
            }

            @Override // p522zh.o, Ve.g
            public final void onSuccess(R r1) {
                    r0 = this;
                    zh.o<? super R> r0 = r0.f12555b
                    r0.onSuccess(r1)
                    return
            }
        }

        public a(p522zh.o<? super R> r1, Dh.g<? super T, ? extends p522zh.q<? extends R>> r2) {
                r0 = this;
                r0.<init>()
                r0.f12552a = r1
                r0.f12553b = r2
                return
        }

        @Override // p522zh.o
        public final void a(Ah.b r1) {
                r0 = this;
                boolean r1 = Eh.b.o(r0, r1)
                if (r1 == 0) goto Lb
                zh.o<? super R> r1 = r0.f12552a
                r1.a(r0)
            Lb:
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r0 = this;
                Eh.b.a(r0)
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                java.lang.Object r0 = r0.get()
                Ah.b r0 = (Ah.b) r0
                boolean r0 = Eh.b.g(r0)
                return r0
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                zh.o<? super R> r0 = r0.f12552a
                r0.onError(r1)
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T r3) {
                r2 = this;
                zh.o<? super R> r0 = r2.f12552a
                Dh.g<? super T, ? extends zh.q<? extends R>> r1 = r2.f12553b     // Catch: java.lang.Throwable -> L1e
                java.lang.Object r3 = r1.mo3apply(r3)     // Catch: java.lang.Throwable -> L1e
                java.lang.String r1 = "The single returned by the mapper is null"
                java.util.Objects.requireNonNull(r3, r1)     // Catch: java.lang.Throwable -> L1e
                zh.q r3 = (p522zh.q) r3     // Catch: java.lang.Throwable -> L1e
                boolean r1 = r2.e()
                if (r1 != 0) goto L1d
                Mh.i$a$a r1 = new Mh.i$a$a
                r1.<init>(r2, r0)
                r3.b(r1)
            L1d:
                return
            L1e:
                r2 = move-exception
                Bh.b.j(r2)
                r0.onError(r2)
                return
        }
    }

    public i(p522zh.m r1, Dh.g r2) {
            r0 = this;
            r0.<init>()
            r0.f12551b = r2
            r0.f12550a = r1
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super R> r3) {
            r2 = this;
            Mh.i$a r0 = new Mh.i$a
            Dh.g<? super T, ? extends zh.q<? extends R>> r1 = r2.f12551b
            r0.<init>(r3, r1)
            zh.m r2 = r2.f12550a
            r2.b(r0)
            return
    }
}
