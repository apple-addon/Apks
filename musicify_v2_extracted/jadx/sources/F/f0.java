package F;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements Iterator<Object>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0<Object> f3622b;

    public f0(c0<Object> c0Var) {
        this.f3622b = c0Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3621a < this.f3622b.h();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f3621a;
        this.f3621a = i10 + 1;
        return this.f3622b.i(i10);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
