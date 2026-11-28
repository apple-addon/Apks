package Jh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<T, R> extends Jh.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super T, ? extends R> f9397b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> implements p522zh.h<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f9398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends R> f9399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ah.b f9400c;

        public a(p522zh.h<? super R> r1, Dh.g<? super T, ? extends R> r2) {
                r0 = this;
                r0.<init>()
                r0.f9398a = r1
                r0.f9399b = r2
                return
        }

        @Override // p522zh.h
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f9400c
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f9400c = r2
                java.lang.Object r2 = r1.f9398a
                r2.a(r1)
            Lf:
                return
        }

        @Override // p522zh.h
        public final void b() {
                r0 = this;
                java.lang.Object r0 = r0.f9398a
                r0.b()
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r2 = this;
                Ah.b r0 = r2.f9400c
                Eh.b r1 = Eh.b.DISPOSED
                r2.f9400c = r1
                r0.dispose()
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                Ah.b r0 = r0.f9400c
                boolean r0 = r0.e()
                return r0
        }

        @Override // p522zh.h
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                java.lang.Object r0 = r0.f9398a
                r0.onError(r1)
                return
        }

        @Override // p522zh.h
        public final void onSuccess(T r2) {
                r1 = this;
                java.lang.Object r0 = r1.f9398a
                Dh.g<? super T, ? extends R> r1 = r1.f9399b     // Catch: java.lang.Throwable -> L11
                java.lang.Object r1 = r1.mo3apply(r2)     // Catch: java.lang.Throwable -> L11
                java.lang.String r2 = "The mapper returned a null item"
                java.util.Objects.requireNonNull(r1, r2)     // Catch: java.lang.Throwable -> L11
                r0.onSuccess(r1)
                return
            L11:
                r1 = move-exception
                Bh.b.j(r1)
                r0.onError(r1)
                return
        }
    }

    public g(p522zh.g r1, Dh.g r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f9397b = r2
            return
    }

    @Override // p522zh.g
    public final void c(p522zh.h<? super R> r3) {
            r2 = this;
            Jh.g$a r0 = new Jh.g$a
            Dh.g<? super T, ? extends R> r1 = r2.f9397b
            r0.<init>(r3, r1)
            zh.g r2 = r2.f9383a
            r2.b(r0)
            return
    }
}
