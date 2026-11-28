package Hh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class g<T> extends Hh.b<T> {
    private static final long serialVersionUID = -5502432239815349361L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.k<? super T> f6321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f6322b;

    public g(p522zh.k<? super T> r1) {
            r0 = this;
            r0.<init>()
            r0.f6321a = r1
            return
    }

    @Override // Th.g
    public final void clear() {
            r1 = this;
            r0 = 32
            r1.lazySet(r0)
            r0 = 0
            r1.f6322b = r0
            return
    }

    public final void d(T r4) {
            r3 = this;
            int r0 = r3.get()
            r1 = r0 & 54
            if (r1 == 0) goto L9
            goto L2c
        L9:
            r1 = 8
            zh.k<? super T> r2 = r3.f6321a
            if (r0 != r1) goto L1b
            r3.f6322b = r4
            r4 = 16
            r3.lazySet(r4)
            r4 = 0
            r2.c(r4)
            goto L22
        L1b:
            r0 = 2
            r3.lazySet(r0)
            r2.c(r4)
        L22:
            int r3 = r3.get()
            r4 = 4
            if (r3 == r4) goto L2c
            r2.b()
        L2c:
            return
    }

    @Override // Ah.b
    public void dispose() {
            r1 = this;
            r0 = 4
            r1.set(r0)
            r0 = 0
            r1.f6322b = r0
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r1 = this;
            int r1 = r1.get()
            r0 = 4
            if (r1 != r0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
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
            r0.d(r1)
            return
    }

    @Override // Th.g
    public final T poll() {
            r3 = this;
            int r0 = r3.get()
            r1 = 16
            r2 = 0
            if (r0 != r1) goto L13
            T r0 = r3.f6322b
            r3.f6322b = r2
            r1 = 32
            r3.lazySet(r1)
            return r0
        L13:
            return r2
    }
}
