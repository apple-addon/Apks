package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p522zh.l f12573b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements p522zh.o<T>, Ah.b, java.lang.Runnable {
        private static final long serialVersionUID = 7000911171163930287L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Eh.e f12575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p522zh.m f12576c;

        public a(p522zh.o r1, p522zh.m r2) {
                r0 = this;
                r0.<init>()
                r0.f12574a = r1
                r0.f12576c = r2
                Eh.e r1 = new Eh.e
                r1.<init>()
                r0.f12575b = r1
                return
        }

        @Override // p522zh.o
        public final void a(Ah.b r1) {
                r0 = this;
                Eh.b.o(r0, r1)
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r0 = this;
                Eh.b.a(r0)
                Eh.e r0 = r0.f12575b
                r0.getClass()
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
                zh.o<? super T> r0 = r0.f12574a
                r0.onError(r1)
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T r1) {
                r0 = this;
                zh.o<? super T> r0 = r0.f12574a
                r0.onSuccess(r1)
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                zh.m r0 = r1.f12576c
                r0.b(r1)
                return
        }
    }

    public o(p522zh.m r1, p522zh.l r2) {
            r0 = this;
            r0.<init>()
            r0.f12572a = r1
            r0.f12573b = r2
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r3) {
            r2 = this;
            Mh.o$a r0 = new Mh.o$a
            zh.m r1 = r2.f12572a
            r0.<init>(r3, r1)
            r3.a(r0)
            zh.l r2 = r2.f12573b
            Ah.b r2 = r2.c(r0)
            Eh.e r3 = r0.f12575b
            r3.getClass()
            Eh.b.n(r3, r2)
            return
    }
}
