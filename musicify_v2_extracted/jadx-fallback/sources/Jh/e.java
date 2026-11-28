package Jh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends p522zh.g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f9389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.h<? super T> f9390b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.o<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f9391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.h<? super T> f9392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ah.b f9393c;

        public a(p522zh.h<? super T> r1, Dh.h<? super T> r2) {
                r0 = this;
                r0.<init>()
                r0.f9391a = r1
                r0.f9392b = r2
                return
        }

        @Override // p522zh.o
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f9393c
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f9393c = r2
                java.lang.Object r2 = r1.f9391a
                r2.a(r1)
            Lf:
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r2 = this;
                Ah.b r0 = r2.f9393c
                Eh.b r1 = Eh.b.DISPOSED
                r2.f9393c = r1
                r0.dispose()
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                Ah.b r0 = r0.f9393c
                boolean r0 = r0.e()
                return r0
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                java.lang.Object r0 = r0.f9391a
                r0.onError(r1)
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T r2) {
                r1 = this;
                java.lang.Object r0 = r1.f9391a
                Dh.h<? super T> r1 = r1.f9392b     // Catch: java.lang.Throwable -> L12
                boolean r1 = r1.test(r2)     // Catch: java.lang.Throwable -> L12
                if (r1 == 0) goto Le
                r0.onSuccess(r2)
                return
            Le:
                r0.b()
                return
            L12:
                r1 = move-exception
                Bh.b.j(r1)
                r0.onError(r1)
                return
        }
    }

    public e(p522zh.m r1, Dh.h r2) {
            r0 = this;
            r0.<init>()
            r0.f9389a = r1
            r0.f9390b = r2
            return
    }

    @Override // p522zh.g
    public final void c(p522zh.h<? super T> r3) {
            r2 = this;
            Jh.e$a r0 = new Jh.e$a
            Dh.h<? super T> r1 = r2.f9390b
            r0.<init>(r3, r1)
            zh.m r2 = r2.f9389a
            r2.b(r0)
            return
    }
}
