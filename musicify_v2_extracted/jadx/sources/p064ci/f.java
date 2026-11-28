package p064ci;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import p042bi.AbstractC3142f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f<V> extends AbstractC3142f<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c<?, V> f37340a;

    public f(c<?, V> cVar) {
        this.f37340a = cVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(V v9) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends V> elements) {
        l.g(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f37340a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f37340a.containsValue(obj);
    }

    @Override // p042bi.AbstractC3142f
    public final int d() {
        return this.f37340a.f37327j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.f37340a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        c<?, V> cVar = this.f37340a;
        cVar.getClass();
        return new c.f(cVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        c<?, V> cVar = this.f37340a;
        cVar.c();
        int iK = cVar.k(obj);
        if (iK < 0) {
            return false;
        }
        cVar.o(iK);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> elements) {
        l.g(elements, "elements");
        this.f37340a.c();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> elements) {
        l.g(elements, "elements");
        this.f37340a.c();
        return super.retainAll(elements);
    }
}
