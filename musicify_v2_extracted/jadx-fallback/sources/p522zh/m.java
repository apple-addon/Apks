package p522zh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m<T> implements p522zh.q<T> {
    public m() {
            r0 = this;
            r0.<init>()
            return
    }

    public static Mh.h e(java.lang.Throwable r1) {
            Fh.a$i r0 = new Fh.a$i
            r0.<init>(r1)
            Mh.h r1 = new Mh.h
            r1.<init>(r0)
            return r1
    }

    public static Mh.k g(java.lang.Object r1) {
            java.lang.String r0 = "item is null"
            java.util.Objects.requireNonNull(r1, r0)
            Mh.k r0 = new Mh.k
            r0.<init>(r1)
            return r0
    }

    public static p522zh.m m(p522zh.m r2, p522zh.m r3, Dh.c r4) {
            java.lang.String r0 = "source2 is null"
            java.util.Objects.requireNonNull(r3, r0)
            Fh.a$a r0 = new Fh.a$a
            r0.<init>(r4)
            r4 = 2
            zh.q[] r4 = new p522zh.q[r4]
            r1 = 0
            r4[r1] = r2
            r2 = 1
            r4[r2] = r3
            Mh.r r2 = new Mh.r
            r2.<init>(r4, r0)
            return r2
    }

    public static p522zh.m n(p522zh.m r2, p522zh.m r3, p522zh.m r4, p522zh.m r5, Dh.f r6) {
            java.lang.String r0 = "source1 is null"
            java.util.Objects.requireNonNull(r2, r0)
            java.lang.String r0 = "source2 is null"
            java.util.Objects.requireNonNull(r3, r0)
            java.lang.String r0 = "source3 is null"
            java.util.Objects.requireNonNull(r4, r0)
            java.lang.String r0 = "source4 is null"
            java.util.Objects.requireNonNull(r5, r0)
            Fh.a$c r0 = new Fh.a$c
            r0.<init>(r6)
            r6 = 4
            zh.q[] r6 = new p522zh.q[r6]
            r1 = 0
            r6[r1] = r2
            r2 = 1
            r6[r2] = r3
            r2 = 2
            r6[r2] = r4
            r2 = 3
            r6[r2] = r5
            Mh.r r2 = new Mh.r
            r2.<init>(r6, r0)
            return r2
    }

    @Override // p522zh.q
    public final void b(p522zh.o<? super T> r2) {
            r1 = this;
            java.lang.String r0 = "observer is null"
            java.util.Objects.requireNonNull(r2, r0)
            r1.k(r2)     // Catch: java.lang.Throwable -> L9 java.lang.NullPointerException -> L18
            return
        L9:
            r1 = move-exception
            Bh.b.j(r1)
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r0 = "subscribeActual failed"
            r2.<init>(r0)
            r2.initCause(r1)
            throw r2
        L18:
            r1 = move-exception
            throw r1
    }

    public final T d() {
            r6 = this;
            Hh.e r0 = new Hh.e
            r1 = 1
            r0.<init>(r1)
            r6.b(r0)
            long r2 = r0.getCount()
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L26
            r0.await()     // Catch: java.lang.InterruptedException -> L17
            goto L26
        L17:
            r6 = move-exception
            r0.f6318d = r1
            Ah.b r0 = r0.f6317c
            if (r0 == 0) goto L21
            r0.dispose()
        L21:
            java.lang.RuntimeException r6 = Rh.f.c(r6)
            throw r6
        L26:
            java.lang.Throwable r6 = r0.f6316b
            if (r6 != 0) goto L2d
            T r6 = r0.f6315a
            return r6
        L2d:
            java.lang.RuntimeException r6 = Rh.f.c(r6)
            throw r6
    }

    public final Mh.i f(Dh.g r2) {
            r1 = this;
            java.lang.String r0 = "mapper is null"
            java.util.Objects.requireNonNull(r2, r0)
            Mh.i r0 = new Mh.i
            r0.<init>(r1, r2)
            return r0
    }

    public final Mh.l h(Dh.g r2) {
            r1 = this;
            java.lang.String r0 = "mapper is null"
            java.util.Objects.requireNonNull(r2, r0)
            Mh.l r0 = new Mh.l
            r0.<init>(r1, r2)
            return r0
    }

    public final Mh.m i(p522zh.l r2) {
            r1 = this;
            java.lang.String r0 = "scheduler is null"
            java.util.Objects.requireNonNull(r2, r0)
            Mh.m r0 = new Mh.m
            r0.<init>(r1, r2)
            return r0
    }

    public final Hh.f j(Dh.e r2, Dh.e r3) {
            r1 = this;
            java.lang.String r0 = "onSuccess is null"
            java.util.Objects.requireNonNull(r2, r0)
            java.lang.String r0 = "onError is null"
            java.util.Objects.requireNonNull(r3, r0)
            Hh.f r0 = new Hh.f
            r0.<init>(r2, r3)
            r1.b(r0)
            return r0
    }

    public abstract void k(p522zh.o<? super T> r1);

    public final Mh.o l(p522zh.l r2) {
            r1 = this;
            java.lang.String r0 = "scheduler is null"
            java.util.Objects.requireNonNull(r2, r0)
            Mh.o r0 = new Mh.o
            r0.<init>(r1, r2)
            return r0
    }
}
