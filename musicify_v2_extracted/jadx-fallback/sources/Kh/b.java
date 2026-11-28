package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T> extends p522zh.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.common.activity.PlayerActivity.e f11026a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements p522zh.b, Ah.b {
        private static final long serialVersionUID = -3434801548987643227L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11027a;

        public a(p522zh.k<? super T> r1) {
                r0 = this;
                r0.<init>()
                r0.f11027a = r1
                return
        }

        public final void a(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.e()
                if (r0 != 0) goto L14
                zh.k<? super T> r0 = r1.f11027a     // Catch: java.lang.Throwable -> Lf
                r0.onError(r2)     // Catch: java.lang.Throwable -> Lf
                Eh.b.a(r1)
                return
            Lf:
                r2 = move-exception
                Eh.b.a(r1)
                throw r2
            L14:
                Vh.a.a(r2)
                return
        }

        @Override // p522zh.b
        public final void b() {
                r1 = this;
                boolean r0 = r1.e()
                if (r0 != 0) goto L14
                zh.k<? super T> r0 = r1.f11027a     // Catch: java.lang.Throwable -> Lf
                r0.b()     // Catch: java.lang.Throwable -> Lf
                Eh.b.a(r1)
                return
            Lf:
                r0 = move-exception
                Eh.b.a(r1)
                throw r0
            L14:
                return
        }

        @Override // p522zh.b
        public final void c(T r2) {
                r1 = this;
                if (r2 != 0) goto Lc
                java.lang.String r2 = "onNext called with a null value."
                java.lang.NullPointerException r2 = Rh.f.a(r2)
                r1.a(r2)
                return
            Lc:
                boolean r0 = r1.e()
                if (r0 != 0) goto L17
                zh.k<? super T> r1 = r1.f11027a
                r1.c(r2)
            L17:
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

        @Override // java.util.concurrent.atomic.AtomicReference
        public final java.lang.String toString() {
                r3 = this;
                java.lang.Class<Kh.b$a> r0 = Kh.b.a.class
                java.lang.String r0 = r0.getSimpleName()
                java.lang.String r3 = super.toString()
                java.lang.String r1 = "{"
                java.lang.String r2 = "}"
                java.lang.String r3 = I3.C1283d.d(r0, r1, r3, r2)
                return r3
        }
    }

    public b(com.apple.android.music.common.activity.PlayerActivity.e r1) {
            r0 = this;
            r0.<init>()
            r0.f11026a = r1
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r2) {
            r1 = this;
            Kh.b$a r0 = new Kh.b$a
            r0.<init>(r2)
            r2.a(r0)
            com.apple.android.music.common.activity.PlayerActivity$e r1 = r1.f11026a     // Catch: java.lang.Throwable -> Lf
            com.apple.android.music.common.activity.PlayerActivity r1 = r1.f41275a     // Catch: java.lang.Throwable -> Lf
            r1.f41244a1 = r0     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r1 = move-exception
            Bh.b.j(r1)
            r0.a(r1)
            return
    }
}
