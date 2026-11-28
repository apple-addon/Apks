package Qh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c<T> extends Qh.a<T> {
    private static final long serialVersionUID = -2151279923272604993L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.f f15858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f15859b;

    public c(p522zh.f r1) {
            r0 = this;
            r0.<init>()
            r0.f15858a = r1
            return
    }

    @Override // Th.g
    public final void clear() {
            r1 = this;
            r0 = 32
            r1.lazySet(r0)
            r0 = 0
            r1.f15859b = r0
            return
    }

    public final void e(T r6) {
            r5 = this;
            int r0 = r5.get()
        L4:
            r1 = 8
            r2 = 0
            zh.f r3 = r5.f15858a
            r4 = 4
            if (r0 != r1) goto L20
            r5.f15859b = r6
            r6 = 16
            r5.lazySet(r6)
            r3.c(r2)
            int r5 = r5.get()
            if (r5 == r4) goto L43
            r3.b()
            return
        L20:
            r1 = r0 & (-3)
            if (r1 == 0) goto L25
            goto L43
        L25:
            r1 = 2
            if (r0 != r1) goto L39
            r0 = 3
            r5.lazySet(r0)
            r3.c(r6)
            int r5 = r5.get()
            if (r5 == r4) goto L43
            r3.b()
            return
        L39:
            r5.f15859b = r6
            r0 = 0
            r1 = 1
            boolean r0 = r5.compareAndSet(r0, r1)
            if (r0 == 0) goto L44
        L43:
            return
        L44:
            int r0 = r5.get()
            if (r0 != r4) goto L4
            r5.f15859b = r2
            return
    }

    @Override // Th.c
    public final int g(int r1) {
            r0 = this;
            r1 = 8
            r0.lazySet(r1)
            r0 = 2
            return r0
    }

    @Override // Th.g
    public final boolean isEmpty() {
            r1 = this;
            int r1 = r1.get()
            r0 = 16
            if (r1 == r0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public void onSuccess(T r1) {
            r0 = this;
            r0.e(r1)
            return
    }

    @Override // Th.g
    public final T poll() {
            r3 = this;
            int r0 = r3.get()
            r1 = 16
            r2 = 0
            if (r0 != r1) goto L13
            r0 = 32
            r3.lazySet(r0)
            T r0 = r3.f15859b
            r3.f15859b = r2
            return r0
        L13:
            return r2
    }

    @Override // zk.c
    public final void s(long r1) {
            r0 = this;
            boolean r1 = Qh.g.g(r1)
            if (r1 == 0) goto L38
        L6:
            int r1 = r0.get()
            r2 = r1 & (-2)
            if (r2 == 0) goto Lf
            goto L38
        Lf:
            r2 = 1
            if (r1 != r2) goto L30
            r1 = 3
            boolean r1 = r0.compareAndSet(r2, r1)
            if (r1 == 0) goto L38
            T r1 = r0.f15859b
            if (r1 == 0) goto L38
            r2 = 0
            r0.f15859b = r2
            zh.f r2 = r0.f15858a
            r2.c(r1)
            int r0 = r0.get()
            r1 = 4
            if (r0 == r1) goto L38
            r2.b()
            return
        L30:
            r1 = 0
            r2 = 2
            boolean r1 = r0.compareAndSet(r1, r2)
            if (r1 == 0) goto L6
        L38:
            return
    }
}
