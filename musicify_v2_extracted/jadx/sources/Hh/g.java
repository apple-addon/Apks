package Hh;

import p522zh.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class g<T> extends b<T> {
    private static final long serialVersionUID = -5502432239815349361L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k<? super T> f6321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f6322b;

    public g(k<? super T> kVar) {
        this.f6321a = kVar;
    }

    @Override // Th.g
    public final void clear() {
        lazySet(32);
        this.f6322b = null;
    }

    public final void d(T t9) {
        int i10 = get();
        if ((i10 & 54) != 0) {
            return;
        }
        k<? super T> kVar = this.f6321a;
        if (i10 == 8) {
            this.f6322b = t9;
            lazySet(16);
            kVar.c(null);
        } else {
            lazySet(2);
            kVar.c(t9);
        }
        if (get() != 4) {
            kVar.b();
        }
    }

    @Override // Ah.b
    public void dispose() {
        set(4);
        this.f6322b = null;
    }

    @Override // Ah.b
    public final boolean e() {
        return get() == 4;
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
        d(t9);
    }

    @Override // Th.g
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        T t9 = this.f6322b;
        this.f6322b = null;
        lazySet(32);
        return t9;
    }
}
