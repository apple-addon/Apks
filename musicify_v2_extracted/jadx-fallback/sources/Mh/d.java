package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.a f12533b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends java.util.concurrent.atomic.AtomicReference<Dh.a> implements p522zh.o<T>, Ah.b {
        private static final long serialVersionUID = -8583764624474935784L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Ah.b f12535b;

        public a(p522zh.o<? super T> r1, Dh.a r2) {
                r0 = this;
                r0.<init>()
                r0.f12534a = r1
                r0.lazySet(r2)
                return
        }

        @Override // p522zh.o
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f12535b
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f12535b = r2
                zh.o<? super T> r2 = r1.f12534a
                r2.a(r1)
            Lf:
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                r0 = 0
                java.lang.Object r0 = r1.getAndSet(r0)
                Dh.a r0 = (Dh.a) r0
                if (r0 == 0) goto L19
                r0.run()     // Catch: java.lang.Throwable -> Ld
                goto L14
            Ld:
                r0 = move-exception
                Bh.b.j(r0)
                Vh.a.a(r0)
            L14:
                Ah.b r1 = r1.f12535b
                r1.dispose()
            L19:
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                Ah.b r0 = r0.f12535b
                boolean r0 = r0.e()
                return r0
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                zh.o<? super T> r0 = r0.f12534a
                r0.onError(r1)
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T r1) {
                r0 = this;
                zh.o<? super T> r0 = r0.f12534a
                r0.onSuccess(r1)
                return
        }
    }

    public d(p522zh.m r1, Dh.a r2) {
            r0 = this;
            r0.<init>()
            r0.f12532a = r1
            r0.f12533b = r2
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r3) {
            r2 = this;
            Mh.d$a r0 = new Mh.d$a
            Dh.a r1 = r2.f12533b
            r0.<init>(r3, r1)
            zh.m r2 = r2.f12532a
            r2.b(r0)
            return
    }
}
