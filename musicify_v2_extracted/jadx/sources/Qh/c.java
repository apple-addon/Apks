package Qh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c<T> extends a<T> {
    private static final long serialVersionUID = -2151279923272604993L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.f f15858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f15859b;

    public c(p522zh.f fVar) {
        this.f15858a = fVar;
    }

    @Override // Th.g
    public final void clear() {
        lazySet(32);
        this.f15859b = null;
    }

    public final void e(T t9) {
        int i10 = get();
        do {
            p522zh.f fVar = this.f15858a;
            if (i10 == 8) {
                this.f15859b = t9;
                lazySet(16);
                fVar.c(null);
                if (get() != 4) {
                    fVar.b();
                    return;
                }
                return;
            }
            if ((i10 & (-3)) != 0) {
                return;
            }
            if (i10 == 2) {
                lazySet(3);
                fVar.c(t9);
                if (get() != 4) {
                    fVar.b();
                    return;
                }
                return;
            }
            this.f15859b = t9;
            if (compareAndSet(0, 1)) {
                return;
            } else {
                i10 = get();
            }
        } while (i10 != 4);
        this.f15859b = null;
    }

    @Override // Th.c
    public final int g(int i10) {
        lazySet(8);
        return 2;
    }

    @Override // Th.g
    public final boolean isEmpty() {
        return get() != 16;
    }

    public void onSuccess(T t9) {
        e(t9);
    }

    @Override // Th.g
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        T t9 = this.f15859b;
        this.f15859b = null;
        return t9;
    }

    @Override // zk.c
    public final void s(long j10) {
        T t9;
        if (g.g(j10)) {
            do {
                int i10 = get();
                if ((i10 & (-2)) != 0) {
                    return;
                }
                if (i10 == 1) {
                    if (!compareAndSet(1, 3) || (t9 = this.f15859b) == null) {
                        return;
                    }
                    this.f15859b = null;
                    p522zh.f fVar = this.f15858a;
                    fVar.c(t9);
                    if (get() != 4) {
                        fVar.b();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }
}
