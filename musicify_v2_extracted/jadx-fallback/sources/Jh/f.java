package Jh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f<T> extends p522zh.g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Mh.a f9394a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.o<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f9395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Ah.b f9396b;

        public a(p522zh.h<? super T> r1) {
                r0 = this;
                r0.<init>()
                r0.f9395a = r1
                return
        }

        @Override // p522zh.o
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f9396b
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f9396b = r2
                java.lang.Object r2 = r1.f9395a
                r2.a(r1)
            Lf:
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                Ah.b r0 = r1.f9396b
                r0.dispose()
                Eh.b r0 = Eh.b.DISPOSED
                r1.f9396b = r0
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                Ah.b r0 = r0.f9396b
                boolean r0 = r0.e()
                return r0
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                Eh.b r0 = Eh.b.DISPOSED
                r1.f9396b = r0
                java.lang.Object r1 = r1.f9395a
                r1.onError(r2)
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T r2) {
                r1 = this;
                Eh.b r0 = Eh.b.DISPOSED
                r1.f9396b = r0
                java.lang.Object r1 = r1.f9395a
                r1.onSuccess(r2)
                return
        }
    }

    public f(Mh.a r1) {
            r0 = this;
            r0.<init>()
            r0.f9394a = r1
            return
    }

    @Override // p522zh.g
    public final void c(p522zh.h<? super T> r2) {
            r1 = this;
            Jh.f$a r0 = new Jh.f$a
            r0.<init>(r2)
            Mh.a r1 = r1.f9394a
            r1.b(r0)
            return
    }
}
