package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class x0<F, T> implements java.util.Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Iterator<? extends F> f22902a;

    public x0(java.util.Iterator<? extends F> r1) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f22902a = r1
            return
    }

    public abstract T a(F r1);

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            java.util.Iterator<? extends F> r0 = r0.f22902a
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public final T next() {
            r1 = this;
            java.util.Iterator<? extends F> r0 = r1.f22902a
            java.lang.Object r0 = r0.next()
            java.lang.Object r1 = r1.a(r0)
            return r1
    }

    @Override // java.util.Iterator
    public final void remove() {
            r0 = this;
            java.util.Iterator<? extends F> r0 = r0.f22902a
            r0.remove()
            return
    }
}
