package p522zh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c<T> implements zk.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f87519a = 0;

    static {
            java.lang.String r0 = "rx3.buffer-size"
            r1 = 128(0x80, float:1.8E-43)
            java.lang.Integer r0 = java.lang.Integer.getInteger(r0, r1)
            int r0 = r0.intValue()
            r1 = 1
            int r0 = java.lang.Math.max(r1, r0)
            p522zh.c.f87519a = r0
            return
    }

    public c() {
            r0 = this;
            r0.<init>()
            return
    }

    public static Ih.e c(p522zh.e r1, p522zh.a r2) {
            java.lang.String r0 = "mode is null"
            java.util.Objects.requireNonNull(r2, r0)
            Ih.e r0 = new Ih.e
            r0.<init>(r1, r2)
            return r0
    }

    @Override // zk.a
    public final void a(p522zh.f r2) {
            r1 = this;
            if (r2 == 0) goto L6
            r1.g(r2)
            return
        L6:
            java.lang.String r0 = "subscriber is null"
            java.util.Objects.requireNonNull(r2, r0)
            Ph.e r0 = new Ph.e
            r0.<init>(r2)
            r1.g(r0)
            return
    }

    public final Ih.c b(long r10) {
            r9 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            Oh.b r7 = Wh.a.f25061b
            Rh.b r8 = Rh.b.INSTANCE
            java.lang.String r1 = "unit is null"
            java.util.Objects.requireNonNull(r0, r1)
            java.lang.String r0 = "scheduler is null"
            java.util.Objects.requireNonNull(r7, r0)
            java.lang.String r0 = "bufferSupplier is null"
            java.util.Objects.requireNonNull(r8, r0)
            java.lang.String r0 = "count"
            r1 = 2147483647(0x7fffffff, float:NaN)
            com.apple.android.music.library3.librarypin.j.i(r1, r0)
            Ih.c r1 = new Ih.c
            r5 = r10
            r2 = r9
            r3 = r10
            r1.<init>(r2, r3, r5, r7, r8)
            return r1
    }

    public final p522zh.c d(Dh.g r2, int r3, int r4) {
            r1 = this;
            java.lang.String r0 = "mapper is null"
            java.util.Objects.requireNonNull(r2, r0)
            java.lang.String r0 = "maxConcurrency"
            com.apple.android.music.library3.librarypin.j.i(r3, r0)
            java.lang.String r0 = "bufferSize"
            com.apple.android.music.library3.librarypin.j.i(r4, r0)
            boolean r0 = r1 instanceof Th.e
            if (r0 == 0) goto L24
            Th.e r1 = (Th.e) r1
            java.lang.Object r1 = r1.get()
            if (r1 != 0) goto L1e
            Ih.f r1 = Ih.f.f7702b
            return r1
        L1e:
            Ih.u r3 = new Ih.u
            r3.<init>(r1, r2)
            return r3
        L24:
            Ih.h r0 = new Ih.h
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public final Ih.n e(p522zh.l r3) {
            r2 = this;
            java.lang.String r0 = "scheduler is null"
            java.util.Objects.requireNonNull(r3, r0)
            int r0 = p522zh.c.f87519a
            java.lang.String r1 = "bufferSize"
            com.apple.android.music.library3.librarypin.j.i(r0, r1)
            Ih.n r1 = new Ih.n
            r1.<init>(r2, r3, r0)
            return r1
    }

    public final Ih.r f() {
            r2 = this;
            int r0 = p522zh.c.f87519a
            java.lang.String r1 = "bufferSize"
            com.apple.android.music.library3.librarypin.j.i(r0, r1)
            Ih.r r1 = new Ih.r
            r1.<init>(r2, r0)
            return r1
    }

    public final void g(p522zh.f<? super T> r2) {
            r1 = this;
            java.lang.String r0 = "subscriber is null"
            java.util.Objects.requireNonNull(r2, r0)
            r1.h(r2)     // Catch: java.lang.Throwable -> L9 java.lang.NullPointerException -> L1b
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

    public abstract void h(p522zh.f r1);
}
