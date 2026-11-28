package p522zh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i<T> implements p522zh.j<T> {
    public i() {
            r0 = this;
            r0.<init>()
            return
    }

    public static Kh.n h(java.lang.Object r1) {
            java.lang.String r0 = "item is null"
            java.util.Objects.requireNonNull(r1, r0)
            Kh.n r0 = new Kh.n
            r0.<init>(r1)
            return r0
    }

    @Override // p522zh.j
    public final void d(p522zh.k<? super T> r2) {
            r1 = this;
            java.lang.String r0 = "observer is null"
            java.util.Objects.requireNonNull(r2, r0)
            r1.k(r2)     // Catch: java.lang.Throwable -> L9 java.lang.NullPointerException -> L1b
            return
        L9:
            r1 = move-exception
            Bh.b.j(r1)
            Vh.a.a(r1)
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r0 = "Actually not, but can't throw other exceptions due to RS"
            r2.<init>(r0)
            r2.initCause(r1)
            throw r2
        L1b:
            r1 = move-exception
            throw r1
    }

    public final Kh.c e(long r7, java.util.concurrent.TimeUnit r9) {
            r6 = this;
            Oh.b r5 = Wh.a.f25061b
            java.lang.String r0 = "unit is null"
            java.util.Objects.requireNonNull(r9, r0)
            java.lang.String r0 = "scheduler is null"
            java.util.Objects.requireNonNull(r5, r0)
            Kh.c r0 = new Kh.c
            r1 = r6
            r2 = r7
            r4 = r9
            r0.<init>(r1, r2, r4, r5)
            return r0
    }

    public final Kh.j f(Dh.h r2) {
            r1 = this;
            java.lang.String r0 = "predicate is null"
            java.util.Objects.requireNonNull(r2, r0)
            Kh.j r0 = new Kh.j
            r0.<init>(r1, r2)
            return r0
    }

    public final p522zh.i g(Dh.g r3, int r4) {
            r2 = this;
            int r0 = p522zh.c.f87519a
            java.lang.String r1 = "maxConcurrency"
            com.apple.android.music.library3.librarypin.j.i(r4, r1)
            java.lang.String r1 = "bufferSize"
            com.apple.android.music.library3.librarypin.j.i(r0, r1)
            boolean r1 = r2 instanceof Th.e
            if (r1 == 0) goto L21
            Th.e r2 = (Th.e) r2
            java.lang.Object r2 = r2.get()
            if (r2 != 0) goto L1b
            Kh.i r2 = Kh.i.f11080a
            return r2
        L1b:
            Kh.s$b r4 = new Kh.s$b
            r4.<init>(r2, r3)
            return r4
        L21:
            Kh.k r1 = new Kh.k
            r1.<init>(r2, r3, r4, r0)
            return r1
    }

    public final Kh.p i(p522zh.l r3) {
            r2 = this;
            int r0 = p522zh.c.f87519a
            java.lang.String r1 = "scheduler is null"
            java.util.Objects.requireNonNull(r3, r1)
            java.lang.String r1 = "bufferSize"
            com.apple.android.music.library3.librarypin.j.i(r0, r1)
            Kh.p r1 = new Kh.p
            r1.<init>(r2, r3, r0)
            return r1
    }

    public final Hh.i j(Dh.e r2, Dh.e r3) {
            r1 = this;
            java.lang.String r0 = "onNext is null"
            java.util.Objects.requireNonNull(r2, r0)
            java.lang.String r0 = "onError is null"
            java.util.Objects.requireNonNull(r3, r0)
            Hh.i r0 = new Hh.i
            r0.<init>(r2, r3)
            r1.d(r0)
            return r0
    }

    public abstract void k(p522zh.k<? super T> r1);

    public final Kh.u l(Oh.f r2) {
            r1 = this;
            java.lang.String r0 = "scheduler is null"
            java.util.Objects.requireNonNull(r2, r0)
            Kh.u r0 = new Kh.u
            r0.<init>(r1, r2)
            return r0
    }

    public final <R> p522zh.i<R> m(Dh.g<? super T, ? extends p522zh.j<? extends R>> r3) {
            r2 = this;
            int r0 = p522zh.c.f87519a
            java.lang.String r1 = "bufferSize"
            com.apple.android.music.library3.librarypin.j.i(r0, r1)
            boolean r1 = r2 instanceof Th.e
            if (r1 == 0) goto L1c
            Th.e r2 = (Th.e) r2
            java.lang.Object r2 = r2.get()
            if (r2 != 0) goto L16
            Kh.i r2 = Kh.i.f11080a
            return r2
        L16:
            Kh.s$b r0 = new Kh.s$b
            r0.<init>(r2, r3)
            return r0
        L1c:
            Kh.v r1 = new Kh.v
            r1.<init>(r2, r3, r0)
            return r1
    }

    public final Kh.r n() {
            r3 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            Oh.b r1 = Wh.a.f25061b
            java.lang.String r2 = "unit is null"
            java.util.Objects.requireNonNull(r0, r2)
            java.lang.String r0 = "scheduler is null"
            java.util.Objects.requireNonNull(r1, r0)
            Kh.r r0 = new Kh.r
            r0.<init>(r3, r1)
            return r0
    }

    public final Kh.y o(long r4) {
            r3 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            Oh.b r1 = Wh.a.f25061b
            java.lang.String r2 = "unit is null"
            java.util.Objects.requireNonNull(r0, r2)
            java.lang.String r0 = "scheduler is null"
            java.util.Objects.requireNonNull(r1, r0)
            Kh.y r0 = new Kh.y
            r0.<init>(r3, r4, r1)
            return r0
    }
}
