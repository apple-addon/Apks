package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p522zh.l f12563b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements p522zh.o<T>, Ah.b, java.lang.Runnable {
        private static final long serialVersionUID = 3528003840217436037L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p522zh.l f12565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f12566c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.Throwable f12567d;

        public a(p522zh.o<? super T> r1, p522zh.l r2) {
                r0 = this;
                r0.<init>()
                r0.f12564a = r1
                r0.f12565b = r2
                return
        }

        @Override // p522zh.o
        public final void a(Ah.b r1) {
                r0 = this;
                boolean r1 = Eh.b.o(r0, r1)
                if (r1 == 0) goto Lb
                zh.o<? super T> r1 = r0.f12564a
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
                r0.f12567d = r1
                zh.l r1 = r0.f12565b
                Ah.b r1 = r1.c(r0)
                Eh.b.n(r0, r1)
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T r1) {
                r0 = this;
                r0.f12566c = r1
                zh.l r1 = r0.f12565b
                Ah.b r1 = r1.c(r0)
                Eh.b.n(r0, r1)
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                java.lang.Throwable r0 = r2.f12567d
                zh.o<? super T> r1 = r2.f12564a
                if (r0 == 0) goto La
                r1.onError(r0)
                return
            La:
                T r2 = r2.f12566c
                r1.onSuccess(r2)
                return
        }
    }

    public m(p522zh.m r1, p522zh.l r2) {
            r0 = this;
            r0.<init>()
            r0.f12562a = r1
            r0.f12563b = r2
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r3) {
            r2 = this;
            Mh.m$a r0 = new Mh.m$a
            zh.l r1 = r2.f12563b
            r0.<init>(r3, r1)
            zh.m r2 = r2.f12562a
            r2.b(r0)
            return
    }
}
