package Qh;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends AtomicInteger implements Th.d<T> {
    private static final long serialVersionUID = -3830916580126663321L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f15860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p522zh.f f15861b;

    /* JADX WARN: Multi-variable type inference failed */
    public e(p522zh.f fVar, Object obj) {
        this.f15861b = fVar;
        this.f15860a = obj;
    }

    @Override // zk.c
    public final void cancel() {
        lazySet(2);
    }

    @Override // Th.g
    public final void clear() {
        lazySet(1);
    }

    @Override // Th.c
    public final int g(int i10) {
        return 1;
    }

    @Override // Th.g
    public final boolean isEmpty() {
        return get() != 0;
    }

    @Override // Th.g
    public final boolean offer(T t9) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // Th.g
    public final T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.f15860a;
    }

    @Override // zk.c
    public final void s(long j10) {
        if (g.g(j10) && compareAndSet(0, 1)) {
            p522zh.f fVar = this.f15861b;
            fVar.c(this.f15860a);
            if (get() != 2) {
                fVar.b();
            }
        }
    }
}
