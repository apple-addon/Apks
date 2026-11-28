package Qh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends java.util.concurrent.atomic.AtomicInteger implements Th.d<T> {
    private static final long serialVersionUID = -3830916580126663321L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f15860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p522zh.f f15861b;

    public e(p522zh.f r1, java.lang.Object r2) {
            r0 = this;
            r0.<init>()
            r0.f15861b = r1
            r0.f15860a = r2
            return
    }

    @Override // zk.c
    public final void cancel() {
            r1 = this;
            r0 = 2
            r1.lazySet(r0)
            return
    }

    @Override // Th.g
    public final void clear() {
            r1 = this;
            r0 = 1
            r1.lazySet(r0)
            return
    }

    @Override // Th.c
    public final int g(int r1) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Th.g
    public final boolean isEmpty() {
            r0 = this;
            int r0 = r0.get()
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // Th.g
    public final boolean offer(T r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Should not be called!"
            r0.<init>(r1)
            throw r0
    }

    @Override // Th.g
    public final T poll() {
            r1 = this;
            int r0 = r1.get()
            if (r0 != 0) goto Ld
            r0 = 1
            r1.lazySet(r0)
            T r1 = r1.f15860a
            return r1
        Ld:
            r1 = 0
            return r1
    }

    @Override // zk.c
    public final void s(long r1) {
            r0 = this;
            boolean r1 = Qh.g.g(r1)
            if (r1 != 0) goto L7
            goto L20
        L7:
            r1 = 0
            r2 = 1
            boolean r1 = r0.compareAndSet(r1, r2)
            if (r1 == 0) goto L20
            zh.f r1 = r0.f15861b
            T r2 = r0.f15860a
            r1.c(r2)
            int r0 = r0.get()
            r2 = 2
            if (r0 == r2) goto L20
            r1.b()
        L20:
            return
    }
}
