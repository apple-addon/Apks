package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.a f12528b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends java.util.concurrent.atomic.AtomicInteger implements p522zh.o<T>, Ah.b {
        private static final long serialVersionUID = 4109457741734051389L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.a f12530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ah.b f12531c;

        public a(p522zh.o<? super T> r1, Dh.a r2) {
                r0 = this;
                r0.<init>()
                r0.f12529a = r1
                r0.f12530b = r2
                return
        }

        @Override // p522zh.o
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f12531c
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f12531c = r2
                zh.o<? super T> r2 = r1.f12529a
                r2.a(r1)
            Lf:
                return
        }

        public final void b() {
                r2 = this;
                r0 = 0
                r1 = 1
                boolean r0 = r2.compareAndSet(r0, r1)
                if (r0 == 0) goto L15
                Dh.a r2 = r2.f12530b     // Catch: java.lang.Throwable -> Le
                r2.run()     // Catch: java.lang.Throwable -> Le
                return
            Le:
                r2 = move-exception
                Bh.b.j(r2)
                Vh.a.a(r2)
            L15:
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                Ah.b r0 = r1.f12531c
                r0.dispose()
                r1.b()
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                Ah.b r0 = r0.f12531c
                boolean r0 = r0.e()
                return r0
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                zh.o<? super T> r0 = r1.f12529a
                r0.onError(r2)
                r1.b()
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T r2) {
                r1 = this;
                zh.o<? super T> r0 = r1.f12529a
                r0.onSuccess(r2)
                r1.b()
                return
        }
    }

    public c(p522zh.m r1, Dh.a r2) {
            r0 = this;
            r0.<init>()
            r0.f12527a = r1
            r0.f12528b = r2
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r3) {
            r2 = this;
            Mh.c$a r0 = new Mh.c$a
            Dh.a r1 = r2.f12528b
            r0.<init>(r3, r1)
            zh.m r2 = r2.f12527a
            r2.b(r0)
            return
    }
}
