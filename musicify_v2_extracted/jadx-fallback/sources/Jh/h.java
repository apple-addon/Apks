package Jh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<T> extends Jh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p522zh.l f9401b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements p522zh.h<T>, Ah.b, java.lang.Runnable {
        private static final long serialVersionUID = 8571289934935992137L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f9402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p522zh.l f9403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f9404c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.Throwable f9405d;

        public a(p522zh.h<? super T> r1, p522zh.l r2) {
                r0 = this;
                r0.<init>()
                r0.f9402a = r1
                r0.f9403b = r2
                return
        }

        @Override // p522zh.h
        public final void a(Ah.b r1) {
                r0 = this;
                boolean r1 = Eh.b.o(r0, r1)
                if (r1 == 0) goto Lb
                java.lang.Object r1 = r0.f9402a
                r1.a(r0)
            Lb:
                return
        }

        @Override // p522zh.h
        public final void b() {
                r1 = this;
                zh.l r0 = r1.f9403b
                Ah.b r0 = r0.c(r1)
                Eh.b.n(r1, r0)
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

        @Override // p522zh.h
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                r0.f9405d = r1
                zh.l r1 = r0.f9403b
                Ah.b r1 = r1.c(r0)
                Eh.b.n(r0, r1)
                return
        }

        @Override // p522zh.h
        public final void onSuccess(T r1) {
                r0 = this;
                r0.f9404c = r1
                zh.l r1 = r0.f9403b
                Ah.b r1 = r1.c(r0)
                Eh.b.n(r0, r1)
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r3 = this;
                java.lang.Throwable r0 = r3.f9405d
                java.lang.Object r1 = r3.f9402a
                r2 = 0
                if (r0 == 0) goto Ld
                r3.f9405d = r2
                r1.onError(r0)
                return
            Ld:
                T r0 = r3.f9404c
                if (r0 == 0) goto L17
                r3.f9404c = r2
                r1.onSuccess(r0)
                return
            L17:
                r1.b()
                return
        }
    }

    public h(p522zh.g r1, p522zh.l r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f9401b = r2
            return
    }

    @Override // p522zh.g
    public final void c(p522zh.h<? super T> r3) {
            r2 = this;
            Jh.h$a r0 = new Jh.h$a
            zh.l r1 = r2.f9401b
            r0.<init>(r3, r1)
            zh.g r2 = r2.f9383a
            r2.b(r0)
            return
    }
}
